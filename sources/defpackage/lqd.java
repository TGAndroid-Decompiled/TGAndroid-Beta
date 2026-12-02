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
public final class lqd extends r35 {
    public static final ji6 H = new ji6("CastClient", null);
    public static final mo I = new mo("Cast.API_CXLESS", new mv5((byte) 13), gjd.a);
    public nld A;
    public final CastDevice B;
    public final HashMap C;
    public final HashMap D;
    public final ctf E;
    public final List F;
    public byte G;
    public final eqd l;
    public le9 m;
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

    public lqd(Context context, ge1 ge1Var) {
        super(context, I, ge1Var, q35.c);
        this.l = new eqd(this);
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

    public static void f(lqd lqdVar, long j, int i) {
        TaskCompletionSource taskCompletionSource;
        synchronized (lqdVar.C) {
            HashMap hashMap = lqdVar.C;
            Long valueOf = Long.valueOf(j);
            taskCompletionSource = (TaskCompletionSource) hashMap.get(valueOf);
            lqdVar.C.remove(valueOf);
        }
        if (taskCompletionSource != null) {
            if (i == 0) {
                taskCompletionSource.setResult(null);
            } else {
                taskCompletionSource.setException(rxd.a(new Status(i, null, null, null)));
            }
        }
    }

    public static void g(lqd lqdVar, int i) {
        synchronized (lqdVar.t) {
            TaskCompletionSource taskCompletionSource = lqdVar.q;
            if (taskCompletionSource == null) {
                return;
            }
            if (i == 0) {
                taskCompletionSource.setResult(new Status(0, null, null, null));
            } else {
                taskCompletionSource.setException(rxd.a(new Status(i, null, null, null)));
            }
            lqdVar.q = null;
        }
    }

    public static Handler k(lqd lqdVar) {
        le9 le9Var = lqdVar.m;
        if (le9Var == null) {
            le9 le9Var2 = new le9(lqdVar.g, (byte) 3);
            lqdVar.m = le9Var2;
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
                taskCompletionSource.setException(rxd.a(new Status(i, null, null, null)));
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
