package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.RadioButton;
public class vjc extends oa {
    public wg0 F;
    public sjc J;
    public sjc K;
    public int L;
    public boolean M;
    public vmc N;
    public boolean O;
    public final gg9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public vmc w;
    public final cyb x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList E = new ArrayList();
    public boolean G = false;
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final zd P = new zd(this, (byte) 5);

    public vjc(gg9 gg9Var, Context context, int i, int i2, boolean z, vmc vmcVar, cyb cybVar) {
        this.d = gg9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = vmcVar;
        this.x = cybVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i >= 10000) {
            jic I = kic.I(i);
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
    public boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        kic G = G(hh9Var.b());
        if (i >= 10000) {
            jic I = kic.I(i);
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
                sjc sjcVar = (sjc) arrayList.get(i);
                this.N.a(Integer.valueOf(i), new ArrayList(this.E.subList(sjcVar.a, sjcVar.b + 1)));
                this.M = false;
            }
        }
    }

    public final kic G(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.E;
            if (i < arrayList.size()) {
                return (kic) arrayList.get(i);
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
                sjc sjcVar = (sjc) arrayList.get(i2);
                if (i >= sjcVar.a && i <= sjcVar.b) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public int I(int i) {
        return gyb.u0(i, this.x);
    }

    public final boolean J(int i) {
        kic G = G(i);
        kic G2 = G(i + 1);
        if (G != null && !G.j && G2 != null && K(G2.a) == K(G.a)) {
            return true;
        }
        return false;
    }

    public final void L() {
        sjc sjcVar = this.K;
        if (sjcVar != null) {
            sjcVar.b = Math.max(0, this.E.size() - 1);
        }
    }

    public final int M() {
        ?? obj = new Object();
        this.K = obj;
        obj.a = this.E.size();
        sjc sjcVar = this.K;
        sjcVar.b = -1;
        ArrayList arrayList = this.I;
        arrayList.add(sjcVar);
        return arrayList.size() - 1;
    }

    public final boolean N(int i) {
        if (this.r) {
            gg9 gg9Var = this.d;
            if (gg9Var == null || !gg9Var.g1() || !gg9Var.getSectionsDrawBackground()) {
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
        gg9 gg9Var = this.d;
        if (gg9Var != null && gg9Var.f0()) {
            gg9Var.post(new kc8((byte) 21, this, z));
        } else {
            Q(z);
        }
    }

    public final void P(hh9 hh9Var) {
        int i;
        View view = hh9Var.a;
        if (view instanceof zxb) {
            ((zxb) view).updateColors();
            Object tag = view.getTag(2131296712);
            int i2 = izb.b;
            if (N(hh9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i2)) {
                if (this.n) {
                    i = gyb.b5;
                } else {
                    i = gyb.X5;
                }
                view.setBackgroundColor(I(i));
            }
            view.setTag(2131296712, Integer.valueOf(i2));
        }
    }

    public final void Q(boolean z) {
        gg9 gg9Var = this.d;
        if (gg9Var == null || !gg9Var.f0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.E;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.J = null;
            this.H.clear();
            this.I.clear();
            vmc vmcVar = this.w;
            if (vmcVar != null) {
                vmcVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(hh9 hh9Var, boolean z) {
        if (hh9Var != null) {
            View view = hh9Var.a;
            int i = hh9Var.f;
            if (i >= 10000) {
                jic I = kic.I(i);
                if (I != null) {
                    I.a(this.d, view, G(hh9Var.b()));
                }
            } else if (i != 16) {
            } else {
                ((ba9) view).setReorder(z);
            }
        }
    }

    public final void S() {
        gg9 gg9Var = this.d;
        if (gg9Var != null) {
            ArrayList arrayList = gg9Var.L2;
            if (arrayList == null) {
                gg9Var.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.H;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                sjc sjcVar = (sjc) obj;
                gg9Var.L2.add(Long.valueOf(bm.x2(sjcVar.a, sjcVar.b)));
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
        vmc vmcVar = this.w;
        if (vmcVar != null) {
            vmcVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        sjc sjcVar = this.J;
        if (sjcVar != null) {
            sjcVar.b = Math.max(0, (this.E.size() + (this.G ? 1 : 0)) - 1);
            sjc sjcVar2 = this.J;
            if (sjcVar2.a == sjcVar2.b) {
                this.H.remove(sjcVar2);
            }
            this.J = null;
        }
    }

    public final void V() {
        ?? obj = new Object();
        this.J = obj;
        obj.a = this.E.size() + (this.G ? 1 : 0);
        sjc sjcVar = this.J;
        sjcVar.b = -1;
        this.H.add(sjcVar);
    }

    @Override
    public final int b() {
        return this.E.size();
    }

    @Override
    public final int d(int i) {
        kic G = G(i);
        if (G == null) {
            return 0;
        }
        return G.a;
    }

    @Override
    public void t(defpackage.hh9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vjc.t(hh9, int):void");
    }

    @Override
    public hh9 x(ViewGroup viewGroup, int i) {
        int i2;
        View frameLayout;
        ro4 yl5Var;
        View yl5Var2;
        evb evbVar;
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
            i2 = gyb.b5;
        } else {
            i2 = gyb.X5;
        }
        gg9 gg9Var = this.d;
        cyb cybVar = this.x;
        Context context = this.e;
        if (i >= 10000) {
            jic I = kic.I(i);
            if (I != null) {
                yl5Var = I.d(context, gg9Var, this.f, cybVar);
            } else {
                yl5Var = new View(context);
            }
        } else {
            int i8 = 3;
            int i9 = 8;
            boolean z3 = true;
            switch (i) {
                case -5:
                    frameLayout = new FrameLayout(context);
                    frameLayout.setTag(-33024);
                    yl5Var = frameLayout;
                    break;
                case -4:
                case -1:
                    frameLayout = new m09(context, (byte) 20);
                    if (i == -4) {
                        frameLayout.setTag(-33024);
                    }
                    yl5Var = frameLayout;
                    break;
                case -3:
                    ?? frameLayout2 = new FrameLayout(context);
                    frameLayout2.a = 0;
                    yl5Var = frameLayout2;
                    break;
                case -2:
                    yl5Var = new m09(context, (byte) 21);
                    break;
                case 0:
                    if (z2) {
                        yl5Var = new yl5(this.e, gyb.F6, 21, 15, 0, false, false, this.x);
                        break;
                    } else {
                        yl5Var = new yl5(context, cybVar);
                        break;
                    }
                case 1:
                    yl5Var2 = new yl5(this.e, gyb.A6, 17, 15, false, this.x);
                    yl5Var = yl5Var2;
                    break;
                case 2:
                    yl5Var = new c8c(context, cybVar);
                    break;
                case 3:
                    avb avbVar = new avb(context, cybVar);
                    avbVar.setCompactLayout(this.s);
                    yl5Var = avbVar;
                    break;
                case 4:
                case 9:
                    evb evbVar2 = new evb(context, cybVar);
                    if (i == 9) {
                        evbVar2.setDrawCheckRipple(true);
                        evbVar = evbVar2;
                        evbVar.d(gyb.a6, gyb.I6, gyb.J6, gyb.K6, gyb.L6);
                        evbVar.setTypeface(bm.o());
                        evbVar.setHeight(56);
                    } else {
                        evbVar = evbVar2;
                    }
                    yl5Var = evbVar;
                    break;
                case 5:
                case 6:
                    if (i == 6) {
                        z = true;
                    } else {
                        z = false;
                    }
                    yl5Var = new fx7(this.e, 21, 60, z, this.x);
                    break;
                case 7:
                case 8:
                default:
                    yl5Var = new qvb(context, cybVar);
                    break;
                case 10:
                    ?? frameLayout3 = new FrameLayout(context);
                    frameLayout3.f = 23;
                    TextView textView = new TextView(context);
                    frameLayout3.b = textView;
                    izb.X(textView, gyb.A6, null);
                    ft8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    if (ki6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView.setGravity(i3 | 16);
                    boolean z4 = ki6.a0;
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
                    frameLayout3.addView(textView, l3f.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout3.c = textView2;
                    izb.X(textView2, gyb.C6, null);
                    ft8.x(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    if (ki6.a0) {
                        i5 = 3;
                    } else {
                        i5 = 5;
                    }
                    textView2.setGravity(i5 | 16);
                    textView2.setVisibility(8);
                    if (ki6.a0) {
                        i6 = 3;
                    } else {
                        i6 = 5;
                    }
                    frameLayout3.addView(textView2, l3f.d(-2, -1.0f, i6 | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    frameLayout3.d = radioButton;
                    radioButton.setSize(bm.M(20.0f));
                    izb.O(radioButton, gyb.a7, gyb.b7, null);
                    if (!ki6.a0) {
                        i8 = 5;
                    }
                    frameLayout3.addView(radioButton, l3f.d(22, 22.0f, i8 | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    frameLayout3.b();
                    frameLayout3.setHorizontalPadding(21);
                    yl5Var = frameLayout3;
                    break;
                case 11:
                case 12:
                    if (i != 12) {
                        i8 = 0;
                    }
                    elc elcVar = new elc(context, 6, i8, false);
                    elcVar.setSelfAsSavedMessages(true);
                    yl5Var = elcVar;
                    break;
                case 13:
                    yl5Var2 = new elc(6, 0, null, this.e, false, true);
                    yl5Var = yl5Var2;
                    break;
                case 14:
                    yl5Var = new swa(context, cybVar);
                    break;
                case 15:
                    yl5Var = new uwa(context, cybVar);
                    break;
                case 16:
                    if (this.N == null) {
                        z3 = false;
                    }
                    yl5Var = new ba9(cybVar, context, z3);
                    break;
                case 17:
                    yl5Var = new aa9(context, cybVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.F == null) {
                        this.F = new wg0((cyb) null);
                    }
                    dj2Var = new tbb(this.e, this.f, i - 18, this.F, this.h);
                    yl5Var = dj2Var;
                    break;
                case 24:
                    yl5Var = new tk1(context, cybVar);
                    break;
                case 25:
                    yl5Var = new uk1(context, cybVar);
                    break;
                case 26:
                    yl5 yl5Var3 = new yl5(this.e, gyb.A6, 23, 20, 0, false, false, this.x);
                    yl5Var3.setTextSize(20.0f);
                    yl5Var = yl5Var3;
                    break;
                case 27:
                    ckb ckbVar = new ckb(context, cybVar);
                    ckbVar.d(false, false);
                    yl5Var = ckbVar;
                    break;
                case 28:
                    frameLayout = new View(context);
                    frameLayout.setTag(-33024);
                    yl5Var = frameLayout;
                    break;
                case 29:
                    yl5Var = new u51(context, cybVar);
                    break;
                case 30:
                    yl5Var = new fwb(context, cybVar);
                    break;
                case 31:
                    if (gg9Var != null && gg9Var.g1()) {
                        yb5 yb5Var = new yb5(28, cybVar, context);
                        yb5Var.setNoBackground(true);
                        yl5Var = yb5Var;
                        break;
                    } else {
                        yl5Var = new yb5(context, cybVar);
                        break;
                    }
                case 32:
                    yl5Var = new k49(context, null);
                    break;
                case 33:
                    yl5Var = new ki3(context, true);
                    break;
                case 34:
                    ro4 ro4Var = new ro4(context, cybVar);
                    ro4Var.setIsSingleCell(true);
                    yl5Var = ro4Var;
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
                        dj2Var2.getCheckBoxRound().b(gyb.P6, gyb.a7, gyb.e7);
                        dj2Var = dj2Var2;
                        yl5Var = dj2Var;
                        break;
                    }
                    i7 = i9;
                    dj2 dj2Var22 = new dj2(this.e, i7, 21, true, this.x);
                    dj2Var22.getCheckBoxRound().b(gyb.P6, gyb.a7, gyb.e7);
                    dj2Var = dj2Var22;
                    yl5Var = dj2Var;
                case 38:
                    yl5Var = new xn2(context, cybVar);
                    break;
                case 39:
                case 40:
                    yl5Var = new dvb(context);
                    break;
                case 42:
                    yl5Var = new yl5(this.e, gyb.F6, 21, 15, 0, false, true, this.x);
                    break;
                case 43:
                    yl5Var = new ywb(0, cybVar, context);
                    break;
                case 44:
                    yl5Var = new mb9(context, false);
                    break;
            }
        }
        if (N(i)) {
            izb.h(i2, this.P, yl5Var);
        }
        return new hh9(yl5Var);
    }

    @Override
    public void y(hh9 hh9Var) {
        R(hh9Var, this.O);
        P(hh9Var);
    }
}
