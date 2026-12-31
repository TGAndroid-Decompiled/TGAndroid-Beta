package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.util.Pair;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.FiltersSetupActivity;
public final class dg3 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public dg3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        xi3 xi3Var;
        TLMethod<?> tLMethod;
        op4 op4Var;
        sk3 sk3Var;
        boolean z;
        byte b = this.a;
        UndoView undoView = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((gg3) obj).Z0(true);
                return;
            case 1:
                final xg3 xg3Var = (xg3) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xg3Var.getContext());
                String M0 = rf6.M0(2131752021, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.M0(2131752019, null);
                alertDialog$Builder.g(rf6.M0(2131752532, null), new te() {
                    @Override
                    public final void q(bf bfVar2, int i) {
                        byte b2 = r2;
                        xg3 xg3Var2 = xg3Var;
                        switch (b2) {
                            case 0:
                                xg3Var2.dismiss();
                                return;
                            default:
                                xg3Var2.dismiss();
                                e17 e17Var = xg3Var2.T1;
                                ((h81) e17Var.c).m0(xg3Var2.S1, xg3Var2.V1, xg3Var2.a2);
                                return;
                        }
                    }
                });
                alertDialog$Builder.j(rf6.M0(2131752024, null), new te() {
                    @Override
                    public final void q(bf bfVar2, int i) {
                        byte b2 = r2;
                        xg3 xg3Var2 = xg3Var;
                        switch (b2) {
                            case 0:
                                xg3Var2.dismiss();
                                return;
                            default:
                                xg3Var2.dismiss();
                                e17 e17Var = xg3Var2.T1;
                                ((h81) e17Var.c).m0(xg3Var2.S1, xg3Var2.V1, xg3Var2.a2);
                                return;
                        }
                    }
                });
                bfVar.show();
                bfVar.i();
                return;
            case 2:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj)[0];
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                    return;
                }
                return;
            case 3:
                ul3 ul3Var = (ul3) obj;
                gg7.w1(ul3Var.J).s.clear();
                gg7.g1().edit().remove("installReferer").commit();
                ul3Var.f();
                return;
            case 4:
                d79 d79Var = ((gm3) obj).f;
                if (!d79Var.b()) {
                    d79Var.setProgress(0.0f);
                    d79Var.d();
                    return;
                }
                return;
            case 5:
                ((xm3) obj).run();
                return;
            case 6:
                ((fs3) obj).a();
                return;
            case 7:
                ((l04) obj).C0();
                return;
            case 8:
                Runnable runnable = ((x04) obj).U;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 9:
                l24 l24Var = (l24) obj;
                w34 w34Var = l24Var.J;
                ArrayList arrayList = w34Var.r1;
                if (arrayList != null && !arrayList.isEmpty() && ((szc) arrayList.get(0)).set != null) {
                    gg7.w1(w34Var.g1).e4.edit().putLong("emoji_featured_hidden", ((szc) arrayList.get(0)).set.id).commit();
                    l24 l24Var2 = w34Var.V;
                    if (l24Var2 != null) {
                        l24Var2.q(1, 3);
                    }
                    ry3 ry3Var = w34Var.M;
                    if (ry3Var != null) {
                        ry3Var.p(w34Var.getEmojipacks());
                    }
                    l24Var.H();
                    return;
                }
                return;
            case 10:
                xa4 xa4Var = (xa4) view.getParent();
                szc stickerSet = xa4Var.getStickerSet();
                w34 w34Var2 = ((s34) obj).U;
                LongSparseArray longSparseArray = w34Var2.C1;
                LongSparseArray longSparseArray2 = w34Var2.D1;
                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                    if (xa4Var.r) {
                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                        w34Var2.x1.z(xa4Var.getStickerSet());
                        return;
                    }
                    xa4Var.b(true, true);
                    longSparseArray.put(stickerSet.set.id, stickerSet);
                    w34Var2.x1.l(xa4Var.getStickerSet());
                    return;
                }
                return;
            case 11:
                ((ho2) obj).dismiss();
                return;
            case 12:
                ((yc0) obj).y0();
                return;
            case 13:
                ((ph4) obj).U0();
                return;
            case 14:
                ((ph4) ((ke) obj).b).dismiss();
                return;
            case 15:
                d79 d79Var2 = (d79) ((ke) obj).b;
                if (!d79Var2.b()) {
                    d79Var2.setProgress(0.0f);
                    d79Var2.d();
                    return;
                }
                return;
            case 16:
                final oh4 oh4Var = (oh4) obj;
                switch (oh4Var.I) {
                    case 0:
                        wx5 I = wx5.I(((ph4) ((i93) oh4Var.J).e).c, null, oh4Var);
                        I.b(2131232118, rf6.M0(2131751685, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                oh4 oh4Var2 = oh4Var;
                                switch (b2) {
                                    case 0:
                                        String str = oh4Var2.y;
                                        if (str != null && pm.g(str)) {
                                            new j41(((ph4) ((i93) oh4Var2.J).e).U1, null).k(false).j();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        oh4Var2.b();
                                        return;
                                    default:
                                        oh4Var2.a();
                                        return;
                                }
                            }
                        }, false);
                        I.b(2131232335, rf6.M0(2131750352, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                oh4 oh4Var2 = oh4Var;
                                switch (b2) {
                                    case 0:
                                        String str = oh4Var2.y;
                                        if (str != null && pm.g(str)) {
                                            new j41(((ph4) ((i93) oh4Var2.J).e).U1, null).k(false).j();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        oh4Var2.b();
                                        return;
                                    default:
                                        oh4Var2.a();
                                        return;
                                }
                            }
                        }, false);
                        I.b(2131232123, rf6.M0(2131751457, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                oh4 oh4Var2 = oh4Var;
                                switch (b2) {
                                    case 0:
                                        String str = oh4Var2.y;
                                        if (str != null && pm.g(str)) {
                                            new j41(((ph4) ((i93) oh4Var2.J).e).U1, null).k(false).j();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        oh4Var2.b();
                                        return;
                                    default:
                                        oh4Var2.a();
                                        return;
                                }
                            }
                        }, true);
                        if (rf6.a0) {
                            I.i = (byte) 3;
                        }
                        I.c0();
                        return;
                    default:
                        e eVar = oh4Var.a;
                        if (eVar instanceof yh4) {
                            pv pvVar = ((yh4) eVar).a;
                            wx5 K = wx5.K(eVar, oh4Var);
                            K.Z(pvVar.c1(oh4Var, false));
                            K.b(2131232335, rf6.M0(2131750352, null), new uh4(oh4Var, (byte) 0), false);
                            K.b(2131232123, rf6.M0(2131751457, null), new uh4(oh4Var, (byte) 1), true);
                            if (rf6.a0) {
                                K.i = (byte) 3;
                            }
                            K.c0();
                            return;
                        }
                        return;
                }
            case 17:
                qi4 qi4Var = (qi4) ((xp0) obj).e;
                if (qi4Var.E0 && (xi3Var = qi4Var.H0) != null) {
                    xi3Var.run();
                    return;
                }
                return;
            case 18:
                nj4 nj4Var = (nj4) obj;
                ge6 ge6Var = nj4Var.s;
                if ((!nj4Var.r || ge6Var.c()) && nj4Var.y != null) {
                    nj4Var.r = true;
                    ge6Var.b = -1L;
                    ge6Var.c = -1L;
                    nj4Var.n.invalidate();
                    ph4.W0(nj4Var.L, nj4Var.y, new lj4(nj4Var, (byte) 1));
                    return;
                }
                return;
            case 19:
                d79 d79Var3 = ((oj4) obj).a;
                if (!d79Var3.b()) {
                    d79Var3.setProgress(0.0f);
                    d79Var3.d();
                    return;
                }
                return;
            case 20:
                final rj4 rj4Var = (rj4) obj;
                nj4 nj4Var2 = (nj4) view.getParent();
                final mf7 currentFilter = nj4Var2.getCurrentFilter();
                FiltersSetupActivity filtersSetupActivity = rj4Var.e;
                wx5 K2 = wx5.K(filtersSetupActivity, nj4Var2);
                K2.b(2131232131, rf6.M0(2131750702, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        mf7 mf7Var = currentFilter;
                        rj4 rj4Var2 = rj4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = mf7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = rj4Var2.e;
                                if (z2) {
                                    Context context = rj4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new z76(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new yh4(mf7Var, null));
                                return;
                            default:
                                boolean c = mf7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = rj4Var2.e;
                                if (c) {
                                    vp4.X0(filtersSetupActivity3, mf7Var.a, new ol3(rj4Var2, (byte) 8));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M02 = rf6.M0(2131750713, null);
                                bf bfVar2 = alertDialog$Builder2.a;
                                bfVar2.V = M02;
                                bfVar2.X = rf6.M0(2131750712, null);
                                alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                                alertDialog$Builder2.j(rf6.M0(2131751521, null), new sv3(rj4Var2, mf7Var, (byte) 5));
                                filtersSetupActivity3.showDialog(bfVar2);
                                TextView textView = (TextView) bfVar2.d(-1);
                                if (textView != null) {
                                    bwe.X(textView, ave.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                K2.b(2131232123, rf6.M0(2131750710, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        mf7 mf7Var = currentFilter;
                        rj4 rj4Var2 = rj4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = mf7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = rj4Var2.e;
                                if (z2) {
                                    Context context = rj4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new z76(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new yh4(mf7Var, null));
                                return;
                            default:
                                boolean c = mf7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = rj4Var2.e;
                                if (c) {
                                    vp4.X0(filtersSetupActivity3, mf7Var.a, new ol3(rj4Var2, (byte) 8));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M02 = rf6.M0(2131750713, null);
                                bf bfVar2 = alertDialog$Builder2.a;
                                bfVar2.V = M02;
                                bfVar2.X = rf6.M0(2131750712, null);
                                alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                                alertDialog$Builder2.j(rf6.M0(2131751521, null), new sv3(rj4Var2, mf7Var, (byte) 5));
                                filtersSetupActivity3.showDialog(bfVar2);
                                TextView textView = (TextView) bfVar2.d(-1);
                                if (textView != null) {
                                    bwe.X(textView, ave.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, true);
                if (rf6.a0) {
                    K2.i = (byte) 3;
                }
                K2.Z(filtersSetupActivity.a.c1(nj4Var2, false));
                K2.c0();
                return;
            case 21:
                vp4 vp4Var = (vp4) obj;
                thd thdVar = vp4Var.U1;
                phd phdVar = vp4Var.T1;
                ArrayList arrayList2 = vp4Var.c2;
                boolean z2 = vp4Var.V1;
                ArrayList arrayList3 = vp4Var.a2;
                int i = vp4Var.S1;
                e eVar2 = vp4Var.q1;
                rp4 rp4Var = vp4Var.f2;
                if (rp4Var == null || !rp4Var.r) {
                    if (arrayList3 == null) {
                        vp4Var.dismiss();
                        return;
                    } else if (arrayList3.isEmpty() && !z2) {
                        vp4Var.dismiss();
                        return;
                    } else if (arrayList2.isEmpty() && (phdVar instanceof qhd)) {
                        rp4 rp4Var2 = vp4Var.f2;
                        int i2 = -vp4Var.w2;
                        vp4Var.w2 = i2;
                        pm.F3(i2, rp4Var2, null);
                        dy0.APP_ERROR.a();
                        return;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                            long n = nth.n((bnc) arrayList3.get(i3));
                            if (arrayList2.contains(Long.valueOf(n))) {
                                arrayList4.add(eVar2.getMessagesController().n1(n));
                            }
                        }
                        if (z2) {
                            ?? tLMethod2 = new TLMethod();
                            tLMethod2.peers = new ArrayList<>();
                            ?? tLObject = new TLObject();
                            tLMethod2.chatlist = tLObject;
                            tLObject.filter_id = i;
                            tLMethod2.peers.addAll(arrayList4);
                            tLMethod = tLMethod2;
                        } else if (thdVar != null) {
                            if (arrayList4.isEmpty()) {
                                ?? tLMethod3 = new TLMethod();
                                ?? tLObject2 = new TLObject();
                                tLMethod3.chatlist = tLObject2;
                                tLObject2.filter_id = i;
                                eVar2.getConnectionsManager().sendRequest(tLMethod3, null);
                                eVar2.getMessagesController().m2(i);
                                vp4Var.dismiss();
                                return;
                            }
                            ?? tLMethod4 = new TLMethod();
                            tLMethod4.peers = new ArrayList<>();
                            ?? tLObject3 = new TLObject();
                            tLMethod4.chatlist = tLObject3;
                            tLObject3.filter_id = i;
                            tLMethod4.peers.addAll(arrayList4);
                            tLMethod = tLMethod4;
                        } else if ((phdVar instanceof rhd) && arrayList4.isEmpty()) {
                            vp4Var.dismiss();
                            return;
                        } else {
                            ?? tLMethod5 = new TLMethod();
                            tLMethod5.peers = new ArrayList<>();
                            tLMethod5.slug = vp4Var.R1;
                            tLMethod5.peers.addAll(arrayList4);
                            tLMethod = tLMethod5;
                        }
                        fo5 parentLayout = eVar2.getParentLayout();
                        if (z2) {
                            if (parentLayout != null) {
                                e lastFragment = parentLayout.getLastFragment();
                                if (lastFragment instanceof wu1) {
                                    wu1 wu1Var = (wu1) lastFragment;
                                    wu1Var.o6();
                                    undoView = wu1Var.R3;
                                } else if (lastFragment instanceof jl3) {
                                    undoView = ((jl3) lastFragment).D3();
                                } else if (lastFragment instanceof FiltersSetupActivity) {
                                    undoView = ((FiltersSetupActivity) lastFragment).k0();
                                } else if (lastFragment instanceof yh4) {
                                    List fragmentStack = parentLayout.getFragmentStack();
                                    if (fragmentStack.size() >= 2 && (vp1.n(2, fragmentStack) instanceof FiltersSetupActivity)) {
                                        lastFragment.finishFragment();
                                        undoView = ((FiltersSetupActivity) vp1.n(2, fragmentStack)).k0();
                                    }
                                }
                                UndoView undoView2 = undoView;
                                if (undoView2 == null) {
                                    vp4Var.f2.a(true);
                                    vp4Var.t2 = eVar2.getConnectionsManager().sendRequest(tLMethod, new wo0(vp4Var, lastFragment, arrayList4, (byte) 26));
                                    return;
                                }
                                ArrayList arrayList5 = new ArrayList();
                                for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                                    arrayList5.add(Long.valueOf(nth.m((h4c) arrayList4.get(i4))));
                                }
                                gg7 messagesController = eVar2.getMessagesController();
                                ArrayList arrayList6 = messagesController.N0;
                                messagesController.M0 = new ArrayList(messagesController.L0);
                                int i5 = 0;
                                while (i5 < messagesController.M0.size()) {
                                    if (((mf7) messagesController.M0.get(i5)).a == i) {
                                        messagesController.M0.remove(i5);
                                        i5--;
                                    }
                                    i5++;
                                }
                                arrayList6.clear();
                                arrayList6.addAll(arrayList5);
                                boolean isEmpty = arrayList6.isEmpty();
                                boolean z3 = !isEmpty;
                                messagesController.getNotificationCenter().k(186, new Object[0]);
                                if (!isEmpty) {
                                    messagesController.getNotificationCenter().k(3, new Object[0]);
                                }
                                Pair pair = new Pair(new f84(messagesController, i, z3, (byte) 2), new yhf(messagesController, z3, (byte) 29));
                                undoView2.k(0L, 88, vp4Var.W1, Integer.valueOf(arrayList4.size()), new ih4(vp4Var, tLMethod, pair, (byte) 6), (Runnable) pair.second);
                                vp4Var.u2 = true;
                                vp4Var.dismiss();
                                eVar2.getMessagesController().m2(i);
                                return;
                            }
                            return;
                        } else if (parentLayout != null) {
                            mw1 mw1Var = new mw1(vp4Var, arrayList4, (byte) 24);
                            if (thdVar != null) {
                                op4Var = new op4(mw1Var, parentLayout);
                            } else {
                                op4Var = new op4(parentLayout, mw1Var);
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < arrayList4.size()) {
                                    if (!vp4Var.b2.contains(Long.valueOf(nth.m((h4c) arrayList4.get(i6))))) {
                                        boolean[] zArr = new boolean[1];
                                        eVar2.getMessagesController().r0(1, zArr);
                                        if (zArr[0]) {
                                            eVar2.getNotificationCenter().k(3, new Object[0]);
                                        }
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                            vp4Var.f2.a(true);
                            vp4Var.t2 = eVar2.getConnectionsManager().sendRequest(tLMethod, new sy3(vp4Var, op4Var, (byte) 6));
                            return;
                        } else {
                            return;
                        }
                    }
                }
                return;
            case 22:
                vs4 vs4Var = (vs4) obj;
                ArrayList arrayList7 = vs4Var.K;
                if (vs4Var.e()) {
                    us4 us4Var = vs4Var.M;
                    if (us4Var != null && (sk3Var = ((rk3) us4Var).a.G0) != null) {
                        sk3Var.Q(false);
                    }
                    for (int i7 = 0; i7 < arrayList7.size(); i7++) {
                        if (vs4Var.M != null && ((yj4) arrayList7.get(i7)).h) {
                            ((rk3) vs4Var.M).a((yj4) arrayList7.get(i7));
                        }
                    }
                    vs4Var.d();
                    return;
                }
                Runnable runnable2 = vs4Var.H;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                } else {
                    vs4Var.r.getText().clear();
                    return;
                }
            case 23:
                ((uu) obj).run();
                return;
            case 24:
                ((a52) obj).run();
                return;
            case 25:
                ((a52) obj).run();
                return;
            case 26:
                ((zy4) ((yy4) obj)).r.dismiss();
                return;
            case 27:
                nz4 nz4Var = (nz4) obj;
                sg5 sg5Var = (sg5) view;
                if (sg5Var.H) {
                    nz4Var.n1.remove(Long.valueOf(sg5Var.getUid()));
                    nz4Var.B0();
                    return;
                }
                sg5 sg5Var2 = nz4Var.G1;
                if (sg5Var2 != null) {
                    sg5Var2.a();
                }
                nz4Var.G1 = sg5Var;
                sg5Var.b();
                return;
            case 28:
                mz4 mz4Var = (mz4) obj;
                nz4 nz4Var2 = mz4Var.c;
                int i8 = (nz4Var2.w1 + 1) % 3;
                nz4Var2.w1 = i8;
                iz4 iz4Var = mz4Var.b;
                if (iz4Var != null) {
                    iz4Var.b(i8, true);
                }
                nz4Var2.z0();
                return;
            default:
                x05 x05Var = (x05) obj;
                TextView textView = x05Var.s1;
                wx5 I2 = wx5.I(x05Var.c, x05Var.K0, textView);
                int[] iArr = x05.F1;
                for (int i9 = 0; i9 < 6; i9++) {
                    int i10 = iArr[i9];
                    if (i10 == x05Var.A1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    I2.h(new w03(x05Var, i10, (byte) 11), rf6.G(i10 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                I2.Y(5);
                x05Var.w0(textView, I2, true);
                return;
        }
    }
}
