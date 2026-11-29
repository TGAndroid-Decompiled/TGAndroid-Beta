package defpackage;

import android.os.SystemClock;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
public final class f16 implements d16 {
    public final s5f a;
    public final z5f b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final voe f;

    public f16(eee eeeVar, s5f s5fVar, Executor executor) {
        this.a = s5fVar;
        this.c = executor;
        this.d = new AtomicReference(eeeVar);
        eeeVar.getClass();
        this.f = voe.TYPE_THICK;
        this.b = new z5f(ni7.c().b(), (byte) 0);
    }

    public static final moe e() {
        obd obdVar = new obd();
        obdVar.b = Float.valueOf(-1.0f);
        return new moe(obdVar);
    }

    @Override
    public final da4[] a() {
        return this.f == voe.TYPE_THICK ? ew7.a : new da4[]{ew7.b};
    }

    public final Task c(final String str) {
        boolean z;
        hze.i(str, "Text can not be null");
        final eee eeeVar = (eee) this.d.get();
        if (eeeVar != null) {
            z = true;
        } else {
            z = false;
        }
        hze.j("LanguageIdentification has been closed", z);
        final boolean z2 = !eeeVar.c.get();
        return eeeVar.a(this.c, new Callable() {
            @Override
            public final Object call() {
                f16 f16Var = f16.this;
                eee eeeVar2 = eeeVar;
                String str2 = str;
                boolean z3 = z2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String e = eeeVar2.e(str2.substring(0, Math.min(str2.length(), 200)));
                    ?? obj = new Object();
                    ?? obj2 = new Object();
                    obj2.a = e;
                    obj.a = new eue(obj2);
                    f16Var.d(elapsedRealtime, z3, new hve(obj), bpe.NO_ERROR);
                    return e;
                } catch (RuntimeException e2) {
                    f16Var.d(elapsedRealtime, z3, null, bpe.UNKNOWN_ERROR);
                    throw e2;
                }
            }
        }, this.e.getToken());
    }

    @Override
    @ju7(v46.ON_DESTROY)
    public void close() {
        String a;
        eee eeeVar = (eee) this.d.getAndSet(null);
        if (eeeVar == null) {
            return;
        }
        this.e.cancel();
        eeeVar.d(this.c);
        ?? obj = new Object();
        obj.c = this.f;
        dvd dvdVar = new dvd((byte) 7);
        dvdVar.c = e();
        obj.d = new hwe(dvdVar);
        ry ryVar = new ry((nba) obj, 1);
        s5f s5fVar = this.a;
        Task task = s5fVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = s46.c.a(s5fVar.g);
        }
        yqb.c(1, new ee1(s5fVar, ryVar, jpe.ON_DEVICE_LANGUAGE_IDENTIFICATION_CLOSE, a, (byte) 2));
    }

    public final void d(long j, boolean z, hve hveVar, bpe bpeVar) {
        String a;
        int i;
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        s5f s5fVar = this.a;
        jpe jpeVar = jpe.ON_DEVICE_LANGUAGE_IDENTIFICATION_DETECT;
        s5fVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = s5fVar.i;
        if (hashMap.get(jpeVar) == null || elapsedRealtime2 - ((Long) hashMap.get(jpeVar)).longValue() > 30000) {
            hashMap.put(jpeVar, Long.valueOf(elapsedRealtime2));
            dvd dvdVar = new dvd((byte) 7);
            dvdVar.c = e();
            dvd dvdVar2 = new dvd((byte) 6);
            dvdVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            dvdVar2.d = Boolean.valueOf(z);
            dvdVar2.c = bpeVar;
            dvdVar.b = new jne(dvdVar2);
            if (hveVar != null) {
                dvdVar.d = hveVar;
            }
            ?? obj = new Object();
            obj.c = this.f;
            obj.d = new hwe(dvdVar);
            ry ryVar = new ry((nba) obj, 0);
            Task task = s5fVar.e;
            if (task.isSuccessful()) {
                a = (String) task.getResult();
            } else {
                a = s46.c.a(s5fVar.g);
            }
            yqb.c(1, new ee1(s5fVar, ryVar, jpeVar, a, (byte) 2));
        }
        long currentTimeMillis = System.currentTimeMillis();
        z5f z5fVar = this.b;
        if (this.f == voe.TYPE_THICK) {
            i = 24603;
        } else {
            i = 24602;
        }
        int i2 = i;
        short s = bpeVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (z5fVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (z5fVar.b.get() != -1 && elapsedRealtime3 - z5fVar.b.get() <= 1800000) {
                return;
            }
            z5fVar.a.i(new jnb(0, Arrays.asList(new fi7(i2, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new gi2(z5fVar, elapsedRealtime3, (byte) 9));
        }
    }
}
