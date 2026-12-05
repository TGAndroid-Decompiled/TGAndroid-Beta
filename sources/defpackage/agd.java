package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
public final class agd implements Handler.Callback {
    public final mc9 a;
    public final qf9 n;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public volatile boolean e = false;
    public final AtomicInteger f = new AtomicInteger(0);
    public boolean h = false;
    public final Object r = new Object();

    public agd(Looper looper, mc9 mc9Var) {
        this.a = mc9Var;
        this.n = new qf9(looper, this);
    }

    public final void a(e45 e45Var) {
        n4f.h(e45Var);
        synchronized (this.r) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(e45Var)) {
                String valueOf = String.valueOf(e45Var);
                StringBuilder sb = new StringBuilder(valueOf.length() + 67);
                sb.append("registerConnectionFailedListener(): listener ");
                sb.append(valueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                arrayList.add(e45Var);
            }
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            d45 d45Var = (d45) message.obj;
            synchronized (this.r) {
                if (this.e && this.a.m() && this.b.contains(d45Var)) {
                    d45Var.onConnected(null);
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
