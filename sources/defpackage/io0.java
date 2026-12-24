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
public final class io0 extends gwc {
    public final byte a;
    public final Object b;
    public final Object c;

    public io0(occ occVar) {
        this.a = (byte) 9;
        this.c = occVar;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new mcc(0));
        mcc mccVar = new mcc(2);
        mccVar.b = (byte) 0;
        arrayList.add(mccVar);
        mcc mccVar2 = new mcc(2);
        mccVar2.b = (byte) 1;
        arrayList.add(mccVar2);
        mcc mccVar3 = new mcc(2);
        mccVar3.b = (byte) 2;
        arrayList.add(mccVar3);
        mcc mccVar4 = new mcc(2);
        mccVar4.b = (byte) 3;
        arrayList.add(mccVar4);
        mcc mccVar5 = new mcc(2);
        mccVar5.b = (byte) 4;
        arrayList.add(mccVar5);
    }

    @Override
    public final void b(View view, int i, int i2) {
        lhb lhbVar;
        o35 o35Var;
        e eVar;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return;
            case 1:
                ls0 ls0Var = (ls0) view;
                lra lraVar = (lra) obj;
                if (i == 0) {
                    lhbVar = lraVar.e;
                } else {
                    lhbVar = (lhb) lraVar.f.get(i - 1);
                }
                lhbVar.H(null);
                ls0Var.setList(lhbVar);
                ls0Var.setVisibleHeight(lraVar.w);
                return;
            case 2:
                if (view instanceof iw1) {
                    ((iw1) view).a.wd(((zv1) obj).K3);
                }
                WeakHashMap weakHashMap = cvc.a;
                suc.c(view);
                return;
            case 3:
                su7 su7Var = (su7) obj;
                ou7[] ou7VarArr = su7Var.b;
                ou7VarArr[i].h.g3.O(false);
                ou7 ou7Var = ou7VarArr[i];
                if (!ou7Var.u) {
                    boolean z = ou7Var.E;
                    if (!z) {
                        if ((i == 0 || i == 1) && !ou7Var.D && !z && !su7Var.h) {
                            ou7Var.D = true;
                            en7 messagesStorage = su7Var.getMessagesStorage();
                            messagesStorage.a.b(new ga5(messagesStorage, i, new r71(su7Var, ou7Var, i, (byte) 3), (byte) 17));
                        }
                    } else {
                        su7Var.r1(i, false);
                    }
                }
                su7Var.c2(i, false);
                return;
            case 4:
                return;
            case 5:
                ((lm9) view).a(i2);
                return;
            case 6:
                ul3 ul3Var = (ul3) obj;
                ul3Var.P(view, i, ul3Var.N0, true);
                return;
            case 7:
                o6b o6bVar = (o6b) obj;
                if (i2 == 0) {
                    o6bVar.s2(false);
                    o35Var = o6bVar.T1;
                    if (o35Var == null) {
                        return;
                    }
                } else if (i2 == 2) {
                    o6bVar.s2(true);
                    o35Var = o6bVar.U1;
                    if (o35Var == null) {
                        return;
                    }
                } else {
                    return;
                }
                a5b a5bVar = o35Var.P1;
                FrameLayout frameLayout = (FrameLayout) view;
                frameLayout.removeAllViews();
                bm.F2(a5bVar);
                frameLayout.addView(a5bVar);
                return;
            case 8:
                return;
            case 9:
                occ occVar = (occ) obj;
                occVar.M(view, i, occVar.e0, true);
                return;
            case 10:
                bwc bwcVar = (bwc) obj;
                SparseArray sparseArray = bwcVar.a;
                zvc zvcVar = (zvc) sparseArray.get(i);
                if (zvcVar != null) {
                    eVar = zvcVar.a;
                } else {
                    e a0 = bwcVar.a0(i);
                    zvc zvcVar2 = new zvc(a0);
                    sparseArray.put(i, zvcVar2);
                    eVar = a0;
                    zvcVar = zvcVar2;
                }
                if (!zvcVar.b) {
                    eVar.onFragmentCreate();
                    zvcVar.b = true;
                }
                eVar.setParentLayout(bwcVar.getParentLayout());
                eVar.setSimpleMenuOverlayHost(bwcVar);
                if (eVar.getFragmentView() == null) {
                    eVar.performCreateView((Context) this.b);
                    eVar.setTitleOverlayText(bwcVar.n, bwcVar.r, bwcVar.s);
                }
                FrameLayout frameLayout2 = (FrameLayout) view;
                frameLayout2.removeAllViews();
                View fragmentView = eVar.getFragmentView();
                bm.F2(fragmentView);
                if (!eVar.hasOwnBackground() && fragmentView.getBackground() == null) {
                    r1c.h(p0c.X5, null, fragmentView);
                }
                frameLayout2.addView(fragmentView, o6f.c(-1.0f, -1));
                if (eVar.getActionBar() != null && eVar.getActionBar().L) {
                    bm.F2(eVar.getActionBar());
                    frameLayout2.addView(eVar.getActionBar());
                }
                WeakHashMap weakHashMap2 = cvc.a;
                suc.c(frameLayout2);
                bwcVar.checkSystemBarColors();
                bwcVar.Z();
                return;
            default:
                s4d.h1((pmc) view, false);
                return;
        }
    }

    @Override
    public final View d(int i) {
        a5b a5bVar;
        vk4 vk4Var;
        int i2;
        int i3;
        int i4;
        k0c k0cVar;
        int i5;
        x45 x45Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    return ((hp0) obj2).b;
                }
                return ((pda) obj).b;
            case 1:
                return new ls0((lra) obj, (Context) obj2);
            case 2:
                Context context = (Context) obj2;
                zv1 zv1Var = (zv1) obj;
                if (i == 0) {
                    return new lv1(zv1Var, context);
                }
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 7);
                bundle.putInt("searchType", i);
                bundle.putString("searchHashtag", zv1Var.K3);
                ls1 ls1Var = new ls1(context, zv1Var.getParentLayout(), bundle, (byte) 0);
                ls1Var.h = false;
                hw1 hw1Var = ls1Var.a;
                hw1Var.O.a = zv1Var.O;
                hw1Var.Ga = zv1Var.Ia;
                hw1Var.Ha = zv1Var;
                hw1Var.r9 = new vx9(this, (byte) 19);
                return ls1Var;
            case 3:
                su7 su7Var = (su7) obj;
                ou7 ou7Var = su7Var.b[i];
                Context context2 = (Context) obj2;
                ou7Var.h = su7Var.B0(context2, i);
                ou7Var.i = null;
                hu7 hu7Var = new hu7(this, (Context) obj2, ou7Var.h, su7.a0(su7Var), new cm7(this, i, (byte) 2), i);
                ou7Var.j = hu7Var;
                sm0 sm0Var = su7Var.getBaseSimpleGlass().c;
                vm0 s = v7e.s(su7.b0(su7Var));
                View view = hu7Var.d;
                view.setElevation(0.0f);
                qm0 c = sm0Var.c(view, null, false);
                c.q(s);
                c.s(bm.M(20.0f));
                view.setBackground(c);
                view.setClipToOutline(false);
                hu7Var.setClipChildren(false);
                hu7Var.setClipToPadding(false);
                su7Var.C0(context2, i);
                ou7Var.j.addView(ou7Var.k, o6f.e(-2, 60, 49));
                su7Var.d2(i);
                return ou7Var.j;
            case 4:
                FrameLayout frameLayout = new FrameLayout((Activity) obj2);
                frameLayout.setOnClickListener(new v17(this, (byte) 27));
                return frameLayout;
            case 5:
                return new lm9((mm9) obj, (Context) obj2);
            case 6:
                ul3 ul3Var = (ul3) obj;
                om3 om3Var = ul3Var.M0;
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
                    w6a w6aVar = new w6a(ul3Var.K0, om3Var);
                    ul3Var.J0 = w6aVar;
                    w6aVar.b(ul3Var.W0, ul3Var.X0, false);
                    ul3Var.J0.b.setClipToPadding(false);
                    ul3Var.J0.b.l(new g8a(this, (byte) 0));
                    ul3Var.J0.b.J0(new gx9(ul3Var, (byte) 14));
                    ul3Var.J0.setUiCallback(ul3Var);
                    return ul3Var.J0;
                } else if (i == 6) {
                    return ul3Var.s0;
                } else {
                    vk4 vk4Var2 = new vk4(om3Var);
                    vk4Var2.setChatPreviewDelegate(ul3Var.S0);
                    vk4Var2.setUiCallback(ul3Var);
                    vk4Var2.j(ul3Var.W0, ul3Var.X0, false);
                    sm0 sm0Var2 = ul3Var.Z0;
                    if (sm0Var2 != null) {
                        vk4Var2.setBlurredBackgroundDrawableFactory(sm0Var2);
                    }
                    cv cvVar = vk4Var2.b;
                    cvVar.setClipToPadding(false);
                    cvVar.l(new g8a(this, (byte) 1));
                    cvVar.J0(new gx9(ul3Var, (byte) 14));
                    return vk4Var2;
                }
            case 7:
                o6b o6bVar = (o6b) obj;
                if (i == 0) {
                    o6bVar.s2(false);
                    o35 o35Var = o6bVar.T1;
                    if (o35Var == null) {
                        return null;
                    }
                    a5bVar = o35Var.P1;
                } else if (i == 1) {
                    a5bVar = o6bVar.P1;
                } else if (i != 2) {
                    return null;
                } else {
                    o6bVar.s2(true);
                    o35 o35Var2 = o6bVar.U1;
                    if (o35Var2 == null) {
                        return null;
                    }
                    a5bVar = o35Var2.P1;
                }
                bm.F2(a5bVar);
                FrameLayout frameLayout2 = new FrameLayout((Context) obj2);
                frameLayout2.addView(a5bVar, o6f.e(-1, -1, 119));
                return frameLayout2;
            case 8:
                FrameLayout frameLayout3 = new FrameLayout((Activity) obj2);
                frameLayout3.setOnClickListener(new wsa(this, (byte) 25));
                return frameLayout3;
            case 9:
                occ occVar = (occ) obj;
                scc sccVar = occVar.w0;
                if (i == 1) {
                    return occVar.W;
                }
                if (i == 2) {
                    i2 = ((e) sccVar).currentAccount;
                    w6a w6aVar2 = new w6a(i2, sccVar);
                    w6aVar2.setUiCallback(occVar);
                    vk4Var = w6aVar2;
                } else {
                    vk4 vk4Var3 = new vk4(sccVar);
                    vk4Var3.setChatPreviewDelegate(occVar.u0);
                    vk4Var3.setUiCallback(occVar);
                    vk4Var = vk4Var3;
                }
                return vk4Var;
            case 10:
                return new y19((Context) obj2, (byte) 22);
            default:
                s4d s4dVar = (s4d) obj;
                pmc[] pmcVarArr = s4dVar.z0;
                pmc pmcVar = pmcVarArr[i];
                if (pmcVar == null) {
                    Context context3 = (Context) obj2;
                    i3 = ((e) s4dVar).currentAccount;
                    i4 = ((e) s4dVar).classGuid;
                    d0 d0Var = new d0(this, i, (byte) 2);
                    b3d b3dVar = new b3d(s4dVar);
                    b3d b3dVar2 = new b3d(s4dVar);
                    k0cVar = ((e) s4dVar).resourceProvider;
                    if (i == 1) {
                        i5 = 3;
                    } else {
                        i5 = -1;
                    }
                    c64 c64Var = new c64(context3, i3, i4, false, d0Var, b3dVar, b3dVar2, k0cVar, i5, 1);
                    pmcVarArr[i] = c64Var;
                    s4dVar.i1(i);
                    x45Var = ((e) s4dVar).glassEngine;
                    x45Var.b(c64Var);
                    c64Var.setFocusableInTouchMode(false);
                    c64Var.setClipChildren(false);
                    c64Var.setClipToPadding(false);
                    if (i == 0) {
                        c64Var.z1();
                    } else {
                        c64Var.setSelectorType(9);
                        c64Var.setSelectorDrawableColor(0);
                    }
                    c64Var.g3.r = false;
                    c64Var.l(new mic(this, i));
                    pmcVarArr[i] = c64Var;
                    return c64Var;
                }
                return pmcVar;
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
                return ((lra) obj2).f.size() + 1;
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
                o6b o6bVar = (o6b) obj2;
                return (o6bVar.B1(true) ? 1 : 0) + (o6bVar.B1(false) ? 1 : 0) + 1;
            case 8:
                return 2;
            case 9:
                return ((ArrayList) obj).size();
            case 10:
                return 4;
            default:
                if (!((s4d) obj2).l0) {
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
                return ((lhb) ((lra) this.c).f.get(i - 1)).E.hashCode();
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
                    return wi6.M0(2131746302, null);
                }
                return qgc.H0(((lhb) ((lra) this.c).f.get(i - 1)).E);
            case 2:
                if (i != 1) {
                    if (i != 2) {
                        return wi6.M0(2131745299, null);
                    }
                    return wi6.M0(2131745302, null);
                }
                return wi6.M0(2131745328, null);
            case 6:
                ArrayList arrayList = (ArrayList) obj;
                if (((h8a) arrayList.get(i)).a == 0) {
                    return wi6.M0(2131745413, null);
                }
                if (((h8a) arrayList.get(i)).a == 1) {
                    return wi6.M0(2131752214, null);
                }
                if (((h8a) arrayList.get(i)).a == 4) {
                    return wi6.M0(2131754163, null);
                }
                if (((h8a) arrayList.get(i)).a == 6) {
                    return wi6.M0(2131745323, null);
                }
                if (((h8a) arrayList.get(i)).a == 2) {
                    return wi6.M0(2131751299, null);
                }
                if (((h8a) arrayList.get(i)).a == 5) {
                    return wi6.M0(2131746176, null);
                }
                ml4 ml4Var = ol4.k3[((h8a) arrayList.get(i)).b];
                String str = ml4Var.c;
                if (str != null) {
                    return str;
                }
                return wi6.M0(ml4Var.b, null);
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((mcc) arrayList2.get(i)).a == 0) {
                    return wi6.M0(2131745346, null);
                }
                if (((mcc) arrayList2.get(i)).a == 1) {
                    return wi6.M0(2131751299, null);
                }
                ml4 ml4Var2 = ol4.k3[((mcc) arrayList2.get(i)).b];
                String str2 = ml4Var2.c;
                if (str2 != null) {
                    return str2;
                }
                return wi6.M0(ml4Var2.b, null);
            case 11:
                if (i == 0) {
                    i2 = 2131742370;
                } else {
                    i2 = 2131742641;
                }
                return wi6.M0(i2, null);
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
                if (((h8a) arrayList.get(i)).a == 0) {
                    return 1;
                }
                if (((h8a) arrayList.get(i)).a == 1) {
                    return 3;
                }
                if (((h8a) arrayList.get(i)).a == 4) {
                    return 4;
                }
                if (((h8a) arrayList.get(i)).a == 2) {
                    return 2;
                }
                if (((h8a) arrayList.get(i)).a == 5) {
                    return 5;
                }
                if (((h8a) arrayList.get(i)).a == 6) {
                    return 6;
                }
                return ((h8a) arrayList.get(i)).a + i;
            case 7:
                return (i - (((o6b) this.c).B1(false) ? 1 : 0)) + 1;
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((mcc) arrayList2.get(i)).a == 0) {
                    return 1;
                }
                if (((mcc) arrayList2.get(i)).a == 1) {
                    return 2;
                }
                return ((mcc) arrayList2.get(i)).a + i;
            case 11:
                return i;
        }
    }

    public final void l() {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.clear();
        arrayList.add(new h8a(0));
        ul3 ul3Var = (ul3) this.c;
        if (ul3Var.V0 == 0) {
            if (ul3Var.t0) {
                arrayList.add(new h8a(5));
            }
            arrayList.add(new h8a(1));
            arrayList.add(new h8a(4));
            arrayList.add(new h8a(6));
            if (!ul3Var.R0) {
                h8a h8aVar = new h8a(3);
                h8aVar.b = (byte) 0;
                arrayList.add(h8aVar);
                fl3 fl3Var = ul3Var.c1.H3;
                if (fl3Var == null || !fl3Var.c()) {
                    arrayList.add(new h8a(2));
                }
                h8a h8aVar2 = new h8a(3);
                h8aVar2.b = (byte) 1;
                arrayList.add(h8aVar2);
                h8a h8aVar3 = new h8a(3);
                h8aVar3.b = (byte) 2;
                arrayList.add(h8aVar3);
                h8a h8aVar4 = new h8a(3);
                h8aVar4.b = (byte) 3;
                arrayList.add(h8aVar4);
                h8a h8aVar5 = new h8a(3);
                h8aVar5.b = (byte) 4;
                arrayList.add(h8aVar5);
            }
        }
    }

    private final void i(View view, int i, int i2) {
    }

    private final void j(View view, int i, int i2) {
    }

    private final void k(View view, int i, int i2) {
    }

    public io0(hp0 hp0Var, pda pdaVar) {
        this.a = (byte) 0;
        this.b = hp0Var;
        this.c = pdaVar;
    }

    public io0(ul3 ul3Var) {
        this.a = (byte) 6;
        this.c = ul3Var;
        this.b = new ArrayList();
        l();
    }

    public io0(byte b, Context context, Object obj) {
        this.a = b;
        this.c = obj;
        this.b = context;
    }
}
