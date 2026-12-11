package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
public final class sgd implements Handler.Callback {
    public final uj9 a;
    public final vg9 n;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public volatile boolean e = false;
    public final AtomicInteger f = new AtomicInteger(0);
    public boolean h = false;
    public final Object r = new Object();

    public sgd(Looper looper, uj9 uj9Var) {
        this.a = uj9Var;
        this.n = new vg9(looper, this);
    }

    public final void a(o55 o55Var) {
        f5f.h(o55Var);
        synchronized (this.r) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(o55Var)) {
                String valueOf = String.valueOf(o55Var);
                StringBuilder sb = new StringBuilder(valueOf.length() + 67);
                sb.append("registerConnectionFailedListener(): listener ");
                sb.append(valueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                arrayList.add(o55Var);
            }
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            n55 n55Var = (n55) message.obj;
            synchronized (this.r) {
                if (this.e && this.a.o() && this.b.contains(n55Var)) {
                    n55Var.onConnected(null);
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
