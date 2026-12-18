package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.RadioButton;
public class ksc extends oa {
    public hh0 I;
    public hsc M;
    public hsc N;
    public int O;
    public boolean P;
    public rvc Q;
    public boolean R;
    public final bn9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public rvc w;
    public final f6c x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList H = new ArrayList();
    public boolean J = false;
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final ae S = new ae(this, (byte) 5);

    public ksc(bn9 bn9Var, Context context, int i, int i2, boolean z, rvc rvcVar, f6c f6cVar) {
        this.d = bn9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = rvcVar;
        this.x = f6cVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i >= 10000) {
            yqc I = zqc.I(i);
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
    public boolean D(co9 co9Var) {
        int i = co9Var.f;
        zqc G = G(co9Var.b());
        if (i >= 10000) {
            yqc I = zqc.I(i);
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
                hsc hscVar = (hsc) arrayList.get(i);
                this.Q.a(Integer.valueOf(i), new ArrayList(this.H.subList(hscVar.a, hscVar.b + 1)));
                this.P = false;
            }
        }
    }

    public final zqc G(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.H;
            if (i < arrayList.size()) {
                return (zqc) arrayList.get(i);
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
                hsc hscVar = (hsc) arrayList.get(i2);
                if (i >= hscVar.a && i <= hscVar.b) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public int I(int i) {
        return j6c.u0(i, this.x);
    }

    public final boolean J(int i) {
        zqc G = G(i);
        zqc G2 = G(i + 1);
        if (G != null && !G.j && G2 != null && K(G2.a) == K(G.a)) {
            return true;
        }
        return false;
    }

    public final void L() {
        hsc hscVar = this.N;
        if (hscVar != null) {
            hscVar.b = Math.max(0, this.H.size() - 1);
        }
    }

    public final int M() {
        ?? obj = new Object();
        this.N = obj;
        obj.a = this.H.size();
        hsc hscVar = this.N;
        hscVar.b = -1;
        ArrayList arrayList = this.L;
        arrayList.add(hscVar);
        return arrayList.size() - 1;
    }

    public final boolean N(int i) {
        if (this.r) {
            bn9 bn9Var = this.d;
            if (bn9Var == null || !bn9Var.g1() || !bn9Var.getSectionsDrawBackground()) {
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
        bn9 bn9Var = this.d;
        if (bn9Var != null && bn9Var.g0()) {
            bn9Var.post(new lb8((byte) 21, this, z));
        } else {
            Q(z);
        }
    }

    public final void P(co9 co9Var) {
        int i;
        View view = co9Var.a;
        if (view instanceof c6c) {
            ((c6c) view).updateColors();
            Object tag = view.getTag(2131296712);
            int i2 = m7c.b;
            if (N(co9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i2)) {
                if (this.n) {
                    i = j6c.b5;
                } else {
                    i = j6c.X5;
                }
                view.setBackgroundColor(I(i));
            }
            view.setTag(2131296712, Integer.valueOf(i2));
        }
    }

    public final void Q(boolean z) {
        bn9 bn9Var = this.d;
        if (bn9Var == null || !bn9Var.g0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.H;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.M = null;
            this.K.clear();
            this.L.clear();
            rvc rvcVar = this.w;
            if (rvcVar != null) {
                rvcVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(co9 co9Var, boolean z) {
        if (co9Var != null) {
            View view = co9Var.a;
            int i = co9Var.f;
            if (i >= 10000) {
                yqc I = zqc.I(i);
                if (I != null) {
                    I.a(this.d, view, G(co9Var.b()));
                }
            } else if (i != 16) {
            } else {
                ((wg9) view).setReorder(z);
            }
        }
    }

    public final void S() {
        bn9 bn9Var = this.d;
        if (bn9Var != null) {
            ArrayList arrayList = bn9Var.O2;
            if (arrayList == null) {
                bn9Var.O2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.K;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                hsc hscVar = (hsc) obj;
                bn9Var.O2.add(Long.valueOf(cm.x2(hscVar.a, hscVar.b)));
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
        rvc rvcVar = this.w;
        if (rvcVar != null) {
            rvcVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        hsc hscVar = this.M;
        if (hscVar != null) {
            hscVar.b = Math.max(0, (this.H.size() + (this.J ? 1 : 0)) - 1);
            hsc hscVar2 = this.M;
            if (hscVar2.a == hscVar2.b) {
                this.K.remove(hscVar2);
            }
            this.M = null;
        }
    }

    public final void V() {
        ?? obj = new Object();
        this.M = obj;
        obj.a = this.H.size() + (this.J ? 1 : 0);
        hsc hscVar = this.M;
        hscVar.b = -1;
        this.K.add(hscVar);
    }

    @Override
    public final int b() {
        return this.H.size();
    }

    @Override
    public final int d(int i) {
        zqc G = G(i);
        if (G == null) {
            return 0;
        }
        return G.a;
    }

    @Override
    public void t(defpackage.co9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ksc.t(co9, int):void");
    }

    @Override
    public co9 x(ViewGroup viewGroup, int i) {
        int i2;
        View frameLayout;
        js4 qq5Var;
        View qq5Var2;
        View g38Var;
        boolean z;
        int i3;
        int i4;
        float f;
        float f2;
        int i5;
        int i6;
        int i7;
        qq5 qq5Var3;
        boolean z2 = this.n;
        if (z2) {
            i2 = j6c.b5;
        } else {
            i2 = j6c.X5;
        }
        bn9 bn9Var = this.d;
        f6c f6cVar = this.x;
        Context context = this.e;
        if (i >= 10000) {
            yqc I = zqc.I(i);
            if (I != null) {
                qq5Var = I.d(context, bn9Var, this.f, f6cVar);
            } else {
                qq5Var = new View(context);
            }
        } else {
            int i8 = 3;
            int i9 = 8;
            boolean z3 = true;
            switch (i) {
                case -5:
                    frameLayout = new FrameLayout(context);
                    frameLayout.setTag(-33024);
                    qq5Var = frameLayout;
                    break;
                case -4:
                case -1:
                    frameLayout = new d79(context, (byte) 19);
                    if (i == -4) {
                        frameLayout.setTag(-33024);
                    }
                    qq5Var = frameLayout;
                    break;
                case -3:
                    ?? frameLayout2 = new FrameLayout(context);
                    frameLayout2.a = 0;
                    qq5Var = frameLayout2;
                    break;
                case -2:
                    qq5Var = new d79(context, (byte) 20);
                    break;
                case 0:
                    if (z2) {
                        qq5Var = new qq5(this.e, j6c.F6, 21, 15, 0, false, false, this.x);
                        break;
                    } else {
                        qq5Var = new qq5(context, f6cVar);
                        break;
                    }
                case 1:
                    qq5Var2 = new qq5(this.e, j6c.A6, 17, 15, false, this.x);
                    qq5Var = qq5Var2;
                    break;
                case 2:
                    qq5Var = new jgc(context, f6cVar);
                    break;
                case 3:
                    b3c b3cVar = new b3c(context, f6cVar);
                    b3cVar.setCompactLayout(this.s);
                    qq5Var = b3cVar;
                    break;
                case 4:
                case 9:
                    f3c f3cVar = new f3c(context, f6cVar);
                    if (i == 9) {
                        f3cVar.setDrawCheckRipple(true);
                        f3cVar.d(j6c.a6, j6c.I6, j6c.J6, j6c.K6, j6c.L6);
                        f3cVar.setTypeface(cm.o());
                        f3cVar.setHeight(56);
                    }
                    qq5Var = f3cVar;
                    break;
                case 5:
                case 6:
                    if (i == 6) {
                        z = true;
                    } else {
                        z = false;
                    }
                    g38Var = new g38(this.e, 21, 60, z, this.x);
                    qq5Var = g38Var;
                    break;
                case 7:
                case 8:
                default:
                    qq5Var = new r3c(context, f6cVar);
                    break;
                case 10:
                    ?? frameLayout3 = new FrameLayout(context);
                    frameLayout3.f = 23;
                    TextView textView = new TextView(context);
                    frameLayout3.b = textView;
                    m7c.X(textView, j6c.A6, null);
                    wz8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    if (on6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView.setGravity(i3 | 16);
                    boolean z4 = on6.a0;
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
                    frameLayout3.addView(textView, zdf.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout3.c = textView2;
                    m7c.X(textView2, j6c.C6, null);
                    wz8.x(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    if (on6.a0) {
                        i5 = 3;
                    } else {
                        i5 = 5;
                    }
                    textView2.setGravity(i5 | 16);
                    textView2.setVisibility(8);
                    if (on6.a0) {
                        i6 = 3;
                    } else {
                        i6 = 5;
                    }
                    frameLayout3.addView(textView2, zdf.d(-2, -1.0f, i6 | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    frameLayout3.d = radioButton;
                    radioButton.setSize(cm.M(20.0f));
                    m7c.O(radioButton, j6c.a7, j6c.b7, null);
                    if (!on6.a0) {
                        i8 = 5;
                    }
                    frameLayout3.addView(radioButton, zdf.d(22, 22.0f, i8 | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    frameLayout3.b();
                    frameLayout3.setHorizontalPadding(21);
                    qq5Var = frameLayout3;
                    break;
                case 11:
                case 12:
                    if (i != 12) {
                        i8 = 0;
                    }
                    wtc wtcVar = new wtc(context, 6, i8, false);
                    wtcVar.setSelfAsSavedMessages(true);
                    qq5Var = wtcVar;
                    break;
                case 13:
                    qq5Var2 = new wtc(6, 0, null, this.e, false, true);
                    qq5Var = qq5Var2;
                    break;
                case 14:
                    qq5Var = new o4b(context, f6cVar);
                    break;
                case 15:
                    qq5Var = new q4b(context, f6cVar);
                    break;
                case 16:
                    if (this.Q == null) {
                        z3 = false;
                    }
                    qq5Var = new wg9(f6cVar, context, z3);
                    break;
                case 17:
                    qq5Var = new vg9(context, f6cVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.I == null) {
                        this.I = new hh0((f6c) null);
                    }
                    g38Var = new mjb(this.e, this.f, i - 18, this.I, this.h);
                    qq5Var = g38Var;
                    break;
                case 24:
                    qq5Var = new pl1(context, f6cVar);
                    break;
                case 25:
                    qq5Var = new ql1(context, f6cVar);
                    break;
                case 26:
                    qq5 qq5Var4 = new qq5(this.e, j6c.A6, 23, 20, 0, false, false, this.x);
                    qq5Var4.setTextSize(20.0f);
                    qq5Var3 = qq5Var4;
                    qq5Var = qq5Var3;
                    break;
                case 27:
                    trb trbVar = new trb(context, f6cVar);
                    trbVar.d(false, false);
                    qq5Var = trbVar;
                    break;
                case 28:
                    frameLayout = new View(context);
                    frameLayout.setTag(-33024);
                    qq5Var = frameLayout;
                    break;
                case 29:
                    qq5Var = new l61(context, f6cVar);
                    break;
                case 30:
                    qq5Var = new g4c(context, f6cVar);
                    break;
                case 31:
                    if (bn9Var != null && bn9Var.g1()) {
                        og5 og5Var = new og5(28, f6cVar, context);
                        og5Var.setNoBackground(true);
                        qq5Var = og5Var;
                        break;
                    } else {
                        qq5Var = new og5(context, f6cVar);
                        break;
                    }
                    break;
                case 32:
                    qq5Var = new cb9(context, null);
                    break;
                case 33:
                    qq5Var = new yk3(context, true);
                    break;
                case 34:
                    js4 js4Var = new js4(context, f6cVar);
                    js4Var.setIsSingleCell(true);
                    qq5Var = js4Var;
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
                        gk2 gk2Var = new gk2(this.e, i7, 21, true, this.x);
                        gk2Var.getCheckBoxRound().b(j6c.P6, j6c.a7, j6c.e7);
                        qq5Var3 = gk2Var;
                        qq5Var = qq5Var3;
                        break;
                    }
                    i7 = i9;
                    gk2 gk2Var2 = new gk2(this.e, i7, 21, true, this.x);
                    gk2Var2.getCheckBoxRound().b(j6c.P6, j6c.a7, j6c.e7);
                    qq5Var3 = gk2Var2;
                    qq5Var = qq5Var3;
                case 38:
                    qq5Var = new ap2(context, f6cVar);
                    break;
                case 39:
                case 40:
                    qq5Var = new e3c(context);
                    break;
                case 42:
                    qq5Var3 = new qq5(this.e, j6c.F6, 21, 15, 0, false, true, this.x);
                    qq5Var = qq5Var3;
                    break;
                case 43:
                    qq5Var = new z4c(0, f6cVar, context);
                    break;
                case 44:
                    qq5Var = new hi9(context, false);
                    break;
            }
        }
        if (N(i)) {
            m7c.h(i2, this.S, qq5Var);
        }
        return new co9(qq5Var);
    }

    @Override
    public void y(co9 co9Var) {
        R(co9Var, this.R);
        P(co9Var);
    }
}
