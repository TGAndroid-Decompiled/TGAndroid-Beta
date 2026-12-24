package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.RadioButton;
public class jmc extends oa {
    public wg0 F;
    public gmc J;
    public gmc K;
    public int L;
    public boolean M;
    public vpc N;
    public boolean O;
    public final bi9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public vpc w;
    public final k0c x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList E = new ArrayList();
    public boolean G = false;
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final zd P = new zd(this, (byte) 5);

    public jmc(bi9 bi9Var, Context context, int i, int i2, boolean z, vpc vpcVar, k0c k0cVar) {
        this.d = bi9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = vpcVar;
        this.x = k0cVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i >= 10000) {
            xkc I = ykc.I(i);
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
    public boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        ykc G = G(cj9Var.b());
        if (i >= 10000) {
            xkc I = ykc.I(i);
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
                gmc gmcVar = (gmc) arrayList.get(i);
                this.N.a(Integer.valueOf(i), new ArrayList(this.E.subList(gmcVar.a, gmcVar.b + 1)));
                this.M = false;
            }
        }
    }

    public final ykc G(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.E;
            if (i < arrayList.size()) {
                return (ykc) arrayList.get(i);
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
                gmc gmcVar = (gmc) arrayList.get(i2);
                if (i >= gmcVar.a && i <= gmcVar.b) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public int I(int i) {
        return p0c.u0(i, this.x);
    }

    public final boolean J(int i) {
        ykc G = G(i);
        ykc G2 = G(i + 1);
        if (G != null && !G.j && G2 != null && K(G2.a) == K(G.a)) {
            return true;
        }
        return false;
    }

    public final void L() {
        gmc gmcVar = this.K;
        if (gmcVar != null) {
            gmcVar.b = Math.max(0, this.E.size() - 1);
        }
    }

    public final int M() {
        ?? obj = new Object();
        this.K = obj;
        obj.a = this.E.size();
        gmc gmcVar = this.K;
        gmcVar.b = -1;
        ArrayList arrayList = this.I;
        arrayList.add(gmcVar);
        return arrayList.size() - 1;
    }

    public final boolean N(int i) {
        if (this.r) {
            bi9 bi9Var = this.d;
            if (bi9Var == null || !bi9Var.h1() || !bi9Var.getSectionsDrawBackground()) {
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
        bi9 bi9Var = this.d;
        if (bi9Var != null && bi9Var.g0()) {
            bi9Var.post(new n68((byte) 22, this, z));
        } else {
            Q(z);
        }
    }

    public final void P(cj9 cj9Var) {
        int i;
        View view = cj9Var.a;
        if (view instanceof h0c) {
            ((h0c) view).updateColors();
            Object tag = view.getTag(2131296712);
            int i2 = r1c.b;
            if (N(cj9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i2)) {
                if (this.n) {
                    i = p0c.b5;
                } else {
                    i = p0c.X5;
                }
                view.setBackgroundColor(I(i));
            }
            view.setTag(2131296712, Integer.valueOf(i2));
        }
    }

    public final void Q(boolean z) {
        bi9 bi9Var = this.d;
        if (bi9Var == null || !bi9Var.g0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.E;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.J = null;
            this.H.clear();
            this.I.clear();
            vpc vpcVar = this.w;
            if (vpcVar != null) {
                vpcVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(cj9 cj9Var, boolean z) {
        if (cj9Var != null) {
            View view = cj9Var.a;
            int i = cj9Var.f;
            if (i >= 10000) {
                xkc I = ykc.I(i);
                if (I != null) {
                    I.a(this.d, view, G(cj9Var.b()));
                }
            } else if (i != 16) {
            } else {
                ((wb9) view).setReorder(z);
            }
        }
    }

    public final void S() {
        bi9 bi9Var = this.d;
        if (bi9Var != null) {
            ArrayList arrayList = bi9Var.L2;
            if (arrayList == null) {
                bi9Var.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.H;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                gmc gmcVar = (gmc) obj;
                bi9Var.L2.add(Long.valueOf(bm.y2(gmcVar.a, gmcVar.b)));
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
        vpc vpcVar = this.w;
        if (vpcVar != null) {
            vpcVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        gmc gmcVar = this.J;
        if (gmcVar != null) {
            gmcVar.b = Math.max(0, (this.E.size() + (this.G ? 1 : 0)) - 1);
            gmc gmcVar2 = this.J;
            if (gmcVar2.a == gmcVar2.b) {
                this.H.remove(gmcVar2);
            }
            this.J = null;
        }
    }

    public final void V() {
        ?? obj = new Object();
        this.J = obj;
        obj.a = this.E.size() + (this.G ? 1 : 0);
        gmc gmcVar = this.J;
        gmcVar.b = -1;
        this.H.add(gmcVar);
    }

    @Override
    public final int b() {
        return this.E.size();
    }

    @Override
    public final int d(int i) {
        ykc G = G(i);
        if (G == null) {
            return 0;
        }
        return G.a;
    }

    @Override
    public void t(defpackage.cj9 r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jmc.t(cj9, int):void");
    }

    @Override
    public cj9 x(ViewGroup viewGroup, int i) {
        int i2;
        View frameLayout;
        po4 jm5Var;
        View jm5Var2;
        View iy7Var;
        boolean z;
        int i3;
        int i4;
        float f;
        float f2;
        int i5;
        int i6;
        int i7;
        jm5 jm5Var3;
        boolean z2 = this.n;
        if (z2) {
            i2 = p0c.b5;
        } else {
            i2 = p0c.X5;
        }
        bi9 bi9Var = this.d;
        k0c k0cVar = this.x;
        Context context = this.e;
        if (i >= 10000) {
            xkc I = ykc.I(i);
            if (I != null) {
                jm5Var = I.d(context, bi9Var, this.f, k0cVar);
            } else {
                jm5Var = new View(context);
            }
        } else {
            int i8 = 3;
            int i9 = 8;
            boolean z3 = true;
            switch (i) {
                case -5:
                    frameLayout = new FrameLayout(context);
                    frameLayout.setTag(-33024);
                    jm5Var = frameLayout;
                    break;
                case -4:
                case -1:
                    frameLayout = new y19(context, (byte) 19);
                    if (i == -4) {
                        frameLayout.setTag(-33024);
                    }
                    jm5Var = frameLayout;
                    break;
                case -3:
                    ?? frameLayout2 = new FrameLayout(context);
                    frameLayout2.a = 0;
                    jm5Var = frameLayout2;
                    break;
                case -2:
                    jm5Var = new y19(context, (byte) 20);
                    break;
                case 0:
                    if (z2) {
                        jm5Var = new jm5(this.e, p0c.F6, 21, 15, 0, false, false, this.x);
                        break;
                    } else {
                        jm5Var = new jm5(context, k0cVar);
                        break;
                    }
                case 1:
                    jm5Var2 = new jm5(this.e, p0c.A6, 17, 15, false, this.x);
                    jm5Var = jm5Var2;
                    break;
                case 2:
                    jm5Var = new rac(context, k0cVar);
                    break;
                case 3:
                    gxb gxbVar = new gxb(context, k0cVar);
                    gxbVar.setCompactLayout(this.s);
                    jm5Var = gxbVar;
                    break;
                case 4:
                case 9:
                    kxb kxbVar = new kxb(context, k0cVar);
                    if (i == 9) {
                        kxbVar.setDrawCheckRipple(true);
                        kxbVar.d(p0c.a6, p0c.I6, p0c.J6, p0c.K6, p0c.L6);
                        kxbVar.setTypeface(bm.o());
                        kxbVar.setHeight(56);
                    }
                    jm5Var = kxbVar;
                    break;
                case 5:
                case 6:
                    if (i == 6) {
                        z = true;
                    } else {
                        z = false;
                    }
                    iy7Var = new iy7(21, 60, this.x, this.e, z);
                    jm5Var = iy7Var;
                    break;
                case 7:
                case 8:
                default:
                    jm5Var = new wxb(context, k0cVar);
                    break;
                case 10:
                    ?? frameLayout3 = new FrameLayout(context);
                    frameLayout3.f = 23;
                    TextView textView = new TextView(context);
                    frameLayout3.b = textView;
                    r1c.X(textView, p0c.A6, null);
                    vu8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    if (wi6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView.setGravity(i3 | 16);
                    boolean z4 = wi6.a0;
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
                    frameLayout3.addView(textView, o6f.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout3.c = textView2;
                    r1c.X(textView2, p0c.C6, null);
                    vu8.x(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    if (wi6.a0) {
                        i5 = 3;
                    } else {
                        i5 = 5;
                    }
                    textView2.setGravity(i5 | 16);
                    textView2.setVisibility(8);
                    if (wi6.a0) {
                        i6 = 3;
                    } else {
                        i6 = 5;
                    }
                    frameLayout3.addView(textView2, o6f.d(-2, -1.0f, i6 | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    frameLayout3.d = radioButton;
                    radioButton.setSize(bm.M(20.0f));
                    r1c.O(radioButton, p0c.a7, p0c.b7, null);
                    if (!wi6.a0) {
                        i8 = 5;
                    }
                    frameLayout3.addView(radioButton, o6f.d(22, 22.0f, i8 | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    frameLayout3.b();
                    frameLayout3.setHorizontalPadding(21);
                    jm5Var = frameLayout3;
                    break;
                case 11:
                case 12:
                    if (i != 12) {
                        i8 = 0;
                    }
                    wnc wncVar = new wnc(context, 6, i8, false);
                    wncVar.setSelfAsSavedMessages(true);
                    jm5Var = wncVar;
                    break;
                case 13:
                    jm5Var2 = new wnc(6, 0, null, this.e, false, true);
                    jm5Var = jm5Var2;
                    break;
                case 14:
                    jm5Var = new rya(context, k0cVar);
                    break;
                case 15:
                    jm5Var = new tya(context, k0cVar);
                    break;
                case 16:
                    if (this.N == null) {
                        z3 = false;
                    }
                    jm5Var = new wb9(k0cVar, context, z3);
                    break;
                case 17:
                    jm5Var = new vb9(context, k0cVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.F == null) {
                        this.F = new wg0((k0c) null);
                    }
                    iy7Var = new ndb(this.e, this.f, i - 18, this.F, this.h);
                    jm5Var = iy7Var;
                    break;
                case 24:
                    jm5Var = new qk1(context, k0cVar);
                    break;
                case 25:
                    jm5Var = new rk1(context, k0cVar);
                    break;
                case 26:
                    jm5 jm5Var4 = new jm5(this.e, p0c.A6, 23, 20, 0, false, false, this.x);
                    jm5Var4.setTextSize(20.0f);
                    jm5Var3 = jm5Var4;
                    jm5Var = jm5Var3;
                    break;
                case 27:
                    amb ambVar = new amb(context, k0cVar);
                    ambVar.d(false, false);
                    jm5Var = ambVar;
                    break;
                case 28:
                    frameLayout = new View(context);
                    frameLayout.setTag(-33024);
                    jm5Var = frameLayout;
                    break;
                case 29:
                    jm5Var = new r51(context, k0cVar);
                    break;
                case 30:
                    jm5Var = new myb(context, k0cVar);
                    break;
                case 31:
                    if (bi9Var != null && bi9Var.h1()) {
                        ec5 ec5Var = new ec5(28, k0cVar, context);
                        ec5Var.setNoBackground(true);
                        jm5Var = ec5Var;
                        break;
                    } else {
                        jm5Var = new ec5(context, k0cVar);
                        break;
                    }
                    break;
                case 32:
                    jm5Var = new d69(context, null);
                    break;
                case 33:
                    jm5Var = new ii3(context, true);
                    break;
                case 34:
                    po4 po4Var = new po4(context, k0cVar);
                    po4Var.setIsSingleCell(true);
                    jm5Var = po4Var;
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
                        dj2 dj2Var = new dj2(i7, 21, this.x, this.e, true);
                        dj2Var.getCheckBoxRound().b(p0c.P6, p0c.a7, p0c.e7);
                        jm5Var3 = dj2Var;
                        jm5Var = jm5Var3;
                        break;
                    }
                    i7 = i9;
                    dj2 dj2Var2 = new dj2(i7, 21, this.x, this.e, true);
                    dj2Var2.getCheckBoxRound().b(p0c.P6, p0c.a7, p0c.e7);
                    jm5Var3 = dj2Var2;
                    jm5Var = jm5Var3;
                case 38:
                    jm5Var = new vn2(context, k0cVar);
                    break;
                case 39:
                case 40:
                    jm5Var = new jxb(context);
                    break;
                case 42:
                    jm5Var3 = new jm5(this.e, p0c.F6, 21, 15, 0, false, true, this.x);
                    jm5Var = jm5Var3;
                    break;
                case 43:
                    jm5Var = new fzb(0, k0cVar, context);
                    break;
                case 44:
                    jm5Var = new id9(context, false);
                    break;
            }
        }
        if (N(i)) {
            r1c.h(i2, this.P, jm5Var);
        }
        return new cj9(jm5Var);
    }

    @Override
    public void y(cj9 cj9Var) {
        R(cj9Var, this.O);
        P(cj9Var);
    }
}
