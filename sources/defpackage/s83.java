package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import j$.util.Objects;
import java.util.HashSet;
public class s83 implements rxb {
    public final HashSet a = new HashSet();
    public final SparseIntArray b;
    public final Paint c;
    public sha d;
    public PorterDuffColorFilter e;
    public w97 f;

    public s83() {
        SparseIntArray sparseIntArray = new SparseIntArray();
        this.b = sparseIntArray;
        Paint paint = new Paint();
        this.c = paint;
        sparseIntArray.put(vxb.Hj, -1214008894);
        sparseIntArray.put(vxb.Ij, -1946157057);
        sparseIntArray.put(vxb.Jj, 452984831);
        sparseIntArray.put(vxb.Kj, -665229191);
        sparseIntArray.put(vxb.Lj, -667862461);
        sparseIntArray.put(vxb.Mj, -665229191);
        sparseIntArray.put(vxb.xj, -1);
        sparseIntArray.put(vxb.D5, -1);
        sparseIntArray.put(vxb.k7, -2406842);
        sparseIntArray.put(vxb.B5, -10177041);
        sparseIntArray.put(vxb.bg, hp2.f(0.2f, -16777216, -1));
        int i = vxb.J5;
        sparseIntArray.put(i, hp2.f(0.5f, -16777216, -1));
        sparseIntArray.put(vxb.K5, hp2.f(0.5f, -16777216, -1));
        int i2 = vxb.I5;
        sparseIntArray.put(i2, hp2.o(-1, 17));
        sparseIntArray.put(vxb.y8, -1);
        sparseIntArray.put(vxb.z8, -1);
        sparseIntArray.put(vxb.j7, -1152913);
        sparseIntArray.put(vxb.c6, 385875967);
        int i3 = vxb.C5;
        sparseIntArray.put(i3, 436207615);
        sparseIntArray.put(vxb.Ef, -1);
        sparseIntArray.put(vxb.Ji, -1711276033);
        sparseIntArray.put(vxb.B6, hp2.f(0.5f, -16777216, -1));
        sparseIntArray.put(vxb.n5, hp2.f(0.5f, -16777216, -1));
        sparseIntArray.put(vxb.rj, hp2.f(0.2f, -16777216, -1));
        sparseIntArray.put(vxb.d5, -592138);
        sparseIntArray.put(vxb.l5, -8553091);
        sparseIntArray.put(vxb.p6, -1);
        sparseIntArray.put(vxb.Ff, 1946157055);
        sparseIntArray.put(vxb.Hf, 1946157055);
        sparseIntArray.put(vxb.gg, -1);
        sparseIntArray.put(vxb.vi, -1);
        sparseIntArray.put(vxb.m8, -1);
        sparseIntArray.put(vxb.ag, -1);
        sparseIntArray.put(vxb.uf, hp2.o(-1, 30));
        sparseIntArray.put(vxb.tf, -14670806);
        sparseIntArray.put(vxb.s8, -1);
        sparseIntArray.put(i, hp2.f(0.5f, -16777216, -1));
        sparseIntArray.put(i2, hp2.o(-1, 17));
        sparseIntArray.put(vxb.s6, hp2.o(-1, 127));
        sparseIntArray.put(vxb.Le, -14606046);
        sparseIntArray.put(vxb.Ke, -1);
        sparseIntArray.put(vxb.Uf, -1221292);
        sparseIntArray.put(vxb.Pf, -1);
        sparseIntArray.put(vxb.Vf, -15033089);
        sparseIntArray.put(vxb.Qf, -1);
        sparseIntArray.put(vxb.Yf, 2030043135);
        sparseIntArray.put(vxb.Xf, -10638868);
        sparseIntArray.put(vxb.He, -1);
        sparseIntArray.put(vxb.Ge, vxb.p1(0.6f, -1));
        sparseIntArray.put(vxb.fg, -1515107571);
        sparseIntArray.put(vxb.Sc, -5316609);
        sparseIntArray.put(vxb.Fe, -1);
        sparseIntArray.put(vxb.Ie, vxb.p1(0.9f, -1));
        sparseIntArray.put(vxb.Fl, vxb.p1(0.8f, -1));
        sparseIntArray.put(vxb.De, -14670806);
        sparseIntArray.put(vxb.b5, -14737633);
        sparseIntArray.put(vxb.c5, -16777216);
        sparseIntArray.put(vxb.G5, -15393241);
        sparseIntArray.put(vxb.X5, -15198183);
        sparseIntArray.put(vxb.Hl, -15198183);
        sparseIntArray.put(vxb.Ll, -1);
        sparseIntArray.put(vxb.A6, -1);
        sparseIntArray.put(vxb.xf, -8553090);
        sparseIntArray.put(vxb.b6, -10177027);
        sparseIntArray.put(vxb.Bf, 181267199);
        sparseIntArray.put(vxb.vf, hp2.o(-1, 125));
        sparseIntArray.put(vxb.yf, -2130706433);
        sparseIntArray.put(vxb.zf, hp2.o(-1, 125));
        sparseIntArray.put(vxb.Af, -1);
        sparseIntArray.put(vxb.Cf, -10177041);
        sparseIntArray.put(vxb.wf, hp2.o(-16777216, 30));
        sparseIntArray.put(vxb.Df, hp2.o(-1, 125));
        int i4 = vxb.X6;
        sparseIntArray.put(i4, -16777216);
        sparseIntArray.put(vxb.ig, -15033089);
        sparseIntArray.put(vxb.O5, -1);
        sparseIntArray.put(vxb.Y6, -14079703);
        sparseIntArray.put(vxb.Z6, -8158332);
        sparseIntArray.put(vxb.U6, -16777216);
        sparseIntArray.put(vxb.F6, -15033089);
        sparseIntArray.put(vxb.f6, -10177041);
        sparseIntArray.put(vxb.e6, -10177041);
        sparseIntArray.put(vxb.u6, hp2.f(0.3f, -1, -16777216));
        sparseIntArray.put(vxb.oj, -14605274);
        sparseIntArray.put(vxb.pj, -7616267);
        sparseIntArray.put(vxb.qj, -1);
        sparseIntArray.put(vxb.B8, -233499371);
        sparseIntArray.put(vxb.Gf, -1);
        sparseIntArray.put(vxb.v6, -8355712);
        sparseIntArray.put(vxb.Wg, -1);
        sparseIntArray.put(vxb.Og, -14538189);
        sparseIntArray.put(vxb.u5, -14538189);
        sparseIntArray.put(vxb.T8, -9316522);
        sparseIntArray.put(vxb.R8, -1446156);
        sparseIntArray.put(vxb.Wc, -2110438831);
        sparseIntArray.put(vxb.G6, -10263709);
        sparseIntArray.put(vxb.H6, -15033089);
        sparseIntArray.put(vxb.v5, -15033089);
        sparseIntArray.put(vxb.y5, -15033089);
        sparseIntArray.put(vxb.h5, -15033089);
        sparseIntArray.put(vxb.fk, -832444);
        sparseIntArray.put(vxb.c7, -12692893);
        int i5 = vxb.d7;
        sparseIntArray.put(i5, -10329502);
        sparseIntArray.put(vxb.w5, -1);
        sparseIntArray.put(i3, 436207615);
        sparseIntArray.put(vxb.Li, -13816531);
        sparseIntArray.put(vxb.Mi, -1);
        sparseIntArray.put(vxb.Ki, -657931);
        sparseIntArray.put(vxb.D7, -1);
        sparseIntArray.put(vxb.Gi, -8553091);
        sparseIntArray.put(vxb.Hi, -10177041);
        sparseIntArray.put(vxb.A8, -232841441);
        sparseIntArray.put(vxb.n8, 385875967);
        sparseIntArray.put(vxb.g7, -12500671);
        sparseIntArray.put(vxb.f7, -13133079);
        sparseIntArray.put(vxb.h7, -1);
        sparseIntArray.put(vxb.xi, -15033089);
        sparseIntArray.put(vxb.e5, -10177041);
        sparseIntArray.put(vxb.L5, -1);
        sparseIntArray.put(vxb.Rc, -12147733);
        sparseIntArray.put(vxb.k5, -8553091);
        sparseIntArray.put(vxb.dj, -592138);
        sparseIntArray.put(vxb.fj, -14737633);
        sparseIntArray.put(vxb.gj, -12632257);
        sparseIntArray.put(vxb.ej, -8796932);
        sparseIntArray.put(vxb.sj, 1140850687);
        sparseIntArray.put(vxb.lb, hp2.f(0.4f, -16777216, -1));
        sparseIntArray.put(vxb.ob, 0);
        sparseIntArray.put(vxb.pb, 0);
        sparseIntArray.put(vxb.qb, 0);
        sparseIntArray.put(vxb.xe, hp2.o(-1, 75));
        sparseIntArray.put(vxb.b7, -10177041);
        sparseIntArray.put(i5, -12237499);
        sparseIntArray.put(vxb.e7, -1);
        sparseIntArray.put(vxb.E7, -10703370);
        sparseIntArray.put(vxb.F7, -12547121);
        sparseIntArray.put(vxb.El, -1);
        sparseIntArray.put(vxb.Cl, -1207959553);
        sparseIntArray.put(vxb.Dl, 352321535);
        sparseIntArray.put(vxb.Bj, -8553091);
        sparseIntArray.put(vxb.Ej, -11292689);
        sparseIntArray.put(vxb.Cj, -12829636);
        sparseIntArray.put(vxb.Dj, -11184811);
        sparseIntArray.put(vxb.Il, -15198183);
        l();
        paint.setColor(i(i4));
    }

    @Override
    public final boolean a() {
        return vxb.I.o();
    }

    @Override
    public final ColorFilter b() {
        PorterDuffColorFilter porterDuffColorFilter = this.e;
        if (porterDuffColorFilter == null) {
            PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(i(vxb.A6), PorterDuff.Mode.SRC_IN);
            this.e = porterDuffColorFilter2;
            return porterDuffColorFilter2;
        }
        return porterDuffColorFilter;
    }

    @Override
    public final Paint c(String str) {
        if (str.equals("paintDivider")) {
            return this.c;
        }
        int i = vxb.a;
        int i2 = 2;
        char c = 65535;
        switch (str.hashCode()) {
            case -2115747302:
                if (str.equals("paintChatMessageBackgroundSelected")) {
                    c = 0;
                    break;
                }
                break;
            case 561929466:
                if (str.equals("paintChatActionBackground")) {
                    c = 1;
                    break;
                }
                break;
            case 1897339317:
                if (str.equals("paintChatActionBackgroundSelected")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                i2 = 3;
                break;
            case 1:
                i2 = 1;
                break;
            case 2:
                break;
            default:
                i2 = 0;
                break;
        }
        if (i2 != 0) {
            return d().c(i2);
        }
        return vxb.U0(str);
    }

    @Override
    public final sha d() {
        if (this.d == null) {
            sha shaVar = new sha();
            this.d = shaVar;
            shaVar.i(1).c.a(hp2.f(0.1f, -16777216, -1));
            sha shaVar2 = this.d;
            shaVar2.i(2).c.a(hp2.f(0.2f, -16777216, -1));
            this.d.i(3).c.a(1073741824);
        }
        return this.d;
    }

    @Override
    public final boolean e() {
        return doa.C0;
    }

    @Override
    public final int f(int i) {
        return i(i);
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final Drawable getDrawable(String str) {
        if (Objects.equals(str, "drawableMsgOutMedia")) {
            w97 w97Var = this.f;
            if (w97Var == null) {
                w97 w97Var2 = new w97(1, true, false, this);
                this.f = w97Var2;
                return w97Var2;
            }
            return w97Var;
        }
        return null;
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
        return vxb.t0(i);
    }

    @Override
    public final int k(int i) {
        return i(i);
    }

    @Override
    public final rxb h() {
        return this;
    }

    public void l() {
    }

    @Override
    public final void j(int i, int i2) {
    }
}
