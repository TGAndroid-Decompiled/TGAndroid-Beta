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
public final class ap0 extends lff {
    public final byte a;
    public final Object b;
    public final Object c;

    public ap0(que queVar) {
        this.a = (byte) 10;
        this.c = queVar;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new oue(0));
        oue oueVar = new oue(2);
        oueVar.b = (byte) 0;
        arrayList.add(oueVar);
        oue oueVar2 = new oue(2);
        oueVar2.b = (byte) 1;
        arrayList.add(oueVar2);
        oue oueVar3 = new oue(2);
        oueVar3.b = (byte) 2;
        arrayList.add(oueVar3);
        oue oueVar4 = new oue(2);
        oueVar4.b = (byte) 3;
        arrayList.add(oueVar4);
        oue oueVar5 = new oue(2);
        oueVar5.b = (byte) 4;
        arrayList.add(oueVar5);
    }

    @Override
    public final void b(View view, int i, int i2) {
        qdb qdbVar;
        j45 j45Var;
        e eVar;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return;
            case 1:
                bt0 bt0Var = (bt0) view;
                koa koaVar = (koa) obj;
                if (i == 0) {
                    qdbVar = koaVar.e;
                } else {
                    qdbVar = (qdb) koaVar.f.get(i - 1);
                }
                qdbVar.H(null);
                bt0Var.setList(qdbVar);
                bt0Var.setVisibleHeight(koaVar.w);
                return;
            case 2:
                if (view instanceof gw1) {
                    ((gw1) view).a.Kd(((yv1) obj).N3);
                }
                WeakHashMap weakHashMap = fef.a;
                vdf.c(view);
                return;
            case 3:
                qb7 qb7Var = (qb7) view;
                qb7Var.i();
                qb7Var.l(false);
                return;
            case 4:
                st7 st7Var = (st7) obj;
                ot7[] ot7VarArr = st7Var.b;
                ot7VarArr[i].h.j3.O(false);
                ot7 ot7Var = ot7VarArr[i];
                if (!ot7Var.u) {
                    boolean z = ot7Var.E;
                    if (!z) {
                        if ((i == 0 || i == 1) && !ot7Var.D && !z && !st7Var.h) {
                            ot7Var.D = true;
                            xl7 messagesStorage = st7Var.getMessagesStorage();
                            messagesStorage.a.b(new lb5(messagesStorage, i, new a81(st7Var, ot7Var, i, (byte) 3), (byte) 17));
                        }
                    } else {
                        st7Var.y1(i, false);
                    }
                }
                st7Var.j2(i, false);
                return;
            case 5:
                return;
            case 6:
                ((tj9) view).a(i2);
                return;
            case 7:
                hm3 hm3Var = (hm3) obj;
                hm3Var.P(view, i, hm3Var.Q0, true);
                return;
            case 8:
                c3b c3bVar = (c3b) obj;
                if (i2 == 0) {
                    c3bVar.s2(false);
                    j45Var = c3bVar.W1;
                    if (j45Var == null) {
                        return;
                    }
                } else if (i2 == 2) {
                    c3bVar.s2(true);
                    j45Var = c3bVar.X1;
                    if (j45Var == null) {
                        return;
                    }
                } else {
                    return;
                }
                o1b o1bVar = j45Var.S1;
                FrameLayout frameLayout = (FrameLayout) view;
                frameLayout.removeAllViews();
                nm.F2(o1bVar);
                frameLayout.addView(o1bVar);
                return;
            case 9:
                return;
            case 10:
                que queVar = (que) obj;
                queVar.M(view, i, queVar.h0, true);
                return;
            case 11:
                gff gffVar = (gff) obj;
                SparseArray sparseArray = gffVar.a;
                eff effVar = (eff) sparseArray.get(i);
                if (effVar != null) {
                    eVar = effVar.a;
                } else {
                    e i0 = gffVar.i0(i);
                    eff effVar2 = new eff(i0);
                    sparseArray.put(i, effVar2);
                    eVar = i0;
                    effVar = effVar2;
                }
                if (!effVar.b) {
                    eVar.onFragmentCreate();
                    effVar.b = true;
                }
                eVar.setParentLayout(gffVar.getParentLayout());
                eVar.setSimpleMenuOverlayHost(gffVar);
                if (eVar.getFragmentView() == null) {
                    eVar.performCreateView((Context) this.b);
                    eVar.setTitleOverlayText(gffVar.n, gffVar.r, gffVar.s);
                }
                FrameLayout frameLayout2 = (FrameLayout) view;
                frameLayout2.removeAllViews();
                View fragmentView = eVar.getFragmentView();
                nm.F2(fragmentView);
                if (!eVar.hasOwnBackground() && fragmentView.getBackground() == null) {
                    cke.h(aje.X5, null, fragmentView);
                }
                frameLayout2.addView(fragmentView, nqh.c(-1.0f, -1));
                if (eVar.getActionBar() != null && eVar.getActionBar().O) {
                    nm.F2(eVar.getActionBar());
                    frameLayout2.addView(eVar.getActionBar());
                }
                WeakHashMap weakHashMap2 = fef.a;
                vdf.c(frameLayout2);
                gffVar.checkSystemBarColors();
                gffVar.h0();
                return;
            default:
                cof.r1((t4f) view, false);
                return;
        }
    }

    @Override
    public final View d(int i) {
        o1b o1bVar;
        ul4 ul4Var;
        int i2;
        int i3;
        int i4;
        wie wieVar;
        int i5;
        c65 c65Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    return ((yp0) obj2).b;
                }
                return ((waa) obj).b;
            case 1:
                return new bt0((koa) obj, (Context) obj2);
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
                ns1 ns1Var = new ns1(context, yv1Var.getParentLayout(), bundle, (byte) 0);
                ns1Var.h = false;
                vh1 vh1Var = ns1Var.a;
                vh1Var.R.a = yv1Var.R;
                vh1Var.La = yv1Var.Na;
                vh1Var.Ma = yv1Var;
                vh1Var.w9 = new pp6(this, (byte) 16);
                return ns1Var;
            case 3:
                return new qb7((wb7) obj, (Context) obj2, i);
            case 4:
                st7 st7Var = (st7) obj;
                ot7 ot7Var = st7Var.b[i];
                Context context2 = (Context) obj2;
                ot7Var.h = st7Var.I0(context2, i);
                ot7Var.i = null;
                ht7 ht7Var = new ht7(this, (Context) obj2, ot7Var.h, st7.i0(st7Var), new sk7(this, i, (byte) 2), i);
                ot7Var.j = ht7Var;
                kn0 kn0Var = st7Var.getBaseSimpleGlass().c;
                nn0 s = ksg.s(st7.j0(st7Var));
                View view = ht7Var.d;
                view.setElevation(0.0f);
                in0 c = kn0Var.c(view, null, false);
                c.q(s);
                c.s(nm.M(20.0f));
                view.setBackground(c);
                view.setClipToOutline(false);
                ht7Var.setClipChildren(false);
                ht7Var.setClipToPadding(false);
                st7Var.J0(context2, i);
                ot7Var.j.addView(ot7Var.k, nqh.e(-2, 60, 49));
                st7Var.k2(i);
                return ot7Var.j;
            case 5:
                FrameLayout frameLayout = new FrameLayout((Activity) obj2);
                frameLayout.setOnClickListener(new hq6(this, (byte) 29));
                return frameLayout;
            case 6:
                return new tj9((uj9) obj, (Context) obj2);
            case 7:
                hm3 hm3Var = (hm3) obj;
                zm3 zm3Var = hm3Var.P0;
                if (i == 1) {
                    return hm3Var.d0;
                }
                if (i == 3) {
                    return hm3Var.l0;
                }
                if (i == 4) {
                    return hm3Var.q0;
                }
                if (i == 5) {
                    return hm3Var.x0;
                }
                if (i == 2) {
                    e4a e4aVar = new e4a(hm3Var.N0, zm3Var);
                    hm3Var.M0 = e4aVar;
                    e4aVar.b(hm3Var.Z0, hm3Var.a1, false);
                    hm3Var.M0.b.setClipToPadding(false);
                    hm3Var.M0.b.l(new n5a(this, (byte) 0));
                    hm3Var.M0.b.J0(new vm9(hm3Var, (byte) 24));
                    hm3Var.M0.setUiCallback(hm3Var);
                    return hm3Var.M0;
                } else if (i == 6) {
                    return hm3Var.v0;
                } else {
                    ul4 ul4Var2 = new ul4(zm3Var);
                    ul4Var2.setChatPreviewDelegate(hm3Var.V0);
                    ul4Var2.setUiCallback(hm3Var);
                    ul4Var2.j(hm3Var.Z0, hm3Var.a1, false);
                    kn0 kn0Var2 = hm3Var.c1;
                    if (kn0Var2 != null) {
                        ul4Var2.setBlurredBackgroundDrawableFactory(kn0Var2);
                    }
                    ov ovVar = ul4Var2.b;
                    ovVar.setClipToPadding(false);
                    ovVar.l(new n5a(this, (byte) 1));
                    ovVar.J0(new vm9(hm3Var, (byte) 24));
                    return ul4Var2;
                }
            case 8:
                c3b c3bVar = (c3b) obj;
                if (i == 0) {
                    c3bVar.s2(false);
                    j45 j45Var = c3bVar.W1;
                    if (j45Var == null) {
                        return null;
                    }
                    o1bVar = j45Var.S1;
                } else if (i == 1) {
                    o1bVar = c3bVar.S1;
                } else if (i != 2) {
                    return null;
                } else {
                    c3bVar.s2(true);
                    j45 j45Var2 = c3bVar.X1;
                    if (j45Var2 == null) {
                        return null;
                    }
                    o1bVar = j45Var2.S1;
                }
                nm.F2(o1bVar);
                FrameLayout frameLayout2 = new FrameLayout((Context) obj2);
                frameLayout2.addView(o1bVar, nqh.e(-1, -1, 119));
                return frameLayout2;
            case 9:
                FrameLayout frameLayout3 = new FrameLayout((Activity) obj2);
                frameLayout3.setOnClickListener(new dja(this, (byte) 27));
                return frameLayout3;
            case 10:
                que queVar = (que) obj;
                uue uueVar = queVar.z0;
                if (i == 1) {
                    return queVar.c0;
                }
                if (i == 2) {
                    i2 = ((e) uueVar).currentAccount;
                    e4a e4aVar2 = new e4a(i2, uueVar);
                    e4aVar2.setUiCallback(queVar);
                    ul4Var = e4aVar2;
                } else {
                    ul4 ul4Var3 = new ul4(uueVar);
                    ul4Var3.setChatPreviewDelegate(queVar.x0);
                    ul4Var3.setUiCallback(queVar);
                    ul4Var = ul4Var3;
                }
                return ul4Var;
            case 11:
                return new am8((Context) obj2, (byte) 29);
            default:
                cof cofVar = (cof) obj;
                t4f[] t4fVarArr = cofVar.C0;
                t4f t4fVar = t4fVarArr[i];
                if (t4fVar == null) {
                    Context context3 = (Context) obj2;
                    i3 = ((e) cofVar).currentAccount;
                    i4 = ((e) cofVar).classGuid;
                    c0 c0Var = new c0(this, i, (byte) 2);
                    lmf lmfVar = new lmf(cofVar);
                    lmf lmfVar2 = new lmf(cofVar);
                    wieVar = ((e) cofVar).resourceProvider;
                    if (i == 1) {
                        i5 = 3;
                    } else {
                        i5 = -1;
                    }
                    i64 i64Var = new i64(context3, i3, i4, false, c0Var, lmfVar, lmfVar2, wieVar, i5, 1);
                    t4fVarArr[i] = i64Var;
                    cofVar.s1(i);
                    c65Var = ((e) cofVar).glassEngine;
                    c65Var.b(i64Var);
                    i64Var.setFocusableInTouchMode(false);
                    i64Var.setClipChildren(false);
                    i64Var.setClipToPadding(false);
                    if (i == 0) {
                        i64Var.z1();
                    } else {
                        i64Var.setSelectorType(9);
                        i64Var.setSelectorDrawableColor(0);
                    }
                    i64Var.j3.r = false;
                    i64Var.l(new t0f(this, i));
                    t4fVarArr[i] = i64Var;
                    return i64Var;
                }
                return t4fVar;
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
                return ((koa) obj2).f.size() + 1;
            case 2:
                return 3;
            case 3:
                return ((wb7) obj2).e.a.size();
            case 4:
            case 5:
                return 2;
            case 6:
                return 5;
            case 7:
                return ((ArrayList) obj).size();
            case 8:
                c3b c3bVar = (c3b) obj2;
                return (c3bVar.B1(true) ? 1 : 0) + (c3bVar.B1(false) ? 1 : 0) + 1;
            case 9:
                return 2;
            case 10:
                return ((ArrayList) obj).size();
            case 11:
                return 4;
            default:
                if (!((cof) obj2).o0) {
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
                return ((qdb) ((koa) this.c).f.get(i - 1)).E.hashCode();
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
                    return ki6.M0(2131746274, null);
                }
                return yye.H0(((qdb) ((koa) this.c).f.get(i - 1)).E);
            case 2:
                if (i != 1) {
                    if (i != 2) {
                        return ki6.M0(2131745271, null);
                    }
                    return ki6.M0(2131745274, null);
                }
                return ki6.M0(2131745300, null);
            case 7:
                ArrayList arrayList = (ArrayList) obj;
                if (((o5a) arrayList.get(i)).a == 0) {
                    return ki6.M0(2131745385, null);
                }
                if (((o5a) arrayList.get(i)).a == 1) {
                    return ki6.M0(2131752182, null);
                }
                if (((o5a) arrayList.get(i)).a == 4) {
                    return ki6.M0(2131754131, null);
                }
                if (((o5a) arrayList.get(i)).a == 6) {
                    return ki6.M0(2131745295, null);
                }
                if (((o5a) arrayList.get(i)).a == 2) {
                    return ki6.M0(2131751266, null);
                }
                if (((o5a) arrayList.get(i)).a == 5) {
                    return ki6.M0(2131746148, null);
                }
                km4 km4Var = mm4.n3[((o5a) arrayList.get(i)).b];
                String str = km4Var.c;
                if (str != null) {
                    return str;
                }
                return ki6.M0(km4Var.b, null);
            case 10:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((oue) arrayList2.get(i)).a == 0) {
                    return ki6.M0(2131745318, null);
                }
                if (((oue) arrayList2.get(i)).a == 1) {
                    return ki6.M0(2131751266, null);
                }
                km4 km4Var2 = mm4.n3[((oue) arrayList2.get(i)).b];
                String str2 = km4Var2.c;
                if (str2 != null) {
                    return str2;
                }
                return ki6.M0(km4Var2.b, null);
            case 12:
                if (i == 0) {
                    i2 = 2131742342;
                } else {
                    i2 = 2131742613;
                }
                return ki6.M0(i2, null);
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
                return ((tb7) ((wb7) obj).e.a.get(i)).a;
            case 4:
                return i;
            case 6:
                if (i == 0) {
                    return 0;
                }
                return 1;
            case 7:
                ArrayList arrayList = (ArrayList) obj2;
                if (((o5a) arrayList.get(i)).a == 0) {
                    return 1;
                }
                if (((o5a) arrayList.get(i)).a == 1) {
                    return 3;
                }
                if (((o5a) arrayList.get(i)).a == 4) {
                    return 4;
                }
                if (((o5a) arrayList.get(i)).a == 2) {
                    return 2;
                }
                if (((o5a) arrayList.get(i)).a == 5) {
                    return 5;
                }
                if (((o5a) arrayList.get(i)).a == 6) {
                    return 6;
                }
                return ((o5a) arrayList.get(i)).a + i;
            case 8:
                return (i - (((c3b) obj).B1(false) ? 1 : 0)) + 1;
            case 10:
                ArrayList arrayList2 = (ArrayList) obj2;
                if (((oue) arrayList2.get(i)).a == 0) {
                    return 1;
                }
                if (((oue) arrayList2.get(i)).a == 1) {
                    return 2;
                }
                return ((oue) arrayList2.get(i)).a + i;
            case 12:
                return i;
        }
    }

    public final void l() {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.clear();
        arrayList.add(new o5a(0));
        hm3 hm3Var = (hm3) this.c;
        if (hm3Var.Y0 == 0) {
            if (hm3Var.w0) {
                arrayList.add(new o5a(5));
            }
            arrayList.add(new o5a(1));
            arrayList.add(new o5a(4));
            arrayList.add(new o5a(6));
            if (!hm3Var.U0) {
                o5a o5aVar = new o5a(3);
                o5aVar.b = (byte) 0;
                arrayList.add(o5aVar);
                tl3 tl3Var = hm3Var.f1.K3;
                if (tl3Var == null || !tl3Var.c()) {
                    arrayList.add(new o5a(2));
                }
                o5a o5aVar2 = new o5a(3);
                o5aVar2.b = (byte) 1;
                arrayList.add(o5aVar2);
                o5a o5aVar3 = new o5a(3);
                o5aVar3.b = (byte) 2;
                arrayList.add(o5aVar3);
                o5a o5aVar4 = new o5a(3);
                o5aVar4.b = (byte) 3;
                arrayList.add(o5aVar4);
                o5a o5aVar5 = new o5a(3);
                o5aVar5.b = (byte) 4;
                arrayList.add(o5aVar5);
            }
        }
    }

    public ap0(yp0 yp0Var, waa waaVar) {
        this.a = (byte) 0;
        this.b = yp0Var;
        this.c = waaVar;
    }

    private final void i(View view, int i, int i2) {
    }

    private final void j(View view, int i, int i2) {
    }

    private final void k(View view, int i, int i2) {
    }

    public ap0(hm3 hm3Var) {
        this.a = (byte) 7;
        this.c = hm3Var;
        this.b = new ArrayList();
        l();
    }

    public ap0(byte b, Context context, Object obj) {
        this.a = b;
        this.c = obj;
        this.b = context;
    }
}
