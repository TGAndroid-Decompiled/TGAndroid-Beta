package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
public final class nyg implements Runnable {
    public final byte a;
    public final ejh b;

    public nyg(ejh ejhVar, byte b) {
        this.a = b;
        this.b = ejhVar;
    }

    private final void a() {
        while (true) {
            ejh ejhVar = this.b;
            synchronized (ejhVar) {
                if (ejhVar.a == 2) {
                    ArrayDeque arrayDeque = ejhVar.d;
                    if (arrayDeque.isEmpty()) {
                        ejhVar.d();
                        return;
                    }
                    wmh wmhVar = (wmh) arrayDeque.poll();
                    SparseArray sparseArray = ejhVar.e;
                    int i = wmhVar.a;
                    sparseArray.put(i, wmhVar);
                    ((ScheduledExecutorService) ejhVar.f.c).schedule(new sxf(ejhVar, wmhVar, (byte) 20), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(wmhVar)));
                    }
                    bsh bshVar = ejhVar.f;
                    Messenger messenger = ejhVar.b;
                    byte b = wmhVar.c;
                    Message obtain = Message.obtain();
                    obtain.what = b;
                    obtain.arg1 = i;
                    obtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", wmhVar.a());
                    bundle.putString("pkg", ((Context) bshVar.b).getPackageName());
                    bundle.putBundle("data", wmhVar.d);
                    obtain.setData(bundle);
                    try {
                        l8b l8bVar = ejhVar.c;
                        Messenger messenger2 = (Messenger) l8bVar.b;
                        if (messenger2 != null) {
                            messenger2.send(obtain);
                        } else {
                            fzf fzfVar = (fzf) l8bVar.c;
                            if (fzfVar != null) {
                                fzfVar.a.send(obtain);
                            } else {
                                throw new IllegalStateException("Both messengers are null");
                                break;
                            }
                        }
                    } catch (RemoteException e) {
                        ejhVar.b(e.getMessage());
                    }
                } else {
                    return;
                }
            }
        }
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ejh ejhVar = this.b;
                synchronized (ejhVar) {
                    if (ejhVar.a == 1) {
                        ejhVar.b("Timed out while binding");
                    }
                }
                return;
            case 1:
                a();
                return;
            default:
                this.b.b("Service disconnected");
                return;
        }
    }
}
