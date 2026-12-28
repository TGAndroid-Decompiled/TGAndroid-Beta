package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
public final class leh extends op6 {
    public boolean d;
    public final mzh e;
    public final vdg f;
    public final c6i h;
    public final b0i n;

    public leh(bt5 bt5Var, vdg vdgVar, c6i c6iVar) {
        super((byte) 1);
        this.d = true;
        dvh.i(bt5Var, "ImageLabelerOptions can not be null");
        this.f = vdgVar;
        this.h = c6iVar;
        afe afeVar = new afe((byte) 18);
        afeVar.b = Float.valueOf(bt5Var.a);
        this.e = new mzh(afeVar);
        this.n = new b0i(ym7.c().b(), (byte) 1);
    }

    @Override
    public final synchronized void h() {
        this.f.zzb();
        c6i c6iVar = this.h;
        ?? obj = new Object();
        obj.c = uuh.TYPE_THIN;
        ?? obj2 = new Object();
        obj2.a = this.e;
        keg kegVar = teg.f;
        Object[] objArr = {zuh.NO_ERROR};
        c4i.a(1, objArr);
        obj2.b = new nhg(1, objArr);
        obj.d = new dzh(obj2);
        fhg.a(1, new te1(c6iVar, new cz((qq) obj, 0), fvh.ON_DEVICE_IMAGE_LABEL_LOAD, c6iVar.b(), (byte) 4));
    }

    @Override
    public final synchronized void l() {
        this.f.zzc();
        this.d = true;
        c6i c6iVar = this.h;
        ?? obj = new Object();
        obj.c = uuh.TYPE_THIN;
        fhg.a(1, new te1(c6iVar, new cz((qq) obj, 0), fvh.ON_DEVICE_IMAGE_LABEL_CLOSE, c6iVar.b(), (byte) 4));
    }

    @Override
    public final Object u(zw5 zw5Var) {
        zuh zuhVar;
        ArrayList e;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                e = this.f.e(zw5Var);
                v(zuh.NO_ERROR, zw5Var, elapsedRealtime);
                this.d = false;
            } catch (zm7 e2) {
                if (e2.a == 14) {
                    zuhVar = zuh.MODEL_NOT_DOWNLOADED;
                } else {
                    zuhVar = zuh.UNKNOWN_ERROR;
                }
                v(zuhVar, zw5Var, elapsedRealtime);
                throw e2;
            }
        }
        return e;
    }

    public final void v(zuh zuhVar, zw5 zw5Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        c6i c6iVar = this.h;
        fvh fvhVar = fvh.ON_DEVICE_IMAGE_LABEL_DETECT;
        c6iVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        if (c6iVar.c(fvhVar, elapsedRealtime2)) {
            c6iVar.i.put(fvhVar, Long.valueOf(elapsedRealtime2));
            ?? obj = new Object();
            obj.c = uuh.TYPE_THIN;
            y7g y7gVar = new y7g((byte) 20);
            un2 un2Var = new un2((byte) 24, false);
            un2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            un2Var.c = zuhVar;
            un2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            un2Var.e = bool;
            un2Var.f = bool;
            y7gVar.b = new mth(un2Var);
            Bitmap bitmap = zw5Var.a;
            dvh.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            ck9 ck9Var = new ck9((byte) 25, false);
            ck9Var.b = ksh.BITMAP;
            ck9Var.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
            y7gVar.d = new ush(ck9Var);
            y7gVar.c = this.e;
            obj.e = new ryh(y7gVar);
            fhg.a(1, new te1(c6iVar, new cz((qq) obj, 0), fvhVar, c6iVar.b(), (byte) 4));
        }
        y7g y7gVar2 = new y7g((byte) 13);
        y7gVar2.d = this.e;
        y7gVar2.b = zuhVar;
        y7gVar2.c = Boolean.valueOf(this.d);
        fhg.a(1, new w5i(this.h, new frg(y7gVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        b0i b0iVar = this.n;
        short s = zuhVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (b0iVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (b0iVar.b.get() != -1 && elapsedRealtime3 - b0iVar.b.get() <= 1800000) {
                return;
            }
            b0iVar.a.i(new hfe(0, Arrays.asList(new qm7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new ti2(b0iVar, elapsedRealtime3, (byte) 14));
        }
    }
}
