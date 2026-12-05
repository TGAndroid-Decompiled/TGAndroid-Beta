package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.RadioButton;
public class ahc extends la {
    public mg0 F;
    public xgc J;
    public xgc K;
    public int L;
    public boolean M;
    public yjc N;
    public boolean O;
    public final td9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public yjc w;
    public final hvb x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList E = new ArrayList();
    public boolean G = false;
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final od P = new od(this, (byte) 5);

    public ahc(td9 td9Var, Context context, int i, int i2, boolean z, yjc yjcVar, hvb hvbVar) {
        this.d = td9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = yjcVar;
        this.x = hvbVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i >= 10000) {
            qfc H = rfc.H(i);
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
    public boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        rfc G = G(ue9Var.b());
        if (i >= 10000) {
            qfc H = rfc.H(i);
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
                xgc xgcVar = (xgc) arrayList.get(i);
                this.N.a(Integer.valueOf(i), new ArrayList(this.E.subList(xgcVar.a, xgcVar.b + 1)));
                this.M = false;
            }
        }
    }

    public final rfc G(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.E;
            if (i < arrayList.size()) {
                return (rfc) arrayList.get(i);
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
                xgc xgcVar = (xgc) arrayList.get(i2);
                if (i >= xgcVar.a && i <= xgcVar.b) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public int I(int i) {
        return lvb.v0(i, this.x);
    }

    public final boolean J(int i) {
        rfc G = G(i);
        rfc G2 = G(i + 1);
        if (G != null && !G.j && G2 != null && K(G2.a) == K(G.a)) {
            return true;
        }
        return false;
    }

    public final void L() {
        xgc xgcVar = this.K;
        if (xgcVar != null) {
            xgcVar.b = Math.max(0, this.E.size() - 1);
        }
    }

    public final int M() {
        ?? obj = new Object();
        this.K = obj;
        obj.a = this.E.size();
        xgc xgcVar = this.K;
        xgcVar.b = -1;
        ArrayList arrayList = this.I;
        arrayList.add(xgcVar);
        return arrayList.size() - 1;
    }

    public final boolean N(int i) {
        if (this.r) {
            td9 td9Var = this.d;
            if (td9Var == null || !td9Var.f1() || !td9Var.getSectionsDrawBackground()) {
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
        td9 td9Var = this.d;
        if (td9Var != null && td9Var.e0()) {
            td9Var.post(new z98((byte) 21, this, z));
        } else {
            Q(z);
        }
    }

    public final void P(ue9 ue9Var) {
        int i;
        View view = ue9Var.a;
        if (view instanceof evb) {
            ((evb) view).updateColors();
            Object tag = view.getTag(2131296712);
            int i2 = jwb.b;
            if (N(ue9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i2)) {
                if (this.n) {
                    i = lvb.h5;
                } else {
                    i = lvb.d6;
                }
                view.setBackgroundColor(I(i));
            }
            view.setTag(2131296712, Integer.valueOf(i2));
        }
    }

    public final void Q(boolean z) {
        td9 td9Var = this.d;
        if (td9Var == null || !td9Var.e0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.E;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.J = null;
            this.H.clear();
            this.I.clear();
            yjc yjcVar = this.w;
            if (yjcVar != null) {
                yjcVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(ue9 ue9Var, boolean z) {
        if (ue9Var != null) {
            View view = ue9Var.a;
            int i = ue9Var.f;
            if (i >= 10000) {
                qfc H = rfc.H(i);
                if (H != null) {
                    H.a(this.d, view, G(ue9Var.b()));
                }
            } else if (i != 16) {
            } else {
                ((p79) view).setReorder(z);
            }
        }
    }

    public final void S() {
        td9 td9Var = this.d;
        if (td9Var != null) {
            ArrayList arrayList = td9Var.L2;
            if (arrayList == null) {
                td9Var.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.H;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                xgc xgcVar = (xgc) obj;
                td9Var.L2.add(Long.valueOf(pl.w2(xgcVar.a, xgcVar.b)));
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
        yjc yjcVar = this.w;
        if (yjcVar != null) {
            yjcVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        xgc xgcVar = this.J;
        if (xgcVar != null) {
            xgcVar.b = Math.max(0, (this.E.size() + (this.G ? 1 : 0)) - 1);
            xgc xgcVar2 = this.J;
            if (xgcVar2.a == xgcVar2.b) {
                this.H.remove(xgcVar2);
            }
            this.J = null;
        }
    }

    public final void V() {
        ?? obj = new Object();
        this.J = obj;
        obj.a = this.E.size() + (this.G ? 1 : 0);
        xgc xgcVar = this.J;
        xgcVar.b = -1;
        this.H.add(xgcVar);
    }

    @Override
    public final int b() {
        return this.E.size();
    }

    @Override
    public final int d(int i) {
        rfc G = G(i);
        if (G == null) {
            return 0;
        }
        return G.a;
    }

    @Override
    public void t(defpackage.ue9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ahc.t(ue9, int):void");
    }

    @Override
    public ue9 x(ViewGroup viewGroup, int i) {
        int i2;
        View frameLayout;
        vn4 pj5Var;
        View pj5Var2;
        hsb hsbVar;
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
            i2 = lvb.h5;
        } else {
            i2 = lvb.d6;
        }
        td9 td9Var = this.d;
        hvb hvbVar = this.x;
        Context context = this.e;
        if (i >= 10000) {
            qfc H = rfc.H(i);
            if (H != null) {
                pj5Var = H.d(context, td9Var, this.f, hvbVar);
            } else {
                pj5Var = new View(context);
            }
        } else {
            int i8 = 3;
            int i9 = 8;
            boolean z3 = true;
            switch (i) {
                case -5:
                    frameLayout = new FrameLayout(context);
                    frameLayout.setTag(-33024);
                    pj5Var = frameLayout;
                    break;
                case -4:
                case -1:
                    frameLayout = new yx8(context, (byte) 20);
                    if (i == -4) {
                        frameLayout.setTag(-33024);
                    }
                    pj5Var = frameLayout;
                    break;
                case -3:
                    ?? frameLayout2 = new FrameLayout(context);
                    frameLayout2.a = 0;
                    pj5Var = frameLayout2;
                    break;
                case -2:
                    pj5Var = new yx8(context, (byte) 21);
                    break;
                case 0:
                    if (z2) {
                        pj5Var = new pj5(this.e, lvb.L6, 21, 15, 0, false, false, this.x);
                        break;
                    } else {
                        pj5Var = new pj5(context, hvbVar);
                        break;
                    }
                case 1:
                    pj5Var2 = new pj5(this.e, lvb.G6, 17, 15, false, this.x);
                    pj5Var = pj5Var2;
                    break;
                case 2:
                    pj5Var = new d5c(context, hvbVar);
                    break;
                case 3:
                    dsb dsbVar = new dsb(context, hvbVar);
                    dsbVar.setCompactLayout(this.s);
                    pj5Var = dsbVar;
                    break;
                case 4:
                case 9:
                    hsb hsbVar2 = new hsb(context, hvbVar);
                    if (i == 9) {
                        hsbVar2.setDrawCheckRipple(true);
                        hsbVar = hsbVar2;
                        hsbVar.d(lvb.g6, lvb.O6, lvb.P6, lvb.Q6, lvb.R6);
                        hsbVar.setTypeface(pl.o());
                        hsbVar.setHeight(56);
                    } else {
                        hsbVar = hsbVar2;
                    }
                    pj5Var = hsbVar;
                    break;
                case 5:
                case 6:
                    if (i == 6) {
                        z = true;
                    } else {
                        z = false;
                    }
                    pj5Var = new cv7(this.e, 21, 60, z, this.x);
                    break;
                case 7:
                case 8:
                default:
                    pj5Var = new tsb(context, hvbVar);
                    break;
                case 10:
                    ?? frameLayout3 = new FrameLayout(context);
                    frameLayout3.f = 23;
                    TextView textView = new TextView(context);
                    frameLayout3.b = textView;
                    jwb.X(textView, lvb.G6, null);
                    xq8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    if (ag6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView.setGravity(i3 | 16);
                    boolean z4 = ag6.a0;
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
                    frameLayout3.addView(textView, j0f.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout3.c = textView2;
                    jwb.X(textView2, lvb.I6, null);
                    xq8.w(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    if (ag6.a0) {
                        i5 = 3;
                    } else {
                        i5 = 5;
                    }
                    textView2.setGravity(i5 | 16);
                    textView2.setVisibility(8);
                    if (ag6.a0) {
                        i6 = 3;
                    } else {
                        i6 = 5;
                    }
                    frameLayout3.addView(textView2, j0f.d(-2, -1.0f, i6 | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    frameLayout3.d = radioButton;
                    radioButton.setSize(pl.M(20.0f));
                    jwb.O(radioButton, lvb.g7, lvb.h7, null);
                    if (!ag6.a0) {
                        i8 = 5;
                    }
                    frameLayout3.addView(radioButton, j0f.d(22, 22.0f, i8 | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    frameLayout3.b();
                    frameLayout3.setHorizontalPadding(21);
                    pj5Var = frameLayout3;
                    break;
                case 11:
                case 12:
                    if (i != 12) {
                        i8 = 0;
                    }
                    kic kicVar = new kic(context, 6, i8, false);
                    kicVar.setSelfAsSavedMessages(true);
                    pj5Var = kicVar;
                    break;
                case 13:
                    pj5Var2 = new kic(6, 0, null, this.e, false, true);
                    pj5Var = pj5Var2;
                    break;
                case 14:
                    pj5Var = new eua(context, hvbVar);
                    break;
                case 15:
                    pj5Var = new gua(context, hvbVar);
                    break;
                case 16:
                    if (this.N == null) {
                        z3 = false;
                    }
                    pj5Var = new p79(hvbVar, context, z3);
                    break;
                case 17:
                    pj5Var = new o79(context, hvbVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.F == null) {
                        this.F = new mg0((hvb) null);
                    }
                    ii2Var = new a9b(this.e, this.f, i - 18, this.F, this.h);
                    pj5Var = ii2Var;
                    break;
                case 24:
                    pj5Var = new hk1(context, hvbVar);
                    break;
                case 25:
                    pj5Var = new ik1(context, hvbVar);
                    break;
                case 26:
                    pj5 pj5Var3 = new pj5(this.e, lvb.G6, 23, 20, 0, false, false, this.x);
                    pj5Var3.setTextSize(20.0f);
                    pj5Var = pj5Var3;
                    break;
                case 27:
                    ehb ehbVar = new ehb(context, hvbVar);
                    ehbVar.d(false, false);
                    pj5Var = ehbVar;
                    break;
                case 28:
                    frameLayout = new View(context);
                    frameLayout.setTag(-33024);
                    pj5Var = frameLayout;
                    break;
                case 29:
                    pj5Var = new k51(context, hvbVar);
                    break;
                case 30:
                    pj5Var = new itb(context, hvbVar);
                    break;
                case 31:
                    if (td9Var != null && td9Var.f1()) {
                        q95 q95Var = new q95(28, hvbVar, context);
                        q95Var.setNoBackground(true);
                        pj5Var = q95Var;
                        break;
                    } else {
                        pj5Var = new q95(context, hvbVar);
                        break;
                    }
                case 32:
                    pj5Var = new t19(context, null);
                    break;
                case 33:
                    pj5Var = new mh3(context, true);
                    break;
                case 34:
                    vn4 vn4Var = new vn4(context, hvbVar);
                    vn4Var.setIsSingleCell(true);
                    pj5Var = vn4Var;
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
                        ii2Var2.getCheckBoxRound().b(lvb.V6, lvb.g7, lvb.k7);
                        ii2Var = ii2Var2;
                        pj5Var = ii2Var;
                        break;
                    }
                    i7 = i9;
                    ii2 ii2Var22 = new ii2(this.e, i7, 21, true, this.x);
                    ii2Var22.getCheckBoxRound().b(lvb.V6, lvb.g7, lvb.k7);
                    ii2Var = ii2Var22;
                    pj5Var = ii2Var;
                case 38:
                    pj5Var = new cn2(context, hvbVar);
                    break;
                case 39:
                case 40:
                    pj5Var = new gsb(context);
                    break;
                case 42:
                    pj5Var = new pj5(this.e, lvb.L6, 21, 15, 0, false, true, this.x);
                    break;
                case 43:
                    pj5Var = new bub(0, hvbVar, context);
                    break;
                case 44:
                    pj5Var = new a99(context, false);
                    break;
            }
        }
        if (N(i)) {
            jwb.h(i2, this.P, pj5Var);
        }
        return new ue9(pj5Var);
    }

    @Override
    public void y(ue9 ue9Var) {
        R(ue9Var, this.O);
        P(ue9Var);
    }
}
