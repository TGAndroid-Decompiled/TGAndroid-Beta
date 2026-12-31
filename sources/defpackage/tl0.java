package defpackage;

import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.Build;
import java.util.LinkedHashMap;
import java.util.concurrent.LinkedBlockingQueue;
public final class tl0 extends gr2 {
    public final LinkedBlockingQueue d;
    public final m25 e;
    public final boolean f;
    public wd3 h;
    public t25 n;
    public int r;
    public boolean s;
    public boolean w;

    public tl0(m25 m25Var, pmf pmfVar, boolean z) {
        super(pmfVar);
        this.e = m25Var;
        this.d = new LinkedBlockingQueue();
        this.f = z;
    }

    @Override
    public final void C() {
        ((pmf) this.a).f(new rl0(this, (byte) 1), true);
    }

    @Override
    public final void e() {
        this.d.clear();
        this.w = false;
        this.s = false;
        this.r = 0;
        t25 t25Var = this.n;
        if (t25Var != null) {
            try {
                t25Var.a();
                this.n = null;
            } catch (v25 e) {
                throw kmf.a(e, -9223372036854775807L);
            }
        }
        super.e();
    }

    @Override
    public final void i(final Bitmap bitmap, final ut4 ut4Var, final vt2 vt2Var) {
        ((pmf) this.a).f(new omf() {
            @Override
            public final void run() {
                vt2 vt2Var2 = vt2Var;
                a7i.e("Bitmap queued but no timestamps provided.", vt2Var2.b());
                tl0 tl0Var = tl0.this;
                tl0Var.d.add(new sl0(bitmap, ut4Var, vt2Var2));
                tl0Var.u();
                tl0Var.s = false;
            }
        }, true);
    }

    @Override
    public final void l() {
        ((pmf) this.a).f(new rl0(this, (byte) 2), true);
    }

    @Override
    public final void q(wd3 wd3Var) {
        this.r = 0;
        this.h = wd3Var;
    }

    @Override
    public final void s() {
        ((pmf) this.a).f(new rl0(this, (byte) 0), true);
    }

    public final void u() {
        boolean z;
        boolean z2;
        if (!this.d.isEmpty() && this.r != 0) {
            sl0 sl0Var = (sl0) this.d.element();
            ut4 ut4Var = sl0Var.b;
            vt2 vt2Var = sl0Var.c;
            a7i.q(vt2Var.b());
            long j = sl0Var.b.b;
            a7i.q(vt2Var.b());
            int i = vt2Var.e;
            vt2Var.e = i + 1;
            long round = Math.round(vt2Var.b * i);
            if (round >= 0) {
                z = true;
            } else {
                z = false;
            }
            a7i.q(z);
            long j2 = round + j;
            if (!this.w) {
                this.w = true;
                Bitmap bitmap = sl0Var.a;
                try {
                    t25 t25Var = this.n;
                    if (t25Var != null) {
                        t25Var.a();
                    }
                    int[] iArr = new int[1];
                    GLES20.glGenTextures(1, iArr, 0);
                    wng.d();
                    int i2 = iArr[0];
                    wng.a(bitmap.getWidth(), bitmap.getHeight());
                    wng.b(3553, i2, 9729);
                    GLUtils.texImage2D(3553, 0, bitmap, 0);
                    wng.d();
                    qq4 qq4Var = ut4Var.a;
                    this.n = new t25(i2, -1, qq4Var.A, qq4Var.B);
                    if (Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
                        wd3 wd3Var = this.h;
                        wd3Var.getClass();
                        Gainmap gainmap = bitmap.getGainmap();
                        gainmap.getClass();
                        wd3Var.m(gainmap);
                    }
                    if (this.f) {
                        wd3 wd3Var2 = this.h;
                        wd3Var2.getClass();
                        if (wd3Var2.a.c == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        a7i.q(z2);
                        wd3Var2.u = true;
                        wd3Var2.v = false;
                    }
                } catch (v25 e) {
                    throw kmf.a(e, -9223372036854775807L);
                }
            }
            this.r--;
            wd3 wd3Var3 = this.h;
            wd3Var3.getClass();
            m25 m25Var = this.e;
            t25 t25Var2 = this.n;
            t25Var2.getClass();
            wd3Var3.c(m25Var, t25Var2, j2);
            qq4 qq4Var2 = ut4Var.a;
            int i3 = qq4Var2.A;
            int i4 = qq4Var2.B;
            LinkedHashMap linkedHashMap = y93.a;
            synchronized (y93.class) {
            }
            if (!sl0Var.c.b()) {
                this.w = false;
                ((sl0) this.d.remove()).a.recycle();
                if (this.d.isEmpty() && this.s) {
                    wd3 wd3Var4 = this.h;
                    wd3Var4.getClass();
                    wd3Var4.b();
                    y93.c();
                    this.s = false;
                }
            }
        }
    }
}
