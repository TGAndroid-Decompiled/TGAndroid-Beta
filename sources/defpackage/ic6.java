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
public final class ic6 implements gc6 {
    public final xof a;
    public final epf b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final a8f f;

    public ic6(kxe kxeVar, xof xofVar, Executor executor) {
        this.a = xofVar;
        this.c = executor;
        this.d = new AtomicReference(kxeVar);
        kxeVar.getClass();
        this.f = a8f.TYPE_THICK;
        this.b = new epf(rt7.c().b(), (byte) 0);
    }

    public static final r7f f() {
        kkd kkdVar = new kkd();
        kkdVar.b = Float.valueOf(-1.0f);
        return new r7f(kkdVar);
    }

    @Override
    public final ng4[] a() {
        return this.f == a8f.TYPE_THICK ? s98.a : new ng4[]{s98.b};
    }

    @Override
    @r78(ag6.ON_DESTROY)
    public void close() {
        String a;
        kxe kxeVar = (kxe) this.d.getAndSet(null);
        if (kxeVar == null) {
            return;
        }
        this.e.cancel();
        kxeVar.t(this.c);
        fld fldVar = new fld((byte) 21, false);
        fldVar.d = this.f;
        x3e x3eVar = new x3e((byte) 13);
        x3eVar.c = f();
        fldVar.e = new mff(x3eVar);
        tz tzVar = new tz(fldVar, 1);
        xof xofVar = this.a;
        Task task = xofVar.e;
        if (task.isSuccessful()) {
            a = (String) task.getResult();
        } else {
            a = xf6.c.a(xofVar.g);
        }
        u9e.a(1, new gg1(xofVar, tzVar, o8f.ON_DEVICE_LANGUAGE_IDENTIFICATION_CLOSE, a, (byte) 3));
    }

    public final Task d(final String str) {
        boolean z;
        rjf.i(str, "Text can not be null");
        final kxe kxeVar = (kxe) this.d.get();
        if (kxeVar != null) {
            z = true;
        } else {
            z = false;
        }
        rjf.j("LanguageIdentification has been closed", z);
        final boolean z2 = !((AtomicBoolean) kxeVar.c).get();
        return kxeVar.a(this.c, new Callable() {
            @Override
            public final Object call() {
                ic6 ic6Var = ic6.this;
                kxe kxeVar2 = kxeVar;
                String str2 = str;
                boolean z3 = z2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String u = kxeVar2.u(str2.substring(0, Math.min(str2.length(), 200)));
                    mkd mkdVar = new mkd((byte) 12);
                    a36 a36Var = new a36((byte) 3);
                    a36Var.b = u;
                    mkdVar.b = new jdf(a36Var);
                    ic6Var.e(elapsedRealtime, z3, new mef(mkdVar), g8f.NO_ERROR);
                    return u;
                } catch (RuntimeException e) {
                    ic6Var.e(elapsedRealtime, z3, null, g8f.UNKNOWN_ERROR);
                    throw e;
                }
            }
        }, this.e.getToken());
    }

    public final void e(long j, boolean z, mef mefVar, g8f g8fVar) {
        String a;
        int i;
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        xof xofVar = this.a;
        o8f o8fVar = o8f.ON_DEVICE_LANGUAGE_IDENTIFICATION_DETECT;
        xofVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = xofVar.i;
        if (hashMap.get(o8fVar) == null || elapsedRealtime2 - ((Long) hashMap.get(o8fVar)).longValue() > 30000) {
            hashMap.put(o8fVar, Long.valueOf(elapsedRealtime2));
            x3e x3eVar = new x3e((byte) 13);
            x3eVar.c = f();
            x3e x3eVar2 = new x3e((byte) 12);
            x3eVar2.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            x3eVar2.d = Boolean.valueOf(z);
            x3eVar2.c = g8fVar;
            x3eVar.b = new o6f(x3eVar2);
            if (mefVar != null) {
                x3eVar.d = mefVar;
            }
            fld fldVar = new fld((byte) 21, false);
            fldVar.d = this.f;
            fldVar.e = new mff(x3eVar);
            tz tzVar = new tz(fldVar, 0);
            Task task = xofVar.e;
            if (task.isSuccessful()) {
                a = (String) task.getResult();
            } else {
                a = xf6.c.a(xofVar.g);
            }
            u9e.a(1, new gg1(xofVar, tzVar, o8fVar, a, (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        epf epfVar = this.b;
        if (this.f == a8f.TYPE_THICK) {
            i = 24603;
        } else {
            i = 24602;
        }
        int i2 = i;
        short s = g8fVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (epfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (epfVar.b.get() != -1 && elapsedRealtime3 - epfVar.b.get() <= 1800000) {
                return;
            }
            epfVar.a.i(new k3c(0, Arrays.asList(new jt7(i2, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new nl2(epfVar, elapsedRealtime3, (byte) 13));
        }
    }
}
