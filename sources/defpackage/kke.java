package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
public final class kke extends qk6 {
    public boolean d = true;
    public final k5f e;
    public final pjd f;
    public final zbf g;
    public final z5f h;

    public kke(fo5 fo5Var, pjd pjdVar, zbf zbfVar) {
        hze.i(fo5Var, "ImageLabelerOptions can not be null");
        this.f = pjdVar;
        this.g = zbfVar;
        ptd ptdVar = new ptd();
        ptdVar.b = Float.valueOf(fo5Var.a);
        this.e = new k5f(ptdVar);
        this.h = new z5f(ni7.c().b(), (byte) 1);
    }

    @Override
    public final synchronized void b() {
        this.f.zzb();
        zbf zbfVar = this.g;
        ?? obj = new Object();
        obj.c = t0f.TYPE_THIN;
        nmb nmbVar = new nmb((byte) 19, false);
        nmbVar.b = this.e;
        ekd ekdVar = pkd.f;
        Object[] objArr = {y0f.NO_ERROR};
        s8f.a(1, objArr);
        nmbVar.c = new hnd(1, objArr);
        obj.d = new b5f(nmbVar);
        yqb.c(1, new ee1(zbfVar, new ry((eq) obj, 0), e1f.ON_DEVICE_IMAGE_LABEL_LOAD, zbfVar.b(), (byte) 3));
    }

    @Override
    public final synchronized void c() {
        this.f.zzc();
        this.d = true;
        zbf zbfVar = this.g;
        ?? obj = new Object();
        obj.c = t0f.TYPE_THIN;
        yqb.c(1, new ee1(zbfVar, new ry((eq) obj, 0), e1f.ON_DEVICE_IMAGE_LABEL_CLOSE, zbfVar.b(), (byte) 3));
    }

    @Override
    public final Object e(es5 es5Var) {
        y0f y0fVar;
        ArrayList a;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                a = this.f.a(es5Var);
                f(y0f.NO_ERROR, es5Var, elapsedRealtime);
                this.d = false;
            } catch (oi7 e) {
                if (e.a == 14) {
                    y0fVar = y0f.MODEL_NOT_DOWNLOADED;
                } else {
                    y0fVar = y0f.UNKNOWN_ERROR;
                }
                f(y0fVar, es5Var, elapsedRealtime);
                throw e;
            }
        }
        return a;
    }

    public final void f(y0f y0fVar, es5 es5Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        zbf zbfVar = this.g;
        e1f e1fVar = e1f.ON_DEVICE_IMAGE_LABEL_DETECT;
        zbfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        if (zbfVar.c(e1fVar, elapsedRealtime2)) {
            zbfVar.i.put(e1fVar, Long.valueOf(elapsedRealtime2));
            ?? obj = new Object();
            obj.c = t0f.TYPE_THIN;
            dvd dvdVar = new dvd((byte) 9);
            hn2 hn2Var = new hn2((byte) 21, false);
            hn2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            hn2Var.c = y0fVar;
            hn2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            hn2Var.e = bool;
            hn2Var.f = bool;
            dvdVar.b = new lze(hn2Var);
            Bitmap bitmap = es5Var.a;
            hze.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            ufb ufbVar = new ufb((byte) 17, false);
            ufbVar.b = jye.BITMAP;
            ufbVar.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
            dvdVar.d = new tye(ufbVar);
            dvdVar.c = this.e;
            obj.e = new q4f(dvdVar);
            yqb.c(1, new ee1(zbfVar, new ry((eq) obj, 0), e1fVar, zbfVar.b(), (byte) 3));
        }
        dvd dvdVar2 = new dvd((byte) 2);
        dvdVar2.d = this.e;
        dvdVar2.b = y0fVar;
        dvdVar2.c = Boolean.valueOf(this.d);
        yqb.c(1, new tbf(this.g, new cxd(dvdVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        z5f z5fVar = this.h;
        short s = y0fVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (z5fVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (z5fVar.b.get() != -1 && elapsedRealtime3 - z5fVar.b.get() <= 1800000) {
                return;
            }
            z5fVar.a.i(new jnb(0, Arrays.asList(new fi7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new gi2(z5fVar, elapsedRealtime3, (byte) 10));
        }
    }
}
