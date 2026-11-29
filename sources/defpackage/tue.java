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
public final class tue implements Runnable {
    public final byte a;
    public final lff b;

    public tue(lff lffVar, byte b) {
        this.a = b;
        this.b = lffVar;
    }

    private final void a() {
        while (true) {
            lff lffVar = this.b;
            synchronized (lffVar) {
                if (lffVar.a == 2) {
                    ArrayDeque arrayDeque = lffVar.d;
                    if (arrayDeque.isEmpty()) {
                        lffVar.d();
                        return;
                    }
                    djf djfVar = (djf) arrayDeque.poll();
                    SparseArray sparseArray = lffVar.e;
                    int i = djfVar.a;
                    sparseArray.put(i, djfVar);
                    ((ScheduledExecutorService) lffVar.f.c).schedule(new zt4(lffVar, djfVar, (byte) 22), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(djfVar)));
                    }
                    hof hofVar = lffVar.f;
                    Messenger messenger = lffVar.b;
                    byte b = djfVar.c;
                    Message obtain = Message.obtain();
                    obtain.what = b;
                    obtain.arg1 = i;
                    obtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", djfVar.a());
                    bundle.putString("pkg", ((Context) hofVar.b).getPackageName());
                    bundle.putBundle("data", djfVar.d);
                    obtain.setData(bundle);
                    try {
                        nmb nmbVar = lffVar.c;
                        Messenger messenger2 = (Messenger) nmbVar.b;
                        if (messenger2 != null) {
                            messenger2.send(obtain);
                        } else {
                            ivd ivdVar = (ivd) nmbVar.c;
                            if (ivdVar != null) {
                                ivdVar.a.send(obtain);
                            } else {
                                throw new IllegalStateException("Both messengers are null");
                                break;
                            }
                        }
                    } catch (RemoteException e) {
                        lffVar.b(e.getMessage());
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
                lff lffVar = this.b;
                synchronized (lffVar) {
                    if (lffVar.a == 1) {
                        lffVar.b("Timed out while binding");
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
