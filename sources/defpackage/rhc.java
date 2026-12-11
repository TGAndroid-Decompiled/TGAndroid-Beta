package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.RadioButton;
public class rhc extends na {
    public wg0 F;
    public ohc J;
    public ohc K;
    public int L;
    public boolean M;
    public qkc N;
    public boolean O;
    public final ye9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public qkc w;
    public final ewb x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList E = new ArrayList();
    public boolean G = false;
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final yd P = new yd(this, (byte) 5);

    public rhc(ye9 ye9Var, Context context, int i, int i2, boolean z, qkc qkcVar, ewb ewbVar) {
        this.d = ye9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = qkcVar;
        this.x = ewbVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i >= 10000) {
            fgc H = ggc.H(i);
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
    public boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        ggc G = G(zf9Var.b());
        if (i >= 10000) {
            fgc H = ggc.H(i);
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
                ohc ohcVar = (ohc) arrayList.get(i);
                this.N.a(Integer.valueOf(i), new ArrayList(this.E.subList(ohcVar.a, ohcVar.b + 1)));
                this.M = false;
            }
        }
    }

    public final ggc G(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.E;
            if (i < arrayList.size()) {
                return (ggc) arrayList.get(i);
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
                ohc ohcVar = (ohc) arrayList.get(i2);
                if (i >= ohcVar.a && i <= ohcVar.b) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public int I(int i) {
        return jwb.w0(i, this.x);
    }

    public final boolean J(int i) {
        ggc G = G(i);
        ggc G2 = G(i + 1);
        if (G != null && !G.j && G2 != null && K(G2.a) == K(G.a)) {
            return true;
        }
        return false;
    }

    public final void L() {
        ohc ohcVar = this.K;
        if (ohcVar != null) {
            ohcVar.b = Math.max(0, this.E.size() - 1);
        }
    }

    public final int M() {
        ?? obj = new Object();
        this.K = obj;
        obj.a = this.E.size();
        ohc ohcVar = this.K;
        ohcVar.b = -1;
        ArrayList arrayList = this.I;
        arrayList.add(ohcVar);
        return arrayList.size() - 1;
    }

    public final boolean N(int i) {
        if (this.r) {
            ye9 ye9Var = this.d;
            if (ye9Var == null || !ye9Var.g1() || !ye9Var.getSectionsDrawBackground()) {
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
        ye9 ye9Var = this.d;
        if (ye9Var != null && ye9Var.e0()) {
            ye9Var.post(new cb8((byte) 21, this, z));
        } else {
            Q(z);
        }
    }

    public final void P(zf9 zf9Var) {
        int i;
        View view = zf9Var.a;
        if (view instanceof bwb) {
            ((bwb) view).updateColors();
            Object tag = view.getTag(2131296712);
            int i2 = hxb.b;
            if (N(zf9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i2)) {
                if (this.n) {
                    i = jwb.h5;
                } else {
                    i = jwb.d6;
                }
                view.setBackgroundColor(I(i));
            }
            view.setTag(2131296712, Integer.valueOf(i2));
        }
    }

    public final void Q(boolean z) {
        ye9 ye9Var = this.d;
        if (ye9Var == null || !ye9Var.e0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.E;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.J = null;
            this.H.clear();
            this.I.clear();
            qkc qkcVar = this.w;
            if (qkcVar != null) {
                qkcVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(zf9 zf9Var, boolean z) {
        if (zf9Var != null) {
            View view = zf9Var.a;
            int i = zf9Var.f;
            if (i >= 10000) {
                fgc H = ggc.H(i);
                if (H != null) {
                    H.a(this.d, view, G(zf9Var.b()));
                }
            } else if (i != 16) {
            } else {
                ((u89) view).setReorder(z);
            }
        }
    }

    public final void S() {
        ye9 ye9Var = this.d;
        if (ye9Var != null) {
            ArrayList arrayList = ye9Var.L2;
            if (arrayList == null) {
                ye9Var.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.H;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                ohc ohcVar = (ohc) obj;
                ye9Var.L2.add(Long.valueOf(am.x2(ohcVar.a, ohcVar.b)));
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
        qkc qkcVar = this.w;
        if (qkcVar != null) {
            qkcVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        ohc ohcVar = this.J;
        if (ohcVar != null) {
            ohcVar.b = Math.max(0, (this.E.size() + (this.G ? 1 : 0)) - 1);
            ohc ohcVar2 = this.J;
            if (ohcVar2.a == ohcVar2.b) {
                this.H.remove(ohcVar2);
            }
            this.J = null;
        }
    }

    public final void V() {
        ?? obj = new Object();
        this.J = obj;
        obj.a = this.E.size() + (this.G ? 1 : 0);
        ohc ohcVar = this.J;
        ohcVar.b = -1;
        this.H.add(ohcVar);
    }

    @Override
    public final int b() {
        return this.E.size();
    }

    @Override
    public final int d(int i) {
        ggc G = G(i);
        if (G == null) {
            return 0;
        }
        return G.a;
    }

    @Override
    public void t(defpackage.zf9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rhc.t(zf9, int):void");
    }

    @Override
    public zf9 x(ViewGroup viewGroup, int i) {
        int i2;
        View frameLayout;
        ao4 yk5Var;
        View yk5Var2;
        ftb ftbVar;
        boolean z;
        int i3;
        int i4;
        float f;
        float f2;
        int i5;
        int i6;
        ri2 ri2Var;
        int i7;
        boolean z2 = this.n;
        if (z2) {
            i2 = jwb.h5;
        } else {
            i2 = jwb.d6;
        }
        ye9 ye9Var = this.d;
        ewb ewbVar = this.x;
        Context context = this.e;
        if (i >= 10000) {
            fgc H = ggc.H(i);
            if (H != null) {
                yk5Var = H.d(context, ye9Var, this.f, ewbVar);
            } else {
                yk5Var = new View(context);
            }
        } else {
            int i8 = 3;
            int i9 = 8;
            boolean z3 = true;
            switch (i) {
                case -5:
                    frameLayout = new FrameLayout(context);
                    frameLayout.setTag(-33024);
                    yk5Var = frameLayout;
                    break;
                case -4:
                case -1:
                    frameLayout = new dz8(context, (byte) 20);
                    if (i == -4) {
                        frameLayout.setTag(-33024);
                    }
                    yk5Var = frameLayout;
                    break;
                case -3:
                    ?? frameLayout2 = new FrameLayout(context);
                    frameLayout2.a = 0;
                    yk5Var = frameLayout2;
                    break;
                case -2:
                    yk5Var = new dz8(context, (byte) 21);
                    break;
                case 0:
                    if (z2) {
                        yk5Var = new yk5(this.e, jwb.L6, 21, 15, 0, false, false, this.x);
                        break;
                    } else {
                        yk5Var = new yk5(context, ewbVar);
                        break;
                    }
                case 1:
                    yk5Var2 = new yk5(this.e, jwb.G6, 17, 15, false, this.x);
                    yk5Var = yk5Var2;
                    break;
                case 2:
                    yk5Var = new y5c(context, ewbVar);
                    break;
                case 3:
                    btb btbVar = new btb(context, ewbVar);
                    btbVar.setCompactLayout(this.s);
                    yk5Var = btbVar;
                    break;
                case 4:
                case 9:
                    ftb ftbVar2 = new ftb(context, ewbVar);
                    if (i == 9) {
                        ftbVar2.setDrawCheckRipple(true);
                        ftbVar = ftbVar2;
                        ftbVar.d(jwb.g6, jwb.O6, jwb.P6, jwb.Q6, jwb.R6);
                        ftbVar.setTypeface(am.o());
                        ftbVar.setHeight(56);
                    } else {
                        ftbVar = ftbVar2;
                    }
                    yk5Var = ftbVar;
                    break;
                case 5:
                case 6:
                    if (i == 6) {
                        z = true;
                    } else {
                        z = false;
                    }
                    yk5Var = new cw7(this.e, 21, 60, z, this.x);
                    break;
                case 7:
                case 8:
                default:
                    yk5Var = new rtb(context, ewbVar);
                    break;
                case 10:
                    ?? frameLayout3 = new FrameLayout(context);
                    frameLayout3.f = 23;
                    TextView textView = new TextView(context);
                    frameLayout3.b = textView;
                    hxb.X(textView, jwb.G6, null);
                    zr8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    if (jh6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView.setGravity(i3 | 16);
                    boolean z4 = jh6.a0;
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
                    frameLayout3.addView(textView, b1f.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout3.c = textView2;
                    hxb.X(textView2, jwb.I6, null);
                    zr8.w(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    if (jh6.a0) {
                        i5 = 3;
                    } else {
                        i5 = 5;
                    }
                    textView2.setGravity(i5 | 16);
                    textView2.setVisibility(8);
                    if (jh6.a0) {
                        i6 = 3;
                    } else {
                        i6 = 5;
                    }
                    frameLayout3.addView(textView2, b1f.d(-2, -1.0f, i6 | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    frameLayout3.d = radioButton;
                    radioButton.setSize(am.M(20.0f));
                    hxb.O(radioButton, jwb.g7, jwb.h7, null);
                    if (!jh6.a0) {
                        i8 = 5;
                    }
                    frameLayout3.addView(radioButton, b1f.d(22, 22.0f, i8 | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    frameLayout3.b();
                    frameLayout3.setHorizontalPadding(21);
                    yk5Var = frameLayout3;
                    break;
                case 11:
                case 12:
                    if (i != 12) {
                        i8 = 0;
                    }
                    ajc ajcVar = new ajc(context, 6, i8, false);
                    ajcVar.setSelfAsSavedMessages(true);
                    yk5Var = ajcVar;
                    break;
                case 13:
                    yk5Var2 = new ajc(6, 0, null, this.e, false, true);
                    yk5Var = yk5Var2;
                    break;
                case 14:
                    yk5Var = new eva(context, ewbVar);
                    break;
                case 15:
                    yk5Var = new gva(context, ewbVar);
                    break;
                case 16:
                    if (this.N == null) {
                        z3 = false;
                    }
                    yk5Var = new u89(ewbVar, context, z3);
                    break;
                case 17:
                    yk5Var = new t89(context, ewbVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.F == null) {
                        this.F = new wg0((ewb) null);
                    }
                    ri2Var = new aab(this.e, this.f, i - 18, this.F, this.h);
                    yk5Var = ri2Var;
                    break;
                case 24:
                    yk5Var = new qk1(context, ewbVar);
                    break;
                case 25:
                    yk5Var = new rk1(context, ewbVar);
                    break;
                case 26:
                    yk5 yk5Var3 = new yk5(this.e, jwb.G6, 23, 20, 0, false, false, this.x);
                    yk5Var3.setTextSize(20.0f);
                    yk5Var = yk5Var3;
                    break;
                case 27:
                    dib dibVar = new dib(context, ewbVar);
                    dibVar.d(false, false);
                    yk5Var = dibVar;
                    break;
                case 28:
                    frameLayout = new View(context);
                    frameLayout.setTag(-33024);
                    yk5Var = frameLayout;
                    break;
                case 29:
                    yk5Var = new u51(context, ewbVar);
                    break;
                case 30:
                    yk5Var = new gub(context, ewbVar);
                    break;
                case 31:
                    if (ye9Var != null && ye9Var.g1()) {
                        ab5 ab5Var = new ab5(28, ewbVar, context);
                        ab5Var.setNoBackground(true);
                        yk5Var = ab5Var;
                        break;
                    } else {
                        yk5Var = new ab5(context, ewbVar);
                        break;
                    }
                case 32:
                    yk5Var = new b39(context, null);
                    break;
                case 33:
                    yk5Var = new xh3(context, true);
                    break;
                case 34:
                    ao4 ao4Var = new ao4(context, ewbVar);
                    ao4Var.setIsSingleCell(true);
                    yk5Var = ao4Var;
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
                        ri2 ri2Var2 = new ri2(this.e, i7, 21, true, this.x);
                        ri2Var2.getCheckBoxRound().b(jwb.V6, jwb.g7, jwb.k7);
                        ri2Var = ri2Var2;
                        yk5Var = ri2Var;
                        break;
                    }
                    i7 = i9;
                    ri2 ri2Var22 = new ri2(this.e, i7, 21, true, this.x);
                    ri2Var22.getCheckBoxRound().b(jwb.V6, jwb.g7, jwb.k7);
                    ri2Var = ri2Var22;
                    yk5Var = ri2Var;
                case 38:
                    yk5Var = new ln2(context, ewbVar);
                    break;
                case 39:
                case 40:
                    yk5Var = new etb(context);
                    break;
                case 42:
                    yk5Var = new yk5(this.e, jwb.L6, 21, 15, 0, false, true, this.x);
                    break;
                case 43:
                    yk5Var = new avb(0, ewbVar, context);
                    break;
                case 44:
                    yk5Var = new fa9(context, false);
                    break;
            }
        }
        if (N(i)) {
            hxb.h(i2, this.P, yk5Var);
        }
        return new zf9(yk5Var);
    }

    @Override
    public void y(zf9 zf9Var) {
        R(zf9Var, this.O);
        P(zf9Var);
    }
}
