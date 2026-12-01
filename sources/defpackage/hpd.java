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
public final class hpd extends w25 {
    public static final oh6 H = new oh6("CastClient", null);
    public static final yn I = new yn("Cast.API_CXLESS", new ru5((byte) 13), did.a);
    public jkd A;
    public final CastDevice B;
    public final HashMap C;
    public final HashMap D;
    public final yrf E;
    public final List F;
    public byte G;
    public final apd l;
    public rd9 m;
    public boolean n;
    public boolean o;
    public TaskCompletionSource p;
    public TaskCompletionSource q;
    public final AtomicLong r;
    public final Object s;
    public final Object t;
    public vr u;
    public String v;
    public double w;
    public boolean x;
    public int y;
    public int z;

    public hpd(Context context, ud1 ud1Var) {
        super(context, I, ud1Var, v25.c);
        this.l = new apd(this);
        this.s = new Object();
        this.t = new Object();
        this.F = DesugarCollections.synchronizedList(new ArrayList());
        this.E = ud1Var.b;
        this.B = ud1Var.a;
        this.C = new HashMap();
        this.D = new HashMap();
        this.r = new AtomicLong(0L);
        this.G = (byte) 1;
        j();
    }

    public static void f(hpd hpdVar, long j, int i) {
        TaskCompletionSource taskCompletionSource;
        synchronized (hpdVar.C) {
            HashMap hashMap = hpdVar.C;
            Long valueOf = Long.valueOf(j);
            taskCompletionSource = (TaskCompletionSource) hashMap.get(valueOf);
            hpdVar.C.remove(valueOf);
        }
        if (taskCompletionSource != null) {
            if (i == 0) {
                taskCompletionSource.setResult(null);
            } else {
                taskCompletionSource.setException(nwd.a(new Status(i, null, null, null)));
            }
        }
    }

    public static void g(hpd hpdVar, int i) {
        synchronized (hpdVar.t) {
            TaskCompletionSource taskCompletionSource = hpdVar.q;
            if (taskCompletionSource == null) {
                return;
            }
            if (i == 0) {
                taskCompletionSource.setResult(new Status(0, null, null, null));
            } else {
                taskCompletionSource.setException(nwd.a(new Status(i, null, null, null)));
            }
            hpdVar.q = null;
        }
    }

    public static Handler k(hpd hpdVar) {
        rd9 rd9Var = hpdVar.m;
        if (rd9Var == null) {
            rd9 rd9Var2 = new rd9(hpdVar.g, (byte) 3);
            hpdVar.m = rd9Var2;
            return rd9Var2;
        }
        return rd9Var;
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
                taskCompletionSource.setException(nwd.a(new Status(i, null, null, null)));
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
