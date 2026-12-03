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
public final class kqd extends s35 {
    public static final ki6 H = new ki6("CastClient", null);
    public static final no I = new no("Cast.API_CXLESS", new nv5((byte) 13), fjd.a);
    public mld A;
    public final CastDevice B;
    public final HashMap C;
    public final HashMap D;
    public final btf E;
    public final List F;
    public byte G;
    public final dqd l;
    public le9 m;
    public boolean n;
    public boolean o;
    public TaskCompletionSource p;
    public TaskCompletionSource q;
    public final AtomicLong r;
    public final Object s;
    public final Object t;
    public js u;
    public String v;
    public double w;
    public boolean x;
    public int y;
    public int z;

    public kqd(Context context, he1 he1Var) {
        super(context, I, he1Var, r35.c);
        this.l = new dqd(this);
        this.s = new Object();
        this.t = new Object();
        this.F = DesugarCollections.synchronizedList(new ArrayList());
        this.E = he1Var.b;
        this.B = he1Var.a;
        this.C = new HashMap();
        this.D = new HashMap();
        this.r = new AtomicLong(0L);
        this.G = (byte) 1;
        j();
    }

    public static void f(kqd kqdVar, long j, int i) {
        TaskCompletionSource taskCompletionSource;
        synchronized (kqdVar.C) {
            HashMap hashMap = kqdVar.C;
            Long valueOf = Long.valueOf(j);
            taskCompletionSource = (TaskCompletionSource) hashMap.get(valueOf);
            kqdVar.C.remove(valueOf);
        }
        if (taskCompletionSource != null) {
            if (i == 0) {
                taskCompletionSource.setResult(null);
            } else {
                taskCompletionSource.setException(qxd.a(new Status(i, null, null, null)));
            }
        }
    }

    public static void g(kqd kqdVar, int i) {
        synchronized (kqdVar.t) {
            TaskCompletionSource taskCompletionSource = kqdVar.q;
            if (taskCompletionSource == null) {
                return;
            }
            if (i == 0) {
                taskCompletionSource.setResult(new Status(0, null, null, null));
            } else {
                taskCompletionSource.setException(qxd.a(new Status(i, null, null, null)));
            }
            kqdVar.q = null;
        }
    }

    public static Handler k(kqd kqdVar) {
        le9 le9Var = kqdVar.m;
        if (le9Var == null) {
            le9 le9Var2 = new le9(kqdVar.g, (byte) 3);
            kqdVar.m = le9Var2;
            return le9Var2;
        }
        return le9Var;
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
                taskCompletionSource.setException(qxd.a(new Status(i, null, null, null)));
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
