package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
public final class pme extends wl6 {
    public boolean d = true;
    public final p7f e;
    public final vld f;
    public final eef g;
    public final e8f h;

    public pme(kp5 kp5Var, vld vldVar, eef eefVar) {
        t1f.i(kp5Var, "ImageLabelerOptions can not be null");
        this.f = vldVar;
        this.g = eefVar;
        ved vedVar = new ved((byte) 8);
        vedVar.b = Float.valueOf(kp5Var.a);
        this.e = new p7f(vedVar);
        this.h = new e8f(uj7.c().b(), (byte) 1);
    }

    @Override
    public final synchronized void b() {
        this.f.zzb();
        eef eefVar = this.g;
        ?? obj = new Object();
        obj.c = z2f.TYPE_THIN;
        mob mobVar = new mob((byte) 19, false);
        mobVar.b = this.e;
        kmd kmdVar = vmd.f;
        Object[] objArr = {e3f.NO_ERROR};
        zaf.a(1, objArr);
        mobVar.c = new opd(1, objArr);
        obj.d = new g7f(mobVar);
        ksb.c(1, new rd1(eefVar, new px((dp) obj, 0), k3f.ON_DEVICE_IMAGE_LABEL_LOAD, eefVar.b(), (byte) 4));
    }

    @Override
    public final synchronized void c() {
        this.f.zzc();
        this.d = true;
        eef eefVar = this.g;
        ?? obj = new Object();
        obj.c = z2f.TYPE_THIN;
        ksb.c(1, new rd1(eefVar, new px((dp) obj, 0), k3f.ON_DEVICE_IMAGE_LABEL_CLOSE, eefVar.b(), (byte) 4));
    }

    @Override
    public final Object e(it5 it5Var) {
        e3f e3fVar;
        ArrayList a;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                a = this.f.a(it5Var);
                f(e3f.NO_ERROR, it5Var, elapsedRealtime);
                this.d = false;
            } catch (vj7 e) {
                if (e.a == 14) {
                    e3fVar = e3f.MODEL_NOT_DOWNLOADED;
                } else {
                    e3fVar = e3f.UNKNOWN_ERROR;
                }
                f(e3fVar, it5Var, elapsedRealtime);
                throw e;
            }
        }
        return a;
    }

    public final void f(e3f e3fVar, it5 it5Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        eef eefVar = this.g;
        k3f k3fVar = k3f.ON_DEVICE_IMAGE_LABEL_DETECT;
        eefVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        if (eefVar.c(k3fVar, elapsedRealtime2)) {
            eefVar.i.put(k3fVar, Long.valueOf(elapsedRealtime2));
            ?? obj = new Object();
            obj.c = z2f.TYPE_THIN;
            jxd jxdVar = new jxd((byte) 9);
            dn2 dn2Var = new dn2((byte) 20, false);
            dn2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            dn2Var.c = e3fVar;
            dn2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            dn2Var.e = bool;
            dn2Var.f = bool;
            jxdVar.b = new r1f(dn2Var);
            Bitmap bitmap = it5Var.a;
            t1f.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            thb thbVar = new thb((byte) 17, false);
            thbVar.b = p0f.BITMAP;
            thbVar.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
            jxdVar.d = new z0f(thbVar);
            jxdVar.c = this.e;
            obj.e = new v6f(jxdVar);
            ksb.c(1, new rd1(eefVar, new px((dp) obj, 0), k3fVar, eefVar.b(), (byte) 4));
        }
        jxd jxdVar2 = new jxd((byte) 2);
        jxdVar2.d = this.e;
        jxdVar2.b = e3fVar;
        jxdVar2.c = Boolean.valueOf(this.d);
        ksb.c(1, new ydf(this.g, new hzd(jxdVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        e8f e8fVar = this.h;
        short s = e3fVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (e8fVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (e8fVar.b.get() != -1 && elapsedRealtime3 - e8fVar.b.get() <= 1800000) {
                return;
            }
            e8fVar.a.i(new ipb(0, Arrays.asList(new mj7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new bi2(e8fVar, elapsedRealtime3, (byte) 11));
        }
    }
}
