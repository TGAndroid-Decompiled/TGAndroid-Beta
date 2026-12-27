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
public final class dc6 implements bc6 {
    public final m9h a;
    public final t9h b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final psg f;

    public dc6(zhg zhgVar, m9h m9hVar, Executor executor) {
        this.a = m9hVar;
        this.c = executor;
        this.d = new AtomicReference(zhgVar);
        zhgVar.getClass();
        this.f = psg.TYPE_THICK;
        this.b = new t9h(bu7.c().b(), (byte) 0);
    }

    public static final gsg f() {
        rff rffVar = new rff((byte) 7);
        rffVar.b = Float.valueOf(-1.0f);
        return new gsg(rffVar);
    }

    @Override
    public final ig4[] a() {
        return this.f == psg.TYPE_THICK ? la8.a : new ig4[]{la8.b};
    }

    @Override
    @j88(vf6.ON_DESTROY)
    public void close() {
        String a;
        zhg zhgVar = (zhg) this.d.getAndSet(null);
        if (zhgVar == null) {
            return;
        }
        this.e.cancel();
        zhgVar.t(this.c);
        ira iraVar = new ira((byte) 22, false);
        iraVar.d = this.f;
        nof nofVar = new nof((byte) 13);
        nofVar.c = f();
        iraVar.e = new b0h(nofVar);
        rz rzVar = new rz(iraVar, 1);
        m9h m9hVar = this.a;
        Task task = m9hVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = sf6.c.a(m9hVar.g);
        }
        kuf.a(1, new cg1(m9hVar, rzVar, dtg.ON_DEVICE_LANGUAGE_IDENTIFICATION_CLOSE, a, (byte) 3));
    }

    public final Task d(final String str) {
        boolean z;
        g4h.i(str, "Text can not be null");
        final zhg zhgVar = (zhg) this.d.get();
        if (zhgVar != null) {
            z = true;
        } else {
            z = false;
        }
        g4h.j("LanguageIdentification has been closed", z);
        final boolean z2 = !((AtomicBoolean) zhgVar.c).get();
        return zhgVar.a(this.c, new Callable() {
            @Override
            public final Object call() {
                dc6 dc6Var = dc6.this;
                zhg zhgVar2 = zhgVar;
                String str2 = str;
                boolean z3 = z2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String u = zhgVar2.u(str2.substring(0, Math.min(str2.length(), 200)));
                    g9a g9aVar = new g9a((byte) 28, false);
                    rff rffVar = new rff((byte) 8);
                    rffVar.b = u;
                    g9aVar.b = new yxg(rffVar);
                    dc6Var.e(elapsedRealtime, z3, new bzg(g9aVar), vsg.NO_ERROR);
                    return u;
                } catch (RuntimeException e) {
                    dc6Var.e(elapsedRealtime, z3, null, vsg.UNKNOWN_ERROR);
                    throw e;
                }
            }
        }, this.e.getToken());
    }

    public final void e(long j, boolean z, bzg bzgVar, vsg vsgVar) {
        String a;
        int i;
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        m9h m9hVar = this.a;
        dtg dtgVar = dtg.ON_DEVICE_LANGUAGE_IDENTIFICATION_DETECT;
        m9hVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = m9hVar.i;
        if (hashMap.get(dtgVar) == null || elapsedRealtime2 - ((Long) hashMap.get(dtgVar)).longValue() > 30000) {
            hashMap.put(dtgVar, Long.valueOf(elapsedRealtime2));
            nof nofVar = new nof((byte) 13);
            nofVar.c = f();
            nof nofVar2 = new nof((byte) 12);
            nofVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            nofVar2.d = Boolean.valueOf(z);
            nofVar2.c = vsgVar;
            nofVar.b = new drg(nofVar2);
            if (bzgVar != null) {
                nofVar.d = bzgVar;
            }
            ira iraVar = new ira((byte) 22, false);
            iraVar.d = this.f;
            iraVar.e = new b0h(nofVar);
            rz rzVar = new rz(iraVar, 0);
            Task task = m9hVar.e;
            if (task.isSuccessful()) {
                a = (String) task.getResult();
            } else {
                a = sf6.c.a(m9hVar.g);
            }
            kuf.a(1, new cg1(m9hVar, rzVar, dtgVar, a, (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        t9h t9hVar = this.b;
        if (this.f == psg.TYPE_THICK) {
            i = 24603;
        } else {
            i = 24602;
        }
        int i2 = i;
        short s = vsgVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (t9hVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (t9hVar.b.get() != -1 && elapsedRealtime3 - t9hVar.b.get() <= 1800000) {
                return;
            }
            t9hVar.a.i(new vnd(0, Arrays.asList(new tt7(i2, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new gl2(t9hVar, elapsedRealtime3, (byte) 13));
        }
    }
}
