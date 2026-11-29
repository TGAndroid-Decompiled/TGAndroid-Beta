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
public final class and extends z15 {
    public static final hg6 H = new hg6("CastClient", null);
    public static final ap I = new ap("Cast.API_CXLESS", new mt5((byte) 13), xfd.a);
    public did A;
    public final CastDevice B;
    public final HashMap C;
    public final HashMap D;
    public final tpf E;
    public final List F;
    public byte G;
    public final tmd l;
    public tb9 m;
    public boolean n;
    public boolean o;
    public TaskCompletionSource p;
    public TaskCompletionSource q;
    public final AtomicLong r;
    public final Object s;
    public final Object t;
    public ws u;
    public String v;
    public double w;
    public boolean x;
    public int y;
    public int z;

    public and(Context context, he1 he1Var) {
        super(context, I, he1Var, y15.c);
        this.l = new tmd(this);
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

    public static void f(and andVar, long j, int i) {
        TaskCompletionSource taskCompletionSource;
        synchronized (andVar.C) {
            HashMap hashMap = andVar.C;
            Long valueOf = Long.valueOf(j);
            taskCompletionSource = (TaskCompletionSource) hashMap.get(valueOf);
            andVar.C.remove(valueOf);
        }
        if (taskCompletionSource != null) {
            if (i == 0) {
                taskCompletionSource.setResult(null);
            } else {
                taskCompletionSource.setException(gud.a(new Status(i, null, null, null)));
            }
        }
    }

    public static void g(and andVar, int i) {
        synchronized (andVar.t) {
            TaskCompletionSource taskCompletionSource = andVar.q;
            if (taskCompletionSource == null) {
                return;
            }
            if (i == 0) {
                taskCompletionSource.setResult(new Status(0, null, null, null));
            } else {
                taskCompletionSource.setException(gud.a(new Status(i, null, null, null)));
            }
            andVar.q = null;
        }
    }

    public static Handler k(and andVar) {
        tb9 tb9Var = andVar.m;
        if (tb9Var == null) {
            tb9 tb9Var2 = new tb9(andVar.g, (byte) 3);
            andVar.m = tb9Var2;
            return tb9Var2;
        }
        return tb9Var;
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
                taskCompletionSource.setException(gud.a(new Status(i, null, null, null)));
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
