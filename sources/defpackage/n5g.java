package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
public final class n5g implements Handler.Callback {
    public final afe a;
    public final gh9 n;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public volatile boolean e = false;
    public final AtomicInteger f = new AtomicInteger(0);
    public boolean h = false;
    public final Object r = new Object();

    public n5g(Looper looper, afe afeVar) {
        this.a = afeVar;
        this.n = new gh9(looper, this);
    }

    public final void a(x75 x75Var) {
        dvh.h(x75Var);
        synchronized (this.r) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(x75Var)) {
                String valueOf = String.valueOf(x75Var);
                StringBuilder sb = new StringBuilder(valueOf.length() + 67);
                sb.append("registerConnectionFailedListener(): listener ");
                sb.append(valueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                arrayList.add(x75Var);
            }
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            w75 w75Var = (w75) message.obj;
            synchronized (this.r) {
                if (this.e && this.a.c() && this.b.contains(w75Var)) {
                    w75Var.onConnected(null);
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
