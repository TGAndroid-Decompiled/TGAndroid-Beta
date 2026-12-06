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
public final class fsd extends g45 {
    public static final zi6 H = new zi6("CastClient", null);
    public static final so I = new so("Cast.API_CXLESS", new aw5((byte) 13), ald.a);
    public hnd A;
    public final CastDevice B;
    public final HashMap C;
    public final HashMap D;
    public final xuf E;
    public final List F;
    public byte G;
    public final yrd l;
    public ag9 m;
    public boolean n;
    public boolean o;
    public TaskCompletionSource p;
    public TaskCompletionSource q;
    public final AtomicLong r;
    public final Object s;
    public final Object t;
    public os u;
    public String v;
    public double w;
    public boolean x;
    public int y;
    public int z;

    public fsd(Context context, me1 me1Var) {
        super(context, I, me1Var, f45.c);
        this.l = new yrd(this);
        this.s = new Object();
        this.t = new Object();
        this.F = DesugarCollections.synchronizedList(new ArrayList());
        this.E = me1Var.b;
        this.B = me1Var.a;
        this.C = new HashMap();
        this.D = new HashMap();
        this.r = new AtomicLong(0L);
        this.G = (byte) 1;
        j();
    }

    public static void f(fsd fsdVar, long j, int i) {
        TaskCompletionSource taskCompletionSource;
        synchronized (fsdVar.C) {
            HashMap hashMap = fsdVar.C;
            Long valueOf = Long.valueOf(j);
            taskCompletionSource = (TaskCompletionSource) hashMap.get(valueOf);
            fsdVar.C.remove(valueOf);
        }
        if (taskCompletionSource != null) {
            if (i == 0) {
                taskCompletionSource.setResult(null);
            } else {
                taskCompletionSource.setException(kzd.a(new Status(i, null, null, null)));
            }
        }
    }

    public static void g(fsd fsdVar, int i) {
        synchronized (fsdVar.t) {
            TaskCompletionSource taskCompletionSource = fsdVar.q;
            if (taskCompletionSource == null) {
                return;
            }
            if (i == 0) {
                taskCompletionSource.setResult(new Status(0, null, null, null));
            } else {
                taskCompletionSource.setException(kzd.a(new Status(i, null, null, null)));
            }
            fsdVar.q = null;
        }
    }

    public static Handler k(fsd fsdVar) {
        ag9 ag9Var = fsdVar.m;
        if (ag9Var == null) {
            ag9 ag9Var2 = new ag9(fsdVar.g, (byte) 3);
            fsdVar.m = ag9Var2;
            return ag9Var2;
        }
        return ag9Var;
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
                taskCompletionSource.setException(kzd.a(new Status(i, null, null, null)));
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
