package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.RadioButton;
public class lfc extends la {
    public lg0 F;
    public ifc J;
    public ifc K;
    public int L;
    public boolean M;
    public jic N;
    public boolean O;
    public final mc9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public jic w;
    public final stb x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList E = new ArrayList();
    public boolean G = false;
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final nd P = new nd(this, (byte) 5);

    public lfc(mc9 mc9Var, Context context, int i, int i2, boolean z, jic jicVar, stb stbVar) {
        this.d = mc9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = jicVar;
        this.x = stbVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i >= 10000) {
            bec H = cec.H(i);
            if (H == null || !H.g()) {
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
    public boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        cec G = G(pd9Var.b());
        if (i >= 10000) {
            bec H = cec.H(i);
            if (H == null || !H.f()) {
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
                ifc ifcVar = (ifc) arrayList.get(i);
                this.N.a(Integer.valueOf(i), new ArrayList(this.E.subList(ifcVar.a, ifcVar.b + 1)));
                this.M = false;
            }
        }
    }

    public final cec G(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.E;
            if (i < arrayList.size()) {
                return (cec) arrayList.get(i);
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
                ifc ifcVar = (ifc) arrayList.get(i2);
                if (i >= ifcVar.a && i <= ifcVar.b) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public int I(int i) {
        return xtb.v0(i, this.x);
    }

    public final boolean J(int i) {
        cec G = G(i);
        cec G2 = G(i + 1);
        if (G != null && !G.j && G2 != null && K(G2.a) == K(G.a)) {
            return true;
        }
        return false;
    }

    public final void L() {
        ifc ifcVar = this.K;
        if (ifcVar != null) {
            ifcVar.b = Math.max(0, this.E.size() - 1);
        }
    }

    public final int M() {
        ?? obj = new Object();
        this.K = obj;
        obj.a = this.E.size();
        ifc ifcVar = this.K;
        ifcVar.b = -1;
        ArrayList arrayList = this.I;
        arrayList.add(ifcVar);
        return arrayList.size() - 1;
    }

    public final boolean N(int i) {
        if (this.r) {
            mc9 mc9Var = this.d;
            if (mc9Var == null || !mc9Var.g1() || !mc9Var.getSectionsDrawBackground()) {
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
        mc9 mc9Var = this.d;
        if (mc9Var != null && mc9Var.e0()) {
            mc9Var.post(new r88((byte) 24, this, z));
        } else {
            Q(z);
        }
    }

    public final void P(pd9 pd9Var) {
        int i;
        View view = pd9Var.a;
        if (view instanceof ptb) {
            ((ptb) view).updateColors();
            Object tag = view.getTag(2131296712);
            int i2 = vub.b;
            if (N(pd9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i2)) {
                if (this.n) {
                    i = xtb.h5;
                } else {
                    i = xtb.d6;
                }
                view.setBackgroundColor(I(i));
            }
            view.setTag(2131296712, Integer.valueOf(i2));
        }
    }

    public final void Q(boolean z) {
        mc9 mc9Var = this.d;
        if (mc9Var == null || !mc9Var.e0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.E;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.J = null;
            this.H.clear();
            this.I.clear();
            jic jicVar = this.w;
            if (jicVar != null) {
                jicVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(pd9 pd9Var, boolean z) {
        if (pd9Var != null) {
            View view = pd9Var.a;
            int i = pd9Var.f;
            if (i >= 10000) {
                bec H = cec.H(i);
                if (H != null) {
                    H.a(this.d, view, G(pd9Var.b()));
                }
            } else if (i != 16) {
            } else {
                ((g69) view).setReorder(z);
            }
        }
    }

    public final void S() {
        mc9 mc9Var = this.d;
        if (mc9Var != null) {
            ArrayList arrayList = mc9Var.L2;
            if (arrayList == null) {
                mc9Var.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.H;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                ifc ifcVar = (ifc) obj;
                mc9Var.L2.add(Long.valueOf(ol.v2(ifcVar.a, ifcVar.b)));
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
        jic jicVar = this.w;
        if (jicVar != null) {
            jicVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        ifc ifcVar = this.J;
        if (ifcVar != null) {
            ifcVar.b = Math.max(0, (this.E.size() + (this.G ? 1 : 0)) - 1);
            ifc ifcVar2 = this.J;
            if (ifcVar2.a == ifcVar2.b) {
                this.H.remove(ifcVar2);
            }
            this.J = null;
        }
    }

    public final void V() {
        ?? obj = new Object();
        this.J = obj;
        obj.a = this.E.size() + (this.G ? 1 : 0);
        ifc ifcVar = this.J;
        ifcVar.b = -1;
        this.H.add(ifcVar);
    }

    @Override
    public final int b() {
        return this.E.size();
    }

    @Override
    public final int d(int i) {
        cec G = G(i);
        if (G == null) {
            return 0;
        }
        return G.a;
    }

    @Override
    public void t(defpackage.pd9 r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lfc.t(pd9, int):void");
    }

    @Override
    public pd9 x(ViewGroup viewGroup, int i) {
        int i2;
        View frameLayout;
        ln4 gj5Var;
        View gj5Var2;
        uqb uqbVar;
        boolean z;
        int i3;
        int i4;
        float f;
        float f2;
        int i5;
        int i6;
        ii2 ii2Var;
        int i7;
        boolean z2 = this.n;
        if (z2) {
            i2 = xtb.h5;
        } else {
            i2 = xtb.d6;
        }
        mc9 mc9Var = this.d;
        stb stbVar = this.x;
        Context context = this.e;
        if (i >= 10000) {
            bec H = cec.H(i);
            if (H != null) {
                gj5Var = H.d(context, mc9Var, this.f, stbVar);
            } else {
                gj5Var = new View(context);
            }
        } else {
            int i8 = 3;
            int i9 = 8;
            boolean z3 = true;
            switch (i) {
                case -5:
                    frameLayout = new FrameLayout(context);
                    frameLayout.setTag(-33024);
                    gj5Var = frameLayout;
                    break;
                case -4:
                case -1:
                    frameLayout = new sw8(context, (byte) 20);
                    if (i == -4) {
                        frameLayout.setTag(-33024);
                    }
                    gj5Var = frameLayout;
                    break;
                case -3:
                    ?? frameLayout2 = new FrameLayout(context);
                    frameLayout2.a = 0;
                    gj5Var = frameLayout2;
                    break;
                case -2:
                    gj5Var = new sw8(context, (byte) 21);
                    break;
                case 0:
                    if (z2) {
                        gj5Var = new gj5(this.e, xtb.L6, 21, 15, 0, false, false, this.x);
                        break;
                    } else {
                        gj5Var = new gj5(context, stbVar);
                        break;
                    }
                case 1:
                    gj5Var2 = new gj5(this.e, xtb.G6, 17, 15, false, this.x);
                    gj5Var = gj5Var2;
                    break;
                case 2:
                    gj5Var = new p3c(context, stbVar);
                    break;
                case 3:
                    qqb qqbVar = new qqb(context, stbVar);
                    qqbVar.setCompactLayout(this.s);
                    gj5Var = qqbVar;
                    break;
                case 4:
                case 9:
                    uqb uqbVar2 = new uqb(context, stbVar);
                    if (i == 9) {
                        uqbVar2.setDrawCheckRipple(true);
                        uqbVar = uqbVar2;
                        uqbVar.d(xtb.g6, xtb.O6, xtb.P6, xtb.Q6, xtb.R6);
                        uqbVar.setTypeface(ol.o());
                        uqbVar.setHeight(56);
                    } else {
                        uqbVar = uqbVar2;
                    }
                    gj5Var = uqbVar;
                    break;
                case 5:
                case 6:
                    if (i == 6) {
                        z = true;
                    } else {
                        z = false;
                    }
                    gj5Var = new qt7(this.e, 21, 60, z, this.x);
                    break;
                case 7:
                case 8:
                default:
                    gj5Var = new grb(context, stbVar);
                    break;
                case 10:
                    ?? frameLayout3 = new FrameLayout(context);
                    frameLayout3.f = 23;
                    TextView textView = new TextView(context);
                    frameLayout3.b = textView;
                    vub.X(textView, xtb.G6, null);
                    op8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    if (pf6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView.setGravity(i3 | 16);
                    boolean z4 = pf6.a0;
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
                    frameLayout3.addView(textView, tye.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout3.c = textView2;
                    vub.X(textView2, xtb.I6, null);
                    op8.w(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    if (pf6.a0) {
                        i5 = 3;
                    } else {
                        i5 = 5;
                    }
                    textView2.setGravity(i5 | 16);
                    textView2.setVisibility(8);
                    if (pf6.a0) {
                        i6 = 3;
                    } else {
                        i6 = 5;
                    }
                    frameLayout3.addView(textView2, tye.d(-2, -1.0f, i6 | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    frameLayout3.d = radioButton;
                    radioButton.setSize(ol.M(20.0f));
                    vub.O(radioButton, xtb.g7, xtb.h7, null);
                    if (!pf6.a0) {
                        i8 = 5;
                    }
                    frameLayout3.addView(radioButton, tye.d(22, 22.0f, i8 | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    frameLayout3.b();
                    frameLayout3.setHorizontalPadding(21);
                    gj5Var = frameLayout3;
                    break;
                case 11:
                case 12:
                    if (i != 12) {
                        i8 = 0;
                    }
                    vgc vgcVar = new vgc(context, 6, i8, false);
                    vgcVar.setSelfAsSavedMessages(true);
                    gj5Var = vgcVar;
                    break;
                case 13:
                    gj5Var2 = new vgc(6, 0, null, this.e, false, true);
                    gj5Var = gj5Var2;
                    break;
                case 14:
                    gj5Var = new ssa(context, stbVar);
                    break;
                case 15:
                    gj5Var = new usa(context, stbVar);
                    break;
                case 16:
                    if (this.N == null) {
                        z3 = false;
                    }
                    gj5Var = new g69(stbVar, context, z3);
                    break;
                case 17:
                    gj5Var = new f69(context, stbVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.F == null) {
                        this.F = new lg0((stb) null);
                    }
                    ii2Var = new n7b(this.e, this.f, i - 18, this.F, this.h);
                    gj5Var = ii2Var;
                    break;
                case 24:
                    gj5Var = new hk1(context, stbVar);
                    break;
                case 25:
                    gj5Var = new ik1(context, stbVar);
                    break;
                case 26:
                    gj5 gj5Var3 = new gj5(this.e, xtb.G6, 23, 20, 0, false, false, this.x);
                    gj5Var3.setTextSize(20.0f);
                    gj5Var = gj5Var3;
                    break;
                case 27:
                    rfb rfbVar = new rfb(context, stbVar);
                    rfbVar.d(false, false);
                    gj5Var = rfbVar;
                    break;
                case 28:
                    frameLayout = new View(context);
                    frameLayout.setTag(-33024);
                    gj5Var = frameLayout;
                    break;
                case 29:
                    gj5Var = new j51(context, stbVar);
                    break;
                case 30:
                    gj5Var = new vrb(context, stbVar);
                    break;
                case 31:
                    if (mc9Var != null && mc9Var.g1()) {
                        h95 h95Var = new h95(28, stbVar, context);
                        h95Var.setNoBackground(true);
                        gj5Var = h95Var;
                        break;
                    } else {
                        gj5Var = new h95(context, stbVar);
                        break;
                    }
                case 32:
                    gj5Var = new l09(context, null);
                    break;
                case 33:
                    gj5Var = new mh3(context, true);
                    break;
                case 34:
                    ln4 ln4Var = new ln4(context, stbVar);
                    ln4Var.setIsSingleCell(true);
                    gj5Var = ln4Var;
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
                        ii2 ii2Var2 = new ii2(this.e, i7, 21, true, this.x);
                        ii2Var2.getCheckBoxRound().b(xtb.V6, xtb.g7, xtb.k7);
                        ii2Var = ii2Var2;
                        gj5Var = ii2Var;
                        break;
                    }
                    i7 = i9;
                    ii2 ii2Var22 = new ii2(this.e, i7, 21, true, this.x);
                    ii2Var22.getCheckBoxRound().b(xtb.V6, xtb.g7, xtb.k7);
                    ii2Var = ii2Var22;
                    gj5Var = ii2Var;
                case 38:
                    gj5Var = new cn2(context, stbVar);
                    break;
                case 39:
                case 40:
                    gj5Var = new tqb(context);
                    break;
                case 42:
                    gj5Var = new gj5(this.e, xtb.L6, 21, 15, 0, false, true, this.x);
                    break;
                case 43:
                    gj5Var = new osb(0, stbVar, context);
                    break;
                case 44:
                    gj5Var = new r79(context, false);
                    break;
            }
        }
        if (N(i)) {
            vub.h(i2, this.P, gj5Var);
        }
        return new pd9(gj5Var);
    }

    @Override
    public void y(pd9 pd9Var) {
        R(pd9Var, this.O);
        P(pd9Var);
    }
}
