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
public final class ap0 extends ijf {
    public final byte a;
    public final Object b;
    public final Object c;

    public ap0(txe txeVar) {
        this.a = (byte) 10;
        this.c = txeVar;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new rxe(0));
        rxe rxeVar = new rxe(2);
        rxeVar.b = (byte) 0;
        arrayList.add(rxeVar);
        rxe rxeVar2 = new rxe(2);
        rxeVar2.b = (byte) 1;
        arrayList.add(rxeVar2);
        rxe rxeVar3 = new rxe(2);
        rxeVar3.b = (byte) 2;
        arrayList.add(rxeVar3);
        rxe rxeVar4 = new rxe(2);
        rxeVar4.b = (byte) 3;
        arrayList.add(rxeVar4);
        rxe rxeVar5 = new rxe(2);
        rxeVar5.b = (byte) 4;
        arrayList.add(rxeVar5);
    }

    @Override
    public final void b(View view, int i, int i2) {
        jfb jfbVar;
        k45 k45Var;
        e eVar;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return;
            case 1:
                bt0 bt0Var = (bt0) view;
                dqa dqaVar = (dqa) obj;
                if (i == 0) {
                    jfbVar = dqaVar.e;
                } else {
                    jfbVar = (jfb) dqaVar.f.get(i - 1);
                }
                jfbVar.H(null);
                bt0Var.setList(jfbVar);
                bt0Var.setVisibleHeight(dqaVar.w);
                return;
            case 2:
                if (view instanceof gw1) {
                    ((gw1) view).a.Md(((yv1) obj).N3);
                }
                WeakHashMap weakHashMap = cif.a;
                shf.c(view);
                return;
            case 3:
                wc7 wc7Var = (wc7) view;
                wc7Var.i();
                wc7Var.l(false);
                return;
            case 4:
                xu7 xu7Var = (xu7) obj;
                tu7[] tu7VarArr = xu7Var.b;
                tu7VarArr[i].h.j3.O(false);
                tu7 tu7Var = tu7VarArr[i];
                if (!tu7Var.u) {
                    boolean z = tu7Var.E;
                    if (!z) {
                        if ((i == 0 || i == 1) && !tu7Var.D && !z && !xu7Var.h) {
                            tu7Var.D = true;
                            cn7 messagesStorage = xu7Var.getMessagesStorage();
                            messagesStorage.a.b(new nb5(messagesStorage, i, new b81(xu7Var, tu7Var, i, (byte) 3), (byte) 17));
                        }
                    } else {
                        xu7Var.y1(i, false);
                    }
                }
                xu7Var.j2(i, false);
                return;
            case 5:
                return;
            case 6:
                ((ll9) view).a(i2);
                return;
            case 7:
                im3 im3Var = (im3) obj;
                im3Var.P(view, i, im3Var.Q0, true);
                return;
            case 8:
                v4b v4bVar = (v4b) obj;
                if (i2 == 0) {
                    v4bVar.s2(false);
                    k45Var = v4bVar.W1;
                    if (k45Var == null) {
                        return;
                    }
                } else if (i2 == 2) {
                    v4bVar.s2(true);
                    k45Var = v4bVar.X1;
                    if (k45Var == null) {
                        return;
                    }
                } else {
                    return;
                }
                h3b h3bVar = k45Var.S1;
                FrameLayout frameLayout = (FrameLayout) view;
                frameLayout.removeAllViews();
                nm.F2(h3bVar);
                frameLayout.addView(h3bVar);
                return;
            case 9:
                return;
            case 10:
                txe txeVar = (txe) obj;
                txeVar.M(view, i, txeVar.h0, true);
                return;
            case 11:
                djf djfVar = (djf) obj;
                SparseArray sparseArray = djfVar.a;
                bjf bjfVar = (bjf) sparseArray.get(i);
                if (bjfVar != null) {
                    eVar = bjfVar.a;
                } else {
                    e i0 = djfVar.i0(i);
                    bjf bjfVar2 = new bjf(i0);
                    sparseArray.put(i, bjfVar2);
                    eVar = i0;
                    bjfVar = bjfVar2;
                }
                if (!bjfVar.b) {
                    eVar.onFragmentCreate();
                    bjfVar.b = true;
                }
                eVar.setParentLayout(djfVar.getParentLayout());
                eVar.setSimpleMenuOverlayHost(djfVar);
                if (eVar.getFragmentView() == null) {
                    eVar.performCreateView((Context) this.b);
                    eVar.setTitleOverlayText(djfVar.n, djfVar.r, djfVar.s);
                }
                FrameLayout frameLayout2 = (FrameLayout) view;
                frameLayout2.removeAllViews();
                View fragmentView = eVar.getFragmentView();
                nm.F2(fragmentView);
                if (!eVar.hasOwnBackground() && fragmentView.getBackground() == null) {
                    ane.h(yle.X5, null, fragmentView);
                }
                frameLayout2.addView(fragmentView, euh.c(-1.0f, -1));
                if (eVar.getActionBar() != null && eVar.getActionBar().O) {
                    nm.F2(eVar.getActionBar());
                    frameLayout2.addView(eVar.getActionBar());
                }
                WeakHashMap weakHashMap2 = cif.a;
                shf.c(frameLayout2);
                djfVar.checkSystemBarColors();
                djfVar.h0();
                return;
            default:
                wrf.r1((l8f) view, false);
                return;
        }
    }

    @Override
    public final View d(int i) {
        h3b h3bVar;
        vl4 vl4Var;
        int i2;
        int i3;
        int i4;
        ule uleVar;
        int i5;
        d65 d65Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    return ((yp0) obj2).b;
                }
                return ((qca) obj).b;
            case 1:
                return new bt0((dqa) obj, (Context) obj2);
            case 2:
                Context context = (Context) obj2;
                yv1 yv1Var = (yv1) obj;
                if (i == 0) {
                    return new mv1(yv1Var, context);
                }
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 7);
                bundle.putInt("searchType", i);
                bundle.putString("searchHashtag", yv1Var.N3);
                ps1 ps1Var = new ps1(context, yv1Var.getParentLayout(), bundle, (byte) 0);
                ps1Var.h = false;
                wh1 wh1Var = ps1Var.a;
                wh1Var.R.a = yv1Var.R;
                wh1Var.La = yv1Var.Na;
                wh1Var.Ma = yv1Var;
                wh1Var.w9 = new kq6(this, (byte) 16);
                return ps1Var;
            case 3:
                return new wc7((cd7) obj, (Context) obj2, i);
            case 4:
                xu7 xu7Var = (xu7) obj;
                tu7 tu7Var = xu7Var.b[i];
                Context context2 = (Context) obj2;
                tu7Var.h = xu7Var.I0(context2, i);
                tu7Var.i = null;
                mu7 mu7Var = new mu7(this, (Context) obj2, tu7Var.h, xu7.i0(xu7Var), new yl7(this, i, (byte) 2), i);
                tu7Var.j = mu7Var;
                kn0 kn0Var = xu7Var.getBaseSimpleGlass().c;
                nn0 s = awg.s(xu7.j0(xu7Var));
                View view = mu7Var.d;
                view.setElevation(0.0f);
                in0 c = kn0Var.c(view, null, false);
                c.q(s);
                c.s(nm.M(20.0f));
                view.setBackground(c);
                view.setClipToOutline(false);
                mu7Var.setClipChildren(false);
                mu7Var.setClipToPadding(false);
                xu7Var.J0(context2, i);
                tu7Var.j.addView(tu7Var.k, euh.e(-2, 60, 49));
                xu7Var.k2(i);
                return tu7Var.j;
            case 5:
                FrameLayout frameLayout = new FrameLayout((Activity) obj2);
                frameLayout.setOnClickListener(new cr6(this, (byte) 29));
                return frameLayout;
            case 6:
                return new ll9((ml9) obj, (Context) obj2);
            case 7:
                im3 im3Var = (im3) obj;
                an3 an3Var = im3Var.P0;
                if (i == 1) {
                    return im3Var.d0;
                }
                if (i == 3) {
                    return im3Var.l0;
                }
                if (i == 4) {
                    return im3Var.q0;
                }
                if (i == 5) {
                    return im3Var.x0;
                }
                if (i == 2) {
                    z5a z5aVar = new z5a(im3Var.N0, an3Var);
                    im3Var.M0 = z5aVar;
                    z5aVar.b(im3Var.Z0, im3Var.a1, false);
                    im3Var.M0.b.setClipToPadding(false);
                    im3Var.M0.b.l(new j7a(this, (byte) 0));
                    im3Var.M0.b.J0(new um9(im3Var, (byte) 26));
                    im3Var.M0.setUiCallback(im3Var);
                    return im3Var.M0;
                } else if (i == 6) {
                    return im3Var.v0;
                } else {
                    vl4 vl4Var2 = new vl4(an3Var);
                    vl4Var2.setChatPreviewDelegate(im3Var.V0);
                    vl4Var2.setUiCallback(im3Var);
                    vl4Var2.j(im3Var.Z0, im3Var.a1, false);
                    kn0 kn0Var2 = im3Var.c1;
                    if (kn0Var2 != null) {
                        vl4Var2.setBlurredBackgroundDrawableFactory(kn0Var2);
                    }
                    ov ovVar = vl4Var2.b;
                    ovVar.setClipToPadding(false);
                    ovVar.l(new j7a(this, (byte) 1));
                    ovVar.J0(new um9(im3Var, (byte) 26));
                    return vl4Var2;
                }
            case 8:
                v4b v4bVar = (v4b) obj;
                if (i == 0) {
                    v4bVar.s2(false);
                    k45 k45Var = v4bVar.W1;
                    if (k45Var == null) {
                        return null;
                    }
                    h3bVar = k45Var.S1;
                } else if (i == 1) {
                    h3bVar = v4bVar.S1;
                } else if (i != 2) {
                    return null;
                } else {
                    v4bVar.s2(true);
                    k45 k45Var2 = v4bVar.X1;
                    if (k45Var2 == null) {
                        return null;
                    }
                    h3bVar = k45Var2.S1;
                }
                nm.F2(h3bVar);
                FrameLayout frameLayout2 = new FrameLayout((Context) obj2);
                frameLayout2.addView(h3bVar, euh.e(-1, -1, 119));
                return frameLayout2;
            case 9:
                FrameLayout frameLayout3 = new FrameLayout((Activity) obj2);
                frameLayout3.setOnClickListener(new yka(this, (byte) 28));
                return frameLayout3;
            case 10:
                txe txeVar = (txe) obj;
                xxe xxeVar = txeVar.z0;
                if (i == 1) {
                    return txeVar.c0;
                }
                if (i == 2) {
                    i2 = ((e) xxeVar).currentAccount;
                    z5a z5aVar2 = new z5a(i2, xxeVar);
                    z5aVar2.setUiCallback(txeVar);
                    vl4Var = z5aVar2;
                } else {
                    vl4 vl4Var3 = new vl4(xxeVar);
                    vl4Var3.setChatPreviewDelegate(txeVar.x0);
                    vl4Var3.setUiCallback(txeVar);
                    vl4Var = vl4Var3;
                }
                return vl4Var;
            case 11:
                return new sn8((Context) obj2, (byte) 29);
            default:
                wrf wrfVar = (wrf) obj;
                l8f[] l8fVarArr = wrfVar.C0;
                l8f l8fVar = l8fVarArr[i];
                if (l8fVar == null) {
                    Context context3 = (Context) obj2;
                    i3 = ((e) wrfVar).currentAccount;
                    i4 = ((e) wrfVar).classGuid;
                    c0 c0Var = new c0(this, i, (byte) 2);
                    fqf fqfVar = new fqf(wrfVar);
                    fqf fqfVar2 = new fqf(wrfVar);
                    uleVar = ((e) wrfVar).resourceProvider;
                    if (i == 1) {
                        i5 = 3;
                    } else {
                        i5 = -1;
                    }
                    j64 j64Var = new j64(context3, i3, i4, false, c0Var, fqfVar, fqfVar2, uleVar, i5, 1);
                    l8fVarArr[i] = j64Var;
                    wrfVar.s1(i);
                    d65Var = ((e) wrfVar).glassEngine;
                    d65Var.b(j64Var);
                    j64Var.setFocusableInTouchMode(false);
                    j64Var.setClipChildren(false);
                    j64Var.setClipToPadding(false);
                    if (i == 0) {
                        j64Var.z1();
                    } else {
                        j64Var.setSelectorType(9);
                        j64Var.setSelectorDrawableColor(0);
                    }
                    j64Var.j3.r = false;
                    j64Var.l(new l4f(this, i));
                    l8fVarArr[i] = j64Var;
                    return j64Var;
                }
                return l8fVar;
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
                return ((dqa) obj2).f.size() + 1;
            case 2:
                return 3;
            case 3:
                return ((cd7) obj2).e.a.size();
            case 4:
            case 5:
                return 2;
            case 6:
                return 5;
            case 7:
                return ((ArrayList) obj).size();
            case 8:
                v4b v4bVar = (v4b) obj2;
                return (v4bVar.B1(true) ? 1 : 0) + (v4bVar.B1(false) ? 1 : 0) + 1;
            case 9:
                return 2;
            case 10:
                return ((ArrayList) obj).size();
            case 11:
                return 4;
            default:
                if (!((wrf) obj2).o0) {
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
                return ((jfb) ((dqa) this.c).f.get(i - 1)).E.hashCode();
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
                    return fj6.M0(2131746241, null);
                }
                return h2f.I0(((jfb) ((dqa) this.c).f.get(i - 1)).E);
            case 2:
                if (i != 1) {
                    if (i != 2) {
                        return fj6.M0(2131745238, null);
                    }
                    return fj6.M0(2131745241, null);
                }
                return fj6.M0(2131745267, null);
            case 7:
                ArrayList arrayList = (ArrayList) obj;
                if (((k7a) arrayList.get(i)).a == 0) {
                    return fj6.M0(2131745352, null);
                }
                if (((k7a) arrayList.get(i)).a == 1) {
                    return fj6.M0(2131752182, null);
                }
                if (((k7a) arrayList.get(i)).a == 4) {
                    return fj6.M0(2131754131, null);
                }
                if (((k7a) arrayList.get(i)).a == 6) {
                    return fj6.M0(2131745262, null);
                }
                if (((k7a) arrayList.get(i)).a == 2) {
                    return fj6.M0(2131751266, null);
                }
                if (((k7a) arrayList.get(i)).a == 5) {
                    return fj6.M0(2131746115, null);
                }
                lm4 lm4Var = nm4.n3[((k7a) arrayList.get(i)).b];
                String str = lm4Var.c;
                if (str != null) {
                    return str;
                }
                return fj6.M0(lm4Var.b, null);
            case 10:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((rxe) arrayList2.get(i)).a == 0) {
                    return fj6.M0(2131745285, null);
                }
                if (((rxe) arrayList2.get(i)).a == 1) {
                    return fj6.M0(2131751266, null);
                }
                lm4 lm4Var2 = nm4.n3[((rxe) arrayList2.get(i)).b];
                String str2 = lm4Var2.c;
                if (str2 != null) {
                    return str2;
                }
                return fj6.M0(lm4Var2.b, null);
            case 12:
                if (i == 0) {
                    i2 = 2131742307;
                } else {
                    i2 = 2131742578;
                }
                return fj6.M0(i2, null);
            default:
                return super.g(i);
        }
    }

    @Override
    public final int h(int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
            case 2:
                return i;
            case 1:
            case 5:
            case 9:
            case 11:
            default:
                return super.h(i);
            case 3:
                return ((zc7) ((cd7) obj).e.a.get(i)).a;
            case 4:
                return i;
            case 6:
                if (i == 0) {
                    return 0;
                }
                return 1;
            case 7:
                ArrayList arrayList = (ArrayList) obj2;
                if (((k7a) arrayList.get(i)).a == 0) {
                    return 1;
                }
                if (((k7a) arrayList.get(i)).a == 1) {
                    return 3;
                }
                if (((k7a) arrayList.get(i)).a == 4) {
                    return 4;
                }
                if (((k7a) arrayList.get(i)).a == 2) {
                    return 2;
                }
                if (((k7a) arrayList.get(i)).a == 5) {
                    return 5;
                }
                if (((k7a) arrayList.get(i)).a == 6) {
                    return 6;
                }
                return ((k7a) arrayList.get(i)).a + i;
            case 8:
                return (i - (((v4b) obj).B1(false) ? 1 : 0)) + 1;
            case 10:
                ArrayList arrayList2 = (ArrayList) obj2;
                if (((rxe) arrayList2.get(i)).a == 0) {
                    return 1;
                }
                if (((rxe) arrayList2.get(i)).a == 1) {
                    return 2;
                }
                return ((rxe) arrayList2.get(i)).a + i;
            case 12:
                return i;
        }
    }

    public final void l() {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.clear();
        arrayList.add(new k7a(0));
        im3 im3Var = (im3) this.c;
        if (im3Var.Y0 == 0) {
            if (im3Var.w0) {
                arrayList.add(new k7a(5));
            }
            arrayList.add(new k7a(1));
            arrayList.add(new k7a(4));
            arrayList.add(new k7a(6));
            if (!im3Var.U0) {
                k7a k7aVar = new k7a(3);
                k7aVar.b = (byte) 0;
                arrayList.add(k7aVar);
                ul3 ul3Var = im3Var.f1.K3;
                if (ul3Var == null || !ul3Var.c()) {
                    arrayList.add(new k7a(2));
                }
                k7a k7aVar2 = new k7a(3);
                k7aVar2.b = (byte) 1;
                arrayList.add(k7aVar2);
                k7a k7aVar3 = new k7a(3);
                k7aVar3.b = (byte) 2;
                arrayList.add(k7aVar3);
                k7a k7aVar4 = new k7a(3);
                k7aVar4.b = (byte) 3;
                arrayList.add(k7aVar4);
                k7a k7aVar5 = new k7a(3);
                k7aVar5.b = (byte) 4;
                arrayList.add(k7aVar5);
            }
        }
    }

    public ap0(yp0 yp0Var, qca qcaVar) {
        this.a = (byte) 0;
        this.b = yp0Var;
        this.c = qcaVar;
    }

    private final void i(View view, int i, int i2) {
    }

    private final void j(View view, int i, int i2) {
    }

    private final void k(View view, int i, int i2) {
    }

    public ap0(im3 im3Var) {
        this.a = (byte) 7;
        this.c = im3Var;
        this.b = new ArrayList();
        l();
    }

    public ap0(byte b, Context context, Object obj) {
        this.a = b;
        this.c = obj;
        this.b = context;
    }
}
