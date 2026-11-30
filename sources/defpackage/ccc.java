package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.RadioButton;
public class ccc extends ka {
    public of0 F;
    public zbc J;
    public zbc K;
    public int L;
    public boolean M;
    public zec N;
    public boolean O;
    public final l99 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public zec w;
    public final kqb x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList E = new ArrayList();
    public boolean G = false;
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final fd P = new fd(this, (byte) 5);

    public ccc(l99 l99Var, Context context, int i, int i2, boolean z, zec zecVar, kqb kqbVar) {
        this.d = l99Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = zecVar;
        this.x = kqbVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i >= 10000) {
            sac G = tac.G(i);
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
    public boolean D(na9 na9Var) {
        int i = na9Var.f;
        tac G = G(na9Var.b());
        if (i >= 10000) {
            sac G2 = tac.G(i);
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
                zbc zbcVar = (zbc) arrayList.get(i);
                this.N.a(Integer.valueOf(i), new ArrayList(this.E.subList(zbcVar.a, zbcVar.b + 1)));
                this.M = false;
            }
        }
    }

    public final tac G(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.E;
            if (i < arrayList.size()) {
                return (tac) arrayList.get(i);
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
                zbc zbcVar = (zbc) arrayList.get(i2);
                if (i >= zbcVar.a && i <= zbcVar.b) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public int I(int i) {
        return pqb.v0(i, this.x);
    }

    public final boolean J(int i) {
        tac G = G(i);
        tac G2 = G(i + 1);
        if (G != null && !G.j && G2 != null && K(G2.a) == K(G.a)) {
            return true;
        }
        return false;
    }

    public final void L() {
        zbc zbcVar = this.K;
        if (zbcVar != null) {
            zbcVar.b = Math.max(0, this.E.size() - 1);
        }
    }

    public final int M() {
        ?? obj = new Object();
        this.K = obj;
        obj.a = this.E.size();
        zbc zbcVar = this.K;
        zbcVar.b = -1;
        ArrayList arrayList = this.I;
        arrayList.add(zbcVar);
        return arrayList.size() - 1;
    }

    public final boolean N(int i) {
        if (this.r) {
            l99 l99Var = this.d;
            if (l99Var == null || !l99Var.f1() || !l99Var.getSectionsDrawBackground()) {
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
        l99 l99Var = this.d;
        if (l99Var != null && l99Var.e0()) {
            l99Var.post(new q58((byte) 24, this, z));
        } else {
            Q(z);
        }
    }

    public final void P(na9 na9Var) {
        int i;
        View view = na9Var.a;
        if (view instanceof hqb) {
            ((hqb) view).updateColors();
            Object tag = view.getTag(2131296712);
            int i2 = nrb.b;
            if (N(na9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i2)) {
                if (this.n) {
                    i = pqb.h5;
                } else {
                    i = pqb.d6;
                }
                view.setBackgroundColor(I(i));
            }
            view.setTag(2131296712, Integer.valueOf(i2));
        }
    }

    public final void Q(boolean z) {
        l99 l99Var = this.d;
        if (l99Var == null || !l99Var.e0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.E;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.J = null;
            this.H.clear();
            this.I.clear();
            zec zecVar = this.w;
            if (zecVar != null) {
                zecVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(na9 na9Var, boolean z) {
        if (na9Var != null) {
            View view = na9Var.a;
            int i = na9Var.f;
            if (i >= 10000) {
                sac G = tac.G(i);
                if (G != null) {
                    G.a(this.d, view, G(na9Var.b()));
                }
            } else if (i != 16) {
            } else {
                ((e39) view).setReorder(z);
            }
        }
    }

    public final void S() {
        l99 l99Var = this.d;
        if (l99Var != null) {
            ArrayList arrayList = l99Var.L2;
            if (arrayList == null) {
                l99Var.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.H;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                zbc zbcVar = (zbc) obj;
                l99Var.L2.add(Long.valueOf(gl.v2(zbcVar.a, zbcVar.b)));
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
        zec zecVar = this.w;
        if (zecVar != null) {
            zecVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        zbc zbcVar = this.J;
        if (zbcVar != null) {
            zbcVar.b = Math.max(0, (this.E.size() + (this.G ? 1 : 0)) - 1);
            zbc zbcVar2 = this.J;
            if (zbcVar2.a == zbcVar2.b) {
                this.H.remove(zbcVar2);
            }
            this.J = null;
        }
    }

    public final void V() {
        ?? obj = new Object();
        this.J = obj;
        obj.a = this.E.size() + (this.G ? 1 : 0);
        zbc zbcVar = this.J;
        zbcVar.b = -1;
        this.H.add(zbcVar);
    }

    @Override
    public final int b() {
        return this.E.size();
    }

    @Override
    public final int d(int i) {
        tac G = G(i);
        if (G == null) {
            return 0;
        }
        return G.a;
    }

    @Override
    public void t(defpackage.na9 r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ccc.t(na9, int):void");
    }

    @Override
    public na9 x(ViewGroup viewGroup, int i) {
        int i2;
        View frameLayout;
        pl4 kg5Var;
        View kg5Var2;
        lnb lnbVar;
        boolean z;
        int i3;
        int i4;
        float f;
        float f2;
        int i5;
        int i6;
        bh2 bh2Var;
        int i7;
        boolean z2 = this.n;
        if (z2) {
            i2 = pqb.h5;
        } else {
            i2 = pqb.d6;
        }
        l99 l99Var = this.d;
        kqb kqbVar = this.x;
        Context context = this.e;
        if (i >= 10000) {
            sac G = tac.G(i);
            if (G != null) {
                kg5Var = G.d(context, l99Var, this.f, kqbVar);
            } else {
                kg5Var = new View(context);
            }
        } else {
            int i8 = 3;
            int i9 = 8;
            boolean z3 = true;
            switch (i) {
                case -5:
                    frameLayout = new FrameLayout(context);
                    frameLayout.setTag(-33024);
                    kg5Var = frameLayout;
                    break;
                case -4:
                case -1:
                    frameLayout = new ot8(context, (byte) 20);
                    if (i == -4) {
                        frameLayout.setTag(-33024);
                    }
                    kg5Var = frameLayout;
                    break;
                case -3:
                    ?? frameLayout2 = new FrameLayout(context);
                    frameLayout2.a = 0;
                    kg5Var = frameLayout2;
                    break;
                case -2:
                    kg5Var = new ot8(context, (byte) 21);
                    break;
                case 0:
                    if (z2) {
                        kg5Var = new kg5(this.e, pqb.L6, 21, 15, 0, false, false, this.x);
                        break;
                    } else {
                        kg5Var = new kg5(context, kqbVar);
                        break;
                    }
                case 1:
                    kg5Var2 = new kg5(this.e, pqb.G6, 17, 15, false, this.x);
                    kg5Var = kg5Var2;
                    break;
                case 2:
                    kg5Var = new g0c(context, kqbVar);
                    break;
                case 3:
                    hnb hnbVar = new hnb(context, kqbVar);
                    hnbVar.setCompactLayout(this.s);
                    kg5Var = hnbVar;
                    break;
                case 4:
                case 9:
                    lnb lnbVar2 = new lnb(context, kqbVar);
                    if (i == 9) {
                        lnbVar2.setDrawCheckRipple(true);
                        lnbVar = lnbVar2;
                        lnbVar.d(pqb.g6, pqb.O6, pqb.P6, pqb.Q6, pqb.R6);
                        lnbVar.setTypeface(gl.o());
                        lnbVar.setHeight(56);
                    } else {
                        lnbVar = lnbVar2;
                    }
                    kg5Var = lnbVar;
                    break;
                case 5:
                case 6:
                    if (i == 6) {
                        z = true;
                    } else {
                        z = false;
                    }
                    kg5Var = new pq7(this.e, 21, 60, z, this.x);
                    break;
                case 7:
                case 8:
                default:
                    kg5Var = new xnb(context, kqbVar);
                    break;
                case 10:
                    ?? frameLayout3 = new FrameLayout(context);
                    frameLayout3.f = 23;
                    TextView textView = new TextView(context);
                    frameLayout3.b = textView;
                    nrb.X(textView, pqb.G6, null);
                    km8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    if (sc6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView.setGravity(i3 | 16);
                    boolean z4 = sc6.a0;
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
                    frameLayout3.addView(textView, que.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout3.c = textView2;
                    nrb.X(textView2, pqb.I6, null);
                    km8.w(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    if (sc6.a0) {
                        i5 = 3;
                    } else {
                        i5 = 5;
                    }
                    textView2.setGravity(i5 | 16);
                    textView2.setVisibility(8);
                    if (sc6.a0) {
                        i6 = 3;
                    } else {
                        i6 = 5;
                    }
                    frameLayout3.addView(textView2, que.d(-2, -1.0f, i6 | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    frameLayout3.d = radioButton;
                    radioButton.setSize(gl.M(20.0f));
                    nrb.O(radioButton, pqb.g7, pqb.h7, null);
                    if (!sc6.a0) {
                        i8 = 5;
                    }
                    frameLayout3.addView(radioButton, que.d(22, 22.0f, i8 | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    frameLayout3.b();
                    frameLayout3.setHorizontalPadding(21);
                    kg5Var = frameLayout3;
                    break;
                case 11:
                case 12:
                    if (i != 12) {
                        i8 = 0;
                    }
                    mdc mdcVar = new mdc(context, 6, i8, false);
                    mdcVar.setSelfAsSavedMessages(true);
                    kg5Var = mdcVar;
                    break;
                case 13:
                    kg5Var2 = new mdc(6, 0, null, this.e, false, true);
                    kg5Var = kg5Var2;
                    break;
                case 14:
                    kg5Var = new mpa(context, kqbVar);
                    break;
                case 15:
                    kg5Var = new opa(context, kqbVar);
                    break;
                case 16:
                    if (this.N == null) {
                        z3 = false;
                    }
                    kg5Var = new e39(kqbVar, context, z3);
                    break;
                case 17:
                    kg5Var = new d39(context, kqbVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.F == null) {
                        this.F = new of0((kqb) null);
                    }
                    bh2Var = new i4b(this.e, this.f, i - 18, this.F, this.h);
                    kg5Var = bh2Var;
                    break;
                case 24:
                    kg5Var = new ij1(context, kqbVar);
                    break;
                case 25:
                    kg5Var = new jj1(context, kqbVar);
                    break;
                case 26:
                    kg5 kg5Var3 = new kg5(this.e, pqb.G6, 23, 20, 0, false, false, this.x);
                    kg5Var3.setTextSize(20.0f);
                    kg5Var = kg5Var3;
                    break;
                case 27:
                    ncb ncbVar = new ncb(context, kqbVar);
                    ncbVar.d(false, false);
                    kg5Var = ncbVar;
                    break;
                case 28:
                    frameLayout = new View(context);
                    frameLayout.setTag(-33024);
                    kg5Var = frameLayout;
                    break;
                case 29:
                    kg5Var = new m41(context, kqbVar);
                    break;
                case 30:
                    kg5Var = new mob(context, kqbVar);
                    break;
                case 31:
                    if (l99Var != null && l99Var.f1()) {
                        m65 m65Var = new m65(28, kqbVar, context);
                        m65Var.setNoBackground(true);
                        kg5Var = m65Var;
                        break;
                    } else {
                        kg5Var = new m65(context, kqbVar);
                        break;
                    }
                case 32:
                    kg5Var = new hx8(context, null);
                    break;
                case 33:
                    kg5Var = new xf3(context, true);
                    break;
                case 34:
                    pl4 pl4Var = new pl4(context, kqbVar);
                    pl4Var.setIsSingleCell(true);
                    kg5Var = pl4Var;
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
                        bh2 bh2Var2 = new bh2(this.e, i7, 21, true, this.x);
                        bh2Var2.getCheckBoxRound().b(pqb.V6, pqb.g7, pqb.k7);
                        bh2Var = bh2Var2;
                        kg5Var = bh2Var;
                        break;
                    }
                    i7 = i9;
                    bh2 bh2Var22 = new bh2(this.e, i7, 21, true, this.x);
                    bh2Var22.getCheckBoxRound().b(pqb.V6, pqb.g7, pqb.k7);
                    bh2Var = bh2Var22;
                    kg5Var = bh2Var;
                case 38:
                    kg5Var = new ul2(context, kqbVar);
                    break;
                case 39:
                case 40:
                    kg5Var = new knb(context);
                    break;
                case 42:
                    kg5Var = new kg5(this.e, pqb.L6, 21, 15, 0, false, true, this.x);
                    break;
                case 43:
                    kg5Var = new gpb(0, kqbVar, context);
                    break;
                case 44:
                    kg5Var = new p49(context, false);
                    break;
            }
        }
        if (N(i)) {
            nrb.h(i2, this.P, kg5Var);
        }
        return new na9(kg5Var);
    }

    @Override
    public void y(na9 na9Var) {
        R(na9Var, this.O);
        P(na9Var);
    }
}
