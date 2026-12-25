package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
public final class p3f extends aw6 {
    public boolean d;
    public final oof e;
    public final x2e f;
    public final evf h;
    public final epf n;

    public p3f(vy5 vy5Var, x2e x2eVar, evf evfVar) {
        super((byte) 1);
        this.d = true;
        rjf.i(vy5Var, "ImageLabelerOptions can not be null");
        this.f = x2eVar;
        this.h = evfVar;
        yce yceVar = new yce((byte) 6);
        yceVar.b = Float.valueOf(vy5Var.a);
        this.e = new oof(yceVar);
        this.n = new epf(rt7.c().b(), (byte) 1);
    }

    @Override
    public final synchronized void h() {
        this.f.zzb();
        evf evfVar = this.h;
        ?? obj = new Object();
        obj.c = yjf.TYPE_THIN;
        t7b t7bVar = new t7b((byte) 24, false);
        t7bVar.b = this.e;
        m3e m3eVar = v3e.f;
        Object[] objArr = {dkf.NO_ERROR};
        ssf.a(1, objArr);
        t7bVar.c = new p6e(1, objArr);
        obj.d = new fof(t7bVar);
        u9e.a(1, new gg1(evfVar, new tz((fr) obj, 0), jkf.ON_DEVICE_IMAGE_LABEL_LOAD, evfVar.b(), (byte) 4));
    }

    @Override
    public final synchronized void l() {
        this.f.zzc();
        this.d = true;
        evf evfVar = this.h;
        ?? obj = new Object();
        obj.c = yjf.TYPE_THIN;
        u9e.a(1, new gg1(evfVar, new tz((fr) obj, 0), jkf.ON_DEVICE_IMAGE_LABEL_CLOSE, evfVar.b(), (byte) 4));
    }

    @Override
    public final Object u(t26 t26Var) {
        dkf dkfVar;
        ArrayList e;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                e = this.f.e(t26Var);
                v(dkf.NO_ERROR, t26Var, elapsedRealtime);
                this.d = false;
            } catch (st7 e2) {
                if (e2.a == 14) {
                    dkfVar = dkf.MODEL_NOT_DOWNLOADED;
                } else {
                    dkfVar = dkf.UNKNOWN_ERROR;
                }
                v(dkfVar, t26Var, elapsedRealtime);
                throw e2;
            }
        }
        return e;
    }

    public final void v(dkf dkfVar, t26 t26Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        evf evfVar = this.h;
        jkf jkfVar = jkf.ON_DEVICE_IMAGE_LABEL_DETECT;
        evfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        if (evfVar.c(jkfVar, elapsedRealtime2)) {
            evfVar.i.put(jkfVar, Long.valueOf(elapsedRealtime2));
            ?? obj = new Object();
            obj.c = yjf.TYPE_THIN;
            x3e x3eVar = new x3e((byte) 15);
            pq2 pq2Var = new pq2((byte) 22, false);
            pq2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            pq2Var.c = dkfVar;
            pq2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            pq2Var.e = bool;
            pq2Var.f = bool;
            x3eVar.b = new qif(pq2Var);
            Bitmap bitmap = t26Var.a;
            rjf.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            f5b f5bVar = new f5b((byte) 19, false);
            f5bVar.b = ohf.BITMAP;
            f5bVar.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
            x3eVar.d = new yhf(f5bVar);
            x3eVar.c = this.e;
            obj.e = new unf(x3eVar);
            u9e.a(1, new gg1(evfVar, new tz((fr) obj, 0), jkfVar, evfVar.b(), (byte) 4));
        }
        x3e x3eVar2 = new x3e((byte) 8);
        x3eVar2.d = this.e;
        x3eVar2.b = dkfVar;
        x3eVar2.c = Boolean.valueOf(this.d);
        u9e.a(1, new yuf(this.h, new jge(x3eVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        epf epfVar = this.n;
        short s = dkfVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (epfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (epfVar.b.get() != -1 && elapsedRealtime3 - epfVar.b.get() <= 1800000) {
                return;
            }
            epfVar.a.i(new k3c(0, Arrays.asList(new jt7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new nl2(epfVar, elapsedRealtime3, (byte) 14));
        }
    }
}
