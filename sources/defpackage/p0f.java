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
public final class p0f implements Runnable {
    public final byte a;
    public final hlf b;

    public p0f(hlf hlfVar, byte b) {
        this.a = b;
        this.b = hlfVar;
    }

    private final void a() {
        while (true) {
            hlf hlfVar = this.b;
            synchronized (hlfVar) {
                if (hlfVar.a == 2) {
                    ArrayDeque arrayDeque = hlfVar.d;
                    if (arrayDeque.isEmpty()) {
                        hlfVar.d();
                        return;
                    }
                    zof zofVar = (zof) arrayDeque.poll();
                    SparseArray sparseArray = hlfVar.e;
                    int i = zofVar.a;
                    sparseArray.put(i, zofVar);
                    ((ScheduledExecutorService) hlfVar.f.c).schedule(new iw4(hlfVar, zofVar, (byte) 22), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(zofVar)));
                    }
                    duf dufVar = hlfVar.f;
                    Messenger messenger = hlfVar.b;
                    byte b = zofVar.c;
                    Message obtain = Message.obtain();
                    obtain.what = b;
                    obtain.arg1 = i;
                    obtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", zofVar.a());
                    bundle.putString("pkg", ((Context) dufVar.b).getPackageName());
                    bundle.putBundle("data", zofVar.d);
                    obtain.setData(bundle);
                    try {
                        vec vecVar = hlfVar.c;
                        Messenger messenger2 = (Messenger) vecVar.b;
                        if (messenger2 != null) {
                            messenger2.send(obtain);
                        } else {
                            e1e e1eVar = (e1e) vecVar.c;
                            if (e1eVar != null) {
                                e1eVar.a.send(obtain);
                            } else {
                                throw new IllegalStateException("Both messengers are null");
                                break;
                            }
                        }
                    } catch (RemoteException e) {
                        hlfVar.b(e.getMessage());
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
                hlf hlfVar = this.b;
                synchronized (hlfVar) {
                    if (hlfVar.a == 1) {
                        hlfVar.b("Timed out while binding");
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
