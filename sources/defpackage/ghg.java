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
public final class ghg extends t75 {
    public static final el6 H = new el6("CastClient", null);
    public static final mp I = new mp("Cast.API_CXLESS", new ry5((byte) 13), eag.a);
    public kcg A;
    public final CastDevice B;
    public final HashMap C;
    public final HashMap D;
    public final uji E;
    public final List F;
    public byte G;
    public final ygg l;
    public gh9 m;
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

    public ghg(Context context, we1 we1Var) {
        super(context, I, we1Var, s75.c);
        this.l = new ygg(this);
        this.s = new Object();
        this.t = new Object();
        this.F = DesugarCollections.synchronizedList(new ArrayList());
        this.E = we1Var.b;
        this.B = we1Var.a;
        this.C = new HashMap();
        this.D = new HashMap();
        this.r = new AtomicLong(0L);
        this.G = (byte) 1;
        j();
    }

    public static void f(ghg ghgVar, long j, int i) {
        TaskCompletionSource taskCompletionSource;
        synchronized (ghgVar.C) {
            HashMap hashMap = ghgVar.C;
            Long valueOf = Long.valueOf(j);
            taskCompletionSource = (TaskCompletionSource) hashMap.get(valueOf);
            ghgVar.C.remove(valueOf);
        }
        if (taskCompletionSource != null) {
            if (i == 0) {
                taskCompletionSource.setResult(null);
            } else {
                taskCompletionSource.setException(bpg.a(new Status(i, null, null, null)));
            }
        }
    }

    public static void g(ghg ghgVar, int i) {
        synchronized (ghgVar.t) {
            TaskCompletionSource taskCompletionSource = ghgVar.q;
            if (taskCompletionSource == null) {
                return;
            }
            if (i == 0) {
                taskCompletionSource.setResult(new Status(0, null, null, null));
            } else {
                taskCompletionSource.setException(bpg.a(new Status(i, null, null, null)));
            }
            ghgVar.q = null;
        }
    }

    public static Handler k(ghg ghgVar) {
        gh9 gh9Var = ghgVar.m;
        if (gh9Var == null) {
            gh9 gh9Var2 = new gh9(ghgVar.g, (byte) 3);
            ghgVar.m = gh9Var2;
            return gh9Var2;
        }
        return gh9Var;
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
                taskCompletionSource.setException(bpg.a(new Status(i, null, null, null)));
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
