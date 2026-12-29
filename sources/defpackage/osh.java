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
public final class osh implements Runnable {
    public final byte a;
    public final fdi b;

    public osh(fdi fdiVar, byte b) {
        this.a = b;
        this.b = fdiVar;
    }

    private final void a() {
        while (true) {
            fdi fdiVar = this.b;
            synchronized (fdiVar) {
                if (fdiVar.a == 2) {
                    ArrayDeque arrayDeque = fdiVar.d;
                    if (arrayDeque.isEmpty()) {
                        fdiVar.d();
                        return;
                    }
                    ygi ygiVar = (ygi) arrayDeque.poll();
                    SparseArray sparseArray = fdiVar.e;
                    int i = ygiVar.a;
                    sparseArray.put(i, ygiVar);
                    ((ScheduledExecutorService) fdiVar.f.c).schedule(new trg(fdiVar, ygiVar, (byte) 20), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(ygiVar)));
                    }
                    cmi cmiVar = fdiVar.f;
                    Messenger messenger = fdiVar.b;
                    byte b = ygiVar.c;
                    Message obtain = Message.obtain();
                    obtain.what = b;
                    obtain.arg1 = i;
                    obtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", ygiVar.a());
                    bundle.putString("pkg", ((Context) cmiVar.b).getPackageName());
                    bundle.putBundle("data", ygiVar.d);
                    obtain.setData(bundle);
                    try {
                        dfi dfiVar = fdiVar.c;
                        Messenger messenger2 = (Messenger) dfiVar.a;
                        if (messenger2 != null) {
                            messenger2.send(obtain);
                        } else {
                            gtg gtgVar = (gtg) dfiVar.b;
                            if (gtgVar != null) {
                                gtgVar.a.send(obtain);
                            } else {
                                throw new IllegalStateException("Both messengers are null");
                                break;
                            }
                        }
                    } catch (RemoteException e) {
                        fdiVar.b(e.getMessage());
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
                fdi fdiVar = this.b;
                synchronized (fdiVar) {
                    if (fdiVar.a == 1) {
                        fdiVar.b("Timed out while binding");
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
