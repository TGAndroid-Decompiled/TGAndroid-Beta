package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
public final class k2f extends tu6 {
    public boolean d;
    public final knf e;
    public final s1e f;
    public final auf h;
    public final aof n;

    public k2f(sx5 sx5Var, s1e s1eVar, auf aufVar) {
        super((byte) 1);
        this.d = true;
        mif.i(sx5Var, "ImageLabelerOptions can not be null");
        this.f = s1eVar;
        this.h = aufVar;
        ?? obj = new Object();
        obj.a = Float.valueOf(sx5Var.a);
        this.e = new knf(obj);
        this.n = new aof(ts7.c().b(), (byte) 1);
    }

    @Override
    public final synchronized void h() {
        this.f.zzb();
        auf aufVar = this.h;
        ?? obj = new Object();
        obj.c = uif.TYPE_THIN;
        iga igaVar = new iga((byte) 27, false);
        igaVar.b = this.e;
        h2e h2eVar = q2e.f;
        Object[] objArr = {zif.NO_ERROR};
        nrf.a(1, objArr);
        igaVar.c = new j5e(1, objArr);
        obj.d = new bnf(igaVar);
        mke.a(1, new if1(aufVar, new ty((fq) obj, 0), fjf.ON_DEVICE_IMAGE_LABEL_LOAD, aufVar.b(), (byte) 4));
    }

    @Override
    public final synchronized void l() {
        this.f.zzc();
        this.d = true;
        auf aufVar = this.h;
        ?? obj = new Object();
        obj.c = uif.TYPE_THIN;
        mke.a(1, new if1(aufVar, new ty((fq) obj, 0), fjf.ON_DEVICE_IMAGE_LABEL_CLOSE, aufVar.b(), (byte) 4));
    }

    @Override
    public final Object u(q16 q16Var) {
        zif zifVar;
        ArrayList d;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                d = this.f.d(q16Var);
                w(zif.NO_ERROR, q16Var, elapsedRealtime);
                this.d = false;
            } catch (us7 e) {
                if (e.a == 14) {
                    zifVar = zif.MODEL_NOT_DOWNLOADED;
                } else {
                    zifVar = zif.UNKNOWN_ERROR;
                }
                w(zifVar, q16Var, elapsedRealtime);
                throw e;
            }
        }
        return d;
    }

    public final void w(zif zifVar, q16 q16Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        auf aufVar = this.h;
        fjf fjfVar = fjf.ON_DEVICE_IMAGE_LABEL_DETECT;
        aufVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        if (aufVar.c(fjfVar, elapsedRealtime2)) {
            aufVar.i.put(fjfVar, Long.valueOf(elapsedRealtime2));
            ?? obj = new Object();
            obj.c = uif.TYPE_THIN;
            r2e r2eVar = new r2e((byte) 15);
            pp2 pp2Var = new pp2((byte) 22, false);
            pp2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            pp2Var.c = zifVar;
            pp2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            pp2Var.e = bool;
            pp2Var.f = bool;
            r2eVar.b = new mhf(pp2Var);
            Bitmap bitmap = q16Var.a;
            mif.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            hsa hsaVar = new hsa((byte) 20, false);
            hsaVar.b = kgf.BITMAP;
            hsaVar.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
            r2eVar.d = new ugf(hsaVar);
            r2eVar.c = this.e;
            obj.e = new qmf(r2eVar);
            mke.a(1, new if1(aufVar, new ty((fq) obj, 0), fjfVar, aufVar.b(), (byte) 4));
        }
        r2e r2eVar2 = new r2e((byte) 8);
        r2eVar2.d = this.e;
        r2eVar2.b = zifVar;
        r2eVar2.c = Boolean.valueOf(this.d);
        mke.a(1, new utf(this.h, new cfe(r2eVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        aof aofVar = this.n;
        short s = zifVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (aofVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (aofVar.b.get() != -1 && elapsedRealtime3 - aofVar.b.get() <= 1800000) {
                return;
            }
            aofVar.a.i(new p2c(0, Arrays.asList(new ls7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new mk2(aofVar, elapsedRealtime3, (byte) 14));
        }
    }
}
