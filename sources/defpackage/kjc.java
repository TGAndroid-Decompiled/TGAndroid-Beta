package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.RadioButton;
public class kjc extends oa {
    public wg0 F;
    public hjc J;
    public hjc K;
    public int L;
    public boolean M;
    public jmc N;
    public boolean O;
    public final ag9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public jmc w;
    public final rxb x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList E = new ArrayList();
    public boolean G = false;
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final zd P = new zd(this, (byte) 5);

    public kjc(ag9 ag9Var, Context context, int i, int i2, boolean z, jmc jmcVar, rxb rxbVar) {
        this.d = ag9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = jmcVar;
        this.x = rxbVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i >= 10000) {
            yhc I = zhc.I(i);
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
    public boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
        zhc G = G(bh9Var.b());
        if (i >= 10000) {
            yhc I = zhc.I(i);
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
                hjc hjcVar = (hjc) arrayList.get(i);
                this.N.a(Integer.valueOf(i), new ArrayList(this.E.subList(hjcVar.a, hjcVar.b + 1)));
                this.M = false;
            }
        }
    }

    public final zhc G(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.E;
            if (i < arrayList.size()) {
                return (zhc) arrayList.get(i);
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
                hjc hjcVar = (hjc) arrayList.get(i2);
                if (i >= hjcVar.a && i <= hjcVar.b) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public int I(int i) {
        return vxb.u0(i, this.x);
    }

    public final boolean J(int i) {
        zhc G = G(i);
        zhc G2 = G(i + 1);
        if (G != null && !G.j && G2 != null && K(G2.a) == K(G.a)) {
            return true;
        }
        return false;
    }

    public final void L() {
        hjc hjcVar = this.K;
        if (hjcVar != null) {
            hjcVar.b = Math.max(0, this.E.size() - 1);
        }
    }

    public final int M() {
        ?? obj = new Object();
        this.K = obj;
        obj.a = this.E.size();
        hjc hjcVar = this.K;
        hjcVar.b = -1;
        ArrayList arrayList = this.I;
        arrayList.add(hjcVar);
        return arrayList.size() - 1;
    }

    public final boolean N(int i) {
        if (this.r) {
            ag9 ag9Var = this.d;
            if (ag9Var == null || !ag9Var.g1() || !ag9Var.getSectionsDrawBackground()) {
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
        ag9 ag9Var = this.d;
        if (ag9Var != null && ag9Var.f0()) {
            ag9Var.post(new ec8((byte) 21, this, z));
        } else {
            Q(z);
        }
    }

    public final void P(bh9 bh9Var) {
        int i;
        View view = bh9Var.a;
        if (view instanceof oxb) {
            ((oxb) view).updateColors();
            Object tag = view.getTag(2131296712);
            int i2 = xyb.b;
            if (N(bh9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i2)) {
                if (this.n) {
                    i = vxb.b5;
                } else {
                    i = vxb.X5;
                }
                view.setBackgroundColor(I(i));
            }
            view.setTag(2131296712, Integer.valueOf(i2));
        }
    }

    public final void Q(boolean z) {
        ag9 ag9Var = this.d;
        if (ag9Var == null || !ag9Var.f0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.E;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.J = null;
            this.H.clear();
            this.I.clear();
            jmc jmcVar = this.w;
            if (jmcVar != null) {
                jmcVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(bh9 bh9Var, boolean z) {
        if (bh9Var != null) {
            View view = bh9Var.a;
            int i = bh9Var.f;
            if (i >= 10000) {
                yhc I = zhc.I(i);
                if (I != null) {
                    I.a(this.d, view, G(bh9Var.b()));
                }
            } else if (i != 16) {
            } else {
                ((v99) view).setReorder(z);
            }
        }
    }

    public final void S() {
        ag9 ag9Var = this.d;
        if (ag9Var != null) {
            ArrayList arrayList = ag9Var.L2;
            if (arrayList == null) {
                ag9Var.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.H;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                hjc hjcVar = (hjc) obj;
                ag9Var.L2.add(Long.valueOf(bm.x2(hjcVar.a, hjcVar.b)));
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
        jmc jmcVar = this.w;
        if (jmcVar != null) {
            jmcVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        hjc hjcVar = this.J;
        if (hjcVar != null) {
            hjcVar.b = Math.max(0, (this.E.size() + (this.G ? 1 : 0)) - 1);
            hjc hjcVar2 = this.J;
            if (hjcVar2.a == hjcVar2.b) {
                this.H.remove(hjcVar2);
            }
            this.J = null;
        }
    }

    public final void V() {
        ?? obj = new Object();
        this.J = obj;
        obj.a = this.E.size() + (this.G ? 1 : 0);
        hjc hjcVar = this.J;
        hjcVar.b = -1;
        this.H.add(hjcVar);
    }

    @Override
    public final int b() {
        return this.E.size();
    }

    @Override
    public final int d(int i) {
        zhc G = G(i);
        if (G == null) {
            return 0;
        }
        return G.a;
    }

    @Override
    public void t(defpackage.bh9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kjc.t(bh9, int):void");
    }

    @Override
    public bh9 x(ViewGroup viewGroup, int i) {
        int i2;
        View frameLayout;
        oo4 tl5Var;
        View tl5Var2;
        tub tubVar;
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
            i2 = vxb.b5;
        } else {
            i2 = vxb.X5;
        }
        ag9 ag9Var = this.d;
        rxb rxbVar = this.x;
        Context context = this.e;
        if (i >= 10000) {
            yhc I = zhc.I(i);
            if (I != null) {
                tl5Var = I.d(context, ag9Var, this.f, rxbVar);
            } else {
                tl5Var = new View(context);
            }
        } else {
            int i8 = 3;
            int i9 = 8;
            boolean z3 = true;
            switch (i) {
                case -5:
                    frameLayout = new FrameLayout(context);
                    frameLayout.setTag(-33024);
                    tl5Var = frameLayout;
                    break;
                case -4:
                case -1:
                    frameLayout = new e09(context, (byte) 20);
                    if (i == -4) {
                        frameLayout.setTag(-33024);
                    }
                    tl5Var = frameLayout;
                    break;
                case -3:
                    ?? frameLayout2 = new FrameLayout(context);
                    frameLayout2.a = 0;
                    tl5Var = frameLayout2;
                    break;
                case -2:
                    tl5Var = new e09(context, (byte) 21);
                    break;
                case 0:
                    if (z2) {
                        tl5Var = new tl5(this.e, vxb.F6, 21, 15, 0, false, false, this.x);
                        break;
                    } else {
                        tl5Var = new tl5(context, rxbVar);
                        break;
                    }
                case 1:
                    tl5Var2 = new tl5(this.e, vxb.A6, 17, 15, false, this.x);
                    tl5Var = tl5Var2;
                    break;
                case 2:
                    tl5Var = new r7c(context, rxbVar);
                    break;
                case 3:
                    pub pubVar = new pub(context, rxbVar);
                    pubVar.setCompactLayout(this.s);
                    tl5Var = pubVar;
                    break;
                case 4:
                case 9:
                    tub tubVar2 = new tub(context, rxbVar);
                    if (i == 9) {
                        tubVar2.setDrawCheckRipple(true);
                        tubVar = tubVar2;
                        tubVar.d(vxb.a6, vxb.I6, vxb.J6, vxb.K6, vxb.L6);
                        tubVar.setTypeface(bm.o());
                        tubVar.setHeight(56);
                    } else {
                        tubVar = tubVar2;
                    }
                    tl5Var = tubVar;
                    break;
                case 5:
                case 6:
                    if (i == 6) {
                        z = true;
                    } else {
                        z = false;
                    }
                    tl5Var = new zw7(this.e, 21, 60, z, this.x);
                    break;
                case 7:
                case 8:
                default:
                    tl5Var = new fvb(context, rxbVar);
                    break;
                case 10:
                    ?? frameLayout3 = new FrameLayout(context);
                    frameLayout3.f = 23;
                    TextView textView = new TextView(context);
                    frameLayout3.b = textView;
                    xyb.X(textView, vxb.A6, null);
                    zs8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    if (fi6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView.setGravity(i3 | 16);
                    boolean z4 = fi6.a0;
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
                    frameLayout3.addView(textView, x2f.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout3.c = textView2;
                    xyb.X(textView2, vxb.C6, null);
                    zs8.x(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    if (fi6.a0) {
                        i5 = 3;
                    } else {
                        i5 = 5;
                    }
                    textView2.setGravity(i5 | 16);
                    textView2.setVisibility(8);
                    if (fi6.a0) {
                        i6 = 3;
                    } else {
                        i6 = 5;
                    }
                    frameLayout3.addView(textView2, x2f.d(-2, -1.0f, i6 | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    frameLayout3.d = radioButton;
                    radioButton.setSize(bm.M(20.0f));
                    xyb.O(radioButton, vxb.a7, vxb.b7, null);
                    if (!fi6.a0) {
                        i8 = 5;
                    }
                    frameLayout3.addView(radioButton, x2f.d(22, 22.0f, i8 | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    frameLayout3.b();
                    frameLayout3.setHorizontalPadding(21);
                    tl5Var = frameLayout3;
                    break;
                case 11:
                case 12:
                    if (i != 12) {
                        i8 = 0;
                    }
                    tkc tkcVar = new tkc(context, 6, i8, false);
                    tkcVar.setSelfAsSavedMessages(true);
                    tl5Var = tkcVar;
                    break;
                case 13:
                    tl5Var2 = new tkc(6, 0, null, this.e, false, true);
                    tl5Var = tl5Var2;
                    break;
                case 14:
                    tl5Var = new mwa(context, rxbVar);
                    break;
                case 15:
                    tl5Var = new owa(context, rxbVar);
                    break;
                case 16:
                    if (this.N == null) {
                        z3 = false;
                    }
                    tl5Var = new v99(rxbVar, context, z3);
                    break;
                case 17:
                    tl5Var = new u99(context, rxbVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.F == null) {
                        this.F = new wg0((rxb) null);
                    }
                    dj2Var = new nbb(this.e, this.f, i - 18, this.F, this.h);
                    tl5Var = dj2Var;
                    break;
                case 24:
                    tl5Var = new tk1(context, rxbVar);
                    break;
                case 25:
                    tl5Var = new uk1(context, rxbVar);
                    break;
                case 26:
                    tl5 tl5Var3 = new tl5(this.e, vxb.A6, 23, 20, 0, false, false, this.x);
                    tl5Var3.setTextSize(20.0f);
                    tl5Var = tl5Var3;
                    break;
                case 27:
                    qjb qjbVar = new qjb(context, rxbVar);
                    qjbVar.d(false, false);
                    tl5Var = qjbVar;
                    break;
                case 28:
                    frameLayout = new View(context);
                    frameLayout.setTag(-33024);
                    tl5Var = frameLayout;
                    break;
                case 29:
                    tl5Var = new u51(context, rxbVar);
                    break;
                case 30:
                    tl5Var = new uvb(context, rxbVar);
                    break;
                case 31:
                    if (ag9Var != null && ag9Var.g1()) {
                        sb5 sb5Var = new sb5(28, rxbVar, context);
                        sb5Var.setNoBackground(true);
                        tl5Var = sb5Var;
                        break;
                    } else {
                        tl5Var = new sb5(context, rxbVar);
                        break;
                    }
                case 32:
                    tl5Var = new d49(context, null);
                    break;
                case 33:
                    tl5Var = new ji3(context, true);
                    break;
                case 34:
                    oo4 oo4Var = new oo4(context, rxbVar);
                    oo4Var.setIsSingleCell(true);
                    tl5Var = oo4Var;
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
                        dj2Var2.getCheckBoxRound().b(vxb.P6, vxb.a7, vxb.e7);
                        dj2Var = dj2Var2;
                        tl5Var = dj2Var;
                        break;
                    }
                    i7 = i9;
                    dj2 dj2Var22 = new dj2(this.e, i7, 21, true, this.x);
                    dj2Var22.getCheckBoxRound().b(vxb.P6, vxb.a7, vxb.e7);
                    dj2Var = dj2Var22;
                    tl5Var = dj2Var;
                case 38:
                    tl5Var = new xn2(context, rxbVar);
                    break;
                case 39:
                case 40:
                    tl5Var = new sub(context);
                    break;
                case 42:
                    tl5Var = new tl5(this.e, vxb.F6, 21, 15, 0, false, true, this.x);
                    break;
                case 43:
                    tl5Var = new nwb(0, rxbVar, context);
                    break;
                case 44:
                    tl5Var = new gb9(context, false);
                    break;
            }
        }
        if (N(i)) {
            xyb.h(i2, this.P, tl5Var);
        }
        return new bh9(tl5Var);
    }

    @Override
    public void y(bh9 bh9Var) {
        R(bh9Var, this.O);
        P(bh9Var);
    }
}
