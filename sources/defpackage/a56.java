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
public final class a56 implements y46 {
    public final pbf a;
    public final wbf b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final que f;

    public a56(zje zjeVar, pbf pbfVar, Executor executor) {
        this.a = pbfVar;
        this.c = executor;
        this.d = new AtomicReference(zjeVar);
        zjeVar.getClass();
        this.f = que.TYPE_THICK;
        this.b = new wbf(mm7.c().b(), (byte) 0);
    }

    public static final hue e() {
        ?? obj = new Object();
        obj.a = Float.valueOf(-1.0f);
        return new hue(obj);
    }

    @Override
    public final ib4[] a() {
        return this.f == que.TYPE_THICK ? r18.a : new ib4[]{r18.b};
    }

    public final Task c(final String str) {
        boolean z;
        o5f.i(str, "Text can not be null");
        final zje zjeVar = (zje) this.d.get();
        if (zjeVar != null) {
            z = true;
        } else {
            z = false;
        }
        o5f.j("LanguageIdentification has been closed", z);
        final boolean z2 = !((AtomicBoolean) zjeVar.c).get();
        return zjeVar.a(this.c, new Callable() {
            @Override
            public final Object call() {
                a56 a56Var = a56.this;
                zje zjeVar2 = zjeVar;
                String str2 = str;
                boolean z3 = z2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String h = zjeVar2.h(str2.substring(0, Math.min(str2.length(), 200)));
                    ehd ehdVar = new ehd((byte) 9);
                    e26 e26Var = new e26((byte) 2);
                    e26Var.b = h;
                    ehdVar.b = new a0f(e26Var);
                    a56Var.d(elapsedRealtime, z3, new d1f(ehdVar), wue.NO_ERROR);
                    return h;
                } catch (RuntimeException e) {
                    a56Var.d(elapsedRealtime, z3, null, wue.UNKNOWN_ERROR);
                    throw e;
                }
            }
        }, this.e.getToken());
    }

    @Override
    @xz7(r86.ON_DESTROY)
    public void close() {
        String a;
        zje zjeVar = (zje) this.d.getAndSet(null);
        if (zjeVar == null) {
            return;
        }
        this.e.cancel();
        zjeVar.g(this.c);
        ?? obj = new Object();
        obj.c = this.f;
        z0e z0eVar = new z0e((byte) 7);
        z0eVar.c = e();
        obj.d = new d2f(z0eVar);
        oy oyVar = new oy((t7d) obj, 1);
        pbf pbfVar = this.a;
        Task task = pbfVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = o86.c.a(pbfVar.g);
        }
        kwb.c(1, new oe1(pbfVar, oyVar, eve.ON_DEVICE_LANGUAGE_IDENTIFICATION_CLOSE, a, (byte) 3));
    }

    public final void d(long j, boolean z, d1f d1fVar, wue wueVar) {
        String a;
        int i;
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        pbf pbfVar = this.a;
        eve eveVar = eve.ON_DEVICE_LANGUAGE_IDENTIFICATION_DETECT;
        pbfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = pbfVar.i;
        if (hashMap.get(eveVar) == null || elapsedRealtime2 - ((Long) hashMap.get(eveVar)).longValue() > 30000) {
            hashMap.put(eveVar, Long.valueOf(elapsedRealtime2));
            z0e z0eVar = new z0e((byte) 7);
            z0eVar.c = e();
            z0e z0eVar2 = new z0e((byte) 6);
            z0eVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            z0eVar2.d = Boolean.valueOf(z);
            z0eVar2.c = wueVar;
            z0eVar.b = new ete(z0eVar2);
            if (d1fVar != null) {
                z0eVar.d = d1fVar;
            }
            ?? obj = new Object();
            obj.c = this.f;
            obj.d = new d2f(z0eVar);
            oy oyVar = new oy((t7d) obj, 0);
            Task task = pbfVar.e;
            if (task.isSuccessful()) {
                a = (String) task.getResult();
            } else {
                a = o86.c.a(pbfVar.g);
            }
            kwb.c(1, new oe1(pbfVar, oyVar, eveVar, a, (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        wbf wbfVar = this.b;
        if (this.f == que.TYPE_THICK) {
            i = 24603;
        } else {
            i = 24602;
        }
        int i2 = i;
        short s = wueVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (wbfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (wbfVar.b.get() != -1 && elapsedRealtime3 - wbfVar.b.get() <= 1800000) {
                return;
            }
            wbfVar.a.i(new wsb(0, Arrays.asList(new em7(i2, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new xi2(wbfVar, elapsedRealtime3, (byte) 10));
        }
    }
}
