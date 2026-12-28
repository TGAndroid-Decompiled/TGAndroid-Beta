package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.RadioButton;
public class o4f extends ma {
    public mh0 I;
    public l4f M;
    public l4f N;
    public int O;
    public boolean P;
    public w7f Q;
    public boolean R;
    public final kf9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public w7f w;
    public final wie x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList H = new ArrayList();
    public boolean J = false;
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final ve S = new ve(this, (byte) 5);

    public o4f(kf9 kf9Var, Context context, int i, int i2, boolean z, w7f w7fVar, wie wieVar) {
        this.d = kf9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = w7fVar;
        this.x = wieVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i >= 10000) {
            c3f I = d3f.I(i);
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
    public boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        d3f G = G(kg9Var.b());
        if (i >= 10000) {
            c3f I = d3f.I(i);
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
                l4f l4fVar = (l4f) arrayList.get(i);
                this.Q.a(Integer.valueOf(i), new ArrayList(this.H.subList(l4fVar.a, l4fVar.b + 1)));
                this.P = false;
            }
        }
    }

    public final d3f G(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.H;
            if (i < arrayList.size()) {
                return (d3f) arrayList.get(i);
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
                l4f l4fVar = (l4f) arrayList.get(i2);
                if (i >= l4fVar.a && i <= l4fVar.b) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public int I(int i) {
        return aje.u0(i, this.x);
    }

    public final boolean J(int i) {
        d3f G = G(i);
        d3f G2 = G(i + 1);
        if (G != null && !G.j && G2 != null && K(G2.a) == K(G.a)) {
            return true;
        }
        return false;
    }

    public final void L() {
        l4f l4fVar = this.N;
        if (l4fVar != null) {
            l4fVar.b = Math.max(0, this.H.size() - 1);
        }
    }

    public final int M() {
        ?? obj = new Object();
        this.N = obj;
        obj.a = this.H.size();
        l4f l4fVar = this.N;
        l4fVar.b = -1;
        ArrayList arrayList = this.L;
        arrayList.add(l4fVar);
        return arrayList.size() - 1;
    }

    public final boolean N(int i) {
        if (this.r) {
            kf9 kf9Var = this.d;
            if (kf9Var == null || !kf9Var.h1() || !kf9Var.getSectionsDrawBackground()) {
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
        kf9 kf9Var = this.d;
        if (kf9Var != null && kf9Var.g0()) {
            kf9Var.post(new dc8(this, z, (byte) 20));
        } else {
            Q(z);
        }
    }

    public final void P(kg9 kg9Var) {
        int i;
        View view = kg9Var.a;
        if (view instanceof tie) {
            ((tie) view).updateColors();
            Object tag = view.getTag(2131296712);
            int i2 = cke.b;
            if (N(kg9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i2)) {
                if (this.n) {
                    i = aje.b5;
                } else {
                    i = aje.X5;
                }
                view.setBackgroundColor(I(i));
            }
            view.setTag(2131296712, Integer.valueOf(i2));
        }
    }

    public final void Q(boolean z) {
        kf9 kf9Var = this.d;
        if (kf9Var == null || !kf9Var.g0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.H;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.M = null;
            this.K.clear();
            this.L.clear();
            w7f w7fVar = this.w;
            if (w7fVar != null) {
                w7fVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(kg9 kg9Var, boolean z) {
        if (kg9Var != null) {
            View view = kg9Var.a;
            int i = kg9Var.f;
            if (i >= 10000) {
                c3f I = d3f.I(i);
                if (I != null) {
                    I.a(this.d, view, G(kg9Var.b()));
                }
            } else if (i != 16) {
            } else {
                ((l99) view).setReorder(z);
            }
        }
    }

    public final void S() {
        kf9 kf9Var = this.d;
        if (kf9Var != null) {
            ArrayList arrayList = kf9Var.O2;
            if (arrayList == null) {
                kf9Var.O2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.K;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                l4f l4fVar = (l4f) obj;
                kf9Var.O2.add(Long.valueOf(nm.y2(l4fVar.a, l4fVar.b)));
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
        w7f w7fVar = this.w;
        if (w7fVar != null) {
            w7fVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        l4f l4fVar = this.M;
        if (l4fVar != null) {
            l4fVar.b = Math.max(0, (this.H.size() + (this.J ? 1 : 0)) - 1);
            l4f l4fVar2 = this.M;
            if (l4fVar2.a == l4fVar2.b) {
                this.K.remove(l4fVar2);
            }
            this.M = null;
        }
    }

    public final void V() {
        ?? obj = new Object();
        this.M = obj;
        obj.a = this.H.size() + (this.J ? 1 : 0);
        l4f l4fVar = this.M;
        l4fVar.b = -1;
        this.K.add(l4fVar);
    }

    @Override
    public final int b() {
        return this.H.size();
    }

    @Override
    public final int d(int i) {
        d3f G = G(i);
        if (G == null) {
            return 0;
        }
        return G.a;
    }

    @Override
    public void t(defpackage.kg9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o4f.t(kg9, int):void");
    }

    @Override
    public kg9 x(ViewGroup viewGroup, int i) {
        int i2;
        View frameLayout;
        kp4 zl5Var;
        View zl5Var2;
        View kx7Var;
        boolean z;
        int i3;
        int i4;
        float f;
        float f2;
        int i5;
        int i6;
        int i7;
        zl5 zl5Var3;
        boolean z2 = this.n;
        if (z2) {
            i2 = aje.b5;
        } else {
            i2 = aje.X5;
        }
        kf9 kf9Var = this.d;
        wie wieVar = this.x;
        Context context = this.e;
        if (i >= 10000) {
            c3f I = d3f.I(i);
            if (I != null) {
                zl5Var = I.d(context, kf9Var, this.f, wieVar);
            } else {
                zl5Var = new View(context);
            }
        } else {
            int i8 = 3;
            int i9 = 8;
            boolean z3 = true;
            switch (i) {
                case -5:
                    frameLayout = new FrameLayout(context);
                    frameLayout.setTag(-33024);
                    zl5Var = frameLayout;
                    break;
                case -4:
                case -1:
                    frameLayout = new am8(context, (byte) 26);
                    if (i == -4) {
                        frameLayout.setTag(-33024);
                    }
                    zl5Var = frameLayout;
                    break;
                case -3:
                    ?? frameLayout2 = new FrameLayout(context);
                    frameLayout2.a = 0;
                    zl5Var = frameLayout2;
                    break;
                case -2:
                    zl5Var = new am8(context, (byte) 27);
                    break;
                case 0:
                    if (z2) {
                        zl5Var = new zl5(this.e, aje.F6, 21, 15, 0, false, false, this.x);
                        break;
                    } else {
                        zl5Var = new zl5(context, wieVar);
                        break;
                    }
                case 1:
                    zl5Var2 = new zl5(this.e, aje.A6, 17, 15, false, this.x);
                    zl5Var = zl5Var2;
                    break;
                case 2:
                    zl5Var = new sse(context, wieVar);
                    break;
                case 3:
                    tfe tfeVar = new tfe(context, wieVar);
                    tfeVar.setCompactLayout(this.s);
                    zl5Var = tfeVar;
                    break;
                case 4:
                case 9:
                    xfe xfeVar = new xfe(context, wieVar);
                    if (i == 9) {
                        xfeVar.setDrawCheckRipple(true);
                        xfeVar.d(aje.a6, aje.I6, aje.J6, aje.K6, aje.L6);
                        xfeVar.setTypeface(nm.o());
                        xfeVar.setHeight(56);
                    }
                    zl5Var = xfeVar;
                    break;
                case 5:
                case 6:
                    if (i == 6) {
                        z = true;
                    } else {
                        z = false;
                    }
                    kx7Var = new kx7(21, 60, this.x, this.e, z);
                    zl5Var = kx7Var;
                    break;
                case 7:
                case 8:
                default:
                    zl5Var = new jge(context, wieVar);
                    break;
                case 10:
                    ?? frameLayout3 = new FrameLayout(context);
                    frameLayout3.f = 23;
                    TextView textView = new TextView(context);
                    frameLayout3.b = textView;
                    cke.X(textView, aje.A6, null);
                    vs8.x(textView, 1, 16.0f, 1, 1);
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
                    frameLayout3.addView(textView, nqh.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout3.c = textView2;
                    cke.X(textView2, aje.C6, null);
                    vs8.x(textView2, 1, 16.0f, 1, 1);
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
                    frameLayout3.addView(textView2, nqh.d(-2, -1.0f, i6 | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    frameLayout3.d = radioButton;
                    radioButton.setSize(nm.M(20.0f));
                    cke.O(radioButton, aje.a7, aje.b7, null);
                    if (!ki6.a0) {
                        i8 = 5;
                    }
                    frameLayout3.addView(radioButton, nqh.d(22, 22.0f, i8 | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    frameLayout3.b();
                    frameLayout3.setHorizontalPadding(21);
                    zl5Var = frameLayout3;
                    break;
                case 11:
                case 12:
                    if (i != 12) {
                        i8 = 0;
                    }
                    y5f y5fVar = new y5f(context, 6, i8, false);
                    y5fVar.setSelfAsSavedMessages(true);
                    zl5Var = y5fVar;
                    break;
                case 13:
                    zl5Var2 = new y5f(6, 0, null, this.e, false, true);
                    zl5Var = zl5Var2;
                    break;
                case 14:
                    zl5Var = new cva(context, wieVar);
                    break;
                case 15:
                    zl5Var = new eva(context, wieVar);
                    break;
                case 16:
                    if (this.Q == null) {
                        z3 = false;
                    }
                    zl5Var = new l99(wieVar, context, z3);
                    break;
                case 17:
                    zl5Var = new k99(context, wieVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.I == null) {
                        this.I = new mh0((wie) null);
                    }
                    kx7Var = new y9b(this.e, this.f, i - 18, this.I, this.h);
                    zl5Var = kx7Var;
                    break;
                case 24:
                    zl5Var = new wk1(context, wieVar);
                    break;
                case 25:
                    zl5Var = new xk1(context, wieVar);
                    break;
                case 26:
                    zl5 zl5Var4 = new zl5(this.e, aje.A6, 23, 20, 0, false, false, this.x);
                    zl5Var4.setTextSize(20.0f);
                    zl5Var3 = zl5Var4;
                    zl5Var = zl5Var3;
                    break;
                case 27:
                    bib bibVar = new bib(context, wieVar);
                    bibVar.d(false, false);
                    zl5Var = bibVar;
                    break;
                case 28:
                    frameLayout = new View(context);
                    frameLayout.setTag(-33024);
                    zl5Var = frameLayout;
                    break;
                case 29:
                    zl5Var = new c61(context, wieVar);
                    break;
                case 30:
                    zl5Var = new yge(context, wieVar);
                    break;
                case 31:
                    if (kf9Var != null && kf9Var.h1()) {
                        id5 id5Var = new id5(28, wieVar, context);
                        id5Var.setNoBackground(true);
                        zl5Var = id5Var;
                        break;
                    } else {
                        zl5Var = new id5(context, wieVar);
                        break;
                    }
                    break;
                case 32:
                    zl5Var = new t39(context, null);
                    break;
                case 33:
                    zl5Var = new xi3(context, true);
                    break;
                case 34:
                    kp4 kp4Var = new kp4(context, wieVar);
                    kp4Var.setIsSingleCell(true);
                    zl5Var = kp4Var;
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
                        ni2 ni2Var = new ni2(i7, 21, this.x, this.e, true);
                        ni2Var.getCheckBoxRound().b(aje.P6, aje.a7, aje.e7);
                        zl5Var3 = ni2Var;
                        zl5Var = zl5Var3;
                        break;
                    }
                    i7 = i9;
                    ni2 ni2Var2 = new ni2(i7, 21, this.x, this.e, true);
                    ni2Var2.getCheckBoxRound().b(aje.P6, aje.a7, aje.e7);
                    zl5Var3 = ni2Var2;
                    zl5Var = zl5Var3;
                case 38:
                    zl5Var = new fn2(context, wieVar);
                    break;
                case 39:
                case 40:
                    zl5Var = new wfe(context);
                    break;
                case 42:
                    zl5Var3 = new zl5(this.e, aje.F6, 21, 15, 0, false, true, this.x);
                    zl5Var = zl5Var3;
                    break;
                case 43:
                    zl5Var = new rhe(0, wieVar, context);
                    break;
                case 44:
                    zl5Var = new va9(context, false);
                    break;
            }
        }
        if (N(i)) {
            cke.h(i2, this.S, zl5Var);
        }
        return new kg9(zl5Var);
    }

    @Override
    public void y(kg9 kg9Var) {
        R(kg9Var, this.R);
        P(kg9Var);
    }
}
