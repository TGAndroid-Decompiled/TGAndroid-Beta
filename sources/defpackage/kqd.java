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
public final class kqd extends q35 {
    public static final ii6 H = new ii6("CastClient", null);
    public static final mo I = new mo("Cast.API_CXLESS", new lv5((byte) 13), fjd.a);
    public mld A;
    public final CastDevice B;
    public final HashMap C;
    public final HashMap D;
    public final btf E;
    public final List F;
    public byte G;
    public final dqd l;
    public ke9 m;
    public boolean n;
    public boolean o;
    public TaskCompletionSource p;
    public TaskCompletionSource q;
    public final AtomicLong r;
    public final Object s;
    public final Object t;
    public is u;
    public String v;
    public double w;
    public boolean x;
    public int y;
    public int z;

    public kqd(Context context, ge1 ge1Var) {
        super(context, I, ge1Var, p35.c);
        this.l = new dqd(this);
        this.s = new Object();
        this.t = new Object();
        this.F = DesugarCollections.synchronizedList(new ArrayList());
        this.E = ge1Var.b;
        this.B = ge1Var.a;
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
        ke9 ke9Var = kqdVar.m;
        if (ke9Var == null) {
            ke9 ke9Var2 = new ke9(kqdVar.g, (byte) 3);
            kqdVar.m = ke9Var2;
            return ke9Var2;
        }
        return ke9Var;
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
