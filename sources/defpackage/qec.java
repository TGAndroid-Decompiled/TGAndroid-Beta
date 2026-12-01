package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.RadioButton;
public class qec extends ka {
    public yf0 F;
    public nec J;
    public nec K;
    public int L;
    public boolean M;
    public ohc N;
    public boolean O;
    public final ub9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public ohc w;
    public final atb x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList E = new ArrayList();
    public boolean G = false;
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final fd P = new fd(this, (byte) 5);

    public qec(ub9 ub9Var, Context context, int i, int i2, boolean z, ohc ohcVar, atb atbVar) {
        this.d = ub9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = ohcVar;
        this.x = atbVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i >= 10000) {
            gdc H = hdc.H(i);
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
    public boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
        hdc G = G(zc9Var.b());
        if (i >= 10000) {
            gdc H = hdc.H(i);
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
                nec necVar = (nec) arrayList.get(i);
                this.N.a(Integer.valueOf(i), new ArrayList(this.E.subList(necVar.a, necVar.b + 1)));
                this.M = false;
            }
        }
    }

    public final hdc G(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.E;
            if (i < arrayList.size()) {
                return (hdc) arrayList.get(i);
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
                nec necVar = (nec) arrayList.get(i2);
                if (i >= necVar.a && i <= necVar.b) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public int I(int i) {
        return etb.v0(i, this.x);
    }

    public final boolean J(int i) {
        hdc G = G(i);
        hdc G2 = G(i + 1);
        if (G != null && !G.j && G2 != null && K(G2.a) == K(G.a)) {
            return true;
        }
        return false;
    }

    public final void L() {
        nec necVar = this.K;
        if (necVar != null) {
            necVar.b = Math.max(0, this.E.size() - 1);
        }
    }

    public final int M() {
        ?? obj = new Object();
        this.K = obj;
        obj.a = this.E.size();
        nec necVar = this.K;
        necVar.b = -1;
        ArrayList arrayList = this.I;
        arrayList.add(necVar);
        return arrayList.size() - 1;
    }

    public final boolean N(int i) {
        if (this.r) {
            ub9 ub9Var = this.d;
            if (ub9Var == null || !ub9Var.g1() || !ub9Var.getSectionsDrawBackground()) {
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
        ub9 ub9Var = this.d;
        if (ub9Var != null && ub9Var.e0()) {
            ub9Var.post(new b88((byte) 24, this, z));
        } else {
            Q(z);
        }
    }

    public final void P(zc9 zc9Var) {
        int i;
        View view = zc9Var.a;
        if (view instanceof xsb) {
            ((xsb) view).updateColors();
            Object tag = view.getTag(2131296712);
            int i2 = cub.b;
            if (N(zc9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i2)) {
                if (this.n) {
                    i = etb.h5;
                } else {
                    i = etb.d6;
                }
                view.setBackgroundColor(I(i));
            }
            view.setTag(2131296712, Integer.valueOf(i2));
        }
    }

    public final void Q(boolean z) {
        ub9 ub9Var = this.d;
        if (ub9Var == null || !ub9Var.e0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.E;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.J = null;
            this.H.clear();
            this.I.clear();
            ohc ohcVar = this.w;
            if (ohcVar != null) {
                ohcVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(zc9 zc9Var, boolean z) {
        if (zc9Var != null) {
            View view = zc9Var.a;
            int i = zc9Var.f;
            if (i >= 10000) {
                gdc H = hdc.H(i);
                if (H != null) {
                    H.a(this.d, view, G(zc9Var.b()));
                }
            } else if (i != 16) {
            } else {
                ((o59) view).setReorder(z);
            }
        }
    }

    public final void S() {
        ub9 ub9Var = this.d;
        if (ub9Var != null) {
            ArrayList arrayList = ub9Var.L2;
            if (arrayList == null) {
                ub9Var.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.H;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                nec necVar = (nec) obj;
                ub9Var.L2.add(Long.valueOf(gl.v2(necVar.a, necVar.b)));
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
        ohc ohcVar = this.w;
        if (ohcVar != null) {
            ohcVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        nec necVar = this.J;
        if (necVar != null) {
            necVar.b = Math.max(0, (this.E.size() + (this.G ? 1 : 0)) - 1);
            nec necVar2 = this.J;
            if (necVar2.a == necVar2.b) {
                this.H.remove(necVar2);
            }
            this.J = null;
        }
    }

    public final void V() {
        ?? obj = new Object();
        this.J = obj;
        obj.a = this.E.size() + (this.G ? 1 : 0);
        nec necVar = this.J;
        necVar.b = -1;
        this.H.add(necVar);
    }

    @Override
    public final int b() {
        return this.E.size();
    }

    @Override
    public final int d(int i) {
        hdc G = G(i);
        if (G == null) {
            return 0;
        }
        return G.a;
    }

    @Override
    public void t(defpackage.zc9 r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qec.t(zc9, int):void");
    }

    @Override
    public zc9 x(ViewGroup viewGroup, int i) {
        int i2;
        View frameLayout;
        rm4 li5Var;
        View li5Var2;
        bqb bqbVar;
        boolean z;
        int i3;
        int i4;
        float f;
        float f2;
        int i5;
        int i6;
        vh2 vh2Var;
        int i7;
        boolean z2 = this.n;
        if (z2) {
            i2 = etb.h5;
        } else {
            i2 = etb.d6;
        }
        ub9 ub9Var = this.d;
        atb atbVar = this.x;
        Context context = this.e;
        if (i >= 10000) {
            gdc H = hdc.H(i);
            if (H != null) {
                li5Var = H.d(context, ub9Var, this.f, atbVar);
            } else {
                li5Var = new View(context);
            }
        } else {
            int i8 = 3;
            int i9 = 8;
            boolean z3 = true;
            switch (i) {
                case -5:
                    frameLayout = new FrameLayout(context);
                    frameLayout.setTag(-33024);
                    li5Var = frameLayout;
                    break;
                case -4:
                case -1:
                    frameLayout = new bw8(context, (byte) 20);
                    if (i == -4) {
                        frameLayout.setTag(-33024);
                    }
                    li5Var = frameLayout;
                    break;
                case -3:
                    ?? frameLayout2 = new FrameLayout(context);
                    frameLayout2.a = 0;
                    li5Var = frameLayout2;
                    break;
                case -2:
                    li5Var = new bw8(context, (byte) 21);
                    break;
                case 0:
                    if (z2) {
                        li5Var = new li5(this.e, etb.L6, 21, 15, 0, false, false, this.x);
                        break;
                    } else {
                        li5Var = new li5(context, atbVar);
                        break;
                    }
                case 1:
                    li5Var2 = new li5(this.e, etb.G6, 17, 15, false, this.x);
                    li5Var = li5Var2;
                    break;
                case 2:
                    li5Var = new w2c(context, atbVar);
                    break;
                case 3:
                    xpb xpbVar = new xpb(context, atbVar);
                    xpbVar.setCompactLayout(this.s);
                    li5Var = xpbVar;
                    break;
                case 4:
                case 9:
                    bqb bqbVar2 = new bqb(context, atbVar);
                    if (i == 9) {
                        bqbVar2.setDrawCheckRipple(true);
                        bqbVar = bqbVar2;
                        bqbVar.d(etb.g6, etb.O6, etb.P6, etb.Q6, etb.R6);
                        bqbVar.setTypeface(gl.o());
                        bqbVar.setHeight(56);
                    } else {
                        bqbVar = bqbVar2;
                    }
                    li5Var = bqbVar;
                    break;
                case 5:
                case 6:
                    if (i == 6) {
                        z = true;
                    } else {
                        z = false;
                    }
                    li5Var = new at7(this.e, 21, 60, z, this.x);
                    break;
                case 7:
                case 8:
                default:
                    li5Var = new nqb(context, atbVar);
                    break;
                case 10:
                    ?? frameLayout3 = new FrameLayout(context);
                    frameLayout3.f = 23;
                    TextView textView = new TextView(context);
                    frameLayout3.b = textView;
                    cub.X(textView, etb.G6, null);
                    zo8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    if (ue6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView.setGravity(i3 | 16);
                    boolean z4 = ue6.a0;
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
                    frameLayout3.addView(textView, vxe.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout3.c = textView2;
                    cub.X(textView2, etb.I6, null);
                    zo8.w(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    if (ue6.a0) {
                        i5 = 3;
                    } else {
                        i5 = 5;
                    }
                    textView2.setGravity(i5 | 16);
                    textView2.setVisibility(8);
                    if (ue6.a0) {
                        i6 = 3;
                    } else {
                        i6 = 5;
                    }
                    frameLayout3.addView(textView2, vxe.d(-2, -1.0f, i6 | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    frameLayout3.d = radioButton;
                    radioButton.setSize(gl.M(20.0f));
                    cub.O(radioButton, etb.g7, etb.h7, null);
                    if (!ue6.a0) {
                        i8 = 5;
                    }
                    frameLayout3.addView(radioButton, vxe.d(22, 22.0f, i8 | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    frameLayout3.b();
                    frameLayout3.setHorizontalPadding(21);
                    li5Var = frameLayout3;
                    break;
                case 11:
                case 12:
                    if (i != 12) {
                        i8 = 0;
                    }
                    agc agcVar = new agc(context, 6, i8, false);
                    agcVar.setSelfAsSavedMessages(true);
                    li5Var = agcVar;
                    break;
                case 13:
                    li5Var2 = new agc(6, 0, null, this.e, false, true);
                    li5Var = li5Var2;
                    break;
                case 14:
                    li5Var = new zra(context, atbVar);
                    break;
                case 15:
                    li5Var = new bsa(context, atbVar);
                    break;
                case 16:
                    if (this.N == null) {
                        z3 = false;
                    }
                    li5Var = new o59(atbVar, context, z3);
                    break;
                case 17:
                    li5Var = new n59(context, atbVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.F == null) {
                        this.F = new yf0((atb) null);
                    }
                    vh2Var = new u6b(this.e, this.f, i - 18, this.F, this.h);
                    li5Var = vh2Var;
                    break;
                case 24:
                    li5Var = new uj1(context, atbVar);
                    break;
                case 25:
                    li5Var = new vj1(context, atbVar);
                    break;
                case 26:
                    li5 li5Var3 = new li5(this.e, etb.G6, 23, 20, 0, false, false, this.x);
                    li5Var3.setTextSize(20.0f);
                    li5Var = li5Var3;
                    break;
                case 27:
                    yeb yebVar = new yeb(context, atbVar);
                    yebVar.d(false, false);
                    li5Var = yebVar;
                    break;
                case 28:
                    frameLayout = new View(context);
                    frameLayout.setTag(-33024);
                    li5Var = frameLayout;
                    break;
                case 29:
                    li5Var = new x41(context, atbVar);
                    break;
                case 30:
                    li5Var = new crb(context, atbVar);
                    break;
                case 31:
                    if (ub9Var != null && ub9Var.g1()) {
                        m85 m85Var = new m85(28, atbVar, context);
                        m85Var.setNoBackground(true);
                        li5Var = m85Var;
                        break;
                    } else {
                        li5Var = new m85(context, atbVar);
                        break;
                    }
                case 32:
                    li5Var = new uz8(context, null);
                    break;
                case 33:
                    li5Var = new tg3(context, true);
                    break;
                case 34:
                    rm4 rm4Var = new rm4(context, atbVar);
                    rm4Var.setIsSingleCell(true);
                    li5Var = rm4Var;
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
                        vh2 vh2Var2 = new vh2(this.e, i7, 21, true, this.x);
                        vh2Var2.getCheckBoxRound().b(etb.V6, etb.g7, etb.k7);
                        vh2Var = vh2Var2;
                        li5Var = vh2Var;
                        break;
                    }
                    i7 = i9;
                    vh2 vh2Var22 = new vh2(this.e, i7, 21, true, this.x);
                    vh2Var22.getCheckBoxRound().b(etb.V6, etb.g7, etb.k7);
                    vh2Var = vh2Var22;
                    li5Var = vh2Var;
                case 38:
                    li5Var = new om2(context, atbVar);
                    break;
                case 39:
                case 40:
                    li5Var = new aqb(context);
                    break;
                case 42:
                    li5Var = new li5(this.e, etb.L6, 21, 15, 0, false, true, this.x);
                    break;
                case 43:
                    li5Var = new vrb(0, atbVar, context);
                    break;
                case 44:
                    li5Var = new z69(context, false);
                    break;
            }
        }
        if (N(i)) {
            cub.h(i2, this.P, li5Var);
        }
        return new zc9(li5Var);
    }

    @Override
    public void y(zc9 zc9Var) {
        R(zc9Var, this.O);
        P(zc9Var);
    }
}
