package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
public final class dbd implements Handler.Callback {
    public final et8 a;
    public final tb9 n;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public volatile boolean e = false;
    public final AtomicInteger f = new AtomicInteger(0);
    public boolean h = false;
    public final Object r = new Object();

    public dbd(Looper looper, et8 et8Var) {
        this.a = et8Var;
        this.n = new tb9(looper, this);
    }

    public final void a(d25 d25Var) {
        hze.h(d25Var);
        synchronized (this.r) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(d25Var)) {
                String valueOf = String.valueOf(d25Var);
                StringBuilder sb = new StringBuilder(valueOf.length() + 67);
                sb.append("registerConnectionFailedListener(): listener ");
                sb.append(valueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                arrayList.add(d25Var);
            }
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            c25 c25Var = (c25) message.obj;
            synchronized (this.r) {
                if (this.e && this.a.l() && this.b.contains(c25Var)) {
                    c25Var.onConnected(null);
                }
            }
            return true;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 34);
        sb.append("Don't know how to handle message: ");
        sb.append(i);
        Log.wtf("GmsClientEvents", sb.toString(), new Exception());
        return false;
    }
}
