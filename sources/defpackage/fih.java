package defpackage;

import android.graphics.Bitmap;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
public final class fih extends jq6 {
    public boolean d;
    public final f3i e;
    public final phg f;
    public final v9i h;
    public final u3i n;

    public fih(dt5 dt5Var, phg phgVar, v9i v9iVar) {
        super((byte) 1);
        this.d = true;
        ryh.i(dt5Var, "ImageLabelerOptions can not be null");
        this.f = phgVar;
        this.h = v9iVar;
        whe wheVar = new whe((byte) 18);
        wheVar.b = Float.valueOf(dt5Var.a);
        this.e = new f3i(wheVar);
        this.n = new u3i(do7.c().b(), (byte) 1);
    }

    @Override
    public final synchronized void h() {
        this.f.zzb();
        v9i v9iVar = this.h;
        ?? obj = new Object();
        obj.c = nyh.TYPE_THIN;
        ul9 ul9Var = new ul9((byte) 27, false);
        ul9Var.b = this.e;
        eig eigVar = nig.f;
        Object[] objArr = {syh.NO_ERROR};
        u7i.b(1, objArr);
        ul9Var.c = new hlg(1, objArr);
        obj.d = new w2i(ul9Var);
        zkg.a(1, new ue1(v9iVar, new cz((qq) obj, 0), yyh.ON_DEVICE_IMAGE_LABEL_LOAD, v9iVar.b(), (byte) 4));
    }

    @Override
    public final synchronized void l() {
        this.f.zzc();
        this.d = true;
        v9i v9iVar = this.h;
        ?? obj = new Object();
        obj.c = nyh.TYPE_THIN;
        zkg.a(1, new ue1(v9iVar, new cz((qq) obj, 0), yyh.ON_DEVICE_IMAGE_LABEL_CLOSE, v9iVar.b(), (byte) 4));
    }

    @Override
    public final Object u(bx5 bx5Var) {
        syh syhVar;
        ArrayList e;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                e = this.f.e(bx5Var);
                v(syh.NO_ERROR, bx5Var, elapsedRealtime);
                this.d = false;
            } catch (eo7 e2) {
                if (e2.a == 14) {
                    syhVar = syh.MODEL_NOT_DOWNLOADED;
                } else {
                    syhVar = syh.UNKNOWN_ERROR;
                }
                v(syhVar, bx5Var, elapsedRealtime);
                throw e2;
            }
        }
        return e;
    }

    public final void v(syh syhVar, bx5 bx5Var, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        v9i v9iVar = this.h;
        yyh yyhVar = yyh.ON_DEVICE_IMAGE_LABEL_DETECT;
        v9iVar.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        if (v9iVar.c(yyhVar, elapsedRealtime2)) {
            v9iVar.i.put(yyhVar, Long.valueOf(elapsedRealtime2));
            ?? obj = new Object();
            obj.c = nyh.TYPE_THIN;
            sbg sbgVar = new sbg((byte) 19);
            vn2 vn2Var = new vn2((byte) 24, false);
            vn2Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            vn2Var.c = syhVar;
            vn2Var.d = Boolean.valueOf(this.d);
            Boolean bool = Boolean.TRUE;
            vn2Var.e = bool;
            vn2Var.f = bool;
            sbgVar.b = new gxh(vn2Var);
            Bitmap bitmap = bx5Var.a;
            ryh.h(bitmap);
            int allocationByteCount = bitmap.getAllocationByteCount();
            uk9 uk9Var = new uk9((byte) 29, false);
            uk9Var.b = ewh.BITMAP;
            uk9Var.c = Integer.valueOf(allocationByteCount & Integer.MAX_VALUE);
            sbgVar.d = new owh(uk9Var);
            sbgVar.c = this.e;
            obj.e = new l2i(sbgVar);
            zkg.a(1, new ue1(v9iVar, new cz((qq) obj, 0), yyhVar, v9iVar.b(), (byte) 4));
        }
        sbg sbgVar2 = new sbg((byte) 13);
        sbgVar2.d = this.e;
        sbgVar2.b = syhVar;
        sbgVar2.c = Boolean.valueOf(this.d);
        zkg.a(1, new p9i(this.h, new avg(sbgVar2), elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        u3i u3iVar = this.n;
        short s = syhVar.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (u3iVar) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (u3iVar.b.get() != -1 && elapsedRealtime3 - u3iVar.b.get() <= 1800000) {
                return;
            }
            u3iVar.a.i(new die(0, Arrays.asList(new vn7(24305, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new ui2(u3iVar, elapsedRealtime3, (byte) 14));
        }
    }
}
