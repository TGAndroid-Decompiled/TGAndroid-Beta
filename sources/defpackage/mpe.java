package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
public final class mpe extends hn6 {
    public boolean d;
    public final naf e;
    public final tod f;
    public final dhf h;
    public final cbf n;

    public mpe(uq5 uq5Var, tod todVar, dhf dhfVar) {
        super((byte) 1);
        this.d = true;
        r4f.i(uq5Var, "ImageLabelerOptions can not be null");
        this.f = todVar;
        this.h = dhfVar;
        ?? obj = new Object();
        obj.a = Float.valueOf(uq5Var.a);
        this.e = new naf(obj);
        this.n = new cbf(gl7.c().b(), (byte) 1);
    }

    @Override
    public final synchronized void d() {
        this.f.zzb();
        dhf dhfVar = this.h;
        ?? obj = new Object();
        obj.c = v5f.TYPE_THIN;
        bec becVar = new bec((byte) 19, false);
        becVar.b = this.e;
        ipd ipdVar = tpd.f;
        Object[] objArr = {a6f.NO_ERROR};
        aef.a(1, objArr);
        becVar.c = new msd(1, objArr);
        obj.d = new daf(becVar);
        pvb.c(1, new je1(dhfVar, new jy((wp) obj, 0), g6f.ON_DEVICE_IMAGE_LABEL_LOAD, dhfVar.b(), (byte) 4));
    }

    @Override
    public final synchronized void e() {
        this.f.zzc();
        this.d = true;
        dhf dhfVar = this.h;
        ?? obj = new Object();
        obj.c = v5f.TYPE_THIN;
        pvb.c(1, new je1(dhfVar, new jy((wp) obj, 0), g6f.ON_DEVICE_IMAGE_LABEL_CLOSE, dhfVar.b(), (byte) 4));
    }

    @Override
    public final Object h(su5 su5Var) {
        a6f a6fVar;
        ArrayList a;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                a = this.f.a(su5Var);
                i(a6f.NO_ERROR, su5Var, elapsedRealtime);
                this.d = false;
            } catch (hl7 e) {
                if (e.a == 14) {
                    a6fVar = a6f.MODEL_NOT_DOWNLOADED;
                } else {
                    a6fVar = a6f.UNKNOWN_ERROR;
                }
                i(a6fVar, su5Var, elapsedRealtime);
                throw e;
            }
        }
        return a;
    }

    public final void i(a6f a6fVar, su5 su5Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        dhf dhfVar = this.h;
        g6f g6fVar = g6f.ON_DEVICE_IMAGE_LABEL_DETECT;
        dhfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        if (dhfVar.c(g6fVar, elapsedRealtime2)) {
            dhfVar.i.put(g6fVar, Long.valueOf(elapsedRealtime2));
            ?? obj = new Object();
            obj.c = v5f.TYPE_THIN;
            g0e g0eVar = new g0e((byte) 9);
            vn2 vn2Var = new vn2((byte) 20, false);
            vn2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            vn2Var.c = a6fVar;
            vn2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            vn2Var.e = bool;
            vn2Var.f = bool;
            g0eVar.b = new n4f(vn2Var);
            Bitmap bitmap = su5Var.a;
            r4f.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            cxa cxaVar = new cxa((byte) 18, false);
            cxaVar.b = l3f.BITMAP;
            cxaVar.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
            g0eVar.d = new v3f(cxaVar);
            g0eVar.c = this.e;
            obj.e = new s9f(g0eVar);
            pvb.c(1, new je1(dhfVar, new jy((wp) obj, 0), g6fVar, dhfVar.b(), (byte) 4));
        }
        g0e g0eVar2 = new g0e((byte) 2);
        g0eVar2.d = this.e;
        g0eVar2.b = a6fVar;
        g0eVar2.c = Boolean.valueOf(this.d);
        pvb.c(1, new xgf(this.h, new f2e(g0eVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        cbf cbfVar = this.n;
        short s = a6fVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (cbfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (cbfVar.b.get() != -1 && elapsedRealtime3 - cbfVar.b.get() <= 1800000) {
                return;
            }
            cbfVar.a.i(new asb(0, Arrays.asList(new yk7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new ti2(cbfVar, elapsedRealtime3, (byte) 11));
        }
    }
}
