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
public final class dxe implements Runnable {
    public final byte a;
    public final uhf b;

    public dxe(uhf uhfVar, byte b) {
        this.a = b;
        this.b = uhfVar;
    }

    private final void a() {
        while (true) {
            uhf uhfVar = this.b;
            synchronized (uhfVar) {
                if (uhfVar.a == 2) {
                    ArrayDeque arrayDeque = uhfVar.d;
                    if (arrayDeque.isEmpty()) {
                        uhfVar.d();
                        return;
                    }
                    mlf mlfVar = (mlf) arrayDeque.poll();
                    SparseArray sparseArray = uhfVar.e;
                    int i = mlfVar.a;
                    sparseArray.put(i, mlfVar);
                    ((ScheduledExecutorService) uhfVar.f.c).schedule(new vu4(uhfVar, mlfVar, (byte) 22), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(mlfVar)));
                    }
                    qqf qqfVar = uhfVar.f;
                    Messenger messenger = uhfVar.b;
                    byte b = mlfVar.c;
                    Message obtain = Message.obtain();
                    obtain.what = b;
                    obtain.arg1 = i;
                    obtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", mlfVar.a());
                    bundle.putString("pkg", ((Context) qqfVar.b).getPackageName());
                    bundle.putBundle("data", mlfVar.d);
                    obtain.setData(bundle);
                    try {
                        qob qobVar = uhfVar.c;
                        Messenger messenger2 = (Messenger) qobVar.b;
                        if (messenger2 != null) {
                            messenger2.send(obtain);
                        } else {
                            sxd sxdVar = (sxd) qobVar.c;
                            if (sxdVar != null) {
                                sxdVar.a.send(obtain);
                            } else {
                                throw new IllegalStateException("Both messengers are null");
                                break;
                            }
                        }
                    } catch (RemoteException e) {
                        uhfVar.b(e.getMessage());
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
                uhf uhfVar = this.b;
                synchronized (uhfVar) {
                    if (uhfVar.a == 1) {
                        uhfVar.b("Timed out while binding");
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
