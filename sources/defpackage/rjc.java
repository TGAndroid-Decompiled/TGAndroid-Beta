package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.RadioButton;
public class rjc extends oa {
    public wg0 F;
    public ojc J;
    public ojc K;
    public int L;
    public boolean M;
    public qmc N;
    public boolean O;
    public final dg9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public qmc w;
    public final yxb x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList E = new ArrayList();
    public boolean G = false;
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final zd P = new zd(this, (byte) 5);

    public rjc(dg9 dg9Var, Context context, int i, int i2, boolean z, qmc qmcVar, yxb yxbVar) {
        this.d = dg9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = qmcVar;
        this.x = yxbVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i >= 10000) {
            fic I = gic.I(i);
            if (I == null || !I.g()) {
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
    public boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        gic G = G(eh9Var.b());
        if (i >= 10000) {
            fic I = gic.I(i);
            if (I == null || !I.f()) {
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
                ojc ojcVar = (ojc) arrayList.get(i);
                this.N.a(Integer.valueOf(i), new ArrayList(this.E.subList(ojcVar.a, ojcVar.b + 1)));
                this.M = false;
            }
        }
    }

    public final gic G(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.E;
            if (i < arrayList.size()) {
                return (gic) arrayList.get(i);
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
                ojc ojcVar = (ojc) arrayList.get(i2);
                if (i >= ojcVar.a && i <= ojcVar.b) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public int I(int i) {
        return cyb.u0(i, this.x);
    }

    public final boolean J(int i) {
        gic G = G(i);
        gic G2 = G(i + 1);
        if (G != null && !G.j && G2 != null && K(G2.a) == K(G.a)) {
            return true;
        }
        return false;
    }

    public final void L() {
        ojc ojcVar = this.K;
        if (ojcVar != null) {
            ojcVar.b = Math.max(0, this.E.size() - 1);
        }
    }

    public final int M() {
        ?? obj = new Object();
        this.K = obj;
        obj.a = this.E.size();
        ojc ojcVar = this.K;
        ojcVar.b = -1;
        ArrayList arrayList = this.I;
        arrayList.add(ojcVar);
        return arrayList.size() - 1;
    }

    public final boolean N(int i) {
        if (this.r) {
            dg9 dg9Var = this.d;
            if (dg9Var == null || !dg9Var.g1() || !dg9Var.getSectionsDrawBackground()) {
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
        dg9 dg9Var = this.d;
        if (dg9Var != null && dg9Var.f0()) {
            dg9Var.post(new hc8((byte) 21, this, z));
        } else {
            Q(z);
        }
    }

    public final void P(eh9 eh9Var) {
        int i;
        View view = eh9Var.a;
        if (view instanceof vxb) {
            ((vxb) view).updateColors();
            Object tag = view.getTag(2131296712);
            int i2 = ezb.b;
            if (N(eh9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i2)) {
                if (this.n) {
                    i = cyb.b5;
                } else {
                    i = cyb.X5;
                }
                view.setBackgroundColor(I(i));
            }
            view.setTag(2131296712, Integer.valueOf(i2));
        }
    }

    public final void Q(boolean z) {
        dg9 dg9Var = this.d;
        if (dg9Var == null || !dg9Var.f0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.E;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.J = null;
            this.H.clear();
            this.I.clear();
            qmc qmcVar = this.w;
            if (qmcVar != null) {
                qmcVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(eh9 eh9Var, boolean z) {
        if (eh9Var != null) {
            View view = eh9Var.a;
            int i = eh9Var.f;
            if (i >= 10000) {
                fic I = gic.I(i);
                if (I != null) {
                    I.a(this.d, view, G(eh9Var.b()));
                }
            } else if (i != 16) {
            } else {
                ((y99) view).setReorder(z);
            }
        }
    }

    public final void S() {
        dg9 dg9Var = this.d;
        if (dg9Var != null) {
            ArrayList arrayList = dg9Var.L2;
            if (arrayList == null) {
                dg9Var.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.H;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                ojc ojcVar = (ojc) obj;
                dg9Var.L2.add(Long.valueOf(bm.x2(ojcVar.a, ojcVar.b)));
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
        qmc qmcVar = this.w;
        if (qmcVar != null) {
            qmcVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        ojc ojcVar = this.J;
        if (ojcVar != null) {
            ojcVar.b = Math.max(0, (this.E.size() + (this.G ? 1 : 0)) - 1);
            ojc ojcVar2 = this.J;
            if (ojcVar2.a == ojcVar2.b) {
                this.H.remove(ojcVar2);
            }
            this.J = null;
        }
    }

    public final void V() {
        ?? obj = new Object();
        this.J = obj;
        obj.a = this.E.size() + (this.G ? 1 : 0);
        ojc ojcVar = this.J;
        ojcVar.b = -1;
        this.H.add(ojcVar);
    }

    @Override
    public final int b() {
        return this.E.size();
    }

    @Override
    public final int d(int i) {
        gic G = G(i);
        if (G == null) {
            return 0;
        }
        return G.a;
    }

    @Override
    public void t(defpackage.eh9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rjc.t(eh9, int):void");
    }

    @Override
    public eh9 x(ViewGroup viewGroup, int i) {
        int i2;
        View frameLayout;
        qo4 vl5Var;
        View vl5Var2;
        avb avbVar;
        boolean z;
        int i3;
        int i4;
        float f;
        float f2;
        int i5;
        int i6;
        dj2 dj2Var;
        int i7;
        boolean z2 = this.n;
        if (z2) {
            i2 = cyb.b5;
        } else {
            i2 = cyb.X5;
        }
        dg9 dg9Var = this.d;
        yxb yxbVar = this.x;
        Context context = this.e;
        if (i >= 10000) {
            fic I = gic.I(i);
            if (I != null) {
                vl5Var = I.d(context, dg9Var, this.f, yxbVar);
            } else {
                vl5Var = new View(context);
            }
        } else {
            int i8 = 3;
            int i9 = 8;
            boolean z3 = true;
            switch (i) {
                case -5:
                    frameLayout = new FrameLayout(context);
                    frameLayout.setTag(-33024);
                    vl5Var = frameLayout;
                    break;
                case -4:
                case -1:
                    frameLayout = new j09(context, (byte) 20);
                    if (i == -4) {
                        frameLayout.setTag(-33024);
                    }
                    vl5Var = frameLayout;
                    break;
                case -3:
                    ?? frameLayout2 = new FrameLayout(context);
                    frameLayout2.a = 0;
                    vl5Var = frameLayout2;
                    break;
                case -2:
                    vl5Var = new j09(context, (byte) 21);
                    break;
                case 0:
                    if (z2) {
                        vl5Var = new vl5(this.e, cyb.F6, 21, 15, 0, false, false, this.x);
                        break;
                    } else {
                        vl5Var = new vl5(context, yxbVar);
                        break;
                    }
                case 1:
                    vl5Var2 = new vl5(this.e, cyb.A6, 17, 15, false, this.x);
                    vl5Var = vl5Var2;
                    break;
                case 2:
                    vl5Var = new y7c(context, yxbVar);
                    break;
                case 3:
                    wub wubVar = new wub(context, yxbVar);
                    wubVar.setCompactLayout(this.s);
                    vl5Var = wubVar;
                    break;
                case 4:
                case 9:
                    avb avbVar2 = new avb(context, yxbVar);
                    if (i == 9) {
                        avbVar2.setDrawCheckRipple(true);
                        avbVar = avbVar2;
                        avbVar.d(cyb.a6, cyb.I6, cyb.J6, cyb.K6, cyb.L6);
                        avbVar.setTypeface(bm.o());
                        avbVar.setHeight(56);
                    } else {
                        avbVar = avbVar2;
                    }
                    vl5Var = avbVar;
                    break;
                case 5:
                case 6:
                    if (i == 6) {
                        z = true;
                    } else {
                        z = false;
                    }
                    vl5Var = new cx7(this.e, 21, 60, z, this.x);
                    break;
                case 7:
                case 8:
                default:
                    vl5Var = new mvb(context, yxbVar);
                    break;
                case 10:
                    ?? frameLayout3 = new FrameLayout(context);
                    frameLayout3.f = 23;
                    TextView textView = new TextView(context);
                    frameLayout3.b = textView;
                    ezb.X(textView, cyb.A6, null);
                    ct8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    if (hi6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView.setGravity(i3 | 16);
                    boolean z4 = hi6.a0;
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
                    frameLayout3.addView(textView, h3f.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout3.c = textView2;
                    ezb.X(textView2, cyb.C6, null);
                    ct8.x(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    if (hi6.a0) {
                        i5 = 3;
                    } else {
                        i5 = 5;
                    }
                    textView2.setGravity(i5 | 16);
                    textView2.setVisibility(8);
                    if (hi6.a0) {
                        i6 = 3;
                    } else {
                        i6 = 5;
                    }
                    frameLayout3.addView(textView2, h3f.d(-2, -1.0f, i6 | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    frameLayout3.d = radioButton;
                    radioButton.setSize(bm.M(20.0f));
                    ezb.O(radioButton, cyb.a7, cyb.b7, null);
                    if (!hi6.a0) {
                        i8 = 5;
                    }
                    frameLayout3.addView(radioButton, h3f.d(22, 22.0f, i8 | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    frameLayout3.b();
                    frameLayout3.setHorizontalPadding(21);
                    vl5Var = frameLayout3;
                    break;
                case 11:
                case 12:
                    if (i != 12) {
                        i8 = 0;
                    }
                    alc alcVar = new alc(context, 6, i8, false);
                    alcVar.setSelfAsSavedMessages(true);
                    vl5Var = alcVar;
                    break;
                case 13:
                    vl5Var2 = new alc(6, 0, null, this.e, false, true);
                    vl5Var = vl5Var2;
                    break;
                case 14:
                    vl5Var = new pwa(context, yxbVar);
                    break;
                case 15:
                    vl5Var = new rwa(context, yxbVar);
                    break;
                case 16:
                    if (this.N == null) {
                        z3 = false;
                    }
                    vl5Var = new y99(yxbVar, context, z3);
                    break;
                case 17:
                    vl5Var = new x99(context, yxbVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.F == null) {
                        this.F = new wg0((yxb) null);
                    }
                    dj2Var = new qbb(this.e, this.f, i - 18, this.F, this.h);
                    vl5Var = dj2Var;
                    break;
                case 24:
                    vl5Var = new tk1(context, yxbVar);
                    break;
                case 25:
                    vl5Var = new uk1(context, yxbVar);
                    break;
                case 26:
                    vl5 vl5Var3 = new vl5(this.e, cyb.A6, 23, 20, 0, false, false, this.x);
                    vl5Var3.setTextSize(20.0f);
                    vl5Var = vl5Var3;
                    break;
                case 27:
                    xjb xjbVar = new xjb(context, yxbVar);
                    xjbVar.d(false, false);
                    vl5Var = xjbVar;
                    break;
                case 28:
                    frameLayout = new View(context);
                    frameLayout.setTag(-33024);
                    vl5Var = frameLayout;
                    break;
                case 29:
                    vl5Var = new u51(context, yxbVar);
                    break;
                case 30:
                    vl5Var = new bwb(context, yxbVar);
                    break;
                case 31:
                    if (dg9Var != null && dg9Var.g1()) {
                        ub5 ub5Var = new ub5(28, yxbVar, context);
                        ub5Var.setNoBackground(true);
                        vl5Var = ub5Var;
                        break;
                    } else {
                        vl5Var = new ub5(context, yxbVar);
                        break;
                    }
                case 32:
                    vl5Var = new g49(context, null);
                    break;
                case 33:
                    vl5Var = new ki3(context, true);
                    break;
                case 34:
                    qo4 qo4Var = new qo4(context, yxbVar);
                    qo4Var.setIsSingleCell(true);
                    vl5Var = qo4Var;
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
                        dj2 dj2Var2 = new dj2(this.e, i7, 21, true, this.x);
                        dj2Var2.getCheckBoxRound().b(cyb.P6, cyb.a7, cyb.e7);
                        dj2Var = dj2Var2;
                        vl5Var = dj2Var;
                        break;
                    }
                    i7 = i9;
                    dj2 dj2Var22 = new dj2(this.e, i7, 21, true, this.x);
                    dj2Var22.getCheckBoxRound().b(cyb.P6, cyb.a7, cyb.e7);
                    dj2Var = dj2Var22;
                    vl5Var = dj2Var;
                case 38:
                    vl5Var = new xn2(context, yxbVar);
                    break;
                case 39:
                case 40:
                    vl5Var = new zub(context);
                    break;
                case 42:
                    vl5Var = new vl5(this.e, cyb.F6, 21, 15, 0, false, true, this.x);
                    break;
                case 43:
                    vl5Var = new uwb(0, yxbVar, context);
                    break;
                case 44:
                    vl5Var = new jb9(context, false);
                    break;
            }
        }
        if (N(i)) {
            ezb.h(i2, this.P, vl5Var);
        }
        return new eh9(vl5Var);
    }

    @Override
    public void y(eh9 eh9Var) {
        R(eh9Var, this.O);
        P(eh9Var);
    }
}
