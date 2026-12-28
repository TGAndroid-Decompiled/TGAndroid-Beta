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
public final class th3 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public th3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        nk3 nk3Var;
        TLMethod<?> tLMethod;
        bs4 bs4Var;
        hm3 hm3Var;
        boolean z;
        byte b = this.a;
        UndoView undoView = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((xh3) obj).Z0(true);
                return;
            case 1:
                final ni3 ni3Var = (ni3) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ni3Var.getContext());
                String M0 = ki6.M0(2131752021, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = ki6.M0(2131752019, null);
                alertDialog$Builder.g(ki6.M0(2131752532, null), new re() {
                    @Override
                    public final void u(ze zeVar2, int i) {
                        byte b2 = r2;
                        ni3 ni3Var2 = ni3Var;
                        switch (b2) {
                            case 0:
                                ni3Var2.dismiss();
                                return;
                            default:
                                ni3Var2.dismiss();
                                v37 v37Var = ni3Var2.T1;
                                ((s81) v37Var.c).n0(ni3Var2.S1, ni3Var2.V1, ni3Var2.a2);
                                return;
                        }
                    }
                });
                alertDialog$Builder.j(ki6.M0(2131752024, null), new re() {
                    @Override
                    public final void u(ze zeVar2, int i) {
                        byte b2 = r2;
                        ni3 ni3Var2 = ni3Var;
                        switch (b2) {
                            case 0:
                                ni3Var2.dismiss();
                                return;
                            default:
                                ni3Var2.dismiss();
                                v37 v37Var = ni3Var2.T1;
                                ((s81) v37Var.c).n0(ni3Var2.S1, ni3Var2.V1, ni3Var2.a2);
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
                kn3 kn3Var = (kn3) obj;
                gj7.w1(kn3Var.J).s.clear();
                gj7.g1().edit().remove("installReferer").commit();
                kn3Var.f();
                return;
            case 4:
                sa9 sa9Var = ((xn3) obj).f;
                if (!sa9Var.b()) {
                    sa9Var.setProgress(0.0f);
                    sa9Var.d();
                    return;
                }
                return;
            case 5:
                ((ed3) obj).run();
                return;
            case 6:
                ((ut3) obj).a();
                return;
            case 7:
                ((e24) obj).D0();
                return;
            case 8:
                Runnable runnable = ((q24) obj).U;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 9:
                f44 f44Var = (f44) obj;
                t54 t54Var = f44Var.J;
                ArrayList arrayList = t54Var.r1;
                if (arrayList != null && !arrayList.isEmpty() && ((rrc) arrayList.get(0)).set != null) {
                    gj7.w1(t54Var.g1).e4.edit().putLong("emoji_featured_hidden", ((rrc) arrayList.get(0)).set.id).commit();
                    f44 f44Var2 = t54Var.V;
                    if (f44Var2 != null) {
                        f44Var2.q(1, 3);
                    }
                    a44 a44Var = t54Var.M;
                    if (a44Var != null) {
                        a44Var.p(t54Var.getEmojipacks());
                    }
                    f44Var.H();
                    return;
                }
                return;
            case 10:
                xc4 xc4Var = (xc4) view.getParent();
                rrc stickerSet = xc4Var.getStickerSet();
                t54 t54Var2 = ((o54) obj).U;
                LongSparseArray longSparseArray = t54Var2.C1;
                LongSparseArray longSparseArray2 = t54Var2.D1;
                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                    if (xc4Var.r) {
                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                        t54Var2.x1.z(xc4Var.getStickerSet());
                        return;
                    }
                    xc4Var.b(true, true);
                    longSparseArray.put(stickerSet.set.id, stickerSet);
                    t54Var2.x1.m(xc4Var.getStickerSet());
                    return;
                }
                return;
            case 11:
                ((up2) obj).dismiss();
                return;
            case 12:
                ((dd0) obj).z0();
                return;
            case 13:
                ((vj4) obj).U0();
                return;
            case 14:
                ((vj4) ((ie) obj).b).dismiss();
                return;
            case 15:
                sa9 sa9Var2 = (sa9) ((ie) obj).b;
                if (!sa9Var2.b()) {
                    sa9Var2.setProgress(0.0f);
                    sa9Var2.d();
                    return;
                }
                return;
            case 16:
                ((bk4) obj).c();
                return;
            case 17:
                bl4 bl4Var = (bl4) ((fq0) obj).e;
                if (bl4Var.E0 && (nk3Var = bl4Var.H0) != null) {
                    nk3Var.run();
                    return;
                }
                return;
            case 18:
                zl4 zl4Var = (zl4) obj;
                qh6 qh6Var = zl4Var.s;
                if ((!zl4Var.r || qh6Var.c()) && zl4Var.y != null) {
                    zl4Var.r = true;
                    qh6Var.b = -1L;
                    qh6Var.c = -1L;
                    zl4Var.n.invalidate();
                    vj4.W0(zl4Var.L, zl4Var.y, new zk4(zl4Var, (byte) 4));
                    return;
                }
                return;
            case 19:
                sa9 sa9Var3 = ((am4) obj).a;
                if (!sa9Var3.b()) {
                    sa9Var3.setProgress(0.0f);
                    sa9Var3.d();
                    return;
                }
                return;
            case 20:
                final dm4 dm4Var = (dm4) obj;
                zl4 zl4Var2 = (zl4) view.getParent();
                final ni7 currentFilter = zl4Var2.getCurrentFilter();
                FiltersSetupActivity filtersSetupActivity = dm4Var.e;
                g16 K = g16.K(filtersSetupActivity, zl4Var2);
                K.b(2131232131, ki6.M0(2131750702, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        ni7 ni7Var = currentFilter;
                        dm4 dm4Var2 = dm4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = ni7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = dm4Var2.e;
                                if (z2) {
                                    Context context = dm4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new gb6(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new hk4(ni7Var, null));
                                return;
                            default:
                                boolean c = ni7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = dm4Var2.e;
                                if (c) {
                                    is4.X0(filtersSetupActivity3, ni7Var.a, new en3(dm4Var2, (byte) 8));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M02 = ki6.M0(2131750713, null);
                                ze zeVar2 = alertDialog$Builder2.a;
                                zeVar2.V = M02;
                                zeVar2.X = ki6.M0(2131750712, null);
                                alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                                alertDialog$Builder2.j(ki6.M0(2131751521, null), new ix3(dm4Var2, ni7Var, (byte) 5));
                                filtersSetupActivity3.showDialog(zeVar2);
                                TextView textView = (TextView) zeVar2.d(-1);
                                if (textView != null) {
                                    cke.X(textView, aje.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                K.b(2131232123, ki6.M0(2131750710, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        ni7 ni7Var = currentFilter;
                        dm4 dm4Var2 = dm4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = ni7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = dm4Var2.e;
                                if (z2) {
                                    Context context = dm4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new gb6(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new hk4(ni7Var, null));
                                return;
                            default:
                                boolean c = ni7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = dm4Var2.e;
                                if (c) {
                                    is4.X0(filtersSetupActivity3, ni7Var.a, new en3(dm4Var2, (byte) 8));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M02 = ki6.M0(2131750713, null);
                                ze zeVar2 = alertDialog$Builder2.a;
                                zeVar2.V = M02;
                                zeVar2.X = ki6.M0(2131750712, null);
                                alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                                alertDialog$Builder2.j(ki6.M0(2131751521, null), new ix3(dm4Var2, ni7Var, (byte) 5));
                                filtersSetupActivity3.showDialog(zeVar2);
                                TextView textView = (TextView) zeVar2.d(-1);
                                if (textView != null) {
                                    cke.X(textView, aje.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, true);
                if (ki6.a0) {
                    K.i = (byte) 3;
                }
                K.Z(filtersSetupActivity.a.c1(zl4Var2, false));
                K.c0();
                return;
            case 21:
                is4 is4Var = (is4) obj;
                w6d w6dVar = is4Var.U1;
                t6d t6dVar = is4Var.T1;
                ArrayList arrayList2 = is4Var.c2;
                boolean z2 = is4Var.V1;
                ArrayList arrayList3 = is4Var.a2;
                int i = is4Var.S1;
                e eVar = is4Var.q1;
                es4 es4Var = is4Var.f2;
                if (es4Var == null || !es4Var.r) {
                    if (arrayList3 == null) {
                        is4Var.dismiss();
                        return;
                    } else if (arrayList3.isEmpty() && !z2) {
                        is4Var.dismiss();
                        return;
                    } else if (arrayList2.isEmpty() && (t6dVar instanceof u6d)) {
                        es4 es4Var2 = is4Var.f2;
                        int i2 = -is4Var.w2;
                        is4Var.w2 = i2;
                        nm.F3(i2, es4Var2, null);
                        oy0.APP_ERROR.a();
                        return;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                            long n = fj3.n((cic) arrayList3.get(i3));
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
                        } else if (w6dVar != null) {
                            if (arrayList4.isEmpty()) {
                                ?? tLMethod3 = new TLMethod();
                                ?? tLObject2 = new TLObject();
                                tLMethod3.chatlist = tLObject2;
                                tLObject2.filter_id = i;
                                eVar.getConnectionsManager().sendRequest(tLMethod3, null);
                                eVar.getMessagesController().m2(i);
                                is4Var.dismiss();
                                return;
                            }
                            ?? tLMethod4 = new TLMethod();
                            tLMethod4.peers = new ArrayList<>();
                            ?? tLObject3 = new TLObject();
                            tLMethod4.chatlist = tLObject3;
                            tLObject3.filter_id = i;
                            tLMethod4.peers.addAll(arrayList4);
                            tLMethod = tLMethod4;
                        } else if ((t6dVar instanceof v6d) && arrayList4.isEmpty()) {
                            is4Var.dismiss();
                            return;
                        } else {
                            ?? tLMethod5 = new TLMethod();
                            tLMethod5.peers = new ArrayList<>();
                            tLMethod5.slug = is4Var.R1;
                            tLMethod5.peers.addAll(arrayList4);
                            tLMethod = tLMethod5;
                        }
                        jr5 parentLayout = eVar.getParentLayout();
                        if (z2) {
                            if (parentLayout != null) {
                                e lastFragment = parentLayout.getLastFragment();
                                if (lastFragment instanceof yv1) {
                                    yv1 yv1Var = (yv1) lastFragment;
                                    yv1Var.o6();
                                    undoView = yv1Var.R3;
                                } else if (lastFragment instanceof zm3) {
                                    undoView = ((zm3) lastFragment).D3();
                                } else if (lastFragment instanceof FiltersSetupActivity) {
                                    undoView = ((FiltersSetupActivity) lastFragment).l0();
                                } else if (lastFragment instanceof hk4) {
                                    List fragmentStack = parentLayout.getFragmentStack();
                                    if (fragmentStack.size() >= 2 && (mq1.n(2, fragmentStack) instanceof FiltersSetupActivity)) {
                                        lastFragment.finishFragment();
                                        undoView = ((FiltersSetupActivity) mq1.n(2, fragmentStack)).l0();
                                    }
                                }
                                UndoView undoView2 = undoView;
                                if (undoView2 == null) {
                                    is4Var.f2.a(true);
                                    is4Var.t2 = eVar.getConnectionsManager().sendRequest(tLMethod, new dp0(is4Var, lastFragment, arrayList4, (byte) 26));
                                    return;
                                }
                                ArrayList arrayList5 = new ArrayList();
                                for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                                    arrayList5.add(Long.valueOf(fj3.m((p5c) arrayList4.get(i4))));
                                }
                                gj7 messagesController = eVar.getMessagesController();
                                ArrayList arrayList6 = messagesController.N0;
                                messagesController.M0 = new ArrayList(messagesController.L0);
                                int i5 = 0;
                                while (i5 < messagesController.M0.size()) {
                                    if (((ni7) messagesController.M0.get(i5)).a == i) {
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
                                Pair pair = new Pair(new fa4(messagesController, i, z3, (byte) 2), new a6f(messagesController, z3, (byte) 28));
                                undoView2.k(0L, 88, is4Var.W1, Integer.valueOf(arrayList4.size()), new rj4(is4Var, tLMethod, pair, (byte) 5), (Runnable) pair.second);
                                is4Var.u2 = true;
                                is4Var.dismiss();
                                eVar.getMessagesController().m2(i);
                                return;
                            }
                            return;
                        } else if (parentLayout != null) {
                            av1 av1Var = new av1(is4Var, arrayList4, (byte) 25);
                            if (w6dVar != null) {
                                bs4Var = new bs4(av1Var, parentLayout);
                            } else {
                                bs4Var = new bs4(parentLayout, av1Var);
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < arrayList4.size()) {
                                    if (!is4Var.b2.contains(Long.valueOf(fj3.m((p5c) arrayList4.get(i6))))) {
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
                            is4Var.f2.a(true);
                            is4Var.t2 = eVar.getConnectionsManager().sendRequest(tLMethod, new i04(is4Var, bs4Var, (byte) 6));
                            return;
                        } else {
                            return;
                        }
                    }
                }
                return;
            case 22:
                iv4 iv4Var = (iv4) obj;
                ArrayList arrayList7 = iv4Var.K;
                if (iv4Var.e()) {
                    hv4 hv4Var = iv4Var.M;
                    if (hv4Var != null && (hm3Var = ((gm3) hv4Var).a.G0) != null) {
                        hm3Var.R(false);
                    }
                    for (int i7 = 0; i7 < arrayList7.size(); i7++) {
                        if (iv4Var.M != null && ((km4) arrayList7.get(i7)).h) {
                            ((gm3) iv4Var.M).a((km4) arrayList7.get(i7));
                        }
                    }
                    iv4Var.d();
                    return;
                }
                Runnable runnable2 = iv4Var.H;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                } else {
                    iv4Var.r.getText().clear();
                    return;
                }
            case 23:
                ((tu) obj).run();
                return;
            case 24:
                ((d62) obj).run();
                return;
            case 25:
                ((d62) obj).run();
                return;
            case 26:
                ((o15) ((n15) obj)).r.dismiss();
                return;
            case 27:
                b25 b25Var = (b25) obj;
                pj5 pj5Var = (pj5) view;
                if (pj5Var.H) {
                    b25Var.n1.remove(Long.valueOf(pj5Var.getUid()));
                    b25Var.C0();
                    return;
                }
                pj5 pj5Var2 = b25Var.G1;
                if (pj5Var2 != null) {
                    pj5Var2.a();
                }
                b25Var.G1 = pj5Var;
                pj5Var.b();
                return;
            case 28:
                a25 a25Var = (a25) obj;
                b25 b25Var2 = a25Var.c;
                int i8 = (b25Var2.w1 + 1) % 3;
                b25Var2.w1 = i8;
                w15 w15Var = a25Var.b;
                if (w15Var != null) {
                    w15Var.b(i8, true);
                }
                b25Var2.A0();
                return;
            default:
                n35 n35Var = (n35) obj;
                TextView textView = n35Var.s1;
                g16 I = g16.I(n35Var.c, n35Var.K0, textView);
                int[] iArr = n35.F1;
                for (int i9 = 0; i9 < 6; i9++) {
                    int i10 = iArr[i9];
                    if (i10 == n35Var.A1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    I.h(new k23(n35Var, i10, (byte) 11), ki6.G(i10 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                I.Y(5);
                n35Var.x0(textView, I, true);
                return;
        }
    }
}
