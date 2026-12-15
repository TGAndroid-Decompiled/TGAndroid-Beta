package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
public final class kid implements Handler.Callback {
    public final hx8 a;
    public final xh9 n;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public volatile boolean e = false;
    public final AtomicInteger f = new AtomicInteger(0);
    public boolean h = false;
    public final Object r = new Object();

    public kid(Looper looper, hx8 hx8Var) {
        this.a = hx8Var;
        this.n = new xh9(looper, this);
    }

    public final void a(e65 e65Var) {
        z6f.h(e65Var);
        synchronized (this.r) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(e65Var)) {
                String valueOf = String.valueOf(e65Var);
                StringBuilder sb = new StringBuilder(valueOf.length() + 67);
                sb.append("registerConnectionFailedListener(): listener ");
                sb.append(valueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                arrayList.add(e65Var);
            }
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            d65 d65Var = (d65) message.obj;
            synchronized (this.r) {
                if (this.e && this.a.P() && this.b.contains(d65Var)) {
                    d65Var.onConnected(null);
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
