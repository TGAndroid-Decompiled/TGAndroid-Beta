package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
public final class rne extends sm6 {
    public boolean d;
    public final s8f e;
    public final ymd f;
    public final hff h;
    public final h9f n;

    public rne(gq5 gq5Var, ymd ymdVar, hff hffVar) {
        super((byte) 1);
        this.d = true;
        u2f.i(gq5Var, "ImageLabelerOptions can not be null");
        this.f = ymdVar;
        this.h = hffVar;
        ?? obj = new Object();
        obj.a = Float.valueOf(gq5Var.a);
        this.e = new s8f(obj);
        this.n = new h9f(pk7.c().b(), (byte) 1);
    }

    @Override
    public final synchronized void d() {
        this.f.zzb();
        hff hffVar = this.h;
        ?? obj = new Object();
        obj.c = a4f.TYPE_THIN;
        qib qibVar = new qib((byte) 21, false);
        qibVar.b = this.e;
        nnd nndVar = ynd.f;
        Object[] objArr = {f4f.NO_ERROR};
        ccf.a(1, objArr);
        qibVar.c = new rqd(1, objArr);
        obj.d = new i8f(qibVar);
        zzb.c(1, new ee1(hffVar, new ey((rp) obj, 0), l4f.ON_DEVICE_IMAGE_LABEL_LOAD, hffVar.b(), (byte) 4));
    }

    @Override
    public final synchronized void e() {
        this.f.zzc();
        this.d = true;
        hff hffVar = this.h;
        ?? obj = new Object();
        obj.c = a4f.TYPE_THIN;
        zzb.c(1, new ee1(hffVar, new ey((rp) obj, 0), l4f.ON_DEVICE_IMAGE_LABEL_CLOSE, hffVar.b(), (byte) 4));
    }

    @Override
    public final Object h(eu5 eu5Var) {
        f4f f4fVar;
        ArrayList a;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                a = this.f.a(eu5Var);
                i(f4f.NO_ERROR, eu5Var, elapsedRealtime);
                this.d = false;
            } catch (qk7 e) {
                if (e.a == 14) {
                    f4fVar = f4f.MODEL_NOT_DOWNLOADED;
                } else {
                    f4fVar = f4f.UNKNOWN_ERROR;
                }
                i(f4fVar, eu5Var, elapsedRealtime);
                throw e;
            }
        }
        return a;
    }

    public final void i(f4f f4fVar, eu5 eu5Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        hff hffVar = this.h;
        l4f l4fVar = l4f.ON_DEVICE_IMAGE_LABEL_DETECT;
        hffVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        if (hffVar.c(l4fVar, elapsedRealtime2)) {
            hffVar.i.put(l4fVar, Long.valueOf(elapsedRealtime2));
            ?? obj = new Object();
            obj.c = a4f.TYPE_THIN;
            myd mydVar = new myd((byte) 9);
            sn2 sn2Var = new sn2((byte) 20, false);
            sn2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            sn2Var.c = f4fVar;
            sn2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            sn2Var.e = bool;
            sn2Var.f = bool;
            mydVar.b = new s2f(sn2Var);
            Bitmap bitmap = eu5Var.a;
            u2f.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            jpb jpbVar = new jpb((byte) 15, false);
            jpbVar.b = q1f.BITMAP;
            jpbVar.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
            mydVar.d = new a2f(jpbVar);
            mydVar.c = this.e;
            obj.e = new x7f(mydVar);
            zzb.c(1, new ee1(hffVar, new ey((rp) obj, 0), l4fVar, hffVar.b(), (byte) 4));
        }
        myd mydVar2 = new myd((byte) 2);
        mydVar2.d = this.e;
        mydVar2.b = f4fVar;
        mydVar2.c = Boolean.valueOf(this.d);
        zzb.c(1, new bff(this.h, new k0e(mydVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        h9f h9fVar = this.n;
        short s = f4fVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (h9fVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (h9fVar.b.get() != -1 && elapsedRealtime3 - h9fVar.b.get() <= 1800000) {
                return;
            }
            h9fVar.a.i(new gqb(0, Arrays.asList(new hk7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new pi2(h9fVar, elapsedRealtime3, (byte) 11));
        }
    }
}
