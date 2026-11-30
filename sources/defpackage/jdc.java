package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.RadioButton;
public class jdc extends la {
    public of0 F;
    public gdc J;
    public gdc K;
    public int L;
    public boolean M;
    public ggc N;
    public boolean O;
    public final ra9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public ggc w;
    public final trb x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList E = new ArrayList();
    public boolean G = false;
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final gd P = new gd(this, (byte) 5);

    public jdc(ra9 ra9Var, Context context, int i, int i2, boolean z, ggc ggcVar, trb trbVar) {
        this.d = ra9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = ggcVar;
        this.x = trbVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i >= 10000) {
            zbc G = acc.G(i);
            if (G == null || !G.g()) {
                return false;
            }
            return true;
        } else if (i != 7 && i != 8 && i != 38 && i != 31 && i != -4 && i != 28 && i != 2 && i != -2) {
            return false;
        } else {
            return true;
        }
    }

    @Override
    public boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        acc G = G(ub9Var.b());
        if (i >= 10000) {
            zbc G2 = acc.G(i);
            if (G2 == null || !G2.f()) {
                return false;
            }
        } else if (i != 3 && i != 5 && i != 6 && i != 30 && i != 4 && i != 10 && i != 44 && i != 11 && i != 12 && i != 17 && i != 16 && i != 29 && i != 25 && i != 27 && i != 32 && i != 33 && i != 35 && i != 36 && i != 37 && i != 41 && i != 39 && i != 40 && i != 38) {
            return false;
        }
        if (G != null && !G.g) {
            return false;
        }
        return true;
    }

    public final void F(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.I;
            if (i < arrayList.size()) {
                gdc gdcVar = (gdc) arrayList.get(i);
                this.N.a(Integer.valueOf(i), new ArrayList(this.E.subList(gdcVar.a, gdcVar.b + 1)));
                this.M = false;
            }
        }
    }

    public final acc G(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.E;
            if (i < arrayList.size()) {
                return (acc) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final int H(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.I;
            if (i2 < arrayList.size()) {
                gdc gdcVar = (gdc) arrayList.get(i2);
                if (i >= gdcVar.a && i <= gdcVar.b) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public int I(int i) {
        return xrb.v0(i, this.x);
    }

    public final boolean J(int i) {
        acc G = G(i);
        acc G2 = G(i + 1);
        if (G != null && !G.j && G2 != null && K(G2.a) == K(G.a)) {
            return true;
        }
        return false;
    }

    public final void L() {
        gdc gdcVar = this.K;
        if (gdcVar != null) {
            gdcVar.b = Math.max(0, this.E.size() - 1);
        }
    }

    public final int M() {
        ?? obj = new Object();
        this.K = obj;
        obj.a = this.E.size();
        gdc gdcVar = this.K;
        gdcVar.b = -1;
        ArrayList arrayList = this.I;
        arrayList.add(gdcVar);
        return arrayList.size() - 1;
    }

    public final boolean N(int i) {
        if (this.r) {
            ra9 ra9Var = this.d;
            if (ra9Var == null || !ra9Var.f1() || !ra9Var.getSectionsDrawBackground()) {
                if (i < 10000) {
                    switch (i) {
                        case -5:
                        case -3:
                        case 0:
                        case 1:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                            return true;
                        case -4:
                        case -2:
                        case -1:
                        case 2:
                        case 7:
                        case 8:
                        case 26:
                        case 31:
                        case 38:
                        default:
                            return false;
                    }
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public void O(boolean z) {
        ra9 ra9Var = this.d;
        if (ra9Var != null && ra9Var.e0()) {
            ra9Var.post(new x68((byte) 24, this, z));
        } else {
            Q(z);
        }
    }

    public final void P(ub9 ub9Var) {
        int i;
        View view = ub9Var.a;
        if (view instanceof qrb) {
            ((qrb) view).updateColors();
            Object tag = view.getTag(2131296712);
            int i2 = vsb.b;
            if (N(ub9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i2)) {
                if (this.n) {
                    i = xrb.h5;
                } else {
                    i = xrb.d6;
                }
                view.setBackgroundColor(I(i));
            }
            view.setTag(2131296712, Integer.valueOf(i2));
        }
    }

    public final void Q(boolean z) {
        ra9 ra9Var = this.d;
        if (ra9Var == null || !ra9Var.e0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.E;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.J = null;
            this.H.clear();
            this.I.clear();
            ggc ggcVar = this.w;
            if (ggcVar != null) {
                ggcVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(ub9 ub9Var, boolean z) {
        if (ub9Var != null) {
            View view = ub9Var.a;
            int i = ub9Var.f;
            if (i >= 10000) {
                zbc G = acc.G(i);
                if (G != null) {
                    G.a(this.d, view, G(ub9Var.b()));
                }
            } else if (i != 16) {
            } else {
                ((k49) view).setReorder(z);
            }
        }
    }

    public final void S() {
        ra9 ra9Var = this.d;
        if (ra9Var != null) {
            ArrayList arrayList = ra9Var.L2;
            if (arrayList == null) {
                ra9Var.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.H;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                gdc gdcVar = (gdc) obj;
                ra9Var.L2.add(Long.valueOf(hl.v2(gdcVar.a, gdcVar.b)));
            }
        }
    }

    public final void T() {
        ArrayList arrayList = this.y;
        arrayList.clear();
        ArrayList arrayList2 = this.E;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        this.H.clear();
        this.I.clear();
        ggc ggcVar = this.w;
        if (ggcVar != null) {
            ggcVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        gdc gdcVar = this.J;
        if (gdcVar != null) {
            gdcVar.b = Math.max(0, (this.E.size() + (this.G ? 1 : 0)) - 1);
            gdc gdcVar2 = this.J;
            if (gdcVar2.a == gdcVar2.b) {
                this.H.remove(gdcVar2);
            }
            this.J = null;
        }
    }

    public final void V() {
        ?? obj = new Object();
        this.J = obj;
        obj.a = this.E.size() + (this.G ? 1 : 0);
        gdc gdcVar = this.J;
        gdcVar.b = -1;
        this.H.add(gdcVar);
    }

    @Override
    public final int b() {
        return this.E.size();
    }

    @Override
    public final int d(int i) {
        acc G = G(i);
        if (G == null) {
            return 0;
        }
        return G.a;
    }

    @Override
    public void t(defpackage.ub9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jdc.t(ub9, int):void");
    }

    @Override
    public ub9 x(ViewGroup viewGroup, int i) {
        int i2;
        View frameLayout;
        ul4 oh5Var;
        View oh5Var2;
        tob tobVar;
        boolean z;
        int i3;
        int i4;
        float f;
        float f2;
        int i5;
        int i6;
        ch2 ch2Var;
        int i7;
        boolean z2 = this.n;
        if (z2) {
            i2 = xrb.h5;
        } else {
            i2 = xrb.d6;
        }
        ra9 ra9Var = this.d;
        trb trbVar = this.x;
        Context context = this.e;
        if (i >= 10000) {
            zbc G = acc.G(i);
            if (G != null) {
                oh5Var = G.d(context, ra9Var, this.f, trbVar);
            } else {
                oh5Var = new View(context);
            }
        } else {
            int i8 = 3;
            int i9 = 8;
            boolean z3 = true;
            switch (i) {
                case -5:
                    frameLayout = new FrameLayout(context);
                    frameLayout.setTag(-33024);
                    oh5Var = frameLayout;
                    break;
                case -4:
                case -1:
                    frameLayout = new xu8(context, (byte) 20);
                    if (i == -4) {
                        frameLayout.setTag(-33024);
                    }
                    oh5Var = frameLayout;
                    break;
                case -3:
                    ?? frameLayout2 = new FrameLayout(context);
                    frameLayout2.a = 0;
                    oh5Var = frameLayout2;
                    break;
                case -2:
                    oh5Var = new xu8(context, (byte) 21);
                    break;
                case 0:
                    if (z2) {
                        oh5Var = new oh5(this.e, xrb.L6, 21, 15, 0, false, false, this.x);
                        break;
                    } else {
                        oh5Var = new oh5(context, trbVar);
                        break;
                    }
                case 1:
                    oh5Var2 = new oh5(this.e, xrb.G6, 17, 15, false, this.x);
                    oh5Var = oh5Var2;
                    break;
                case 2:
                    oh5Var = new n1c(context, trbVar);
                    break;
                case 3:
                    pob pobVar = new pob(context, trbVar);
                    pobVar.setCompactLayout(this.s);
                    oh5Var = pobVar;
                    break;
                case 4:
                case 9:
                    tob tobVar2 = new tob(context, trbVar);
                    if (i == 9) {
                        tobVar2.setDrawCheckRipple(true);
                        tobVar = tobVar2;
                        tobVar.d(xrb.g6, xrb.O6, xrb.P6, xrb.Q6, xrb.R6);
                        tobVar.setTypeface(hl.o());
                        tobVar.setHeight(56);
                    } else {
                        tobVar = tobVar2;
                    }
                    oh5Var = tobVar;
                    break;
                case 5:
                case 6:
                    if (i == 6) {
                        z = true;
                    } else {
                        z = false;
                    }
                    oh5Var = new wr7(this.e, 21, 60, z, this.x);
                    break;
                case 7:
                case 8:
                default:
                    oh5Var = new fpb(context, trbVar);
                    break;
                case 10:
                    ?? frameLayout3 = new FrameLayout(context);
                    frameLayout3.f = 23;
                    TextView textView = new TextView(context);
                    frameLayout3.b = textView;
                    vsb.X(textView, xrb.G6, null);
                    tn8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    if (xd6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView.setGravity(i3 | 16);
                    boolean z4 = xd6.a0;
                    if (z4) {
                        i4 = 5;
                    } else {
                        i4 = 3;
                    }
                    int i10 = i4 | 48;
                    if (z4) {
                        f = 61.0f;
                    } else {
                        f = 23.0f;
                    }
                    if (z4) {
                        f2 = 23.0f;
                    } else {
                        f2 = 61.0f;
                    }
                    frameLayout3.addView(textView, rwe.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout3.c = textView2;
                    vsb.X(textView2, xrb.I6, null);
                    tn8.w(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    if (xd6.a0) {
                        i5 = 3;
                    } else {
                        i5 = 5;
                    }
                    textView2.setGravity(i5 | 16);
                    textView2.setVisibility(8);
                    if (xd6.a0) {
                        i6 = 3;
                    } else {
                        i6 = 5;
                    }
                    frameLayout3.addView(textView2, rwe.d(-2, -1.0f, i6 | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    frameLayout3.d = radioButton;
                    radioButton.setSize(hl.M(20.0f));
                    vsb.O(radioButton, xrb.g7, xrb.h7, null);
                    if (!xd6.a0) {
                        i8 = 5;
                    }
                    frameLayout3.addView(radioButton, rwe.d(22, 22.0f, i8 | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    frameLayout3.b();
                    frameLayout3.setHorizontalPadding(21);
                    oh5Var = frameLayout3;
                    break;
                case 11:
                case 12:
                    if (i != 12) {
                        i8 = 0;
                    }
                    tec tecVar = new tec(context, 6, i8, false);
                    tecVar.setSelfAsSavedMessages(true);
                    oh5Var = tecVar;
                    break;
                case 13:
                    oh5Var2 = new tec(6, 0, null, this.e, false, true);
                    oh5Var = oh5Var2;
                    break;
                case 14:
                    oh5Var = new uqa(context, trbVar);
                    break;
                case 15:
                    oh5Var = new wqa(context, trbVar);
                    break;
                case 16:
                    if (this.N == null) {
                        z3 = false;
                    }
                    oh5Var = new k49(trbVar, context, z3);
                    break;
                case 17:
                    oh5Var = new j49(context, trbVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.F == null) {
                        this.F = new of0((trb) null);
                    }
                    ch2Var = new o5b(this.e, this.f, i - 18, this.F, this.h);
                    oh5Var = ch2Var;
                    break;
                case 24:
                    oh5Var = new ij1(context, trbVar);
                    break;
                case 25:
                    oh5Var = new jj1(context, trbVar);
                    break;
                case 26:
                    oh5 oh5Var3 = new oh5(this.e, xrb.G6, 23, 20, 0, false, false, this.x);
                    oh5Var3.setTextSize(20.0f);
                    oh5Var = oh5Var3;
                    break;
                case 27:
                    tdb tdbVar = new tdb(context, trbVar);
                    tdbVar.d(false, false);
                    oh5Var = tdbVar;
                    break;
                case 28:
                    frameLayout = new View(context);
                    frameLayout.setTag(-33024);
                    oh5Var = frameLayout;
                    break;
                case 29:
                    oh5Var = new m41(context, trbVar);
                    break;
                case 30:
                    oh5Var = new upb(context, trbVar);
                    break;
                case 31:
                    if (ra9Var != null && ra9Var.f1()) {
                        p75 p75Var = new p75(28, trbVar, context);
                        p75Var.setNoBackground(true);
                        oh5Var = p75Var;
                        break;
                    } else {
                        oh5Var = new p75(context, trbVar);
                        break;
                    }
                case 32:
                    oh5Var = new qy8(context, null);
                    break;
                case 33:
                    oh5Var = new ag3(context, true);
                    break;
                case 34:
                    ul4 ul4Var = new ul4(context, trbVar);
                    ul4Var.setIsSingleCell(true);
                    oh5Var = ul4Var;
                    break;
                case 35:
                case 36:
                case 37:
                case 41:
                    if (i == 35) {
                        i9 = 4;
                    } else {
                        if (i == 36) {
                            i7 = 6;
                        } else if (i == 37) {
                            i9 = 7;
                        } else if (i != 41) {
                            i7 = 0;
                        }
                        ch2 ch2Var2 = new ch2(this.e, i7, 21, true, this.x);
                        ch2Var2.getCheckBoxRound().b(xrb.V6, xrb.g7, xrb.k7);
                        ch2Var = ch2Var2;
                        oh5Var = ch2Var;
                        break;
                    }
                    i7 = i9;
                    ch2 ch2Var22 = new ch2(this.e, i7, 21, true, this.x);
                    ch2Var22.getCheckBoxRound().b(xrb.V6, xrb.g7, xrb.k7);
                    ch2Var = ch2Var22;
                    oh5Var = ch2Var;
                case 38:
                    oh5Var = new vl2(context, trbVar);
                    break;
                case 39:
                case 40:
                    oh5Var = new sob(context);
                    break;
                case 42:
                    oh5Var = new oh5(this.e, xrb.L6, 21, 15, 0, false, true, this.x);
                    break;
                case 43:
                    oh5Var = new oqb(0, trbVar, context);
                    break;
                case 44:
                    oh5Var = new v59(context, false);
                    break;
            }
        }
        if (N(i)) {
            vsb.h(i2, this.P, oh5Var);
        }
        return new ub9(oh5Var);
    }

    @Override
    public void y(ub9 ub9Var) {
        R(ub9Var, this.O);
        P(ub9Var);
    }
}
