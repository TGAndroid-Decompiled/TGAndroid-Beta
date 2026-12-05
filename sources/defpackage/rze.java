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
public final class rze implements Runnable {
    public final byte a;
    public final ikf b;

    public rze(ikf ikfVar, byte b) {
        this.a = b;
        this.b = ikfVar;
    }

    private final void a() {
        while (true) {
            ikf ikfVar = this.b;
            synchronized (ikfVar) {
                if (ikfVar.a == 2) {
                    ArrayDeque arrayDeque = ikfVar.d;
                    if (arrayDeque.isEmpty()) {
                        ikfVar.d();
                        return;
                    }
                    aof aofVar = (aof) arrayDeque.poll();
                    SparseArray sparseArray = ikfVar.e;
                    int i = aofVar.a;
                    sparseArray.put(i, aofVar);
                    ((ScheduledExecutorService) ikfVar.f.c).schedule(new yv4(ikfVar, aofVar, (byte) 22), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(aofVar)));
                    }
                    etf etfVar = ikfVar.f;
                    Messenger messenger = ikfVar.b;
                    byte b = aofVar.c;
                    Message obtain = Message.obtain();
                    obtain.what = b;
                    obtain.arg1 = i;
                    obtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", aofVar.a());
                    bundle.putString("pkg", ((Context) etfVar.b).getPackageName());
                    bundle.putBundle("data", aofVar.d);
                    obtain.setData(bundle);
                    try {
                        dkb dkbVar = ikfVar.c;
                        Messenger messenger2 = (Messenger) dkbVar.b;
                        if (messenger2 != null) {
                            messenger2.send(obtain);
                        } else {
                            h0e h0eVar = (h0e) dkbVar.c;
                            if (h0eVar != null) {
                                h0eVar.a.send(obtain);
                            } else {
                                throw new IllegalStateException("Both messengers are null");
                                break;
                            }
                        }
                    } catch (RemoteException e) {
                        ikfVar.b(e.getMessage());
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
                ikf ikfVar = this.b;
                synchronized (ikfVar) {
                    if (ikfVar.a == 1) {
                        ikfVar.b("Timed out while binding");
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
