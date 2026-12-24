package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
public final class mve extends bq6 {
    public boolean d;
    public final mgf e;
    public final tud f;
    public final cnf h;
    public final bhf n;

    public mve(it5 it5Var, tud tudVar, cnf cnfVar) {
        super((byte) 1);
        this.d = true;
        raf.i(it5Var, "ImageLabelerOptions can not be null");
        this.f = tudVar;
        this.h = cnfVar;
        dgd dgdVar = new dgd((byte) 12);
        dgdVar.b = Float.valueOf(it5Var.a);
        this.e = new mgf(dgdVar);
        this.n = new bhf(eo7.c().b(), (byte) 1);
    }

    @Override
    public final synchronized void d() {
        this.f.zzb();
        cnf cnfVar = this.h;
        ?? obj = new Object();
        obj.c = vbf.TYPE_THIN;
        zob zobVar = new zob((byte) 21, false);
        zobVar.b = this.e;
        ivd ivdVar = tvd.f;
        Object[] objArr = {acf.NO_ERROR};
        zjf.a(1, objArr);
        zobVar.c = new myd(1, objArr);
        obj.d = new dgf(zobVar);
        m0c.c(1, new ne1(cnfVar, new oy((eq) obj, 0), gcf.ON_DEVICE_IMAGE_LABEL_LOAD, cnfVar.b(), (byte) 4));
    }

    @Override
    public final synchronized void e() {
        this.f.zzc();
        this.d = true;
        cnf cnfVar = this.h;
        ?? obj = new Object();
        obj.c = vbf.TYPE_THIN;
        m0c.c(1, new ne1(cnfVar, new oy((eq) obj, 0), gcf.ON_DEVICE_IMAGE_LABEL_CLOSE, cnfVar.b(), (byte) 4));
    }

    @Override
    public final Object h(fx5 fx5Var) {
        acf acfVar;
        ArrayList d;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                d = this.f.d(fx5Var);
                i(acf.NO_ERROR, fx5Var, elapsedRealtime);
                this.d = false;
            } catch (fo7 e) {
                if (e.a == 14) {
                    acfVar = acf.MODEL_NOT_DOWNLOADED;
                } else {
                    acfVar = acf.UNKNOWN_ERROR;
                }
                i(acfVar, fx5Var, elapsedRealtime);
                throw e;
            }
        }
        return d;
    }

    public final void i(acf acfVar, fx5 fx5Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        cnf cnfVar = this.h;
        gcf gcfVar = gcf.ON_DEVICE_IMAGE_LABEL_DETECT;
        cnfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        if (cnfVar.c(gcfVar, elapsedRealtime2)) {
            cnfVar.i.put(gcfVar, Long.valueOf(elapsedRealtime2));
            ?? obj = new Object();
            obj.c = vbf.TYPE_THIN;
            b0e b0eVar = new b0e((byte) 12);
            ko2 ko2Var = new ko2((byte) 19, false);
            ko2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            ko2Var.c = acfVar;
            ko2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            ko2Var.e = bool;
            ko2Var.f = bool;
            b0eVar.b = new naf(ko2Var);
            Bitmap bitmap = fx5Var.a;
            raf.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            awb awbVar = new awb((byte) 15, false);
            awbVar.b = l9f.BITMAP;
            awbVar.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
            b0eVar.d = new v9f(awbVar);
            b0eVar.c = this.e;
            obj.e = new sff(b0eVar);
            m0c.c(1, new ne1(cnfVar, new oy((eq) obj, 0), gcfVar, cnfVar.b(), (byte) 4));
        }
        b0e b0eVar2 = new b0e((byte) 5);
        b0eVar2.d = this.e;
        b0eVar2.b = acfVar;
        b0eVar2.c = Boolean.valueOf(this.d);
        m0c.c(1, new wmf(this.h, new f8e(b0eVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        bhf bhfVar = this.n;
        short s = acfVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (bhfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (bhfVar.b.get() != -1 && elapsedRealtime3 - bhfVar.b.get() <= 1800000) {
                return;
            }
            bhfVar.a.i(new wwb(0, Arrays.asList(new wn7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new jj2(bhfVar, elapsedRealtime3, (byte) 12));
        }
    }
}
