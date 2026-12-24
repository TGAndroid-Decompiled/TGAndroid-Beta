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
public final class aq0 extends r5d {
    public final byte a;
    public final Object b;
    public final Object c;

    public aq0(mkc mkcVar) {
        this.a = (byte) 9;
        this.c = mkcVar;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new kkc(0));
        kkc kkcVar = new kkc(2);
        kkcVar.b = (byte) 0;
        arrayList.add(kkcVar);
        kkc kkcVar2 = new kkc(2);
        kkcVar2.b = (byte) 1;
        arrayList.add(kkcVar2);
        kkc kkcVar3 = new kkc(2);
        kkcVar3.b = (byte) 2;
        arrayList.add(kkcVar3);
        kkc kkcVar4 = new kkc(2);
        kkcVar4.b = (byte) 3;
        arrayList.add(kkcVar4);
        kkc kkcVar5 = new kkc(2);
        kkcVar5.b = (byte) 4;
        arrayList.add(kkcVar5);
    }

    @Override
    public final void b(View view, int i, int i2) {
        gpb gpbVar;
        q85 q85Var;
        e eVar;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return;
            case 1:
                du0 du0Var = (du0) view;
                cza czaVar = (cza) obj;
                if (i == 0) {
                    gpbVar = czaVar.e;
                } else {
                    gpbVar = (gpb) czaVar.f.get(i - 1);
                }
                gpbVar.H(null);
                du0Var.setList(gpbVar);
                du0Var.setVisibleHeight(czaVar.w);
                return;
            case 2:
                if (view instanceof hy1) {
                    ((hy1) view).a.Fd(((yx1) obj).N3);
                }
                WeakHashMap weakHashMap = m4d.a;
                c4d.c(view);
                return;
            case 3:
                c18 c18Var = (c18) obj;
                y08[] y08VarArr = c18Var.b;
                y08VarArr[i].h.j3.O(false);
                y08 y08Var = y08VarArr[i];
                if (!y08Var.u) {
                    boolean z = y08Var.E;
                    if (!z) {
                        if ((i == 0 || i == 1) && !y08Var.D && !z && !c18Var.h) {
                            y08Var.D = true;
                            et7 messagesStorage = c18Var.getMessagesStorage();
                            messagesStorage.a.b(new xf5(messagesStorage, i, new l91(c18Var, y08Var, i, (byte) 3), (byte) 17));
                        }
                    } else {
                        c18Var.y1(i, false);
                    }
                }
                c18Var.j2(i, false);
                return;
            case 4:
                return;
            case 5:
                ((ft9) view).a(i2);
                return;
            case 6:
                np3 np3Var = (np3) obj;
                np3Var.P(view, i, np3Var.Q0, true);
                return;
            case 7:
                meb mebVar = (meb) obj;
                if (i2 == 0) {
                    mebVar.s2(false);
                    q85Var = mebVar.W1;
                    if (q85Var == null) {
                        return;
                    }
                } else if (i2 == 2) {
                    mebVar.s2(true);
                    q85Var = mebVar.X1;
                    if (q85Var == null) {
                        return;
                    }
                } else {
                    return;
                }
                xcb xcbVar = q85Var.S1;
                FrameLayout frameLayout = (FrameLayout) view;
                frameLayout.removeAllViews();
                cn.F2(xcbVar);
                frameLayout.addView(xcbVar);
                return;
            case 8:
                return;
            case 9:
                mkc mkcVar = (mkc) obj;
                mkcVar.M(view, i, mkcVar.h0, true);
                return;
            case 10:
                m5d m5dVar = (m5d) obj;
                SparseArray sparseArray = m5dVar.a;
                k5d k5dVar = (k5d) sparseArray.get(i);
                if (k5dVar != null) {
                    eVar = k5dVar.a;
                } else {
                    e h0 = m5dVar.h0(i);
                    k5d k5dVar2 = new k5d(h0);
                    sparseArray.put(i, k5dVar2);
                    eVar = h0;
                    k5dVar = k5dVar2;
                }
                if (!k5dVar.b) {
                    eVar.onFragmentCreate();
                    k5dVar.b = true;
                }
                eVar.setParentLayout(m5dVar.getParentLayout());
                eVar.setSimpleMenuOverlayHost(m5dVar);
                if (eVar.getFragmentView() == null) {
                    eVar.performCreateView((Context) this.b);
                    eVar.setTitleOverlayText(m5dVar.n, m5dVar.r, m5dVar.s);
                }
                FrameLayout frameLayout2 = (FrameLayout) view;
                frameLayout2.removeAllViews();
                View fragmentView = eVar.getFragmentView();
                cn.F2(fragmentView);
                if (!eVar.hasOwnBackground() && fragmentView.getBackground() == null) {
                    n9c.h(l8c.X5, null, fragmentView);
                }
                frameLayout2.addView(fragmentView, mgf.c(-1.0f, -1));
                if (eVar.getActionBar() != null && eVar.getActionBar().O) {
                    cn.F2(eVar.getActionBar());
                    frameLayout2.addView(eVar.getActionBar());
                }
                WeakHashMap weakHashMap2 = m4d.a;
                c4d.c(frameLayout2);
                m5dVar.checkSystemBarColors();
                m5dVar.g0();
                return;
            default:
                ied.o1((yuc) view, false);
                return;
        }
    }

    @Override
    public final View d(int i) {
        xcb xcbVar;
        xp4 xp4Var;
        int i2;
        int i3;
        int i4;
        h8c h8cVar;
        int i5;
        ka5 ka5Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (i == 0) {
                    return ((zq0) obj2).b;
                }
                return ((gla) obj).b;
            case 1:
                return new du0((cza) obj, (Context) obj2);
            case 2:
                Context context = (Context) obj2;
                yx1 yx1Var = (yx1) obj;
                if (i == 0) {
                    return new kx1(yx1Var, context);
                }
                Bundle bundle = new Bundle();
                bundle.putInt("chatMode", 7);
                bundle.putInt("searchType", i);
                bundle.putString("searchHashtag", yx1Var.N3);
                hu1 hu1Var = new hu1(context, yx1Var.getParentLayout(), bundle, (byte) 0);
                hu1Var.h = false;
                gy1 gy1Var = hu1Var.a;
                gy1Var.R.a = yx1Var.R;
                gy1Var.Ka = yx1Var.Ma;
                gy1Var.La = yx1Var;
                gy1Var.v9 = new n4a(this, (byte) 18);
                return hu1Var;
            case 3:
                c18 c18Var = (c18) obj;
                y08 y08Var = c18Var.b[i];
                Context context2 = (Context) obj2;
                y08Var.h = c18Var.I0(context2, i);
                y08Var.i = null;
                r08 r08Var = new r08(this, (Context) obj2, y08Var.h, c18.h0(c18Var), new ds7(this, i, (byte) 2), i);
                y08Var.j = r08Var;
                ko0 ko0Var = c18Var.getBaseSimpleGlass().c;
                no0 s = fie.s(c18.i0(c18Var));
                View view = r08Var.d;
                view.setElevation(0.0f);
                io0 c = ko0Var.c(view, null, false);
                c.q(s);
                c.s(cn.M(20.0f));
                view.setBackground(c);
                view.setClipToOutline(false);
                r08Var.setClipChildren(false);
                r08Var.setClipToPadding(false);
                c18Var.J0(context2, i);
                y08Var.j.addView(y08Var.k, mgf.e(-2, 60, 49));
                c18Var.k2(i);
                return y08Var.j;
            case 4:
                FrameLayout frameLayout = new FrameLayout((Activity) obj2);
                frameLayout.setOnClickListener(new jx6(this, (byte) 28));
                return frameLayout;
            case 5:
                return new ft9((gt9) obj, (Context) obj2);
            case 6:
                np3 np3Var = (np3) obj;
                gq3 gq3Var = np3Var.P0;
                if (i == 1) {
                    return np3Var.d0;
                }
                if (i == 3) {
                    return np3Var.l0;
                }
                if (i == 4) {
                    return np3Var.q0;
                }
                if (i == 5) {
                    return np3Var.x0;
                }
                if (i == 2) {
                    gea geaVar = new gea(np3Var.N0, gq3Var);
                    np3Var.M0 = geaVar;
                    geaVar.b(np3Var.Z0, np3Var.a1, false);
                    np3Var.M0.b.setClipToPadding(false);
                    np3Var.M0.b.l(new qfa(this, (byte) 0));
                    np3Var.M0.b.J0(new hy9(np3Var, (byte) 21));
                    np3Var.M0.setUiCallback(np3Var);
                    return np3Var.M0;
                } else if (i == 6) {
                    return np3Var.v0;
                } else {
                    xp4 xp4Var2 = new xp4(gq3Var);
                    xp4Var2.setChatPreviewDelegate(np3Var.V0);
                    xp4Var2.setUiCallback(np3Var);
                    xp4Var2.j(np3Var.Z0, np3Var.a1, false);
                    ko0 ko0Var2 = np3Var.c1;
                    if (ko0Var2 != null) {
                        xp4Var2.setBlurredBackgroundDrawableFactory(ko0Var2);
                    }
                    ew ewVar = xp4Var2.b;
                    ewVar.setClipToPadding(false);
                    ewVar.l(new qfa(this, (byte) 1));
                    ewVar.J0(new hy9(np3Var, (byte) 21));
                    return xp4Var2;
                }
            case 7:
                meb mebVar = (meb) obj;
                if (i == 0) {
                    mebVar.s2(false);
                    q85 q85Var = mebVar.W1;
                    if (q85Var == null) {
                        return null;
                    }
                    xcbVar = q85Var.S1;
                } else if (i == 1) {
                    xcbVar = mebVar.S1;
                } else if (i != 2) {
                    return null;
                } else {
                    mebVar.s2(true);
                    q85 q85Var2 = mebVar.X1;
                    if (q85Var2 == null) {
                        return null;
                    }
                    xcbVar = q85Var2.S1;
                }
                cn.F2(xcbVar);
                FrameLayout frameLayout2 = new FrameLayout((Context) obj2);
                frameLayout2.addView(xcbVar, mgf.e(-1, -1, 119));
                return frameLayout2;
            case 8:
                FrameLayout frameLayout3 = new FrameLayout((Activity) obj2);
                frameLayout3.setOnClickListener(new rxa(this, (byte) 26));
                return frameLayout3;
            case 9:
                mkc mkcVar = (mkc) obj;
                qkc qkcVar = mkcVar.z0;
                if (i == 1) {
                    return mkcVar.c0;
                }
                if (i == 2) {
                    i2 = ((e) qkcVar).currentAccount;
                    gea geaVar2 = new gea(i2, qkcVar);
                    geaVar2.setUiCallback(mkcVar);
                    xp4Var = geaVar2;
                } else {
                    xp4 xp4Var3 = new xp4(qkcVar);
                    xp4Var3.setChatPreviewDelegate(mkcVar.x0);
                    xp4Var3.setUiCallback(mkcVar);
                    xp4Var = xp4Var3;
                }
                return xp4Var;
            case 10:
                return new p89((Context) obj2, (byte) 22);
            default:
                ied iedVar = (ied) obj;
                yuc[] yucVarArr = iedVar.C0;
                yuc yucVar = yucVarArr[i];
                if (yucVar == null) {
                    Context context3 = (Context) obj2;
                    i3 = ((e) iedVar).currentAccount;
                    i4 = ((e) iedVar).classGuid;
                    c0 c0Var = new c0(this, i, (byte) 2);
                    qcd qcdVar = new qcd(iedVar);
                    qcd qcdVar2 = new qcd(iedVar);
                    h8cVar = ((e) iedVar).resourceProvider;
                    if (i == 1) {
                        i5 = 3;
                    } else {
                        i5 = -1;
                    }
                    ea4 ea4Var = new ea4(context3, i3, i4, false, c0Var, qcdVar, qcdVar2, h8cVar, i5, 1);
                    yucVarArr[i] = ea4Var;
                    iedVar.p1(i);
                    ka5Var = ((e) iedVar).glassEngine;
                    ka5Var.b(ea4Var);
                    ea4Var.setFocusableInTouchMode(false);
                    ea4Var.setClipChildren(false);
                    ea4Var.setClipToPadding(false);
                    if (i == 0) {
                        ea4Var.z1();
                    } else {
                        ea4Var.setSelectorType(9);
                        ea4Var.setSelectorDrawableColor(0);
                    }
                    ea4Var.j3.r = false;
                    ea4Var.l(new sqc(this, i));
                    yucVarArr[i] = ea4Var;
                    return ea4Var;
                }
                return yucVar;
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
                return ((cza) obj2).f.size() + 1;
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
                meb mebVar = (meb) obj2;
                return (mebVar.B1(true) ? 1 : 0) + (mebVar.B1(false) ? 1 : 0) + 1;
            case 8:
                return 2;
            case 9:
                return ((ArrayList) obj).size();
            case 10:
                return 4;
            default:
                if (!((ied) obj2).o0) {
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
                return ((gpb) ((cza) this.c).f.get(i - 1)).E.hashCode();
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
                    return xo6.M0(2131746271, null);
                }
                return voc.H0(((gpb) ((cza) this.c).f.get(i - 1)).E);
            case 2:
                if (i != 1) {
                    if (i != 2) {
                        return xo6.M0(2131745268, null);
                    }
                    return xo6.M0(2131745271, null);
                }
                return xo6.M0(2131745297, null);
            case 6:
                ArrayList arrayList = (ArrayList) obj;
                if (((rfa) arrayList.get(i)).a == 0) {
                    return xo6.M0(2131745382, null);
                }
                if (((rfa) arrayList.get(i)).a == 1) {
                    return xo6.M0(2131752182, null);
                }
                if (((rfa) arrayList.get(i)).a == 4) {
                    return xo6.M0(2131754131, null);
                }
                if (((rfa) arrayList.get(i)).a == 6) {
                    return xo6.M0(2131745292, null);
                }
                if (((rfa) arrayList.get(i)).a == 2) {
                    return xo6.M0(2131751266, null);
                }
                if (((rfa) arrayList.get(i)).a == 5) {
                    return xo6.M0(2131746145, null);
                }
                nq4 nq4Var = pq4.n3[((rfa) arrayList.get(i)).b];
                String str = nq4Var.c;
                if (str != null) {
                    return str;
                }
                return xo6.M0(nq4Var.b, null);
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((kkc) arrayList2.get(i)).a == 0) {
                    return xo6.M0(2131745315, null);
                }
                if (((kkc) arrayList2.get(i)).a == 1) {
                    return xo6.M0(2131751266, null);
                }
                nq4 nq4Var2 = pq4.n3[((kkc) arrayList2.get(i)).b];
                String str2 = nq4Var2.c;
                if (str2 != null) {
                    return str2;
                }
                return xo6.M0(nq4Var2.b, null);
            case 11:
                if (i == 0) {
                    i2 = 2131742339;
                } else {
                    i2 = 2131742610;
                }
                return xo6.M0(i2, null);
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
                if (((rfa) arrayList.get(i)).a == 0) {
                    return 1;
                }
                if (((rfa) arrayList.get(i)).a == 1) {
                    return 3;
                }
                if (((rfa) arrayList.get(i)).a == 4) {
                    return 4;
                }
                if (((rfa) arrayList.get(i)).a == 2) {
                    return 2;
                }
                if (((rfa) arrayList.get(i)).a == 5) {
                    return 5;
                }
                if (((rfa) arrayList.get(i)).a == 6) {
                    return 6;
                }
                return ((rfa) arrayList.get(i)).a + i;
            case 7:
                return (i - (((meb) this.c).B1(false) ? 1 : 0)) + 1;
            case 9:
                ArrayList arrayList2 = (ArrayList) obj;
                if (((kkc) arrayList2.get(i)).a == 0) {
                    return 1;
                }
                if (((kkc) arrayList2.get(i)).a == 1) {
                    return 2;
                }
                return ((kkc) arrayList2.get(i)).a + i;
            case 11:
                return i;
        }
    }

    public final void l() {
        ArrayList arrayList = (ArrayList) this.b;
        arrayList.clear();
        arrayList.add(new rfa(0));
        np3 np3Var = (np3) this.c;
        if (np3Var.Y0 == 0) {
            if (np3Var.w0) {
                arrayList.add(new rfa(5));
            }
            arrayList.add(new rfa(1));
            arrayList.add(new rfa(4));
            arrayList.add(new rfa(6));
            if (!np3Var.U0) {
                rfa rfaVar = new rfa(3);
                rfaVar.b = (byte) 0;
                arrayList.add(rfaVar);
                yo3 yo3Var = np3Var.f1.K3;
                if (yo3Var == null || !yo3Var.c()) {
                    arrayList.add(new rfa(2));
                }
                rfa rfaVar2 = new rfa(3);
                rfaVar2.b = (byte) 1;
                arrayList.add(rfaVar2);
                rfa rfaVar3 = new rfa(3);
                rfaVar3.b = (byte) 2;
                arrayList.add(rfaVar3);
                rfa rfaVar4 = new rfa(3);
                rfaVar4.b = (byte) 3;
                arrayList.add(rfaVar4);
                rfa rfaVar5 = new rfa(3);
                rfaVar5.b = (byte) 4;
                arrayList.add(rfaVar5);
            }
        }
    }

    private final void i(View view, int i, int i2) {
    }

    private final void j(View view, int i, int i2) {
    }

    private final void k(View view, int i, int i2) {
    }

    public aq0(zq0 zq0Var, gla glaVar) {
        this.a = (byte) 0;
        this.b = zq0Var;
        this.c = glaVar;
    }

    public aq0(np3 np3Var) {
        this.a = (byte) 6;
        this.c = np3Var;
        this.b = new ArrayList();
        l();
    }

    public aq0(byte b, Context context, Object obj) {
        this.a = b;
        this.c = obj;
        this.b = context;
    }
}
