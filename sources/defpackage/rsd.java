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
public final class rsd extends k55 {
    public static final dk6 H = new dk6("CastClient", null);
    public static final zo I = new zo("Cast.API_CXLESS", new cx5((byte) 13), mld.a);
    public tnd A;
    public final CastDevice B;
    public final HashMap C;
    public final HashMap D;
    public final ivf E;
    public final List F;
    public byte G;
    public final ksd l;
    public vg9 m;
    public boolean n;
    public boolean o;
    public TaskCompletionSource p;
    public TaskCompletionSource q;
    public final AtomicLong r;
    public final Object s;
    public final Object t;
    public us u;
    public String v;
    public double w;
    public boolean x;
    public int y;
    public int z;

    public rsd(Context context, qe1 qe1Var) {
        super(context, I, qe1Var, j55.c);
        this.l = new ksd(this);
        this.s = new Object();
        this.t = new Object();
        this.F = DesugarCollections.synchronizedList(new ArrayList());
        this.E = qe1Var.b;
        this.B = qe1Var.a;
        this.C = new HashMap();
        this.D = new HashMap();
        this.r = new AtomicLong(0L);
        this.G = (byte) 1;
        j();
    }

    public static void f(rsd rsdVar, long j, int i) {
        TaskCompletionSource taskCompletionSource;
        synchronized (rsdVar.C) {
            HashMap hashMap = rsdVar.C;
            Long valueOf = Long.valueOf(j);
            taskCompletionSource = (TaskCompletionSource) hashMap.get(valueOf);
            rsdVar.C.remove(valueOf);
        }
        if (taskCompletionSource != null) {
            if (i == 0) {
                taskCompletionSource.setResult(null);
            } else {
                taskCompletionSource.setException(wzd.a(new Status(i, null, null, null)));
            }
        }
    }

    public static void g(rsd rsdVar, int i) {
        synchronized (rsdVar.t) {
            TaskCompletionSource taskCompletionSource = rsdVar.q;
            if (taskCompletionSource == null) {
                return;
            }
            if (i == 0) {
                taskCompletionSource.setResult(new Status(0, null, null, null));
            } else {
                taskCompletionSource.setException(wzd.a(new Status(i, null, null, null)));
            }
            rsdVar.q = null;
        }
    }

    public static Handler k(rsd rsdVar) {
        vg9 vg9Var = rsdVar.m;
        if (vg9Var == null) {
            vg9 vg9Var2 = new vg9(rsdVar.g, (byte) 3);
            rsdVar.m = vg9Var2;
            return vg9Var2;
        }
        return vg9Var;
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
                taskCompletionSource.setException(wzd.a(new Status(i, null, null, null)));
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
