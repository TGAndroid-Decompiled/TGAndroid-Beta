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
public final class p36 implements n36 {
    public final qaf a;
    public final waf b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final ste f;

    public p36(bje bjeVar, qaf qafVar, Executor executor) {
        this.a = qafVar;
        this.c = executor;
        this.d = new AtomicReference(bjeVar);
        bjeVar.getClass();
        this.f = ste.TYPE_THICK;
        this.b = new waf(al7.c().b(), (byte) 0);
    }

    public static final jte e() {
        egd egdVar = new egd();
        egdVar.b = Float.valueOf(-1.0f);
        return new jte(egdVar);
    }

    @Override
    public final ab4[] a() {
        return this.f == ste.TYPE_THICK ? f08.a : new ab4[]{f08.b};
    }

    public final Task c(final String str) {
        boolean z;
        n4f.i(str, "Text can not be null");
        final bje bjeVar = (bje) this.d.get();
        if (bjeVar != null) {
            z = true;
        } else {
            z = false;
        }
        n4f.j("LanguageIdentification has been closed", z);
        final boolean z2 = !((AtomicBoolean) bjeVar.c).get();
        return bjeVar.a(this.c, new Callable() {
            @Override
            public final Object call() {
                p36 p36Var = p36.this;
                bje bjeVar2 = bjeVar;
                String str2 = str;
                boolean z3 = z2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String h = bjeVar2.h(str2.substring(0, Math.min(str2.length(), 200)));
                    ?? obj = new Object();
                    ?? obj2 = new Object();
                    obj2.a = h;
                    obj.a = new cze(obj2);
                    p36Var.d(elapsedRealtime, z3, new f0f(obj), yte.NO_ERROR);
                    return h;
                } catch (RuntimeException e) {
                    p36Var.d(elapsedRealtime, z3, null, yte.UNKNOWN_ERROR);
                    throw e;
                }
            }
        }, this.e.getToken());
    }

    @Override
    @ly7(f76.ON_DESTROY)
    public void close() {
        String a;
        bje bjeVar = (bje) this.d.getAndSet(null);
        if (bjeVar == null) {
            return;
        }
        this.e.cancel();
        bjeVar.g(this.c);
        ?? obj = new Object();
        obj.c = this.f;
        c0e c0eVar = new c0e((byte) 7);
        c0eVar.c = e();
        obj.d = new f1f(c0eVar);
        ey eyVar = new ey((ofa) obj, 1);
        qaf qafVar = this.a;
        Task task = qafVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = c76.c.a(qafVar.g);
        }
        wub.c(1, new ee1(qafVar, eyVar, gue.ON_DEVICE_LANGUAGE_IDENTIFICATION_CLOSE, a, (byte) 3));
    }

    public final void d(long j, boolean z, f0f f0fVar, yte yteVar) {
        String a;
        int i;
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        qaf qafVar = this.a;
        gue gueVar = gue.ON_DEVICE_LANGUAGE_IDENTIFICATION_DETECT;
        qafVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = qafVar.i;
        if (hashMap.get(gueVar) == null || elapsedRealtime2 - ((Long) hashMap.get(gueVar)).longValue() > 30000) {
            hashMap.put(gueVar, Long.valueOf(elapsedRealtime2));
            c0e c0eVar = new c0e((byte) 7);
            c0eVar.c = e();
            c0e c0eVar2 = new c0e((byte) 6);
            c0eVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            c0eVar2.d = Boolean.valueOf(z);
            c0eVar2.c = yteVar;
            c0eVar.b = new gse(c0eVar2);
            if (f0fVar != null) {
                c0eVar.d = f0fVar;
            }
            ?? obj = new Object();
            obj.c = this.f;
            obj.d = new f1f(c0eVar);
            ey eyVar = new ey((ofa) obj, 0);
            Task task = qafVar.e;
            if (task.isSuccessful()) {
                a = (String) task.getResult();
            } else {
                a = c76.c.a(qafVar.g);
            }
            wub.c(1, new ee1(qafVar, eyVar, gueVar, a, (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        waf wafVar = this.b;
        if (this.f == ste.TYPE_THICK) {
            i = 24603;
        } else {
            i = 24602;
        }
        int i2 = i;
        short s = yteVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (wafVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (wafVar.b.get() != -1 && elapsedRealtime3 - wafVar.b.get() <= 1800000) {
                return;
            }
            wafVar.a.i(new trb(0, Arrays.asList(new sk7(i2, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new oi2(wafVar, elapsedRealtime3, (byte) 10));
        }
    }
}
