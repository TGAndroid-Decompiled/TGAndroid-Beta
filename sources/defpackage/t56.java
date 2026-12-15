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
public final class t56 implements r56 {
    public final zcf a;
    public final gdf b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final bwe f;

    public t56(lle lleVar, zcf zcfVar, Executor executor) {
        this.a = zcfVar;
        this.c = executor;
        this.d = new AtomicReference(lleVar);
        lleVar.getClass();
        this.f = bwe.TYPE_THICK;
        this.b = new gdf(wm7.c().b(), (byte) 0);
    }

    public static final sve e() {
        ?? obj = new Object();
        obj.a = Float.valueOf(-1.0f);
        return new sve(obj);
    }

    @Override
    public final vb4[] a() {
        return this.f == bwe.TYPE_THICK ? i28.a : new vb4[]{i28.b};
    }

    public final Task c(final String str) {
        boolean z;
        z6f.i(str, "Text can not be null");
        final lle lleVar = (lle) this.d.get();
        if (lleVar != null) {
            z = true;
        } else {
            z = false;
        }
        z6f.j("LanguageIdentification has been closed", z);
        final boolean z2 = !((AtomicBoolean) lleVar.c).get();
        return lleVar.a(this.c, new Callable() {
            @Override
            public final Object call() {
                t56 t56Var = t56.this;
                lle lleVar2 = lleVar;
                String str2 = str;
                boolean z3 = z2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String h = lleVar2.h(str2.substring(0, Math.min(str2.length(), 200)));
                    ?? obj = new Object();
                    ?? obj2 = new Object();
                    obj2.a = h;
                    obj.a = new k1f(obj2);
                    t56Var.d(elapsedRealtime, z3, new n2f(obj), hwe.NO_ERROR);
                    return h;
                } catch (RuntimeException e) {
                    t56Var.d(elapsedRealtime, z3, null, hwe.UNKNOWN_ERROR);
                    throw e;
                }
            }
        }, this.e.getToken());
    }

    @Override
    @j08(l96.ON_DESTROY)
    public void close() {
        String a;
        lle lleVar = (lle) this.d.getAndSet(null);
        if (lleVar == null) {
            return;
        }
        this.e.cancel();
        lleVar.g(this.c);
        ?? obj = new Object();
        obj.c = this.f;
        pxd pxdVar = new pxd((byte) 9);
        pxdVar.c = e();
        obj.d = new n3f(pxdVar);
        oy oyVar = new oy((f9d) obj, 1);
        zcf zcfVar = this.a;
        Task task = zcfVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = i96.c.a(zcfVar.g);
        }
        c4c.c(1, new re1(zcfVar, oyVar, pwe.ON_DEVICE_LANGUAGE_IDENTIFICATION_CLOSE, a, (byte) 3));
    }

    public final void d(long j, boolean z, n2f n2fVar, hwe hweVar) {
        String a;
        int i;
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        zcf zcfVar = this.a;
        pwe pweVar = pwe.ON_DEVICE_LANGUAGE_IDENTIFICATION_DETECT;
        zcfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = zcfVar.i;
        if (hashMap.get(pweVar) == null || elapsedRealtime2 - ((Long) hashMap.get(pweVar)).longValue() > 30000) {
            hashMap.put(pweVar, Long.valueOf(elapsedRealtime2));
            pxd pxdVar = new pxd((byte) 9);
            pxdVar.c = e();
            pxd pxdVar2 = new pxd((byte) 8);
            pxdVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            pxdVar2.d = Boolean.valueOf(z);
            pxdVar2.c = hweVar;
            pxdVar.b = new pue(pxdVar2);
            if (n2fVar != null) {
                pxdVar.d = n2fVar;
            }
            ?? obj = new Object();
            obj.c = this.f;
            obj.d = new n3f(pxdVar);
            oy oyVar = new oy((f9d) obj, 0);
            Task task = zcfVar.e;
            if (task.isSuccessful()) {
                a = (String) task.getResult();
            } else {
                a = i96.c.a(zcfVar.g);
            }
            c4c.c(1, new re1(zcfVar, oyVar, pweVar, a, (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        gdf gdfVar = this.b;
        if (this.f == bwe.TYPE_THICK) {
            i = 24603;
        } else {
            i = 24602;
        }
        int i2 = i;
        short s = hweVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (gdfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (gdfVar.b.get() != -1 && elapsedRealtime3 - gdfVar.b.get() <= 1800000) {
                return;
            }
            gdfVar.a.i(new fub(0, Arrays.asList(new om7(i2, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new jj2(gdfVar, elapsedRealtime3, (byte) 11));
        }
    }
}
