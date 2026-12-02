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
public final class bye implements Runnable {
    public final byte a;
    public final uif b;

    public bye(uif uifVar, byte b) {
        this.a = b;
        this.b = uifVar;
    }

    private final void a() {
        while (true) {
            uif uifVar = this.b;
            synchronized (uifVar) {
                if (uifVar.a == 2) {
                    ArrayDeque arrayDeque = uifVar.d;
                    if (arrayDeque.isEmpty()) {
                        uifVar.d();
                        return;
                    }
                    mmf mmfVar = (mmf) arrayDeque.poll();
                    SparseArray sparseArray = uifVar.e;
                    int i = mmfVar.a;
                    sparseArray.put(i, mmfVar);
                    ((ScheduledExecutorService) uifVar.f.c).schedule(new pv4(uifVar, mmfVar, (byte) 22), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(mmfVar)));
                    }
                    qrf qrfVar = uifVar.f;
                    Messenger messenger = uifVar.b;
                    byte b = mmfVar.c;
                    Message obtain = Message.obtain();
                    obtain.what = b;
                    obtain.arg1 = i;
                    obtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", mmfVar.a());
                    bundle.putString("pkg", ((Context) qrfVar.b).getPackageName());
                    bundle.putBundle("data", mmfVar.d);
                    obtain.setData(bundle);
                    try {
                        qib qibVar = uifVar.c;
                        Messenger messenger2 = (Messenger) qibVar.b;
                        if (messenger2 != null) {
                            messenger2.send(obtain);
                        } else {
                            syd sydVar = (syd) qibVar.c;
                            if (sydVar != null) {
                                sydVar.a.send(obtain);
                            } else {
                                throw new IllegalStateException("Both messengers are null");
                                break;
                            }
                        }
                    } catch (RemoteException e) {
                        uifVar.b(e.getMessage());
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
                uif uifVar = this.b;
                synchronized (uifVar) {
                    if (uifVar.a == 1) {
                        uifVar.b("Timed out while binding");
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
