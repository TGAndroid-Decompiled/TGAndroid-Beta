package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import j$.util.Objects;
import java.util.HashSet;
public class d73 implements atb {
    public final HashSet a = new HashSet();
    public final SparseIntArray b;
    public final Paint c;
    public Paint d;
    public PorterDuffColorFilter e;
    public y67 f;

    public d73() {
        SparseIntArray sparseIntArray = new SparseIntArray();
        this.b = sparseIntArray;
        Paint paint = new Paint();
        this.c = paint;
        sparseIntArray.put(etb.og, -1308622848);
        sparseIntArray.put(etb.pg, -1056964608);
        sparseIntArray.put(etb.Pj, -1214008894);
        sparseIntArray.put(etb.Qj, -1946157057);
        sparseIntArray.put(etb.Rj, 452984831);
        sparseIntArray.put(etb.Sj, -665229191);
        sparseIntArray.put(etb.Tj, -667862461);
        sparseIntArray.put(etb.Uj, -665229191);
        sparseIntArray.put(etb.Fj, -1);
        sparseIntArray.put(etb.J5, -1);
        sparseIntArray.put(etb.q7, -2406842);
        sparseIntArray.put(etb.H5, -10177041);
        sparseIntArray.put(etb.hg, yn2.f(0.2f, -16777216, -1));
        int i = etb.P5;
        sparseIntArray.put(i, yn2.f(0.5f, -16777216, -1));
        sparseIntArray.put(etb.Q5, yn2.f(0.5f, -16777216, -1));
        int i2 = etb.O5;
        sparseIntArray.put(i2, yn2.o(-1, 17));
        sparseIntArray.put(etb.E8, -1);
        sparseIntArray.put(etb.F8, -1);
        sparseIntArray.put(etb.p7, -1152913);
        sparseIntArray.put(etb.i6, 385875967);
        int i3 = etb.I5;
        sparseIntArray.put(i3, 436207615);
        sparseIntArray.put(etb.Kf, -1);
        sparseIntArray.put(etb.Ri, -1711276033);
        sparseIntArray.put(etb.H6, yn2.f(0.5f, -16777216, -1));
        sparseIntArray.put(etb.t5, yn2.f(0.5f, -16777216, -1));
        sparseIntArray.put(etb.zj, yn2.f(0.2f, -16777216, -1));
        sparseIntArray.put(etb.j5, -592138);
        sparseIntArray.put(etb.r5, -8553091);
        sparseIntArray.put(etb.v6, -1);
        sparseIntArray.put(etb.Lf, 1946157055);
        sparseIntArray.put(etb.Nf, 1946157055);
        sparseIntArray.put(etb.mg, -1);
        sparseIntArray.put(etb.Di, -1);
        sparseIntArray.put(etb.s8, -1);
        sparseIntArray.put(etb.gg, -1);
        sparseIntArray.put(etb.Af, yn2.o(-1, 30));
        sparseIntArray.put(etb.zf, -14670806);
        sparseIntArray.put(etb.y8, -1);
        sparseIntArray.put(i, yn2.f(0.5f, -16777216, -1));
        sparseIntArray.put(i2, yn2.o(-1, 17));
        sparseIntArray.put(etb.y6, yn2.o(-1, 127));
        sparseIntArray.put(etb.Re, -14606046);
        sparseIntArray.put(etb.Qe, -1);
        sparseIntArray.put(etb.ag, -1221292);
        sparseIntArray.put(etb.Vf, -1);
        sparseIntArray.put(etb.bg, -15033089);
        sparseIntArray.put(etb.Wf, -1);
        sparseIntArray.put(etb.eg, 2030043135);
        sparseIntArray.put(etb.dg, -10638868);
        sparseIntArray.put(etb.Ne, -1);
        sparseIntArray.put(etb.Me, etb.p1(0.6f, -1));
        sparseIntArray.put(etb.lg, -1515107571);
        sparseIntArray.put(etb.Yc, -5316609);
        sparseIntArray.put(etb.Le, -1);
        sparseIntArray.put(etb.Oe, etb.p1(0.9f, -1));
        sparseIntArray.put(etb.Nl, etb.p1(0.8f, -1));
        sparseIntArray.put(etb.Je, -14670806);
        sparseIntArray.put(etb.h5, -14737633);
        sparseIntArray.put(etb.i5, -16777216);
        sparseIntArray.put(etb.M5, -15393241);
        sparseIntArray.put(etb.d6, -15198183);
        sparseIntArray.put(etb.Pl, -15198183);
        sparseIntArray.put(etb.Tl, -1);
        sparseIntArray.put(etb.G6, -1);
        sparseIntArray.put(etb.Df, -8553090);
        sparseIntArray.put(etb.h6, -10177027);
        sparseIntArray.put(etb.Hf, 181267199);
        sparseIntArray.put(etb.Bf, yn2.o(-1, 125));
        sparseIntArray.put(etb.Ef, -2130706433);
        sparseIntArray.put(etb.Ff, yn2.o(-1, 125));
        sparseIntArray.put(etb.Gf, -1);
        sparseIntArray.put(etb.If, -10177041);
        sparseIntArray.put(etb.Cf, yn2.o(-16777216, 30));
        sparseIntArray.put(etb.Jf, yn2.o(-1, 125));
        int i4 = etb.d7;
        sparseIntArray.put(i4, -16777216);
        sparseIntArray.put(etb.qg, -15033089);
        sparseIntArray.put(etb.U5, -1);
        sparseIntArray.put(etb.e7, -14079703);
        sparseIntArray.put(etb.f7, -8158332);
        sparseIntArray.put(etb.a7, -16777216);
        sparseIntArray.put(etb.L6, -15033089);
        sparseIntArray.put(etb.l6, -10177041);
        sparseIntArray.put(etb.k6, -10177041);
        sparseIntArray.put(etb.A6, yn2.f(0.3f, -1, -16777216));
        sparseIntArray.put(etb.wj, -14605274);
        sparseIntArray.put(etb.xj, -7616267);
        sparseIntArray.put(etb.yj, -1);
        sparseIntArray.put(etb.H8, -233499371);
        sparseIntArray.put(etb.Mf, -1);
        sparseIntArray.put(etb.B6, -8355712);
        sparseIntArray.put(etb.eh, -1);
        sparseIntArray.put(etb.Wg, -14538189);
        sparseIntArray.put(etb.A5, -14538189);
        sparseIntArray.put(etb.Z8, -9316522);
        sparseIntArray.put(etb.X8, -1446156);
        sparseIntArray.put(etb.cd, -2110438831);
        sparseIntArray.put(etb.M6, -10263709);
        sparseIntArray.put(etb.N6, -15033089);
        sparseIntArray.put(etb.B5, -15033089);
        sparseIntArray.put(etb.E5, -15033089);
        sparseIntArray.put(etb.n5, -15033089);
        sparseIntArray.put(etb.nk, -832444);
        sparseIntArray.put(etb.i7, -12692893);
        int i5 = etb.j7;
        sparseIntArray.put(i5, -10329502);
        sparseIntArray.put(etb.C5, -1);
        sparseIntArray.put(i3, 436207615);
        sparseIntArray.put(etb.Ti, -13816531);
        sparseIntArray.put(etb.Ui, -1);
        sparseIntArray.put(etb.Si, -657931);
        sparseIntArray.put(etb.J7, -1);
        sparseIntArray.put(etb.Oi, -8553091);
        sparseIntArray.put(etb.Pi, -10177041);
        sparseIntArray.put(etb.G8, -232841441);
        sparseIntArray.put(etb.t8, 385875967);
        sparseIntArray.put(etb.m7, -12500671);
        sparseIntArray.put(etb.l7, -13133079);
        sparseIntArray.put(etb.n7, -1);
        sparseIntArray.put(etb.Fi, -15033089);
        sparseIntArray.put(etb.k5, -10177041);
        sparseIntArray.put(etb.R5, -1);
        sparseIntArray.put(etb.Xc, -12147733);
        sparseIntArray.put(etb.q5, -8553091);
        sparseIntArray.put(etb.lj, -592138);
        sparseIntArray.put(etb.nj, -14737633);
        sparseIntArray.put(etb.oj, -12632257);
        sparseIntArray.put(etb.mj, -8796932);
        sparseIntArray.put(etb.Aj, 1140850687);
        sparseIntArray.put(etb.rb, yn2.f(0.4f, -16777216, -1));
        sparseIntArray.put(etb.ub, 0);
        sparseIntArray.put(etb.vb, 0);
        sparseIntArray.put(etb.wb, 0);
        sparseIntArray.put(etb.De, yn2.o(-1, 75));
        sparseIntArray.put(etb.h7, -10177041);
        sparseIntArray.put(i5, -12237499);
        sparseIntArray.put(etb.k7, -1);
        sparseIntArray.put(etb.K7, -10703370);
        sparseIntArray.put(etb.L7, -12547121);
        sparseIntArray.put(etb.Ml, -1);
        sparseIntArray.put(etb.Kl, -1207959553);
        sparseIntArray.put(etb.Ll, 352321535);
        sparseIntArray.put(etb.Jj, -8553091);
        sparseIntArray.put(etb.Mj, -11292689);
        sparseIntArray.put(etb.Kj, -12829636);
        sparseIntArray.put(etb.Lj, -11184811);
        sparseIntArray.put(etb.Ql, -15198183);
        a();
        paint.setColor(i(i4));
    }

    @Override
    public final boolean b() {
        return etb.I.o();
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        etb.q(f, f2, i, i2);
    }

    @Override
    public final ColorFilter d() {
        PorterDuffColorFilter porterDuffColorFilter = this.e;
        if (porterDuffColorFilter == null) {
            PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(i(etb.G6), PorterDuff.Mode.SRC_IN);
            this.e = porterDuffColorFilter2;
            return porterDuffColorFilter2;
        }
        return porterDuffColorFilter;
    }

    @Override
    public final Paint e(String str) {
        if (str.equals("paintDivider")) {
            return this.c;
        }
        if (str.equals("paintChatActionBackground")) {
            if (this.d == null) {
                Paint paint = new Paint(1);
                this.d = paint;
                paint.setColor(yn2.f(0.1f, -16777216, -1));
            }
            return this.d;
        }
        return etb.T0(str);
    }

    @Override
    public final boolean f() {
        return wja.D0;
    }

    @Override
    public final int g(int i) {
        return i(i);
    }

    @Override
    public final Drawable getDrawable(String str) {
        if (Objects.equals(str, "drawableMsgOutMedia")) {
            y67 y67Var = this.f;
            if (y67Var == null) {
                y67 y67Var2 = new y67(1, true, false, this);
                this.f = y67Var2;
                return y67Var2;
            }
            return y67Var;
        }
        return null;
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final int i(int i) {
        SparseIntArray sparseIntArray = this.b;
        int indexOfKey = sparseIntArray.indexOfKey(i);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        Integer valueOf = Integer.valueOf(i);
        HashSet hashSet = this.a;
        if (!hashSet.contains(valueOf)) {
            hashSet.add(Integer.valueOf(i));
        }
        return etb.u0(i);
    }

    @Override
    public final int k(int i) {
        return i(i);
    }

    public void a() {
    }

    @Override
    public final void j(int i, int i2) {
    }
}
