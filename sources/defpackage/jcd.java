package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
public final class jcd implements Handler.Callback {
    public final du8 a;
    public final qc9 n;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public volatile boolean e = false;
    public final AtomicInteger f = new AtomicInteger(0);
    public boolean h = false;
    public final Object r = new Object();

    public jcd(Looper looper, du8 du8Var) {
        this.a = du8Var;
        this.n = new qc9(looper, this);
    }

    public final void a(c25 c25Var) {
        r0f.h(c25Var);
        synchronized (this.r) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(c25Var)) {
                String valueOf = String.valueOf(c25Var);
                StringBuilder sb = new StringBuilder(valueOf.length() + 67);
                sb.append("registerConnectionFailedListener(): listener ");
                sb.append(valueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                arrayList.add(c25Var);
            }
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            b25 b25Var = (b25) message.obj;
            synchronized (this.r) {
                if (this.e && this.a.l() && this.b.contains(b25Var)) {
                    b25Var.onConnected(null);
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
