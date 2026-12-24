package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
public final class hmd implements Handler.Callback {
    public final dgd a;
    public final yj9 n;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public volatile boolean e = false;
    public final AtomicInteger f = new AtomicInteger(0);
    public boolean h = false;
    public final Object r = new Object();

    public hmd(Looper looper, dgd dgdVar) {
        this.a = dgdVar;
        this.n = new yj9(looper, this);
    }

    public final void a(r65 r65Var) {
        saf.h(r65Var);
        synchronized (this.r) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(r65Var)) {
                String valueOf = String.valueOf(r65Var);
                StringBuilder sb = new StringBuilder(valueOf.length() + 67);
                sb.append("registerConnectionFailedListener(): listener ");
                sb.append(valueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                arrayList.add(r65Var);
            }
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            q65 q65Var = (q65) message.obj;
            synchronized (this.r) {
                if (this.e && this.a.a() && this.b.contains(q65Var)) {
                    q65Var.onConnected(null);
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
