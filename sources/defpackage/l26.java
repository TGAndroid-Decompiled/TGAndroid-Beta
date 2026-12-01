package defpackage;

import android.os.SystemClock;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
public final class l26 implements j26 {
    public final b8f a;
    public final h8f b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final dre f;

    public l26(nge ngeVar, b8f b8fVar, Executor executor) {
        this.a = b8fVar;
        this.c = executor;
        this.d = new AtomicReference(ngeVar);
        ngeVar.getClass();
        this.f = dre.TYPE_THICK;
        this.b = new h8f(vj7.c().b(), (byte) 0);
    }

    public static final uqe e() {
        ?? obj = new Object();
        obj.a = Float.valueOf(-1.0f);
        return new uqe(obj);
    }

    @Override
    public final ha4[] a() {
        return this.f == dre.TYPE_THICK ? gy7.a : new ha4[]{gy7.b};
    }

    public final Task c(final String str) {
        boolean z;
        w1f.i(str, "Text can not be null");
        final nge ngeVar = (nge) this.d.get();
        if (ngeVar != null) {
            z = true;
        } else {
            z = false;
        }
        w1f.j("LanguageIdentification has been closed", z);
        final boolean z2 = !ngeVar.c.get();
        return ngeVar.a(this.c, new Callable() {
            @Override
            public final Object call() {
                l26 l26Var = l26.this;
                nge ngeVar2 = ngeVar;
                String str2 = str;
                boolean z3 = z2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String e = ngeVar2.e(str2.substring(0, Math.min(str2.length(), 200)));
                    ?? obj = new Object();
                    ?? obj2 = new Object();
                    obj2.a = e;
                    obj.a = new nwe(obj2);
                    l26Var.d(elapsedRealtime, z3, new qxe(obj), jre.NO_ERROR);
                    return e;
                } catch (RuntimeException e2) {
                    l26Var.d(elapsedRealtime, z3, null, jre.UNKNOWN_ERROR);
                    throw e2;
                }
            }
        }, this.e.getToken());
    }

    @Override
    @lw7(b66.ON_DESTROY)
    public void close() {
        String a;
        nge ngeVar = (nge) this.d.getAndSet(null);
        if (ngeVar == null) {
            return;
        }
        this.e.cancel();
        ngeVar.d(this.c);
        ?? obj = new Object();
        obj.c = this.f;
        mxd mxdVar = new mxd((byte) 7);
        mxdVar.c = e();
        obj.d = new qye(mxdVar);
        px pxVar = new px((rda) obj, 1);
        b8f b8fVar = this.a;
        Task task = b8fVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = y56.c.a(b8fVar.g);
        }
        nsb.c(1, new rd1(b8fVar, pxVar, rre.ON_DEVICE_LANGUAGE_IDENTIFICATION_CLOSE, a, (byte) 3));
    }

    public final void d(long j, boolean z, qxe qxeVar, jre jreVar) {
        String a;
        int i;
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        b8f b8fVar = this.a;
        rre rreVar = rre.ON_DEVICE_LANGUAGE_IDENTIFICATION_DETECT;
        b8fVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = b8fVar.i;
        if (hashMap.get(rreVar) == null || elapsedRealtime2 - ((Long) hashMap.get(rreVar)).longValue() > 30000) {
            hashMap.put(rreVar, Long.valueOf(elapsedRealtime2));
            mxd mxdVar = new mxd((byte) 7);
            mxdVar.c = e();
            mxd mxdVar2 = new mxd((byte) 6);
            mxdVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            mxdVar2.d = Boolean.valueOf(z);
            mxdVar2.c = jreVar;
            mxdVar.b = new rpe(mxdVar2);
            if (qxeVar != null) {
                mxdVar.d = qxeVar;
            }
            ?? obj = new Object();
            obj.c = this.f;
            obj.d = new qye(mxdVar);
            px pxVar = new px((rda) obj, 0);
            Task task = b8fVar.e;
            if (task.isSuccessful()) {
                a = (String) task.getResult();
            } else {
                a = y56.c.a(b8fVar.g);
            }
            nsb.c(1, new rd1(b8fVar, pxVar, rreVar, a, (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        h8f h8fVar = this.b;
        if (this.f == dre.TYPE_THICK) {
            i = 24603;
        } else {
            i = 24602;
        }
        int i2 = i;
        short s = jreVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (h8fVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (h8fVar.b.get() != -1 && elapsedRealtime3 - h8fVar.b.get() <= 1800000) {
                return;
            }
            h8fVar.a.i(new lpb(0, Arrays.asList(new nj7(i2, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new bi2(h8fVar, elapsedRealtime3, (byte) 10));
        }
    }
}
