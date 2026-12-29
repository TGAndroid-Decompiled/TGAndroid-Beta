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
public final class uh3 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public uh3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        ok3 ok3Var;
        TLMethod<?> tLMethod;
        cs4 cs4Var;
        im3 im3Var;
        boolean z;
        byte b = this.a;
        UndoView undoView = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((yh3) obj).Z0(true);
                return;
            case 1:
                final oi3 oi3Var = (oi3) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(oi3Var.getContext());
                String M0 = fj6.M0(2131752021, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = fj6.M0(2131752019, null);
                alertDialog$Builder.g(fj6.M0(2131752532, null), new re() {
                    @Override
                    public final void u(ze zeVar2, int i) {
                        byte b2 = r2;
                        oi3 oi3Var2 = oi3Var;
                        switch (b2) {
                            case 0:
                                oi3Var2.dismiss();
                                return;
                            default:
                                oi3Var2.dismiss();
                                c57 c57Var = oi3Var2.T1;
                                ((t81) c57Var.c).n0(oi3Var2.S1, oi3Var2.V1, oi3Var2.a2);
                                return;
                        }
                    }
                });
                alertDialog$Builder.j(fj6.M0(2131752024, null), new re() {
                    @Override
                    public final void u(ze zeVar2, int i) {
                        byte b2 = r2;
                        oi3 oi3Var2 = oi3Var;
                        switch (b2) {
                            case 0:
                                oi3Var2.dismiss();
                                return;
                            default:
                                oi3Var2.dismiss();
                                c57 c57Var = oi3Var2.T1;
                                ((t81) c57Var.c).n0(oi3Var2.S1, oi3Var2.V1, oi3Var2.a2);
                                return;
                        }
                    }
                });
                zeVar.show();
                zeVar.i();
                return;
            case 2:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj)[0];
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                    return;
                }
                return;
            case 3:
                ln3 ln3Var = (ln3) obj;
                mk7.w1(ln3Var.J).s.clear();
                mk7.g1().edit().remove("installReferer").commit();
                ln3Var.f();
                return;
            case 4:
                lc9 lc9Var = ((yn3) obj).f;
                if (!lc9Var.b()) {
                    lc9Var.setProgress(0.0f);
                    lc9Var.d();
                    return;
                }
                return;
            case 5:
                ((fd3) obj).run();
                return;
            case 6:
                ((vt3) obj).a();
                return;
            case 7:
                ((f24) obj).D0();
                return;
            case 8:
                Runnable runnable = ((r24) obj).U;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 9:
                g44 g44Var = (g44) obj;
                u54 u54Var = g44Var.J;
                ArrayList arrayList = u54Var.r1;
                if (arrayList != null && !arrayList.isEmpty() && ((juc) arrayList.get(0)).set != null) {
                    mk7.w1(u54Var.g1).e4.edit().putLong("emoji_featured_hidden", ((juc) arrayList.get(0)).set.id).commit();
                    g44 g44Var2 = u54Var.V;
                    if (g44Var2 != null) {
                        g44Var2.q(1, 3);
                    }
                    b44 b44Var = u54Var.M;
                    if (b44Var != null) {
                        b44Var.p(u54Var.getEmojipacks());
                    }
                    g44Var.H();
                    return;
                }
                return;
            case 10:
                yc4 yc4Var = (yc4) view.getParent();
                juc stickerSet = yc4Var.getStickerSet();
                u54 u54Var2 = ((p54) obj).U;
                LongSparseArray longSparseArray = u54Var2.C1;
                LongSparseArray longSparseArray2 = u54Var2.D1;
                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                    if (yc4Var.r) {
                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                        u54Var2.x1.z(yc4Var.getStickerSet());
                        return;
                    }
                    yc4Var.b(true, true);
                    longSparseArray.put(stickerSet.set.id, stickerSet);
                    u54Var2.x1.m(yc4Var.getStickerSet());
                    return;
                }
                return;
            case 11:
                ((vp2) obj).dismiss();
                return;
            case 12:
                ((dd0) obj).z0();
                return;
            case 13:
                ((wj4) obj).U0();
                return;
            case 14:
                ((wj4) ((ie) obj).b).dismiss();
                return;
            case 15:
                lc9 lc9Var2 = (lc9) ((ie) obj).b;
                if (!lc9Var2.b()) {
                    lc9Var2.setProgress(0.0f);
                    lc9Var2.d();
                    return;
                }
                return;
            case 16:
                ((ck4) obj).c();
                return;
            case 17:
                cl4 cl4Var = (cl4) ((fq0) obj).e;
                if (cl4Var.E0 && (ok3Var = cl4Var.H0) != null) {
                    ok3Var.run();
                    return;
                }
                return;
            case 18:
                am4 am4Var = (am4) obj;
                uh6 uh6Var = am4Var.s;
                if ((!am4Var.r || uh6Var.c()) && am4Var.y != null) {
                    am4Var.r = true;
                    uh6Var.b = -1L;
                    uh6Var.c = -1L;
                    am4Var.n.invalidate();
                    wj4.W0(am4Var.L, am4Var.y, new al4(am4Var, (byte) 4));
                    return;
                }
                return;
            case 19:
                lc9 lc9Var3 = ((bm4) obj).a;
                if (!lc9Var3.b()) {
                    lc9Var3.setProgress(0.0f);
                    lc9Var3.d();
                    return;
                }
                return;
            case 20:
                final em4 em4Var = (em4) obj;
                am4 am4Var2 = (am4) view.getParent();
                final sj7 currentFilter = am4Var2.getCurrentFilter();
                FiltersSetupActivity filtersSetupActivity = em4Var.e;
                h16 K = h16.K(filtersSetupActivity, am4Var2);
                K.b(2131232131, fj6.M0(2131750702, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        sj7 sj7Var = currentFilter;
                        em4 em4Var2 = em4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = sj7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = em4Var2.e;
                                if (z2) {
                                    Context context = em4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new kb6(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new ik4(sj7Var, null));
                                return;
                            default:
                                boolean c = sj7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = em4Var2.e;
                                if (c) {
                                    js4.X0(filtersSetupActivity3, sj7Var.a, new fn3(em4Var2, (byte) 8));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M02 = fj6.M0(2131750713, null);
                                ze zeVar2 = alertDialog$Builder2.a;
                                zeVar2.V = M02;
                                zeVar2.X = fj6.M0(2131750712, null);
                                alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                                alertDialog$Builder2.j(fj6.M0(2131751521, null), new jx3(em4Var2, sj7Var, (byte) 5));
                                filtersSetupActivity3.showDialog(zeVar2);
                                TextView textView = (TextView) zeVar2.d(-1);
                                if (textView != null) {
                                    ane.X(textView, yle.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                K.b(2131232123, fj6.M0(2131750710, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        sj7 sj7Var = currentFilter;
                        em4 em4Var2 = em4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = sj7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = em4Var2.e;
                                if (z2) {
                                    Context context = em4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new kb6(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new ik4(sj7Var, null));
                                return;
                            default:
                                boolean c = sj7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = em4Var2.e;
                                if (c) {
                                    js4.X0(filtersSetupActivity3, sj7Var.a, new fn3(em4Var2, (byte) 8));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M02 = fj6.M0(2131750713, null);
                                ze zeVar2 = alertDialog$Builder2.a;
                                zeVar2.V = M02;
                                zeVar2.X = fj6.M0(2131750712, null);
                                alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                                alertDialog$Builder2.j(fj6.M0(2131751521, null), new jx3(em4Var2, sj7Var, (byte) 5));
                                filtersSetupActivity3.showDialog(zeVar2);
                                TextView textView = (TextView) zeVar2.d(-1);
                                if (textView != null) {
                                    ane.X(textView, yle.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, true);
                if (fj6.a0) {
                    K.i = (byte) 3;
                }
                K.Z(filtersSetupActivity.a.c1(am4Var2, false));
                K.c0();
                return;
            case 21:
                js4 js4Var = (js4) obj;
                q9d q9dVar = js4Var.U1;
                n9d n9dVar = js4Var.T1;
                ArrayList arrayList2 = js4Var.c2;
                boolean z2 = js4Var.V1;
                ArrayList arrayList3 = js4Var.a2;
                int i = js4Var.S1;
                e eVar = js4Var.q1;
                fs4 fs4Var = js4Var.f2;
                if (fs4Var == null || !fs4Var.r) {
                    if (arrayList3 == null) {
                        js4Var.dismiss();
                        return;
                    } else if (arrayList3.isEmpty() && !z2) {
                        js4Var.dismiss();
                        return;
                    } else if (arrayList2.isEmpty() && (n9dVar instanceof o9d)) {
                        fs4 fs4Var2 = js4Var.f2;
                        int i2 = -js4Var.w2;
                        js4Var.w2 = i2;
                        nm.F3(i2, fs4Var2, null);
                        oy0.APP_ERROR.a();
                        return;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                            long n = gj3.n((ukc) arrayList3.get(i3));
                            if (arrayList2.contains(Long.valueOf(n))) {
                                arrayList4.add(eVar.getMessagesController().n1(n));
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
                        } else if (q9dVar != null) {
                            if (arrayList4.isEmpty()) {
                                ?? tLMethod3 = new TLMethod();
                                ?? tLObject2 = new TLObject();
                                tLMethod3.chatlist = tLObject2;
                                tLObject2.filter_id = i;
                                eVar.getConnectionsManager().sendRequest(tLMethod3, null);
                                eVar.getMessagesController().m2(i);
                                js4Var.dismiss();
                                return;
                            }
                            ?? tLMethod4 = new TLMethod();
                            tLMethod4.peers = new ArrayList<>();
                            ?? tLObject3 = new TLObject();
                            tLMethod4.chatlist = tLObject3;
                            tLObject3.filter_id = i;
                            tLMethod4.peers.addAll(arrayList4);
                            tLMethod = tLMethod4;
                        } else if ((n9dVar instanceof p9d) && arrayList4.isEmpty()) {
                            js4Var.dismiss();
                            return;
                        } else {
                            ?? tLMethod5 = new TLMethod();
                            tLMethod5.peers = new ArrayList<>();
                            tLMethod5.slug = js4Var.R1;
                            tLMethod5.peers.addAll(arrayList4);
                            tLMethod = tLMethod5;
                        }
                        lr5 parentLayout = eVar.getParentLayout();
                        if (z2) {
                            if (parentLayout != null) {
                                e lastFragment = parentLayout.getLastFragment();
                                if (lastFragment instanceof yv1) {
                                    yv1 yv1Var = (yv1) lastFragment;
                                    yv1Var.o6();
                                    undoView = yv1Var.R3;
                                } else if (lastFragment instanceof an3) {
                                    undoView = ((an3) lastFragment).D3();
                                } else if (lastFragment instanceof FiltersSetupActivity) {
                                    undoView = ((FiltersSetupActivity) lastFragment).l0();
                                } else if (lastFragment instanceof ik4) {
                                    List fragmentStack = parentLayout.getFragmentStack();
                                    if (fragmentStack.size() >= 2 && (oq1.n(2, fragmentStack) instanceof FiltersSetupActivity)) {
                                        lastFragment.finishFragment();
                                        undoView = ((FiltersSetupActivity) oq1.n(2, fragmentStack)).l0();
                                    }
                                }
                                UndoView undoView2 = undoView;
                                if (undoView2 == null) {
                                    js4Var.f2.a(true);
                                    js4Var.t2 = eVar.getConnectionsManager().sendRequest(tLMethod, new dp0(js4Var, lastFragment, arrayList4, (byte) 26));
                                    return;
                                }
                                ArrayList arrayList5 = new ArrayList();
                                for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                                    arrayList5.add(Long.valueOf(gj3.m((g8c) arrayList4.get(i4))));
                                }
                                mk7 messagesController = eVar.getMessagesController();
                                ArrayList arrayList6 = messagesController.N0;
                                messagesController.M0 = new ArrayList(messagesController.L0);
                                int i5 = 0;
                                while (i5 < messagesController.M0.size()) {
                                    if (((sj7) messagesController.M0.get(i5)).a == i) {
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
                                Pair pair = new Pair(new ga4(messagesController, i, z3, (byte) 2), new s9f(messagesController, z3, (byte) 29));
                                undoView2.k(0L, 88, js4Var.W1, Integer.valueOf(arrayList4.size()), new oj4(js4Var, tLMethod, pair, (byte) 6), (Runnable) pair.second);
                                js4Var.u2 = true;
                                js4Var.dismiss();
                                eVar.getMessagesController().m2(i);
                                return;
                            }
                            return;
                        } else if (parentLayout != null) {
                            ox1 ox1Var = new ox1(js4Var, arrayList4, (byte) 24);
                            if (q9dVar != null) {
                                cs4Var = new cs4(ox1Var, parentLayout);
                            } else {
                                cs4Var = new cs4(parentLayout, ox1Var);
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < arrayList4.size()) {
                                    if (!js4Var.b2.contains(Long.valueOf(gj3.m((g8c) arrayList4.get(i6))))) {
                                        boolean[] zArr = new boolean[1];
                                        eVar.getMessagesController().r0(1, zArr);
                                        if (zArr[0]) {
                                            eVar.getNotificationCenter().k(3, new Object[0]);
                                        }
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                            js4Var.f2.a(true);
                            js4Var.t2 = eVar.getConnectionsManager().sendRequest(tLMethod, new j04(js4Var, cs4Var, (byte) 6));
                            return;
                        } else {
                            return;
                        }
                    }
                }
                return;
            case 22:
                jv4 jv4Var = (jv4) obj;
                ArrayList arrayList7 = jv4Var.K;
                if (jv4Var.e()) {
                    iv4 iv4Var = jv4Var.M;
                    if (iv4Var != null && (im3Var = ((hm3) iv4Var).a.G0) != null) {
                        im3Var.R(false);
                    }
                    for (int i7 = 0; i7 < arrayList7.size(); i7++) {
                        if (jv4Var.M != null && ((lm4) arrayList7.get(i7)).h) {
                            ((hm3) jv4Var.M).a((lm4) arrayList7.get(i7));
                        }
                    }
                    jv4Var.d();
                    return;
                }
                Runnable runnable2 = jv4Var.H;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                } else {
                    jv4Var.r.getText().clear();
                    return;
                }
            case 23:
                ((tu) obj).run();
                return;
            case 24:
                ((e62) obj).run();
                return;
            case 25:
                ((e62) obj).run();
                return;
            case 26:
                ((p15) ((o15) obj)).r.dismiss();
                return;
            case 27:
                c25 c25Var = (c25) obj;
                rj5 rj5Var = (rj5) view;
                if (rj5Var.H) {
                    c25Var.n1.remove(Long.valueOf(rj5Var.getUid()));
                    c25Var.C0();
                    return;
                }
                rj5 rj5Var2 = c25Var.G1;
                if (rj5Var2 != null) {
                    rj5Var2.a();
                }
                c25Var.G1 = rj5Var;
                rj5Var.b();
                return;
            case 28:
                b25 b25Var = (b25) obj;
                c25 c25Var2 = b25Var.c;
                int i8 = (c25Var2.w1 + 1) % 3;
                c25Var2.w1 = i8;
                x15 x15Var = b25Var.b;
                if (x15Var != null) {
                    x15Var.b(i8, true);
                }
                c25Var2.A0();
                return;
            default:
                o35 o35Var = (o35) obj;
                TextView textView = o35Var.s1;
                h16 I = h16.I(o35Var.c, o35Var.K0, textView);
                int[] iArr = o35.F1;
                for (int i9 = 0; i9 < 6; i9++) {
                    int i10 = iArr[i9];
                    if (i10 == o35Var.A1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    I.h(new l23(o35Var, i10, (byte) 11), fj6.G(i10 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                I.Y(5);
                o35Var.x0(textView, I, true);
                return;
        }
    }
}
