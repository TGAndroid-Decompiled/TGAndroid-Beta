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
public final class n2f implements Runnable {
    public final byte a;
    public final fnf b;

    public n2f(fnf fnfVar, byte b) {
        this.a = b;
        this.b = fnfVar;
    }

    private final void a() {
        while (true) {
            fnf fnfVar = this.b;
            synchronized (fnfVar) {
                if (fnfVar.a == 2) {
                    ArrayDeque arrayDeque = fnfVar.d;
                    if (arrayDeque.isEmpty()) {
                        fnfVar.d();
                        return;
                    }
                    yqf yqfVar = (yqf) arrayDeque.poll();
                    SparseArray sparseArray = fnfVar.e;
                    int i = yqfVar.a;
                    sparseArray.put(i, yqfVar);
                    ((ScheduledExecutorService) fnfVar.f.c).schedule(new yw4(fnfVar, yqfVar, (byte) 22), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(yqfVar)));
                    }
                    cwf cwfVar = fnfVar.f;
                    Messenger messenger = fnfVar.b;
                    byte b = yqfVar.c;
                    Message obtain = Message.obtain();
                    obtain.what = b;
                    obtain.arg1 = i;
                    obtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", yqfVar.a());
                    bundle.putString("pkg", ((Context) cwfVar.b).getPackageName());
                    bundle.putBundle("data", yqfVar.d);
                    obtain.setData(bundle);
                    try {
                        ugc ugcVar = fnfVar.c;
                        Messenger messenger2 = (Messenger) ugcVar.b;
                        if (messenger2 != null) {
                            messenger2.send(obtain);
                        } else {
                            d3e d3eVar = (d3e) ugcVar.c;
                            if (d3eVar != null) {
                                d3eVar.a.send(obtain);
                            } else {
                                throw new IllegalStateException("Both messengers are null");
                                break;
                            }
                        }
                    } catch (RemoteException e) {
                        fnfVar.b(e.getMessage());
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
                fnf fnfVar = this.b;
                synchronized (fnfVar) {
                    if (fnfVar.a == 1) {
                        fnfVar.b("Timed out while binding");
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
