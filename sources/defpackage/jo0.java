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
public final class jo0 extends erc {
    public final byte a;
    public final Object b;
    public final Object c;

    public jo0(b8c b8cVar) {
        this.a = (byte) 9;
        this.c = b8cVar;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new z7c(0));
        z7c z7cVar = new z7c(2);
        z7cVar.b = (byte) 0;
        arrayList.add(z7cVar);
        z7c z7cVar2 = new z7c(2);
        z7cVar2.b = (byte) 1;
        arrayList.add(z7cVar2);
        z7c z7cVar3 = new z7c(2);
        z7cVar3.b = (byte) 2;
        arrayList.add(z7cVar3);
        z7c z7cVar4 = new z7c(2);
        z7cVar4.b = (byte) 3;
        arrayList.add(z7cVar4);
        z7c z7cVar5 = new z7c(2);
        z7cVar5.b = (byte) 4;
        arrayList.add(z7cVar5);
    }

    @Override
    public final void b(View view, int i, int i2) {
        eeb eebVar;
        o25 o25Var;
        e eVar;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return;
            case 1:
                os0 os0Var = (os0) view;
                foa foaVar = (foa) obj;
                if (i == 0) {
                    eebVar = foaVar.e;
                } else {
                    eebVar = (eeb) foaVar.f.get(i - 1);
                }
                eebVar.H(null);
                os0Var.setList(eebVar);
                os0Var.setVisibleHeight(foaVar.w);
                return;
            case 2:
                if (view instanceof sw1) {
                    ((sw1) view).a.td(((kw1) obj).J3);
                }
                WeakHashMap weakHashMap = aqc.a;
                qpc.c(view);
                return;
            case 3:
                zs7 zs7Var = (zs7) obj;
                vs7[] vs7VarArr = zs7Var.b;
                vs7VarArr[i].g.h3.O(false);
                vs7 vs7Var = vs7VarArr[i];
                if (!vs7Var.t) {
                    if (!vs7Var.B) {
                        zs7Var.t1(i);
                    } else {
                        zs7Var.s1(i, false);
                    }
                }
                zs7Var.b2(i, false);
                return;
            case 4:
                return;
            case 5:
                ((sj9) view).a(i2);
                return;
            case 6:
                il3 il3Var = (il3) obj;
                il3Var.P(view, i, il3Var.N0, true);
                return;
            case 7:
                h3b h3bVar = (h3b) obj;
                if (i2 == 0) {
                    h3bVar.n2(false);
                    o25Var = h3bVar.T1;
                    if (o25Var == null) {
                        return;
                    }
                } else if (i2 == 2) {
                    h3bVar.n2(true);
                    o25Var = h3bVar.U1;
                    if (o25Var == null) {
                        return;
                    }
                } else {
                    return;
                }
                u1b u1bVar = o25Var.P1;
                FrameLayout frameLayout = (FrameLayout) view;
                frameLayout.removeAllViews();
                bm.E2(u1bVar);
                frameLayout.addView(u1bVar);
                return;
            case 8:
                return;
            case 9:
                b8c b8cVar = (b8c) obj;
                b8cVar.M(view, i, b8cVar.e0, true);
                return;
            case 10:
                zqc zqcVar = (zqc) obj;
                SparseArray sparseArray = zqcVar.a;
                xqc xqcVar = (xqc) sparseArray.get(i);
                if (xqcVar != null) {
                    eVar = xqcVar.a;
                } else {
                    e a0 = zqcVar.a0(i);
                    xqc xqcVar2 = new xqc(a0);
                    sparseArray.put(i, xqcVar2);
                    eVar = a0;
                    xqcVar = xqcVar2;
                }
                if (!xqcVar.b) {
                    eVar.onFragmentCreate();
                    xqcVar.b = true;
                }
                eVar.setParentLayout(zqcVar.getParentLayout());
                eVar.setSimpleMenuOverlayHost(zqcVar);
                if (eVar.getFragmentView() == null) {
                    eVar.performCreateView((Context) this.b);
                    eVar.setTitleOverlayText(zqcVar.n, zqcVar.r, zqcVar.s);
                }
                FrameLayout frameLayout2 = (FrameLayout) view;
                frameLayout2.removeAllViews();
                View fragmentView = eVar.getFragmentView();
                bm.E2(fragmentView);
                if (!eVar.hasOwnBackground() && fragmentView.getBackground() == null) {
                    lxb.h(nwb.d6, null, fragmentView);
                }
                frameLayout2.addView(fragmentView, k1f.c(-1.0f, -1));
                if (eVar.getActionBar() != null && eVar.getActionBar().L) {
                    bm.E2(eVar.getActionBar());
                    frameLayout2.addView(eVar.getActionBar());
                }
                WeakHashMap weakHashMap2 = aqc.a;
                qpc.c(frameLayout2);
                zqcVar.checkSystemBarColors();
                zqcVar.Z();
                return;
            default:
                ozc.g1((gic) view, false);
                return;
        }
    }

    @Override
    public final View d(int i) {
        u1b u1bVar;
        kk4 kk4Var;
        int i2;
        int i3;
        int i4;
        iwb iwbVar;
        int i5;
        y35 y35Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    return ((ip0) obj2).b;
                }
                return ((raa) obj).b;
            case 1:
                return new os0((foa) obj, (Context) obj2);
            case 2:
                Context context = (Context) obj2;
                kw1 kw1Var = (kw1) obj;
                if (i == 0) {
                    return new wv1(kw1Var, context);
                }
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 7);
                bundle.putInt("searchType", i);
                bundle.putString("searchHashtag", kw1Var.J3);
                us1 us1Var = new us1(context, kw1Var.getParentLayout(), bundle, (byte) 0);
                us1Var.h = false;
                rw1 rw1Var = us1Var.a;
                rw1Var.N.a = kw1Var.N;
                rw1Var.Ba = kw1Var.Da;
                rw1Var.Ca = kw1Var;
                rw1Var.p9 = new fid(this, (byte) 17);
                return us1Var;
            case 3:
                zs7 zs7Var = (zs7) obj;
                vs7 vs7Var = zs7Var.b[i];
                Context context2 = (Context) obj2;
                vs7Var.g = zs7Var.B0(context2, i);
                vs7Var.h = null;
                os7 os7Var = new os7(this, (Context) obj2, vs7Var.g, zs7.a0(zs7Var), new xh7(this, i, (byte) 3), i);
                vs7Var.i = os7Var;
                sm0 sm0Var = zs7Var.getBaseSimpleGlass().c;
                wm0 r = v2e.r(zs7.b0(zs7Var));
                View view = os7Var.d;
                view.setElevation(0.0f);
                qm0 c = sm0Var.c(view, null, false);
                c.q(r);
                c.s(bm.M(20.0f));
                view.setBackground(c);
                view.setClipToOutline(false);
                os7Var.setClipChildren(false);
                os7Var.setClipToPadding(false);
                zs7Var.C0(context2, i);
                vs7Var.i.addView(vs7Var.j, k1f.e(-2, 60, 49));
                zs7Var.c2(i);
                return vs7Var.i;
            case 4:
                FrameLayout frameLayout = new FrameLayout((Activity) obj2);
                frameLayout.setOnClickListener(new sc7(this, (byte) 25));
                return frameLayout;
            case 5:
                return new sj9((tj9) obj, (Context) obj2);
            case 6:
                il3 il3Var = (il3) obj;
                bm3 bm3Var = il3Var.M0;
                if (i == 1) {
                    return il3Var.a0;
                }
                if (i == 3) {
                    return il3Var.i0;
                }
                if (i == 4) {
                    return il3Var.n0;
                }
                if (i == 5) {
                    return il3Var.u0;
                }
                if (i == 2) {
                    y3a y3aVar = new y3a(il3Var.K0, bm3Var);
                    il3Var.J0 = y3aVar;
                    y3aVar.b(il3Var.W0, il3Var.X0, false);
                    il3Var.J0.b.setClipToPadding(false);
                    il3Var.J0.b.j(new i5a(this, (byte) 0));
                    il3Var.J0.b.H0(new ku9(il3Var, (byte) 14));
                    il3Var.J0.setUiCallback(il3Var);
                    return il3Var.J0;
                } else if (i == 6) {
                    return il3Var.s0;
                } else {
                    kk4 kk4Var2 = new kk4(bm3Var);
                    kk4Var2.setChatPreviewDelegate(il3Var.S0);
                    kk4Var2.setUiCallback(il3Var);
                    kk4Var2.j(il3Var.W0, il3Var.X0, false);
                    sm0 sm0Var2 = il3Var.Z0;
                    if (sm0Var2 != null) {
                        kk4Var2.setBlurredBackgroundDrawableFactory(sm0Var2);
                    }
                    cv cvVar = kk4Var2.b;
                    cvVar.setClipToPadding(false);
                    cvVar.j(new i5a(this, (byte) 1));
                    cvVar.H0(new ku9(il3Var, (byte) 14));
                    return kk4Var2;
                }
            case 7:
                h3b h3bVar = (h3b) obj;
                if (i == 0) {
                    h3bVar.n2(false);
                    o25 o25Var = h3bVar.T1;
                    if (o25Var == null) {
                        return null;
                    }
                    u1bVar = o25Var.P1;
                } else if (i == 1) {
                    u1bVar = h3bVar.P1;
                } else if (i != 2) {
                    return null;
                } else {
                    h3bVar.n2(true);
                    o25 o25Var2 = h3bVar.U1;
                    if (o25Var2 == null) {
                        return null;
                    }
                    u1bVar = o25Var2.P1;
                }
                bm.E2(u1bVar);
                FrameLayout frameLayout2 = new FrameLayout((Context) obj2);
                frameLayout2.addView(u1bVar, k1f.e(-1, -1, 119));
                return frameLayout2;
            case 8:
                FrameLayout frameLayout3 = new FrameLayout((Activity) obj2);
                frameLayout3.setOnClickListener(new lra(this, (byte) 23));
                return frameLayout3;
            case 9:
                b8c b8cVar = (b8c) obj;
                f8c f8cVar = b8cVar.w0;
                if (i == 1) {
                    return b8cVar.W;
                }
                if (i == 2) {
                    i2 = ((e) f8cVar).currentAccount;
                    y3a y3aVar2 = new y3a(i2, f8cVar);
                    y3aVar2.setUiCallback(b8cVar);
                    kk4Var = y3aVar2;
                } else {
                    kk4 kk4Var3 = new kk4(f8cVar);
                    kk4Var3.setChatPreviewDelegate(b8cVar.u0);
                    kk4Var3.setUiCallback(b8cVar);
                    kk4Var = kk4Var3;
                }
                return kk4Var;
            case 10:
                return new mz8((Context) obj2, (byte) 22);
            default:
                ozc ozcVar = (ozc) obj;
                gic[] gicVarArr = ozcVar.z0;
                gic gicVar = gicVarArr[i];
                if (gicVar == null) {
                    Context context3 = (Context) obj2;
                    i3 = ((e) ozcVar).currentAccount;
                    i4 = ((e) ozcVar).classGuid;
                    d0 d0Var = new d0(this, i, (byte) 1);
                    xxc xxcVar = new xxc(ozcVar);
                    xxc xxcVar2 = new xxc(ozcVar);
                    iwbVar = ((e) ozcVar).resourceProvider;
                    if (i == 1) {
                        i5 = 3;
                    } else {
                        i5 = -1;
                    }
                    p54 p54Var = new p54(context3, i3, i4, false, d0Var, xxcVar, xxcVar2, iwbVar, i5, 1);
                    gicVarArr[i] = p54Var;
                    ozcVar.h1(i);
                    y35Var = ((e) ozcVar).glassEngine;
                    y35Var.b(p54Var);
                    p54Var.setFocusableInTouchMode(false);
                    p54Var.setClipChildren(false);
                    p54Var.setClipToPadding(false);
                    if (i == 0) {
                        p54Var.y1();
                    } else {
                        p54Var.setSelectorType(9);
                        p54Var.setSelectorDrawableColor(0);
                    }
                    p54Var.h3.r = false;
                    p54Var.j(new ydc(this, i));
                    gicVarArr[i] = p54Var;
                    return p54Var;
                }
                return gicVar;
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
                return ((foa) obj2).f.size() + 1;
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
                h3b h3bVar = (h3b) obj2;
                return (h3bVar.w1(true) ? 1 : 0) + (h3bVar.w1(false) ? 1 : 0) + 1;
            case 8:
                return 2;
            case 9:
                return ((ArrayList) obj).size();
            case 10:
                return 4;
            default:
                if (!((ozc) obj2).l0) {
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
                return ((eeb) ((foa) this.c).f.get(i - 1)).E.hashCode();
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
                    return kh6.M0(2131746376, null);
                }
                return dcc.G0(((eeb) ((foa) this.c).f.get(i - 1)).E);
            case 2:
                if (i != 1) {
                    if (i != 2) {
                        return kh6.M0(2131745373, null);
                    }
                    return kh6.M0(2131745376, null);
                }
                return kh6.M0(2131745402, null);
            case 6:
                ArrayList arrayList = (ArrayList) obj;
                if (((j5a) arrayList.get(i)).a == 0) {
                    return kh6.M0(2131745487, null);
                }
                if (((j5a) arrayList.get(i)).a == 1) {
                    return kh6.M0(2131752216, null);
                }
                if (((j5a) arrayList.get(i)).a == 4) {
                    return kh6.M0(2131754163, null);
                }
                if (((j5a) arrayList.get(i)).a == 6) {
                    return kh6.M0(2131745397, null);
                }
                if (((j5a) arrayList.get(i)).a == 2) {
                    return kh6.M0(2131751301, null);
                }
                if (((j5a) arrayList.get(i)).a == 5) {
                    return kh6.M0(2131746250, null);
                }
                bl4 bl4Var = dl4.l3[((j5a) arrayList.get(i)).b];
                String str = bl4Var.c;
                if (str != null) {
                    return str;
                }
                return kh6.M0(bl4Var.b, null);
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((z7c) arrayList2.get(i)).a == 0) {
                    return kh6.M0(2131745420, null);
                }
                if (((z7c) arrayList2.get(i)).a == 1) {
                    return kh6.M0(2131751301, null);
                }
                bl4 bl4Var2 = dl4.l3[((z7c) arrayList2.get(i)).b];
                String str2 = bl4Var2.c;
                if (str2 != null) {
                    return str2;
                }
                return kh6.M0(bl4Var2.b, null);
            case 11:
                if (i == 0) {
                    i2 = 2131742487;
                } else {
                    i2 = 2131742754;
                }
                return kh6.M0(i2, null);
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
                if (((j5a) arrayList.get(i)).a == 0) {
                    return 1;
                }
                if (((j5a) arrayList.get(i)).a == 1) {
                    return 3;
                }
                if (((j5a) arrayList.get(i)).a == 4) {
                    return 4;
                }
                if (((j5a) arrayList.get(i)).a == 2) {
                    return 2;
                }
                if (((j5a) arrayList.get(i)).a == 5) {
                    return 5;
                }
                if (((j5a) arrayList.get(i)).a == 6) {
                    return 6;
                }
                return ((j5a) arrayList.get(i)).a + i;
            case 7:
                return (i - (((h3b) this.c).w1(false) ? 1 : 0)) + 1;
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((z7c) arrayList2.get(i)).a == 0) {
                    return 1;
                }
                if (((z7c) arrayList2.get(i)).a == 1) {
                    return 2;
                }
                return ((z7c) arrayList2.get(i)).a + i;
            case 11:
                return i;
        }
    }

    public final void l() {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.clear();
        arrayList.add(new j5a(0));
        il3 il3Var = (il3) this.c;
        if (il3Var.V0 == 0) {
            if (il3Var.t0) {
                arrayList.add(new j5a(5));
            }
            arrayList.add(new j5a(1));
            arrayList.add(new j5a(4));
            arrayList.add(new j5a(6));
            if (!il3Var.R0) {
                j5a j5aVar = new j5a(3);
                j5aVar.b = (byte) 0;
                arrayList.add(j5aVar);
                tk3 tk3Var = il3Var.c1.H3;
                if (tk3Var == null || !tk3Var.c()) {
                    arrayList.add(new j5a(2));
                }
                j5a j5aVar2 = new j5a(3);
                j5aVar2.b = (byte) 1;
                arrayList.add(j5aVar2);
                j5a j5aVar3 = new j5a(3);
                j5aVar3.b = (byte) 2;
                arrayList.add(j5aVar3);
                j5a j5aVar4 = new j5a(3);
                j5aVar4.b = (byte) 3;
                arrayList.add(j5aVar4);
                j5a j5aVar5 = new j5a(3);
                j5aVar5.b = (byte) 4;
                arrayList.add(j5aVar5);
            }
        }
    }

    public jo0(ip0 ip0Var, raa raaVar) {
        this.a = (byte) 0;
        this.b = ip0Var;
        this.c = raaVar;
    }

    private final void i(View view, int i, int i2) {
    }

    private final void j(View view, int i, int i2) {
    }

    private final void k(View view, int i, int i2) {
    }

    public jo0(il3 il3Var) {
        this.a = (byte) 6;
        this.c = il3Var;
        this.b = new ArrayList();
        l();
    }

    public jo0(byte b, Context context, Object obj) {
        this.a = b;
        this.c = obj;
        this.b = context;
    }
}
