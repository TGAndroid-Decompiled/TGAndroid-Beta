package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
public final class dff implements Handler.Callback {
    public final qs8 a;
    public final lq9 n;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public volatile boolean e = false;
    public final AtomicInteger f = new AtomicInteger(0);
    public boolean h = false;
    public final Object r = new Object();

    public dff(Looper looper, qs8 qs8Var) {
        this.a = qs8Var;
        this.n = new lq9(looper, this);
    }

    public final void a(zb5 zb5Var) {
        g4h.h(zb5Var);
        synchronized (this.r) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(zb5Var)) {
                String valueOf = String.valueOf(zb5Var);
                StringBuilder sb = new StringBuilder(valueOf.length() + 67);
                sb.append("registerConnectionFailedListener(): listener ");
                sb.append(valueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                arrayList.add(zb5Var);
            }
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            yb5 yb5Var = (yb5) message.obj;
            synchronized (this.r) {
                if (this.e && this.a.Y0() && this.b.contains(yb5Var)) {
                    yb5Var.onConnected(null);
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
