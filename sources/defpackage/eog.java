package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
public final class eog extends wv6 {
    public boolean d;
    public final d9h e;
    public final nnf f;
    public final tfh h;
    public final t9h n;

    public eog(qy5 qy5Var, nnf nnfVar, tfh tfhVar) {
        super((byte) 1);
        this.d = true;
        g4h.i(qy5Var, "ImageLabelerOptions can not be null");
        this.f = nnfVar;
        this.h = tfhVar;
        tgf tgfVar = new tgf();
        tgfVar.b = Float.valueOf(qy5Var.a);
        this.e = new d9h(tgfVar);
        this.n = new t9h(bu7.c().b(), (byte) 1);
    }

    @Override
    public final synchronized void h() {
        this.f.zzb();
        tfh tfhVar = this.h;
        ?? obj = new Object();
        obj.c = n4h.TYPE_THIN;
        l8b l8bVar = new l8b((byte) 24, false);
        l8bVar.b = this.e;
        cof cofVar = lof.f;
        Object[] objArr = {s4h.NO_ERROR};
        kdh.a(1, objArr);
        l8bVar.c = new frf(1, objArr);
        obj.d = new u8h(l8bVar);
        kuf.a(1, new cg1(tfhVar, new rz((dr) obj, 0), y4h.ON_DEVICE_IMAGE_LABEL_LOAD, tfhVar.b(), (byte) 4));
    }

    @Override
    public final synchronized void l() {
        this.f.zzc();
        this.d = true;
        tfh tfhVar = this.h;
        ?? obj = new Object();
        obj.c = n4h.TYPE_THIN;
        kuf.a(1, new cg1(tfhVar, new rz((dr) obj, 0), y4h.ON_DEVICE_IMAGE_LABEL_CLOSE, tfhVar.b(), (byte) 4));
    }

    @Override
    public final Object u(p26 p26Var) {
        s4h s4hVar;
        ArrayList e;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                e = this.f.e(p26Var);
                v(s4h.NO_ERROR, p26Var, elapsedRealtime);
                this.d = false;
            } catch (cu7 e2) {
                if (e2.a == 14) {
                    s4hVar = s4h.MODEL_NOT_DOWNLOADED;
                } else {
                    s4hVar = s4h.UNKNOWN_ERROR;
                }
                v(s4hVar, p26Var, elapsedRealtime);
                throw e2;
            }
        }
        return e;
    }

    public final void v(s4h s4hVar, p26 p26Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        tfh tfhVar = this.h;
        y4h y4hVar = y4h.ON_DEVICE_IMAGE_LABEL_DETECT;
        tfhVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        if (tfhVar.c(y4hVar, elapsedRealtime2)) {
            tfhVar.i.put(y4hVar, Long.valueOf(elapsedRealtime2));
            ?? obj = new Object();
            obj.c = n4h.TYPE_THIN;
            nof nofVar = new nof((byte) 15);
            jq2 jq2Var = new jq2((byte) 22, false);
            jq2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            jq2Var.c = s4hVar;
            jq2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            jq2Var.e = bool;
            jq2Var.f = bool;
            nofVar.b = new f3h(jq2Var);
            Bitmap bitmap = p26Var.a;
            g4h.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            x5b x5bVar = new x5b((byte) 19, false);
            x5bVar.b = d2h.BITMAP;
            x5bVar.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
            nofVar.d = new n2h(x5bVar);
            nofVar.c = this.e;
            obj.e = new k8h(nofVar);
            kuf.a(1, new cg1(tfhVar, new rz((dr) obj, 0), y4hVar, tfhVar.b(), (byte) 4));
        }
        nof nofVar2 = new nof((byte) 8);
        nofVar2.d = this.e;
        nofVar2.b = s4hVar;
        nofVar2.c = Boolean.valueOf(this.d);
        kuf.a(1, new nfh(this.h, new y0g(nofVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        t9h t9hVar = this.n;
        short s = s4hVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (t9hVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (t9hVar.b.get() != -1 && elapsedRealtime3 - t9hVar.b.get() <= 1800000) {
                return;
            }
            t9hVar.a.i(new vnd(0, Arrays.asList(new tt7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new gl2(t9hVar, elapsedRealtime3, (byte) 14));
        }
    }
}
