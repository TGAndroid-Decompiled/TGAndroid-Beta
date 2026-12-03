package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
public final class led implements Handler.Callback {
    public final xc9 a;
    public final ke9 n;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public volatile boolean e = false;
    public final AtomicInteger f = new AtomicInteger(0);
    public boolean h = false;
    public final Object r = new Object();

    public led(Looper looper, xc9 xc9Var) {
        this.a = xc9Var;
        this.n = new ke9(looper, this);
    }

    public final void a(u35 u35Var) {
        u2f.h(u35Var);
        synchronized (this.r) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(u35Var)) {
                String valueOf = String.valueOf(u35Var);
                StringBuilder sb = new StringBuilder(valueOf.length() + 67);
                sb.append("registerConnectionFailedListener(): listener ");
                sb.append(valueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                arrayList.add(u35Var);
            }
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            t35 t35Var = (t35) message.obj;
            synchronized (this.r) {
                if (this.e && this.a.p() && this.b.contains(t35Var)) {
                    t35Var.onConnected(null);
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
