package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import j$.util.Objects;
import java.util.HashSet;
public class b83 implements nvb {
    public final HashSet a = new HashSet();
    public final SparseIntArray b;
    public final Paint c;
    public Paint d;
    public PorterDuffColorFilter e;
    public j87 f;

    public b83() {
        SparseIntArray sparseIntArray = new SparseIntArray();
        this.b = sparseIntArray;
        Paint paint = new Paint();
        this.c = paint;
        sparseIntArray.put(svb.Nj, -1214008894);
        sparseIntArray.put(svb.Oj, -1946157057);
        sparseIntArray.put(svb.Pj, 452984831);
        sparseIntArray.put(svb.Qj, -665229191);
        sparseIntArray.put(svb.Rj, -667862461);
        sparseIntArray.put(svb.Sj, -665229191);
        sparseIntArray.put(svb.Dj, -1);
        sparseIntArray.put(svb.J5, -1);
        sparseIntArray.put(svb.q7, -2406842);
        sparseIntArray.put(svb.H5, -10177041);
        sparseIntArray.put(svb.hg, qo2.f(0.2f, -16777216, -1));
        int i = svb.P5;
        sparseIntArray.put(i, qo2.f(0.5f, -16777216, -1));
        sparseIntArray.put(svb.Q5, qo2.f(0.5f, -16777216, -1));
        int i2 = svb.O5;
        sparseIntArray.put(i2, qo2.o(-1, 17));
        sparseIntArray.put(svb.E8, -1);
        sparseIntArray.put(svb.F8, -1);
        sparseIntArray.put(svb.p7, -1152913);
        sparseIntArray.put(svb.i6, 385875967);
        int i3 = svb.I5;
        sparseIntArray.put(i3, 436207615);
        sparseIntArray.put(svb.Kf, -1);
        sparseIntArray.put(svb.Pi, -1711276033);
        sparseIntArray.put(svb.H6, qo2.f(0.5f, -16777216, -1));
        sparseIntArray.put(svb.t5, qo2.f(0.5f, -16777216, -1));
        sparseIntArray.put(svb.xj, qo2.f(0.2f, -16777216, -1));
        sparseIntArray.put(svb.j5, -592138);
        sparseIntArray.put(svb.r5, -8553091);
        sparseIntArray.put(svb.v6, -1);
        sparseIntArray.put(svb.Lf, 1946157055);
        sparseIntArray.put(svb.Nf, 1946157055);
        sparseIntArray.put(svb.mg, -1);
        sparseIntArray.put(svb.Bi, -1);
        sparseIntArray.put(svb.s8, -1);
        sparseIntArray.put(svb.gg, -1);
        sparseIntArray.put(svb.Af, qo2.o(-1, 30));
        sparseIntArray.put(svb.zf, -14670806);
        sparseIntArray.put(svb.y8, -1);
        sparseIntArray.put(i, qo2.f(0.5f, -16777216, -1));
        sparseIntArray.put(i2, qo2.o(-1, 17));
        sparseIntArray.put(svb.y6, qo2.o(-1, 127));
        sparseIntArray.put(svb.Re, -14606046);
        sparseIntArray.put(svb.Qe, -1);
        sparseIntArray.put(svb.ag, -1221292);
        sparseIntArray.put(svb.Vf, -1);
        sparseIntArray.put(svb.bg, -15033089);
        sparseIntArray.put(svb.Wf, -1);
        sparseIntArray.put(svb.eg, 2030043135);
        sparseIntArray.put(svb.dg, -10638868);
        sparseIntArray.put(svb.Ne, -1);
        sparseIntArray.put(svb.Me, svb.r1(0.6f, -1));
        sparseIntArray.put(svb.lg, -1515107571);
        sparseIntArray.put(svb.Yc, -5316609);
        sparseIntArray.put(svb.Le, -1);
        sparseIntArray.put(svb.Oe, svb.r1(0.9f, -1));
        sparseIntArray.put(svb.Ll, svb.r1(0.8f, -1));
        sparseIntArray.put(svb.Je, -14670806);
        sparseIntArray.put(svb.h5, -14737633);
        sparseIntArray.put(svb.i5, -16777216);
        sparseIntArray.put(svb.M5, -15393241);
        sparseIntArray.put(svb.d6, -15198183);
        sparseIntArray.put(svb.Nl, -15198183);
        sparseIntArray.put(svb.Rl, -1);
        sparseIntArray.put(svb.G6, -1);
        sparseIntArray.put(svb.Df, -8553090);
        sparseIntArray.put(svb.h6, -10177027);
        sparseIntArray.put(svb.Hf, 181267199);
        sparseIntArray.put(svb.Bf, qo2.o(-1, 125));
        sparseIntArray.put(svb.Ef, -2130706433);
        sparseIntArray.put(svb.Ff, qo2.o(-1, 125));
        sparseIntArray.put(svb.Gf, -1);
        sparseIntArray.put(svb.If, -10177041);
        sparseIntArray.put(svb.Cf, qo2.o(-16777216, 30));
        sparseIntArray.put(svb.Jf, qo2.o(-1, 125));
        int i4 = svb.d7;
        sparseIntArray.put(i4, -16777216);
        sparseIntArray.put(svb.og, -15033089);
        sparseIntArray.put(svb.U5, -1);
        sparseIntArray.put(svb.e7, -14079703);
        sparseIntArray.put(svb.f7, -8158332);
        sparseIntArray.put(svb.a7, -16777216);
        sparseIntArray.put(svb.L6, -15033089);
        sparseIntArray.put(svb.l6, -10177041);
        sparseIntArray.put(svb.k6, -10177041);
        sparseIntArray.put(svb.A6, qo2.f(0.3f, -1, -16777216));
        sparseIntArray.put(svb.uj, -14605274);
        sparseIntArray.put(svb.vj, -7616267);
        sparseIntArray.put(svb.wj, -1);
        sparseIntArray.put(svb.H8, -233499371);
        sparseIntArray.put(svb.Mf, -1);
        sparseIntArray.put(svb.B6, -8355712);
        sparseIntArray.put(svb.ch, -1);
        sparseIntArray.put(svb.Ug, -14538189);
        sparseIntArray.put(svb.A5, -14538189);
        sparseIntArray.put(svb.Z8, -9316522);
        sparseIntArray.put(svb.X8, -1446156);
        sparseIntArray.put(svb.cd, -2110438831);
        sparseIntArray.put(svb.M6, -10263709);
        sparseIntArray.put(svb.N6, -15033089);
        sparseIntArray.put(svb.B5, -15033089);
        sparseIntArray.put(svb.E5, -15033089);
        sparseIntArray.put(svb.n5, -15033089);
        sparseIntArray.put(svb.lk, -832444);
        sparseIntArray.put(svb.i7, -12692893);
        int i5 = svb.j7;
        sparseIntArray.put(i5, -10329502);
        sparseIntArray.put(svb.C5, -1);
        sparseIntArray.put(i3, 436207615);
        sparseIntArray.put(svb.Ri, -13816531);
        sparseIntArray.put(svb.Si, -1);
        sparseIntArray.put(svb.Qi, -657931);
        sparseIntArray.put(svb.J7, -1);
        sparseIntArray.put(svb.Mi, -8553091);
        sparseIntArray.put(svb.Ni, -10177041);
        sparseIntArray.put(svb.G8, -232841441);
        sparseIntArray.put(svb.t8, 385875967);
        sparseIntArray.put(svb.m7, -12500671);
        sparseIntArray.put(svb.l7, -13133079);
        sparseIntArray.put(svb.n7, -1);
        sparseIntArray.put(svb.Di, -15033089);
        sparseIntArray.put(svb.k5, -10177041);
        sparseIntArray.put(svb.R5, -1);
        sparseIntArray.put(svb.Xc, -12147733);
        sparseIntArray.put(svb.q5, -8553091);
        sparseIntArray.put(svb.jj, -592138);
        sparseIntArray.put(svb.lj, -14737633);
        sparseIntArray.put(svb.mj, -12632257);
        sparseIntArray.put(svb.kj, -8796932);
        sparseIntArray.put(svb.yj, 1140850687);
        sparseIntArray.put(svb.rb, qo2.f(0.4f, -16777216, -1));
        sparseIntArray.put(svb.ub, 0);
        sparseIntArray.put(svb.vb, 0);
        sparseIntArray.put(svb.wb, 0);
        sparseIntArray.put(svb.De, qo2.o(-1, 75));
        sparseIntArray.put(svb.h7, -10177041);
        sparseIntArray.put(i5, -12237499);
        sparseIntArray.put(svb.k7, -1);
        sparseIntArray.put(svb.K7, -10703370);
        sparseIntArray.put(svb.L7, -12547121);
        sparseIntArray.put(svb.Kl, -1);
        sparseIntArray.put(svb.Il, -1207959553);
        sparseIntArray.put(svb.Jl, 352321535);
        sparseIntArray.put(svb.Hj, -8553091);
        sparseIntArray.put(svb.Kj, -11292689);
        sparseIntArray.put(svb.Ij, -12829636);
        sparseIntArray.put(svb.Jj, -11184811);
        sparseIntArray.put(svb.Ol, -15198183);
        a();
        paint.setColor(j(i4));
    }

    @Override
    public final boolean b() {
        return svb.I.o();
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        svb.q(f, f2, i, i2);
    }

    @Override
    public final ColorFilter d() {
        PorterDuffColorFilter porterDuffColorFilter = this.e;
        if (porterDuffColorFilter == null) {
            PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(j(svb.G6), PorterDuff.Mode.SRC_IN);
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
                paint.setColor(qo2.f(0.1f, -16777216, -1));
            }
            return this.d;
        }
        return svb.U0(str);
    }

    @Override
    public final boolean f() {
        return fma.C0;
    }

    @Override
    public final int g(int i) {
        return j(i);
    }

    @Override
    public final Drawable getDrawable(String str) {
        if (Objects.equals(str, "drawableMsgOutMedia")) {
            j87 j87Var = this.f;
            if (j87Var == null) {
                j87 j87Var2 = new j87(1, true, false, this);
                this.f = j87Var2;
                return j87Var2;
            }
            return j87Var;
        }
        return null;
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final int j(int i) {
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
        return svb.v0(i);
    }

    @Override
    public final int l(int i) {
        return j(i);
    }

    public void a() {
    }

    @Override
    public final nvb i() {
        return this;
    }

    @Override
    public final void k(int i, int i2) {
    }
}
