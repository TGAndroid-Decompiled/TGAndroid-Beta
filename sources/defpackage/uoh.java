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
public final class uoh implements Runnable {
    public final byte a;
    public final m9i b;

    public uoh(m9i m9iVar, byte b) {
        this.a = b;
        this.b = m9iVar;
    }

    private final void a() {
        while (true) {
            m9i m9iVar = this.b;
            synchronized (m9iVar) {
                if (m9iVar.a == 2) {
                    ArrayDeque arrayDeque = m9iVar.d;
                    if (arrayDeque.isEmpty()) {
                        m9iVar.d();
                        return;
                    }
                    edi ediVar = (edi) arrayDeque.poll();
                    SparseArray sparseArray = m9iVar.e;
                    int i = ediVar.a;
                    sparseArray.put(i, ediVar);
                    ((ScheduledExecutorService) m9iVar.f.c).schedule(new zng(m9iVar, ediVar, (byte) 20), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(ediVar)));
                    }
                    iii iiiVar = m9iVar.f;
                    Messenger messenger = m9iVar.b;
                    byte b = ediVar.c;
                    Message obtain = Message.obtain();
                    obtain.what = b;
                    obtain.arg1 = i;
                    obtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", ediVar.a());
                    bundle.putString("pkg", ((Context) iiiVar.b).getPackageName());
                    bundle.putBundle("data", ediVar.d);
                    obtain.setData(bundle);
                    try {
                        uyh uyhVar = m9iVar.c;
                        Messenger messenger2 = (Messenger) uyhVar.a;
                        if (messenger2 != null) {
                            messenger2.send(obtain);
                        } else {
                            mpg mpgVar = (mpg) uyhVar.b;
                            if (mpgVar != null) {
                                mpgVar.a.send(obtain);
                            } else {
                                throw new IllegalStateException("Both messengers are null");
                                break;
                            }
                        }
                    } catch (RemoteException e) {
                        m9iVar.b(e.getMessage());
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
                m9i m9iVar = this.b;
                synchronized (m9iVar) {
                    if (m9iVar.a == 1) {
                        m9iVar.b("Timed out while binding");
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
