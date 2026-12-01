package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
public final class sme extends xl6 {
    public boolean d = true;
    public final s7f e;
    public final yld f;
    public final hef g;
    public final h8f h;

    public sme(lp5 lp5Var, yld yldVar, hef hefVar) {
        w1f.i(lp5Var, "ImageLabelerOptions can not be null");
        this.f = yldVar;
        this.g = hefVar;
        yed yedVar = new yed((byte) 8);
        yedVar.b = Float.valueOf(lp5Var.a);
        this.e = new s7f(yedVar);
        this.h = new h8f(vj7.c().b(), (byte) 1);
    }

    @Override
    public final synchronized void b() {
        this.f.zzb();
        hef hefVar = this.g;
        ?? obj = new Object();
        obj.c = c3f.TYPE_THIN;
        pob pobVar = new pob((byte) 19, false);
        pobVar.b = this.e;
        nmd nmdVar = ymd.f;
        Object[] objArr = {h3f.NO_ERROR};
        cbf.a(1, objArr);
        pobVar.c = new rpd(1, objArr);
        obj.d = new j7f(pobVar);
        nsb.c(1, new rd1(hefVar, new px((dp) obj, 0), n3f.ON_DEVICE_IMAGE_LABEL_LOAD, hefVar.b(), (byte) 4));
    }

    @Override
    public final synchronized void c() {
        this.f.zzc();
        this.d = true;
        hef hefVar = this.g;
        ?? obj = new Object();
        obj.c = c3f.TYPE_THIN;
        nsb.c(1, new rd1(hefVar, new px((dp) obj, 0), n3f.ON_DEVICE_IMAGE_LABEL_CLOSE, hefVar.b(), (byte) 4));
    }

    @Override
    public final Object e(jt5 jt5Var) {
        h3f h3fVar;
        ArrayList a;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                a = this.f.a(jt5Var);
                f(h3f.NO_ERROR, jt5Var, elapsedRealtime);
                this.d = false;
            } catch (wj7 e) {
                if (e.a == 14) {
                    h3fVar = h3f.MODEL_NOT_DOWNLOADED;
                } else {
                    h3fVar = h3f.UNKNOWN_ERROR;
                }
                f(h3fVar, jt5Var, elapsedRealtime);
                throw e;
            }
        }
        return a;
    }

    public final void f(h3f h3fVar, jt5 jt5Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        hef hefVar = this.g;
        n3f n3fVar = n3f.ON_DEVICE_IMAGE_LABEL_DETECT;
        hefVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        if (hefVar.c(n3fVar, elapsedRealtime2)) {
            hefVar.i.put(n3fVar, Long.valueOf(elapsedRealtime2));
            ?? obj = new Object();
            obj.c = c3f.TYPE_THIN;
            mxd mxdVar = new mxd((byte) 9);
            dn2 dn2Var = new dn2((byte) 20, false);
            dn2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            dn2Var.c = h3fVar;
            dn2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            dn2Var.e = bool;
            dn2Var.f = bool;
            mxdVar.b = new u1f(dn2Var);
            Bitmap bitmap = jt5Var.a;
            w1f.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            whb whbVar = new whb((byte) 17, false);
            whbVar.b = s0f.BITMAP;
            whbVar.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
            mxdVar.d = new c1f(whbVar);
            mxdVar.c = this.e;
            obj.e = new y6f(mxdVar);
            nsb.c(1, new rd1(hefVar, new px((dp) obj, 0), n3fVar, hefVar.b(), (byte) 4));
        }
        mxd mxdVar2 = new mxd((byte) 2);
        mxdVar2.d = this.e;
        mxdVar2.b = h3fVar;
        mxdVar2.c = Boolean.valueOf(this.d);
        nsb.c(1, new bef(this.g, new kzd(mxdVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        h8f h8fVar = this.h;
        short s = h3fVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (h8fVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (h8fVar.b.get() != -1 && elapsedRealtime3 - h8fVar.b.get() <= 1800000) {
                return;
            }
            h8fVar.a.i(new lpb(0, Arrays.asList(new nj7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new bi2(h8fVar, elapsedRealtime3, (byte) 11));
        }
    }
}
