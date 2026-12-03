package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
public final class rne extends qm6 {
    public boolean d;
    public final s8f e;
    public final ymd f;
    public final hff h;
    public final h9f n;

    public rne(eq5 eq5Var, ymd ymdVar, hff hffVar) {
        super((byte) 1);
        this.d = true;
        u2f.i(eq5Var, "ImageLabelerOptions can not be null");
        this.f = ymdVar;
        this.h = hffVar;
        ?? obj = new Object();
        obj.a = Float.valueOf(eq5Var.a);
        this.e = new s8f(obj);
        this.n = new h9f(ok7.c().b(), (byte) 1);
    }

    @Override
    public final synchronized void d() {
        this.f.zzb();
        hff hffVar = this.h;
        ?? obj = new Object();
        obj.c = a4f.TYPE_THIN;
        pib pibVar = new pib((byte) 21, false);
        pibVar.b = this.e;
        nnd nndVar = ynd.f;
        Object[] objArr = {f4f.NO_ERROR};
        ccf.a(1, objArr);
        pibVar.c = new rqd(1, objArr);
        obj.d = new i8f(pibVar);
        ttb.c(1, new de1(hffVar, new dy((qp) obj, 0), l4f.ON_DEVICE_IMAGE_LABEL_LOAD, hffVar.b(), (byte) 4));
    }

    @Override
    public final synchronized void e() {
        this.f.zzc();
        this.d = true;
        hff hffVar = this.h;
        ?? obj = new Object();
        obj.c = a4f.TYPE_THIN;
        ttb.c(1, new de1(hffVar, new dy((qp) obj, 0), l4f.ON_DEVICE_IMAGE_LABEL_CLOSE, hffVar.b(), (byte) 4));
    }

    @Override
    public final Object h(cu5 cu5Var) {
        f4f f4fVar;
        ArrayList a;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                a = this.f.a(cu5Var);
                i(f4f.NO_ERROR, cu5Var, elapsedRealtime);
                this.d = false;
            } catch (pk7 e) {
                if (e.a == 14) {
                    f4fVar = f4f.MODEL_NOT_DOWNLOADED;
                } else {
                    f4fVar = f4f.UNKNOWN_ERROR;
                }
                i(f4fVar, cu5Var, elapsedRealtime);
                throw e;
            }
        }
        return a;
    }

    public final void i(f4f f4fVar, cu5 cu5Var, long j) {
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
            rn2 rn2Var = new rn2((byte) 20, false);
            rn2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            rn2Var.c = f4fVar;
            rn2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            rn2Var.e = bool;
            rn2Var.f = bool;
            mydVar.b = new s2f(rn2Var);
            Bitmap bitmap = cu5Var.a;
            u2f.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            ipb ipbVar = new ipb((byte) 15, false);
            ipbVar.b = q1f.BITMAP;
            ipbVar.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
            mydVar.d = new a2f(ipbVar);
            mydVar.c = this.e;
            obj.e = new x7f(mydVar);
            ttb.c(1, new de1(hffVar, new dy((qp) obj, 0), l4fVar, hffVar.b(), (byte) 4));
        }
        myd mydVar2 = new myd((byte) 2);
        mydVar2.d = this.e;
        mydVar2.b = f4fVar;
        mydVar2.c = Boolean.valueOf(this.d);
        ttb.c(1, new bff(this.h, new k0e(mydVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        h9f h9fVar = this.n;
        short s = f4fVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (h9fVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (h9fVar.b.get() != -1 && elapsedRealtime3 - h9fVar.b.get() <= 1800000) {
                return;
            }
            h9fVar.a.i(new fqb(0, Arrays.asList(new gk7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new oi2(h9fVar, elapsedRealtime3, (byte) 11));
        }
    }
}
