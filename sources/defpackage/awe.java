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
public final class awe implements Runnable {
    public final byte a;
    public final rgf b;

    public awe(rgf rgfVar, byte b) {
        this.a = b;
        this.b = rgfVar;
    }

    private final void a() {
        while (true) {
            rgf rgfVar = this.b;
            synchronized (rgfVar) {
                if (rgfVar.a == 2) {
                    ArrayDeque arrayDeque = rgfVar.d;
                    if (arrayDeque.isEmpty()) {
                        rgfVar.d();
                        return;
                    }
                    jkf jkfVar = (jkf) arrayDeque.poll();
                    SparseArray sparseArray = rgfVar.e;
                    int i = jkfVar.a;
                    sparseArray.put(i, jkfVar);
                    ((ScheduledExecutorService) rgfVar.f.c).schedule(new zt4(rgfVar, jkfVar, (byte) 22), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(jkfVar)));
                    }
                    npf npfVar = rgfVar.f;
                    Messenger messenger = rgfVar.b;
                    byte b = jkfVar.c;
                    Message obtain = Message.obtain();
                    obtain.what = b;
                    obtain.arg1 = i;
                    obtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", jkfVar.a());
                    bundle.putString("pkg", ((Context) npfVar.b).getPackageName());
                    bundle.putBundle("data", jkfVar.d);
                    obtain.setData(bundle);
                    try {
                        ylc ylcVar = rgfVar.c;
                        Messenger messenger2 = (Messenger) ylcVar.b;
                        if (messenger2 != null) {
                            messenger2.send(obtain);
                        } else {
                            owd owdVar = (owd) ylcVar.c;
                            if (owdVar != null) {
                                owdVar.a.send(obtain);
                            } else {
                                throw new IllegalStateException("Both messengers are null");
                                break;
                            }
                        }
                    } catch (RemoteException e) {
                        rgfVar.b(e.getMessage());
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
                rgf rgfVar = this.b;
                synchronized (rgfVar) {
                    if (rgfVar.a == 1) {
                        rgfVar.b("Timed out while binding");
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
