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
public final class psg extends z45 {
    public static final ii6 H = new ii6("CastClient", null);
    public static final op I = new op("Cast.API_CXLESS", new iv5((byte) 13), nlg.a);
    public tng A;
    public final CastDevice B;
    public final HashMap C;
    public final HashMap D;
    public final zui E;
    public final List F;
    public byte G;
    public final isg l;
    public od9 m;
    public boolean n;
    public boolean o;
    public TaskCompletionSource p;
    public TaskCompletionSource q;
    public final AtomicLong r;
    public final Object s;
    public final Object t;
    public kt u;
    public String v;
    public double w;
    public boolean x;
    public int y;
    public int z;

    public psg(Context context, ie1 ie1Var) {
        super(context, I, ie1Var, y45.c);
        this.l = new isg(this);
        this.s = new Object();
        this.t = new Object();
        this.F = DesugarCollections.synchronizedList(new ArrayList());
        this.E = ie1Var.b;
        this.B = ie1Var.a;
        this.C = new HashMap();
        this.D = new HashMap();
        this.r = new AtomicLong(0L);
        this.G = (byte) 1;
        j();
    }

    public static void f(psg psgVar, long j, int i) {
        TaskCompletionSource taskCompletionSource;
        synchronized (psgVar.C) {
            HashMap hashMap = psgVar.C;
            Long valueOf = Long.valueOf(j);
            taskCompletionSource = (TaskCompletionSource) hashMap.get(valueOf);
            psgVar.C.remove(valueOf);
        }
        if (taskCompletionSource != null) {
            if (i == 0) {
                taskCompletionSource.setResult(null);
            } else {
                taskCompletionSource.setException(j0h.a(new Status(i, null, null, null)));
            }
        }
    }

    public static void g(psg psgVar, int i) {
        synchronized (psgVar.t) {
            TaskCompletionSource taskCompletionSource = psgVar.q;
            if (taskCompletionSource == null) {
                return;
            }
            if (i == 0) {
                taskCompletionSource.setResult(new Status(0, null, null, null));
            } else {
                taskCompletionSource.setException(j0h.a(new Status(i, null, null, null)));
            }
            psgVar.q = null;
        }
    }

    public static Handler k(psg psgVar) {
        od9 od9Var = psgVar.m;
        if (od9Var == null) {
            od9 od9Var2 = new od9(psgVar.g, (byte) 3);
            psgVar.m = od9Var2;
            return od9Var2;
        }
        return od9Var;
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
                taskCompletionSource.setException(j0h.a(new Status(i, null, null, null)));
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
