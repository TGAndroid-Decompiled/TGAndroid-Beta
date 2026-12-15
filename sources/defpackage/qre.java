package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
public final class qre extends ip6 {
    public boolean d;
    public final qcf e;
    public final xqd f;
    public final gjf h;
    public final gdf n;

    public qre(ss5 ss5Var, xqd xqdVar, gjf gjfVar) {
        super((byte) 1);
        this.d = true;
        z6f.i(ss5Var, "ImageLabelerOptions can not be null");
        this.f = xqdVar;
        this.h = gjfVar;
        mid midVar = new mid();
        midVar.b = Float.valueOf(ss5Var.a);
        this.e = new qcf(midVar);
        this.n = new gdf(wm7.c().b(), (byte) 1);
    }

    @Override
    public final synchronized void d() {
        this.f.zzb();
        gjf gjfVar = this.h;
        ?? obj = new Object();
        obj.c = z7f.TYPE_THIN;
        bza bzaVar = new bza((byte) 23, false);
        bzaVar.b = this.e;
        mrd mrdVar = xrd.f;
        Object[] objArr = {e8f.NO_ERROR};
        ggf.a(1, objArr);
        bzaVar.c = new pud(1, objArr);
        obj.d = new hcf(bzaVar);
        c4c.c(1, new re1(gjfVar, new oy((eq) obj, 0), k8f.ON_DEVICE_IMAGE_LABEL_LOAD, gjfVar.b(), (byte) 4));
    }

    @Override
    public final synchronized void e() {
        this.f.zzc();
        this.d = true;
        gjf gjfVar = this.h;
        ?? obj = new Object();
        obj.c = z7f.TYPE_THIN;
        c4c.c(1, new re1(gjfVar, new oy((eq) obj, 0), k8f.ON_DEVICE_IMAGE_LABEL_CLOSE, gjfVar.b(), (byte) 4));
    }

    @Override
    public final Object h(qw5 qw5Var) {
        e8f e8fVar;
        ArrayList d;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                d = this.f.d(qw5Var);
                i(e8f.NO_ERROR, qw5Var, elapsedRealtime);
                this.d = false;
            } catch (xm7 e) {
                if (e.a == 14) {
                    e8fVar = e8f.MODEL_NOT_DOWNLOADED;
                } else {
                    e8fVar = e8f.UNKNOWN_ERROR;
                }
                i(e8fVar, qw5Var, elapsedRealtime);
                throw e;
            }
        }
        return d;
    }

    public final void i(e8f e8fVar, qw5 qw5Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        gjf gjfVar = this.h;
        k8f k8fVar = k8f.ON_DEVICE_IMAGE_LABEL_DETECT;
        gjfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        if (gjfVar.c(k8fVar, elapsedRealtime2)) {
            gjfVar.i.put(k8fVar, Long.valueOf(elapsedRealtime2));
            ?? obj = new Object();
            obj.c = z7f.TYPE_THIN;
            pxd pxdVar = new pxd((byte) 11);
            mo2 mo2Var = new mo2((byte) 20, false);
            mo2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            mo2Var.c = e8fVar;
            mo2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            mo2Var.e = bool;
            mo2Var.f = bool;
            pxdVar.b = new r6f(mo2Var);
            Bitmap bitmap = qw5Var.a;
            z6f.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            jgc jgcVar = new jgc((byte) 16, false);
            jgcVar.b = p5f.BITMAP;
            jgcVar.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
            pxdVar.d = new z5f(jgcVar);
            pxdVar.c = this.e;
            obj.e = new wbf(pxdVar);
            c4c.c(1, new re1(gjfVar, new oy((eq) obj, 0), k8fVar, gjfVar.b(), (byte) 4));
        }
        pxd pxdVar2 = new pxd((byte) 4);
        pxdVar2.d = this.e;
        pxdVar2.b = e8fVar;
        pxdVar2.c = Boolean.valueOf(this.d);
        c4c.c(1, new ajf(this.h, new j4e(pxdVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        gdf gdfVar = this.n;
        short s = e8fVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (gdfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (gdfVar.b.get() != -1 && elapsedRealtime3 - gdfVar.b.get() <= 1800000) {
                return;
            }
            gdfVar.a.i(new fub(0, Arrays.asList(new om7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new jj2(gdfVar, elapsedRealtime3, (byte) 12));
        }
    }
}
