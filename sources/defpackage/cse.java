package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
public final class cse extends lp6 {
    public boolean d;
    public final cdf e;
    public final jrd f;
    public final sjf h;
    public final sdf n;

    public cse(vs5 vs5Var, jrd jrdVar, sjf sjfVar) {
        super((byte) 1);
        this.d = true;
        l7f.i(vs5Var, "ImageLabelerOptions can not be null");
        this.f = jrdVar;
        this.h = sjfVar;
        xid xidVar = new xid();
        xidVar.b = Float.valueOf(vs5Var.a);
        this.e = new cdf(xidVar);
        this.n = new sdf(an7.c().b(), (byte) 1);
    }

    @Override
    public final synchronized void d() {
        this.f.zzb();
        sjf sjfVar = this.h;
        ?? obj = new Object();
        obj.c = l8f.TYPE_THIN;
        sgc sgcVar = new sgc((byte) 19, false);
        sgcVar.b = this.e;
        yrd yrdVar = jsd.f;
        Object[] objArr = {q8f.NO_ERROR};
        sgf.a(1, objArr);
        sgcVar.c = new bvd(1, objArr);
        obj.d = new tcf(sgcVar);
        l4c.c(1, new re1(sjfVar, new oy((eq) obj, 0), w8f.ON_DEVICE_IMAGE_LABEL_LOAD, sjfVar.b(), (byte) 4));
    }

    @Override
    public final synchronized void e() {
        this.f.zzc();
        this.d = true;
        sjf sjfVar = this.h;
        ?? obj = new Object();
        obj.c = l8f.TYPE_THIN;
        l4c.c(1, new re1(sjfVar, new oy((eq) obj, 0), w8f.ON_DEVICE_IMAGE_LABEL_CLOSE, sjfVar.b(), (byte) 4));
    }

    @Override
    public final Object h(tw5 tw5Var) {
        q8f q8fVar;
        ArrayList d;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                d = this.f.d(tw5Var);
                i(q8f.NO_ERROR, tw5Var, elapsedRealtime);
                this.d = false;
            } catch (bn7 e) {
                if (e.a == 14) {
                    q8fVar = q8f.MODEL_NOT_DOWNLOADED;
                } else {
                    q8fVar = q8f.UNKNOWN_ERROR;
                }
                i(q8fVar, tw5Var, elapsedRealtime);
                throw e;
            }
        }
        return d;
    }

    public final void i(q8f q8fVar, tw5 tw5Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        sjf sjfVar = this.h;
        w8f w8fVar = w8f.ON_DEVICE_IMAGE_LABEL_DETECT;
        sjfVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        if (sjfVar.c(w8fVar, elapsedRealtime2)) {
            sjfVar.i.put(w8fVar, Long.valueOf(elapsedRealtime2));
            ?? obj = new Object();
            obj.c = l8f.TYPE_THIN;
            byd bydVar = new byd((byte) 11);
            mo2 mo2Var = new mo2((byte) 20, false);
            mo2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            mo2Var.c = q8fVar;
            mo2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            mo2Var.e = bool;
            mo2Var.f = bool;
            bydVar.b = new d7f(mo2Var);
            Bitmap bitmap = tw5Var.a;
            l7f.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            fza fzaVar = new fza((byte) 18, false);
            fzaVar.b = b6f.BITMAP;
            fzaVar.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
            bydVar.d = new l6f(fzaVar);
            bydVar.c = this.e;
            obj.e = new icf(bydVar);
            l4c.c(1, new re1(sjfVar, new oy((eq) obj, 0), w8fVar, sjfVar.b(), (byte) 4));
        }
        byd bydVar2 = new byd((byte) 4);
        bydVar2.d = this.e;
        bydVar2.b = q8fVar;
        bydVar2.c = Boolean.valueOf(this.d);
        l4c.c(1, new mjf(this.h, new v4e(bydVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        sdf sdfVar = this.n;
        short s = q8fVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (sdfVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (sdfVar.b.get() != -1 && elapsedRealtime3 - sdfVar.b.get() <= 1800000) {
                return;
            }
            sdfVar.a.i(new oub(0, Arrays.asList(new sm7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new jj2(sdfVar, elapsedRealtime3, (byte) 12));
        }
    }
}
