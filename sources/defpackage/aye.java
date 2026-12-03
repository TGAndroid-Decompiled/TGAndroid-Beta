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
public final class aye implements Runnable {
    public final byte a;
    public final tif b;

    public aye(tif tifVar, byte b) {
        this.a = b;
        this.b = tifVar;
    }

    private final void a() {
        while (true) {
            tif tifVar = this.b;
            synchronized (tifVar) {
                if (tifVar.a == 2) {
                    ArrayDeque arrayDeque = tifVar.d;
                    if (arrayDeque.isEmpty()) {
                        tifVar.d();
                        return;
                    }
                    lmf lmfVar = (lmf) arrayDeque.poll();
                    SparseArray sparseArray = tifVar.e;
                    int i = lmfVar.a;
                    sparseArray.put(i, lmfVar);
                    ((ScheduledExecutorService) tifVar.f.c).schedule(new qv4(tifVar, lmfVar, (byte) 22), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(lmfVar)));
                    }
                    prf prfVar = tifVar.f;
                    Messenger messenger = tifVar.b;
                    byte b = lmfVar.c;
                    Message obtain = Message.obtain();
                    obtain.what = b;
                    obtain.arg1 = i;
                    obtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", lmfVar.a());
                    bundle.putString("pkg", ((Context) prfVar.b).getPackageName());
                    bundle.putBundle("data", lmfVar.d);
                    obtain.setData(bundle);
                    try {
                        qib qibVar = tifVar.c;
                        Messenger messenger2 = (Messenger) qibVar.b;
                        if (messenger2 != null) {
                            messenger2.send(obtain);
                        } else {
                            ryd rydVar = (ryd) qibVar.c;
                            if (rydVar != null) {
                                rydVar.a.send(obtain);
                            } else {
                                throw new IllegalStateException("Both messengers are null");
                                break;
                            }
                        }
                    } catch (RemoteException e) {
                        tifVar.b(e.getMessage());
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
                tif tifVar = this.b;
                synchronized (tifVar) {
                    if (tifVar.a == 1) {
                        tifVar.b("Timed out while binding");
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
