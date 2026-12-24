package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import j$.util.Objects;
import java.util.HashSet;
public class n83 implements k0c {
    public final HashSet a = new HashSet();
    public final SparseIntArray b;
    public final Paint c;
    public uja d;
    public PorterDuffColorFilter e;
    public eb7 f;

    public n83() {
        SparseIntArray sparseIntArray = new SparseIntArray();
        this.b = sparseIntArray;
        Paint paint = new Paint();
        this.c = paint;
        sparseIntArray.put(p0c.Hj, -1214008894);
        sparseIntArray.put(p0c.Ij, -1946157057);
        sparseIntArray.put(p0c.Jj, 452984831);
        sparseIntArray.put(p0c.Kj, -665229191);
        sparseIntArray.put(p0c.Lj, -667862461);
        sparseIntArray.put(p0c.Mj, -665229191);
        sparseIntArray.put(p0c.xj, -1);
        sparseIntArray.put(p0c.D5, -1);
        sparseIntArray.put(p0c.k7, -2406842);
        sparseIntArray.put(p0c.B5, -10177041);
        sparseIntArray.put(p0c.bg, fp2.f(0.2f, -16777216, -1));
        int i = p0c.J5;
        sparseIntArray.put(i, fp2.f(0.5f, -16777216, -1));
        sparseIntArray.put(p0c.K5, fp2.f(0.5f, -16777216, -1));
        int i2 = p0c.I5;
        sparseIntArray.put(i2, fp2.p(-1, 17));
        sparseIntArray.put(p0c.y8, -1);
        sparseIntArray.put(p0c.z8, -1);
        sparseIntArray.put(p0c.j7, -1152913);
        sparseIntArray.put(p0c.c6, 385875967);
        int i3 = p0c.C5;
        sparseIntArray.put(i3, 436207615);
        sparseIntArray.put(p0c.Ef, -1);
        sparseIntArray.put(p0c.Ji, -1711276033);
        sparseIntArray.put(p0c.B6, fp2.f(0.5f, -16777216, -1));
        sparseIntArray.put(p0c.n5, fp2.f(0.5f, -16777216, -1));
        sparseIntArray.put(p0c.rj, fp2.f(0.2f, -16777216, -1));
        sparseIntArray.put(p0c.d5, -592138);
        sparseIntArray.put(p0c.l5, -8553091);
        sparseIntArray.put(p0c.p6, -1);
        sparseIntArray.put(p0c.Ff, 1946157055);
        sparseIntArray.put(p0c.Hf, 1946157055);
        sparseIntArray.put(p0c.gg, -1);
        sparseIntArray.put(p0c.vi, -1);
        sparseIntArray.put(p0c.m8, -1);
        sparseIntArray.put(p0c.ag, -1);
        sparseIntArray.put(p0c.uf, fp2.p(-1, 30));
        sparseIntArray.put(p0c.tf, -14670806);
        sparseIntArray.put(p0c.s8, -1);
        sparseIntArray.put(i, fp2.f(0.5f, -16777216, -1));
        sparseIntArray.put(i2, fp2.p(-1, 17));
        sparseIntArray.put(p0c.s6, fp2.p(-1, 127));
        sparseIntArray.put(p0c.Le, -14606046);
        sparseIntArray.put(p0c.Ke, -1);
        sparseIntArray.put(p0c.Uf, -1221292);
        sparseIntArray.put(p0c.Pf, -1);
        sparseIntArray.put(p0c.Vf, -15033089);
        sparseIntArray.put(p0c.Qf, -1);
        sparseIntArray.put(p0c.Yf, 2030043135);
        sparseIntArray.put(p0c.Xf, -10638868);
        sparseIntArray.put(p0c.He, -1);
        sparseIntArray.put(p0c.Ge, p0c.p1(0.6f, -1));
        sparseIntArray.put(p0c.fg, -1515107571);
        sparseIntArray.put(p0c.Sc, -5316609);
        sparseIntArray.put(p0c.Fe, -1);
        sparseIntArray.put(p0c.Ie, p0c.p1(0.9f, -1));
        sparseIntArray.put(p0c.Fl, p0c.p1(0.8f, -1));
        sparseIntArray.put(p0c.De, -14670806);
        sparseIntArray.put(p0c.b5, -14737633);
        sparseIntArray.put(p0c.c5, -16777216);
        sparseIntArray.put(p0c.G5, -15393241);
        sparseIntArray.put(p0c.X5, -15198183);
        sparseIntArray.put(p0c.Hl, -15198183);
        sparseIntArray.put(p0c.Ll, -1);
        sparseIntArray.put(p0c.A6, -1);
        sparseIntArray.put(p0c.xf, -8553090);
        sparseIntArray.put(p0c.b6, -10177027);
        sparseIntArray.put(p0c.Bf, 181267199);
        sparseIntArray.put(p0c.vf, fp2.p(-1, 125));
        sparseIntArray.put(p0c.yf, -2130706433);
        sparseIntArray.put(p0c.zf, fp2.p(-1, 125));
        sparseIntArray.put(p0c.Af, -1);
        sparseIntArray.put(p0c.Cf, -10177041);
        sparseIntArray.put(p0c.wf, fp2.p(-16777216, 30));
        sparseIntArray.put(p0c.Df, fp2.p(-1, 125));
        int i4 = p0c.X6;
        sparseIntArray.put(i4, -16777216);
        sparseIntArray.put(p0c.ig, -15033089);
        sparseIntArray.put(p0c.O5, -1);
        sparseIntArray.put(p0c.Y6, -14079703);
        sparseIntArray.put(p0c.Z6, -8158332);
        sparseIntArray.put(p0c.U6, -16777216);
        sparseIntArray.put(p0c.F6, -15033089);
        sparseIntArray.put(p0c.f6, -10177041);
        sparseIntArray.put(p0c.e6, -10177041);
        sparseIntArray.put(p0c.u6, fp2.f(0.3f, -1, -16777216));
        sparseIntArray.put(p0c.oj, -14605274);
        sparseIntArray.put(p0c.pj, -7616267);
        sparseIntArray.put(p0c.qj, -1);
        sparseIntArray.put(p0c.B8, -233499371);
        sparseIntArray.put(p0c.Gf, -1);
        sparseIntArray.put(p0c.v6, -8355712);
        sparseIntArray.put(p0c.Wg, -1);
        sparseIntArray.put(p0c.Og, -14538189);
        sparseIntArray.put(p0c.u5, -14538189);
        sparseIntArray.put(p0c.T8, -9316522);
        sparseIntArray.put(p0c.R8, -1446156);
        sparseIntArray.put(p0c.Wc, -2110438831);
        sparseIntArray.put(p0c.G6, -10263709);
        sparseIntArray.put(p0c.H6, -15033089);
        sparseIntArray.put(p0c.v5, -15033089);
        sparseIntArray.put(p0c.y5, -15033089);
        sparseIntArray.put(p0c.h5, -15033089);
        sparseIntArray.put(p0c.fk, -832444);
        sparseIntArray.put(p0c.c7, -12692893);
        int i5 = p0c.d7;
        sparseIntArray.put(i5, -10329502);
        sparseIntArray.put(p0c.w5, -1);
        sparseIntArray.put(i3, 436207615);
        sparseIntArray.put(p0c.Li, -13816531);
        sparseIntArray.put(p0c.Mi, -1);
        sparseIntArray.put(p0c.Ki, -657931);
        sparseIntArray.put(p0c.D7, -1);
        sparseIntArray.put(p0c.Gi, -8553091);
        sparseIntArray.put(p0c.Hi, -10177041);
        sparseIntArray.put(p0c.A8, -232841441);
        sparseIntArray.put(p0c.n8, 385875967);
        sparseIntArray.put(p0c.g7, -12500671);
        sparseIntArray.put(p0c.f7, -13133079);
        sparseIntArray.put(p0c.h7, -1);
        sparseIntArray.put(p0c.xi, -15033089);
        sparseIntArray.put(p0c.e5, -10177041);
        sparseIntArray.put(p0c.L5, -1);
        sparseIntArray.put(p0c.Rc, -12147733);
        sparseIntArray.put(p0c.k5, -8553091);
        sparseIntArray.put(p0c.dj, -592138);
        sparseIntArray.put(p0c.fj, -14737633);
        sparseIntArray.put(p0c.gj, -12632257);
        sparseIntArray.put(p0c.ej, -8796932);
        sparseIntArray.put(p0c.sj, 1140850687);
        sparseIntArray.put(p0c.lb, fp2.f(0.4f, -16777216, -1));
        sparseIntArray.put(p0c.ob, 0);
        sparseIntArray.put(p0c.pb, 0);
        sparseIntArray.put(p0c.qb, 0);
        sparseIntArray.put(p0c.xe, fp2.p(-1, 75));
        sparseIntArray.put(p0c.b7, -10177041);
        sparseIntArray.put(i5, -12237499);
        sparseIntArray.put(p0c.e7, -1);
        sparseIntArray.put(p0c.E7, -10703370);
        sparseIntArray.put(p0c.F7, -12547121);
        sparseIntArray.put(p0c.El, -1);
        sparseIntArray.put(p0c.Cl, -1207959553);
        sparseIntArray.put(p0c.Dl, 352321535);
        sparseIntArray.put(p0c.Bj, -8553091);
        sparseIntArray.put(p0c.Ej, -11292689);
        sparseIntArray.put(p0c.Cj, -12829636);
        sparseIntArray.put(p0c.Dj, -11184811);
        sparseIntArray.put(p0c.Il, -15198183);
        k();
        paint.setColor(h(i4));
    }

    @Override
    public final boolean a() {
        return p0c.I.o();
    }

    @Override
    public final ColorFilter b() {
        PorterDuffColorFilter porterDuffColorFilter = this.e;
        if (porterDuffColorFilter == null) {
            PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(h(p0c.A6), PorterDuff.Mode.SRC_IN);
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
        int i = p0c.a;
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
        return p0c.V0(str);
    }

    @Override
    public final uja d() {
        if (this.d == null) {
            uja ujaVar = new uja();
            this.d = ujaVar;
            ujaVar.i(1).c.a(fp2.f(0.1f, -16777216, -1));
            uja ujaVar2 = this.d;
            ujaVar2.i(2).c.a(fp2.f(0.2f, -16777216, -1));
            this.d.i(3).c.a(1073741824);
        }
        return this.d;
    }

    @Override
    public final boolean e() {
        return hqa.B0;
    }

    @Override
    public final int f(int i) {
        return h(i);
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final Drawable getDrawable(String str) {
        if (Objects.equals(str, "drawableMsgOutMedia")) {
            eb7 eb7Var = this.f;
            if (eb7Var == null) {
                eb7 eb7Var2 = new eb7(1, true, false, this);
                this.f = eb7Var2;
                return eb7Var2;
            }
            return eb7Var;
        }
        return null;
    }

    @Override
    public final int h(int i) {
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
        return p0c.t0(i);
    }

    @Override
    public final int j(int i) {
        return h(i);
    }

    public void k() {
    }

    @Override
    public final void i(int i, int i2) {
    }
}
