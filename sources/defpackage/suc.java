package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.RadioButton;
public class suc extends oa {
    public ii0 I;
    public puc M;
    public puc N;
    public int O;
    public boolean P;
    public dyc Q;
    public boolean R;
    public final uo9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public dyc w;
    public final h8c x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList H = new ArrayList();
    public boolean J = false;
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final af S = new af(this, (byte) 5);

    public suc(uo9 uo9Var, Context context, int i, int i2, boolean z, dyc dycVar, h8c h8cVar) {
        this.d = uo9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = dycVar;
        this.x = h8cVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i >= 10000) {
            gtc I = htc.I(i);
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
    public boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        htc G = G(vp9Var.b());
        if (i >= 10000) {
            gtc I = htc.I(i);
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
                puc pucVar = (puc) arrayList.get(i);
                this.Q.a(Integer.valueOf(i), new ArrayList(this.H.subList(pucVar.a, pucVar.b + 1)));
                this.P = false;
            }
        }
    }

    public final htc G(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.H;
            if (i < arrayList.size()) {
                return (htc) arrayList.get(i);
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
                puc pucVar = (puc) arrayList.get(i2);
                if (i >= pucVar.a && i <= pucVar.b) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public int I(int i) {
        return l8c.u0(i, this.x);
    }

    public final boolean J(int i) {
        htc G = G(i);
        htc G2 = G(i + 1);
        if (G != null && !G.j && G2 != null && K(G2.a) == K(G.a)) {
            return true;
        }
        return false;
    }

    public final void L() {
        puc pucVar = this.N;
        if (pucVar != null) {
            pucVar.b = Math.max(0, this.H.size() - 1);
        }
    }

    public final int M() {
        ?? obj = new Object();
        this.N = obj;
        obj.a = this.H.size();
        puc pucVar = this.N;
        pucVar.b = -1;
        ArrayList arrayList = this.L;
        arrayList.add(pucVar);
        return arrayList.size() - 1;
    }

    public final boolean N(int i) {
        if (this.r) {
            uo9 uo9Var = this.d;
            if (uo9Var == null || !uo9Var.h1() || !uo9Var.getSectionsDrawBackground()) {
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
        uo9 uo9Var = this.d;
        if (uo9Var != null && uo9Var.g0()) {
            uo9Var.post(new ad8((byte) 21, this, z));
        } else {
            Q(z);
        }
    }

    public final void P(vp9 vp9Var) {
        int i;
        View view = vp9Var.a;
        if (view instanceof e8c) {
            ((e8c) view).updateColors();
            Object tag = view.getTag(2131296712);
            int i2 = n9c.b;
            if (N(vp9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i2)) {
                if (this.n) {
                    i = l8c.b5;
                } else {
                    i = l8c.X5;
                }
                view.setBackgroundColor(I(i));
            }
            view.setTag(2131296712, Integer.valueOf(i2));
        }
    }

    public final void Q(boolean z) {
        uo9 uo9Var = this.d;
        if (uo9Var == null || !uo9Var.g0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.H;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.M = null;
            this.K.clear();
            this.L.clear();
            dyc dycVar = this.w;
            if (dycVar != null) {
                dycVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(vp9 vp9Var, boolean z) {
        if (vp9Var != null) {
            View view = vp9Var.a;
            int i = vp9Var.f;
            if (i >= 10000) {
                gtc I = htc.I(i);
                if (I != null) {
                    I.a(this.d, view, G(vp9Var.b()));
                }
            } else if (i != 16) {
            } else {
                ((qi9) view).setReorder(z);
            }
        }
    }

    public final void S() {
        uo9 uo9Var = this.d;
        if (uo9Var != null) {
            ArrayList arrayList = uo9Var.O2;
            if (arrayList == null) {
                uo9Var.O2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.K;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                puc pucVar = (puc) obj;
                uo9Var.O2.add(Long.valueOf(cn.y2(pucVar.a, pucVar.b)));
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
        dyc dycVar = this.w;
        if (dycVar != null) {
            dycVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        puc pucVar = this.M;
        if (pucVar != null) {
            pucVar.b = Math.max(0, (this.H.size() + (this.J ? 1 : 0)) - 1);
            puc pucVar2 = this.M;
            if (pucVar2.a == pucVar2.b) {
                this.K.remove(pucVar2);
            }
            this.M = null;
        }
    }

    public final void V() {
        ?? obj = new Object();
        this.M = obj;
        obj.a = this.H.size() + (this.J ? 1 : 0);
        puc pucVar = this.M;
        pucVar.b = -1;
        this.K.add(pucVar);
    }

    @Override
    public final int b() {
        return this.H.size();
    }

    @Override
    public final int d(int i) {
        htc G = G(i);
        if (G == null) {
            return 0;
        }
        return G.a;
    }

    @Override
    public void t(defpackage.vp9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.suc.t(vp9, int):void");
    }

    @Override
    public vp9 x(ViewGroup viewGroup, int i) {
        int i2;
        View frameLayout;
        pt4 xr5Var;
        View xr5Var2;
        View u48Var;
        boolean z;
        int i3;
        int i4;
        float f;
        float f2;
        int i5;
        int i6;
        int i7;
        xr5 xr5Var3;
        boolean z2 = this.n;
        if (z2) {
            i2 = l8c.b5;
        } else {
            i2 = l8c.X5;
        }
        uo9 uo9Var = this.d;
        h8c h8cVar = this.x;
        Context context = this.e;
        if (i >= 10000) {
            gtc I = htc.I(i);
            if (I != null) {
                xr5Var = I.d(context, uo9Var, this.f, h8cVar);
            } else {
                xr5Var = new View(context);
            }
        } else {
            int i8 = 3;
            int i9 = 8;
            boolean z3 = true;
            switch (i) {
                case -5:
                    frameLayout = new FrameLayout(context);
                    frameLayout.setTag(-33024);
                    xr5Var = frameLayout;
                    break;
                case -4:
                case -1:
                    frameLayout = new p89(context, (byte) 19);
                    if (i == -4) {
                        frameLayout.setTag(-33024);
                    }
                    xr5Var = frameLayout;
                    break;
                case -3:
                    ?? frameLayout2 = new FrameLayout(context);
                    frameLayout2.a = 0;
                    xr5Var = frameLayout2;
                    break;
                case -2:
                    xr5Var = new p89(context, (byte) 20);
                    break;
                case 0:
                    if (z2) {
                        xr5Var = new xr5(this.e, l8c.F6, 21, 15, 0, false, false, this.x);
                        break;
                    } else {
                        xr5Var = new xr5(context, h8cVar);
                        break;
                    }
                case 1:
                    xr5Var2 = new xr5(this.e, l8c.A6, 17, 15, false, this.x);
                    xr5Var = xr5Var2;
                    break;
                case 2:
                    xr5Var = new pic(context, h8cVar);
                    break;
                case 3:
                    c5c c5cVar = new c5c(context, h8cVar);
                    c5cVar.setCompactLayout(this.s);
                    xr5Var = c5cVar;
                    break;
                case 4:
                case 9:
                    g5c g5cVar = new g5c(context, h8cVar);
                    if (i == 9) {
                        g5cVar.setDrawCheckRipple(true);
                        g5cVar.d(l8c.a6, l8c.I6, l8c.J6, l8c.K6, l8c.L6);
                        g5cVar.setTypeface(cn.o());
                        g5cVar.setHeight(56);
                    }
                    xr5Var = g5cVar;
                    break;
                case 5:
                case 6:
                    if (i == 6) {
                        z = true;
                    } else {
                        z = false;
                    }
                    u48Var = new u48(21, 60, this.x, this.e, z);
                    xr5Var = u48Var;
                    break;
                case 7:
                case 8:
                default:
                    xr5Var = new s5c(context, h8cVar);
                    break;
                case 10:
                    ?? frameLayout3 = new FrameLayout(context);
                    frameLayout3.f = 23;
                    TextView textView = new TextView(context);
                    frameLayout3.b = textView;
                    n9c.X(textView, l8c.A6, null);
                    j19.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    if (xo6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView.setGravity(i3 | 16);
                    boolean z4 = xo6.a0;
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
                    frameLayout3.addView(textView, mgf.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout3.c = textView2;
                    n9c.X(textView2, l8c.C6, null);
                    j19.x(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    if (xo6.a0) {
                        i5 = 3;
                    } else {
                        i5 = 5;
                    }
                    textView2.setGravity(i5 | 16);
                    textView2.setVisibility(8);
                    if (xo6.a0) {
                        i6 = 3;
                    } else {
                        i6 = 5;
                    }
                    frameLayout3.addView(textView2, mgf.d(-2, -1.0f, i6 | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    frameLayout3.d = radioButton;
                    radioButton.setSize(cn.M(20.0f));
                    n9c.O(radioButton, l8c.a7, l8c.b7, null);
                    if (!xo6.a0) {
                        i8 = 5;
                    }
                    frameLayout3.addView(radioButton, mgf.d(22, 22.0f, i8 | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    frameLayout3.b();
                    frameLayout3.setHorizontalPadding(21);
                    xr5Var = frameLayout3;
                    break;
                case 11:
                case 12:
                    if (i != 12) {
                        i8 = 0;
                    }
                    ewc ewcVar = new ewc(context, 6, i8, false);
                    ewcVar.setSelfAsSavedMessages(true);
                    xr5Var = ewcVar;
                    break;
                case 13:
                    xr5Var2 = new ewc(6, 0, null, this.e, false, true);
                    xr5Var = xr5Var2;
                    break;
                case 14:
                    xr5Var = new l6b(context, h8cVar);
                    break;
                case 15:
                    xr5Var = new n6b(context, h8cVar);
                    break;
                case 16:
                    if (this.Q == null) {
                        z3 = false;
                    }
                    xr5Var = new qi9(h8cVar, context, z3);
                    break;
                case 17:
                    xr5Var = new pi9(context, h8cVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.I == null) {
                        this.I = new ii0((h8c) null);
                    }
                    u48Var = new klb(this.e, this.f, i - 18, this.I, this.h);
                    xr5Var = u48Var;
                    break;
                case 24:
                    xr5Var = new nm1(context, h8cVar);
                    break;
                case 25:
                    xr5Var = new om1(context, h8cVar);
                    break;
                case 26:
                    xr5 xr5Var4 = new xr5(this.e, l8c.A6, 23, 20, 0, false, false, this.x);
                    xr5Var4.setTextSize(20.0f);
                    xr5Var3 = xr5Var4;
                    xr5Var = xr5Var3;
                    break;
                case 27:
                    vtb vtbVar = new vtb(context, h8cVar);
                    vtbVar.d(false, false);
                    xr5Var = vtbVar;
                    break;
                case 28:
                    frameLayout = new View(context);
                    frameLayout.setTag(-33024);
                    xr5Var = frameLayout;
                    break;
                case 29:
                    xr5Var = new l71(context, h8cVar);
                    break;
                case 30:
                    xr5Var = new i6c(context, h8cVar);
                    break;
                case 31:
                    if (uo9Var != null && uo9Var.h1()) {
                        vh5 vh5Var = new vh5(28, h8cVar, context);
                        vh5Var.setNoBackground(true);
                        xr5Var = vh5Var;
                        break;
                    } else {
                        xr5Var = new vh5(context, h8cVar);
                        break;
                    }
                    break;
                case 32:
                    xr5Var = new tc9(context, null);
                    break;
                case 33:
                    xr5Var = new cm3(context, true);
                    break;
                case 34:
                    pt4 pt4Var = new pt4(context, h8cVar);
                    pt4Var.setIsSingleCell(true);
                    xr5Var = pt4Var;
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
                        jl2 jl2Var = new jl2(i7, 21, this.x, this.e, true);
                        jl2Var.getCheckBoxRound().b(l8c.P6, l8c.a7, l8c.e7);
                        xr5Var3 = jl2Var;
                        xr5Var = xr5Var3;
                        break;
                    }
                    i7 = i9;
                    jl2 jl2Var2 = new jl2(i7, 21, this.x, this.e, true);
                    jl2Var2.getCheckBoxRound().b(l8c.P6, l8c.a7, l8c.e7);
                    xr5Var3 = jl2Var2;
                    xr5Var = xr5Var3;
                case 38:
                    xr5Var = new cq2(context, h8cVar);
                    break;
                case 39:
                case 40:
                    xr5Var = new f5c(context);
                    break;
                case 42:
                    xr5Var3 = new xr5(this.e, l8c.F6, 21, 15, 0, false, true, this.x);
                    xr5Var = xr5Var3;
                    break;
                case 43:
                    xr5Var = new b7c(0, h8cVar, context);
                    break;
                case 44:
                    xr5Var = new bk9(context, false);
                    break;
            }
        }
        if (N(i)) {
            n9c.h(i2, this.S, xr5Var);
        }
        return new vp9(xr5Var);
    }

    @Override
    public void y(vp9 vp9Var) {
        R(vp9Var, this.R);
        P(vp9Var);
    }
}
