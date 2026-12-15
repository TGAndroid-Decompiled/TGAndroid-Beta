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
public final class uud extends d65 {
    public static final cl6 H = new cl6("CastClient", null);
    public static final ap I = new ap("Cast.API_CXLESS", new by5((byte) 13), qnd.a);
    public xpd A;
    public final CastDevice B;
    public final HashMap C;
    public final HashMap D;
    public final mxf E;
    public final List F;
    public byte G;
    public final nud l;
    public bi9 m;
    public boolean n;
    public boolean o;
    public TaskCompletionSource p;
    public TaskCompletionSource q;
    public final AtomicLong r;
    public final Object s;
    public final Object t;
    public vs u;
    public String v;
    public double w;
    public boolean x;
    public int y;
    public int z;

    public uud(Context context, ue1 ue1Var) {
        super(context, I, ue1Var, c65.c);
        this.l = new nud(this);
        this.s = new Object();
        this.t = new Object();
        this.F = DesugarCollections.synchronizedList(new ArrayList());
        this.E = ue1Var.b;
        this.B = ue1Var.a;
        this.C = new HashMap();
        this.D = new HashMap();
        this.r = new AtomicLong(0L);
        this.G = (byte) 1;
        j();
    }

    public static void f(uud uudVar, long j, int i) {
        TaskCompletionSource taskCompletionSource;
        synchronized (uudVar.C) {
            HashMap hashMap = uudVar.C;
            Long valueOf = Long.valueOf(j);
            taskCompletionSource = (TaskCompletionSource) hashMap.get(valueOf);
            uudVar.C.remove(valueOf);
        }
        if (taskCompletionSource != null) {
            if (i == 0) {
                taskCompletionSource.setResult(null);
            } else {
                taskCompletionSource.setException(b2e.a(new Status(i, null, null, null)));
            }
        }
    }

    public static void g(uud uudVar, int i) {
        synchronized (uudVar.t) {
            TaskCompletionSource taskCompletionSource = uudVar.q;
            if (taskCompletionSource == null) {
                return;
            }
            if (i == 0) {
                taskCompletionSource.setResult(new Status(0, null, null, null));
            } else {
                taskCompletionSource.setException(b2e.a(new Status(i, null, null, null)));
            }
            uudVar.q = null;
        }
    }

    public static Handler k(uud uudVar) {
        bi9 bi9Var = uudVar.m;
        if (bi9Var == null) {
            bi9 bi9Var2 = new bi9(uudVar.g, (byte) 3);
            uudVar.m = bi9Var2;
            return bi9Var2;
        }
        return bi9Var;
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
                taskCompletionSource.setException(b2e.a(new Status(i, null, null, null)));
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
