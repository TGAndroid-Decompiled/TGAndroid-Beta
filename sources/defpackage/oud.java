package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
public final class oud implements Handler.Callback {
    public final kc5 a;
    public final rp9 n;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public volatile boolean e = false;
    public final AtomicInteger f = new AtomicInteger(0);
    public boolean h = false;
    public final Object r = new Object();

    public oud(Looper looper, kc5 kc5Var) {
        this.a = kc5Var;
        this.n = new rp9(looper, this);
    }

    public final void a(cc5 cc5Var) {
        rjf.h(cc5Var);
        synchronized (this.r) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(cc5Var)) {
                String valueOf = String.valueOf(cc5Var);
                StringBuilder sb = new StringBuilder(valueOf.length() + 67);
                sb.append("registerConnectionFailedListener(): listener ");
                sb.append(valueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                arrayList.add(cc5Var);
            }
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            bc5 bc5Var = (bc5) message.obj;
            synchronized (this.r) {
                if (this.e && this.a.a() && this.b.contains(bc5Var)) {
                    bc5Var.onConnected(null);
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
