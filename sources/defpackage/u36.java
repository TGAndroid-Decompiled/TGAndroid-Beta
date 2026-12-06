package defpackage;

import android.os.SystemClock;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
public final class u36 implements s36 {
    public final waf a;
    public final cbf b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final xte f;

    public u36(gje gjeVar, waf wafVar, Executor executor) {
        this.a = wafVar;
        this.c = executor;
        this.d = new AtomicReference(gjeVar);
        gjeVar.getClass();
        this.f = xte.TYPE_THICK;
        this.b = new cbf(gl7.c().b(), (byte) 0);
    }

    public static final ote e() {
        rgd rgdVar = new rgd();
        rgdVar.b = Float.valueOf(-1.0f);
        return new ote(rgdVar);
    }

    @Override
    public final eb4[] a() {
        return this.f == xte.TYPE_THICK ? m08.a : new eb4[]{m08.b};
    }

    public final Task c(final String str) {
        boolean z;
        r4f.i(str, "Text can not be null");
        final gje gjeVar = (gje) this.d.get();
        if (gjeVar != null) {
            z = true;
        } else {
            z = false;
        }
        r4f.j("LanguageIdentification has been closed", z);
        final boolean z2 = !((AtomicBoolean) gjeVar.c).get();
        return gjeVar.a(this.c, new Callable() {
            @Override
            public final Object call() {
                u36 u36Var = u36.this;
                gje gjeVar2 = gjeVar;
                String str2 = str;
                boolean z3 = z2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String h = gjeVar2.h(str2.substring(0, Math.min(str2.length(), 200)));
                    ?? obj = new Object();
                    xe3 xe3Var = new xe3((byte) 3);
                    xe3Var.b = h;
                    obj.a = new gze(xe3Var);
                    u36Var.d(elapsedRealtime, z3, new j0f(obj), due.NO_ERROR);
                    return h;
                } catch (RuntimeException e) {
                    u36Var.d(elapsedRealtime, z3, null, due.UNKNOWN_ERROR);
                    throw e;
                }
            }
        }, this.e.getToken());
    }

    @Override
    @sy7(k76.ON_DESTROY)
    public void close() {
        String a;
        gje gjeVar = (gje) this.d.getAndSet(null);
        if (gjeVar == null) {
            return;
        }
        this.e.cancel();
        gjeVar.g(this.c);
        ?? obj = new Object();
        obj.c = this.f;
        g0e g0eVar = new g0e((byte) 7);
        g0eVar.c = e();
        obj.d = new j1f(g0eVar);
        jy jyVar = new jy((zfa) obj, 1);
        waf wafVar = this.a;
        Task task = wafVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = h76.c.a(wafVar.g);
        }
        pvb.c(1, new je1(wafVar, jyVar, lue.ON_DEVICE_LANGUAGE_IDENTIFICATION_CLOSE, a, (byte) 3));
    }

    public final void d(long j, boolean z, j0f j0fVar, due dueVar) {
        String a;
        int i;
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        waf wafVar = this.a;
        lue lueVar = lue.ON_DEVICE_LANGUAGE_IDENTIFICATION_DETECT;
        wafVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = wafVar.i;
        if (hashMap.get(lueVar) == null || elapsedRealtime2 - ((Long) hashMap.get(lueVar)).longValue() > 30000) {
            hashMap.put(lueVar, Long.valueOf(elapsedRealtime2));
            g0e g0eVar = new g0e((byte) 7);
            g0eVar.c = e();
            g0e g0eVar2 = new g0e((byte) 6);
            g0eVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            g0eVar2.d = Boolean.valueOf(z);
            g0eVar2.c = dueVar;
            g0eVar.b = new lse(g0eVar2);
            if (j0fVar != null) {
                g0eVar.d = j0fVar;
            }
            ?? obj = new Object();
            obj.c = this.f;
            obj.d = new j1f(g0eVar);
            jy jyVar = new jy((zfa) obj, 0);
            Task task = wafVar.e;
            if (task.isSuccessful()) {
                a = (String) task.getResult();
            } else {
                a = h76.c.a(wafVar.g);
            }
            pvb.c(1, new je1(wafVar, jyVar, lueVar, a, (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        cbf cbfVar = this.b;
        if (this.f == xte.TYPE_THICK) {
            i = 24603;
        } else {
            i = 24602;
        }
        int i2 = i;
        short s = dueVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (cbfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (cbfVar.b.get() != -1 && elapsedRealtime3 - cbfVar.b.get() <= 1800000) {
                return;
            }
            cbfVar.a.i(new asb(0, Arrays.asList(new yk7(i2, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new ti2(cbfVar, elapsedRealtime3, (byte) 10));
        }
    }
}
