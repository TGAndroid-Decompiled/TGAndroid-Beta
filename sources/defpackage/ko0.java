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
public final class ko0 extends vsc {
    public final byte a;
    public final Object b;
    public final Object c;

    public ko0(v9c v9cVar) {
        this.a = (byte) 9;
        this.c = v9cVar;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new t9c(0));
        t9c t9cVar = new t9c(2);
        t9cVar.b = (byte) 0;
        arrayList.add(t9cVar);
        t9c t9cVar2 = new t9c(2);
        t9cVar2.b = (byte) 1;
        arrayList.add(t9cVar2);
        t9c t9cVar3 = new t9c(2);
        t9cVar3.b = (byte) 2;
        arrayList.add(t9cVar3);
        t9c t9cVar4 = new t9c(2);
        t9cVar4.b = (byte) 3;
        arrayList.add(t9cVar4);
        t9c t9cVar5 = new t9c(2);
        t9cVar5.b = (byte) 4;
        arrayList.add(t9cVar5);
    }

    @Override
    public final void b(View view, int i, int i2) {
        ofb ofbVar;
        d35 d35Var;
        e eVar;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return;
            case 1:
                ps0 ps0Var = (ps0) view;
                kpa kpaVar = (kpa) obj;
                if (i == 0) {
                    ofbVar = kpaVar.e;
                } else {
                    ofbVar = (ofb) kpaVar.f.get(i - 1);
                }
                ofbVar.H(null);
                ps0Var.setList(ofbVar);
                ps0Var.setVisibleHeight(kpaVar.w);
                return;
            case 2:
                if (view instanceof pw1) {
                    ((pw1) view).a.sd(((gw1) obj).J3);
                }
                WeakHashMap weakHashMap = rrc.a;
                hrc.c(view);
                return;
            case 3:
                mt7 mt7Var = (mt7) obj;
                it7[] it7VarArr = mt7Var.b;
                it7VarArr[i].g.h3.O(false);
                it7 it7Var = it7VarArr[i];
                if (!it7Var.t) {
                    if (!it7Var.B) {
                        mt7Var.u1(i);
                    } else {
                        mt7Var.t1(i, false);
                    }
                }
                mt7Var.c2(i, false);
                return;
            case 4:
                return;
            case 5:
                ((nk9) view).a(i2);
                return;
            case 6:
                vl3 vl3Var = (vl3) obj;
                vl3Var.P(view, i, vl3Var.N0, true);
                return;
            case 7:
                s4b s4bVar = (s4b) obj;
                if (i2 == 0) {
                    s4bVar.o2(false);
                    d35Var = s4bVar.T1;
                    if (d35Var == null) {
                        return;
                    }
                } else if (i2 == 2) {
                    s4bVar.o2(true);
                    d35Var = s4bVar.U1;
                    if (d35Var == null) {
                        return;
                    }
                } else {
                    return;
                }
                d3b d3bVar = d35Var.P1;
                FrameLayout frameLayout = (FrameLayout) view;
                frameLayout.removeAllViews();
                bm.E2(d3bVar);
                frameLayout.addView(d3bVar);
                return;
            case 8:
                return;
            case 9:
                v9c v9cVar = (v9c) obj;
                v9cVar.M(view, i, v9cVar.e0, true);
                return;
            case 10:
                qsc qscVar = (qsc) obj;
                SparseArray sparseArray = qscVar.a;
                osc oscVar = (osc) sparseArray.get(i);
                if (oscVar != null) {
                    eVar = oscVar.a;
                } else {
                    e b0 = qscVar.b0(i);
                    osc oscVar2 = new osc(b0);
                    sparseArray.put(i, oscVar2);
                    eVar = b0;
                    oscVar = oscVar2;
                }
                if (!oscVar.b) {
                    eVar.onFragmentCreate();
                    oscVar.b = true;
                }
                eVar.setParentLayout(qscVar.getParentLayout());
                eVar.setSimpleMenuOverlayHost(qscVar);
                if (eVar.getFragmentView() == null) {
                    eVar.performCreateView((Context) this.b);
                    eVar.setTitleOverlayText(qscVar.n, qscVar.r, qscVar.s);
                }
                FrameLayout frameLayout2 = (FrameLayout) view;
                frameLayout2.removeAllViews();
                View fragmentView = eVar.getFragmentView();
                bm.E2(fragmentView);
                if (!eVar.hasOwnBackground() && fragmentView.getBackground() == null) {
                    ezb.h(cyb.X5, null, fragmentView);
                }
                frameLayout2.addView(fragmentView, h3f.c(-1.0f, -1));
                if (eVar.getActionBar() != null && eVar.getActionBar().L) {
                    bm.E2(eVar.getActionBar());
                    frameLayout2.addView(eVar.getActionBar());
                }
                WeakHashMap weakHashMap2 = rrc.a;
                hrc.c(frameLayout2);
                qscVar.checkSystemBarColors();
                qscVar.a0();
                return;
            default:
                i1d.h1((wjc) view, false);
                return;
        }
    }

    @Override
    public final View d(int i) {
        d3b d3bVar;
        yk4 yk4Var;
        int i2;
        int i3;
        int i4;
        yxb yxbVar;
        int i5;
        l45 l45Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    return ((jp0) obj2).b;
                }
                return ((rba) obj).b;
            case 1:
                return new ps0((kpa) obj, (Context) obj2);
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
                ow1Var.p9 = new yv9(this, (byte) 18);
                return ss1Var;
            case 3:
                mt7 mt7Var = (mt7) obj;
                it7 it7Var = mt7Var.b[i];
                Context context2 = (Context) obj2;
                it7Var.g = mt7Var.C0(context2, i);
                it7Var.h = null;
                bt7 bt7Var = new bt7(this, (Context) obj2, it7Var.g, mt7.b0(mt7Var), new ji7(this, i, (byte) 3), i);
                it7Var.i = bt7Var;
                tm0 tm0Var = mt7Var.getBaseSimpleGlass().c;
                xm0 r = q4e.r(mt7.c0(mt7Var));
                View view = bt7Var.d;
                view.setElevation(0.0f);
                rm0 c = tm0Var.c(view, null, false);
                c.q(r);
                c.s(bm.M(20.0f));
                view.setBackground(c);
                view.setClipToOutline(false);
                bt7Var.setClipChildren(false);
                bt7Var.setClipToPadding(false);
                mt7Var.D0(context2, i);
                it7Var.i.addView(it7Var.j, h3f.e(-2, 60, 49));
                mt7Var.d2(i);
                return it7Var.i;
            case 4:
                FrameLayout frameLayout = new FrameLayout((Activity) obj2);
                frameLayout.setOnClickListener(new dc7(this, (byte) 26));
                return frameLayout;
            case 5:
                return new nk9((ok9) obj, (Context) obj2);
            case 6:
                vl3 vl3Var = (vl3) obj;
                om3 om3Var = vl3Var.M0;
                if (i == 1) {
                    return vl3Var.a0;
                }
                if (i == 3) {
                    return vl3Var.i0;
                }
                if (i == 4) {
                    return vl3Var.n0;
                }
                if (i == 5) {
                    return vl3Var.u0;
                }
                if (i == 2) {
                    x4a x4aVar = new x4a(vl3Var.K0, om3Var);
                    vl3Var.J0 = x4aVar;
                    x4aVar.b(vl3Var.W0, vl3Var.X0, false);
                    vl3Var.J0.b.setClipToPadding(false);
                    vl3Var.J0.b.k(new h6a(this, (byte) 0));
                    vl3Var.J0.b.I0(new iv9(vl3Var, (byte) 15));
                    vl3Var.J0.setUiCallback(vl3Var);
                    return vl3Var.J0;
                } else if (i == 6) {
                    return vl3Var.s0;
                } else {
                    yk4 yk4Var2 = new yk4(om3Var);
                    yk4Var2.setChatPreviewDelegate(vl3Var.S0);
                    yk4Var2.setUiCallback(vl3Var);
                    yk4Var2.j(vl3Var.W0, vl3Var.X0, false);
                    tm0 tm0Var2 = vl3Var.Z0;
                    if (tm0Var2 != null) {
                        yk4Var2.setBlurredBackgroundDrawableFactory(tm0Var2);
                    }
                    cv cvVar = yk4Var2.b;
                    cvVar.setClipToPadding(false);
                    cvVar.k(new h6a(this, (byte) 1));
                    cvVar.I0(new iv9(vl3Var, (byte) 15));
                    return yk4Var2;
                }
            case 7:
                s4b s4bVar = (s4b) obj;
                if (i == 0) {
                    s4bVar.o2(false);
                    d35 d35Var = s4bVar.T1;
                    if (d35Var == null) {
                        return null;
                    }
                    d3bVar = d35Var.P1;
                } else if (i == 1) {
                    d3bVar = s4bVar.P1;
                } else if (i != 2) {
                    return null;
                } else {
                    s4bVar.o2(true);
                    d35 d35Var2 = s4bVar.U1;
                    if (d35Var2 == null) {
                        return null;
                    }
                    d3bVar = d35Var2.P1;
                }
                bm.E2(d3bVar);
                FrameLayout frameLayout2 = new FrameLayout((Context) obj2);
                frameLayout2.addView(d3bVar, h3f.e(-1, -1, 119));
                return frameLayout2;
            case 8:
                FrameLayout frameLayout3 = new FrameLayout((Activity) obj2);
                frameLayout3.setOnClickListener(new mra(this, (byte) 23));
                return frameLayout3;
            case 9:
                v9c v9cVar = (v9c) obj;
                z9c z9cVar = v9cVar.w0;
                if (i == 1) {
                    return v9cVar.W;
                }
                if (i == 2) {
                    i2 = ((e) z9cVar).currentAccount;
                    x4a x4aVar2 = new x4a(i2, z9cVar);
                    x4aVar2.setUiCallback(v9cVar);
                    yk4Var = x4aVar2;
                } else {
                    yk4 yk4Var3 = new yk4(z9cVar);
                    yk4Var3.setChatPreviewDelegate(v9cVar.u0);
                    yk4Var3.setUiCallback(v9cVar);
                    yk4Var = yk4Var3;
                }
                return yk4Var;
            case 10:
                return new j09((Context) obj2, (byte) 22);
            default:
                i1d i1dVar = (i1d) obj;
                wjc[] wjcVarArr = i1dVar.z0;
                wjc wjcVar = wjcVarArr[i];
                if (wjcVar == null) {
                    Context context3 = (Context) obj2;
                    i3 = ((e) i1dVar).currentAccount;
                    i4 = ((e) i1dVar).classGuid;
                    d0 d0Var = new d0(this, i, (byte) 1);
                    qzc qzcVar = new qzc(i1dVar);
                    qzc qzcVar2 = new qzc(i1dVar);
                    yxbVar = ((e) i1dVar).resourceProvider;
                    if (i == 1) {
                        i5 = 3;
                    } else {
                        i5 = -1;
                    }
                    d64 d64Var = new d64(context3, i3, i4, false, d0Var, qzcVar, qzcVar2, yxbVar, i5, 1);
                    wjcVarArr[i] = d64Var;
                    i1dVar.i1(i);
                    l45Var = ((e) i1dVar).glassEngine;
                    l45Var.b(d64Var);
                    d64Var.setFocusableInTouchMode(false);
                    d64Var.setClipChildren(false);
                    d64Var.setClipToPadding(false);
                    if (i == 0) {
                        d64Var.y1();
                    } else {
                        d64Var.setSelectorType(9);
                        d64Var.setSelectorDrawableColor(0);
                    }
                    d64Var.h3.r = false;
                    d64Var.k(new tfc(this, i));
                    wjcVarArr[i] = d64Var;
                    return d64Var;
                }
                return wjcVar;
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
                return ((kpa) obj2).f.size() + 1;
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
                s4b s4bVar = (s4b) obj2;
                return (s4bVar.y1(true) ? 1 : 0) + (s4bVar.y1(false) ? 1 : 0) + 1;
            case 8:
                return 2;
            case 9:
                return ((ArrayList) obj).size();
            case 10:
                return 4;
            default:
                if (!((i1d) obj2).l0) {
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
                return ((ofb) ((kpa) this.c).f.get(i - 1)).E.hashCode();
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
                    return hi6.M0(2131746352, null);
                }
                return xdc.G0(((ofb) ((kpa) this.c).f.get(i - 1)).E);
            case 2:
                if (i != 1) {
                    if (i != 2) {
                        return hi6.M0(2131745349, null);
                    }
                    return hi6.M0(2131745352, null);
                }
                return hi6.M0(2131745378, null);
            case 6:
                ArrayList arrayList = (ArrayList) obj;
                if (((i6a) arrayList.get(i)).a == 0) {
                    return hi6.M0(2131745463, null);
                }
                if (((i6a) arrayList.get(i)).a == 1) {
                    return hi6.M0(2131752217, null);
                }
                if (((i6a) arrayList.get(i)).a == 4) {
                    return hi6.M0(2131754163, null);
                }
                if (((i6a) arrayList.get(i)).a == 6) {
                    return hi6.M0(2131745373, null);
                }
                if (((i6a) arrayList.get(i)).a == 2) {
                    return hi6.M0(2131751302, null);
                }
                if (((i6a) arrayList.get(i)).a == 5) {
                    return hi6.M0(2131746226, null);
                }
                pl4 pl4Var = rl4.l3[((i6a) arrayList.get(i)).b];
                String str = pl4Var.c;
                if (str != null) {
                    return str;
                }
                return hi6.M0(pl4Var.b, null);
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((t9c) arrayList2.get(i)).a == 0) {
                    return hi6.M0(2131745396, null);
                }
                if (((t9c) arrayList2.get(i)).a == 1) {
                    return hi6.M0(2131751302, null);
                }
                pl4 pl4Var2 = rl4.l3[((t9c) arrayList2.get(i)).b];
                String str2 = pl4Var2.c;
                if (str2 != null) {
                    return str2;
                }
                return hi6.M0(pl4Var2.b, null);
            case 11:
                if (i == 0) {
                    i2 = 2131742453;
                } else {
                    i2 = 2131742723;
                }
                return hi6.M0(i2, null);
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
                if (((i6a) arrayList.get(i)).a == 0) {
                    return 1;
                }
                if (((i6a) arrayList.get(i)).a == 1) {
                    return 3;
                }
                if (((i6a) arrayList.get(i)).a == 4) {
                    return 4;
                }
                if (((i6a) arrayList.get(i)).a == 2) {
                    return 2;
                }
                if (((i6a) arrayList.get(i)).a == 5) {
                    return 5;
                }
                if (((i6a) arrayList.get(i)).a == 6) {
                    return 6;
                }
                return ((i6a) arrayList.get(i)).a + i;
            case 7:
                return (i - (((s4b) this.c).y1(false) ? 1 : 0)) + 1;
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((t9c) arrayList2.get(i)).a == 0) {
                    return 1;
                }
                if (((t9c) arrayList2.get(i)).a == 1) {
                    return 2;
                }
                return ((t9c) arrayList2.get(i)).a + i;
            case 11:
                return i;
        }
    }

    public final void l() {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.clear();
        arrayList.add(new i6a(0));
        vl3 vl3Var = (vl3) this.c;
        if (vl3Var.V0 == 0) {
            if (vl3Var.t0) {
                arrayList.add(new i6a(5));
            }
            arrayList.add(new i6a(1));
            arrayList.add(new i6a(4));
            arrayList.add(new i6a(6));
            if (!vl3Var.R0) {
                i6a i6aVar = new i6a(3);
                i6aVar.b = (byte) 0;
                arrayList.add(i6aVar);
                gl3 gl3Var = vl3Var.c1.H3;
                if (gl3Var == null || !gl3Var.c()) {
                    arrayList.add(new i6a(2));
                }
                i6a i6aVar2 = new i6a(3);
                i6aVar2.b = (byte) 1;
                arrayList.add(i6aVar2);
                i6a i6aVar3 = new i6a(3);
                i6aVar3.b = (byte) 2;
                arrayList.add(i6aVar3);
                i6a i6aVar4 = new i6a(3);
                i6aVar4.b = (byte) 3;
                arrayList.add(i6aVar4);
                i6a i6aVar5 = new i6a(3);
                i6aVar5.b = (byte) 4;
                arrayList.add(i6aVar5);
            }
        }
    }

    public ko0(jp0 jp0Var, rba rbaVar) {
        this.a = (byte) 0;
        this.b = jp0Var;
        this.c = rbaVar;
    }

    private final void i(View view, int i, int i2) {
    }

    private final void j(View view, int i, int i2) {
    }

    private final void k(View view, int i, int i2) {
    }

    public ko0(vl3 vl3Var) {
        this.a = (byte) 6;
        this.c = vl3Var;
        this.b = new ArrayList();
        l();
    }

    public ko0(byte b, Context context, Object obj) {
        this.a = b;
        this.c = obj;
        this.b = context;
    }
}
