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
public final class j2f implements Runnable {
    public final byte a;
    public final bnf b;

    public j2f(bnf bnfVar, byte b) {
        this.a = b;
        this.b = bnfVar;
    }

    private final void a() {
        while (true) {
            bnf bnfVar = this.b;
            synchronized (bnfVar) {
                if (bnfVar.a == 2) {
                    ArrayDeque arrayDeque = bnfVar.d;
                    if (arrayDeque.isEmpty()) {
                        bnfVar.d();
                        return;
                    }
                    uqf uqfVar = (uqf) arrayDeque.poll();
                    SparseArray sparseArray = bnfVar.e;
                    int i = uqfVar.a;
                    sparseArray.put(i, uqfVar);
                    ((ScheduledExecutorService) bnfVar.f.c).schedule(new vw4(bnfVar, uqfVar, (byte) 22), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(uqfVar)));
                    }
                    yvf yvfVar = bnfVar.f;
                    Messenger messenger = bnfVar.b;
                    byte b = uqfVar.c;
                    Message obtain = Message.obtain();
                    obtain.what = b;
                    obtain.arg1 = i;
                    obtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", uqfVar.a());
                    bundle.putString("pkg", ((Context) yvfVar.b).getPackageName());
                    bundle.putBundle("data", uqfVar.d);
                    obtain.setData(bundle);
                    try {
                        qgc qgcVar = bnfVar.c;
                        Messenger messenger2 = (Messenger) qgcVar.b;
                        if (messenger2 != null) {
                            messenger2.send(obtain);
                        } else {
                            z2e z2eVar = (z2e) qgcVar.c;
                            if (z2eVar != null) {
                                z2eVar.a.send(obtain);
                            } else {
                                throw new IllegalStateException("Both messengers are null");
                                break;
                            }
                        }
                    } catch (RemoteException e) {
                        bnfVar.b(e.getMessage());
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
                bnf bnfVar = this.b;
                synchronized (bnfVar) {
                    if (bnfVar.a == 1) {
                        bnfVar.b("Timed out while binding");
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
