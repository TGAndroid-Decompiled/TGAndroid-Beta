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
public final class i6e extends yb5 {
    public static final pr6 H = new pr6("CastClient", null);
    public static final bq I = new bq("Cast.API_CXLESS", new k46((byte) 13), hzd.a);
    public m1e A;
    public final CastDevice B;
    public final HashMap C;
    public final HashMap D;
    public final x8g E;
    public final List F;
    public byte G;
    public final b6e l;
    public rp9 m;
    public boolean n;
    public boolean o;
    public TaskCompletionSource p;
    public TaskCompletionSource q;
    public final AtomicLong r;
    public final Object s;
    public final Object t;
    public xt u;
    public String v;
    public double w;
    public boolean x;
    public int y;
    public int z;

    public i6e(Context context, jg1 jg1Var) {
        super(context, I, jg1Var, xb5.c);
        this.l = new b6e(this);
        this.s = new Object();
        this.t = new Object();
        this.F = DesugarCollections.synchronizedList(new ArrayList());
        this.E = jg1Var.b;
        this.B = jg1Var.a;
        this.C = new HashMap();
        this.D = new HashMap();
        this.r = new AtomicLong(0L);
        this.G = (byte) 1;
        j();
    }

    public static void f(i6e i6eVar, long j, int i) {
        TaskCompletionSource taskCompletionSource;
        synchronized (i6eVar.C) {
            HashMap hashMap = i6eVar.C;
            Long valueOf = Long.valueOf(j);
            taskCompletionSource = (TaskCompletionSource) hashMap.get(valueOf);
            i6eVar.C.remove(valueOf);
        }
        if (taskCompletionSource != null) {
            if (i == 0) {
                taskCompletionSource.setResult(null);
            } else {
                taskCompletionSource.setException(aee.a(new Status(i, null, null, null)));
            }
        }
    }

    public static void g(i6e i6eVar, int i) {
        synchronized (i6eVar.t) {
            TaskCompletionSource taskCompletionSource = i6eVar.q;
            if (taskCompletionSource == null) {
                return;
            }
            if (i == 0) {
                taskCompletionSource.setResult(new Status(0, null, null, null));
            } else {
                taskCompletionSource.setException(aee.a(new Status(i, null, null, null)));
            }
            i6eVar.q = null;
        }
    }

    public static Handler k(i6e i6eVar) {
        rp9 rp9Var = i6eVar.m;
        if (rp9Var == null) {
            rp9 rp9Var2 = new rp9(i6eVar.g, (byte) 3);
            i6eVar.m = rp9Var2;
            return rp9Var2;
        }
        return rp9Var;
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
                taskCompletionSource.setException(aee.a(new Status(i, null, null, null)));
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
