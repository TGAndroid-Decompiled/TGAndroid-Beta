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
public final class r7e extends bc5 {
    public static final sr6 H = new sr6("CastClient", null);
    public static final bq I = new bq("Cast.API_CXLESS", new n46((byte) 13), q0e.a);
    public v2e A;
    public final CastDevice B;
    public final HashMap C;
    public final HashMap D;
    public final gag E;
    public final List F;
    public byte G;
    public final k7e l;
    public rq9 m;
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

    public r7e(Context context, lg1 lg1Var) {
        super(context, I, lg1Var, ac5.c);
        this.l = new k7e(this);
        this.s = new Object();
        this.t = new Object();
        this.F = DesugarCollections.synchronizedList(new ArrayList());
        this.E = lg1Var.b;
        this.B = lg1Var.a;
        this.C = new HashMap();
        this.D = new HashMap();
        this.r = new AtomicLong(0L);
        this.G = (byte) 1;
        j();
    }

    public static void f(r7e r7eVar, long j, int i) {
        TaskCompletionSource taskCompletionSource;
        synchronized (r7eVar.C) {
            HashMap hashMap = r7eVar.C;
            Long valueOf = Long.valueOf(j);
            taskCompletionSource = (TaskCompletionSource) hashMap.get(valueOf);
            r7eVar.C.remove(valueOf);
        }
        if (taskCompletionSource != null) {
            if (i == 0) {
                taskCompletionSource.setResult(null);
            } else {
                taskCompletionSource.setException(efe.a(new Status(i, null, null, null)));
            }
        }
    }

    public static void g(r7e r7eVar, int i) {
        synchronized (r7eVar.t) {
            TaskCompletionSource taskCompletionSource = r7eVar.q;
            if (taskCompletionSource == null) {
                return;
            }
            if (i == 0) {
                taskCompletionSource.setResult(new Status(0, null, null, null));
            } else {
                taskCompletionSource.setException(efe.a(new Status(i, null, null, null)));
            }
            r7eVar.q = null;
        }
    }

    public static Handler k(r7e r7eVar) {
        rq9 rq9Var = r7eVar.m;
        if (rq9Var == null) {
            rq9 rq9Var2 = new rq9(r7eVar.g, (byte) 3);
            r7eVar.m = rq9Var2;
            return rq9Var2;
        }
        return rq9Var;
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
                taskCompletionSource.setException(efe.a(new Status(i, null, null, null)));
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
