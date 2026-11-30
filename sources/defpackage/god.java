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
public final class god extends y15 {
    public static final rg6 H = new rg6("CastClient", null);
    public static final zn I = new zn("Cast.API_CXLESS", new ut5((byte) 13), dhd.a);
    public jjd A;
    public final CastDevice B;
    public final HashMap C;
    public final HashMap D;
    public final zqf E;
    public final List F;
    public byte G;
    public final znd l;
    public qc9 m;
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

    public god(Context context, id1 id1Var) {
        super(context, I, id1Var, x15.c);
        this.l = new znd(this);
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

    public static void f(god godVar, long j, int i) {
        TaskCompletionSource taskCompletionSource;
        synchronized (godVar.C) {
            HashMap hashMap = godVar.C;
            Long valueOf = Long.valueOf(j);
            taskCompletionSource = (TaskCompletionSource) hashMap.get(valueOf);
            godVar.C.remove(valueOf);
        }
        if (taskCompletionSource != null) {
            if (i == 0) {
                taskCompletionSource.setResult(null);
            } else {
                taskCompletionSource.setException(nvd.a(new Status(i, null, null, null)));
            }
        }
    }

    public static void g(god godVar, int i) {
        synchronized (godVar.t) {
            TaskCompletionSource taskCompletionSource = godVar.q;
            if (taskCompletionSource == null) {
                return;
            }
            if (i == 0) {
                taskCompletionSource.setResult(new Status(0, null, null, null));
            } else {
                taskCompletionSource.setException(nvd.a(new Status(i, null, null, null)));
            }
            godVar.q = null;
        }
    }

    public static Handler k(god godVar) {
        qc9 qc9Var = godVar.m;
        if (qc9Var == null) {
            qc9 qc9Var2 = new qc9(godVar.g, (byte) 3);
            godVar.m = qc9Var2;
            return qc9Var2;
        }
        return qc9Var;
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
                taskCompletionSource.setException(nvd.a(new Status(i, null, null, null)));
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
