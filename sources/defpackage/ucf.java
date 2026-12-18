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
public final class ucf implements Runnable {
    public final byte a;
    public final lxf b;

    public ucf(lxf lxfVar, byte b) {
        this.a = b;
        this.b = lxfVar;
    }

    private final void a() {
        while (true) {
            lxf lxfVar = this.b;
            synchronized (lxfVar) {
                if (lxfVar.a == 2) {
                    ArrayDeque arrayDeque = lxfVar.d;
                    if (arrayDeque.isEmpty()) {
                        lxfVar.d();
                        return;
                    }
                    e1g e1gVar = (e1g) arrayDeque.poll();
                    SparseArray sparseArray = lxfVar.e;
                    int i = e1gVar.a;
                    sparseArray.put(i, e1gVar);
                    ((ScheduledExecutorService) lxfVar.f.c).schedule(new vbe(lxfVar, e1gVar, (byte) 20), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(e1gVar)));
                    }
                    i6g i6gVar = lxfVar.f;
                    Messenger messenger = lxfVar.b;
                    byte b = e1gVar.c;
                    Message obtain = Message.obtain();
                    obtain.what = b;
                    obtain.arg1 = i;
                    obtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", e1gVar.a());
                    bundle.putString("pkg", ((Context) i6gVar.b).getPackageName());
                    bundle.putBundle("data", e1gVar.d);
                    obtain.setData(bundle);
                    try {
                        jzf jzfVar = lxfVar.c;
                        Messenger messenger2 = (Messenger) jzfVar.a;
                        if (messenger2 != null) {
                            messenger2.send(obtain);
                        } else {
                            ide ideVar = (ide) jzfVar.b;
                            if (ideVar != null) {
                                ideVar.a.send(obtain);
                            } else {
                                throw new IllegalStateException("Both messengers are null");
                                break;
                            }
                        }
                    } catch (RemoteException e) {
                        lxfVar.b(e.getMessage());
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
                lxf lxfVar = this.b;
                synchronized (lxfVar) {
                    if (lxfVar.a == 1) {
                        lxfVar.b("Timed out while binding");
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
