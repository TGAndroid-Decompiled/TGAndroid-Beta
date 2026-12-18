package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
public final class ktd implements Handler.Callback {
    public final d99 a;
    public final yo9 n;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public volatile boolean e = false;
    public final AtomicInteger f = new AtomicInteger(0);
    public boolean h = false;
    public final Object r = new Object();

    public ktd(Looper looper, d99 d99Var) {
        this.a = d99Var;
        this.n = new yo9(looper, this);
    }

    public final void a(xa5 xa5Var) {
        mif.h(xa5Var);
        synchronized (this.r) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(xa5Var)) {
                String valueOf = String.valueOf(xa5Var);
                StringBuilder sb = new StringBuilder(valueOf.length() + 67);
                sb.append("registerConnectionFailedListener(): listener ");
                sb.append(valueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                arrayList.add(xa5Var);
            }
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            wa5 wa5Var = (wa5) message.obj;
            synchronized (this.r) {
                if (this.e && this.a.z() && this.b.contains(wa5Var)) {
                    wa5Var.onConnected(null);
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
