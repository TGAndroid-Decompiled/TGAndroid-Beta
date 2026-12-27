package defpackage;

import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.Build;
import java.util.LinkedHashMap;
import java.util.concurrent.LinkedBlockingQueue;
public final class vm0 extends kv2 {
    public final LinkedBlockingQueue d;
    public final h95 e;
    public final boolean f;
    public hi3 h;
    public o95 n;
    public int r;
    public boolean s;
    public boolean w;

    public vm0(h95 h95Var, fke fkeVar, boolean z) {
        super(fkeVar);
        this.e = h95Var;
        this.d = new LinkedBlockingQueue();
        this.f = z;
    }

    @Override
    public final void C() {
        ((fke) this.a).f(new tm0(this, (byte) 1), true);
    }

    @Override
    public final void e() {
        this.d.clear();
        this.w = false;
        this.s = false;
        this.r = 0;
        o95 o95Var = this.n;
        if (o95Var != null) {
            try {
                o95Var.a();
                this.n = null;
            } catch (q95 e) {
                throw ake.a(e, -9223372036854775807L);
            }
        }
        super.e();
    }

    @Override
    public final void i(final Bitmap bitmap, final j05 j05Var, final by2 by2Var) {
        ((fke) this.a).f(new eke() {
            @Override
            public final void run() {
                by2 by2Var2 = by2Var;
                i4h.e("Bitmap queued but no timestamps provided.", by2Var2.b());
                vm0 vm0Var = vm0.this;
                vm0Var.d.add(new um0(bitmap, j05Var, by2Var2));
                vm0Var.u();
                vm0Var.s = false;
            }
        }, true);
    }

    @Override
    public final void l() {
        ((fke) this.a).f(new tm0(this, (byte) 2), true);
    }

    @Override
    public final void q(hi3 hi3Var) {
        this.r = 0;
        this.h = hi3Var;
    }

    @Override
    public final void s() {
        ((fke) this.a).f(new tm0(this, (byte) 0), true);
    }

    public final void u() {
        boolean z;
        boolean z2;
        if (!this.d.isEmpty() && this.r != 0) {
            um0 um0Var = (um0) this.d.element();
            j05 j05Var = um0Var.b;
            by2 by2Var = um0Var.c;
            i4h.q(by2Var.b());
            long j = um0Var.b.b;
            i4h.q(by2Var.b());
            int i = by2Var.e;
            by2Var.e = i + 1;
            long round = Math.round(by2Var.b * i);
            if (round >= 0) {
                z = true;
            } else {
                z = false;
            }
            i4h.q(z);
            long j2 = round + j;
            if (!this.w) {
                this.w = true;
                Bitmap bitmap = um0Var.a;
                try {
                    o95 o95Var = this.n;
                    if (o95Var != null) {
                        o95Var.a();
                    }
                    int[] iArr = new int[1];
                    GLES20.glGenTextures(1, iArr, 0);
                    ylf.d();
                    int i2 = iArr[0];
                    ylf.a(bitmap.getWidth(), bitmap.getHeight());
                    ylf.b(3553, i2, 9729);
                    GLUtils.texImage2D(3553, 0, bitmap, 0);
                    ylf.d();
                    cx4 cx4Var = j05Var.a;
                    this.n = new o95(i2, -1, cx4Var.A, cx4Var.B);
                    if (Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
                        hi3 hi3Var = this.h;
                        hi3Var.getClass();
                        Gainmap gainmap = bitmap.getGainmap();
                        gainmap.getClass();
                        hi3Var.m(gainmap);
                    }
                    if (this.f) {
                        hi3 hi3Var2 = this.h;
                        hi3Var2.getClass();
                        if (hi3Var2.a.c == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        i4h.q(z2);
                        hi3Var2.u = true;
                        hi3Var2.v = false;
                    }
                } catch (q95 e) {
                    throw ake.a(e, -9223372036854775807L);
                }
            }
            this.r--;
            hi3 hi3Var3 = this.h;
            hi3Var3.getClass();
            h95 h95Var = this.e;
            o95 o95Var2 = this.n;
            o95Var2.getClass();
            hi3Var3.c(h95Var, o95Var2, j2);
            cx4 cx4Var2 = j05Var.a;
            int i3 = cx4Var2.A;
            int i4 = cx4Var2.B;
            LinkedHashMap linkedHashMap = je3.a;
            synchronized (je3.class) {
            }
            if (!um0Var.c.b()) {
                this.w = false;
                ((um0) this.d.remove()).a.recycle();
                if (this.d.isEmpty() && this.s) {
                    hi3 hi3Var4 = this.h;
                    hi3Var4.getClass();
                    hi3Var4.b();
                    je3.c();
                    this.s = false;
                }
            }
        }
    }
}
