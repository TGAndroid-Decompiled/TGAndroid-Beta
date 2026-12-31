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
public final class c0i implements Runnable {
    public final byte a;
    public final ski b;

    public c0i(ski skiVar, byte b) {
        this.a = b;
        this.b = skiVar;
    }

    private final void a() {
        while (true) {
            ski skiVar = this.b;
            synchronized (skiVar) {
                if (skiVar.a == 2) {
                    ArrayDeque arrayDeque = skiVar.d;
                    if (arrayDeque.isEmpty()) {
                        skiVar.d();
                        return;
                    }
                    joi joiVar = (joi) arrayDeque.poll();
                    SparseArray sparseArray = skiVar.e;
                    int i = joiVar.a;
                    sparseArray.put(i, joiVar);
                    ((ScheduledExecutorService) skiVar.f.c).schedule(new hzg(skiVar, joiVar, (byte) 20), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(joiVar)));
                    }
                    nti ntiVar = skiVar.f;
                    Messenger messenger = skiVar.b;
                    byte b = joiVar.c;
                    Message obtain = Message.obtain();
                    obtain.what = b;
                    obtain.arg1 = i;
                    obtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", joiVar.a());
                    bundle.putString("pkg", ((Context) ntiVar.b).getPackageName());
                    bundle.putBundle("data", joiVar.d);
                    obtain.setData(bundle);
                    try {
                        mqg mqgVar = skiVar.c;
                        Messenger messenger2 = (Messenger) mqgVar.a;
                        if (messenger2 != null) {
                            messenger2.send(obtain);
                        } else {
                            u0h u0hVar = (u0h) mqgVar.b;
                            if (u0hVar != null) {
                                u0hVar.a.send(obtain);
                            } else {
                                throw new IllegalStateException("Both messengers are null");
                                break;
                            }
                        }
                    } catch (RemoteException e) {
                        skiVar.b(e.getMessage());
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
                ski skiVar = this.b;
                synchronized (skiVar) {
                    if (skiVar.a == 1) {
                        skiVar.b("Timed out while binding");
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
