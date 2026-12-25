package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.RadioButton;
public class jtc extends oa {
    public ii0 I;
    public gtc M;
    public gtc N;
    public int O;
    public boolean P;
    public vwc Q;
    public boolean R;
    public final un9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public vwc w;
    public final z6c x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList H = new ArrayList();
    public boolean J = false;
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final af S = new af(this, (byte) 5);

    public jtc(un9 un9Var, Context context, int i, int i2, boolean z, vwc vwcVar, z6c z6cVar) {
        this.d = un9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = vwcVar;
        this.x = z6cVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i >= 10000) {
            xrc I = yrc.I(i);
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
    public boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        yrc G = G(vo9Var.b());
        if (i >= 10000) {
            xrc I = yrc.I(i);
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
                gtc gtcVar = (gtc) arrayList.get(i);
                this.Q.a(Integer.valueOf(i), new ArrayList(this.H.subList(gtcVar.a, gtcVar.b + 1)));
                this.P = false;
            }
        }
    }

    public final yrc G(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.H;
            if (i < arrayList.size()) {
                return (yrc) arrayList.get(i);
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
                gtc gtcVar = (gtc) arrayList.get(i2);
                if (i >= gtcVar.a && i <= gtcVar.b) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public int I(int i) {
        return d7c.u0(i, this.x);
    }

    public final boolean J(int i) {
        yrc G = G(i);
        yrc G2 = G(i + 1);
        if (G != null && !G.j && G2 != null && K(G2.a) == K(G.a)) {
            return true;
        }
        return false;
    }

    public final void L() {
        gtc gtcVar = this.N;
        if (gtcVar != null) {
            gtcVar.b = Math.max(0, this.H.size() - 1);
        }
    }

    public final int M() {
        ?? obj = new Object();
        this.N = obj;
        obj.a = this.H.size();
        gtc gtcVar = this.N;
        gtcVar.b = -1;
        ArrayList arrayList = this.L;
        arrayList.add(gtcVar);
        return arrayList.size() - 1;
    }

    public final boolean N(int i) {
        if (this.r) {
            un9 un9Var = this.d;
            if (un9Var == null || !un9Var.h1() || !un9Var.getSectionsDrawBackground()) {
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
        un9 un9Var = this.d;
        if (un9Var != null && un9Var.g0()) {
            un9Var.post(new mj8((byte) 20, this, z));
        } else {
            Q(z);
        }
    }

    public final void P(vo9 vo9Var) {
        int i;
        View view = vo9Var.a;
        if (view instanceof w6c) {
            ((w6c) view).updateColors();
            Object tag = view.getTag(2131296712);
            int i2 = f8c.b;
            if (N(vo9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i2)) {
                if (this.n) {
                    i = d7c.b5;
                } else {
                    i = d7c.X5;
                }
                view.setBackgroundColor(I(i));
            }
            view.setTag(2131296712, Integer.valueOf(i2));
        }
    }

    public final void Q(boolean z) {
        un9 un9Var = this.d;
        if (un9Var == null || !un9Var.g0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.H;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.M = null;
            this.K.clear();
            this.L.clear();
            vwc vwcVar = this.w;
            if (vwcVar != null) {
                vwcVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(vo9 vo9Var, boolean z) {
        if (vo9Var != null) {
            View view = vo9Var.a;
            int i = vo9Var.f;
            if (i >= 10000) {
                xrc I = yrc.I(i);
                if (I != null) {
                    I.a(this.d, view, G(vo9Var.b()));
                }
            } else if (i != 16) {
            } else {
                ((qh9) view).setReorder(z);
            }
        }
    }

    public final void S() {
        un9 un9Var = this.d;
        if (un9Var != null) {
            ArrayList arrayList = un9Var.O2;
            if (arrayList == null) {
                un9Var.O2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.K;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                gtc gtcVar = (gtc) obj;
                un9Var.O2.add(Long.valueOf(cn.y2(gtcVar.a, gtcVar.b)));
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
        vwc vwcVar = this.w;
        if (vwcVar != null) {
            vwcVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        gtc gtcVar = this.M;
        if (gtcVar != null) {
            gtcVar.b = Math.max(0, (this.H.size() + (this.J ? 1 : 0)) - 1);
            gtc gtcVar2 = this.M;
            if (gtcVar2.a == gtcVar2.b) {
                this.K.remove(gtcVar2);
            }
            this.M = null;
        }
    }

    public final void V() {
        ?? obj = new Object();
        this.M = obj;
        obj.a = this.H.size() + (this.J ? 1 : 0);
        gtc gtcVar = this.M;
        gtcVar.b = -1;
        this.K.add(gtcVar);
    }

    @Override
    public final int b() {
        return this.H.size();
    }

    @Override
    public final int d(int i) {
        yrc G = G(i);
        if (G == null) {
            return 0;
        }
        return G.a;
    }

    @Override
    public void t(defpackage.vo9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jtc.t(vo9, int):void");
    }

    @Override
    public vo9 x(ViewGroup viewGroup, int i) {
        int i2;
        View frameLayout;
        nt4 tr5Var;
        View tr5Var2;
        View g48Var;
        boolean z;
        int i3;
        int i4;
        float f;
        float f2;
        int i5;
        int i6;
        int i7;
        tr5 tr5Var3;
        boolean z2 = this.n;
        if (z2) {
            i2 = d7c.b5;
        } else {
            i2 = d7c.X5;
        }
        un9 un9Var = this.d;
        z6c z6cVar = this.x;
        Context context = this.e;
        if (i >= 10000) {
            xrc I = yrc.I(i);
            if (I != null) {
                tr5Var = I.d(context, un9Var, this.f, z6cVar);
            } else {
                tr5Var = new View(context);
            }
        } else {
            int i8 = 3;
            int i9 = 8;
            boolean z3 = true;
            switch (i) {
                case -5:
                    frameLayout = new FrameLayout(context);
                    frameLayout.setTag(-33024);
                    tr5Var = frameLayout;
                    break;
                case -4:
                case -1:
                    frameLayout = new s79(context, (byte) 19);
                    if (i == -4) {
                        frameLayout.setTag(-33024);
                    }
                    tr5Var = frameLayout;
                    break;
                case -3:
                    ?? frameLayout2 = new FrameLayout(context);
                    frameLayout2.a = 0;
                    tr5Var = frameLayout2;
                    break;
                case -2:
                    tr5Var = new s79(context, (byte) 20);
                    break;
                case 0:
                    if (z2) {
                        tr5Var = new tr5(this.e, d7c.F6, 21, 15, 0, false, false, this.x);
                        break;
                    } else {
                        tr5Var = new tr5(context, z6cVar);
                        break;
                    }
                case 1:
                    tr5Var2 = new tr5(this.e, d7c.A6, 17, 15, false, this.x);
                    tr5Var = tr5Var2;
                    break;
                case 2:
                    tr5Var = new fhc(context, z6cVar);
                    break;
                case 3:
                    w3c w3cVar = new w3c(context, z6cVar);
                    w3cVar.setCompactLayout(this.s);
                    tr5Var = w3cVar;
                    break;
                case 4:
                case 9:
                    a4c a4cVar = new a4c(context, z6cVar);
                    if (i == 9) {
                        a4cVar.setDrawCheckRipple(true);
                        a4cVar.d(d7c.a6, d7c.I6, d7c.J6, d7c.K6, d7c.L6);
                        a4cVar.setTypeface(cn.o());
                        a4cVar.setHeight(56);
                    }
                    tr5Var = a4cVar;
                    break;
                case 5:
                case 6:
                    if (i == 6) {
                        z = true;
                    } else {
                        z = false;
                    }
                    g48Var = new g48(21, 60, this.x, this.e, z);
                    tr5Var = g48Var;
                    break;
                case 7:
                case 8:
                default:
                    tr5Var = new m4c(context, z6cVar);
                    break;
                case 10:
                    ?? frameLayout3 = new FrameLayout(context);
                    frameLayout3.f = 23;
                    TextView textView = new TextView(context);
                    frameLayout3.b = textView;
                    f8c.X(textView, d7c.A6, null);
                    k09.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    if (uo6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView.setGravity(i3 | 16);
                    boolean z4 = uo6.a0;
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
                    frameLayout3.addView(textView, eff.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout3.c = textView2;
                    f8c.X(textView2, d7c.C6, null);
                    k09.x(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    if (uo6.a0) {
                        i5 = 3;
                    } else {
                        i5 = 5;
                    }
                    textView2.setGravity(i5 | 16);
                    textView2.setVisibility(8);
                    if (uo6.a0) {
                        i6 = 3;
                    } else {
                        i6 = 5;
                    }
                    frameLayout3.addView(textView2, eff.d(-2, -1.0f, i6 | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    frameLayout3.d = radioButton;
                    radioButton.setSize(cn.M(20.0f));
                    f8c.O(radioButton, d7c.a7, d7c.b7, null);
                    if (!uo6.a0) {
                        i8 = 5;
                    }
                    frameLayout3.addView(radioButton, eff.d(22, 22.0f, i8 | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    frameLayout3.b();
                    frameLayout3.setHorizontalPadding(21);
                    tr5Var = frameLayout3;
                    break;
                case 11:
                case 12:
                    if (i != 12) {
                        i8 = 0;
                    }
                    vuc vucVar = new vuc(context, 6, i8, false);
                    vucVar.setSelfAsSavedMessages(true);
                    tr5Var = vucVar;
                    break;
                case 13:
                    tr5Var2 = new vuc(6, 0, null, this.e, false, true);
                    tr5Var = tr5Var2;
                    break;
                case 14:
                    tr5Var = new m5b(context, z6cVar);
                    break;
                case 15:
                    tr5Var = new o5b(context, z6cVar);
                    break;
                case 16:
                    if (this.Q == null) {
                        z3 = false;
                    }
                    tr5Var = new qh9(z6cVar, context, z3);
                    break;
                case 17:
                    tr5Var = new ph9(context, z6cVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.I == null) {
                        this.I = new ii0((z6c) null);
                    }
                    g48Var = new lkb(this.e, this.f, i - 18, this.I, this.h);
                    tr5Var = g48Var;
                    break;
                case 24:
                    tr5Var = new lm1(context, z6cVar);
                    break;
                case 25:
                    tr5Var = new mm1(context, z6cVar);
                    break;
                case 26:
                    tr5 tr5Var4 = new tr5(this.e, d7c.A6, 23, 20, 0, false, false, this.x);
                    tr5Var4.setTextSize(20.0f);
                    tr5Var3 = tr5Var4;
                    tr5Var = tr5Var3;
                    break;
                case 27:
                    xsb xsbVar = new xsb(context, z6cVar);
                    xsbVar.d(false, false);
                    tr5Var = xsbVar;
                    break;
                case 28:
                    frameLayout = new View(context);
                    frameLayout.setTag(-33024);
                    tr5Var = frameLayout;
                    break;
                case 29:
                    tr5Var = new j71(context, z6cVar);
                    break;
                case 30:
                    tr5Var = new b5c(context, z6cVar);
                    break;
                case 31:
                    if (un9Var != null && un9Var.h1()) {
                        rh5 rh5Var = new rh5(28, z6cVar, context);
                        rh5Var.setNoBackground(true);
                        tr5Var = rh5Var;
                        break;
                    } else {
                        tr5Var = new rh5(context, z6cVar);
                        break;
                    }
                    break;
                case 32:
                    tr5Var = new ub9(context, null);
                    break;
                case 33:
                    tr5Var = new am3(context, true);
                    break;
                case 34:
                    nt4 nt4Var = new nt4(context, z6cVar);
                    nt4Var.setIsSingleCell(true);
                    tr5Var = nt4Var;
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
                        hl2 hl2Var = new hl2(i7, 21, this.x, this.e, true);
                        hl2Var.getCheckBoxRound().b(d7c.P6, d7c.a7, d7c.e7);
                        tr5Var3 = hl2Var;
                        tr5Var = tr5Var3;
                        break;
                    }
                    i7 = i9;
                    hl2 hl2Var2 = new hl2(i7, 21, this.x, this.e, true);
                    hl2Var2.getCheckBoxRound().b(d7c.P6, d7c.a7, d7c.e7);
                    tr5Var3 = hl2Var2;
                    tr5Var = tr5Var3;
                case 38:
                    tr5Var = new aq2(context, z6cVar);
                    break;
                case 39:
                case 40:
                    tr5Var = new z3c(context);
                    break;
                case 42:
                    tr5Var3 = new tr5(this.e, d7c.F6, 21, 15, 0, false, true, this.x);
                    tr5Var = tr5Var3;
                    break;
                case 43:
                    tr5Var = new u5c(0, z6cVar, context);
                    break;
                case 44:
                    tr5Var = new bj9(context, false);
                    break;
            }
        }
        if (N(i)) {
            f8c.h(i2, this.S, tr5Var);
        }
        return new vo9(tr5Var);
    }

    @Override
    public void y(vo9 vo9Var) {
        R(vo9Var, this.R);
        P(vo9Var);
    }
}
