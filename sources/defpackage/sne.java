package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
public final class sne extends rm6 {
    public boolean d;
    public final t8f e;
    public final zmd f;
    public final iff h;
    public final i9f n;

    public sne(fq5 fq5Var, zmd zmdVar, iff iffVar) {
        super((byte) 1);
        this.d = true;
        v2f.i(fq5Var, "ImageLabelerOptions can not be null");
        this.f = zmdVar;
        this.h = iffVar;
        ?? obj = new Object();
        obj.a = Float.valueOf(fq5Var.a);
        this.e = new t8f(obj);
        this.n = new i9f(pk7.c().b(), (byte) 1);
    }

    @Override
    public final synchronized void d() {
        this.f.zzb();
        iff iffVar = this.h;
        ?? obj = new Object();
        obj.c = b4f.TYPE_THIN;
        qib qibVar = new qib((byte) 21, false);
        qibVar.b = this.e;
        ond ondVar = znd.f;
        Object[] objArr = {g4f.NO_ERROR};
        dcf.a(1, objArr);
        qibVar.c = new sqd(1, objArr);
        obj.d = new j8f(qibVar);
        utb.c(1, new de1(iffVar, new dy((qp) obj, 0), m4f.ON_DEVICE_IMAGE_LABEL_LOAD, iffVar.b(), (byte) 4));
    }

    @Override
    public final synchronized void e() {
        this.f.zzc();
        this.d = true;
        iff iffVar = this.h;
        ?? obj = new Object();
        obj.c = b4f.TYPE_THIN;
        utb.c(1, new de1(iffVar, new dy((qp) obj, 0), m4f.ON_DEVICE_IMAGE_LABEL_CLOSE, iffVar.b(), (byte) 4));
    }

    @Override
    public final Object h(du5 du5Var) {
        g4f g4fVar;
        ArrayList a;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                a = this.f.a(du5Var);
                i(g4f.NO_ERROR, du5Var, elapsedRealtime);
                this.d = false;
            } catch (qk7 e) {
                if (e.a == 14) {
                    g4fVar = g4f.MODEL_NOT_DOWNLOADED;
                } else {
                    g4fVar = g4f.UNKNOWN_ERROR;
                }
                i(g4fVar, du5Var, elapsedRealtime);
                throw e;
            }
        }
        return a;
    }

    public final void i(g4f g4fVar, du5 du5Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        iff iffVar = this.h;
        m4f m4fVar = m4f.ON_DEVICE_IMAGE_LABEL_DETECT;
        iffVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        if (iffVar.c(m4fVar, elapsedRealtime2)) {
            iffVar.i.put(m4fVar, Long.valueOf(elapsedRealtime2));
            ?? obj = new Object();
            obj.c = b4f.TYPE_THIN;
            nyd nydVar = new nyd((byte) 9);
            rn2 rn2Var = new rn2((byte) 20, false);
            rn2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            rn2Var.c = g4fVar;
            rn2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            rn2Var.e = bool;
            rn2Var.f = bool;
            nydVar.b = new t2f(rn2Var);
            Bitmap bitmap = du5Var.a;
            v2f.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            jpb jpbVar = new jpb((byte) 15, false);
            jpbVar.b = r1f.BITMAP;
            jpbVar.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
            nydVar.d = new b2f(jpbVar);
            nydVar.c = this.e;
            obj.e = new y7f(nydVar);
            utb.c(1, new de1(iffVar, new dy((qp) obj, 0), m4fVar, iffVar.b(), (byte) 4));
        }
        nyd nydVar2 = new nyd((byte) 2);
        nydVar2.d = this.e;
        nydVar2.b = g4fVar;
        nydVar2.c = Boolean.valueOf(this.d);
        utb.c(1, new cff(this.h, new l0e(nydVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        i9f i9fVar = this.n;
        short s = g4fVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (i9fVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (i9fVar.b.get() != -1 && elapsedRealtime3 - i9fVar.b.get() <= 1800000) {
                return;
            }
            i9fVar.a.i(new gqb(0, Arrays.asList(new hk7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new oi2(i9fVar, elapsedRealtime3, (byte) 11));
        }
    }
}
