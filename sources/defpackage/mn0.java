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
public final class mn0 extends pnc {
    public final byte a;
    public final Object b;
    public final Object c;

    public mn0(s4c s4cVar) {
        this.a = (byte) 9;
        this.c = s4cVar;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new p4c(0));
        p4c p4cVar = new p4c(2);
        p4cVar.b = (byte) 0;
        arrayList.add(p4cVar);
        p4c p4cVar2 = new p4c(2);
        p4cVar2.b = (byte) 1;
        arrayList.add(p4cVar2);
        p4c p4cVar3 = new p4c(2);
        p4cVar3.b = (byte) 2;
        arrayList.add(p4cVar3);
        p4c p4cVar4 = new p4c(2);
        p4cVar4.b = (byte) 3;
        arrayList.add(p4cVar4);
        p4c p4cVar5 = new p4c(2);
        p4cVar5.b = (byte) 4;
        arrayList.add(p4cVar5);
    }

    @Override
    public final void b(View view, int i, int i2) {
        qab qabVar;
        b05 b05Var;
        e eVar;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return;
            case 1:
                rr0 rr0Var = (rr0) view;
                ala alaVar = (ala) obj;
                if (i == 0) {
                    qabVar = alaVar.e;
                } else {
                    qabVar = (qab) alaVar.f.get(i - 1);
                }
                qabVar.H(null);
                rr0Var.setList(qabVar);
                rr0Var.setVisibleHeight(alaVar.w);
                return;
            case 2:
                if (view instanceof wv1) {
                    ((wv1) view).a.pd(((ov1) obj).J3);
                }
                WeakHashMap weakHashMap = lmc.a;
                bmc.c(view);
                return;
            case 3:
                gq7 gq7Var = (gq7) obj;
                dq7[] dq7VarArr = gq7Var.b;
                dq7VarArr[i].f.g3.O(false);
                if (!dq7VarArr[i].m) {
                    gq7Var.K0(i, false);
                    return;
                }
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
                wza wzaVar = (wza) obj;
                if (i2 == 0) {
                    wzaVar.m2(false);
                    b05Var = wzaVar.T1;
                    if (b05Var == null) {
                        return;
                    }
                } else if (i2 == 2) {
                    wzaVar.m2(true);
                    b05Var = wzaVar.U1;
                    if (b05Var == null) {
                        return;
                    }
                } else {
                    return;
                }
                jya jyaVar = b05Var.P1;
                FrameLayout frameLayout = (FrameLayout) view;
                frameLayout.removeAllViews();
                gl.C2(jyaVar);
                frameLayout.addView(jyaVar);
                return;
            case 8:
                return;
            case 9:
                s4c s4cVar = (s4c) obj;
                s4cVar.M(view, i, s4cVar.e0, true);
                return;
            case 10:
                knc kncVar = (knc) obj;
                SparseArray sparseArray = kncVar.a;
                inc incVar = (inc) sparseArray.get(i);
                if (incVar != null) {
                    eVar = incVar.a;
                } else {
                    e Z = kncVar.Z(i);
                    inc incVar2 = new inc(Z);
                    sparseArray.put(i, incVar2);
                    eVar = Z;
                    incVar = incVar2;
                }
                if (!incVar.b) {
                    eVar.onFragmentCreate();
                    incVar.b = true;
                }
                eVar.setParentLayout(kncVar.getParentLayout());
                eVar.setSimpleMenuOverlayHost(kncVar);
                if (eVar.getFragmentView() == null) {
                    eVar.performCreateView((Context) this.b);
                    eVar.setTitleOverlayText(kncVar.n, kncVar.r, kncVar.s);
                }
                FrameLayout frameLayout2 = (FrameLayout) view;
                frameLayout2.removeAllViews();
                View fragmentView = eVar.getFragmentView();
                gl.C2(fragmentView);
                if (!eVar.hasOwnBackground() && fragmentView.getBackground() == null) {
                    aub.h(ctb.d6, null, fragmentView);
                }
                frameLayout2.addView(fragmentView, uxe.c(-1.0f, -1));
                if (eVar.getActionBar() != null && eVar.getActionBar().L) {
                    gl.C2(eVar.getActionBar());
                    frameLayout2.addView(eVar.getActionBar());
                }
                WeakHashMap weakHashMap2 = lmc.a;
                bmc.c(frameLayout2);
                kncVar.checkSystemBarColors();
                kncVar.Y();
                return;
            default:
                cwc.f1((tec) view, false);
                return;
        }
    }

    @Override
    public final View d(int i) {
        ysb ysbVar;
        ysb ysbVar2;
        jya jyaVar;
        aj4 aj4Var;
        int i2;
        int i3;
        int i4;
        ysb ysbVar3;
        int i5;
        k15 k15Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    return ((lo0) obj2).b;
                }
                return ((o7a) obj).b;
            case 1:
                return new rr0((ala) obj, (Context) obj2);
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
                vv1Var.p9 = new tr9(this, (byte) 16);
                return wr1Var;
            case 3:
                gq7 gq7Var = (gq7) obj;
                dq7 dq7Var = gq7Var.b[i];
                dq7Var.f = gq7Var.o0((Context) obj2, i);
                dq7Var.g = null;
                cq7 cq7Var = dq7Var.f;
                ysbVar = ((e) gq7Var).resourceProvider;
                vp7 vp7Var = new vp7(this, (Context) obj2, cq7Var, ysbVar, new zh7(this, i, (byte) 1), i);
                dq7Var.h = vp7Var;
                wl0 wl0Var = gq7Var.getBaseSimpleGlass().c;
                ysbVar2 = ((e) gq7Var).resourceProvider;
                zl0 r = hzd.r(ysbVar2);
                View view = vp7Var.d;
                view.setElevation(0.0f);
                ul0 c = wl0Var.c(view, null, false);
                c.q(r);
                c.s(gl.M(20.0f));
                view.setBackground(c);
                view.setClipToOutline(false);
                vp7Var.setClipChildren(false);
                vp7Var.setClipToPadding(false);
                return dq7Var.h;
            case 4:
                FrameLayout frameLayout = new FrameLayout((Activity) obj2);
                frameLayout.setOnClickListener(new xu7(this, (byte) 22));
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
                    t0a t0aVar = new t0a(fk3Var.K0, yk3Var);
                    fk3Var.J0 = t0aVar;
                    t0aVar.b(fk3Var.X0, fk3Var.Y0, false);
                    fk3Var.J0.b.setClipToPadding(false);
                    fk3Var.J0.b.j(new g2a(this, (byte) 0));
                    fk3Var.J0.b.H0(new w0a(fk3Var, (byte) 2));
                    fk3Var.J0.setUiCallback(fk3Var);
                    return fk3Var.J0;
                } else if (i == 6) {
                    return fk3Var.s0;
                } else {
                    aj4 aj4Var2 = new aj4(yk3Var);
                    aj4Var2.setChatPreviewDelegate(fk3Var.S0);
                    aj4Var2.setUiCallback(fk3Var);
                    aj4Var2.j(fk3Var.X0, fk3Var.Y0, false);
                    wl0 wl0Var2 = fk3Var.a1;
                    if (wl0Var2 != null) {
                        aj4Var2.setBlurredBackgroundDrawableFactory(wl0Var2);
                    }
                    eu euVar = aj4Var2.b;
                    euVar.setClipToPadding(false);
                    euVar.j(new g2a(this, (byte) 1));
                    euVar.H0(new w0a(fk3Var, (byte) 2));
                    return aj4Var2;
                }
            case 7:
                wza wzaVar = (wza) obj;
                if (i == 0) {
                    wzaVar.m2(false);
                    b05 b05Var = wzaVar.T1;
                    if (b05Var == null) {
                        return null;
                    }
                    jyaVar = b05Var.P1;
                } else if (i == 1) {
                    jyaVar = wzaVar.P1;
                } else if (i != 2) {
                    return null;
                } else {
                    wzaVar.m2(true);
                    b05 b05Var2 = wzaVar.U1;
                    if (b05Var2 == null) {
                        return null;
                    }
                    jyaVar = b05Var2.P1;
                }
                gl.C2(jyaVar);
                FrameLayout frameLayout2 = new FrameLayout((Context) obj2);
                frameLayout2.addView(jyaVar, uxe.e(-1, -1, 119));
                return frameLayout2;
            case 8:
                FrameLayout frameLayout3 = new FrameLayout((Activity) obj2);
                frameLayout3.setOnClickListener(new mxa(this, (byte) 19));
                return frameLayout3;
            case 9:
                s4c s4cVar = (s4c) obj;
                w4c w4cVar = s4cVar.w0;
                if (i == 1) {
                    return s4cVar.W;
                }
                if (i == 2) {
                    i2 = ((e) w4cVar).currentAccount;
                    t0a t0aVar2 = new t0a(i2, w4cVar);
                    t0aVar2.b.j(new r4c((byte) 0));
                    t0aVar2.setUiCallback(s4cVar);
                    aj4Var = t0aVar2;
                } else {
                    aj4 aj4Var3 = new aj4(w4cVar);
                    aj4Var3.setChatPreviewDelegate(s4cVar.u0);
                    aj4Var3.setUiCallback(s4cVar);
                    aj4Var3.b.j(new r4c((byte) 1));
                    aj4Var = aj4Var3;
                }
                return aj4Var;
            case 10:
                return new aw8((Context) obj2, (byte) 22);
            default:
                cwc cwcVar = (cwc) obj;
                tec[] tecVarArr = cwcVar.z0;
                tec tecVar = tecVarArr[i];
                if (tecVar == null) {
                    Context context2 = (Context) obj2;
                    i3 = ((e) cwcVar).currentAccount;
                    i4 = ((e) cwcVar).classGuid;
                    d0 d0Var = new d0(this, i, (byte) 1);
                    kuc kucVar = new kuc(cwcVar);
                    kuc kucVar2 = new kuc(cwcVar);
                    ysbVar3 = ((e) cwcVar).resourceProvider;
                    if (i == 1) {
                        i5 = 3;
                    } else {
                        i5 = -1;
                    }
                    m44 m44Var = new m44(context2, i3, i4, false, d0Var, kucVar, kucVar2, ysbVar3, i5, 1);
                    tecVarArr[i] = m44Var;
                    cwcVar.g1(i);
                    k15Var = ((e) cwcVar).glassEngine;
                    k15Var.b(m44Var);
                    m44Var.setFocusableInTouchMode(false);
                    m44Var.setClipChildren(false);
                    m44Var.setClipToPadding(false);
                    if (i == 0) {
                        m44Var.x1();
                    } else {
                        m44Var.setSelectorType(9);
                        m44Var.setSelectorDrawableColor(0);
                    }
                    m44Var.g3.r = false;
                    m44Var.j(new oac(this, i));
                    tecVarArr[i] = m44Var;
                    return m44Var;
                }
                return tecVar;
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
                return ((ala) obj2).f.size() + 1;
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
                wza wzaVar = (wza) obj2;
                return (wzaVar.w1(true) ? 1 : 0) + (wzaVar.w1(false) ? 1 : 0) + 1;
            case 8:
                return 2;
            case 9:
                return ((ArrayList) obj).size();
            case 10:
                return 4;
            default:
                if (!((cwc) obj2).l0) {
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
                return ((qab) ((ala) this.c).f.get(i - 1)).E.hashCode();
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
                    return ve6.M0(2131746429, null);
                }
                return u8c.F0(((qab) ((ala) this.c).f.get(i - 1)).E);
            case 2:
                if (i != 1) {
                    if (i != 2) {
                        return ve6.M0(2131745429, null);
                    }
                    return ve6.M0(2131745432, null);
                }
                return ve6.M0(2131745458, null);
            case 6:
                ArrayList arrayList = (ArrayList) obj;
                if (((h2a) arrayList.get(i)).a == 0) {
                    return ve6.M0(2131745543, null);
                }
                if (((h2a) arrayList.get(i)).a == 1) {
                    return ve6.M0(2131752215, null);
                }
                if (((h2a) arrayList.get(i)).a == 4) {
                    return ve6.M0(2131754163, null);
                }
                if (((h2a) arrayList.get(i)).a == 6) {
                    return ve6.M0(2131745453, null);
                }
                if (((h2a) arrayList.get(i)).a == 2) {
                    return ve6.M0(2131751300, null);
                }
                if (((h2a) arrayList.get(i)).a == 5) {
                    return ve6.M0(2131746303, null);
                }
                qj4 qj4Var = sj4.k3[((h2a) arrayList.get(i)).b];
                String str = qj4Var.c;
                if (str != null) {
                    return str;
                }
                return ve6.M0(qj4Var.b, null);
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((p4c) arrayList2.get(i)).a == 0) {
                    return ve6.M0(2131745476, null);
                }
                if (((p4c) arrayList2.get(i)).a == 1) {
                    return ve6.M0(2131751300, null);
                }
                qj4 qj4Var2 = sj4.k3[((p4c) arrayList2.get(i)).b];
                String str2 = qj4Var2.c;
                if (str2 != null) {
                    return str2;
                }
                return ve6.M0(qj4Var2.b, null);
            case 11:
                if (i == 0) {
                    i2 = 2131742546;
                } else {
                    i2 = 2131742813;
                }
                return ve6.M0(i2, null);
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
                if (((h2a) arrayList.get(i)).a == 0) {
                    return 1;
                }
                if (((h2a) arrayList.get(i)).a == 1) {
                    return 3;
                }
                if (((h2a) arrayList.get(i)).a == 4) {
                    return 4;
                }
                if (((h2a) arrayList.get(i)).a == 2) {
                    return 2;
                }
                if (((h2a) arrayList.get(i)).a == 5) {
                    return 5;
                }
                if (((h2a) arrayList.get(i)).a == 6) {
                    return 6;
                }
                return ((h2a) arrayList.get(i)).a + i;
            case 7:
                return (i - (((wza) this.c).w1(false) ? 1 : 0)) + 1;
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((p4c) arrayList2.get(i)).a == 0) {
                    return 1;
                }
                if (((p4c) arrayList2.get(i)).a == 1) {
                    return 2;
                }
                return ((p4c) arrayList2.get(i)).a + i;
            case 11:
                return i;
        }
    }

    public final void l() {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.clear();
        arrayList.add(new h2a(0));
        fk3 fk3Var = (fk3) this.c;
        if (fk3Var.W0 == 0) {
            if (fk3Var.t0) {
                arrayList.add(new h2a(5));
            }
            arrayList.add(new h2a(1));
            arrayList.add(new h2a(4));
            arrayList.add(new h2a(6));
            if (!fk3Var.R0) {
                h2a h2aVar = new h2a(3);
                h2aVar.b = (byte) 0;
                arrayList.add(h2aVar);
                qj3 qj3Var = fk3Var.d1.H3;
                if (qj3Var == null || !qj3Var.c()) {
                    arrayList.add(new h2a(2));
                }
                h2a h2aVar2 = new h2a(3);
                h2aVar2.b = (byte) 1;
                arrayList.add(h2aVar2);
                h2a h2aVar3 = new h2a(3);
                h2aVar3.b = (byte) 2;
                arrayList.add(h2aVar3);
                h2a h2aVar4 = new h2a(3);
                h2aVar4.b = (byte) 3;
                arrayList.add(h2aVar4);
                h2a h2aVar5 = new h2a(3);
                h2aVar5.b = (byte) 4;
                arrayList.add(h2aVar5);
            }
        }
    }

    public mn0(lo0 lo0Var, o7a o7aVar) {
        this.a = (byte) 0;
        this.b = lo0Var;
        this.c = o7aVar;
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
