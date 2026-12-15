package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
public final class ese extends np6 {
    public boolean d;
    public final edf e;
    public final lrd f;
    public final ujf h;
    public final udf n;

    public ese(xs5 xs5Var, lrd lrdVar, ujf ujfVar) {
        super((byte) 1);
        this.d = true;
        n7f.i(xs5Var, "ImageLabelerOptions can not be null");
        this.f = lrdVar;
        this.h = ujfVar;
        zid zidVar = new zid();
        zidVar.b = Float.valueOf(xs5Var.a);
        this.e = new edf(zidVar);
        this.n = new udf(cn7.c().b(), (byte) 1);
    }

    @Override
    public final synchronized void d() {
        this.f.zzb();
        ujf ujfVar = this.h;
        ?? obj = new Object();
        obj.c = n8f.TYPE_THIN;
        ugc ugcVar = new ugc((byte) 19, false);
        ugcVar.b = this.e;
        asd asdVar = lsd.f;
        Object[] objArr = {s8f.NO_ERROR};
        ugf.a(1, objArr);
        ugcVar.c = new dvd(1, objArr);
        obj.d = new vcf(ugcVar);
        n4c.c(1, new re1(ujfVar, new oy((eq) obj, 0), y8f.ON_DEVICE_IMAGE_LABEL_LOAD, ujfVar.b(), (byte) 4));
    }

    @Override
    public final synchronized void e() {
        this.f.zzc();
        this.d = true;
        ujf ujfVar = this.h;
        ?? obj = new Object();
        obj.c = n8f.TYPE_THIN;
        n4c.c(1, new re1(ujfVar, new oy((eq) obj, 0), y8f.ON_DEVICE_IMAGE_LABEL_CLOSE, ujfVar.b(), (byte) 4));
    }

    @Override
    public final Object h(vw5 vw5Var) {
        s8f s8fVar;
        ArrayList d;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                d = this.f.d(vw5Var);
                i(s8f.NO_ERROR, vw5Var, elapsedRealtime);
                this.d = false;
            } catch (dn7 e) {
                if (e.a == 14) {
                    s8fVar = s8f.MODEL_NOT_DOWNLOADED;
                } else {
                    s8fVar = s8f.UNKNOWN_ERROR;
                }
                i(s8fVar, vw5Var, elapsedRealtime);
                throw e;
            }
        }
        return d;
    }

    public final void i(s8f s8fVar, vw5 vw5Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        ujf ujfVar = this.h;
        y8f y8fVar = y8f.ON_DEVICE_IMAGE_LABEL_DETECT;
        ujfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        if (ujfVar.c(y8fVar, elapsedRealtime2)) {
            ujfVar.i.put(y8fVar, Long.valueOf(elapsedRealtime2));
            ?? obj = new Object();
            obj.c = n8f.TYPE_THIN;
            dyd dydVar = new dyd((byte) 11);
            mo2 mo2Var = new mo2((byte) 20, false);
            mo2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            mo2Var.c = s8fVar;
            mo2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            mo2Var.e = bool;
            mo2Var.f = bool;
            dydVar.b = new f7f(mo2Var);
            Bitmap bitmap = vw5Var.a;
            n7f.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            hza hzaVar = new hza((byte) 18, false);
            hzaVar.b = d6f.BITMAP;
            hzaVar.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
            dydVar.d = new n6f(hzaVar);
            dydVar.c = this.e;
            obj.e = new kcf(dydVar);
            n4c.c(1, new re1(ujfVar, new oy((eq) obj, 0), y8fVar, ujfVar.b(), (byte) 4));
        }
        dyd dydVar2 = new dyd((byte) 4);
        dydVar2.d = this.e;
        dydVar2.b = s8fVar;
        dydVar2.c = Boolean.valueOf(this.d);
        n4c.c(1, new ojf(this.h, new x4e(dydVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        udf udfVar = this.n;
        short s = s8fVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (udfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (udfVar.b.get() != -1 && elapsedRealtime3 - udfVar.b.get() <= 1800000) {
                return;
            }
            udfVar.a.i(new qub(0, Arrays.asList(new um7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new jj2(udfVar, elapsedRealtime3, (byte) 12));
        }
    }
}
