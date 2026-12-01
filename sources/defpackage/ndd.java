package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
public final class ndd implements Handler.Callback {
    public final xm8 a;
    public final vd9 n;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public volatile boolean e = false;
    public final AtomicInteger f = new AtomicInteger(0);
    public boolean h = false;
    public final Object r = new Object();

    public ndd(Looper looper, xm8 xm8Var) {
        this.a = xm8Var;
        this.n = new vd9(looper, this);
    }

    public final void a(a35 a35Var) {
        x1f.h(a35Var);
        synchronized (this.r) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(a35Var)) {
                String valueOf = String.valueOf(a35Var);
                StringBuilder sb = new StringBuilder(valueOf.length() + 67);
                sb.append("registerConnectionFailedListener(): listener ");
                sb.append(valueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                arrayList.add(a35Var);
            }
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            z25 z25Var = (z25) message.obj;
            synchronized (this.r) {
                if (this.e && this.a.t() && this.b.contains(z25Var)) {
                    z25Var.onConnected(null);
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
