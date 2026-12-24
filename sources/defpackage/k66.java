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
public final class k66 implements i66 {
    public final vgf a;
    public final bhf b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final xze f;

    public k66(hpe hpeVar, vgf vgfVar, Executor executor) {
        this.a = vgfVar;
        this.c = executor;
        this.d = new AtomicReference(hpeVar);
        hpeVar.getClass();
        this.f = xze.TYPE_THICK;
        this.b = new bhf(eo7.c().b(), (byte) 0);
    }

    public static final oze f() {
        oq9 oq9Var = new oq9((byte) 26);
        oq9Var.b = Float.valueOf(-1.0f);
        return new oze(oq9Var);
    }

    @Override
    public final vb4[] a() {
        return this.f == xze.TYPE_THICK ? c48.a : new vb4[]{c48.b};
    }

    @Override
    @c28(ca6.ON_DESTROY)
    public void close() {
        String a;
        hpe hpeVar = (hpe) this.d.getAndSet(null);
        if (hpeVar == null) {
            return;
        }
        this.e.cancel();
        hpeVar.g(this.c);
        ?? obj = new Object();
        obj.c = this.f;
        b0e b0eVar = new b0e((byte) 10);
        b0eVar.c = f();
        obj.d = new j7f(b0eVar);
        oy oyVar = new oy((xcd) obj, 1);
        vgf vgfVar = this.a;
        Task task = vgfVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = z96.c.a(vgfVar.g);
        }
        m0c.c(1, new ne1(vgfVar, oyVar, l0f.ON_DEVICE_LANGUAGE_IDENTIFICATION_CLOSE, a, (byte) 3));
    }

    public final Task d(final String str) {
        boolean z;
        raf.i(str, "Text can not be null");
        final hpe hpeVar = (hpe) this.d.get();
        if (hpeVar != null) {
            z = true;
        } else {
            z = false;
        }
        raf.j("LanguageIdentification has been closed", z);
        final boolean z2 = !((AtomicBoolean) hpeVar.c).get();
        return hpeVar.a(this.c, new Callable() {
            @Override
            public final Object call() {
                k66 k66Var = k66.this;
                hpe hpeVar2 = hpeVar;
                String str2 = str;
                boolean z3 = z2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String h = hpeVar2.h(str2.substring(0, Math.min(str2.length(), 200)));
                    ?? obj = new Object();
                    o36 o36Var = new o36((byte) 2);
                    o36Var.b = h;
                    obj.a = new g5f(o36Var);
                    k66Var.e(elapsedRealtime, z3, new j6f(obj), d0f.NO_ERROR);
                    return h;
                } catch (RuntimeException e) {
                    k66Var.e(elapsedRealtime, z3, null, d0f.UNKNOWN_ERROR);
                    throw e;
                }
            }
        }, this.e.getToken());
    }

    public final void e(long j, boolean z, j6f j6fVar, d0f d0fVar) {
        String a;
        int i;
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        vgf vgfVar = this.a;
        l0f l0fVar = l0f.ON_DEVICE_LANGUAGE_IDENTIFICATION_DETECT;
        vgfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = vgfVar.i;
        if (hashMap.get(l0fVar) == null || elapsedRealtime2 - ((Long) hashMap.get(l0fVar)).longValue() > 30000) {
            hashMap.put(l0fVar, Long.valueOf(elapsedRealtime2));
            b0e b0eVar = new b0e((byte) 10);
            b0eVar.c = f();
            b0e b0eVar2 = new b0e((byte) 9);
            b0eVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            b0eVar2.d = Boolean.valueOf(z);
            b0eVar2.c = d0fVar;
            b0eVar.b = new lye(b0eVar2);
            if (j6fVar != null) {
                b0eVar.d = j6fVar;
            }
            ?? obj = new Object();
            obj.c = this.f;
            obj.d = new j7f(b0eVar);
            oy oyVar = new oy((xcd) obj, 0);
            Task task = vgfVar.e;
            if (task.isSuccessful()) {
                a = (String) task.getResult();
            } else {
                a = z96.c.a(vgfVar.g);
            }
            m0c.c(1, new ne1(vgfVar, oyVar, l0fVar, a, (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        bhf bhfVar = this.b;
        if (this.f == xze.TYPE_THICK) {
            i = 24603;
        } else {
            i = 24602;
        }
        int i2 = i;
        short s = d0fVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (bhfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (bhfVar.b.get() != -1 && elapsedRealtime3 - bhfVar.b.get() <= 1800000) {
                return;
            }
            bhfVar.a.i(new wwb(0, Arrays.asList(new wn7(i2, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new jj2(bhfVar, elapsedRealtime3, (byte) 11));
        }
    }
}
