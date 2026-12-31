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
public final class to0 extends mrf {
    public final byte a;
    public final Object b;
    public final Object c;

    public to0(i6f i6fVar) {
        this.a = (byte) 10;
        this.c = i6fVar;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new h6f(0));
        h6f h6fVar = new h6f(2);
        h6fVar.b = (byte) 0;
        arrayList.add(h6fVar);
        h6f h6fVar2 = new h6f(2);
        h6fVar2.b = (byte) 1;
        arrayList.add(h6fVar2);
        h6f h6fVar3 = new h6f(2);
        h6fVar3.b = (byte) 2;
        arrayList.add(h6fVar3);
        h6f h6fVar4 = new h6f(2);
        h6fVar4.b = (byte) 3;
        arrayList.add(h6fVar4);
        h6f h6fVar5 = new h6f(2);
        h6fVar5.b = (byte) 4;
        arrayList.add(h6fVar5);
    }

    @Override
    public final void b(View view, int i, int i2) {
        f8b f8bVar;
        r15 r15Var;
        e eVar;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return;
            case 1:
                qs0 qs0Var = (qs0) view;
                rja rjaVar = (rja) obj;
                if (i == 0) {
                    f8bVar = rjaVar.e;
                } else {
                    f8bVar = (f8b) rjaVar.f.get(i - 1);
                }
                f8bVar.H(null);
                qs0Var.setList(f8bVar);
                qs0Var.setVisibleHeight(rjaVar.w);
                return;
            case 2:
                if (view instanceof ev1) {
                    ((ev1) view).a.Md(((wu1) obj).N3);
                }
                WeakHashMap weakHashMap = fqf.a;
                vpf.c(view);
                return;
            case 3:
                s87 s87Var = (s87) view;
                s87Var.i();
                s87Var.l(false);
                return;
            case 4:
                rq7 rq7Var = (rq7) obj;
                nq7[] nq7VarArr = rq7Var.b;
                nq7VarArr[i].h.j3.O(false);
                nq7 nq7Var = nq7VarArr[i];
                if (!nq7Var.u) {
                    boolean z = nq7Var.E;
                    if (!z) {
                        if ((i == 0 || i == 1) && !nq7Var.D && !z && !rq7Var.h) {
                            nq7Var.D = true;
                            wi7 messagesStorage = rq7Var.getMessagesStorage();
                            messagesStorage.a.b(new t85(messagesStorage, i, new p71(rq7Var, nq7Var, i, (byte) 3), (byte) 17));
                        }
                    } else {
                        rq7Var.y1(i, false);
                    }
                }
                rq7Var.j2(i, false);
                return;
            case 5:
                return;
            case 6:
                ((ag9) view).a(i2);
                return;
            case 7:
                sk3 sk3Var = (sk3) obj;
                sk3Var.O(view, i, sk3Var.Q0, true);
                return;
            case 8:
                zxa zxaVar = (zxa) obj;
                if (i2 == 0) {
                    zxaVar.t2(false);
                    r15Var = zxaVar.W1;
                    if (r15Var == null) {
                        return;
                    }
                } else if (i2 == 2) {
                    zxaVar.t2(true);
                    r15Var = zxaVar.X1;
                    if (r15Var == null) {
                        return;
                    }
                } else {
                    return;
                }
                nwa nwaVar = r15Var.S1;
                FrameLayout frameLayout = (FrameLayout) view;
                frameLayout.removeAllViews();
                pm.F2(nwaVar);
                frameLayout.addView(nwaVar);
                return;
            case 9:
                return;
            case 10:
                i6f i6fVar = (i6f) obj;
                i6fVar.L(view, i, i6fVar.h0, true);
                return;
            case 11:
                hrf hrfVar = (hrf) obj;
                SparseArray sparseArray = hrfVar.a;
                frf frfVar = (frf) sparseArray.get(i);
                if (frfVar != null) {
                    eVar = frfVar.a;
                } else {
                    e f0 = hrfVar.f0(i);
                    frf frfVar2 = new frf(f0);
                    sparseArray.put(i, frfVar2);
                    eVar = f0;
                    frfVar = frfVar2;
                }
                if (!frfVar.b) {
                    eVar.onFragmentCreate();
                    frfVar.b = true;
                }
                eVar.setParentLayout(hrfVar.getParentLayout());
                eVar.setSimpleMenuOverlayHost(hrfVar);
                if (eVar.getFragmentView() == null) {
                    eVar.performCreateView((Context) this.b);
                    eVar.setTitleOverlayText(hrfVar.n, hrfVar.r, hrfVar.s);
                }
                FrameLayout frameLayout2 = (FrameLayout) view;
                frameLayout2.removeAllViews();
                View fragmentView = eVar.getFragmentView();
                pm.F2(fragmentView);
                if (!eVar.hasOwnBackground() && fragmentView.getBackground() == null) {
                    bwe.h(ave.X5, null, fragmentView);
                }
                frameLayout2.addView(fragmentView, g2i.c(-1.0f, -1));
                if (eVar.getActionBar() != null && eVar.getActionBar().O) {
                    pm.F2(eVar.getActionBar());
                    frameLayout2.addView(eVar.getActionBar());
                }
                WeakHashMap weakHashMap2 = fqf.a;
                vpf.c(frameLayout2);
                hrfVar.checkSystemBarColors();
                hrfVar.e0();
                return;
            default:
                wzf.r1((pgf) view, false);
                return;
        }
    }

    @Override
    public final View d(int i) {
        nwa nwaVar;
        hj4 hj4Var;
        int i2;
        int i3;
        int i4;
        wue wueVar;
        int i5;
        j35 j35Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    return ((rp0) obj2).b;
                }
                return ((q6a) obj).b;
            case 1:
                return new qs0((rja) obj, (Context) obj2);
            case 2:
                Context context = (Context) obj2;
                wu1 wu1Var = (wu1) obj;
                if (i == 0) {
                    return new ku1(wu1Var, context);
                }
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 7);
                bundle.putInt("searchType", i);
                bundle.putString("searchHashtag", wu1Var.N3);
                ur1 ur1Var = new ur1(context, wu1Var.getParentLayout(), bundle, (byte) 0);
                ur1Var.h = false;
                hh1 hh1Var = ur1Var.a;
                hh1Var.R.a = wu1Var.R;
                hh1Var.La = wu1Var.Na;
                hh1Var.Ma = wu1Var;
                hh1Var.w9 = new tq9(this, (byte) 18);
                return ur1Var;
            case 3:
                return new s87((y87) obj, (Context) obj2, i);
            case 4:
                rq7 rq7Var = (rq7) obj;
                nq7 nq7Var = rq7Var.b[i];
                Context context2 = (Context) obj2;
                nq7Var.h = rq7Var.I0(context2, i);
                nq7Var.i = null;
                gq7 gq7Var = new gq7(this, (Context) obj2, nq7Var.h, rq7.f0(rq7Var), new uh7(this, i, (byte) 2), i);
                nq7Var.j = gq7Var;
                en0 en0Var = rq7Var.getBaseSimpleGlass().c;
                hn0 s = u3h.s(rq7.i0(rq7Var));
                View view = gq7Var.d;
                view.setElevation(0.0f);
                cn0 c = en0Var.c(view, null, false);
                c.q(s);
                c.s(pm.M(20.0f));
                view.setBackground(c);
                view.setClipToOutline(false);
                gq7Var.setClipChildren(false);
                gq7Var.setClipToPadding(false);
                rq7Var.J0(context2, i);
                nq7Var.j.addView(nq7Var.k, g2i.e(-2, 60, 49));
                rq7Var.k2(i);
                return nq7Var.j;
            case 5:
                FrameLayout frameLayout = new FrameLayout((Activity) obj2);
                frameLayout.setOnClickListener(new ln6(this, (byte) 29));
                return frameLayout;
            case 6:
                return new ag9((bg9) obj, (Context) obj2);
            case 7:
                sk3 sk3Var = (sk3) obj;
                jl3 jl3Var = sk3Var.P0;
                if (i == 1) {
                    return sk3Var.d0;
                }
                if (i == 3) {
                    return sk3Var.l0;
                }
                if (i == 4) {
                    return sk3Var.q0;
                }
                if (i == 5) {
                    return sk3Var.x0;
                }
                if (i == 2) {
                    b0a b0aVar = new b0a(sk3Var.N0, jl3Var);
                    sk3Var.M0 = b0aVar;
                    b0aVar.b(sk3Var.Z0, sk3Var.a1, false);
                    sk3Var.M0.b.setClipToPadding(false);
                    sk3Var.M0.b.l(new j1a(this, (byte) 0));
                    sk3Var.M0.b.J0(new jj9(sk3Var, (byte) 23));
                    sk3Var.M0.setUiCallback(sk3Var);
                    return sk3Var.M0;
                } else if (i == 6) {
                    return sk3Var.v0;
                } else {
                    hj4 hj4Var2 = new hj4(jl3Var);
                    hj4Var2.setChatPreviewDelegate(sk3Var.V0);
                    hj4Var2.setUiCallback(sk3Var);
                    hj4Var2.j(sk3Var.Z0, sk3Var.a1, false);
                    en0 en0Var2 = sk3Var.c1;
                    if (en0Var2 != null) {
                        hj4Var2.setBlurredBackgroundDrawableFactory(en0Var2);
                    }
                    pv pvVar = hj4Var2.b;
                    pvVar.setClipToPadding(false);
                    pvVar.l(new j1a(this, (byte) 1));
                    pvVar.J0(new jj9(sk3Var, (byte) 23));
                    return hj4Var2;
                }
            case 8:
                zxa zxaVar = (zxa) obj;
                if (i == 0) {
                    zxaVar.t2(false);
                    r15 r15Var = zxaVar.W1;
                    if (r15Var == null) {
                        return null;
                    }
                    nwaVar = r15Var.S1;
                } else if (i == 1) {
                    nwaVar = zxaVar.S1;
                } else if (i != 2) {
                    return null;
                } else {
                    zxaVar.t2(true);
                    r15 r15Var2 = zxaVar.X1;
                    if (r15Var2 == null) {
                        return null;
                    }
                    nwaVar = r15Var2.S1;
                }
                pm.F2(nwaVar);
                FrameLayout frameLayout2 = new FrameLayout((Context) obj2);
                frameLayout2.addView(nwaVar, g2i.e(-1, -1, 119));
                return frameLayout2;
            case 9:
                FrameLayout frameLayout3 = new FrameLayout((Activity) obj2);
                frameLayout3.setOnClickListener(new nea(this, (byte) 28));
                return frameLayout3;
            case 10:
                i6f i6fVar = (i6f) obj;
                l6f l6fVar = i6fVar.z0;
                if (i == 1) {
                    return i6fVar.c0;
                }
                if (i == 2) {
                    i2 = ((e) l6fVar).currentAccount;
                    b0a b0aVar2 = new b0a(i2, l6fVar);
                    b0aVar2.setUiCallback(i6fVar);
                    hj4Var = b0aVar2;
                } else {
                    hj4 hj4Var3 = new hj4(l6fVar);
                    hj4Var3.setChatPreviewDelegate(i6fVar.x0);
                    hj4Var3.setUiCallback(i6fVar);
                    hj4Var = hj4Var3;
                }
                return hj4Var;
            case 11:
                return new yi8((Context) obj2, (byte) 29);
            default:
                wzf wzfVar = (wzf) obj;
                pgf[] pgfVarArr = wzfVar.C0;
                pgf pgfVar = pgfVarArr[i];
                if (pgfVar == null) {
                    Context context3 = (Context) obj2;
                    i3 = ((e) wzfVar).currentAccount;
                    i4 = ((e) wzfVar).classGuid;
                    c0 c0Var = new c0(this, i, (byte) 2);
                    iyf iyfVar = new iyf(wzfVar);
                    iyf iyfVar2 = new iyf(wzfVar);
                    wueVar = ((e) wzfVar).resourceProvider;
                    if (i == 1) {
                        i5 = 3;
                    } else {
                        i5 = -1;
                    }
                    l44 l44Var = new l44(context3, i3, i4, false, c0Var, iyfVar, iyfVar2, wueVar, i5, 1);
                    pgfVarArr[i] = l44Var;
                    wzfVar.s1(i);
                    j35Var = ((e) wzfVar).glassEngine;
                    j35Var.b(l44Var);
                    l44Var.setFocusableInTouchMode(false);
                    l44Var.setClipChildren(false);
                    l44Var.setClipToPadding(false);
                    if (i == 0) {
                        l44Var.z1();
                    } else {
                        l44Var.setSelectorType(9);
                        l44Var.setSelectorDrawableColor(0);
                    }
                    l44Var.j3.r = false;
                    l44Var.l(new scf(this, i));
                    pgfVarArr[i] = l44Var;
                    return l44Var;
                }
                return pgfVar;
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
                return ((rja) obj2).f.size() + 1;
            case 2:
                return 3;
            case 3:
                return ((y87) obj2).e.a.size();
            case 4:
            case 5:
                return 2;
            case 6:
                return 5;
            case 7:
                return ((ArrayList) obj).size();
            case 8:
                zxa zxaVar = (zxa) obj2;
                return (zxaVar.C1(true) ? 1 : 0) + (zxaVar.C1(false) ? 1 : 0) + 1;
            case 9:
                return 2;
            case 10:
                return ((ArrayList) obj).size();
            case 11:
                return 4;
            default:
                if (!((wzf) obj2).o0) {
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
                return ((f8b) ((rja) this.c).f.get(i - 1)).E.hashCode();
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
                    return rf6.M0(2131746241, null);
                }
                return paf.I0(((f8b) ((rja) this.c).f.get(i - 1)).E);
            case 2:
                if (i != 1) {
                    if (i != 2) {
                        return rf6.M0(2131745238, null);
                    }
                    return rf6.M0(2131745241, null);
                }
                return rf6.M0(2131745267, null);
            case 7:
                ArrayList arrayList = (ArrayList) obj;
                if (((k1a) arrayList.get(i)).a == 0) {
                    return rf6.M0(2131745352, null);
                }
                if (((k1a) arrayList.get(i)).a == 1) {
                    return rf6.M0(2131752182, null);
                }
                if (((k1a) arrayList.get(i)).a == 4) {
                    return rf6.M0(2131754131, null);
                }
                if (((k1a) arrayList.get(i)).a == 6) {
                    return rf6.M0(2131745262, null);
                }
                if (((k1a) arrayList.get(i)).a == 2) {
                    return rf6.M0(2131751266, null);
                }
                if (((k1a) arrayList.get(i)).a == 5) {
                    return rf6.M0(2131746115, null);
                }
                yj4 yj4Var = ak4.n3[((k1a) arrayList.get(i)).b];
                String str = yj4Var.c;
                if (str != null) {
                    return str;
                }
                return rf6.M0(yj4Var.b, null);
            case 10:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((h6f) arrayList2.get(i)).a == 0) {
                    return rf6.M0(2131745285, null);
                }
                if (((h6f) arrayList2.get(i)).a == 1) {
                    return rf6.M0(2131751266, null);
                }
                yj4 yj4Var2 = ak4.n3[((h6f) arrayList2.get(i)).b];
                String str2 = yj4Var2.c;
                if (str2 != null) {
                    return str2;
                }
                return rf6.M0(yj4Var2.b, null);
            case 12:
                if (i == 0) {
                    i2 = 2131742305;
                } else {
                    i2 = 2131742576;
                }
                return rf6.M0(i2, null);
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
                return ((v87) ((y87) obj).e.a.get(i)).a;
            case 4:
                return i;
            case 6:
                if (i == 0) {
                    return 0;
                }
                return 1;
            case 7:
                ArrayList arrayList = (ArrayList) obj2;
                if (((k1a) arrayList.get(i)).a == 0) {
                    return 1;
                }
                if (((k1a) arrayList.get(i)).a == 1) {
                    return 3;
                }
                if (((k1a) arrayList.get(i)).a == 4) {
                    return 4;
                }
                if (((k1a) arrayList.get(i)).a == 2) {
                    return 2;
                }
                if (((k1a) arrayList.get(i)).a == 5) {
                    return 5;
                }
                if (((k1a) arrayList.get(i)).a == 6) {
                    return 6;
                }
                return ((k1a) arrayList.get(i)).a + i;
            case 8:
                return (i - (((zxa) obj).C1(false) ? 1 : 0)) + 1;
            case 10:
                ArrayList arrayList2 = (ArrayList) obj2;
                if (((h6f) arrayList2.get(i)).a == 0) {
                    return 1;
                }
                if (((h6f) arrayList2.get(i)).a == 1) {
                    return 2;
                }
                return ((h6f) arrayList2.get(i)).a + i;
            case 12:
                return i;
        }
    }

    public final void l() {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.clear();
        arrayList.add(new k1a(0));
        sk3 sk3Var = (sk3) this.c;
        if (sk3Var.Y0 == 0) {
            if (sk3Var.w0) {
                arrayList.add(new k1a(5));
            }
            arrayList.add(new k1a(1));
            arrayList.add(new k1a(4));
            arrayList.add(new k1a(6));
            if (!sk3Var.U0) {
                k1a k1aVar = new k1a(3);
                k1aVar.b = (byte) 0;
                arrayList.add(k1aVar);
                ek3 ek3Var = sk3Var.f1.K3;
                if (ek3Var == null || !ek3Var.c()) {
                    arrayList.add(new k1a(2));
                }
                k1a k1aVar2 = new k1a(3);
                k1aVar2.b = (byte) 1;
                arrayList.add(k1aVar2);
                k1a k1aVar3 = new k1a(3);
                k1aVar3.b = (byte) 2;
                arrayList.add(k1aVar3);
                k1a k1aVar4 = new k1a(3);
                k1aVar4.b = (byte) 3;
                arrayList.add(k1aVar4);
                k1a k1aVar5 = new k1a(3);
                k1aVar5.b = (byte) 4;
                arrayList.add(k1aVar5);
            }
        }
    }

    public to0(rp0 rp0Var, q6a q6aVar) {
        this.a = (byte) 0;
        this.b = rp0Var;
        this.c = q6aVar;
    }

    private final void i(View view, int i, int i2) {
    }

    private final void j(View view, int i, int i2) {
    }

    private final void k(View view, int i, int i2) {
    }

    public to0(sk3 sk3Var) {
        this.a = (byte) 7;
        this.c = sk3Var;
        this.b = new ArrayList();
        l();
    }

    public to0(byte b, Context context, Object obj) {
        this.a = b;
        this.c = obj;
        this.b = context;
    }
}
