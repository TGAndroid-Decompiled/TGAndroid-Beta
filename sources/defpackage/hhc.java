package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.RadioButton;
public class hhc extends na {
    public rg0 F;
    public ehc J;
    public ehc K;
    public int L;
    public boolean M;
    public fkc N;
    public boolean O;
    public final ce9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public fkc w;
    public final nvb x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList E = new ArrayList();
    public boolean G = false;
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final ud P = new ud(this, (byte) 5);

    public hhc(ce9 ce9Var, Context context, int i, int i2, boolean z, fkc fkcVar, nvb nvbVar) {
        this.d = ce9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = fkcVar;
        this.x = nvbVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i >= 10000) {
            xfc H = yfc.H(i);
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
    public boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        yfc G = G(ef9Var.b());
        if (i >= 10000) {
            xfc H = yfc.H(i);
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
                ehc ehcVar = (ehc) arrayList.get(i);
                this.N.a(Integer.valueOf(i), new ArrayList(this.E.subList(ehcVar.a, ehcVar.b + 1)));
                this.M = false;
            }
        }
    }

    public final yfc G(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.E;
            if (i < arrayList.size()) {
                return (yfc) arrayList.get(i);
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
                ehc ehcVar = (ehc) arrayList.get(i2);
                if (i >= ehcVar.a && i <= ehcVar.b) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public int I(int i) {
        return svb.w0(i, this.x);
    }

    public final boolean J(int i) {
        yfc G = G(i);
        yfc G2 = G(i + 1);
        if (G != null && !G.j && G2 != null && K(G2.a) == K(G.a)) {
            return true;
        }
        return false;
    }

    public final void L() {
        ehc ehcVar = this.K;
        if (ehcVar != null) {
            ehcVar.b = Math.max(0, this.E.size() - 1);
        }
    }

    public final int M() {
        ?? obj = new Object();
        this.K = obj;
        obj.a = this.E.size();
        ehc ehcVar = this.K;
        ehcVar.b = -1;
        ArrayList arrayList = this.I;
        arrayList.add(ehcVar);
        return arrayList.size() - 1;
    }

    public final boolean N(int i) {
        if (this.r) {
            ce9 ce9Var = this.d;
            if (ce9Var == null || !ce9Var.g1() || !ce9Var.getSectionsDrawBackground()) {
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
        ce9 ce9Var = this.d;
        if (ce9Var != null && ce9Var.e0()) {
            ce9Var.post(new ga8((byte) 21, this, z));
        } else {
            Q(z);
        }
    }

    public final void P(ef9 ef9Var) {
        int i;
        View view = ef9Var.a;
        if (view instanceof kvb) {
            ((kvb) view).updateColors();
            Object tag = view.getTag(2131296712);
            int i2 = qwb.b;
            if (N(ef9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i2)) {
                if (this.n) {
                    i = svb.h5;
                } else {
                    i = svb.d6;
                }
                view.setBackgroundColor(I(i));
            }
            view.setTag(2131296712, Integer.valueOf(i2));
        }
    }

    public final void Q(boolean z) {
        ce9 ce9Var = this.d;
        if (ce9Var == null || !ce9Var.e0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.E;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.J = null;
            this.H.clear();
            this.I.clear();
            fkc fkcVar = this.w;
            if (fkcVar != null) {
                fkcVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(ef9 ef9Var, boolean z) {
        if (ef9Var != null) {
            View view = ef9Var.a;
            int i = ef9Var.f;
            if (i >= 10000) {
                xfc H = yfc.H(i);
                if (H != null) {
                    H.a(this.d, view, G(ef9Var.b()));
                }
            } else if (i != 16) {
            } else {
                ((y79) view).setReorder(z);
            }
        }
    }

    public final void S() {
        ce9 ce9Var = this.d;
        if (ce9Var != null) {
            ArrayList arrayList = ce9Var.L2;
            if (arrayList == null) {
                ce9Var.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.H;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                ehc ehcVar = (ehc) obj;
                ce9Var.L2.add(Long.valueOf(ul.w2(ehcVar.a, ehcVar.b)));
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
        fkc fkcVar = this.w;
        if (fkcVar != null) {
            fkcVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        ehc ehcVar = this.J;
        if (ehcVar != null) {
            ehcVar.b = Math.max(0, (this.E.size() + (this.G ? 1 : 0)) - 1);
            ehc ehcVar2 = this.J;
            if (ehcVar2.a == ehcVar2.b) {
                this.H.remove(ehcVar2);
            }
            this.J = null;
        }
    }

    public final void V() {
        ?? obj = new Object();
        this.J = obj;
        obj.a = this.E.size() + (this.G ? 1 : 0);
        ehc ehcVar = this.J;
        ehcVar.b = -1;
        this.H.add(ehcVar);
    }

    @Override
    public final int b() {
        return this.E.size();
    }

    @Override
    public final int d(int i) {
        yfc G = G(i);
        if (G == null) {
            return 0;
        }
        return G.a;
    }

    @Override
    public void t(defpackage.ef9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hhc.t(ef9, int):void");
    }

    @Override
    public ef9 x(ViewGroup viewGroup, int i) {
        int i2;
        View frameLayout;
        wn4 vj5Var;
        View vj5Var2;
        osb osbVar;
        boolean z;
        int i3;
        int i4;
        float f;
        float f2;
        int i5;
        int i6;
        ni2 ni2Var;
        int i7;
        boolean z2 = this.n;
        if (z2) {
            i2 = svb.h5;
        } else {
            i2 = svb.d6;
        }
        ce9 ce9Var = this.d;
        nvb nvbVar = this.x;
        Context context = this.e;
        if (i >= 10000) {
            xfc H = yfc.H(i);
            if (H != null) {
                vj5Var = H.d(context, ce9Var, this.f, nvbVar);
            } else {
                vj5Var = new View(context);
            }
        } else {
            int i8 = 3;
            int i9 = 8;
            boolean z3 = true;
            switch (i) {
                case -5:
                    frameLayout = new FrameLayout(context);
                    frameLayout.setTag(-33024);
                    vj5Var = frameLayout;
                    break;
                case -4:
                case -1:
                    frameLayout = new gy8(context, (byte) 20);
                    if (i == -4) {
                        frameLayout.setTag(-33024);
                    }
                    vj5Var = frameLayout;
                    break;
                case -3:
                    ?? frameLayout2 = new FrameLayout(context);
                    frameLayout2.a = 0;
                    vj5Var = frameLayout2;
                    break;
                case -2:
                    vj5Var = new gy8(context, (byte) 21);
                    break;
                case 0:
                    if (z2) {
                        vj5Var = new vj5(this.e, svb.L6, 21, 15, 0, false, false, this.x);
                        break;
                    } else {
                        vj5Var = new vj5(context, nvbVar);
                        break;
                    }
                case 1:
                    vj5Var2 = new vj5(this.e, svb.G6, 17, 15, false, this.x);
                    vj5Var = vj5Var2;
                    break;
                case 2:
                    vj5Var = new k5c(context, nvbVar);
                    break;
                case 3:
                    ksb ksbVar = new ksb(context, nvbVar);
                    ksbVar.setCompactLayout(this.s);
                    vj5Var = ksbVar;
                    break;
                case 4:
                case 9:
                    osb osbVar2 = new osb(context, nvbVar);
                    if (i == 9) {
                        osbVar2.setDrawCheckRipple(true);
                        osbVar = osbVar2;
                        osbVar.d(svb.g6, svb.O6, svb.P6, svb.Q6, svb.R6);
                        osbVar.setTypeface(ul.o());
                        osbVar.setHeight(56);
                    } else {
                        osbVar = osbVar2;
                    }
                    vj5Var = osbVar;
                    break;
                case 5:
                case 6:
                    if (i == 6) {
                        z = true;
                    } else {
                        z = false;
                    }
                    vj5Var = new jv7(this.e, 21, 60, z, this.x);
                    break;
                case 7:
                case 8:
                default:
                    vj5Var = new atb(context, nvbVar);
                    break;
                case 10:
                    ?? frameLayout3 = new FrameLayout(context);
                    frameLayout3.f = 23;
                    TextView textView = new TextView(context);
                    frameLayout3.b = textView;
                    qwb.X(textView, svb.G6, null);
                    er8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    if (fg6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView.setGravity(i3 | 16);
                    boolean z4 = fg6.a0;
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
                    frameLayout3.addView(textView, n0f.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout3.c = textView2;
                    qwb.X(textView2, svb.I6, null);
                    er8.w(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    if (fg6.a0) {
                        i5 = 3;
                    } else {
                        i5 = 5;
                    }
                    textView2.setGravity(i5 | 16);
                    textView2.setVisibility(8);
                    if (fg6.a0) {
                        i6 = 3;
                    } else {
                        i6 = 5;
                    }
                    frameLayout3.addView(textView2, n0f.d(-2, -1.0f, i6 | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    frameLayout3.d = radioButton;
                    radioButton.setSize(ul.M(20.0f));
                    qwb.O(radioButton, svb.g7, svb.h7, null);
                    if (!fg6.a0) {
                        i8 = 5;
                    }
                    frameLayout3.addView(radioButton, n0f.d(22, 22.0f, i8 | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    frameLayout3.b();
                    frameLayout3.setHorizontalPadding(21);
                    vj5Var = frameLayout3;
                    break;
                case 11:
                case 12:
                    if (i != 12) {
                        i8 = 0;
                    }
                    ric ricVar = new ric(context, 6, i8, false);
                    ricVar.setSelfAsSavedMessages(true);
                    vj5Var = ricVar;
                    break;
                case 13:
                    vj5Var2 = new ric(6, 0, null, this.e, false, true);
                    vj5Var = vj5Var2;
                    break;
                case 14:
                    vj5Var = new nua(context, nvbVar);
                    break;
                case 15:
                    vj5Var = new pua(context, nvbVar);
                    break;
                case 16:
                    if (this.N == null) {
                        z3 = false;
                    }
                    vj5Var = new y79(nvbVar, context, z3);
                    break;
                case 17:
                    vj5Var = new x79(context, nvbVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.F == null) {
                        this.F = new rg0((nvb) null);
                    }
                    ni2Var = new j9b(this.e, this.f, i - 18, this.F, this.h);
                    vj5Var = ni2Var;
                    break;
                case 24:
                    vj5Var = new nk1(context, nvbVar);
                    break;
                case 25:
                    vj5Var = new ok1(context, nvbVar);
                    break;
                case 26:
                    vj5 vj5Var3 = new vj5(this.e, svb.G6, 23, 20, 0, false, false, this.x);
                    vj5Var3.setTextSize(20.0f);
                    vj5Var = vj5Var3;
                    break;
                case 27:
                    nhb nhbVar = new nhb(context, nvbVar);
                    nhbVar.d(false, false);
                    vj5Var = nhbVar;
                    break;
                case 28:
                    frameLayout = new View(context);
                    frameLayout.setTag(-33024);
                    vj5Var = frameLayout;
                    break;
                case 29:
                    vj5Var = new p51(context, nvbVar);
                    break;
                case 30:
                    vj5Var = new ptb(context, nvbVar);
                    break;
                case 31:
                    if (ce9Var != null && ce9Var.g1()) {
                        w95 w95Var = new w95(28, nvbVar, context);
                        w95Var.setNoBackground(true);
                        vj5Var = w95Var;
                        break;
                    } else {
                        vj5Var = new w95(context, nvbVar);
                        break;
                    }
                case 32:
                    vj5Var = new c29(context, null);
                    break;
                case 33:
                    vj5Var = new sh3(context, true);
                    break;
                case 34:
                    wn4 wn4Var = new wn4(context, nvbVar);
                    wn4Var.setIsSingleCell(true);
                    vj5Var = wn4Var;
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
                        ni2 ni2Var2 = new ni2(this.e, i7, 21, true, this.x);
                        ni2Var2.getCheckBoxRound().b(svb.V6, svb.g7, svb.k7);
                        ni2Var = ni2Var2;
                        vj5Var = ni2Var;
                        break;
                    }
                    i7 = i9;
                    ni2 ni2Var22 = new ni2(this.e, i7, 21, true, this.x);
                    ni2Var22.getCheckBoxRound().b(svb.V6, svb.g7, svb.k7);
                    ni2Var = ni2Var22;
                    vj5Var = ni2Var;
                case 38:
                    vj5Var = new gn2(context, nvbVar);
                    break;
                case 39:
                case 40:
                    vj5Var = new nsb(context);
                    break;
                case 42:
                    vj5Var = new vj5(this.e, svb.L6, 21, 15, 0, false, true, this.x);
                    break;
                case 43:
                    vj5Var = new iub(0, nvbVar, context);
                    break;
                case 44:
                    vj5Var = new j99(context, false);
                    break;
            }
        }
        if (N(i)) {
            qwb.h(i2, this.P, vj5Var);
        }
        return new ef9(vj5Var);
    }

    @Override
    public void y(ef9 ef9Var) {
        R(ef9Var, this.O);
        P(ef9Var);
    }
}
