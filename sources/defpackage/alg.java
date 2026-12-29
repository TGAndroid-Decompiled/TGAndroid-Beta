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
public final class alg extends u75 {
    public static final zl6 H = new zl6("CastClient", null);
    public static final mp I = new mp("Cast.API_CXLESS", new sy5((byte) 13), ydg.a);
    public egg A;
    public final CastDevice B;
    public final HashMap C;
    public final HashMap D;
    public final oni E;
    public final List F;
    public byte G;
    public final skg l;
    public yi9 m;
    public boolean n;
    public boolean o;
    public TaskCompletionSource p;
    public TaskCompletionSource q;
    public final AtomicLong r;
    public final Object s;
    public final Object t;
    public ht u;
    public String v;
    public double w;
    public boolean x;
    public int y;
    public int z;

    public alg(Context context, xe1 xe1Var) {
        super(context, I, xe1Var, t75.c);
        this.l = new skg(this);
        this.s = new Object();
        this.t = new Object();
        this.F = DesugarCollections.synchronizedList(new ArrayList());
        this.E = xe1Var.b;
        this.B = xe1Var.a;
        this.C = new HashMap();
        this.D = new HashMap();
        this.r = new AtomicLong(0L);
        this.G = (byte) 1;
        j();
    }

    public static void f(alg algVar, long j, int i) {
        TaskCompletionSource taskCompletionSource;
        synchronized (algVar.C) {
            HashMap hashMap = algVar.C;
            Long valueOf = Long.valueOf(j);
            taskCompletionSource = (TaskCompletionSource) hashMap.get(valueOf);
            algVar.C.remove(valueOf);
        }
        if (taskCompletionSource != null) {
            if (i == 0) {
                taskCompletionSource.setResult(null);
            } else {
                taskCompletionSource.setException(rsg.a(new Status(i, null, null, null)));
            }
        }
    }

    public static void g(alg algVar, int i) {
        synchronized (algVar.t) {
            TaskCompletionSource taskCompletionSource = algVar.q;
            if (taskCompletionSource == null) {
                return;
            }
            if (i == 0) {
                taskCompletionSource.setResult(new Status(0, null, null, null));
            } else {
                taskCompletionSource.setException(rsg.a(new Status(i, null, null, null)));
            }
            algVar.q = null;
        }
    }

    public static Handler k(alg algVar) {
        yi9 yi9Var = algVar.m;
        if (yi9Var == null) {
            yi9 yi9Var2 = new yi9(algVar.g, (byte) 3);
            algVar.m = yi9Var2;
            return yi9Var2;
        }
        return yi9Var;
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
                taskCompletionSource.setException(rsg.a(new Status(i, null, null, null)));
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
