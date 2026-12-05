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
public final class asd extends a45 {
    public static final ui6 H = new ui6("CastClient", null);
    public static final no I = new no("Cast.API_CXLESS", new vv5((byte) 13), vkd.a);
    public cnd A;
    public final CastDevice B;
    public final HashMap C;
    public final HashMap D;
    public final ruf E;
    public final List F;
    public byte G;
    public final trd l;
    public qf9 m;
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

    public asd(Context context, he1 he1Var) {
        super(context, I, he1Var, z35.c);
        this.l = new trd(this);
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

    public static void f(asd asdVar, long j, int i) {
        TaskCompletionSource taskCompletionSource;
        synchronized (asdVar.C) {
            HashMap hashMap = asdVar.C;
            Long valueOf = Long.valueOf(j);
            taskCompletionSource = (TaskCompletionSource) hashMap.get(valueOf);
            asdVar.C.remove(valueOf);
        }
        if (taskCompletionSource != null) {
            if (i == 0) {
                taskCompletionSource.setResult(null);
            } else {
                taskCompletionSource.setException(gzd.a(new Status(i, null, null, null)));
            }
        }
    }

    public static void g(asd asdVar, int i) {
        synchronized (asdVar.t) {
            TaskCompletionSource taskCompletionSource = asdVar.q;
            if (taskCompletionSource == null) {
                return;
            }
            if (i == 0) {
                taskCompletionSource.setResult(new Status(0, null, null, null));
            } else {
                taskCompletionSource.setException(gzd.a(new Status(i, null, null, null)));
            }
            asdVar.q = null;
        }
    }

    public static Handler k(asd asdVar) {
        qf9 qf9Var = asdVar.m;
        if (qf9Var == null) {
            qf9 qf9Var2 = new qf9(asdVar.g, (byte) 3);
            asdVar.m = qf9Var2;
            return qf9Var2;
        }
        return qf9Var;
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
                taskCompletionSource.setException(gzd.a(new Status(i, null, null, null)));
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
