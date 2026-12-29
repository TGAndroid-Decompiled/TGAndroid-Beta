package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.RadioButton;
public class f8f extends ma {
    public mh0 I;
    public c8f M;
    public c8f N;
    public int O;
    public boolean P;
    public nbf Q;
    public boolean R;
    public final ch9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public nbf w;
    public final ule x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList H = new ArrayList();
    public boolean J = false;
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final ve S = new ve(this, (byte) 5);

    public f8f(ch9 ch9Var, Context context, int i, int i2, boolean z, nbf nbfVar, ule uleVar) {
        this.d = ch9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = nbfVar;
        this.x = uleVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i >= 10000) {
            u6f I = v6f.I(i);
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
    public boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        v6f G = G(ci9Var.b());
        if (i >= 10000) {
            u6f I = v6f.I(i);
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
            ArrayList arrayList = this.L;
            if (i < arrayList.size()) {
                c8f c8fVar = (c8f) arrayList.get(i);
                this.Q.a(Integer.valueOf(i), new ArrayList(this.H.subList(c8fVar.a, c8fVar.b + 1)));
                this.P = false;
            }
        }
    }

    public final v6f G(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.H;
            if (i < arrayList.size()) {
                return (v6f) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final int H(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.L;
            if (i2 < arrayList.size()) {
                c8f c8fVar = (c8f) arrayList.get(i2);
                if (i >= c8fVar.a && i <= c8fVar.b) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public int I(int i) {
        return yle.u0(i, this.x);
    }

    public final boolean J(int i) {
        v6f G = G(i);
        v6f G2 = G(i + 1);
        if (G != null && !G.j && G2 != null && K(G2.a) == K(G.a)) {
            return true;
        }
        return false;
    }

    public final void L() {
        c8f c8fVar = this.N;
        if (c8fVar != null) {
            c8fVar.b = Math.max(0, this.H.size() - 1);
        }
    }

    public final int M() {
        ?? obj = new Object();
        this.N = obj;
        obj.a = this.H.size();
        c8f c8fVar = this.N;
        c8fVar.b = -1;
        ArrayList arrayList = this.L;
        arrayList.add(c8fVar);
        return arrayList.size() - 1;
    }

    public final boolean N(int i) {
        if (this.r) {
            ch9 ch9Var = this.d;
            if (ch9Var == null || !ch9Var.h1() || !ch9Var.getSectionsDrawBackground()) {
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
        ch9 ch9Var = this.d;
        if (ch9Var != null && ch9Var.g0()) {
            ch9Var.post(new f18(this, z, (byte) 22));
        } else {
            Q(z);
        }
    }

    public final void P(ci9 ci9Var) {
        int i;
        View view = ci9Var.a;
        if (view instanceof rle) {
            ((rle) view).updateColors();
            Object tag = view.getTag(2131296712);
            int i2 = ane.b;
            if (N(ci9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i2)) {
                if (this.n) {
                    i = yle.b5;
                } else {
                    i = yle.X5;
                }
                view.setBackgroundColor(I(i));
            }
            view.setTag(2131296712, Integer.valueOf(i2));
        }
    }

    public final void Q(boolean z) {
        ch9 ch9Var = this.d;
        if (ch9Var == null || !ch9Var.g0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.H;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.M = null;
            this.K.clear();
            this.L.clear();
            nbf nbfVar = this.w;
            if (nbfVar != null) {
                nbfVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(ci9 ci9Var, boolean z) {
        if (ci9Var != null) {
            View view = ci9Var.a;
            int i = ci9Var.f;
            if (i >= 10000) {
                u6f I = v6f.I(i);
                if (I != null) {
                    I.a(this.d, view, G(ci9Var.b()));
                }
            } else if (i != 16) {
            } else {
                ((eb9) view).setReorder(z);
            }
        }
    }

    public final void S() {
        ch9 ch9Var = this.d;
        if (ch9Var != null) {
            ArrayList arrayList = ch9Var.O2;
            if (arrayList == null) {
                ch9Var.O2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.K;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                c8f c8fVar = (c8f) obj;
                ch9Var.O2.add(Long.valueOf(nm.y2(c8fVar.a, c8fVar.b)));
            }
        }
    }

    public final void T() {
        ArrayList arrayList = this.y;
        arrayList.clear();
        ArrayList arrayList2 = this.H;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        this.K.clear();
        this.L.clear();
        nbf nbfVar = this.w;
        if (nbfVar != null) {
            nbfVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        c8f c8fVar = this.M;
        if (c8fVar != null) {
            c8fVar.b = Math.max(0, (this.H.size() + (this.J ? 1 : 0)) - 1);
            c8f c8fVar2 = this.M;
            if (c8fVar2.a == c8fVar2.b) {
                this.K.remove(c8fVar2);
            }
            this.M = null;
        }
    }

    public final void V() {
        ?? obj = new Object();
        this.M = obj;
        obj.a = this.H.size() + (this.J ? 1 : 0);
        c8f c8fVar = this.M;
        c8fVar.b = -1;
        this.K.add(c8fVar);
    }

    @Override
    public final int b() {
        return this.H.size();
    }

    @Override
    public final int d(int i) {
        v6f G = G(i);
        if (G == null) {
            return 0;
        }
        return G.a;
    }

    @Override
    public void t(defpackage.ci9 r35, int r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f8f.t(ci9, int):void");
    }

    @Override
    public ci9 x(ViewGroup viewGroup, int i) {
        int i2;
        View frameLayout;
        lp4 bm5Var;
        View bm5Var2;
        View qy7Var;
        boolean z;
        int i3;
        int i4;
        float f;
        float f2;
        int i5;
        int i6;
        int i7;
        bm5 bm5Var3;
        boolean z2 = this.n;
        if (z2) {
            i2 = yle.b5;
        } else {
            i2 = yle.X5;
        }
        ch9 ch9Var = this.d;
        ule uleVar = this.x;
        Context context = this.e;
        if (i >= 10000) {
            u6f I = v6f.I(i);
            if (I != null) {
                bm5Var = I.d(context, ch9Var, this.f, uleVar);
            } else {
                bm5Var = new View(context);
            }
        } else {
            int i8 = 3;
            int i9 = 8;
            boolean z3 = true;
            switch (i) {
                case -5:
                    frameLayout = new FrameLayout(context);
                    frameLayout.setTag(-33024);
                    bm5Var = frameLayout;
                    break;
                case -4:
                case -1:
                    frameLayout = new sn8(context, (byte) 26);
                    if (i == -4) {
                        frameLayout.setTag(-33024);
                    }
                    bm5Var = frameLayout;
                    break;
                case -3:
                    ?? frameLayout2 = new FrameLayout(context);
                    frameLayout2.a = 0;
                    bm5Var = frameLayout2;
                    break;
                case -2:
                    bm5Var = new sn8(context, (byte) 27);
                    break;
                case 0:
                    if (z2) {
                        bm5Var = new bm5(this.e, yle.F6, 21, 15, 0, false, false, this.x);
                        break;
                    } else {
                        bm5Var = new bm5(context, uleVar);
                        break;
                    }
                case 1:
                    bm5Var2 = new bm5(this.e, yle.A6, 17, 15, false, this.x);
                    bm5Var = bm5Var2;
                    break;
                case 2:
                    bm5Var = new uve(context, uleVar);
                    break;
                case 3:
                    pie pieVar = new pie(context, uleVar);
                    pieVar.setCompactLayout(this.s);
                    bm5Var = pieVar;
                    break;
                case 4:
                case 9:
                    tie tieVar = new tie(context, uleVar);
                    if (i == 9) {
                        tieVar.setDrawCheckRipple(true);
                        tieVar.d(yle.a6, yle.I6, yle.J6, yle.K6, yle.L6);
                        tieVar.setTypeface(nm.o());
                        tieVar.setHeight(56);
                    }
                    bm5Var = tieVar;
                    break;
                case 5:
                case 6:
                    if (i == 6) {
                        z = true;
                    } else {
                        z = false;
                    }
                    qy7Var = new qy7(21, 60, this.x, this.e, z);
                    bm5Var = qy7Var;
                    break;
                case 7:
                case 8:
                default:
                    bm5Var = new fje(context, uleVar);
                    break;
                case 10:
                    ?? frameLayout3 = new FrameLayout(context);
                    frameLayout3.f = 23;
                    TextView textView = new TextView(context);
                    frameLayout3.b = textView;
                    ane.X(textView, yle.A6, null);
                    nu8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    if (fj6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView.setGravity(i3 | 16);
                    boolean z4 = fj6.a0;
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
                    frameLayout3.addView(textView, euh.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout3.c = textView2;
                    ane.X(textView2, yle.C6, null);
                    nu8.x(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    if (fj6.a0) {
                        i5 = 3;
                    } else {
                        i5 = 5;
                    }
                    textView2.setGravity(i5 | 16);
                    textView2.setVisibility(8);
                    if (fj6.a0) {
                        i6 = 3;
                    } else {
                        i6 = 5;
                    }
                    frameLayout3.addView(textView2, euh.d(-2, -1.0f, i6 | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    frameLayout3.d = radioButton;
                    radioButton.setSize(nm.M(20.0f));
                    ane.O(radioButton, yle.a7, yle.b7, null);
                    if (!fj6.a0) {
                        i8 = 5;
                    }
                    frameLayout3.addView(radioButton, euh.d(22, 22.0f, i8 | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    frameLayout3.b();
                    frameLayout3.setHorizontalPadding(21);
                    bm5Var = frameLayout3;
                    break;
                case 11:
                case 12:
                    if (i != 12) {
                        i8 = 0;
                    }
                    q9f q9fVar = new q9f(context, 6, i8, false);
                    q9fVar.setSelfAsSavedMessages(true);
                    bm5Var = q9fVar;
                    break;
                case 13:
                    bm5Var2 = new q9f(6, 0, null, this.e, false, true);
                    bm5Var = bm5Var2;
                    break;
                case 14:
                    bm5Var = new xwa(context, uleVar);
                    break;
                case 15:
                    bm5Var = new zwa(context, uleVar);
                    break;
                case 16:
                    if (this.Q == null) {
                        z3 = false;
                    }
                    bm5Var = new eb9(uleVar, context, z3);
                    break;
                case 17:
                    bm5Var = new db9(context, uleVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.I == null) {
                        this.I = new mh0((ule) null);
                    }
                    qy7Var = new rbb(this.e, this.f, i - 18, this.I, this.h);
                    bm5Var = qy7Var;
                    break;
                case 24:
                    bm5Var = new xk1(context, uleVar);
                    break;
                case 25:
                    bm5Var = new yk1(context, uleVar);
                    break;
                case 26:
                    bm5 bm5Var4 = new bm5(this.e, yle.A6, 23, 20, 0, false, false, this.x);
                    bm5Var4.setTextSize(20.0f);
                    bm5Var3 = bm5Var4;
                    bm5Var = bm5Var3;
                    break;
                case 27:
                    wjb wjbVar = new wjb(context, uleVar);
                    wjbVar.d(false, false);
                    bm5Var = wjbVar;
                    break;
                case 28:
                    frameLayout = new View(context);
                    frameLayout.setTag(-33024);
                    bm5Var = frameLayout;
                    break;
                case 29:
                    bm5Var = new d61(context, uleVar);
                    break;
                case 30:
                    bm5Var = new uje(context, uleVar);
                    break;
                case 31:
                    if (ch9Var != null && ch9Var.h1()) {
                        kd5 kd5Var = new kd5(28, uleVar, context);
                        kd5Var.setNoBackground(true);
                        bm5Var = kd5Var;
                        break;
                    } else {
                        bm5Var = new kd5(context, uleVar);
                        break;
                    }
                    break;
                case 32:
                    bm5Var = new l59(context, null);
                    break;
                case 33:
                    bm5Var = new yi3(context, true);
                    break;
                case 34:
                    lp4 lp4Var = new lp4(context, uleVar);
                    lp4Var.setIsSingleCell(true);
                    bm5Var = lp4Var;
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
                        oi2 oi2Var = new oi2(i7, 21, this.x, this.e, true);
                        oi2Var.getCheckBoxRound().b(yle.P6, yle.a7, yle.e7);
                        bm5Var3 = oi2Var;
                        bm5Var = bm5Var3;
                        break;
                    }
                    i7 = i9;
                    oi2 oi2Var2 = new oi2(i7, 21, this.x, this.e, true);
                    oi2Var2.getCheckBoxRound().b(yle.P6, yle.a7, yle.e7);
                    bm5Var3 = oi2Var2;
                    bm5Var = bm5Var3;
                case 38:
                    bm5Var = new gn2(context, uleVar);
                    break;
                case 39:
                case 40:
                    bm5Var = new sie(context);
                    break;
                case 42:
                    bm5Var3 = new bm5(this.e, yle.F6, 21, 15, 0, false, true, this.x);
                    bm5Var = bm5Var3;
                    break;
                case 43:
                    bm5Var = new nke(0, uleVar, context);
                    break;
                case 44:
                    bm5Var = new oc9(context, false);
                    break;
            }
        }
        if (N(i)) {
            ane.h(i2, this.S, bm5Var);
        }
        return new ci9(bm5Var);
    }

    @Override
    public void y(ci9 ci9Var) {
        R(ci9Var, this.R);
        P(ci9Var);
    }
}
