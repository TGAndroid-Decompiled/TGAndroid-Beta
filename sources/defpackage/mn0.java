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
public final class mn0 extends mnc {
    public final byte a;
    public final Object b;
    public final Object c;

    public mn0(p4c p4cVar) {
        this.a = (byte) 9;
        this.c = p4cVar;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new m4c(0));
        m4c m4cVar = new m4c(2);
        m4cVar.b = (byte) 0;
        arrayList.add(m4cVar);
        m4c m4cVar2 = new m4c(2);
        m4cVar2.b = (byte) 1;
        arrayList.add(m4cVar2);
        m4c m4cVar3 = new m4c(2);
        m4cVar3.b = (byte) 2;
        arrayList.add(m4cVar3);
        m4c m4cVar4 = new m4c(2);
        m4cVar4.b = (byte) 3;
        arrayList.add(m4cVar4);
        m4c m4cVar5 = new m4c(2);
        m4cVar5.b = (byte) 4;
        arrayList.add(m4cVar5);
    }

    @Override
    public final void b(View view, int i, int i2) {
        nab nabVar;
        a05 a05Var;
        e eVar;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return;
            case 1:
                rr0 rr0Var = (rr0) view;
                xka xkaVar = (xka) obj;
                if (i == 0) {
                    nabVar = xkaVar.e;
                } else {
                    nabVar = (nab) xkaVar.f.get(i - 1);
                }
                nabVar.H(null);
                rr0Var.setList(nabVar);
                rr0Var.setVisibleHeight(xkaVar.w);
                return;
            case 2:
                if (view instanceof wv1) {
                    ((wv1) view).a.pd(((ov1) obj).J3);
                }
                WeakHashMap weakHashMap = imc.a;
                ylc.c(view);
                return;
            case 3:
                dq7 dq7Var = (dq7) obj;
                aq7[] aq7VarArr = dq7Var.b;
                aq7VarArr[i].f.g3.O(false);
                if (!aq7VarArr[i].l) {
                    dq7Var.I0(i, false);
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                ((eg9) view).a(i2);
                return;
            case 6:
                fk3 fk3Var = (fk3) obj;
                fk3Var.P(view, i, fk3Var.N0, true);
                return;
            case 7:
                tza tzaVar = (tza) obj;
                if (i2 == 0) {
                    tzaVar.m2(false);
                    a05Var = tzaVar.T1;
                    if (a05Var == null) {
                        return;
                    }
                } else if (i2 == 2) {
                    tzaVar.m2(true);
                    a05Var = tzaVar.U1;
                    if (a05Var == null) {
                        return;
                    }
                } else {
                    return;
                }
                gya gyaVar = a05Var.P1;
                FrameLayout frameLayout = (FrameLayout) view;
                frameLayout.removeAllViews();
                gl.C2(gyaVar);
                frameLayout.addView(gyaVar);
                return;
            case 8:
                return;
            case 9:
                p4c p4cVar = (p4c) obj;
                p4cVar.M(view, i, p4cVar.e0, true);
                return;
            case 10:
                hnc hncVar = (hnc) obj;
                SparseArray sparseArray = hncVar.a;
                fnc fncVar = (fnc) sparseArray.get(i);
                if (fncVar != null) {
                    eVar = fncVar.a;
                } else {
                    e Z = hncVar.Z(i);
                    fnc fncVar2 = new fnc(Z);
                    sparseArray.put(i, fncVar2);
                    eVar = Z;
                    fncVar = fncVar2;
                }
                if (!fncVar.b) {
                    eVar.onFragmentCreate();
                    fncVar.b = true;
                }
                eVar.setParentLayout(hncVar.getParentLayout());
                eVar.setSimpleMenuOverlayHost(hncVar);
                if (eVar.getFragmentView() == null) {
                    eVar.performCreateView((Context) this.b);
                    eVar.setTitleOverlayText(hncVar.n, hncVar.r, hncVar.s);
                }
                FrameLayout frameLayout2 = (FrameLayout) view;
                frameLayout2.removeAllViews();
                View fragmentView = eVar.getFragmentView();
                gl.C2(fragmentView);
                if (!eVar.hasOwnBackground() && fragmentView.getBackground() == null) {
                    xtb.h(zsb.d6, null, fragmentView);
                }
                frameLayout2.addView(fragmentView, rxe.c(-1.0f, -1));
                if (eVar.getActionBar() != null && eVar.getActionBar().L) {
                    gl.C2(eVar.getActionBar());
                    frameLayout2.addView(eVar.getActionBar());
                }
                WeakHashMap weakHashMap2 = imc.a;
                ylc.c(frameLayout2);
                hncVar.checkSystemBarColors();
                hncVar.Y();
                return;
            default:
                zvc.f1((qec) view, false);
                return;
        }
    }

    @Override
    public final View d(int i) {
        vsb vsbVar;
        vsb vsbVar2;
        gya gyaVar;
        zi4 zi4Var;
        int i2;
        int i3;
        int i4;
        vsb vsbVar3;
        int i5;
        j15 j15Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    return ((lo0) obj2).b;
                }
                return ((l7a) obj).b;
            case 1:
                return new rr0((xka) obj, (Context) obj2);
            case 2:
                Context context = (Context) obj2;
                ov1 ov1Var = (ov1) obj;
                if (i == 0) {
                    return new av1(ov1Var, context);
                }
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 7);
                bundle.putInt("searchType", i);
                bundle.putString("searchHashtag", ov1Var.J3);
                wr1 wr1Var = new wr1(context, ov1Var.getParentLayout(), bundle, (byte) 0);
                wr1Var.h = false;
                vv1 vv1Var = wr1Var.a;
                vv1Var.N.a = ov1Var.N;
                vv1Var.Ba = ov1Var.Da;
                vv1Var.Ca = ov1Var;
                vv1Var.p9 = new qr9(this, (byte) 16);
                return wr1Var;
            case 3:
                dq7 dq7Var = (dq7) obj;
                aq7 aq7Var = dq7Var.b[i];
                Context context2 = (Context) obj2;
                aq7Var.f = dq7Var.o0(context2, i);
                aq7Var.g = null;
                zp7 zp7Var = aq7Var.f;
                vsbVar = ((e) dq7Var).resourceProvider;
                tb4 tb4Var = new tb4(context2, zp7Var, vsbVar, new yh7(this, i, (byte) 1));
                aq7Var.h = tb4Var;
                wl0 wl0Var = dq7Var.getBaseSimpleGlass().c;
                vsbVar2 = ((e) dq7Var).resourceProvider;
                zl0 r = ezd.r(vsbVar2);
                View view = tb4Var.d;
                view.setElevation(0.0f);
                ul0 c = wl0Var.c(view, null, false);
                c.q(r);
                c.s(gl.M(20.0f));
                view.setBackground(c);
                view.setClipToOutline(false);
                tb4Var.setClipChildren(false);
                tb4Var.setClipToPadding(false);
                return aq7Var.h;
            case 4:
                FrameLayout frameLayout = new FrameLayout((Activity) obj2);
                frameLayout.setOnClickListener(new uu7(this, (byte) 22));
                return frameLayout;
            case 5:
                return new eg9((fg9) obj, (Context) obj2);
            case 6:
                fk3 fk3Var = (fk3) obj;
                yk3 yk3Var = fk3Var.M0;
                if (i == 1) {
                    return fk3Var.a0;
                }
                if (i == 3) {
                    return fk3Var.i0;
                }
                if (i == 4) {
                    return fk3Var.n0;
                }
                if (i == 5) {
                    return fk3Var.u0;
                }
                if (i == 2) {
                    r0a r0aVar = new r0a(fk3Var.K0, yk3Var);
                    fk3Var.J0 = r0aVar;
                    r0aVar.b(fk3Var.X0, fk3Var.Y0, false);
                    fk3Var.J0.b.setClipToPadding(false);
                    fk3Var.J0.b.j(new d2a(this, (byte) 0));
                    fk3Var.J0.b.H0(new j0a(fk3Var, (byte) 4));
                    fk3Var.J0.setUiCallback(fk3Var);
                    return fk3Var.J0;
                } else if (i == 6) {
                    return fk3Var.s0;
                } else {
                    zi4 zi4Var2 = new zi4(yk3Var);
                    zi4Var2.setChatPreviewDelegate(fk3Var.S0);
                    zi4Var2.setUiCallback(fk3Var);
                    zi4Var2.j(fk3Var.X0, fk3Var.Y0, false);
                    wl0 wl0Var2 = fk3Var.a1;
                    if (wl0Var2 != null) {
                        zi4Var2.setBlurredBackgroundDrawableFactory(wl0Var2);
                    }
                    eu euVar = zi4Var2.b;
                    euVar.setClipToPadding(false);
                    euVar.j(new d2a(this, (byte) 1));
                    euVar.H0(new j0a(fk3Var, (byte) 4));
                    return zi4Var2;
                }
            case 7:
                tza tzaVar = (tza) obj;
                if (i == 0) {
                    tzaVar.m2(false);
                    a05 a05Var = tzaVar.T1;
                    if (a05Var == null) {
                        return null;
                    }
                    gyaVar = a05Var.P1;
                } else if (i == 1) {
                    gyaVar = tzaVar.P1;
                } else if (i != 2) {
                    return null;
                } else {
                    tzaVar.m2(true);
                    a05 a05Var2 = tzaVar.U1;
                    if (a05Var2 == null) {
                        return null;
                    }
                    gyaVar = a05Var2.P1;
                }
                gl.C2(gyaVar);
                FrameLayout frameLayout2 = new FrameLayout((Context) obj2);
                frameLayout2.addView(gyaVar, rxe.e(-1, -1, 119));
                return frameLayout2;
            case 8:
                FrameLayout frameLayout3 = new FrameLayout((Activity) obj2);
                frameLayout3.setOnClickListener(new jxa(this, (byte) 19));
                return frameLayout3;
            case 9:
                p4c p4cVar = (p4c) obj;
                t4c t4cVar = p4cVar.w0;
                if (i == 1) {
                    return p4cVar.W;
                }
                if (i == 2) {
                    i2 = ((e) t4cVar).currentAccount;
                    r0a r0aVar2 = new r0a(i2, t4cVar);
                    r0aVar2.b.j(new o4c((byte) 0));
                    r0aVar2.setUiCallback(p4cVar);
                    zi4Var = r0aVar2;
                } else {
                    zi4 zi4Var3 = new zi4(t4cVar);
                    zi4Var3.setChatPreviewDelegate(p4cVar.u0);
                    zi4Var3.setUiCallback(p4cVar);
                    zi4Var3.b.j(new o4c((byte) 1));
                    zi4Var = zi4Var3;
                }
                return zi4Var;
            case 10:
                return new xv8((Context) obj2, (byte) 22);
            default:
                zvc zvcVar = (zvc) obj;
                qec[] qecVarArr = zvcVar.z0;
                qec qecVar = qecVarArr[i];
                if (qecVar == null) {
                    Context context3 = (Context) obj2;
                    i3 = ((e) zvcVar).currentAccount;
                    i4 = ((e) zvcVar).classGuid;
                    d0 d0Var = new d0(this, i, (byte) 1);
                    huc hucVar = new huc(zvcVar);
                    huc hucVar2 = new huc(zvcVar);
                    vsbVar3 = ((e) zvcVar).resourceProvider;
                    if (i == 1) {
                        i5 = 3;
                    } else {
                        i5 = -1;
                    }
                    l44 l44Var = new l44(context3, i3, i4, false, d0Var, hucVar, hucVar2, vsbVar3, i5, 1);
                    qecVarArr[i] = l44Var;
                    zvcVar.g1(i);
                    j15Var = ((e) zvcVar).glassEngine;
                    j15Var.b(l44Var);
                    l44Var.setFocusableInTouchMode(false);
                    l44Var.setClipChildren(false);
                    l44Var.setClipToPadding(false);
                    if (i == 0) {
                        l44Var.x1();
                    } else {
                        l44Var.setSelectorType(9);
                        l44Var.setSelectorDrawableColor(0);
                    }
                    l44Var.g3.r = false;
                    l44Var.j(new lac(this, i));
                    qecVarArr[i] = l44Var;
                    return l44Var;
                }
                return qecVar;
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
                return ((xka) obj2).f.size() + 1;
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
                tza tzaVar = (tza) obj2;
                return (tzaVar.w1(true) ? 1 : 0) + (tzaVar.w1(false) ? 1 : 0) + 1;
            case 8:
                return 2;
            case 9:
                return ((ArrayList) obj).size();
            case 10:
                return 4;
            default:
                if (!((zvc) obj2).l0) {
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
                return ((nab) ((xka) this.c).f.get(i - 1)).E.hashCode();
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
                    return ue6.M0(2131746429, null);
                }
                return r8c.F0(((nab) ((xka) this.c).f.get(i - 1)).E);
            case 2:
                if (i != 1) {
                    if (i != 2) {
                        return ue6.M0(2131745429, null);
                    }
                    return ue6.M0(2131745432, null);
                }
                return ue6.M0(2131745458, null);
            case 6:
                ArrayList arrayList = (ArrayList) obj;
                if (((e2a) arrayList.get(i)).a == 0) {
                    return ue6.M0(2131745543, null);
                }
                if (((e2a) arrayList.get(i)).a == 1) {
                    return ue6.M0(2131752215, null);
                }
                if (((e2a) arrayList.get(i)).a == 4) {
                    return ue6.M0(2131754163, null);
                }
                if (((e2a) arrayList.get(i)).a == 6) {
                    return ue6.M0(2131745453, null);
                }
                if (((e2a) arrayList.get(i)).a == 2) {
                    return ue6.M0(2131751300, null);
                }
                if (((e2a) arrayList.get(i)).a == 5) {
                    return ue6.M0(2131746303, null);
                }
                qj4 qj4Var = sj4.k3[((e2a) arrayList.get(i)).b];
                String str = qj4Var.c;
                if (str != null) {
                    return str;
                }
                return ue6.M0(qj4Var.b, null);
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((m4c) arrayList2.get(i)).a == 0) {
                    return ue6.M0(2131745476, null);
                }
                if (((m4c) arrayList2.get(i)).a == 1) {
                    return ue6.M0(2131751300, null);
                }
                qj4 qj4Var2 = sj4.k3[((m4c) arrayList2.get(i)).b];
                String str2 = qj4Var2.c;
                if (str2 != null) {
                    return str2;
                }
                return ue6.M0(qj4Var2.b, null);
            case 11:
                if (i == 0) {
                    i2 = 2131742546;
                } else {
                    i2 = 2131742813;
                }
                return ue6.M0(i2, null);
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
                if (((e2a) arrayList.get(i)).a == 0) {
                    return 1;
                }
                if (((e2a) arrayList.get(i)).a == 1) {
                    return 3;
                }
                if (((e2a) arrayList.get(i)).a == 4) {
                    return 4;
                }
                if (((e2a) arrayList.get(i)).a == 2) {
                    return 2;
                }
                if (((e2a) arrayList.get(i)).a == 5) {
                    return 5;
                }
                if (((e2a) arrayList.get(i)).a == 6) {
                    return 6;
                }
                return ((e2a) arrayList.get(i)).a + i;
            case 7:
                return (i - (((tza) this.c).w1(false) ? 1 : 0)) + 1;
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((m4c) arrayList2.get(i)).a == 0) {
                    return 1;
                }
                if (((m4c) arrayList2.get(i)).a == 1) {
                    return 2;
                }
                return ((m4c) arrayList2.get(i)).a + i;
            case 11:
                return i;
        }
    }

    public final void l() {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.clear();
        arrayList.add(new e2a(0));
        fk3 fk3Var = (fk3) this.c;
        if (fk3Var.W0 == 0) {
            if (fk3Var.t0) {
                arrayList.add(new e2a(5));
            }
            arrayList.add(new e2a(1));
            arrayList.add(new e2a(4));
            arrayList.add(new e2a(6));
            if (!fk3Var.R0) {
                e2a e2aVar = new e2a(3);
                e2aVar.b = (byte) 0;
                arrayList.add(e2aVar);
                qj3 qj3Var = fk3Var.d1.H3;
                if (qj3Var == null || !qj3Var.c()) {
                    arrayList.add(new e2a(2));
                }
                e2a e2aVar2 = new e2a(3);
                e2aVar2.b = (byte) 1;
                arrayList.add(e2aVar2);
                e2a e2aVar3 = new e2a(3);
                e2aVar3.b = (byte) 2;
                arrayList.add(e2aVar3);
                e2a e2aVar4 = new e2a(3);
                e2aVar4.b = (byte) 3;
                arrayList.add(e2aVar4);
                e2a e2aVar5 = new e2a(3);
                e2aVar5.b = (byte) 4;
                arrayList.add(e2aVar5);
            }
        }
    }

    public mn0(lo0 lo0Var, l7a l7aVar) {
        this.a = (byte) 0;
        this.b = lo0Var;
        this.c = l7aVar;
    }

    private final void i(View view, int i, int i2) {
    }

    private final void j(View view, int i, int i2) {
    }

    private final void k(View view, int i, int i2) {
    }

    public mn0(fk3 fk3Var) {
        this.a = (byte) 6;
        this.c = fk3Var;
        this.b = new ArrayList();
        l();
    }

    public mn0(byte b, Context context, Object obj) {
        this.a = b;
        this.c = obj;
        this.b = context;
    }
}
