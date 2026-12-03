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
public final class e36 implements c36 {
    public final b9f a;
    public final h9f b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final cse f;

    public e36(lhe lheVar, b9f b9fVar, Executor executor) {
        this.a = b9fVar;
        this.c = executor;
        this.d = new AtomicReference(lheVar);
        lheVar.getClass();
        this.f = cse.TYPE_THICK;
        this.b = new h9f(ok7.c().b(), (byte) 0);
    }

    public static final tre e() {
        wed wedVar = new wed();
        wedVar.b = Float.valueOf(-1.0f);
        return new tre(wedVar);
    }

    @Override
    public final ab4[] a() {
        return this.f == cse.TYPE_THICK ? wy7.a : new ab4[]{wy7.b};
    }

    public final Task c(final String str) {
        boolean z;
        u2f.i(str, "Text can not be null");
        final lhe lheVar = (lhe) this.d.get();
        if (lheVar != null) {
            z = true;
        } else {
            z = false;
        }
        u2f.j("LanguageIdentification has been closed", z);
        final boolean z2 = !((AtomicBoolean) lheVar.c).get();
        return lheVar.a(this.c, new Callable() {
            @Override
            public final Object call() {
                e36 e36Var = e36.this;
                lhe lheVar2 = lheVar;
                String str2 = str;
                boolean z3 = z2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String h = lheVar2.h(str2.substring(0, Math.min(str2.length(), 200)));
                    ?? obj = new Object();
                    ?? obj2 = new Object();
                    obj2.a = h;
                    obj.a = new lxe(obj2);
                    e36Var.d(elapsedRealtime, z3, new oye(obj), ise.NO_ERROR);
                    return h;
                } catch (RuntimeException e) {
                    e36Var.d(elapsedRealtime, z3, null, ise.UNKNOWN_ERROR);
                    throw e;
                }
            }
        }, this.e.getToken());
    }

    @Override
    @bx7(u66.ON_DESTROY)
    public void close() {
        String a;
        lhe lheVar = (lhe) this.d.getAndSet(null);
        if (lheVar == null) {
            return;
        }
        this.e.cancel();
        lheVar.g(this.c);
        ?? obj = new Object();
        obj.c = this.f;
        myd mydVar = new myd((byte) 7);
        mydVar.c = e();
        obj.d = new oze(mydVar);
        dy dyVar = new dy((gea) obj, 1);
        b9f b9fVar = this.a;
        Task task = b9fVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = r66.c.a(b9fVar.g);
        }
        ttb.c(1, new de1(b9fVar, dyVar, qse.ON_DEVICE_LANGUAGE_IDENTIFICATION_CLOSE, a, (byte) 3));
    }

    public final void d(long j, boolean z, oye oyeVar, ise iseVar) {
        String a;
        int i;
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        b9f b9fVar = this.a;
        qse qseVar = qse.ON_DEVICE_LANGUAGE_IDENTIFICATION_DETECT;
        b9fVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = b9fVar.i;
        if (hashMap.get(qseVar) == null || elapsedRealtime2 - ((Long) hashMap.get(qseVar)).longValue() > 30000) {
            hashMap.put(qseVar, Long.valueOf(elapsedRealtime2));
            myd mydVar = new myd((byte) 7);
            mydVar.c = e();
            myd mydVar2 = new myd((byte) 6);
            mydVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            mydVar2.d = Boolean.valueOf(z);
            mydVar2.c = iseVar;
            mydVar.b = new qqe(mydVar2);
            if (oyeVar != null) {
                mydVar.d = oyeVar;
            }
            ?? obj = new Object();
            obj.c = this.f;
            obj.d = new oze(mydVar);
            dy dyVar = new dy((gea) obj, 0);
            Task task = b9fVar.e;
            if (task.isSuccessful()) {
                a = (String) task.getResult();
            } else {
                a = r66.c.a(b9fVar.g);
            }
            ttb.c(1, new de1(b9fVar, dyVar, qseVar, a, (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        h9f h9fVar = this.b;
        if (this.f == cse.TYPE_THICK) {
            i = 24603;
        } else {
            i = 24602;
        }
        int i2 = i;
        short s = iseVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (h9fVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (h9fVar.b.get() != -1 && elapsedRealtime3 - h9fVar.b.get() <= 1800000) {
                return;
            }
            h9fVar.a.i(new fqb(0, Arrays.asList(new gk7(i2, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new oi2(h9fVar, elapsedRealtime3, (byte) 10));
        }
    }
}
