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
public final class lc6 implements jc6 {
    public final gqf a;
    public final nqf b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final j9f f;

    public lc6(tye tyeVar, gqf gqfVar, Executor executor) {
        this.a = gqfVar;
        this.c = executor;
        this.d = new AtomicReference(tyeVar);
        tyeVar.getClass();
        this.f = j9f.TYPE_THICK;
        this.b = new nqf(fu7.c().b(), (byte) 0);
    }

    public static final a9f f() {
        tld tldVar = new tld();
        tldVar.b = Float.valueOf(-1.0f);
        return new a9f(tldVar);
    }

    @Override
    public final pg4[] a() {
        return this.f == j9f.TYPE_THICK ? pa8.a : new pg4[]{pa8.b};
    }

    @Override
    @o88(dg6.ON_DESTROY)
    public void close() {
        String a;
        tye tyeVar = (tye) this.d.getAndSet(null);
        if (tyeVar == null) {
            return;
        }
        this.e.cancel();
        tyeVar.t(this.c);
        omd omdVar = new omd((byte) 21, false);
        omdVar.d = this.f;
        g5e g5eVar = new g5e((byte) 13);
        g5eVar.c = f();
        omdVar.e = new vgf(g5eVar);
        tz tzVar = new tz(omdVar, 1);
        gqf gqfVar = this.a;
        Task task = gqfVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = ag6.c.a(gqfVar.g);
        }
        ide.a(1, new ig1(gqfVar, tzVar, x9f.ON_DEVICE_LANGUAGE_IDENTIFICATION_CLOSE, a, (byte) 3));
    }

    public final Task d(final String str) {
        boolean z;
        zkf.i(str, "Text can not be null");
        final tye tyeVar = (tye) this.d.get();
        if (tyeVar != null) {
            z = true;
        } else {
            z = false;
        }
        zkf.j("LanguageIdentification has been closed", z);
        final boolean z2 = !((AtomicBoolean) tyeVar.c).get();
        return tyeVar.a(this.c, new Callable() {
            @Override
            public final Object call() {
                lc6 lc6Var = lc6.this;
                tye tyeVar2 = tyeVar;
                String str2 = str;
                boolean z3 = z2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String u = tyeVar2.u(str2.substring(0, Math.min(str2.length(), 200)));
                    vld vldVar = new vld((byte) 12);
                    e36 e36Var = new e36((byte) 3);
                    e36Var.b = u;
                    vldVar.b = new sef(e36Var);
                    lc6Var.e(elapsedRealtime, z3, new vff(vldVar), p9f.NO_ERROR);
                    return u;
                } catch (RuntimeException e) {
                    lc6Var.e(elapsedRealtime, z3, null, p9f.UNKNOWN_ERROR);
                    throw e;
                }
            }
        }, this.e.getToken());
    }

    public final void e(long j, boolean z, vff vffVar, p9f p9fVar) {
        String a;
        int i;
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        gqf gqfVar = this.a;
        x9f x9fVar = x9f.ON_DEVICE_LANGUAGE_IDENTIFICATION_DETECT;
        gqfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = gqfVar.i;
        if (hashMap.get(x9fVar) == null || elapsedRealtime2 - ((Long) hashMap.get(x9fVar)).longValue() > 30000) {
            hashMap.put(x9fVar, Long.valueOf(elapsedRealtime2));
            g5e g5eVar = new g5e((byte) 13);
            g5eVar.c = f();
            g5e g5eVar2 = new g5e((byte) 12);
            g5eVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            g5eVar2.d = Boolean.valueOf(z);
            g5eVar2.c = p9fVar;
            g5eVar.b = new x7f(g5eVar2);
            if (vffVar != null) {
                g5eVar.d = vffVar;
            }
            omd omdVar = new omd((byte) 21, false);
            omdVar.d = this.f;
            omdVar.e = new vgf(g5eVar);
            tz tzVar = new tz(omdVar, 0);
            Task task = gqfVar.e;
            if (task.isSuccessful()) {
                a = (String) task.getResult();
            } else {
                a = ag6.c.a(gqfVar.g);
            }
            ide.a(1, new ig1(gqfVar, tzVar, x9fVar, a, (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        nqf nqfVar = this.b;
        if (this.f == j9f.TYPE_THICK) {
            i = 24603;
        } else {
            i = 24602;
        }
        int i2 = i;
        short s = p9fVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (nqfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (nqfVar.b.get() != -1 && elapsedRealtime3 - nqfVar.b.get() <= 1800000) {
                return;
            }
            nqfVar.a.i(new q4c(0, Arrays.asList(new xt7(i2, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new pl2(nqfVar, elapsedRealtime3, (byte) 13));
        }
    }
}
