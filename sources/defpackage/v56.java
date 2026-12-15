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
public final class v56 implements t56 {
    public final jdf a;
    public final qdf b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final lwe f;

    public v56(vle vleVar, jdf jdfVar, Executor executor) {
        this.a = jdfVar;
        this.c = executor;
        this.d = new AtomicReference(vleVar);
        vleVar.getClass();
        this.f = lwe.TYPE_THICK;
        this.b = new qdf(zm7.c().b(), (byte) 0);
    }

    public static final cwe e() {
        ?? obj = new Object();
        obj.a = Float.valueOf(-1.0f);
        return new cwe(obj);
    }

    @Override
    public final xb4[] a() {
        return this.f == lwe.TYPE_THICK ? m28.a : new xb4[]{m28.b};
    }

    public final Task c(final String str) {
        boolean z;
        j7f.i(str, "Text can not be null");
        final vle vleVar = (vle) this.d.get();
        if (vleVar != null) {
            z = true;
        } else {
            z = false;
        }
        j7f.j("LanguageIdentification has been closed", z);
        final boolean z2 = !((AtomicBoolean) vleVar.c).get();
        return vleVar.a(this.c, new Callable() {
            @Override
            public final Object call() {
                v56 v56Var = v56.this;
                vle vleVar2 = vleVar;
                String str2 = str;
                boolean z3 = z2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String h = vleVar2.h(str2.substring(0, Math.min(str2.length(), 200)));
                    ?? obj = new Object();
                    ?? obj2 = new Object();
                    obj2.a = h;
                    obj.a = new u1f(obj2);
                    v56Var.d(elapsedRealtime, z3, new x2f(obj), rwe.NO_ERROR);
                    return h;
                } catch (RuntimeException e) {
                    v56Var.d(elapsedRealtime, z3, null, rwe.UNKNOWN_ERROR);
                    throw e;
                }
            }
        }, this.e.getToken());
    }

    @Override
    @m08(n96.ON_DESTROY)
    public void close() {
        String a;
        vle vleVar = (vle) this.d.getAndSet(null);
        if (vleVar == null) {
            return;
        }
        this.e.cancel();
        vleVar.g(this.c);
        ?? obj = new Object();
        obj.c = this.f;
        zxd zxdVar = new zxd((byte) 9);
        zxdVar.c = e();
        obj.d = new x3f(zxdVar);
        oy oyVar = new oy((o9d) obj, 1);
        jdf jdfVar = this.a;
        Task task = jdfVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = k96.c.a(jdfVar.g);
        }
        j4c.c(1, new re1(jdfVar, oyVar, zwe.ON_DEVICE_LANGUAGE_IDENTIFICATION_CLOSE, a, (byte) 3));
    }

    public final void d(long j, boolean z, x2f x2fVar, rwe rweVar) {
        String a;
        int i;
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        jdf jdfVar = this.a;
        zwe zweVar = zwe.ON_DEVICE_LANGUAGE_IDENTIFICATION_DETECT;
        jdfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = jdfVar.i;
        if (hashMap.get(zweVar) == null || elapsedRealtime2 - ((Long) hashMap.get(zweVar)).longValue() > 30000) {
            hashMap.put(zweVar, Long.valueOf(elapsedRealtime2));
            zxd zxdVar = new zxd((byte) 9);
            zxdVar.c = e();
            zxd zxdVar2 = new zxd((byte) 8);
            zxdVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            zxdVar2.d = Boolean.valueOf(z);
            zxdVar2.c = rweVar;
            zxdVar.b = new zue(zxdVar2);
            if (x2fVar != null) {
                zxdVar.d = x2fVar;
            }
            ?? obj = new Object();
            obj.c = this.f;
            obj.d = new x3f(zxdVar);
            oy oyVar = new oy((o9d) obj, 0);
            Task task = jdfVar.e;
            if (task.isSuccessful()) {
                a = (String) task.getResult();
            } else {
                a = k96.c.a(jdfVar.g);
            }
            j4c.c(1, new re1(jdfVar, oyVar, zweVar, a, (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        qdf qdfVar = this.b;
        if (this.f == lwe.TYPE_THICK) {
            i = 24603;
        } else {
            i = 24602;
        }
        int i2 = i;
        short s = rweVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (qdfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (qdfVar.b.get() != -1 && elapsedRealtime3 - qdfVar.b.get() <= 1800000) {
                return;
            }
            qdfVar.a.i(new mub(0, Arrays.asList(new rm7(i2, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new jj2(qdfVar, elapsedRealtime3, (byte) 11));
        }
    }
}
