package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.RadioButton;
public class ncc extends la {
    public og0 F;
    public kcc J;
    public kcc K;
    public int L;
    public boolean M;
    public kfc N;
    public boolean O;
    public final u99 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public kfc w;
    public final wqb x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList E = new ArrayList();
    public boolean G = false;
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final ge P = new ge(this, (byte) 5);

    public ncc(u99 u99Var, Context context, int i, int i2, boolean z, kfc kfcVar, wqb wqbVar) {
        this.d = u99Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = kfcVar;
        this.x = wqbVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i >= 10000) {
            dbc G = ebc.G(i);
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
    public boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        ebc G = G(xa9Var.b());
        if (i >= 10000) {
            dbc G2 = ebc.G(i);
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
                kcc kccVar = (kcc) arrayList.get(i);
                this.N.a(Integer.valueOf(i), new ArrayList(this.E.subList(kccVar.a, kccVar.b + 1)));
                this.M = false;
            }
        }
    }

    public final ebc G(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.E;
            if (i < arrayList.size()) {
                return (ebc) arrayList.get(i);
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
                kcc kccVar = (kcc) arrayList.get(i2);
                if (i >= kccVar.a && i <= kccVar.b) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public int I(int i) {
        return brb.v0(i, this.x);
    }

    public final boolean J(int i) {
        ebc G = G(i);
        ebc G2 = G(i + 1);
        if (G != null && !G.j && G2 != null && K(G2.a) == K(G.a)) {
            return true;
        }
        return false;
    }

    public final void L() {
        kcc kccVar = this.K;
        if (kccVar != null) {
            kccVar.b = Math.max(0, this.E.size() - 1);
        }
    }

    public final int M() {
        ?? obj = new Object();
        this.K = obj;
        obj.a = this.E.size();
        kcc kccVar = this.K;
        kccVar.b = -1;
        ArrayList arrayList = this.I;
        arrayList.add(kccVar);
        return arrayList.size() - 1;
    }

    public final boolean N(int i) {
        if (this.r) {
            u99 u99Var = this.d;
            if (u99Var == null || !u99Var.e1() || !u99Var.getSectionsDrawBackground()) {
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
        u99 u99Var = this.d;
        if (u99Var != null && u99Var.e0()) {
            u99Var.post(new z58((byte) 24, this, z));
        } else {
            Q(z);
        }
    }

    public final void P(xa9 xa9Var) {
        int i;
        View view = xa9Var.a;
        if (view instanceof tqb) {
            ((tqb) view).updateColors();
            Object tag = view.getTag(2131296712);
            int i2 = asb.b;
            if (N(xa9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i2)) {
                if (this.n) {
                    i = brb.h5;
                } else {
                    i = brb.d6;
                }
                view.setBackgroundColor(I(i));
            }
            view.setTag(2131296712, Integer.valueOf(i2));
        }
    }

    public final void Q(boolean z) {
        u99 u99Var = this.d;
        if (u99Var == null || !u99Var.e0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.E;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.J = null;
            this.H.clear();
            this.I.clear();
            kfc kfcVar = this.w;
            if (kfcVar != null) {
                kfcVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(xa9 xa9Var, boolean z) {
        if (xa9Var != null) {
            View view = xa9Var.a;
            int i = xa9Var.f;
            if (i >= 10000) {
                dbc G = ebc.G(i);
                if (G != null) {
                    G.a(this.d, view, G(xa9Var.b()));
                }
            } else if (i != 16) {
            } else {
                ((l39) view).setReorder(z);
            }
        }
    }

    public final void S() {
        u99 u99Var = this.d;
        if (u99Var != null) {
            ArrayList arrayList = u99Var.L2;
            if (arrayList == null) {
                u99Var.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.H;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                kcc kccVar = (kcc) obj;
                u99Var.L2.add(Long.valueOf(hm.u2(kccVar.a, kccVar.b)));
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
        kfc kfcVar = this.w;
        if (kfcVar != null) {
            kfcVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        kcc kccVar = this.J;
        if (kccVar != null) {
            kccVar.b = Math.max(0, (this.E.size() + (this.G ? 1 : 0)) - 1);
            kcc kccVar2 = this.J;
            if (kccVar2.a == kccVar2.b) {
                this.H.remove(kccVar2);
            }
            this.J = null;
        }
    }

    public final void V() {
        ?? obj = new Object();
        this.J = obj;
        obj.a = this.E.size() + (this.G ? 1 : 0);
        kcc kccVar = this.J;
        kccVar.b = -1;
        this.H.add(kccVar);
    }

    @Override
    public final int b() {
        return this.E.size();
    }

    @Override
    public final int d(int i) {
        ebc G = G(i);
        if (G == null) {
            return 0;
        }
        return G.a;
    }

    @Override
    public void t(defpackage.xa9 r35, int r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ncc.t(xa9, int):void");
    }

    @Override
    public xa9 x(ViewGroup viewGroup, int i) {
        int i2;
        View frameLayout;
        xl4 fh5Var;
        View fh5Var2;
        xnb xnbVar;
        boolean z;
        int i3;
        int i4;
        float f;
        float f2;
        int i5;
        int i6;
        ai2 ai2Var;
        int i7;
        boolean z2 = this.n;
        if (z2) {
            i2 = brb.h5;
        } else {
            i2 = brb.d6;
        }
        u99 u99Var = this.d;
        wqb wqbVar = this.x;
        Context context = this.e;
        if (i >= 10000) {
            dbc G = ebc.G(i);
            if (G != null) {
                fh5Var = G.d(context, u99Var, this.f, wqbVar);
            } else {
                fh5Var = new View(context);
            }
        } else {
            int i8 = 3;
            int i9 = 8;
            boolean z3 = true;
            switch (i) {
                case -5:
                    frameLayout = new FrameLayout(context);
                    frameLayout.setTag(-33024);
                    fh5Var = frameLayout;
                    break;
                case -4:
                case -1:
                    frameLayout = new xt8(context, (byte) 20);
                    if (i == -4) {
                        frameLayout.setTag(-33024);
                    }
                    fh5Var = frameLayout;
                    break;
                case -3:
                    ?? frameLayout2 = new FrameLayout(context);
                    frameLayout2.a = 0;
                    fh5Var = frameLayout2;
                    break;
                case -2:
                    fh5Var = new xt8(context, (byte) 21);
                    break;
                case 0:
                    if (z2) {
                        fh5Var = new fh5(this.e, brb.L6, 21, 15, 0, false, false, this.x);
                        break;
                    } else {
                        fh5Var = new fh5(context, wqbVar);
                        break;
                    }
                case 1:
                    fh5Var2 = new fh5(this.e, brb.G6, 17, 15, false, this.x);
                    fh5Var = fh5Var2;
                    break;
                case 2:
                    fh5Var = new r0c(context, wqbVar);
                    break;
                case 3:
                    tnb tnbVar = new tnb(context, wqbVar);
                    tnbVar.setCompactLayout(this.s);
                    fh5Var = tnbVar;
                    break;
                case 4:
                case 9:
                    xnb xnbVar2 = new xnb(context, wqbVar);
                    if (i == 9) {
                        xnbVar2.setDrawCheckRipple(true);
                        xnbVar = xnbVar2;
                        xnbVar.d(brb.g6, brb.O6, brb.P6, brb.Q6, brb.R6);
                        xnbVar.setTypeface(hm.o());
                        xnbVar.setHeight(56);
                    } else {
                        xnbVar = xnbVar2;
                    }
                    fh5Var = xnbVar;
                    break;
                case 5:
                case 6:
                    if (i == 6) {
                        z = true;
                    } else {
                        z = false;
                    }
                    fh5Var = new zq7(this.e, 21, 60, z, this.x);
                    break;
                case 7:
                case 8:
                default:
                    fh5Var = new job(context, wqbVar);
                    break;
                case 10:
                    ?? frameLayout3 = new FrameLayout(context);
                    frameLayout3.f = 23;
                    TextView textView = new TextView(context);
                    frameLayout3.b = textView;
                    asb.X(textView, brb.G6, null);
                    um8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    if (nd6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView.setGravity(i3 | 16);
                    boolean z4 = nd6.a0;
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
                    frameLayout3.addView(textView, dve.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout3.c = textView2;
                    asb.X(textView2, brb.I6, null);
                    um8.w(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    if (nd6.a0) {
                        i5 = 3;
                    } else {
                        i5 = 5;
                    }
                    textView2.setGravity(i5 | 16);
                    textView2.setVisibility(8);
                    if (nd6.a0) {
                        i6 = 3;
                    } else {
                        i6 = 5;
                    }
                    frameLayout3.addView(textView2, dve.d(-2, -1.0f, i6 | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    frameLayout3.d = radioButton;
                    radioButton.setSize(hm.L(20.0f));
                    asb.O(radioButton, brb.g7, brb.h7, null);
                    if (!nd6.a0) {
                        i8 = 5;
                    }
                    frameLayout3.addView(radioButton, dve.d(22, 22.0f, i8 | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    frameLayout3.b();
                    frameLayout3.setHorizontalPadding(21);
                    fh5Var = frameLayout3;
                    break;
                case 11:
                case 12:
                    if (i != 12) {
                        i8 = 0;
                    }
                    xdc xdcVar = new xdc(context, 6, i8, false);
                    xdcVar.setSelfAsSavedMessages(true);
                    fh5Var = xdcVar;
                    break;
                case 13:
                    fh5Var2 = new xdc(6, 0, null, this.e, false, true);
                    fh5Var = fh5Var2;
                    break;
                case 14:
                    fh5Var = new upa(context, wqbVar);
                    break;
                case 15:
                    fh5Var = new xpa(context, wqbVar);
                    break;
                case 16:
                    if (this.N == null) {
                        z3 = false;
                    }
                    fh5Var = new l39(wqbVar, context, z3);
                    break;
                case 17:
                    fh5Var = new k39(context, wqbVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.F == null) {
                        this.F = new og0((wqb) null);
                    }
                    ai2Var = new o4b(this.e, this.f, i - 18, this.F, this.h);
                    fh5Var = ai2Var;
                    break;
                case 24:
                    fh5Var = new hk1(context, wqbVar);
                    break;
                case 25:
                    fh5Var = new ik1(context, wqbVar);
                    break;
                case 26:
                    fh5 fh5Var3 = new fh5(this.e, brb.G6, 23, 20, 0, false, false, this.x);
                    fh5Var3.setTextSize(20.0f);
                    fh5Var = fh5Var3;
                    break;
                case 27:
                    vcb vcbVar = new vcb(context, wqbVar);
                    vcbVar.d(false, false);
                    fh5Var = vcbVar;
                    break;
                case 28:
                    frameLayout = new View(context);
                    frameLayout.setTag(-33024);
                    fh5Var = frameLayout;
                    break;
                case 29:
                    fh5Var = new l51(context, wqbVar);
                    break;
                case 30:
                    fh5Var = new yob(context, wqbVar);
                    break;
                case 31:
                    if (u99Var != null && u99Var.e1()) {
                        h75 h75Var = new h75(28, wqbVar, context);
                        h75Var.setNoBackground(true);
                        fh5Var = h75Var;
                        break;
                    } else {
                        fh5Var = new h75(context, wqbVar);
                        break;
                    }
                case 32:
                    fh5Var = new rx8(context, null);
                    break;
                case 33:
                    fh5Var = new xg3(context, true);
                    break;
                case 34:
                    xl4 xl4Var = new xl4(context, wqbVar);
                    xl4Var.setIsSingleCell(true);
                    fh5Var = xl4Var;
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
                        ai2 ai2Var2 = new ai2(this.e, i7, 21, true, this.x);
                        ai2Var2.getCheckBoxRound().b(brb.V6, brb.g7, brb.k7);
                        ai2Var = ai2Var2;
                        fh5Var = ai2Var;
                        break;
                    }
                    i7 = i9;
                    ai2 ai2Var22 = new ai2(this.e, i7, 21, true, this.x);
                    ai2Var22.getCheckBoxRound().b(brb.V6, brb.g7, brb.k7);
                    ai2Var = ai2Var22;
                    fh5Var = ai2Var;
                case 38:
                    fh5Var = new sm2(context, wqbVar);
                    break;
                case 39:
                case 40:
                    fh5Var = new wnb(context);
                    break;
                case 42:
                    fh5Var = new fh5(this.e, brb.L6, 21, 15, 0, false, true, this.x);
                    break;
                case 43:
                    fh5Var = new rpb(0, wqbVar, context);
                    break;
                case 44:
                    fh5Var = new w49(context, false);
                    break;
            }
        }
        if (N(i)) {
            asb.h(i2, this.P, fh5Var);
        }
        return new xa9(fh5Var);
    }

    @Override
    public void y(xa9 xa9Var) {
        R(xa9Var, this.O);
        P(xa9Var);
    }
}
