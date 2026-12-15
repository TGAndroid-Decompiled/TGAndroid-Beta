package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.RadioButton;
public class tjc extends oa {
    public wg0 F;
    public qjc J;
    public qjc K;
    public int L;
    public boolean M;
    public smc N;
    public boolean O;
    public final eg9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public smc w;
    public final ayb x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList E = new ArrayList();
    public boolean G = false;
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final zd P = new zd(this, (byte) 5);

    public tjc(eg9 eg9Var, Context context, int i, int i2, boolean z, smc smcVar, ayb aybVar) {
        this.d = eg9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = smcVar;
        this.x = aybVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i >= 10000) {
            hic I = iic.I(i);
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
    public boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        iic G = G(fh9Var.b());
        if (i >= 10000) {
            hic I = iic.I(i);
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
                qjc qjcVar = (qjc) arrayList.get(i);
                this.N.a(Integer.valueOf(i), new ArrayList(this.E.subList(qjcVar.a, qjcVar.b + 1)));
                this.M = false;
            }
        }
    }

    public final iic G(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.E;
            if (i < arrayList.size()) {
                return (iic) arrayList.get(i);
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
                qjc qjcVar = (qjc) arrayList.get(i2);
                if (i >= qjcVar.a && i <= qjcVar.b) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public int I(int i) {
        return eyb.u0(i, this.x);
    }

    public final boolean J(int i) {
        iic G = G(i);
        iic G2 = G(i + 1);
        if (G != null && !G.j && G2 != null && K(G2.a) == K(G.a)) {
            return true;
        }
        return false;
    }

    public final void L() {
        qjc qjcVar = this.K;
        if (qjcVar != null) {
            qjcVar.b = Math.max(0, this.E.size() - 1);
        }
    }

    public final int M() {
        ?? obj = new Object();
        this.K = obj;
        obj.a = this.E.size();
        qjc qjcVar = this.K;
        qjcVar.b = -1;
        ArrayList arrayList = this.I;
        arrayList.add(qjcVar);
        return arrayList.size() - 1;
    }

    public final boolean N(int i) {
        if (this.r) {
            eg9 eg9Var = this.d;
            if (eg9Var == null || !eg9Var.g1() || !eg9Var.getSectionsDrawBackground()) {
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
        eg9 eg9Var = this.d;
        if (eg9Var != null && eg9Var.f0()) {
            eg9Var.post(new ic8((byte) 21, this, z));
        } else {
            Q(z);
        }
    }

    public final void P(fh9 fh9Var) {
        int i;
        View view = fh9Var.a;
        if (view instanceof xxb) {
            ((xxb) view).updateColors();
            Object tag = view.getTag(2131296712);
            int i2 = gzb.b;
            if (N(fh9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i2)) {
                if (this.n) {
                    i = eyb.b5;
                } else {
                    i = eyb.X5;
                }
                view.setBackgroundColor(I(i));
            }
            view.setTag(2131296712, Integer.valueOf(i2));
        }
    }

    public final void Q(boolean z) {
        eg9 eg9Var = this.d;
        if (eg9Var == null || !eg9Var.f0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.E;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.J = null;
            this.H.clear();
            this.I.clear();
            smc smcVar = this.w;
            if (smcVar != null) {
                smcVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(fh9 fh9Var, boolean z) {
        if (fh9Var != null) {
            View view = fh9Var.a;
            int i = fh9Var.f;
            if (i >= 10000) {
                hic I = iic.I(i);
                if (I != null) {
                    I.a(this.d, view, G(fh9Var.b()));
                }
            } else if (i != 16) {
            } else {
                ((z99) view).setReorder(z);
            }
        }
    }

    public final void S() {
        eg9 eg9Var = this.d;
        if (eg9Var != null) {
            ArrayList arrayList = eg9Var.L2;
            if (arrayList == null) {
                eg9Var.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.H;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                qjc qjcVar = (qjc) obj;
                eg9Var.L2.add(Long.valueOf(bm.x2(qjcVar.a, qjcVar.b)));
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
        smc smcVar = this.w;
        if (smcVar != null) {
            smcVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        qjc qjcVar = this.J;
        if (qjcVar != null) {
            qjcVar.b = Math.max(0, (this.E.size() + (this.G ? 1 : 0)) - 1);
            qjc qjcVar2 = this.J;
            if (qjcVar2.a == qjcVar2.b) {
                this.H.remove(qjcVar2);
            }
            this.J = null;
        }
    }

    public final void V() {
        ?? obj = new Object();
        this.J = obj;
        obj.a = this.E.size() + (this.G ? 1 : 0);
        qjc qjcVar = this.J;
        qjcVar.b = -1;
        this.H.add(qjcVar);
    }

    @Override
    public final int b() {
        return this.E.size();
    }

    @Override
    public final int d(int i) {
        iic G = G(i);
        if (G == null) {
            return 0;
        }
        return G.a;
    }

    @Override
    public void t(defpackage.fh9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tjc.t(fh9, int):void");
    }

    @Override
    public fh9 x(ViewGroup viewGroup, int i) {
        int i2;
        View frameLayout;
        ro4 wl5Var;
        View wl5Var2;
        cvb cvbVar;
        boolean z;
        int i3;
        int i4;
        float f;
        float f2;
        int i5;
        int i6;
        dj2 dj2Var;
        int i7;
        boolean z2 = this.n;
        if (z2) {
            i2 = eyb.b5;
        } else {
            i2 = eyb.X5;
        }
        eg9 eg9Var = this.d;
        ayb aybVar = this.x;
        Context context = this.e;
        if (i >= 10000) {
            hic I = iic.I(i);
            if (I != null) {
                wl5Var = I.d(context, eg9Var, this.f, aybVar);
            } else {
                wl5Var = new View(context);
            }
        } else {
            int i8 = 3;
            int i9 = 8;
            boolean z3 = true;
            switch (i) {
                case -5:
                    frameLayout = new FrameLayout(context);
                    frameLayout.setTag(-33024);
                    wl5Var = frameLayout;
                    break;
                case -4:
                case -1:
                    frameLayout = new k09(context, (byte) 20);
                    if (i == -4) {
                        frameLayout.setTag(-33024);
                    }
                    wl5Var = frameLayout;
                    break;
                case -3:
                    ?? frameLayout2 = new FrameLayout(context);
                    frameLayout2.a = 0;
                    wl5Var = frameLayout2;
                    break;
                case -2:
                    wl5Var = new k09(context, (byte) 21);
                    break;
                case 0:
                    if (z2) {
                        wl5Var = new wl5(this.e, eyb.F6, 21, 15, 0, false, false, this.x);
                        break;
                    } else {
                        wl5Var = new wl5(context, aybVar);
                        break;
                    }
                case 1:
                    wl5Var2 = new wl5(this.e, eyb.A6, 17, 15, false, this.x);
                    wl5Var = wl5Var2;
                    break;
                case 2:
                    wl5Var = new a8c(context, aybVar);
                    break;
                case 3:
                    yub yubVar = new yub(context, aybVar);
                    yubVar.setCompactLayout(this.s);
                    wl5Var = yubVar;
                    break;
                case 4:
                case 9:
                    cvb cvbVar2 = new cvb(context, aybVar);
                    if (i == 9) {
                        cvbVar2.setDrawCheckRipple(true);
                        cvbVar = cvbVar2;
                        cvbVar.d(eyb.a6, eyb.I6, eyb.J6, eyb.K6, eyb.L6);
                        cvbVar.setTypeface(bm.o());
                        cvbVar.setHeight(56);
                    } else {
                        cvbVar = cvbVar2;
                    }
                    wl5Var = cvbVar;
                    break;
                case 5:
                case 6:
                    if (i == 6) {
                        z = true;
                    } else {
                        z = false;
                    }
                    wl5Var = new dx7(this.e, 21, 60, z, this.x);
                    break;
                case 7:
                case 8:
                default:
                    wl5Var = new ovb(context, aybVar);
                    break;
                case 10:
                    ?? frameLayout3 = new FrameLayout(context);
                    frameLayout3.f = 23;
                    TextView textView = new TextView(context);
                    frameLayout3.b = textView;
                    gzb.X(textView, eyb.A6, null);
                    dt8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    if (ii6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView.setGravity(i3 | 16);
                    boolean z4 = ii6.a0;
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
                    frameLayout3.addView(textView, j3f.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout3.c = textView2;
                    gzb.X(textView2, eyb.C6, null);
                    dt8.x(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    if (ii6.a0) {
                        i5 = 3;
                    } else {
                        i5 = 5;
                    }
                    textView2.setGravity(i5 | 16);
                    textView2.setVisibility(8);
                    if (ii6.a0) {
                        i6 = 3;
                    } else {
                        i6 = 5;
                    }
                    frameLayout3.addView(textView2, j3f.d(-2, -1.0f, i6 | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    frameLayout3.d = radioButton;
                    radioButton.setSize(bm.M(20.0f));
                    gzb.O(radioButton, eyb.a7, eyb.b7, null);
                    if (!ii6.a0) {
                        i8 = 5;
                    }
                    frameLayout3.addView(radioButton, j3f.d(22, 22.0f, i8 | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    frameLayout3.b();
                    frameLayout3.setHorizontalPadding(21);
                    wl5Var = frameLayout3;
                    break;
                case 11:
                case 12:
                    if (i != 12) {
                        i8 = 0;
                    }
                    clc clcVar = new clc(context, 6, i8, false);
                    clcVar.setSelfAsSavedMessages(true);
                    wl5Var = clcVar;
                    break;
                case 13:
                    wl5Var2 = new clc(6, 0, null, this.e, false, true);
                    wl5Var = wl5Var2;
                    break;
                case 14:
                    wl5Var = new qwa(context, aybVar);
                    break;
                case 15:
                    wl5Var = new swa(context, aybVar);
                    break;
                case 16:
                    if (this.N == null) {
                        z3 = false;
                    }
                    wl5Var = new z99(aybVar, context, z3);
                    break;
                case 17:
                    wl5Var = new y99(context, aybVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.F == null) {
                        this.F = new wg0((ayb) null);
                    }
                    dj2Var = new rbb(this.e, this.f, i - 18, this.F, this.h);
                    wl5Var = dj2Var;
                    break;
                case 24:
                    wl5Var = new tk1(context, aybVar);
                    break;
                case 25:
                    wl5Var = new uk1(context, aybVar);
                    break;
                case 26:
                    wl5 wl5Var3 = new wl5(this.e, eyb.A6, 23, 20, 0, false, false, this.x);
                    wl5Var3.setTextSize(20.0f);
                    wl5Var = wl5Var3;
                    break;
                case 27:
                    akb akbVar = new akb(context, aybVar);
                    akbVar.d(false, false);
                    wl5Var = akbVar;
                    break;
                case 28:
                    frameLayout = new View(context);
                    frameLayout.setTag(-33024);
                    wl5Var = frameLayout;
                    break;
                case 29:
                    wl5Var = new u51(context, aybVar);
                    break;
                case 30:
                    wl5Var = new dwb(context, aybVar);
                    break;
                case 31:
                    if (eg9Var != null && eg9Var.g1()) {
                        vb5 vb5Var = new vb5(28, aybVar, context);
                        vb5Var.setNoBackground(true);
                        wl5Var = vb5Var;
                        break;
                    } else {
                        wl5Var = new vb5(context, aybVar);
                        break;
                    }
                case 32:
                    wl5Var = new h49(context, null);
                    break;
                case 33:
                    wl5Var = new ki3(context, true);
                    break;
                case 34:
                    ro4 ro4Var = new ro4(context, aybVar);
                    ro4Var.setIsSingleCell(true);
                    wl5Var = ro4Var;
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
                        dj2 dj2Var2 = new dj2(this.e, i7, 21, true, this.x);
                        dj2Var2.getCheckBoxRound().b(eyb.P6, eyb.a7, eyb.e7);
                        dj2Var = dj2Var2;
                        wl5Var = dj2Var;
                        break;
                    }
                    i7 = i9;
                    dj2 dj2Var22 = new dj2(this.e, i7, 21, true, this.x);
                    dj2Var22.getCheckBoxRound().b(eyb.P6, eyb.a7, eyb.e7);
                    dj2Var = dj2Var22;
                    wl5Var = dj2Var;
                case 38:
                    wl5Var = new xn2(context, aybVar);
                    break;
                case 39:
                case 40:
                    wl5Var = new bvb(context);
                    break;
                case 42:
                    wl5Var = new wl5(this.e, eyb.F6, 21, 15, 0, false, true, this.x);
                    break;
                case 43:
                    wl5Var = new wwb(0, aybVar, context);
                    break;
                case 44:
                    wl5Var = new kb9(context, false);
                    break;
            }
        }
        if (N(i)) {
            gzb.h(i2, this.P, wl5Var);
        }
        return new fh9(wl5Var);
    }

    @Override
    public void y(fh9 fh9Var) {
        R(fh9Var, this.O);
        P(fh9Var);
    }
}
