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
public final class omd extends e15 {
    public static final mf6 H = new mf6("CastClient", null);
    public static final yn I = new yn("Cast.API_CXLESS", new rs5((byte) 13), lfd.a);
    public rhd A;
    public final CastDevice B;
    public final HashMap C;
    public final HashMap D;
    public final hpf E;
    public final List F;
    public byte G;
    public final hmd l;
    public jb9 m;
    public boolean n;
    public boolean o;
    public TaskCompletionSource p;
    public TaskCompletionSource q;
    public final AtomicLong r;
    public final Object s;
    public final Object t;
    public wr u;
    public String v;
    public double w;
    public boolean x;
    public int y;
    public int z;

    public omd(Context context, id1 id1Var) {
        super(context, I, id1Var, d15.c);
        this.l = new hmd(this);
        this.s = new Object();
        this.t = new Object();
        this.F = DesugarCollections.synchronizedList(new ArrayList());
        this.E = id1Var.b;
        this.B = id1Var.a;
        this.C = new HashMap();
        this.D = new HashMap();
        this.r = new AtomicLong(0L);
        this.G = (byte) 1;
        j();
    }

    public static void f(omd omdVar, long j, int i) {
        TaskCompletionSource taskCompletionSource;
        synchronized (omdVar.C) {
            HashMap hashMap = omdVar.C;
            Long valueOf = Long.valueOf(j);
            taskCompletionSource = (TaskCompletionSource) hashMap.get(valueOf);
            omdVar.C.remove(valueOf);
        }
        if (taskCompletionSource != null) {
            if (i == 0) {
                taskCompletionSource.setResult(null);
            } else {
                taskCompletionSource.setException(ptd.a(new Status(i, null, null, null)));
            }
        }
    }

    public static void g(omd omdVar, int i) {
        synchronized (omdVar.t) {
            TaskCompletionSource taskCompletionSource = omdVar.q;
            if (taskCompletionSource == null) {
                return;
            }
            if (i == 0) {
                taskCompletionSource.setResult(new Status(0, null, null, null));
            } else {
                taskCompletionSource.setException(ptd.a(new Status(i, null, null, null)));
            }
            omdVar.q = null;
        }
    }

    public static Handler k(omd omdVar) {
        jb9 jb9Var = omdVar.m;
        if (jb9Var == null) {
            jb9 jb9Var2 = new jb9(omdVar.g, (byte) 3);
            omdVar.m = jb9Var2;
            return jb9Var2;
        }
        return jb9Var;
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
                taskCompletionSource.setException(ptd.a(new Status(i, null, null, null)));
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
