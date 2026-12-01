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
    public final y7f a;
    public final e8f b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final are f;

    public k26(kge kgeVar, y7f y7fVar, Executor executor) {
        this.a = y7fVar;
        this.c = executor;
        this.d = new AtomicReference(kgeVar);
        kgeVar.getClass();
        this.f = are.TYPE_THICK;
        this.b = new e8f(uj7.c().b(), (byte) 0);
    }

    public static final rqe e() {
        ?? obj = new Object();
        obj.a = Float.valueOf(-1.0f);
        return new rqe(obj);
    }

    @Override
    public final ga4[] a() {
        return this.f == are.TYPE_THICK ? dy7.a : new ga4[]{dy7.b};
    }

    public final Task c(final String str) {
        boolean z;
        t1f.i(str, "Text can not be null");
        final kge kgeVar = (kge) this.d.get();
        if (kgeVar != null) {
            z = true;
        } else {
            z = false;
        }
        t1f.j("LanguageIdentification has been closed", z);
        final boolean z2 = !kgeVar.c.get();
        return kgeVar.a(this.c, new Callable() {
            @Override
            public final Object call() {
                k26 k26Var = k26.this;
                kge kgeVar2 = kgeVar;
                String str2 = str;
                boolean z3 = z2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String e = kgeVar2.e(str2.substring(0, Math.min(str2.length(), 200)));
                    ?? obj = new Object();
                    ?? obj2 = new Object();
                    obj2.a = e;
                    obj.a = new kwe(obj2);
                    k26Var.d(elapsedRealtime, z3, new nxe(obj), gre.NO_ERROR);
                    return e;
                } catch (RuntimeException e2) {
                    k26Var.d(elapsedRealtime, z3, null, gre.UNKNOWN_ERROR);
                    throw e2;
                }
            }
        }, this.e.getToken());
    }

    @Override
    @iw7(a66.ON_DESTROY)
    public void close() {
        String a;
        kge kgeVar = (kge) this.d.getAndSet(null);
        if (kgeVar == null) {
            return;
        }
        this.e.cancel();
        kgeVar.d(this.c);
        ?? obj = new Object();
        obj.c = this.f;
        jxd jxdVar = new jxd((byte) 7);
        jxdVar.c = e();
        obj.d = new nye(jxdVar);
        px pxVar = new px((oda) obj, 1);
        y7f y7fVar = this.a;
        Task task = y7fVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = x56.c.a(y7fVar.g);
        }
        ksb.c(1, new rd1(y7fVar, pxVar, ore.ON_DEVICE_LANGUAGE_IDENTIFICATION_CLOSE, a, (byte) 3));
    }

    public final void d(long j, boolean z, nxe nxeVar, gre greVar) {
        String a;
        int i;
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        y7f y7fVar = this.a;
        ore oreVar = ore.ON_DEVICE_LANGUAGE_IDENTIFICATION_DETECT;
        y7fVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = y7fVar.i;
        if (hashMap.get(oreVar) == null || elapsedRealtime2 - ((Long) hashMap.get(oreVar)).longValue() > 30000) {
            hashMap.put(oreVar, Long.valueOf(elapsedRealtime2));
            jxd jxdVar = new jxd((byte) 7);
            jxdVar.c = e();
            jxd jxdVar2 = new jxd((byte) 6);
            jxdVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            jxdVar2.d = Boolean.valueOf(z);
            jxdVar2.c = greVar;
            jxdVar.b = new ope(jxdVar2);
            if (nxeVar != null) {
                jxdVar.d = nxeVar;
            }
            ?? obj = new Object();
            obj.c = this.f;
            obj.d = new nye(jxdVar);
            px pxVar = new px((oda) obj, 0);
            Task task = y7fVar.e;
            if (task.isSuccessful()) {
                a = (String) task.getResult();
            } else {
                a = x56.c.a(y7fVar.g);
            }
            ksb.c(1, new rd1(y7fVar, pxVar, oreVar, a, (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        e8f e8fVar = this.b;
        if (this.f == are.TYPE_THICK) {
            i = 24603;
        } else {
            i = 24602;
        }
        int i2 = i;
        short s = greVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (e8fVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (e8fVar.b.get() != -1 && elapsedRealtime3 - e8fVar.b.get() <= 1800000) {
                return;
            }
            e8fVar.a.i(new ipb(0, Arrays.asList(new mj7(i2, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new bi2(e8fVar, elapsedRealtime3, (byte) 10));
        }
    }
}
