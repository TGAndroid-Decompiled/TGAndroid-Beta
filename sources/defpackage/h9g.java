package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
public final class h9g implements Handler.Callback {
    public final whe a;
    public final yi9 n;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public volatile boolean e = false;
    public final AtomicInteger f = new AtomicInteger(0);
    public boolean h = false;
    public final Object r = new Object();

    public h9g(Looper looper, whe wheVar) {
        this.a = wheVar;
        this.n = new yi9(looper, this);
    }

    public final void a(y75 y75Var) {
        ryh.h(y75Var);
        synchronized (this.r) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(y75Var)) {
                String valueOf = String.valueOf(y75Var);
                StringBuilder sb = new StringBuilder(valueOf.length() + 67);
                sb.append("registerConnectionFailedListener(): listener ");
                sb.append(valueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                arrayList.add(y75Var);
            }
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            x75 x75Var = (x75) message.obj;
            synchronized (this.r) {
                if (this.e && this.a.c() && this.b.contains(x75Var)) {
                    x75Var.onConnected(null);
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
