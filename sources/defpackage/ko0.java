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
public final class ko0 extends nsc {
    public final byte a;
    public final Object b;
    public final Object c;

    public ko0(o9c o9cVar) {
        this.a = (byte) 9;
        this.c = o9cVar;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new m9c(0));
        m9c m9cVar = new m9c(2);
        m9cVar.b = (byte) 0;
        arrayList.add(m9cVar);
        m9c m9cVar2 = new m9c(2);
        m9cVar2.b = (byte) 1;
        arrayList.add(m9cVar2);
        m9c m9cVar3 = new m9c(2);
        m9cVar3.b = (byte) 2;
        arrayList.add(m9cVar3);
        m9c m9cVar4 = new m9c(2);
        m9cVar4.b = (byte) 3;
        arrayList.add(m9cVar4);
        m9c m9cVar5 = new m9c(2);
        m9cVar5.b = (byte) 4;
        arrayList.add(m9cVar5);
    }

    @Override
    public final void b(View view, int i, int i2) {
        lfb lfbVar;
        b35 b35Var;
        e eVar;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return;
            case 1:
                ps0 ps0Var = (ps0) view;
                hpa hpaVar = (hpa) obj;
                if (i == 0) {
                    lfbVar = hpaVar.e;
                } else {
                    lfbVar = (lfb) hpaVar.f.get(i - 1);
                }
                lfbVar.H(null);
                ps0Var.setList(lfbVar);
                ps0Var.setVisibleHeight(hpaVar.w);
                return;
            case 2:
                if (view instanceof pw1) {
                    ((pw1) view).a.sd(((gw1) obj).J3);
                }
                WeakHashMap weakHashMap = jrc.a;
                zqc.c(view);
                return;
            case 3:
                jt7 jt7Var = (jt7) obj;
                ft7[] ft7VarArr = jt7Var.b;
                ft7VarArr[i].g.h3.O(false);
                ft7 ft7Var = ft7VarArr[i];
                if (!ft7Var.t) {
                    if (!ft7Var.B) {
                        jt7Var.u1(i);
                    } else {
                        jt7Var.t1(i, false);
                    }
                }
                jt7Var.c2(i, false);
                return;
            case 4:
                return;
            case 5:
                ((kk9) view).a(i2);
                return;
            case 6:
                ul3 ul3Var = (ul3) obj;
                ul3Var.P(view, i, ul3Var.N0, true);
                return;
            case 7:
                p4b p4bVar = (p4b) obj;
                if (i2 == 0) {
                    p4bVar.o2(false);
                    b35Var = p4bVar.T1;
                    if (b35Var == null) {
                        return;
                    }
                } else if (i2 == 2) {
                    p4bVar.o2(true);
                    b35Var = p4bVar.U1;
                    if (b35Var == null) {
                        return;
                    }
                } else {
                    return;
                }
                a3b a3bVar = b35Var.P1;
                FrameLayout frameLayout = (FrameLayout) view;
                frameLayout.removeAllViews();
                bm.E2(a3bVar);
                frameLayout.addView(a3bVar);
                return;
            case 8:
                return;
            case 9:
                o9c o9cVar = (o9c) obj;
                o9cVar.M(view, i, o9cVar.e0, true);
                return;
            case 10:
                isc iscVar = (isc) obj;
                SparseArray sparseArray = iscVar.a;
                gsc gscVar = (gsc) sparseArray.get(i);
                if (gscVar != null) {
                    eVar = gscVar.a;
                } else {
                    e b0 = iscVar.b0(i);
                    gsc gscVar2 = new gsc(b0);
                    sparseArray.put(i, gscVar2);
                    eVar = b0;
                    gscVar = gscVar2;
                }
                if (!gscVar.b) {
                    eVar.onFragmentCreate();
                    gscVar.b = true;
                }
                eVar.setParentLayout(iscVar.getParentLayout());
                eVar.setSimpleMenuOverlayHost(iscVar);
                if (eVar.getFragmentView() == null) {
                    eVar.performCreateView((Context) this.b);
                    eVar.setTitleOverlayText(iscVar.n, iscVar.r, iscVar.s);
                }
                FrameLayout frameLayout2 = (FrameLayout) view;
                frameLayout2.removeAllViews();
                View fragmentView = eVar.getFragmentView();
                bm.E2(fragmentView);
                if (!eVar.hasOwnBackground() && fragmentView.getBackground() == null) {
                    xyb.h(vxb.X5, null, fragmentView);
                }
                frameLayout2.addView(fragmentView, x2f.c(-1.0f, -1));
                if (eVar.getActionBar() != null && eVar.getActionBar().L) {
                    bm.E2(eVar.getActionBar());
                    frameLayout2.addView(eVar.getActionBar());
                }
                WeakHashMap weakHashMap2 = jrc.a;
                zqc.c(frameLayout2);
                iscVar.checkSystemBarColors();
                iscVar.a0();
                return;
            default:
                z0d.h1((pjc) view, false);
                return;
        }
    }

    @Override
    public final View d(int i) {
        a3b a3bVar;
        wk4 wk4Var;
        int i2;
        int i3;
        int i4;
        rxb rxbVar;
        int i5;
        j45 j45Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    return ((jp0) obj2).b;
                }
                return ((oba) obj).b;
            case 1:
                return new ps0((hpa) obj, (Context) obj2);
            case 2:
                Context context = (Context) obj2;
                gw1 gw1Var = (gw1) obj;
                if (i == 0) {
                    return new sv1(gw1Var, context);
                }
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 7);
                bundle.putInt("searchType", i);
                bundle.putString("searchHashtag", gw1Var.J3);
                ss1 ss1Var = new ss1(context, gw1Var.getParentLayout(), bundle, (byte) 0);
                ss1Var.h = false;
                ow1 ow1Var = ss1Var.a;
                ow1Var.N.a = gw1Var.N;
                ow1Var.Ea = gw1Var.Ga;
                ow1Var.Fa = gw1Var;
                ow1Var.p9 = new vv9(this, (byte) 18);
                return ss1Var;
            case 3:
                jt7 jt7Var = (jt7) obj;
                ft7 ft7Var = jt7Var.b[i];
                Context context2 = (Context) obj2;
                ft7Var.g = jt7Var.C0(context2, i);
                ft7Var.h = null;
                ys7 ys7Var = new ys7(this, (Context) obj2, ft7Var.g, jt7.b0(jt7Var), new gi7(this, i, (byte) 3), i);
                ft7Var.i = ys7Var;
                tm0 tm0Var = jt7Var.getBaseSimpleGlass().c;
                xm0 r = g4e.r(jt7.c0(jt7Var));
                View view = ys7Var.d;
                view.setElevation(0.0f);
                rm0 c = tm0Var.c(view, null, false);
                c.q(r);
                c.s(bm.M(20.0f));
                view.setBackground(c);
                view.setClipToOutline(false);
                ys7Var.setClipChildren(false);
                ys7Var.setClipToPadding(false);
                jt7Var.D0(context2, i);
                ft7Var.i.addView(ft7Var.j, x2f.e(-2, 60, 49));
                jt7Var.d2(i);
                return ft7Var.i;
            case 4:
                FrameLayout frameLayout = new FrameLayout((Activity) obj2);
                frameLayout.setOnClickListener(new zb7(this, (byte) 26));
                return frameLayout;
            case 5:
                return new kk9((lk9) obj, (Context) obj2);
            case 6:
                ul3 ul3Var = (ul3) obj;
                nm3 nm3Var = ul3Var.M0;
                if (i == 1) {
                    return ul3Var.a0;
                }
                if (i == 3) {
                    return ul3Var.i0;
                }
                if (i == 4) {
                    return ul3Var.n0;
                }
                if (i == 5) {
                    return ul3Var.u0;
                }
                if (i == 2) {
                    u4a u4aVar = new u4a(ul3Var.K0, nm3Var);
                    ul3Var.J0 = u4aVar;
                    u4aVar.b(ul3Var.W0, ul3Var.X0, false);
                    ul3Var.J0.b.setClipToPadding(false);
                    ul3Var.J0.b.k(new e6a(this, (byte) 0));
                    ul3Var.J0.b.I0(new fv9(ul3Var, (byte) 15));
                    ul3Var.J0.setUiCallback(ul3Var);
                    return ul3Var.J0;
                } else if (i == 6) {
                    return ul3Var.s0;
                } else {
                    wk4 wk4Var2 = new wk4(nm3Var);
                    wk4Var2.setChatPreviewDelegate(ul3Var.S0);
                    wk4Var2.setUiCallback(ul3Var);
                    wk4Var2.j(ul3Var.W0, ul3Var.X0, false);
                    tm0 tm0Var2 = ul3Var.Z0;
                    if (tm0Var2 != null) {
                        wk4Var2.setBlurredBackgroundDrawableFactory(tm0Var2);
                    }
                    cv cvVar = wk4Var2.b;
                    cvVar.setClipToPadding(false);
                    cvVar.k(new e6a(this, (byte) 1));
                    cvVar.I0(new fv9(ul3Var, (byte) 15));
                    return wk4Var2;
                }
            case 7:
                p4b p4bVar = (p4b) obj;
                if (i == 0) {
                    p4bVar.o2(false);
                    b35 b35Var = p4bVar.T1;
                    if (b35Var == null) {
                        return null;
                    }
                    a3bVar = b35Var.P1;
                } else if (i == 1) {
                    a3bVar = p4bVar.P1;
                } else if (i != 2) {
                    return null;
                } else {
                    p4bVar.o2(true);
                    b35 b35Var2 = p4bVar.U1;
                    if (b35Var2 == null) {
                        return null;
                    }
                    a3bVar = b35Var2.P1;
                }
                bm.E2(a3bVar);
                FrameLayout frameLayout2 = new FrameLayout((Context) obj2);
                frameLayout2.addView(a3bVar, x2f.e(-1, -1, 119));
                return frameLayout2;
            case 8:
                FrameLayout frameLayout3 = new FrameLayout((Activity) obj2);
                frameLayout3.setOnClickListener(new jra(this, (byte) 23));
                return frameLayout3;
            case 9:
                o9c o9cVar = (o9c) obj;
                s9c s9cVar = o9cVar.w0;
                if (i == 1) {
                    return o9cVar.W;
                }
                if (i == 2) {
                    i2 = ((e) s9cVar).currentAccount;
                    u4a u4aVar2 = new u4a(i2, s9cVar);
                    u4aVar2.setUiCallback(o9cVar);
                    wk4Var = u4aVar2;
                } else {
                    wk4 wk4Var3 = new wk4(s9cVar);
                    wk4Var3.setChatPreviewDelegate(o9cVar.u0);
                    wk4Var3.setUiCallback(o9cVar);
                    wk4Var = wk4Var3;
                }
                return wk4Var;
            case 10:
                return new e09((Context) obj2, (byte) 22);
            default:
                z0d z0dVar = (z0d) obj;
                pjc[] pjcVarArr = z0dVar.z0;
                pjc pjcVar = pjcVarArr[i];
                if (pjcVar == null) {
                    Context context3 = (Context) obj2;
                    i3 = ((e) z0dVar).currentAccount;
                    i4 = ((e) z0dVar).classGuid;
                    d0 d0Var = new d0(this, i, (byte) 1);
                    hzc hzcVar = new hzc(z0dVar);
                    hzc hzcVar2 = new hzc(z0dVar);
                    rxbVar = ((e) z0dVar).resourceProvider;
                    if (i == 1) {
                        i5 = 3;
                    } else {
                        i5 = -1;
                    }
                    b64 b64Var = new b64(context3, i3, i4, false, d0Var, hzcVar, hzcVar2, rxbVar, i5, 1);
                    pjcVarArr[i] = b64Var;
                    z0dVar.i1(i);
                    j45Var = ((e) z0dVar).glassEngine;
                    j45Var.b(b64Var);
                    b64Var.setFocusableInTouchMode(false);
                    b64Var.setClipChildren(false);
                    b64Var.setClipToPadding(false);
                    if (i == 0) {
                        b64Var.y1();
                    } else {
                        b64Var.setSelectorType(9);
                        b64Var.setSelectorDrawableColor(0);
                    }
                    b64Var.h3.r = false;
                    b64Var.k(new mfc(this, i));
                    pjcVarArr[i] = b64Var;
                    return b64Var;
                }
                return pjcVar;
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
                return ((hpa) obj2).f.size() + 1;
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
                p4b p4bVar = (p4b) obj2;
                return (p4bVar.y1(true) ? 1 : 0) + (p4bVar.y1(false) ? 1 : 0) + 1;
            case 8:
                return 2;
            case 9:
                return ((ArrayList) obj).size();
            case 10:
                return 4;
            default:
                if (!((z0d) obj2).l0) {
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
                return ((lfb) ((hpa) this.c).f.get(i - 1)).E.hashCode();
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
                    return fi6.M0(2131746352, null);
                }
                return qdc.G0(((lfb) ((hpa) this.c).f.get(i - 1)).E);
            case 2:
                if (i != 1) {
                    if (i != 2) {
                        return fi6.M0(2131745349, null);
                    }
                    return fi6.M0(2131745352, null);
                }
                return fi6.M0(2131745378, null);
            case 6:
                ArrayList arrayList = (ArrayList) obj;
                if (((f6a) arrayList.get(i)).a == 0) {
                    return fi6.M0(2131745463, null);
                }
                if (((f6a) arrayList.get(i)).a == 1) {
                    return fi6.M0(2131752217, null);
                }
                if (((f6a) arrayList.get(i)).a == 4) {
                    return fi6.M0(2131754163, null);
                }
                if (((f6a) arrayList.get(i)).a == 6) {
                    return fi6.M0(2131745373, null);
                }
                if (((f6a) arrayList.get(i)).a == 2) {
                    return fi6.M0(2131751302, null);
                }
                if (((f6a) arrayList.get(i)).a == 5) {
                    return fi6.M0(2131746226, null);
                }
                nl4 nl4Var = pl4.l3[((f6a) arrayList.get(i)).b];
                String str = nl4Var.c;
                if (str != null) {
                    return str;
                }
                return fi6.M0(nl4Var.b, null);
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((m9c) arrayList2.get(i)).a == 0) {
                    return fi6.M0(2131745396, null);
                }
                if (((m9c) arrayList2.get(i)).a == 1) {
                    return fi6.M0(2131751302, null);
                }
                nl4 nl4Var2 = pl4.l3[((m9c) arrayList2.get(i)).b];
                String str2 = nl4Var2.c;
                if (str2 != null) {
                    return str2;
                }
                return fi6.M0(nl4Var2.b, null);
            case 11:
                if (i == 0) {
                    i2 = 2131742453;
                } else {
                    i2 = 2131742723;
                }
                return fi6.M0(i2, null);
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
                if (((f6a) arrayList.get(i)).a == 0) {
                    return 1;
                }
                if (((f6a) arrayList.get(i)).a == 1) {
                    return 3;
                }
                if (((f6a) arrayList.get(i)).a == 4) {
                    return 4;
                }
                if (((f6a) arrayList.get(i)).a == 2) {
                    return 2;
                }
                if (((f6a) arrayList.get(i)).a == 5) {
                    return 5;
                }
                if (((f6a) arrayList.get(i)).a == 6) {
                    return 6;
                }
                return ((f6a) arrayList.get(i)).a + i;
            case 7:
                return (i - (((p4b) this.c).y1(false) ? 1 : 0)) + 1;
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((m9c) arrayList2.get(i)).a == 0) {
                    return 1;
                }
                if (((m9c) arrayList2.get(i)).a == 1) {
                    return 2;
                }
                return ((m9c) arrayList2.get(i)).a + i;
            case 11:
                return i;
        }
    }

    public final void l() {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.clear();
        arrayList.add(new f6a(0));
        ul3 ul3Var = (ul3) this.c;
        if (ul3Var.V0 == 0) {
            if (ul3Var.t0) {
                arrayList.add(new f6a(5));
            }
            arrayList.add(new f6a(1));
            arrayList.add(new f6a(4));
            arrayList.add(new f6a(6));
            if (!ul3Var.R0) {
                f6a f6aVar = new f6a(3);
                f6aVar.b = (byte) 0;
                arrayList.add(f6aVar);
                fl3 fl3Var = ul3Var.c1.H3;
                if (fl3Var == null || !fl3Var.c()) {
                    arrayList.add(new f6a(2));
                }
                f6a f6aVar2 = new f6a(3);
                f6aVar2.b = (byte) 1;
                arrayList.add(f6aVar2);
                f6a f6aVar3 = new f6a(3);
                f6aVar3.b = (byte) 2;
                arrayList.add(f6aVar3);
                f6a f6aVar4 = new f6a(3);
                f6aVar4.b = (byte) 3;
                arrayList.add(f6aVar4);
                f6a f6aVar5 = new f6a(3);
                f6aVar5.b = (byte) 4;
                arrayList.add(f6aVar5);
            }
        }
    }

    public ko0(jp0 jp0Var, oba obaVar) {
        this.a = (byte) 0;
        this.b = jp0Var;
        this.c = obaVar;
    }

    private final void i(View view, int i, int i2) {
    }

    private final void j(View view, int i, int i2) {
    }

    private final void k(View view, int i, int i2) {
    }

    public ko0(ul3 ul3Var) {
        this.a = (byte) 6;
        this.c = ul3Var;
        this.b = new ArrayList();
        l();
    }

    public ko0(byte b, Context context, Object obj) {
        this.a = b;
        this.c = obj;
        this.b = context;
    }
}
