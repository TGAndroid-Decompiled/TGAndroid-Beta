package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.RadioButton;
public class kgf extends oa {
    public gh0 I;
    public hgf M;
    public hgf N;
    public int O;
    public boolean P;
    public rjf Q;
    public boolean R;
    public final rb9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public rjf w;
    public final wue x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList H = new ArrayList();
    public boolean J = false;
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final xe S = new xe(this, (byte) 5);

    public kgf(rb9 rb9Var, Context context, int i, int i2, boolean z, rjf rjfVar, wue wueVar) {
        this.d = rb9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = rjfVar;
        this.x = wueVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i >= 10000) {
            zef I = aff.I(i);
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
    public boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        aff G = G(rc9Var.b());
        if (i >= 10000) {
            zef I = aff.I(i);
            if (I == null || !I.f()) {
                return false;
            }
        } else if (i != 3 && i != 5 && i != 6 && i != 30 && i != 4 && i != 10 && i != 44 && i != 11 && i != 12 && i != 17 && i != 16 && i != 29 && i != 27 && i != 32 && i != 33 && i != 35 && i != 36 && i != 37 && i != 41 && i != 39 && i != 40 && i != 38) {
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
                hgf hgfVar = (hgf) arrayList.get(i);
                this.Q.a(Integer.valueOf(i), new ArrayList(this.H.subList(hgfVar.a, hgfVar.b + 1)));
                this.P = false;
            }
        }
    }

    public final aff G(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.H;
            if (i < arrayList.size()) {
                return (aff) arrayList.get(i);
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
                hgf hgfVar = (hgf) arrayList.get(i2);
                if (i >= hgfVar.a && i <= hgfVar.b) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public int I(int i) {
        return ave.u0(i, this.x);
    }

    public final boolean J(int i) {
        aff G = G(i);
        aff G2 = G(i + 1);
        if (G != null && !G.j && G2 != null && K(G2.a) == K(G.a)) {
            return true;
        }
        return false;
    }

    public final void L() {
        hgf hgfVar = this.N;
        if (hgfVar != null) {
            hgfVar.b = Math.max(0, this.H.size() - 1);
        }
    }

    public final int M() {
        ?? obj = new Object();
        this.N = obj;
        obj.a = this.H.size();
        hgf hgfVar = this.N;
        hgfVar.b = -1;
        ArrayList arrayList = this.L;
        arrayList.add(hgfVar);
        return arrayList.size() - 1;
    }

    public final boolean N(int i) {
        if (this.r) {
            rb9 rb9Var = this.d;
            if (rb9Var == null || !rb9Var.h1() || !rb9Var.getSectionsDrawBackground()) {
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
                        case 25:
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
        rb9 rb9Var = this.d;
        if (rb9Var != null && rb9Var.g0()) {
            rb9Var.post(new xw7(this, z, (byte) 22));
        } else {
            Q(z);
        }
    }

    public final void P(rc9 rc9Var) {
        int i;
        View view = rc9Var.a;
        if (view instanceof tue) {
            ((tue) view).updateColors();
            Object tag = view.getTag(2131296712);
            int i2 = bwe.b;
            if (N(rc9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i2)) {
                if (this.n) {
                    i = ave.b5;
                } else {
                    i = ave.X5;
                }
                view.setBackgroundColor(I(i));
            }
            view.setTag(2131296712, Integer.valueOf(i2));
        }
    }

    public final void Q(boolean z) {
        rb9 rb9Var = this.d;
        if (rb9Var == null || !rb9Var.g0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.H;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.M = null;
            this.K.clear();
            this.L.clear();
            rjf rjfVar = this.w;
            if (rjfVar != null) {
                rjfVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(rc9 rc9Var, boolean z) {
        if (rc9Var != null) {
            View view = rc9Var.a;
            int i = rc9Var.f;
            if (i >= 10000) {
                zef I = aff.I(i);
                if (I != null) {
                    I.a(this.d, view, G(rc9Var.b()));
                }
            } else if (i != 16) {
            } else {
                ((x59) view).setReorder(z);
            }
        }
    }

    public final void S() {
        rb9 rb9Var = this.d;
        if (rb9Var != null) {
            ArrayList arrayList = rb9Var.O2;
            if (arrayList == null) {
                rb9Var.O2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.K;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                hgf hgfVar = (hgf) obj;
                rb9Var.O2.add(Long.valueOf(pm.y2(hgfVar.a, hgfVar.b)));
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
        rjf rjfVar = this.w;
        if (rjfVar != null) {
            rjfVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        hgf hgfVar = this.M;
        if (hgfVar != null) {
            hgfVar.b = Math.max(0, (this.H.size() + (this.J ? 1 : 0)) - 1);
            hgf hgfVar2 = this.M;
            if (hgfVar2.a == hgfVar2.b) {
                this.K.remove(hgfVar2);
            }
            this.M = null;
        }
    }

    public final void V() {
        ?? obj = new Object();
        this.M = obj;
        obj.a = this.H.size() + (this.J ? 1 : 0);
        hgf hgfVar = this.M;
        hgfVar.b = -1;
        this.K.add(hgfVar);
    }

    @Override
    public final int b() {
        return this.H.size();
    }

    @Override
    public final int d(int i) {
        aff G = G(i);
        if (G == null) {
            return 0;
        }
        return G.a;
    }

    @Override
    public void t(defpackage.rc9 r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kgf.t(rc9, int):void");
    }

    @Override
    public rc9 x(ViewGroup viewGroup, int i) {
        int i2;
        View frameLayout;
        zm4 xi5Var;
        View xi5Var2;
        View iu7Var;
        boolean z;
        int i3;
        int i4;
        float f;
        float f2;
        int i5;
        int i6;
        int i7;
        xi5 xi5Var3;
        boolean z2 = this.n;
        if (z2) {
            i2 = ave.b5;
        } else {
            i2 = ave.X5;
        }
        rb9 rb9Var = this.d;
        wue wueVar = this.x;
        Context context = this.e;
        if (i >= 10000) {
            zef I = aff.I(i);
            if (I != null) {
                xi5Var = I.d(context, rb9Var, this.f, wueVar);
            } else {
                xi5Var = new View(context);
            }
        } else {
            int i8 = 3;
            int i9 = 8;
            boolean z3 = true;
            switch (i) {
                case -5:
                    frameLayout = new FrameLayout(context);
                    frameLayout.setTag(-33024);
                    xi5Var = frameLayout;
                    break;
                case -4:
                case -1:
                    frameLayout = new yi8(context, (byte) 26);
                    if (i == -4) {
                        frameLayout.setTag(-33024);
                    }
                    xi5Var = frameLayout;
                    break;
                case -3:
                    ?? frameLayout2 = new FrameLayout(context);
                    frameLayout2.a = 0;
                    xi5Var = frameLayout2;
                    break;
                case -2:
                    xi5Var = new yi8(context, (byte) 27);
                    break;
                case 0:
                    if (z2) {
                        xi5Var = new xi5(this.e, ave.F6, 21, 15, 0, false, false, this.x);
                        break;
                    } else {
                        xi5Var = new xi5(context, wueVar);
                        break;
                    }
                case 1:
                    xi5Var2 = new xi5(this.e, ave.A6, 17, 15, false, this.x);
                    xi5Var = xi5Var2;
                    break;
                case 2:
                    xi5Var = new q4f(context, wueVar);
                    break;
                case 3:
                    rre rreVar = new rre(context, wueVar);
                    rreVar.setCompactLayout(this.s);
                    xi5Var = rreVar;
                    break;
                case 4:
                case 9:
                    vre vreVar = new vre(context, wueVar);
                    if (i == 9) {
                        vreVar.setDrawCheckRipple(true);
                        vreVar.d(ave.a6, ave.I6, ave.J6, ave.K6, ave.L6);
                        vreVar.setTypeface(pm.o());
                        vreVar.setHeight(56);
                    }
                    xi5Var = vreVar;
                    break;
                case 5:
                case 6:
                    if (i == 6) {
                        z = true;
                    } else {
                        z = false;
                    }
                    iu7Var = new iu7(21, 60, this.x, this.e, z);
                    xi5Var = iu7Var;
                    break;
                case 7:
                case 8:
                case 25:
                default:
                    xi5Var = new hse(context, wueVar);
                    break;
                case 10:
                    ?? frameLayout3 = new FrameLayout(context);
                    frameLayout3.f = 23;
                    TextView textView = new TextView(context);
                    frameLayout3.b = textView;
                    bwe.X(textView, ave.A6, null);
                    qp8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    if (rf6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView.setGravity(i3 | 16);
                    boolean z4 = rf6.a0;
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
                    frameLayout3.addView(textView, g2i.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout3.c = textView2;
                    bwe.X(textView2, ave.C6, null);
                    qp8.x(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    if (rf6.a0) {
                        i5 = 3;
                    } else {
                        i5 = 5;
                    }
                    textView2.setGravity(i5 | 16);
                    textView2.setVisibility(8);
                    if (rf6.a0) {
                        i6 = 3;
                    } else {
                        i6 = 5;
                    }
                    frameLayout3.addView(textView2, g2i.d(-2, -1.0f, i6 | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    frameLayout3.d = radioButton;
                    radioButton.setSize(pm.M(20.0f));
                    bwe.O(radioButton, ave.a7, ave.b7, null);
                    if (!rf6.a0) {
                        i8 = 5;
                    }
                    frameLayout3.addView(radioButton, g2i.d(22, 22.0f, i8 | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    frameLayout3.b();
                    frameLayout3.setHorizontalPadding(21);
                    xi5Var = frameLayout3;
                    break;
                case 11:
                case 12:
                    if (i != 12) {
                        i8 = 0;
                    }
                    whf whfVar = new whf(context, 6, i8, false);
                    whfVar.setSelfAsSavedMessages(true);
                    xi5Var = whfVar;
                    break;
                case 13:
                    xi5Var2 = new whf(6, 0, null, this.e, false, true);
                    xi5Var = xi5Var2;
                    break;
                case 14:
                    xi5Var = new fqa(context, wueVar);
                    break;
                case 15:
                    xi5Var = new hqa(context, wueVar);
                    break;
                case 16:
                    if (this.Q == null) {
                        z3 = false;
                    }
                    xi5Var = new x59(wueVar, context, z3);
                    break;
                case 17:
                    xi5Var = new w59(context, wueVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.I == null) {
                        this.I = new gh0((wue) null);
                    }
                    iu7Var = new s4b(this.e, this.f, i - 18, this.I, this.h);
                    xi5Var = iu7Var;
                    break;
                case 24:
                    xi5Var = new fk1(context, wueVar);
                    break;
                case 26:
                    xi5 xi5Var4 = new xi5(this.e, ave.A6, 23, 20, 0, false, false, this.x);
                    xi5Var4.setTextSize(20.0f);
                    xi5Var3 = xi5Var4;
                    xi5Var = xi5Var3;
                    break;
                case 27:
                    scb scbVar = new scb(context, wueVar);
                    scbVar.d(false, false);
                    xi5Var = scbVar;
                    break;
                case 28:
                    frameLayout = new View(context);
                    frameLayout.setTag(-33024);
                    xi5Var = frameLayout;
                    break;
                case 29:
                    xi5Var = new r51(context, wueVar);
                    break;
                case 30:
                    xi5Var = new wse(context, wueVar);
                    break;
                case 31:
                    if (rb9Var != null && rb9Var.h1()) {
                        qa5 qa5Var = new qa5(28, wueVar, context);
                        qa5Var.setNoBackground(true);
                        xi5Var = qa5Var;
                        break;
                    } else {
                        xi5Var = new qa5(context, wueVar);
                        break;
                    }
                    break;
                case 32:
                    xi5Var = new f09(context, null);
                    break;
                case 33:
                    xi5Var = new hh3(context, true);
                    break;
                case 34:
                    zm4 zm4Var = new zm4(context, wueVar);
                    zm4Var.setIsSingleCell(true);
                    xi5Var = zm4Var;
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
                        bh2 bh2Var = new bh2(i7, 21, this.x, this.e, true);
                        bh2Var.getCheckBoxRound().b(ave.P6, ave.a7, ave.e7);
                        xi5Var3 = bh2Var;
                        xi5Var = xi5Var3;
                        break;
                    }
                    i7 = i9;
                    bh2 bh2Var2 = new bh2(i7, 21, this.x, this.e, true);
                    bh2Var2.getCheckBoxRound().b(ave.P6, ave.a7, ave.e7);
                    xi5Var3 = bh2Var2;
                    xi5Var = xi5Var3;
                case 38:
                    xi5Var = new sl2(context, wueVar);
                    break;
                case 39:
                case 40:
                    xi5Var = new ure(context);
                    break;
                case 42:
                    xi5Var3 = new xi5(this.e, ave.F6, 21, 15, 0, false, true, this.x);
                    xi5Var = xi5Var3;
                    break;
                case 43:
                    xi5Var = new pte(0, wueVar, context);
                    break;
                case 44:
                    xi5Var = new g79(context, false);
                    break;
            }
        }
        if (N(i)) {
            bwe.h(i2, this.S, xi5Var);
        }
        return new rc9(xi5Var);
    }

    @Override
    public void y(rc9 rc9Var) {
        R(rc9Var, this.R);
        P(rc9Var);
    }
}
