package defpackage;

import android.content.Context;
import android.os.Handler;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
public final class fyd extends n65 {
    public static final ql6 H = new ql6("CastClient", null);
    public static final ap I = new ap("Cast.API_CXLESS", new oy5((byte) 13), ard.a);
    public htd A;
    public final CastDevice B;
    public final HashMap C;
    public final HashMap D;
    public final w0g E;
    public final List F;
    public byte G;
    public final yxd l;
    public yj9 m;
    public boolean n;
    public boolean o;
    public TaskCompletionSource p;
    public TaskCompletionSource q;
    public final AtomicLong r;
    public final Object s;
    public final Object t;
    public vs u;
    public String v;
    public double w;
    public boolean x;
    public int y;
    public int z;

    public fyd(Context context, qe1 qe1Var) {
        super(context, I, qe1Var, m65.c);
        this.l = new yxd(this);
        this.s = new Object();
        this.t = new Object();
        this.F = DesugarCollections.synchronizedList(new ArrayList());
        this.E = qe1Var.b;
        this.B = qe1Var.a;
        this.C = new HashMap();
        this.D = new HashMap();
        this.r = new AtomicLong(0L);
        this.G = (byte) 1;
        j();
    }

    public static void f(fyd fydVar, long j, int i) {
        TaskCompletionSource taskCompletionSource;
        synchronized (fydVar.C) {
            HashMap hashMap = fydVar.C;
            Long valueOf = Long.valueOf(j);
            taskCompletionSource = (TaskCompletionSource) hashMap.get(valueOf);
            fydVar.C.remove(valueOf);
        }
        if (taskCompletionSource != null) {
            if (i == 0) {
                taskCompletionSource.setResult(null);
            } else {
                taskCompletionSource.setException(l5e.a(new Status(i, null, null, null)));
            }
        }
    }

    public static void g(fyd fydVar, int i) {
        synchronized (fydVar.t) {
            TaskCompletionSource taskCompletionSource = fydVar.q;
            if (taskCompletionSource == null) {
                return;
            }
            if (i == 0) {
                taskCompletionSource.setResult(new Status(0, null, null, null));
            } else {
                taskCompletionSource.setException(l5e.a(new Status(i, null, null, null)));
            }
            fydVar.q = null;
        }
    }

    public static Handler k(fyd fydVar) {
        yj9 yj9Var = fydVar.m;
        if (yj9Var == null) {
            yj9 yj9Var2 = new yj9(fydVar.g, (byte) 3);
            fydVar.m = yj9Var2;
            return yj9Var2;
        }
        return yj9Var;
    }

    public final void h() {
        H.b("removing all MessageReceivedCallbacks", new Object[0]);
        synchronized (this.D) {
            this.D.clear();
        }
    }

    public final void i(int i) {
        synchronized (this.s) {
            TaskCompletionSource taskCompletionSource = this.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setException(l5e.a(new Status(i, null, null, null)));
            }
            this.p = null;
        }
    }

    public final void j() {
        CastDevice castDevice = this.B;
        if (!castDevice.d(2048) && castDevice.d(4) && !castDevice.d(1)) {
            "Chromecast Audio".equals(castDevice.e);
        }
    }
}
