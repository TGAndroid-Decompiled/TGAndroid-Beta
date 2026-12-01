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
public final class kpd extends x25 {
    public static final ph6 H = new ph6("CastClient", null);
    public static final yn I = new yn("Cast.API_CXLESS", new su5((byte) 13), gid.a);
    public mkd A;
    public final CastDevice B;
    public final HashMap C;
    public final HashMap D;
    public final bsf E;
    public final List F;
    public byte G;
    public final dpd l;
    public ud9 m;
    public boolean n;
    public boolean o;
    public TaskCompletionSource p;
    public TaskCompletionSource q;
    public final AtomicLong r;
    public final Object s;
    public final Object t;
    public vr u;
    public String v;
    public double w;
    public boolean x;
    public int y;
    public int z;

    public kpd(Context context, ud1 ud1Var) {
        super(context, I, ud1Var, w25.c);
        this.l = new dpd(this);
        this.s = new Object();
        this.t = new Object();
        this.F = DesugarCollections.synchronizedList(new ArrayList());
        this.E = ud1Var.b;
        this.B = ud1Var.a;
        this.C = new HashMap();
        this.D = new HashMap();
        this.r = new AtomicLong(0L);
        this.G = (byte) 1;
        j();
    }

    public static void f(kpd kpdVar, long j, int i) {
        TaskCompletionSource taskCompletionSource;
        synchronized (kpdVar.C) {
            HashMap hashMap = kpdVar.C;
            Long valueOf = Long.valueOf(j);
            taskCompletionSource = (TaskCompletionSource) hashMap.get(valueOf);
            kpdVar.C.remove(valueOf);
        }
        if (taskCompletionSource != null) {
            if (i == 0) {
                taskCompletionSource.setResult(null);
            } else {
                taskCompletionSource.setException(qwd.a(new Status(i, null, null, null)));
            }
        }
    }

    public static void g(kpd kpdVar, int i) {
        synchronized (kpdVar.t) {
            TaskCompletionSource taskCompletionSource = kpdVar.q;
            if (taskCompletionSource == null) {
                return;
            }
            if (i == 0) {
                taskCompletionSource.setResult(new Status(0, null, null, null));
            } else {
                taskCompletionSource.setException(qwd.a(new Status(i, null, null, null)));
            }
            kpdVar.q = null;
        }
    }

    public static Handler k(kpd kpdVar) {
        ud9 ud9Var = kpdVar.m;
        if (ud9Var == null) {
            ud9 ud9Var2 = new ud9(kpdVar.g, (byte) 3);
            kpdVar.m = ud9Var2;
            return ud9Var2;
        }
        return ud9Var;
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
                taskCompletionSource.setException(qwd.a(new Status(i, null, null, null)));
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
