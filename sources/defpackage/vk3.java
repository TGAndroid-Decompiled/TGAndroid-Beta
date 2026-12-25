package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.util.Pair;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tlgen.TLMethod_chatlists_hideChatlistUpdates;
import org.telegram.tlgen.TLMethod_chatlists_joinChatlistInvite;
import org.telegram.tlgen.TLMethod_chatlists_joinChatlistUpdates;
import org.telegram.tlgen.TLMethod_chatlists_leaveChatlist;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.FiltersSetupActivity;
public final class vk3 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public vk3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        pn3 pn3Var;
        TLMethod_chatlists_joinChatlistInvite tLMethod_chatlists_joinChatlistInvite;
        dw4 dw4Var;
        lp3 lp3Var;
        boolean z;
        byte b = this.a;
        UndoView undoView = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((zk3) obj).Z0(true);
                return;
            case 1:
                final pl3 pl3Var = (pl3) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pl3Var.getContext());
                String M0 = uo6.M0(2131752021, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = uo6.M0(2131752019, null);
                alertDialog$Builder.g(uo6.M0(2131752532, null), new we() {
                    @Override
                    public final void y(ef efVar2, int i) {
                        byte b2 = r2;
                        pl3 pl3Var2 = pl3Var;
                        switch (b2) {
                            case 0:
                                pl3Var2.dismiss();
                                return;
                            default:
                                pl3Var2.dismiss();
                                la7 la7Var = pl3Var2.T1;
                                ((ba1) la7Var.c).m0(pl3Var2.S1, pl3Var2.V1, pl3Var2.a2);
                                return;
                        }
                    }
                });
                alertDialog$Builder.j(uo6.M0(2131752024, null), new we() {
                    @Override
                    public final void y(ef efVar2, int i) {
                        byte b2 = r2;
                        pl3 pl3Var2 = pl3Var;
                        switch (b2) {
                            case 0:
                                pl3Var2.dismiss();
                                return;
                            default:
                                pl3Var2.dismiss();
                                la7 la7Var = pl3Var2.T1;
                                ((ba1) la7Var.c).m0(pl3Var2.S1, pl3Var2.V1, pl3Var2.a2);
                                return;
                        }
                    }
                });
                efVar.show();
                efVar.i();
                return;
            case 2:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj)[0];
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                    return;
                }
                return;
            case 3:
                pq3 pq3Var = (pq3) obj;
                cq7.w1(pq3Var.J).s.clear();
                cq7.g1().edit().remove("installReferer").commit();
                pq3Var.f();
                return;
            case 4:
                yi9 yi9Var = ((cr3) obj).f;
                if (!yi9Var.b()) {
                    yi9Var.setProgress(0.0f);
                    yi9Var.d();
                    return;
                }
                return;
            case 5:
                ((hg3) obj).run();
                return;
            case 6:
                ((ax3) obj).a();
                return;
            case 7:
                ((m54) obj).D0();
                return;
            case 8:
                Runnable runnable = ((y54) obj).U;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 9:
                y74 y74Var = (y74) obj;
                n94 n94Var = y74Var.J;
                ArrayList arrayList = n94Var.r1;
                if (arrayList != null && !arrayList.isEmpty() && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null) {
                    cq7.w1(n94Var.g1).e4.edit().putLong("emoji_featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                    y74 y74Var2 = n94Var.V;
                    if (y74Var2 != null) {
                        y74Var2.q(1, 3);
                    }
                    t74 t74Var = n94Var.M;
                    if (t74Var != null) {
                        t74Var.p(n94Var.getEmojipacks());
                    }
                    y74Var.H();
                    return;
                }
                return;
            case 10:
                ug4 ug4Var = (ug4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = ug4Var.getStickerSet();
                n94 n94Var2 = ((i94) obj).U;
                LongSparseArray longSparseArray = n94Var2.C1;
                LongSparseArray longSparseArray2 = n94Var2.D1;
                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                    if (ug4Var.r) {
                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                        n94Var2.x1.i(ug4Var.getStickerSet());
                        return;
                    }
                    ug4Var.b(true, true);
                    longSparseArray.put(stickerSet.set.id, stickerSet);
                    n94Var2.x1.q(ug4Var.getStickerSet());
                    return;
                }
                return;
            case 11:
                ((eq5) obj).dismiss();
                return;
            case 12:
                ((vd0) obj).z0();
                return;
            case 13:
                ((sn4) obj).U0();
                return;
            case 14:
                ((sn4) ((me) obj).b).dismiss();
                return;
            case 15:
                yi9 yi9Var2 = (yi9) ((me) obj).b;
                if (!yi9Var2.b()) {
                    yi9Var2.setProgress(0.0f);
                    yi9Var2.d();
                    return;
                }
                return;
            case 16:
                ((yn4) obj).c();
                return;
            case 17:
                ap4 ap4Var = (ap4) ((hr0) obj).e;
                if (ap4Var.E0 && (pn3Var = ap4Var.H0) != null) {
                    pn3Var.run();
                    return;
                }
                return;
            case 18:
                aq4 aq4Var = (aq4) obj;
                ao6 ao6Var = aq4Var.s;
                if ((!aq4Var.r || ao6Var.c()) && aq4Var.y != null) {
                    aq4Var.r = true;
                    ao6Var.b = -1L;
                    ao6Var.c = -1L;
                    aq4Var.n.invalidate();
                    sn4.W0(aq4Var.L, aq4Var.y, new yo4(aq4Var, (byte) 4));
                    return;
                }
                return;
            case 19:
                yi9 yi9Var3 = ((bq4) obj).a;
                if (!yi9Var3.b()) {
                    yi9Var3.setProgress(0.0f);
                    yi9Var3.d();
                    return;
                }
                return;
            case 20:
                final eq4 eq4Var = (eq4) obj;
                aq4 aq4Var2 = (aq4) view.getParent();
                final ip7 currentFilter = aq4Var2.getCurrentFilter();
                FiltersSetupActivity filtersSetupActivity = eq4Var.e;
                d76 K = d76.K(filtersSetupActivity, aq4Var2);
                K.b(2131232131, uo6.M0(2131750702, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        ip7 ip7Var = currentFilter;
                        eq4 eq4Var2 = eq4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = ip7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = eq4Var2.e;
                                if (z2) {
                                    Context context = eq4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new ph6(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new eo4(ip7Var, null));
                                return;
                            default:
                                boolean c = ip7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = eq4Var2.e;
                                if (c) {
                                    lw4.X0(filtersSetupActivity3, ip7Var.a, new jq3(eq4Var2, (byte) 8));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M02 = uo6.M0(2131750713, null);
                                ef efVar2 = alertDialog$Builder2.a;
                                efVar2.V = M02;
                                efVar2.X = uo6.M0(2131750712, null);
                                alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                                alertDialog$Builder2.j(uo6.M0(2131751521, null), new v44(eq4Var2, ip7Var, (byte) 4));
                                filtersSetupActivity3.showDialog(efVar2);
                                TextView textView = (TextView) efVar2.d(-1);
                                if (textView != null) {
                                    f8c.X(textView, d7c.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                K.b(2131232123, uo6.M0(2131750710, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        ip7 ip7Var = currentFilter;
                        eq4 eq4Var2 = eq4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = ip7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = eq4Var2.e;
                                if (z2) {
                                    Context context = eq4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new ph6(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new eo4(ip7Var, null));
                                return;
                            default:
                                boolean c = ip7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = eq4Var2.e;
                                if (c) {
                                    lw4.X0(filtersSetupActivity3, ip7Var.a, new jq3(eq4Var2, (byte) 8));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M02 = uo6.M0(2131750713, null);
                                ef efVar2 = alertDialog$Builder2.a;
                                efVar2.V = M02;
                                efVar2.X = uo6.M0(2131750712, null);
                                alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                                alertDialog$Builder2.j(uo6.M0(2131751521, null), new v44(eq4Var2, ip7Var, (byte) 4));
                                filtersSetupActivity3.showDialog(efVar2);
                                TextView textView = (TextView) efVar2.d(-1);
                                if (textView != null) {
                                    f8c.X(textView, d7c.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, true);
                if (uo6.a0) {
                    K.i = (byte) 3;
                }
                K.Z(filtersSetupActivity.a.c1(aq4Var2, false));
                K.c0();
                return;
            case 21:
                lw4 lw4Var = (lw4) obj;
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = lw4Var.U1;
                TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = lw4Var.T1;
                ArrayList arrayList2 = lw4Var.c2;
                boolean z2 = lw4Var.V1;
                ArrayList arrayList3 = lw4Var.a2;
                int i = lw4Var.S1;
                e eVar = lw4Var.q1;
                hw4 hw4Var = lw4Var.f2;
                if (hw4Var == null || !hw4Var.r) {
                    if (arrayList3 == null) {
                        lw4Var.dismiss();
                        return;
                    } else if (arrayList3.isEmpty() && !z2) {
                        lw4Var.dismiss();
                        return;
                    } else if (arrayList2.isEmpty() && (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite)) {
                        hw4 hw4Var2 = lw4Var.f2;
                        int i2 = -lw4Var.w2;
                        lw4Var.w2 = i2;
                        cn.E3(i2, hw4Var2, null);
                        sz0.APP_ERROR.a();
                        return;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                            long n = im3.n((TLRPC.Peer) arrayList3.get(i3));
                            if (arrayList2.contains(Long.valueOf(n))) {
                                arrayList4.add(eVar.getMessagesController().n1(n));
                            }
                        }
                        if (z2) {
                            TLMethod_chatlists_leaveChatlist tLMethod_chatlists_leaveChatlist = new TLMethod_chatlists_leaveChatlist();
                            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                            tLMethod_chatlists_leaveChatlist.chatlist = tL_inputChatlistDialogFilter;
                            tL_inputChatlistDialogFilter.filter_id = i;
                            tLMethod_chatlists_leaveChatlist.peers.addAll(arrayList4);
                            tLMethod_chatlists_joinChatlistInvite = tLMethod_chatlists_leaveChatlist;
                        } else if (tL_chatlists_chatlistUpdates != null) {
                            if (arrayList4.isEmpty()) {
                                TLMethod_chatlists_hideChatlistUpdates tLMethod_chatlists_hideChatlistUpdates = new TLMethod_chatlists_hideChatlistUpdates();
                                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter2 = new TL_chatlists.TL_inputChatlistDialogFilter();
                                tLMethod_chatlists_hideChatlistUpdates.chatlist = tL_inputChatlistDialogFilter2;
                                tL_inputChatlistDialogFilter2.filter_id = i;
                                eVar.getConnectionsManager().sendRequest(tLMethod_chatlists_hideChatlistUpdates, null);
                                eVar.getMessagesController().m2(i);
                                lw4Var.dismiss();
                                return;
                            }
                            TLMethod_chatlists_joinChatlistUpdates tLMethod_chatlists_joinChatlistUpdates = new TLMethod_chatlists_joinChatlistUpdates();
                            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter3 = new TL_chatlists.TL_inputChatlistDialogFilter();
                            tLMethod_chatlists_joinChatlistUpdates.chatlist = tL_inputChatlistDialogFilter3;
                            tL_inputChatlistDialogFilter3.filter_id = i;
                            tLMethod_chatlists_joinChatlistUpdates.peers.addAll(arrayList4);
                            tLMethod_chatlists_joinChatlistInvite = tLMethod_chatlists_joinChatlistUpdates;
                        } else if ((chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && arrayList4.isEmpty()) {
                            lw4Var.dismiss();
                            return;
                        } else {
                            TLMethod_chatlists_joinChatlistInvite tLMethod_chatlists_joinChatlistInvite2 = new TLMethod_chatlists_joinChatlistInvite();
                            tLMethod_chatlists_joinChatlistInvite2.slug = lw4Var.R1;
                            tLMethod_chatlists_joinChatlistInvite2.peers.addAll(arrayList4);
                            tLMethod_chatlists_joinChatlistInvite = tLMethod_chatlists_joinChatlistInvite2;
                        }
                        dx5 parentLayout = eVar.getParentLayout();
                        if (z2) {
                            if (parentLayout != null) {
                                e lastFragment = parentLayout.getLastFragment();
                                if (lastFragment instanceof wx1) {
                                    wx1 wx1Var = (wx1) lastFragment;
                                    wx1Var.o6();
                                    undoView = wx1Var.R3;
                                } else if (lastFragment instanceof eq3) {
                                    undoView = ((eq3) lastFragment).D3();
                                } else if (lastFragment instanceof FiltersSetupActivity) {
                                    undoView = ((FiltersSetupActivity) lastFragment).k0();
                                } else if (lastFragment instanceof eo4) {
                                    List fragmentStack = parentLayout.getFragmentStack();
                                    if (fragmentStack.size() >= 2 && (bs1.n(2, fragmentStack) instanceof FiltersSetupActivity)) {
                                        lastFragment.finishFragment();
                                        undoView = ((FiltersSetupActivity) bs1.n(2, fragmentStack)).k0();
                                    }
                                }
                                UndoView undoView2 = undoView;
                                if (undoView2 == null) {
                                    lw4Var.f2.a(true);
                                    lw4Var.t2 = eVar.getConnectionsManager().sendRequest(tLMethod_chatlists_joinChatlistInvite, new dq0(lw4Var, lastFragment, arrayList4, (byte) 26));
                                    return;
                                }
                                ArrayList arrayList5 = new ArrayList();
                                for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                                    arrayList5.add(Long.valueOf(im3.m((TLRPC.InputPeer) arrayList4.get(i4))));
                                }
                                cq7 messagesController = eVar.getMessagesController();
                                ArrayList arrayList6 = messagesController.N0;
                                messagesController.M0 = new ArrayList(messagesController.L0);
                                int i5 = 0;
                                while (i5 < messagesController.M0.size()) {
                                    if (((ip7) messagesController.M0.get(i5)).a == i) {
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
                                Pair pair = new Pair(new zd4(messagesController, i, z3, (byte) 2), new xuc((byte) 28, messagesController, z3));
                                undoView2.k(0L, 88, lw4Var.W1, Integer.valueOf(arrayList4.size()), new on4(lw4Var, tLMethod_chatlists_joinChatlistInvite, pair, (byte) 5), (Runnable) pair.second);
                                lw4Var.u2 = true;
                                lw4Var.dismiss();
                                eVar.getMessagesController().m2(i);
                                return;
                            }
                            return;
                        } else if (parentLayout != null) {
                            uw1 uw1Var = new uw1(lw4Var, arrayList4, (byte) 25);
                            if (tL_chatlists_chatlistUpdates != null) {
                                dw4Var = new dw4(uw1Var, parentLayout);
                            } else {
                                dw4Var = new dw4(parentLayout, uw1Var);
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < arrayList4.size()) {
                                    if (!lw4Var.b2.contains(Long.valueOf(im3.m((TLRPC.InputPeer) arrayList4.get(i6))))) {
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
                            lw4Var.f2.a(true);
                            lw4Var.t2 = eVar.getConnectionsManager().sendRequest(tLMethod_chatlists_joinChatlistInvite, new o34(lw4Var, dw4Var, (byte) 6));
                            return;
                        } else {
                            return;
                        }
                    }
                }
                return;
            case 22:
                mz4 mz4Var = (mz4) obj;
                ArrayList arrayList7 = mz4Var.K;
                if (mz4Var.e()) {
                    lz4 lz4Var = mz4Var.M;
                    if (lz4Var != null && (lp3Var = ((ip3) lz4Var).a.G0) != null) {
                        lp3Var.R(false);
                    }
                    for (int i7 = 0; i7 < arrayList7.size(); i7++) {
                        if (mz4Var.M != null && ((lq4) arrayList7.get(i7)).h) {
                            ((ip3) mz4Var.M).a((lq4) arrayList7.get(i7));
                        }
                    }
                    mz4Var.d();
                    return;
                }
                Runnable runnable2 = mz4Var.H;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                } else {
                    mz4Var.r.getText().clear();
                    return;
                }
            case 23:
                ((jv) obj).run();
                return;
            case 24:
                ((i82) obj).run();
                return;
            case 25:
                ((i82) obj).run();
                return;
            case 26:
                ((s55) ((r55) obj)).r.dismiss();
                return;
            case 27:
                g65 g65Var = (g65) obj;
                hp5 hp5Var = (hp5) view;
                if (hp5Var.H) {
                    g65Var.n1.remove(Long.valueOf(hp5Var.getUid()));
                    g65Var.E0();
                    return;
                }
                hp5 hp5Var2 = g65Var.I1;
                if (hp5Var2 != null) {
                    hp5Var2.a();
                }
                g65Var.I1 = hp5Var;
                hp5Var.b();
                return;
            case 28:
                e65 e65Var = (e65) obj;
                g65 g65Var2 = e65Var.c;
                int i8 = (g65Var2.y1 + 1) % 3;
                g65Var2.y1 = i8;
                a65 a65Var = e65Var.b;
                if (a65Var != null) {
                    a65Var.b(i8, true);
                }
                g65Var2.A0();
                return;
            default:
                r75 r75Var = (r75) obj;
                TextView textView = r75Var.s1;
                d76 I = d76.I(r75Var.c, r75Var.K0, textView);
                int[] iArr = r75.F1;
                for (int i9 = 0; i9 < 6; i9++) {
                    int i10 = iArr[i9];
                    if (i10 == r75Var.A1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    I.h(new l53(r75Var, i10, (byte) 11), uo6.G(i10 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                I.Y(5);
                r75Var.x0(textView, I, true);
                return;
        }
    }
}
