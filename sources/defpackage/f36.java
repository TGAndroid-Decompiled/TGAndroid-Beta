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
public final class f36 implements d36 {
    public final c9f a;
    public final i9f b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final dse f;

    public f36(mhe mheVar, c9f c9fVar, Executor executor) {
        this.a = c9fVar;
        this.c = executor;
        this.d = new AtomicReference(mheVar);
        mheVar.getClass();
        this.f = dse.TYPE_THICK;
        this.b = new i9f(pk7.c().b(), (byte) 0);
    }

    public static final ure e() {
        xed xedVar = new xed();
        xedVar.b = Float.valueOf(-1.0f);
        return new ure(xedVar);
    }

    @Override
    public final bb4[] a() {
        return this.f == dse.TYPE_THICK ? xy7.a : new bb4[]{xy7.b};
    }

    public final Task c(final String str) {
        boolean z;
        v2f.i(str, "Text can not be null");
        final mhe mheVar = (mhe) this.d.get();
        if (mheVar != null) {
            z = true;
        } else {
            z = false;
        }
        v2f.j("LanguageIdentification has been closed", z);
        final boolean z2 = !((AtomicBoolean) mheVar.c).get();
        return mheVar.a(this.c, new Callable() {
            @Override
            public final Object call() {
                f36 f36Var = f36.this;
                mhe mheVar2 = mheVar;
                String str2 = str;
                boolean z3 = z2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String h = mheVar2.h(str2.substring(0, Math.min(str2.length(), 200)));
                    ?? obj = new Object();
                    ?? obj2 = new Object();
                    obj2.a = h;
                    obj.a = new mxe(obj2);
                    f36Var.d(elapsedRealtime, z3, new pye(obj), jse.NO_ERROR);
                    return h;
                } catch (RuntimeException e) {
                    f36Var.d(elapsedRealtime, z3, null, jse.UNKNOWN_ERROR);
                    throw e;
                }
            }
        }, this.e.getToken());
    }

    @Override
    @cx7(v66.ON_DESTROY)
    public void close() {
        String a;
        mhe mheVar = (mhe) this.d.getAndSet(null);
        if (mheVar == null) {
            return;
        }
        this.e.cancel();
        mheVar.g(this.c);
        ?? obj = new Object();
        obj.c = this.f;
        nyd nydVar = new nyd((byte) 7);
        nydVar.c = e();
        obj.d = new pze(nydVar);
        dy dyVar = new dy((hea) obj, 1);
        c9f c9fVar = this.a;
        Task task = c9fVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = s66.c.a(c9fVar.g);
        }
        utb.c(1, new de1(c9fVar, dyVar, rse.ON_DEVICE_LANGUAGE_IDENTIFICATION_CLOSE, a, (byte) 3));
    }

    public final void d(long j, boolean z, pye pyeVar, jse jseVar) {
        String a;
        int i;
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        c9f c9fVar = this.a;
        rse rseVar = rse.ON_DEVICE_LANGUAGE_IDENTIFICATION_DETECT;
        c9fVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = c9fVar.i;
        if (hashMap.get(rseVar) == null || elapsedRealtime2 - ((Long) hashMap.get(rseVar)).longValue() > 30000) {
            hashMap.put(rseVar, Long.valueOf(elapsedRealtime2));
            nyd nydVar = new nyd((byte) 7);
            nydVar.c = e();
            nyd nydVar2 = new nyd((byte) 6);
            nydVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            nydVar2.d = Boolean.valueOf(z);
            nydVar2.c = jseVar;
            nydVar.b = new rqe(nydVar2);
            if (pyeVar != null) {
                nydVar.d = pyeVar;
            }
            ?? obj = new Object();
            obj.c = this.f;
            obj.d = new pze(nydVar);
            dy dyVar = new dy((hea) obj, 0);
            Task task = c9fVar.e;
            if (task.isSuccessful()) {
                a = (String) task.getResult();
            } else {
                a = s66.c.a(c9fVar.g);
            }
            utb.c(1, new de1(c9fVar, dyVar, rseVar, a, (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        i9f i9fVar = this.b;
        if (this.f == dse.TYPE_THICK) {
            i = 24603;
        } else {
            i = 24602;
        }
        int i2 = i;
        short s = jseVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (i9fVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (i9fVar.b.get() != -1 && elapsedRealtime3 - i9fVar.b.get() <= 1800000) {
                return;
            }
            i9fVar.a.i(new gqb(0, Arrays.asList(new hk7(i2, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new oi2(i9fVar, elapsedRealtime3, (byte) 10));
        }
    }
}
