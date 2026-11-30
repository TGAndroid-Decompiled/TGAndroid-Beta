package defpackage;

import android.os.SystemClock;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
public final class k06 implements i06 {
    public final g5f a;
    public final n5f b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final joe f;

    public k06(qde qdeVar, g5f g5fVar, Executor executor) {
        this.a = g5fVar;
        this.c = executor;
        this.d = new AtomicReference(qdeVar);
        qdeVar.getClass();
        this.f = joe.TYPE_THICK;
        this.b = new n5f(rh7.c().b(), (byte) 0);
    }

    public static final aoe e() {
        ?? obj = new Object();
        obj.a = Float.valueOf(-1.0f);
        return new aoe(obj);
    }

    @Override
    public final j94[] a() {
        return this.f == joe.TYPE_THICK ? vv7.a : new j94[]{vv7.b};
    }

    public final Task c(final String str) {
        boolean z;
        vye.i(str, "Text can not be null");
        final qde qdeVar = (qde) this.d.get();
        if (qdeVar != null) {
            z = true;
        } else {
            z = false;
        }
        vye.j("LanguageIdentification has been closed", z);
        final boolean z2 = !qdeVar.c.get();
        return qdeVar.a(this.c, new Callable() {
            @Override
            public final Object call() {
                k06 k06Var = k06.this;
                qde qdeVar2 = qdeVar;
                String str2 = str;
                boolean z3 = z2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String e = qdeVar2.e(str2.substring(0, Math.min(str2.length(), 200)));
                    ?? obj = new Object();
                    ?? obj2 = new Object();
                    obj2.a = e;
                    obj.a = new ste(obj2);
                    k06Var.d(elapsedRealtime, z3, new vue(obj), poe.NO_ERROR);
                    return e;
                } catch (RuntimeException e2) {
                    k06Var.d(elapsedRealtime, z3, null, poe.UNKNOWN_ERROR);
                    throw e2;
                }
            }
        }, this.e.getToken());
    }

    @Override
    @zt7(a46.ON_DESTROY)
    public void close() {
        String a;
        qde qdeVar = (qde) this.d.getAndSet(null);
        if (qdeVar == null) {
            return;
        }
        this.e.cancel();
        qdeVar.d(this.c);
        ?? obj = new Object();
        obj.c = this.f;
        ewd ewdVar = new ewd((byte) 6);
        ewdVar.c = e();
        obj.d = new vve(ewdVar);
        qx qxVar = new qx((hba) obj, 1);
        g5f g5fVar = this.a;
        Task task = g5fVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = x36.c.a(g5fVar.g);
        }
        mqb.c(1, new fd1(g5fVar, qxVar, xoe.ON_DEVICE_LANGUAGE_IDENTIFICATION_CLOSE, a, (byte) 2));
    }

    public final void d(long j, boolean z, vue vueVar, poe poeVar) {
        String a;
        int i;
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        g5f g5fVar = this.a;
        xoe xoeVar = xoe.ON_DEVICE_LANGUAGE_IDENTIFICATION_DETECT;
        g5fVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = g5fVar.i;
        if (hashMap.get(xoeVar) == null || elapsedRealtime2 - ((Long) hashMap.get(xoeVar)).longValue() > 30000) {
            hashMap.put(xoeVar, Long.valueOf(elapsedRealtime2));
            ewd ewdVar = new ewd((byte) 6);
            ewdVar.c = e();
            ewd ewdVar2 = new ewd((byte) 5);
            ewdVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            ewdVar2.d = Boolean.valueOf(z);
            ewdVar2.c = poeVar;
            ewdVar.b = new xme(ewdVar2);
            if (vueVar != null) {
                ewdVar.d = vueVar;
            }
            ?? obj = new Object();
            obj.c = this.f;
            obj.d = new vve(ewdVar);
            qx qxVar = new qx((hba) obj, 0);
            Task task = g5fVar.e;
            if (task.isSuccessful()) {
                a = (String) task.getResult();
            } else {
                a = x36.c.a(g5fVar.g);
            }
            mqb.c(1, new fd1(g5fVar, qxVar, xoeVar, a, (byte) 2));
        }
        long currentTimeMillis = System.currentTimeMillis();
        n5f n5fVar = this.b;
        if (this.f == joe.TYPE_THICK) {
            i = 24603;
        } else {
            i = 24602;
        }
        int i2 = i;
        short s = poeVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (n5fVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (n5fVar.b.get() != -1 && elapsedRealtime3 - n5fVar.b.get() <= 1800000) {
                return;
            }
            n5fVar.a.i(new xmb(0, Arrays.asList(new jh7(i2, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new hh2(n5fVar, elapsedRealtime3, (byte) 10));
        }
    }
}
