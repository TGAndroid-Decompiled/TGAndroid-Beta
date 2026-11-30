package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;
public final class bn0 extends elc {
    public final byte a;
    public final Object b;
    public final Object c;

    public bn0(f2c f2cVar) {
        this.a = (byte) 9;
        this.c = f2cVar;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new c2c(0));
        c2c c2cVar = new c2c(2);
        c2cVar.b = (byte) 0;
        arrayList.add(c2cVar);
        c2c c2cVar2 = new c2c(2);
        c2cVar2.b = (byte) 1;
        arrayList.add(c2cVar2);
        c2c c2cVar3 = new c2c(2);
        c2cVar3.b = (byte) 2;
        arrayList.add(c2cVar3);
        c2c c2cVar4 = new c2c(2);
        c2cVar4.b = (byte) 3;
        arrayList.add(c2cVar4);
        c2c c2cVar5 = new c2c(2);
        c2cVar5.b = (byte) 4;
        arrayList.add(c2cVar5);
    }

    @Override
    public final void b(View view, int i, int i2) {
        f8b f8bVar;
        jy4 jy4Var;
        e eVar;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return;
            case 1:
                gr0 gr0Var = (gr0) view;
                oia oiaVar = (oia) obj;
                if (i == 0) {
                    f8bVar = oiaVar.e;
                } else {
                    f8bVar = (f8b) oiaVar.f.get(i - 1);
                }
                f8bVar.H(null);
                gr0Var.setList(f8bVar);
                gr0Var.setVisibleHeight(oiaVar.w);
                return;
            case 2:
                if (view instanceof kv1) {
                    ((kv1) view).a.qd(((cv1) obj).J3);
                }
                WeakHashMap weakHashMap = zjc.a;
                pjc.c(view);
                return;
            case 3:
                zn7 zn7Var = (zn7) obj;
                wn7[] wn7VarArr = zn7Var.b;
                wn7VarArr[i].f.g3.O(false);
                if (!wn7VarArr[i].l) {
                    zn7Var.B0(i, false);
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                ((wd9) view).a(i2);
                return;
            case 6:
                kj3 kj3Var = (kj3) obj;
                kj3Var.Q(view, i, kj3Var.N0, true);
                return;
            case 7:
                kxa kxaVar = (kxa) obj;
                if (i2 == 0) {
                    kxaVar.s2(false);
                    jy4Var = kxaVar.X1;
                    if (jy4Var == null) {
                        return;
                    }
                } else if (i2 == 2) {
                    kxaVar.s2(true);
                    jy4Var = kxaVar.Y1;
                    if (jy4Var == null) {
                        return;
                    }
                } else {
                    return;
                }
                xva xvaVar = jy4Var.T1;
                FrameLayout frameLayout = (FrameLayout) view;
                frameLayout.removeAllViews();
                gl.C2(xvaVar);
                frameLayout.addView(xvaVar);
                return;
            case 8:
                return;
            case 9:
                f2c f2cVar = (f2c) obj;
                f2cVar.N(view, i, f2cVar.e0, true);
                return;
            case 10:
                zkc zkcVar = (zkc) obj;
                SparseArray sparseArray = zkcVar.a;
                xkc xkcVar = (xkc) sparseArray.get(i);
                if (xkcVar != null) {
                    eVar = xkcVar.a;
                } else {
                    e Y = zkcVar.Y(i);
                    xkc xkcVar2 = new xkc(Y);
                    sparseArray.put(i, xkcVar2);
                    eVar = Y;
                    xkcVar = xkcVar2;
                }
                if (!xkcVar.b) {
                    eVar.onFragmentCreate();
                    xkcVar.b = true;
                }
                eVar.setParentLayout(zkcVar.getParentLayout());
                eVar.setSimpleMenuOverlayHost(zkcVar);
                if (eVar.getFragmentView() == null) {
                    eVar.performCreateView((Context) this.b);
                    eVar.setTitleOverlayText(zkcVar.n, zkcVar.r, zkcVar.s);
                }
                FrameLayout frameLayout2 = (FrameLayout) view;
                frameLayout2.removeAllViews();
                View fragmentView = eVar.getFragmentView();
                gl.C2(fragmentView);
                if (!eVar.hasOwnBackground() && fragmentView.getBackground() == null) {
                    nrb.h(pqb.d6, null, fragmentView);
                }
                frameLayout2.addView(fragmentView, que.c(-1.0f, -1));
                if (eVar.getActionBar() != null && eVar.getActionBar().L) {
                    gl.C2(eVar.getActionBar());
                    frameLayout2.addView(eVar.getActionBar());
                }
                WeakHashMap weakHashMap2 = zjc.a;
                pjc.c(frameLayout2);
                zkcVar.checkSystemBarColors();
                zkcVar.X();
                return;
            default:
                otc.b1((hcc) view, false);
                return;
        }
    }

    @Override
    public final View d(int i) {
        xva xvaVar;
        vh4 vh4Var;
        int i2;
        int i3;
        int i4;
        kqb kqbVar;
        int i5;
        sz4 sz4Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    return ((ao0) obj2).b;
                }
                return ((e5a) obj).b;
            case 1:
                return new gr0((oia) obj, (Context) obj2);
            case 2:
                Context context = (Context) obj2;
                cv1 cv1Var = (cv1) obj;
                if (i == 0) {
                    return new ou1(cv1Var, context);
                }
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 7);
                bundle.putInt("searchType", i);
                bundle.putString("searchHashtag", cv1Var.J3);
                lr1 lr1Var = new lr1(context, cv1Var.getParentLayout(), bundle, (byte) 0);
                lr1Var.h = false;
                jv1 jv1Var = lr1Var.a;
                jv1Var.N.a = cv1Var.N;
                jv1Var.Aa = cv1Var.Ca;
                jv1Var.Ba = cv1Var;
                jv1Var.o9 = new kp9(this, (byte) 16);
                return lr1Var;
            case 3:
                zn7 zn7Var = (zn7) obj;
                wn7 wn7Var = zn7Var.b[i];
                Context context2 = (Context) obj2;
                wn7Var.f = zn7Var.l0(context2, i);
                wn7Var.g = null;
                sa4 sa4Var = new sa4(context2, wn7Var.f, zn7.X(zn7Var), new vf7(this, i, (byte) 2));
                wn7Var.h = sa4Var;
                ll0 ll0Var = zn7Var.getBaseSimpleGlass().c;
                ol0 r = awd.r(zn7.Y(zn7Var));
                View view = sa4Var.d;
                view.setElevation(0.0f);
                jl0 c = ll0Var.c(view, null, false);
                c.q(r);
                c.s(gl.M(20.0f));
                view.setBackground(c);
                view.setClipToOutline(false);
                sa4Var.setClipChildren(false);
                sa4Var.setClipToPadding(false);
                return wn7Var.h;
            case 4:
                FrameLayout frameLayout = new FrameLayout((Activity) obj2);
                frameLayout.setOnClickListener(new ls7(this, (byte) 22));
                return frameLayout;
            case 5:
                return new wd9((xd9) obj, (Context) obj2);
            case 6:
                kj3 kj3Var = (kj3) obj;
                dk3 dk3Var = kj3Var.M0;
                if (i == 1) {
                    return kj3Var.a0;
                }
                if (i == 3) {
                    return kj3Var.i0;
                }
                if (i == 4) {
                    return kj3Var.n0;
                }
                if (i == 5) {
                    return kj3Var.u0;
                }
                if (i == 2) {
                    ky9 ky9Var = new ky9(kj3Var.K0, dk3Var);
                    kj3Var.J0 = ky9Var;
                    ky9Var.b(kj3Var.X0, kj3Var.Y0, false);
                    kj3Var.J0.b.setClipToPadding(false);
                    kj3Var.J0.b.j(new xz9(this, (byte) 0));
                    kj3Var.J0.b.G0(new jz9(kj3Var, (byte) 0));
                    kj3Var.J0.setUiCallback(kj3Var);
                    return kj3Var.J0;
                } else if (i == 6) {
                    return kj3Var.s0;
                } else {
                    vh4 vh4Var2 = new vh4(dk3Var);
                    vh4Var2.setChatPreviewDelegate(kj3Var.S0);
                    vh4Var2.setUiCallback(kj3Var);
                    vh4Var2.j(kj3Var.X0, kj3Var.Y0, false);
                    ll0 ll0Var2 = kj3Var.a1;
                    if (ll0Var2 != null) {
                        vh4Var2.setBlurredBackgroundDrawableFactory(ll0Var2);
                    }
                    fu fuVar = vh4Var2.b;
                    fuVar.setClipToPadding(false);
                    fuVar.j(new xz9(this, (byte) 1));
                    fuVar.G0(new jz9(kj3Var, (byte) 0));
                    return vh4Var2;
                }
            case 7:
                kxa kxaVar = (kxa) obj;
                if (i == 0) {
                    kxaVar.s2(false);
                    jy4 jy4Var = kxaVar.X1;
                    if (jy4Var == null) {
                        return null;
                    }
                    xvaVar = jy4Var.T1;
                } else if (i == 1) {
                    xvaVar = kxaVar.T1;
                } else if (i != 2) {
                    return null;
                } else {
                    kxaVar.s2(true);
                    jy4 jy4Var2 = kxaVar.Y1;
                    if (jy4Var2 == null) {
                        return null;
                    }
                    xvaVar = jy4Var2.T1;
                }
                gl.C2(xvaVar);
                FrameLayout frameLayout2 = new FrameLayout((Context) obj2);
                frameLayout2.addView(xvaVar, que.e(-1, -1, 119));
                return frameLayout2;
            case 8:
                FrameLayout frameLayout3 = new FrameLayout((Activity) obj2);
                frameLayout3.setOnClickListener(new ava(this, (byte) 19));
                return frameLayout3;
            case 9:
                f2c f2cVar = (f2c) obj;
                k2c k2cVar = f2cVar.w0;
                if (i == 1) {
                    return f2cVar.W;
                }
                if (i == 2) {
                    i2 = ((e) k2cVar).currentAccount;
                    ky9 ky9Var2 = new ky9(i2, k2cVar);
                    ky9Var2.b.j(new e2c((byte) 0));
                    ky9Var2.setUiCallback(f2cVar);
                    vh4Var = ky9Var2;
                } else {
                    vh4 vh4Var3 = new vh4(k2cVar);
                    vh4Var3.setChatPreviewDelegate(f2cVar.u0);
                    vh4Var3.setUiCallback(f2cVar);
                    vh4Var3.b.j(new e2c((byte) 1));
                    vh4Var = vh4Var3;
                }
                return vh4Var;
            case 10:
                return new ot8((Context) obj2, (byte) 22);
            default:
                otc otcVar = (otc) obj;
                hcc[] hccVarArr = otcVar.u0;
                hcc hccVar = hccVarArr[i];
                if (hccVar == null) {
                    Context context3 = (Context) obj2;
                    i3 = ((e) otcVar).currentAccount;
                    i4 = ((e) otcVar).classGuid;
                    d0 d0Var = new d0(this, i, (byte) 1);
                    vrc vrcVar = new vrc(otcVar);
                    vrc vrcVar2 = new vrc(otcVar);
                    kqbVar = ((e) otcVar).resourceProvider;
                    if (i == 1) {
                        i5 = 3;
                    } else {
                        i5 = -1;
                    }
                    m34 m34Var = new m34(context3, i3, i4, false, d0Var, vrcVar, vrcVar2, kqbVar, i5, 1);
                    hccVarArr[i] = m34Var;
                    otcVar.c1(i);
                    sz4Var = ((e) otcVar).glassEngine;
                    sz4Var.b(m34Var);
                    m34Var.setFocusableInTouchMode(false);
                    m34Var.setClipChildren(false);
                    m34Var.setClipToPadding(false);
                    if (i == 0) {
                        m34Var.u1();
                    } else {
                        m34Var.setSelectorType(9);
                        m34Var.setSelectorDrawableColor(0);
                    }
                    m34Var.g3.r = false;
                    m34Var.j(new c8c(this, i));
                    hccVarArr[i] = m34Var;
                    return m34Var;
                }
                return hccVar;
        }
    }

    @Override
    public final int e() {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return 2;
            case 1:
                return ((oia) obj2).f.size() + 1;
            case 2:
                return 3;
            case 3:
            case 4:
                return 2;
            case 5:
                return 5;
            case 6:
                return ((ArrayList) obj).size();
            case 7:
                kxa kxaVar = (kxa) obj2;
                return (kxaVar.C1(true) ? 1 : 0) + (kxaVar.C1(false) ? 1 : 0) + 1;
            case 8:
                return 2;
            case 9:
                return ((ArrayList) obj).size();
            case 10:
                return 4;
            default:
                if (!((otc) obj2).g0) {
                    return 1;
                }
                return 2;
        }
    }

    @Override
    public final int f(int i) {
        switch (this.a) {
            case 1:
                if (i == 0) {
                    return 0;
                }
                return ((f8b) ((oia) this.c).f.get(i - 1)).E.hashCode();
            default:
                return i;
        }
    }

    @Override
    public final CharSequence g(int i) {
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                if (i == 0) {
                    return sc6.M0(2131746429, null);
                }
                return i6c.L0(((f8b) ((oia) this.c).f.get(i - 1)).E);
            case 2:
                if (i != 1) {
                    if (i != 2) {
                        return sc6.M0(2131745429, null);
                    }
                    return sc6.M0(2131745432, null);
                }
                return sc6.M0(2131745458, null);
            case 6:
                ArrayList arrayList = (ArrayList) obj;
                if (((yz9) arrayList.get(i)).a == 0) {
                    return sc6.M0(2131745543, null);
                }
                if (((yz9) arrayList.get(i)).a == 1) {
                    return sc6.M0(2131752215, null);
                }
                if (((yz9) arrayList.get(i)).a == 4) {
                    return sc6.M0(2131754163, null);
                }
                if (((yz9) arrayList.get(i)).a == 6) {
                    return sc6.M0(2131745453, null);
                }
                if (((yz9) arrayList.get(i)).a == 2) {
                    return sc6.M0(2131751300, null);
                }
                if (((yz9) arrayList.get(i)).a == 5) {
                    return sc6.M0(2131746303, null);
                }
                mi4 mi4Var = oi4.k3[((yz9) arrayList.get(i)).b];
                String str = mi4Var.c;
                if (str != null) {
                    return str;
                }
                return sc6.M0(mi4Var.b, null);
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((c2c) arrayList2.get(i)).a == 0) {
                    return sc6.M0(2131745476, null);
                }
                if (((c2c) arrayList2.get(i)).a == 1) {
                    return sc6.M0(2131751300, null);
                }
                mi4 mi4Var2 = oi4.k3[((c2c) arrayList2.get(i)).b];
                String str2 = mi4Var2.c;
                if (str2 != null) {
                    return str2;
                }
                return sc6.M0(mi4Var2.b, null);
            case 11:
                if (i == 0) {
                    i2 = 2131742605;
                } else {
                    i2 = 2131742813;
                }
                return sc6.M0(i2, null);
            default:
                return super.g(i);
        }
    }

    @Override
    public final int h(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 2:
            case 3:
                return i;
            case 1:
            case 4:
            case 8:
            case 10:
            default:
                return super.h(i);
            case 5:
                if (i == 0) {
                    return 0;
                }
                return 1;
            case 6:
                ArrayList arrayList = (ArrayList) obj;
                if (((yz9) arrayList.get(i)).a == 0) {
                    return 1;
                }
                if (((yz9) arrayList.get(i)).a == 1) {
                    return 3;
                }
                if (((yz9) arrayList.get(i)).a == 4) {
                    return 4;
                }
                if (((yz9) arrayList.get(i)).a == 2) {
                    return 2;
                }
                if (((yz9) arrayList.get(i)).a == 5) {
                    return 5;
                }
                if (((yz9) arrayList.get(i)).a == 6) {
                    return 6;
                }
                return ((yz9) arrayList.get(i)).a + i;
            case 7:
                return (i - (((kxa) this.c).C1(false) ? 1 : 0)) + 1;
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((c2c) arrayList2.get(i)).a == 0) {
                    return 1;
                }
                if (((c2c) arrayList2.get(i)).a == 1) {
                    return 2;
                }
                return ((c2c) arrayList2.get(i)).a + i;
            case 11:
                return i;
        }
    }

    public final void l() {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.clear();
        arrayList.add(new yz9(0));
        kj3 kj3Var = (kj3) this.c;
        if (kj3Var.W0 == 0) {
            if (kj3Var.t0) {
                arrayList.add(new yz9(5));
            }
            arrayList.add(new yz9(1));
            arrayList.add(new yz9(4));
            arrayList.add(new yz9(6));
            if (!kj3Var.R0) {
                yz9 yz9Var = new yz9(3);
                yz9Var.b = (byte) 0;
                arrayList.add(yz9Var);
                ui3 ui3Var = kj3Var.d1.H3;
                if (ui3Var == null || !ui3Var.c()) {
                    arrayList.add(new yz9(2));
                }
                yz9 yz9Var2 = new yz9(3);
                yz9Var2.b = (byte) 1;
                arrayList.add(yz9Var2);
                yz9 yz9Var3 = new yz9(3);
                yz9Var3.b = (byte) 2;
                arrayList.add(yz9Var3);
                yz9 yz9Var4 = new yz9(3);
                yz9Var4.b = (byte) 3;
                arrayList.add(yz9Var4);
                yz9 yz9Var5 = new yz9(3);
                yz9Var5.b = (byte) 4;
                arrayList.add(yz9Var5);
            }
        }
    }

    private final void i(View view, int i, int i2) {
    }

    private final void j(View view, int i, int i2) {
    }

    private final void k(View view, int i, int i2) {
    }

    public bn0(ao0 ao0Var, e5a e5aVar) {
        this.a = (byte) 0;
        this.b = ao0Var;
        this.c = e5aVar;
    }

    public bn0(kj3 kj3Var) {
        this.a = (byte) 6;
        this.c = kj3Var;
        this.b = new ArrayList();
        l();
    }

    public bn0(byte b, Context context, Object obj) {
        this.a = b;
        this.c = obj;
        this.b = context;
    }
}
