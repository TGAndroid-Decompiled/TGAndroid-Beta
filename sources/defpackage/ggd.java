package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
public final class ggd implements Handler.Callback {
    public final sg9 a;
    public final ag9 n;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public volatile boolean e = false;
    public final AtomicInteger f = new AtomicInteger(0);
    public boolean h = false;
    public final Object r = new Object();

    public ggd(Looper looper, sg9 sg9Var) {
        this.a = sg9Var;
        this.n = new ag9(looper, this);
    }

    public final void a(k45 k45Var) {
        r4f.h(k45Var);
        synchronized (this.r) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(k45Var)) {
                String valueOf = String.valueOf(k45Var);
                StringBuilder sb = new StringBuilder(valueOf.length() + 67);
                sb.append("registerConnectionFailedListener(): listener ");
                sb.append(valueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                arrayList.add(k45Var);
            }
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            j45 j45Var = (j45) message.obj;
            synchronized (this.r) {
                if (this.e && this.a.l() && this.b.contains(j45Var)) {
                    j45Var.onConnected(null);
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
