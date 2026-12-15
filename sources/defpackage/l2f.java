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
public final class l2f implements Runnable {
    public final byte a;
    public final dnf b;

    public l2f(dnf dnfVar, byte b) {
        this.a = b;
        this.b = dnfVar;
    }

    private final void a() {
        while (true) {
            dnf dnfVar = this.b;
            synchronized (dnfVar) {
                if (dnfVar.a == 2) {
                    ArrayDeque arrayDeque = dnfVar.d;
                    if (arrayDeque.isEmpty()) {
                        dnfVar.d();
                        return;
                    }
                    wqf wqfVar = (wqf) arrayDeque.poll();
                    SparseArray sparseArray = dnfVar.e;
                    int i = wqfVar.a;
                    sparseArray.put(i, wqfVar);
                    ((ScheduledExecutorService) dnfVar.f.c).schedule(new ww4(dnfVar, wqfVar, (byte) 22), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(wqfVar)));
                    }
                    awf awfVar = dnfVar.f;
                    Messenger messenger = dnfVar.b;
                    byte b = wqfVar.c;
                    Message obtain = Message.obtain();
                    obtain.what = b;
                    obtain.arg1 = i;
                    obtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", wqfVar.a());
                    bundle.putString("pkg", ((Context) awfVar.b).getPackageName());
                    bundle.putBundle("data", wqfVar.d);
                    obtain.setData(bundle);
                    try {
                        sgc sgcVar = dnfVar.c;
                        Messenger messenger2 = (Messenger) sgcVar.b;
                        if (messenger2 != null) {
                            messenger2.send(obtain);
                        } else {
                            b3e b3eVar = (b3e) sgcVar.c;
                            if (b3eVar != null) {
                                b3eVar.a.send(obtain);
                            } else {
                                throw new IllegalStateException("Both messengers are null");
                                break;
                            }
                        }
                    } catch (RemoteException e) {
                        dnfVar.b(e.getMessage());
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
                dnf dnfVar = this.b;
                synchronized (dnfVar) {
                    if (dnfVar.a == 1) {
                        dnfVar.b("Timed out while binding");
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
