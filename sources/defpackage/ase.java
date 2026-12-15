package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
public final class ase extends kp6 {
    public boolean d;
    public final adf e;
    public final hrd f;
    public final qjf h;
    public final qdf n;

    public ase(us5 us5Var, hrd hrdVar, qjf qjfVar) {
        super((byte) 1);
        this.d = true;
        j7f.i(us5Var, "ImageLabelerOptions can not be null");
        this.f = hrdVar;
        this.h = qjfVar;
        vid vidVar = new vid();
        vidVar.b = Float.valueOf(us5Var.a);
        this.e = new adf(vidVar);
        this.n = new qdf(zm7.c().b(), (byte) 1);
    }

    @Override
    public final synchronized void d() {
        this.f.zzb();
        qjf qjfVar = this.h;
        ?? obj = new Object();
        obj.c = j8f.TYPE_THIN;
        qgc qgcVar = new qgc((byte) 19, false);
        qgcVar.b = this.e;
        wrd wrdVar = hsd.f;
        Object[] objArr = {o8f.NO_ERROR};
        qgf.a(1, objArr);
        qgcVar.c = new zud(1, objArr);
        obj.d = new rcf(qgcVar);
        j4c.c(1, new re1(qjfVar, new oy((eq) obj, 0), u8f.ON_DEVICE_IMAGE_LABEL_LOAD, qjfVar.b(), (byte) 4));
    }

    @Override
    public final synchronized void e() {
        this.f.zzc();
        this.d = true;
        qjf qjfVar = this.h;
        ?? obj = new Object();
        obj.c = j8f.TYPE_THIN;
        j4c.c(1, new re1(qjfVar, new oy((eq) obj, 0), u8f.ON_DEVICE_IMAGE_LABEL_CLOSE, qjfVar.b(), (byte) 4));
    }

    @Override
    public final Object h(sw5 sw5Var) {
        o8f o8fVar;
        ArrayList d;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                d = this.f.d(sw5Var);
                i(o8f.NO_ERROR, sw5Var, elapsedRealtime);
                this.d = false;
            } catch (an7 e) {
                if (e.a == 14) {
                    o8fVar = o8f.MODEL_NOT_DOWNLOADED;
                } else {
                    o8fVar = o8f.UNKNOWN_ERROR;
                }
                i(o8fVar, sw5Var, elapsedRealtime);
                throw e;
            }
        }
        return d;
    }

    public final void i(o8f o8fVar, sw5 sw5Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        qjf qjfVar = this.h;
        u8f u8fVar = u8f.ON_DEVICE_IMAGE_LABEL_DETECT;
        qjfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        if (qjfVar.c(u8fVar, elapsedRealtime2)) {
            qjfVar.i.put(u8fVar, Long.valueOf(elapsedRealtime2));
            ?? obj = new Object();
            obj.c = j8f.TYPE_THIN;
            zxd zxdVar = new zxd((byte) 11);
            mo2 mo2Var = new mo2((byte) 20, false);
            mo2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            mo2Var.c = o8fVar;
            mo2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            mo2Var.e = bool;
            mo2Var.f = bool;
            zxdVar.b = new b7f(mo2Var);
            Bitmap bitmap = sw5Var.a;
            j7f.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            eza ezaVar = new eza((byte) 18, false);
            ezaVar.b = z5f.BITMAP;
            ezaVar.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
            zxdVar.d = new j6f(ezaVar);
            zxdVar.c = this.e;
            obj.e = new gcf(zxdVar);
            j4c.c(1, new re1(qjfVar, new oy((eq) obj, 0), u8fVar, qjfVar.b(), (byte) 4));
        }
        zxd zxdVar2 = new zxd((byte) 4);
        zxdVar2.d = this.e;
        zxdVar2.b = o8fVar;
        zxdVar2.c = Boolean.valueOf(this.d);
        j4c.c(1, new kjf(this.h, new t4e(zxdVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        qdf qdfVar = this.n;
        short s = o8fVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (qdfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (qdfVar.b.get() != -1 && elapsedRealtime3 - qdfVar.b.get() <= 1800000) {
                return;
            }
            qdfVar.a.i(new mub(0, Arrays.asList(new rm7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new jj2(qdfVar, elapsedRealtime3, (byte) 12));
        }
    }
}
