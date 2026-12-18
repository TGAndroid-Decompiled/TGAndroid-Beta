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
public final class c5e extends ta5 {
    public static final jq6 H = new jq6("CastClient", null);
    public static final bp I = new bp("Cast.API_CXLESS", new g36((byte) 13), cyd.a);
    public h0e A;
    public final CastDevice B;
    public final HashMap C;
    public final HashMap D;
    public final u7g E;
    public final List F;
    public byte G;
    public final v4e l;
    public yo9 m;
    public boolean n;
    public boolean o;
    public TaskCompletionSource p;
    public TaskCompletionSource q;
    public final AtomicLong r;
    public final Object s;
    public final Object t;
    public ws u;
    public String v;
    public double w;
    public boolean x;
    public int y;
    public int z;

    public c5e(Context context, lf1 lf1Var) {
        super(context, I, lf1Var, sa5.c);
        this.l = new v4e(this);
        this.s = new Object();
        this.t = new Object();
        this.F = DesugarCollections.synchronizedList(new ArrayList());
        this.E = lf1Var.b;
        this.B = lf1Var.a;
        this.C = new HashMap();
        this.D = new HashMap();
        this.r = new AtomicLong(0L);
        this.G = (byte) 1;
        j();
    }

    public static void f(c5e c5eVar, long j, int i) {
        TaskCompletionSource taskCompletionSource;
        synchronized (c5eVar.C) {
            HashMap hashMap = c5eVar.C;
            Long valueOf = Long.valueOf(j);
            taskCompletionSource = (TaskCompletionSource) hashMap.get(valueOf);
            c5eVar.C.remove(valueOf);
        }
        if (taskCompletionSource != null) {
            if (i == 0) {
                taskCompletionSource.setResult(null);
            } else {
                taskCompletionSource.setException(nce.a(new Status(i, null, null, null)));
            }
        }
    }

    public static void g(c5e c5eVar, int i) {
        synchronized (c5eVar.t) {
            TaskCompletionSource taskCompletionSource = c5eVar.q;
            if (taskCompletionSource == null) {
                return;
            }
            if (i == 0) {
                taskCompletionSource.setResult(new Status(0, null, null, null));
            } else {
                taskCompletionSource.setException(nce.a(new Status(i, null, null, null)));
            }
            c5eVar.q = null;
        }
    }

    public static Handler k(c5e c5eVar) {
        yo9 yo9Var = c5eVar.m;
        if (yo9Var == null) {
            yo9 yo9Var2 = new yo9(c5eVar.g, (byte) 3);
            c5eVar.m = yo9Var2;
            return yo9Var2;
        }
        return yo9Var;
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
                taskCompletionSource.setException(nce.a(new Status(i, null, null, null)));
            }
            this.p = null;
        }
    }

    public final void j() {
        CastDevice castDevice = this.B;
        if (!castDevice.c(2048) && castDevice.c(4) && !castDevice.c(1)) {
            "Chromecast Audio".equals(castDevice.e);
        }
    }
}
