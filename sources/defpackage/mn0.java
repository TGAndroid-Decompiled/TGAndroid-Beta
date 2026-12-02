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
public final class mn0 extends tnc {
    public final byte a;
    public final Object b;
    public final Object c;

    public mn0(u4c u4cVar) {
        this.a = (byte) 9;
        this.c = u4cVar;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new r4c(0));
        r4c r4cVar = new r4c(2);
        r4cVar.b = (byte) 0;
        arrayList.add(r4cVar);
        r4c r4cVar2 = new r4c(2);
        r4cVar2.b = (byte) 1;
        arrayList.add(r4cVar2);
        r4c r4cVar3 = new r4c(2);
        r4cVar3.b = (byte) 2;
        arrayList.add(r4cVar3);
        r4c r4cVar4 = new r4c(2);
        r4cVar4.b = (byte) 3;
        arrayList.add(r4cVar4);
        r4c r4cVar5 = new r4c(2);
        r4cVar5.b = (byte) 4;
        arrayList.add(r4cVar5);
    }

    @Override
    public final void b(View view, int i, int i2) {
        rab rabVar;
        a05 a05Var;
        e eVar;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return;
            case 1:
                rr0 rr0Var = (rr0) view;
                bla blaVar = (bla) obj;
                if (i == 0) {
                    rabVar = blaVar.e;
                } else {
                    rabVar = (rab) blaVar.f.get(i - 1);
                }
                rabVar.H(null);
                rr0Var.setList(rabVar);
                rr0Var.setVisibleHeight(blaVar.w);
                return;
            case 2:
                if (view instanceof wv1) {
                    ((wv1) view).a.qd(((ov1) obj).J3);
                }
                WeakHashMap weakHashMap = pmc.a;
                fmc.c(view);
                return;
            case 3:
                hq7 hq7Var = (hq7) obj;
                eq7[] eq7VarArr = hq7Var.b;
                eq7VarArr[i].g.g3.O(false);
                eq7 eq7Var = eq7VarArr[i];
                if (!eq7Var.t) {
                    boolean z = eq7Var.A;
                    if (!z) {
                        if ((i == 0 || i == 1) && !eq7Var.z && !z && !hq7Var.h) {
                            eq7Var.z = true;
                            vi7 messagesStorage = hq7Var.getMessagesStorage();
                            messagesStorage.a.c(new j95(messagesStorage, i, new u61(hq7Var, eq7Var, i, (byte) 3), (byte) 15));
                        }
                    } else {
                        hq7Var.R0(i, false);
                    }
                }
                hq7Var.t1(i, false);
                return;
            case 4:
                return;
            case 5:
                ((hg9) view).a(i2);
                return;
            case 6:
                fk3 fk3Var = (fk3) obj;
                fk3Var.P(view, i, fk3Var.N0, true);
                return;
            case 7:
                xza xzaVar = (xza) obj;
                if (i2 == 0) {
                    xzaVar.m2(false);
                    a05Var = xzaVar.T1;
                    if (a05Var == null) {
                        return;
                    }
                } else if (i2 == 2) {
                    xzaVar.m2(true);
                    a05Var = xzaVar.U1;
                    if (a05Var == null) {
                        return;
                    }
                } else {
                    return;
                }
                kya kyaVar = a05Var.P1;
                FrameLayout frameLayout = (FrameLayout) view;
                frameLayout.removeAllViews();
                gl.C2(kyaVar);
                frameLayout.addView(kyaVar);
                return;
            case 8:
                return;
            case 9:
                u4c u4cVar = (u4c) obj;
                u4cVar.M(view, i, u4cVar.e0, true);
                return;
            case 10:
                onc oncVar = (onc) obj;
                SparseArray sparseArray = oncVar.a;
                mnc mncVar = (mnc) sparseArray.get(i);
                if (mncVar != null) {
                    eVar = mncVar.a;
                } else {
                    e a0 = oncVar.a0(i);
                    mnc mncVar2 = new mnc(a0);
                    sparseArray.put(i, mncVar2);
                    eVar = a0;
                    mncVar = mncVar2;
                }
                if (!mncVar.b) {
                    eVar.onFragmentCreate();
                    mncVar.b = true;
                }
                eVar.setParentLayout(oncVar.getParentLayout());
                eVar.setSimpleMenuOverlayHost(oncVar);
                if (eVar.getFragmentView() == null) {
                    eVar.performCreateView((Context) this.b);
                    eVar.setTitleOverlayText(oncVar.n, oncVar.r, oncVar.s);
                }
                FrameLayout frameLayout2 = (FrameLayout) view;
                frameLayout2.removeAllViews();
                View fragmentView = eVar.getFragmentView();
                gl.C2(fragmentView);
                if (!eVar.hasOwnBackground() && fragmentView.getBackground() == null) {
                    cub.h(etb.d6, null, fragmentView);
                }
                frameLayout2.addView(fragmentView, vxe.c(-1.0f, -1));
                if (eVar.getActionBar() != null && eVar.getActionBar().L) {
                    gl.C2(eVar.getActionBar());
                    frameLayout2.addView(eVar.getActionBar());
                }
                WeakHashMap weakHashMap2 = pmc.a;
                fmc.c(frameLayout2);
                oncVar.checkSystemBarColors();
                oncVar.Z();
                return;
            default:
                dwc.g1((vec) view, false);
                return;
        }
    }

    @Override
    public final View d(int i) {
        atb atbVar;
        atb atbVar2;
        kya kyaVar;
        zi4 zi4Var;
        int i2;
        int i3;
        int i4;
        atb atbVar3;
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
                return ((p7a) obj).b;
            case 1:
                return new rr0((bla) obj, (Context) obj2);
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
                vv1Var.p9 = new vr9(this, (byte) 16);
                return wr1Var;
            case 3:
                hq7 hq7Var = (hq7) obj;
                eq7 eq7Var = hq7Var.b[i];
                Context context2 = (Context) obj2;
                eq7Var.g = hq7Var.r0(context2, i);
                eq7Var.h = null;
                dq7 dq7Var = eq7Var.g;
                atbVar = ((e) hq7Var).resourceProvider;
                wp7 wp7Var = new wp7(this, (Context) obj2, dq7Var, atbVar, new xh7(this, i, (byte) 1), i);
                eq7Var.i = wp7Var;
                wl0 wl0Var = hq7Var.getBaseSimpleGlass().c;
                atbVar2 = ((e) hq7Var).resourceProvider;
                zl0 r = izd.r(atbVar2);
                View view = wp7Var.d;
                view.setElevation(0.0f);
                ul0 c = wl0Var.c(view, null, false);
                c.q(r);
                c.s(gl.M(20.0f));
                view.setBackground(c);
                view.setClipToOutline(false);
                wp7Var.setClipChildren(false);
                wp7Var.setClipToPadding(false);
                hq7Var.s0(context2, i);
                eq7Var.i.addView(eq7Var.j, vxe.e(-2, 52, 49));
                hq7Var.u1(i);
                return eq7Var.i;
            case 4:
                FrameLayout frameLayout = new FrameLayout((Activity) obj2);
                frameLayout.setOnClickListener(new yu7(this, (byte) 22));
                return frameLayout;
            case 5:
                return new hg9((ig9) obj, (Context) obj2);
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
                    v0a v0aVar = new v0a(fk3Var.K0, yk3Var);
                    fk3Var.J0 = v0aVar;
                    v0aVar.b(fk3Var.X0, fk3Var.Y0, false);
                    fk3Var.J0.b.setClipToPadding(false);
                    fk3Var.J0.b.j(new h2a(this, (byte) 0));
                    fk3Var.J0.b.H0(new n0a(fk3Var, (byte) 4));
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
                    euVar.j(new h2a(this, (byte) 1));
                    euVar.H0(new n0a(fk3Var, (byte) 4));
                    return zi4Var2;
                }
            case 7:
                xza xzaVar = (xza) obj;
                if (i == 0) {
                    xzaVar.m2(false);
                    a05 a05Var = xzaVar.T1;
                    if (a05Var == null) {
                        return null;
                    }
                    kyaVar = a05Var.P1;
                } else if (i == 1) {
                    kyaVar = xzaVar.P1;
                } else if (i != 2) {
                    return null;
                } else {
                    xzaVar.m2(true);
                    a05 a05Var2 = xzaVar.U1;
                    if (a05Var2 == null) {
                        return null;
                    }
                    kyaVar = a05Var2.P1;
                }
                gl.C2(kyaVar);
                FrameLayout frameLayout2 = new FrameLayout((Context) obj2);
                frameLayout2.addView(kyaVar, vxe.e(-1, -1, 119));
                return frameLayout2;
            case 8:
                FrameLayout frameLayout3 = new FrameLayout((Activity) obj2);
                frameLayout3.setOnClickListener(new nxa(this, (byte) 19));
                return frameLayout3;
            case 9:
                u4c u4cVar = (u4c) obj;
                y4c y4cVar = u4cVar.w0;
                if (i == 1) {
                    return u4cVar.W;
                }
                if (i == 2) {
                    i2 = ((e) y4cVar).currentAccount;
                    v0a v0aVar2 = new v0a(i2, y4cVar);
                    v0aVar2.b.j(new t4c((byte) 0));
                    v0aVar2.setUiCallback(u4cVar);
                    zi4Var = v0aVar2;
                } else {
                    zi4 zi4Var3 = new zi4(y4cVar);
                    zi4Var3.setChatPreviewDelegate(u4cVar.u0);
                    zi4Var3.setUiCallback(u4cVar);
                    zi4Var3.b.j(new t4c((byte) 1));
                    zi4Var = zi4Var3;
                }
                return zi4Var;
            case 10:
                return new bw8((Context) obj2, (byte) 22);
            default:
                dwc dwcVar = (dwc) obj;
                vec[] vecVarArr = dwcVar.z0;
                vec vecVar = vecVarArr[i];
                if (vecVar == null) {
                    Context context3 = (Context) obj2;
                    i3 = ((e) dwcVar).currentAccount;
                    i4 = ((e) dwcVar).classGuid;
                    d0 d0Var = new d0(this, i, (byte) 1);
                    muc mucVar = new muc(dwcVar);
                    muc mucVar2 = new muc(dwcVar);
                    atbVar3 = ((e) dwcVar).resourceProvider;
                    if (i == 1) {
                        i5 = 3;
                    } else {
                        i5 = -1;
                    }
                    l44 l44Var = new l44(context3, i3, i4, false, d0Var, mucVar, mucVar2, atbVar3, i5, 1);
                    vecVarArr[i] = l44Var;
                    dwcVar.h1(i);
                    j15Var = ((e) dwcVar).glassEngine;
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
                    l44Var.j(new rac(this, i));
                    vecVarArr[i] = l44Var;
                    return l44Var;
                }
                return vecVar;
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
                return ((bla) obj2).f.size() + 1;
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
                xza xzaVar = (xza) obj2;
                return (xzaVar.w1(true) ? 1 : 0) + (xzaVar.w1(false) ? 1 : 0) + 1;
            case 8:
                return 2;
            case 9:
                return ((ArrayList) obj).size();
            case 10:
                return 4;
            default:
                if (!((dwc) obj2).l0) {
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
                return ((rab) ((bla) this.c).f.get(i - 1)).E.hashCode();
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
                    return ue6.M0(2131746424, null);
                }
                return w8c.F0(((rab) ((bla) this.c).f.get(i - 1)).E);
            case 2:
                if (i != 1) {
                    if (i != 2) {
                        return ue6.M0(2131745424, null);
                    }
                    return ue6.M0(2131745427, null);
                }
                return ue6.M0(2131745453, null);
            case 6:
                ArrayList arrayList = (ArrayList) obj;
                if (((i2a) arrayList.get(i)).a == 0) {
                    return ue6.M0(2131745538, null);
                }
                if (((i2a) arrayList.get(i)).a == 1) {
                    return ue6.M0(2131752215, null);
                }
                if (((i2a) arrayList.get(i)).a == 4) {
                    return ue6.M0(2131754163, null);
                }
                if (((i2a) arrayList.get(i)).a == 6) {
                    return ue6.M0(2131745448, null);
                }
                if (((i2a) arrayList.get(i)).a == 2) {
                    return ue6.M0(2131751300, null);
                }
                if (((i2a) arrayList.get(i)).a == 5) {
                    return ue6.M0(2131746298, null);
                }
                qj4 qj4Var = sj4.k3[((i2a) arrayList.get(i)).b];
                String str = qj4Var.c;
                if (str != null) {
                    return str;
                }
                return ue6.M0(qj4Var.b, null);
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((r4c) arrayList2.get(i)).a == 0) {
                    return ue6.M0(2131745471, null);
                }
                if (((r4c) arrayList2.get(i)).a == 1) {
                    return ue6.M0(2131751300, null);
                }
                qj4 qj4Var2 = sj4.k3[((r4c) arrayList2.get(i)).b];
                String str2 = qj4Var2.c;
                if (str2 != null) {
                    return str2;
                }
                return ue6.M0(qj4Var2.b, null);
            case 11:
                if (i == 0) {
                    i2 = 2131742541;
                } else {
                    i2 = 2131742808;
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
                if (((i2a) arrayList.get(i)).a == 0) {
                    return 1;
                }
                if (((i2a) arrayList.get(i)).a == 1) {
                    return 3;
                }
                if (((i2a) arrayList.get(i)).a == 4) {
                    return 4;
                }
                if (((i2a) arrayList.get(i)).a == 2) {
                    return 2;
                }
                if (((i2a) arrayList.get(i)).a == 5) {
                    return 5;
                }
                if (((i2a) arrayList.get(i)).a == 6) {
                    return 6;
                }
                return ((i2a) arrayList.get(i)).a + i;
            case 7:
                return (i - (((xza) this.c).w1(false) ? 1 : 0)) + 1;
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((r4c) arrayList2.get(i)).a == 0) {
                    return 1;
                }
                if (((r4c) arrayList2.get(i)).a == 1) {
                    return 2;
                }
                return ((r4c) arrayList2.get(i)).a + i;
            case 11:
                return i;
        }
    }

    public final void l() {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.clear();
        arrayList.add(new i2a(0));
        fk3 fk3Var = (fk3) this.c;
        if (fk3Var.W0 == 0) {
            if (fk3Var.t0) {
                arrayList.add(new i2a(5));
            }
            arrayList.add(new i2a(1));
            arrayList.add(new i2a(4));
            arrayList.add(new i2a(6));
            if (!fk3Var.R0) {
                i2a i2aVar = new i2a(3);
                i2aVar.b = (byte) 0;
                arrayList.add(i2aVar);
                qj3 qj3Var = fk3Var.d1.H3;
                if (qj3Var == null || !qj3Var.c()) {
                    arrayList.add(new i2a(2));
                }
                i2a i2aVar2 = new i2a(3);
                i2aVar2.b = (byte) 1;
                arrayList.add(i2aVar2);
                i2a i2aVar3 = new i2a(3);
                i2aVar3.b = (byte) 2;
                arrayList.add(i2aVar3);
                i2a i2aVar4 = new i2a(3);
                i2aVar4.b = (byte) 3;
                arrayList.add(i2aVar4);
                i2a i2aVar5 = new i2a(3);
                i2aVar5.b = (byte) 4;
                arrayList.add(i2aVar5);
            }
        }
    }

    public mn0(lo0 lo0Var, p7a p7aVar) {
        this.a = (byte) 0;
        this.b = lo0Var;
        this.c = p7aVar;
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
