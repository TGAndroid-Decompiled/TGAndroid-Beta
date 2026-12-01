package defpackage;

import android.os.SystemClock;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
public final class k26 implements i26 {
    public final c8f a;
    public final i8f b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final ere f;

    public k26(oge ogeVar, c8f c8fVar, Executor executor) {
        this.a = c8fVar;
        this.c = executor;
        this.d = new AtomicReference(ogeVar);
        ogeVar.getClass();
        this.f = ere.TYPE_THICK;
        this.b = new i8f(vj7.c().b(), (byte) 0);
    }

    public static final vqe e() {
        ?? obj = new Object();
        obj.a = Float.valueOf(-1.0f);
        return new vqe(obj);
    }

    @Override
    public final ga4[] a() {
        return this.f == ere.TYPE_THICK ? hy7.a : new ga4[]{hy7.b};
    }

    public final Task c(final String str) {
        boolean z;
        x1f.i(str, "Text can not be null");
        final oge ogeVar = (oge) this.d.get();
        if (ogeVar != null) {
            z = true;
        } else {
            z = false;
        }
        x1f.j("LanguageIdentification has been closed", z);
        final boolean z2 = !ogeVar.c.get();
        return ogeVar.a(this.c, new Callable() {
            @Override
            public final Object call() {
                k26 k26Var = k26.this;
                oge ogeVar2 = ogeVar;
                String str2 = str;
                boolean z3 = z2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String e = ogeVar2.e(str2.substring(0, Math.min(str2.length(), 200)));
                    ?? obj = new Object();
                    ?? obj2 = new Object();
                    obj2.a = e;
                    obj.a = new owe(obj2);
                    k26Var.d(elapsedRealtime, z3, new rxe(obj), kre.NO_ERROR);
                    return e;
                } catch (RuntimeException e2) {
                    k26Var.d(elapsedRealtime, z3, null, kre.UNKNOWN_ERROR);
                    throw e2;
                }
            }
        }, this.e.getToken());
    }

    @Override
    @mw7(a66.ON_DESTROY)
    public void close() {
        String a;
        oge ogeVar = (oge) this.d.getAndSet(null);
        if (ogeVar == null) {
            return;
        }
        this.e.cancel();
        ogeVar.d(this.c);
        ?? obj = new Object();
        obj.c = this.f;
        nxd nxdVar = new nxd((byte) 7);
        nxdVar.c = e();
        obj.d = new rye(nxdVar);
        px pxVar = new px((sda) obj, 1);
        c8f c8fVar = this.a;
        Task task = c8fVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = x56.c.a(c8fVar.g);
        }
        psb.c(1, new rd1(c8fVar, pxVar, sre.ON_DEVICE_LANGUAGE_IDENTIFICATION_CLOSE, a, (byte) 3));
    }

    public final void d(long j, boolean z, rxe rxeVar, kre kreVar) {
        String a;
        int i;
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        c8f c8fVar = this.a;
        sre sreVar = sre.ON_DEVICE_LANGUAGE_IDENTIFICATION_DETECT;
        c8fVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = c8fVar.i;
        if (hashMap.get(sreVar) == null || elapsedRealtime2 - ((Long) hashMap.get(sreVar)).longValue() > 30000) {
            hashMap.put(sreVar, Long.valueOf(elapsedRealtime2));
            nxd nxdVar = new nxd((byte) 7);
            nxdVar.c = e();
            nxd nxdVar2 = new nxd((byte) 6);
            nxdVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            nxdVar2.d = Boolean.valueOf(z);
            nxdVar2.c = kreVar;
            nxdVar.b = new spe(nxdVar2);
            if (rxeVar != null) {
                nxdVar.d = rxeVar;
            }
            ?? obj = new Object();
            obj.c = this.f;
            obj.d = new rye(nxdVar);
            px pxVar = new px((sda) obj, 0);
            Task task = c8fVar.e;
            if (task.isSuccessful()) {
                a = (String) task.getResult();
            } else {
                a = x56.c.a(c8fVar.g);
            }
            psb.c(1, new rd1(c8fVar, pxVar, sreVar, a, (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        i8f i8fVar = this.b;
        if (this.f == ere.TYPE_THICK) {
            i = 24603;
        } else {
            i = 24602;
        }
        int i2 = i;
        short s = kreVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (i8fVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (i8fVar.b.get() != -1 && elapsedRealtime3 - i8fVar.b.get() <= 1800000) {
                return;
            }
            i8fVar.a.i(new npb(0, Arrays.asList(new nj7(i2, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new bi2(i8fVar, elapsedRealtime3, (byte) 10));
        }
    }
}
