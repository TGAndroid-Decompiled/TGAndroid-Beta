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
public final class hue implements Runnable {
    public final byte a;
    public final zef b;

    public hue(zef zefVar, byte b) {
        this.a = b;
        this.b = zefVar;
    }

    private final void a() {
        while (true) {
            zef zefVar = this.b;
            synchronized (zefVar) {
                if (zefVar.a == 2) {
                    ArrayDeque arrayDeque = zefVar.d;
                    if (arrayDeque.isEmpty()) {
                        zefVar.d();
                        return;
                    }
                    rif rifVar = (rif) arrayDeque.poll();
                    SparseArray sparseArray = zefVar.e;
                    int i = rifVar.a;
                    sparseArray.put(i, rifVar);
                    ((ScheduledExecutorService) zefVar.f.c).schedule(new ut4(zefVar, rifVar, (byte) 22), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(rifVar)));
                    }
                    vnf vnfVar = zefVar.f;
                    Messenger messenger = zefVar.b;
                    byte b = rifVar.c;
                    Message obtain = Message.obtain();
                    obtain.what = b;
                    obtain.arg1 = i;
                    obtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", rifVar.a());
                    bundle.putString("pkg", ((Context) vnfVar.b).getPackageName());
                    bundle.putBundle("data", rifVar.d);
                    obtain.setData(bundle);
                    try {
                        qkc qkcVar = zefVar.c;
                        Messenger messenger2 = (Messenger) qkcVar.b;
                        if (messenger2 != null) {
                            messenger2.send(obtain);
                        } else {
                            vud vudVar = (vud) qkcVar.c;
                            if (vudVar != null) {
                                vudVar.a.send(obtain);
                            } else {
                                throw new IllegalStateException("Both messengers are null");
                                break;
                            }
                        }
                    } catch (RemoteException e) {
                        zefVar.b(e.getMessage());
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
                zef zefVar = this.b;
                synchronized (zefVar) {
                    if (zefVar.a == 1) {
                        zefVar.b("Timed out while binding");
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
