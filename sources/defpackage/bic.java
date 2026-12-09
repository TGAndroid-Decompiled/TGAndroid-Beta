package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.RadioButton;
public class bic extends oa {
    public wg0 F;
    public yhc J;
    public yhc K;
    public int L;
    public boolean M;
    public zkc N;
    public boolean O;
    public final hf9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public zkc w;
    public final iwb x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList E = new ArrayList();
    public boolean G = false;
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final zd P = new zd(this, (byte) 5);

    public bic(hf9 hf9Var, Context context, int i, int i2, boolean z, zkc zkcVar, iwb iwbVar) {
        this.d = hf9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = zkcVar;
        this.x = iwbVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i >= 10000) {
            rgc H = sgc.H(i);
            if (H == null || !H.g()) {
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
    public boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        sgc G = G(ig9Var.b());
        if (i >= 10000) {
            rgc H = sgc.H(i);
            if (H == null || !H.f()) {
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
                yhc yhcVar = (yhc) arrayList.get(i);
                this.N.a(Integer.valueOf(i), new ArrayList(this.E.subList(yhcVar.a, yhcVar.b + 1)));
                this.M = false;
            }
        }
    }

    public final sgc G(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.E;
            if (i < arrayList.size()) {
                return (sgc) arrayList.get(i);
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
                yhc yhcVar = (yhc) arrayList.get(i2);
                if (i >= yhcVar.a && i <= yhcVar.b) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public int I(int i) {
        return nwb.w0(i, this.x);
    }

    public final boolean J(int i) {
        sgc G = G(i);
        sgc G2 = G(i + 1);
        if (G != null && !G.j && G2 != null && K(G2.a) == K(G.a)) {
            return true;
        }
        return false;
    }

    public final void L() {
        yhc yhcVar = this.K;
        if (yhcVar != null) {
            yhcVar.b = Math.max(0, this.E.size() - 1);
        }
    }

    public final int M() {
        ?? obj = new Object();
        this.K = obj;
        obj.a = this.E.size();
        yhc yhcVar = this.K;
        yhcVar.b = -1;
        ArrayList arrayList = this.I;
        arrayList.add(yhcVar);
        return arrayList.size() - 1;
    }

    public final boolean N(int i) {
        if (this.r) {
            hf9 hf9Var = this.d;
            if (hf9Var == null || !hf9Var.g1() || !hf9Var.getSectionsDrawBackground()) {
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
        hf9 hf9Var = this.d;
        if (hf9Var != null && hf9Var.e0()) {
            hf9Var.post(new lb8((byte) 21, this, z));
        } else {
            Q(z);
        }
    }

    public final void P(ig9 ig9Var) {
        int i;
        View view = ig9Var.a;
        if (view instanceof fwb) {
            ((fwb) view).updateColors();
            Object tag = view.getTag(2131296712);
            int i2 = lxb.b;
            if (N(ig9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i2)) {
                if (this.n) {
                    i = nwb.h5;
                } else {
                    i = nwb.d6;
                }
                view.setBackgroundColor(I(i));
            }
            view.setTag(2131296712, Integer.valueOf(i2));
        }
    }

    public final void Q(boolean z) {
        hf9 hf9Var = this.d;
        if (hf9Var == null || !hf9Var.e0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.E;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.J = null;
            this.H.clear();
            this.I.clear();
            zkc zkcVar = this.w;
            if (zkcVar != null) {
                zkcVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(ig9 ig9Var, boolean z) {
        if (ig9Var != null) {
            View view = ig9Var.a;
            int i = ig9Var.f;
            if (i >= 10000) {
                rgc H = sgc.H(i);
                if (H != null) {
                    H.a(this.d, view, G(ig9Var.b()));
                }
            } else if (i != 16) {
            } else {
                ((d99) view).setReorder(z);
            }
        }
    }

    public final void S() {
        hf9 hf9Var = this.d;
        if (hf9Var != null) {
            ArrayList arrayList = hf9Var.L2;
            if (arrayList == null) {
                hf9Var.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.H;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                yhc yhcVar = (yhc) obj;
                hf9Var.L2.add(Long.valueOf(bm.x2(yhcVar.a, yhcVar.b)));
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
        zkc zkcVar = this.w;
        if (zkcVar != null) {
            zkcVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        yhc yhcVar = this.J;
        if (yhcVar != null) {
            yhcVar.b = Math.max(0, (this.E.size() + (this.G ? 1 : 0)) - 1);
            yhc yhcVar2 = this.J;
            if (yhcVar2.a == yhcVar2.b) {
                this.H.remove(yhcVar2);
            }
            this.J = null;
        }
    }

    public final void V() {
        ?? obj = new Object();
        this.J = obj;
        obj.a = this.E.size() + (this.G ? 1 : 0);
        yhc yhcVar = this.J;
        yhcVar.b = -1;
        this.H.add(yhcVar);
    }

    @Override
    public final int b() {
        return this.E.size();
    }

    @Override
    public final int d(int i) {
        sgc G = G(i);
        if (G == null) {
            return 0;
        }
        return G.a;
    }

    @Override
    public void t(defpackage.ig9 r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bic.t(ig9, int):void");
    }

    @Override
    public ig9 x(ViewGroup viewGroup, int i) {
        int i2;
        View frameLayout;
        bo4 zk5Var;
        View zk5Var2;
        ktb ktbVar;
        boolean z;
        int i3;
        int i4;
        float f;
        float f2;
        int i5;
        int i6;
        ri2 ri2Var;
        int i7;
        boolean z2 = this.n;
        if (z2) {
            i2 = nwb.h5;
        } else {
            i2 = nwb.d6;
        }
        hf9 hf9Var = this.d;
        iwb iwbVar = this.x;
        Context context = this.e;
        if (i >= 10000) {
            rgc H = sgc.H(i);
            if (H != null) {
                zk5Var = H.d(context, hf9Var, this.f, iwbVar);
            } else {
                zk5Var = new View(context);
            }
        } else {
            int i8 = 3;
            int i9 = 8;
            boolean z3 = true;
            switch (i) {
                case -5:
                    frameLayout = new FrameLayout(context);
                    frameLayout.setTag(-33024);
                    zk5Var = frameLayout;
                    break;
                case -4:
                case -1:
                    frameLayout = new mz8(context, (byte) 20);
                    if (i == -4) {
                        frameLayout.setTag(-33024);
                    }
                    zk5Var = frameLayout;
                    break;
                case -3:
                    ?? frameLayout2 = new FrameLayout(context);
                    frameLayout2.a = 0;
                    zk5Var = frameLayout2;
                    break;
                case -2:
                    zk5Var = new mz8(context, (byte) 21);
                    break;
                case 0:
                    if (z2) {
                        zk5Var = new zk5(this.e, nwb.L6, 21, 15, 0, false, false, this.x);
                        break;
                    } else {
                        zk5Var = new zk5(context, iwbVar);
                        break;
                    }
                case 1:
                    zk5Var2 = new zk5(this.e, nwb.G6, 17, 15, false, this.x);
                    zk5Var = zk5Var2;
                    break;
                case 2:
                    zk5Var = new e6c(context, iwbVar);
                    break;
                case 3:
                    gtb gtbVar = new gtb(context, iwbVar);
                    gtbVar.setCompactLayout(this.s);
                    zk5Var = gtbVar;
                    break;
                case 4:
                case 9:
                    ktb ktbVar2 = new ktb(context, iwbVar);
                    if (i == 9) {
                        ktbVar2.setDrawCheckRipple(true);
                        ktbVar = ktbVar2;
                        ktbVar.d(nwb.g6, nwb.O6, nwb.P6, nwb.Q6, nwb.R6);
                        ktbVar.setTypeface(bm.o());
                        ktbVar.setHeight(56);
                    } else {
                        ktbVar = ktbVar2;
                    }
                    zk5Var = ktbVar;
                    break;
                case 5:
                case 6:
                    if (i == 6) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zk5Var = new ow7(this.e, 21, 60, z, this.x);
                    break;
                case 7:
                case 8:
                default:
                    zk5Var = new wtb(context, iwbVar);
                    break;
                case 10:
                    ?? frameLayout3 = new FrameLayout(context);
                    frameLayout3.f = 23;
                    TextView textView = new TextView(context);
                    frameLayout3.b = textView;
                    lxb.X(textView, nwb.G6, null);
                    js8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    if (kh6.a0) {
                        i3 = 5;
                    } else {
                        i3 = 3;
                    }
                    textView.setGravity(i3 | 16);
                    boolean z4 = kh6.a0;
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
                    frameLayout3.addView(textView, k1f.d(-1, -1.0f, i10, f, 0.0f, f2, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout3.c = textView2;
                    lxb.X(textView2, nwb.I6, null);
                    js8.w(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    if (kh6.a0) {
                        i5 = 3;
                    } else {
                        i5 = 5;
                    }
                    textView2.setGravity(i5 | 16);
                    textView2.setVisibility(8);
                    if (kh6.a0) {
                        i6 = 3;
                    } else {
                        i6 = 5;
                    }
                    frameLayout3.addView(textView2, k1f.d(-2, -1.0f, i6 | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    frameLayout3.d = radioButton;
                    radioButton.setSize(bm.M(20.0f));
                    lxb.O(radioButton, nwb.g7, nwb.h7, null);
                    if (!kh6.a0) {
                        i8 = 5;
                    }
                    frameLayout3.addView(radioButton, k1f.d(22, 22.0f, i8 | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    frameLayout3.b();
                    frameLayout3.setHorizontalPadding(21);
                    zk5Var = frameLayout3;
                    break;
                case 11:
                case 12:
                    if (i != 12) {
                        i8 = 0;
                    }
                    kjc kjcVar = new kjc(context, 6, i8, false);
                    kjcVar.setSelfAsSavedMessages(true);
                    zk5Var = kjcVar;
                    break;
                case 13:
                    zk5Var2 = new kjc(6, 0, null, this.e, false, true);
                    zk5Var = zk5Var2;
                    break;
                case 14:
                    zk5Var = new kva(context, iwbVar);
                    break;
                case 15:
                    zk5Var = new mva(context, iwbVar);
                    break;
                case 16:
                    if (this.N == null) {
                        z3 = false;
                    }
                    zk5Var = new d99(iwbVar, context, z3);
                    break;
                case 17:
                    zk5Var = new c99(context, iwbVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.F == null) {
                        this.F = new wg0((iwb) null);
                    }
                    ri2Var = new fab(this.e, this.f, i - 18, this.F, this.h);
                    zk5Var = ri2Var;
                    break;
                case 24:
                    zk5Var = new tk1(context, iwbVar);
                    break;
                case 25:
                    zk5Var = new uk1(context, iwbVar);
                    break;
                case 26:
                    zk5 zk5Var3 = new zk5(this.e, nwb.G6, 23, 20, 0, false, false, this.x);
                    zk5Var3.setTextSize(20.0f);
                    zk5Var = zk5Var3;
                    break;
                case 27:
                    jib jibVar = new jib(context, iwbVar);
                    jibVar.d(false, false);
                    zk5Var = jibVar;
                    break;
                case 28:
                    frameLayout = new View(context);
                    frameLayout.setTag(-33024);
                    zk5Var = frameLayout;
                    break;
                case 29:
                    zk5Var = new u51(context, iwbVar);
                    break;
                case 30:
                    zk5Var = new lub(context, iwbVar);
                    break;
                case 31:
                    if (hf9Var != null && hf9Var.g1()) {
                        bb5 bb5Var = new bb5(28, iwbVar, context);
                        bb5Var.setNoBackground(true);
                        zk5Var = bb5Var;
                        break;
                    } else {
                        zk5Var = new bb5(context, iwbVar);
                        break;
                    }
                case 32:
                    zk5Var = new m39(context, null);
                    break;
                case 33:
                    zk5Var = new yh3(context, true);
                    break;
                case 34:
                    bo4 bo4Var = new bo4(context, iwbVar);
                    bo4Var.setIsSingleCell(true);
                    zk5Var = bo4Var;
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
                        ri2 ri2Var2 = new ri2(this.e, i7, 21, true, this.x);
                        ri2Var2.getCheckBoxRound().b(nwb.V6, nwb.g7, nwb.k7);
                        ri2Var = ri2Var2;
                        zk5Var = ri2Var;
                        break;
                    }
                    i7 = i9;
                    ri2 ri2Var22 = new ri2(this.e, i7, 21, true, this.x);
                    ri2Var22.getCheckBoxRound().b(nwb.V6, nwb.g7, nwb.k7);
                    ri2Var = ri2Var22;
                    zk5Var = ri2Var;
                case 38:
                    zk5Var = new ln2(context, iwbVar);
                    break;
                case 39:
                case 40:
                    zk5Var = new jtb(context);
                    break;
                case 42:
                    zk5Var = new zk5(this.e, nwb.L6, 21, 15, 0, false, true, this.x);
                    break;
                case 43:
                    zk5Var = new evb(0, iwbVar, context);
                    break;
                case 44:
                    zk5Var = new oa9(context, false);
                    break;
            }
        }
        if (N(i)) {
            lxb.h(i2, this.P, zk5Var);
        }
        return new ig9(zk5Var);
    }

    @Override
    public void y(ig9 ig9Var) {
        R(ig9Var, this.O);
        P(ig9Var);
    }
}
