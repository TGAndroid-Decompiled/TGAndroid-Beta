package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.RadioButton;
public class kfc extends la {
    public lg0 F;
    public hfc J;
    public hfc K;
    public int L;
    public boolean M;
    public iic N;
    public boolean O;
    public final lc9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public iic w;
    public final rtb x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList E = new ArrayList();
    public boolean G = false;
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final nd P = new nd(this, (byte) 5);

    public kfc(lc9 lc9Var, Context context, int i, int i2, boolean z, iic iicVar, rtb rtbVar) {
        this.d = lc9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = iicVar;
        this.x = rtbVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i >= 10000) {
            aec H = bec.H(i);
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
    public boolean D(od9 od9Var) {
        int i = od9Var.f;
        bec G = G(od9Var.b());
        if (i >= 10000) {
            aec H = bec.H(i);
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
                hfc hfcVar = (hfc) arrayList.get(i);
                this.N.a(Integer.valueOf(i), new ArrayList(this.E.subList(hfcVar.a, hfcVar.b + 1)));
                this.M = false;
            }
        }
    }

    public final bec G(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.E;
            if (i < arrayList.size()) {
                return (bec) arrayList.get(i);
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
                hfc hfcVar = (hfc) arrayList.get(i2);
                if (i >= hfcVar.a && i <= hfcVar.b) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public int I(int i) {
        return wtb.v0(i, this.x);
    }

    public final boolean J(int i) {
        bec G = G(i);
        bec G2 = G(i + 1);
        if (G != null && !G.j && G2 != null && K(G2.a) == K(G.a)) {
            return true;
        }
        return false;
    }

    public final void L() {
        hfc hfcVar = this.K;
        if (hfcVar != null) {
            hfcVar.b = Math.max(0, this.E.size() - 1);
        }
    }

    public final int M() {
        ?? obj = new Object();
        this.K = obj;
        obj.a = this.E.size();
        hfc hfcVar = this.K;
        hfcVar.b = -1;
        ArrayList arrayList = this.I;
        arrayList.add(hfcVar);
        return arrayList.size() - 1;
    }

    public final boolean N(int i) {
        if (this.r) {
            lc9 lc9Var = this.d;
            if (lc9Var == null || !lc9Var.g1() || !lc9Var.getSectionsDrawBackground()) {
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
        lc9 lc9Var = this.d;
        if (lc9Var != null && lc9Var.e0()) {
            lc9Var.post(new q88((byte) 24, this, z));
        } else {
            Q(z);
        }
    }

    public final void P(od9 od9Var) {
        int i;
        View view = od9Var.a;
        if (view instanceof otb) {
            ((otb) view).updateColors();
            Object tag = view.getTag(2131296712);
            int i2 = uub.b;
            if (N(od9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i2)) {
                if (this.n) {
                    i = wtb.h5;
                } else {
                    i = wtb.d6;
                }
                view.setBackgroundColor(I(i));
            }
            view.setTag(2131296712, Integer.valueOf(i2));
        }
    }

    public final void Q(boolean z) {
        lc9 lc9Var = this.d;
        if (lc9Var == null || !lc9Var.e0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.E;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.J = null;
            this.H.clear();
            this.I.clear();
            iic iicVar = this.w;
            if (iicVar != null) {
                iicVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(od9 od9Var, boolean z) {
        if (od9Var != null) {
            View view = od9Var.a;
            int i = od9Var.f;
            if (i >= 10000) {
                aec H = bec.H(i);
                if (H != null) {
                    H.a(this.d, view, G(od9Var.b()));
                }
            } else if (i != 16) {
            } else {
                ((f69) view).setReorder(z);
            }
        }
    }

    public final void S() {
        lc9 lc9Var = this.d;
        if (lc9Var != null) {
            ArrayList arrayList = lc9Var.L2;
            if (arrayList == null) {
                lc9Var.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.H;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                hfc hfcVar = (hfc) obj;
                lc9Var.L2.add(Long.valueOf(ol.v2(hfcVar.a, hfcVar.b)));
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
        iic iicVar = this.w;
        if (iicVar != null) {
            iicVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        hfc hfcVar = this.J;
        if (hfcVar != null) {
            hfcVar.b = Math.max(0, (this.E.size() + (this.G ? 1 : 0)) - 1);
            hfc hfcVar2 = this.J;
            if (hfcVar2.a == hfcVar2.b) {
                this.H.remove(hfcVar2);
            }
            this.J = null;
        }
    }

    public final void V() {
        ?? obj = new Object();
        this.J = obj;
        obj.a = this.E.size() + (this.G ? 1 : 0);
        hfc hfcVar = this.J;
        hfcVar.b = -1;
        this.H.add(hfcVar);
    }

    @Override
    public final int b() {
        return this.E.size();
    }

    @Override
    public final int d(int i) {
        bec G = G(i);
        if (G == null) {
            return 0;
        }
        return G.a;
    }

    @Override
    public void t(defpackage.od9 r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kfc.t(od9, int):void");
    }

    @Override
    public od9 x(ViewGroup viewGroup, int i) {
        int i2;
        View frameLayout;
        kn4 fj5Var;
        View fj5Var2;
        tqb tqbVar;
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
            i2 = wtb.h5;
        } else {
            i2 = wtb.d6;
        }
        lc9 lc9Var = this.d;
        rtb rtbVar = this.x;
        Context context = this.e;
        if (i >= 10000) {
            aec H = bec.H(i);
            if (H != null) {
                fj5Var = H.d(context, lc9Var, this.f, rtbVar);
            } else {
                fj5Var = new View(context);
            }
        } else {
            int i8 = 3;
            int i9 = 8;
            boolean z3 = true;
            switch (i) {
                case -5:
                    frameLayout = new FrameLayout(context);
                    frameLayout.setTag(-33024);
                    fj5Var = frameLayout;
                    break;
                case -4:
                case -1:
                    frameLayout = new rw8(context, (byte) 20);
                    if (i == -4) {
                        frameLayout.setTag(-33024);
                    }
                    fj5Var = frameLayout;
                    break;
                case -3:
                    ?? frameLayout2 = new FrameLayout(context);
                    frameLayout2.a = 0;
                    fj5Var = frameLayout2;
                    break;
                case -2:
                    fj5Var = new rw8(context, (byte) 21);
                    break;
                case 0:
                    if (z2) {
                        fj5Var = new fj5(this.e, wtb.L6, 21, 15, 0, false, false, this.x);
                        break;
                    } else {
                        fj5Var = new fj5(context, rtbVar);
                        break;
                    }
                case 1:
                    fj5Var2 = new fj5(this.e, wtb.G6, 17, 15, false, this.x);
                    fj5Var = fj5Var2;
                    break;
                case 2:
                    fj5Var = new o3c(context, rtbVar);
                    break;
                case 3:
                    pqb pqbVar = new pqb(context, rtbVar);
                    pqbVar.setCompactLayout(this.s);
                    fj5Var = pqbVar;
                    break;
                case 4:
                case 9:
                    tqb tqbVar2 = new tqb(context, rtbVar);
                    if (i == 9) {
                        tqbVar2.setDrawCheckRipple(true);
                        tqbVar = tqbVar2;
                        tqbVar.d(wtb.g6, wtb.O6, wtb.P6, wtb.Q6, wtb.R6);
                        tqbVar.setTypeface(ol.o());
                        tqbVar.setHeight(56);
                    } else {
                        tqbVar = tqbVar2;
                    }
                    fj5Var = tqbVar;
                    break;
                case 5:
                case 6:
                    if (i == 6) {
                        z = true;
                    } else {
                        z = false;
                    }
                    fj5Var = new pt7(this.e, 21, 60, z, this.x);
                    break;
                case 7:
                case 8:
                default:
                    fj5Var = new frb(context, rtbVar);
                    break;
                case 10:
                    ?? frameLayout3 = new FrameLayout(context);
                    frameLayout3.f = 23;
                    TextView textView = new TextView(context);
                    frameLayout3.b = textView;
                    uub.X(textView, wtb.G6, null);
                    np8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    if (of6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView.setGravity(i3 | 16);
                    boolean z4 = of6.a0;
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
                    frameLayout3.addView(textView, sye.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout3.c = textView2;
                    uub.X(textView2, wtb.I6, null);
                    np8.w(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    if (of6.a0) {
                        i5 = 3;
                    } else {
                        i5 = 5;
                    }
                    textView2.setGravity(i5 | 16);
                    textView2.setVisibility(8);
                    if (of6.a0) {
                        i6 = 3;
                    } else {
                        i6 = 5;
                    }
                    frameLayout3.addView(textView2, sye.d(-2, -1.0f, i6 | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    frameLayout3.d = radioButton;
                    radioButton.setSize(ol.M(20.0f));
                    uub.O(radioButton, wtb.g7, wtb.h7, null);
                    if (!of6.a0) {
                        i8 = 5;
                    }
                    frameLayout3.addView(radioButton, sye.d(22, 22.0f, i8 | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    frameLayout3.b();
                    frameLayout3.setHorizontalPadding(21);
                    fj5Var = frameLayout3;
                    break;
                case 11:
                case 12:
                    if (i != 12) {
                        i8 = 0;
                    }
                    ugc ugcVar = new ugc(context, 6, i8, false);
                    ugcVar.setSelfAsSavedMessages(true);
                    fj5Var = ugcVar;
                    break;
                case 13:
                    fj5Var2 = new ugc(6, 0, null, this.e, false, true);
                    fj5Var = fj5Var2;
                    break;
                case 14:
                    fj5Var = new rsa(context, rtbVar);
                    break;
                case 15:
                    fj5Var = new tsa(context, rtbVar);
                    break;
                case 16:
                    if (this.N == null) {
                        z3 = false;
                    }
                    fj5Var = new f69(rtbVar, context, z3);
                    break;
                case 17:
                    fj5Var = new e69(context, rtbVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.F == null) {
                        this.F = new lg0((rtb) null);
                    }
                    ii2Var = new m7b(this.e, this.f, i - 18, this.F, this.h);
                    fj5Var = ii2Var;
                    break;
                case 24:
                    fj5Var = new hk1(context, rtbVar);
                    break;
                case 25:
                    fj5Var = new ik1(context, rtbVar);
                    break;
                case 26:
                    fj5 fj5Var3 = new fj5(this.e, wtb.G6, 23, 20, 0, false, false, this.x);
                    fj5Var3.setTextSize(20.0f);
                    fj5Var = fj5Var3;
                    break;
                case 27:
                    qfb qfbVar = new qfb(context, rtbVar);
                    qfbVar.d(false, false);
                    fj5Var = qfbVar;
                    break;
                case 28:
                    frameLayout = new View(context);
                    frameLayout.setTag(-33024);
                    fj5Var = frameLayout;
                    break;
                case 29:
                    fj5Var = new j51(context, rtbVar);
                    break;
                case 30:
                    fj5Var = new urb(context, rtbVar);
                    break;
                case 31:
                    if (lc9Var != null && lc9Var.g1()) {
                        g95 g95Var = new g95(28, rtbVar, context);
                        g95Var.setNoBackground(true);
                        fj5Var = g95Var;
                        break;
                    } else {
                        fj5Var = new g95(context, rtbVar);
                        break;
                    }
                case 32:
                    fj5Var = new k09(context, null);
                    break;
                case 33:
                    fj5Var = new mh3(context, true);
                    break;
                case 34:
                    kn4 kn4Var = new kn4(context, rtbVar);
                    kn4Var.setIsSingleCell(true);
                    fj5Var = kn4Var;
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
                        ii2Var2.getCheckBoxRound().b(wtb.V6, wtb.g7, wtb.k7);
                        ii2Var = ii2Var2;
                        fj5Var = ii2Var;
                        break;
                    }
                    i7 = i9;
                    ii2 ii2Var22 = new ii2(this.e, i7, 21, true, this.x);
                    ii2Var22.getCheckBoxRound().b(wtb.V6, wtb.g7, wtb.k7);
                    ii2Var = ii2Var22;
                    fj5Var = ii2Var;
                case 38:
                    fj5Var = new cn2(context, rtbVar);
                    break;
                case 39:
                case 40:
                    fj5Var = new sqb(context);
                    break;
                case 42:
                    fj5Var = new fj5(this.e, wtb.L6, 21, 15, 0, false, true, this.x);
                    break;
                case 43:
                    fj5Var = new nsb(0, rtbVar, context);
                    break;
                case 44:
                    fj5Var = new q79(context, false);
                    break;
            }
        }
        if (N(i)) {
            uub.h(i2, this.P, fj5Var);
        }
        return new od9(fj5Var);
    }

    @Override
    public void y(od9 od9Var) {
        R(od9Var, this.O);
        P(od9Var);
    }
}
