package defpackage;

import android.os.SystemClock;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
public final class n16 implements l16 {
    public final z6f a;
    public final f7f b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final bqe f;

    public n16(kfe kfeVar, z6f z6fVar, Executor executor) {
        this.a = z6fVar;
        this.c = executor;
        this.d = new AtomicReference(kfeVar);
        kfeVar.getClass();
        this.f = bqe.TYPE_THICK;
        this.b = new f7f(ui7.c().b(), (byte) 0);
    }

    public static final spe e() {
        ucd ucdVar = new ucd();
        ucdVar.b = Float.valueOf(-1.0f);
        return new spe(ucdVar);
    }

    @Override
    public final l94[] a() {
        return this.f == bqe.TYPE_THICK ? cx7.a : new l94[]{cx7.b};
    }

    public final Task c(final String str) {
        boolean z;
        r0f.i(str, "Text can not be null");
        final kfe kfeVar = (kfe) this.d.get();
        if (kfeVar != null) {
            z = true;
        } else {
            z = false;
        }
        r0f.j("LanguageIdentification has been closed", z);
        final boolean z2 = !kfeVar.c.get();
        return kfeVar.a(this.c, new Callable() {
            @Override
            public final Object call() {
                n16 n16Var = n16.this;
                kfe kfeVar2 = kfeVar;
                String str2 = str;
                boolean z3 = z2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String e = kfeVar2.e(str2.substring(0, Math.min(str2.length(), 200)));
                    ?? obj = new Object();
                    ?? obj2 = new Object();
                    obj2.a = e;
                    obj.a = new lve(obj2);
                    n16Var.d(elapsedRealtime, z3, new owe(obj), hqe.NO_ERROR);
                    return e;
                } catch (RuntimeException e2) {
                    n16Var.d(elapsedRealtime, z3, null, hqe.UNKNOWN_ERROR);
                    throw e2;
                }
            }
        }, this.e.getToken());
    }

    @Override
    @hv7(d56.ON_DESTROY)
    public void close() {
        String a;
        kfe kfeVar = (kfe) this.d.getAndSet(null);
        if (kfeVar == null) {
            return;
        }
        this.e.cancel();
        kfeVar.d(this.c);
        ?? obj = new Object();
        obj.c = this.f;
        jwd jwdVar = new jwd((byte) 7);
        jwdVar.c = e();
        obj.d = new oxe(jwdVar);
        qx qxVar = new qx((nca) obj, 1);
        z6f z6fVar = this.a;
        Task task = z6fVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = a56.c.a(z6fVar.g);
        }
        irb.c(1, new fd1(z6fVar, qxVar, pqe.ON_DEVICE_LANGUAGE_IDENTIFICATION_CLOSE, a, (byte) 2));
    }

    public final void d(long j, boolean z, owe oweVar, hqe hqeVar) {
        String a;
        int i;
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        z6f z6fVar = this.a;
        pqe pqeVar = pqe.ON_DEVICE_LANGUAGE_IDENTIFICATION_DETECT;
        z6fVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = z6fVar.i;
        if (hashMap.get(pqeVar) == null || elapsedRealtime2 - ((Long) hashMap.get(pqeVar)).longValue() > 30000) {
            hashMap.put(pqeVar, Long.valueOf(elapsedRealtime2));
            jwd jwdVar = new jwd((byte) 7);
            jwdVar.c = e();
            jwd jwdVar2 = new jwd((byte) 6);
            jwdVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            jwdVar2.d = Boolean.valueOf(z);
            jwdVar2.c = hqeVar;
            jwdVar.b = new poe(jwdVar2);
            if (oweVar != null) {
                jwdVar.d = oweVar;
            }
            ?? obj = new Object();
            obj.c = this.f;
            obj.d = new oxe(jwdVar);
            qx qxVar = new qx((nca) obj, 0);
            Task task = z6fVar.e;
            if (task.isSuccessful()) {
                a = (String) task.getResult();
            } else {
                a = a56.c.a(z6fVar.g);
            }
            irb.c(1, new fd1(z6fVar, qxVar, pqeVar, a, (byte) 2));
        }
        long currentTimeMillis = System.currentTimeMillis();
        f7f f7fVar = this.b;
        if (this.f == bqe.TYPE_THICK) {
            i = 24603;
        } else {
            i = 24602;
        }
        int i2 = i;
        short s = hqeVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (f7fVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (f7fVar.b.get() != -1 && elapsedRealtime3 - f7fVar.b.get() <= 1800000) {
                return;
            }
            f7fVar.a.i(new fob(0, Arrays.asList(new mi7(i2, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new ih2(f7fVar, elapsedRealtime3, (byte) 9));
        }
    }
}
