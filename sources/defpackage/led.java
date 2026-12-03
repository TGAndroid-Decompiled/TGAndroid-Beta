package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
public final class led implements Handler.Callback {
    public final yc9 a;
    public final le9 n;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public volatile boolean e = false;
    public final AtomicInteger f = new AtomicInteger(0);
    public boolean h = false;
    public final Object r = new Object();

    public led(Looper looper, yc9 yc9Var) {
        this.a = yc9Var;
        this.n = new le9(looper, this);
    }

    public final void a(w35 w35Var) {
        u2f.h(w35Var);
        synchronized (this.r) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(w35Var)) {
                String valueOf = String.valueOf(w35Var);
                StringBuilder sb = new StringBuilder(valueOf.length() + 67);
                sb.append("registerConnectionFailedListener(): listener ");
                sb.append(valueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                arrayList.add(w35Var);
            }
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            v35 v35Var = (v35) message.obj;
            synchronized (this.r) {
                if (this.e && this.a.p() && this.b.contains(v35Var)) {
                    v35Var.onConnected(null);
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
