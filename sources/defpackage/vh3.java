package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.util.Pair;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.FiltersSetupActivity;
public final class vh3 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public vh3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        lh3 lh3Var;
        TL_chatlists.TL_chatlists_joinChatlistInvite tL_chatlists_joinChatlistInvite;
        fo4 fo4Var;
        kj3 kj3Var;
        boolean z;
        byte b = this.a;
        UndoView undoView = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj)[0];
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                    return;
                }
                return;
            case 1:
                pk3 pk3Var = (pk3) obj;
                ce7.s1(pk3Var.G).s.clear();
                ce7.e1().edit().remove("installReferer").commit();
                pk3Var.f();
                return;
            case 2:
                m49 m49Var = ((cl3) obj).f;
                if (!m49Var.b()) {
                    m49Var.setProgress(0.0f);
                    m49Var.d();
                    return;
                }
                return;
            case 3:
                ((ih3) obj).run();
                return;
            case 4:
                ((pq3) obj).a();
                return;
            case 5:
                ((uy3) obj).I0();
                return;
            case 6:
                Runnable runnable = ((gz3) obj).R;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 7:
                h14 h14Var = (h14) obj;
                x24 x24Var = h14Var.G;
                ArrayList arrayList = x24Var.o1;
                if (arrayList != null && !arrayList.isEmpty() && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null) {
                    ce7.s1(x24Var.d1).Z3.edit().putLong("emoji_featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                    h14 h14Var2 = x24Var.S;
                    if (h14Var2 != null) {
                        h14Var2.q(1, 3);
                    }
                    c14 c14Var = x24Var.J;
                    if (c14Var != null) {
                        c14Var.p(x24Var.getEmojipacks());
                    }
                    h14Var.H();
                    return;
                }
                return;
            case 8:
                q94 q94Var = (q94) view.getParent();
                TLRPC.StickerSetCovered stickerSet = q94Var.getStickerSet();
                x24 x24Var2 = ((s24) obj).R;
                LongSparseArray longSparseArray = x24Var2.z1;
                LongSparseArray longSparseArray2 = x24Var2.A1;
                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                    if (q94Var.r) {
                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                        x24Var2.u1.i(q94Var.getStickerSet());
                        return;
                    }
                    q94Var.b(true, true);
                    longSparseArray.put(stickerSet.set.id, stickerSet);
                    x24Var2.u1.q(q94Var.getStickerSet());
                    return;
                }
                return;
            case 9:
                ((ve5) obj).dismiss();
                return;
            case 10:
                ((ab0) obj).E0();
                return;
            case 11:
                ((xf4) obj).Z0();
                return;
            case 12:
                ((xf4) ((yc) obj).b).dismiss();
                return;
            case 13:
                m49 m49Var2 = (m49) ((yc) obj).b;
                if (!m49Var2.b()) {
                    m49Var2.setProgress(0.0f);
                    m49Var2.d();
                    return;
                }
                return;
            case 14:
                ((eg4) obj).c();
                return;
            case 15:
                ch4 ch4Var = (ch4) ((jo0) obj).e;
                if (ch4Var.B0 && (lh3Var = ch4Var.E0) != null) {
                    lh3Var.run();
                    return;
                }
                return;
            case 16:
                bi4 bi4Var = (bi4) obj;
                zb6 zb6Var = bi4Var.s;
                if ((!bi4Var.r || zb6Var.c()) && bi4Var.y != null) {
                    bi4Var.r = true;
                    zb6Var.b = -1L;
                    zb6Var.c = -1L;
                    bi4Var.n.invalidate();
                    xf4.b1(bi4Var.I, bi4Var.y, new uw3(bi4Var, (byte) 26));
                    return;
                }
                return;
            case 17:
                m49 m49Var3 = ((ci4) obj).a;
                if (!m49Var3.b()) {
                    m49Var3.setProgress(0.0f);
                    m49Var3.d();
                    return;
                }
                return;
            case 18:
                final fi4 fi4Var = (fi4) obj;
                bi4 bi4Var2 = (bi4) view.getParent();
                final id7 currentFilter = bi4Var2.getCurrentFilter();
                FiltersSetupActivity filtersSetupActivity = fi4Var.e;
                gv5 K = gv5.K(filtersSetupActivity, bi4Var2);
                K.b(2131232124, sc6.M0(2131750736, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        id7 id7Var = currentFilter;
                        fi4 fi4Var2 = fi4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = id7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = fi4Var2.e;
                                if (z2) {
                                    Context context = fi4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new o56(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new kg4(id7Var, null));
                                return;
                            default:
                                boolean c = id7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = fi4Var2.e;
                                if (c) {
                                    no4.c1(filtersSetupActivity3, id7Var.a, new ik3(fi4Var2, (byte) 8));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M0 = sc6.M0(2131750747, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                hdVar.U = sc6.M0(2131750746, null);
                                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                alertDialog$Builder.j(sc6.M0(2131751555, null), new d44(fi4Var2, id7Var, (byte) 3));
                                filtersSetupActivity3.showDialog(hdVar);
                                TextView textView = (TextView) hdVar.c(-1);
                                if (textView != null) {
                                    nrb.X(textView, pqb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                K.b(2131232116, sc6.M0(2131750744, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        id7 id7Var = currentFilter;
                        fi4 fi4Var2 = fi4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = id7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = fi4Var2.e;
                                if (z2) {
                                    Context context = fi4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new o56(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new kg4(id7Var, null));
                                return;
                            default:
                                boolean c = id7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = fi4Var2.e;
                                if (c) {
                                    no4.c1(filtersSetupActivity3, id7Var.a, new ik3(fi4Var2, (byte) 8));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M0 = sc6.M0(2131750747, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                hdVar.U = sc6.M0(2131750746, null);
                                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                alertDialog$Builder.j(sc6.M0(2131751555, null), new d44(fi4Var2, id7Var, (byte) 3));
                                filtersSetupActivity3.showDialog(hdVar);
                                TextView textView = (TextView) hdVar.c(-1);
                                if (textView != null) {
                                    nrb.X(textView, pqb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, true);
                if (sc6.a0) {
                    K.i = (byte) 3;
                }
                K.Z(filtersSetupActivity.a.Y0(bi4Var2, false));
                K.c0();
                return;
            case 19:
                no4 no4Var = (no4) obj;
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = no4Var.V1;
                TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = no4Var.U1;
                ArrayList arrayList2 = no4Var.d2;
                boolean z2 = no4Var.W1;
                ArrayList arrayList3 = no4Var.b2;
                int i = no4Var.T1;
                e eVar = no4Var.r1;
                jo4 jo4Var = no4Var.g2;
                if (jo4Var == null || !jo4Var.r) {
                    if (arrayList3 == null) {
                        no4Var.dismiss();
                        return;
                    } else if (arrayList3.isEmpty() && !z2) {
                        no4Var.dismiss();
                        return;
                    } else if (arrayList2.isEmpty() && (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite)) {
                        jo4 jo4Var2 = no4Var.g2;
                        int i2 = -no4Var.x2;
                        no4Var.x2 = i2;
                        gl.B3(i2, jo4Var2, null);
                        yw0.APP_ERROR.a();
                        return;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                            long n = fg3.n((TLRPC.Peer) arrayList3.get(i3));
                            if (arrayList2.contains(Long.valueOf(n))) {
                                arrayList4.add(eVar.getMessagesController().j1(n));
                            }
                        }
                        if (z2) {
                            TL_chatlists.TL_chatlists_leaveChatlist tL_chatlists_leaveChatlist = new TL_chatlists.TL_chatlists_leaveChatlist();
                            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                            tL_chatlists_leaveChatlist.chatlist = tL_inputChatlistDialogFilter;
                            tL_inputChatlistDialogFilter.filter_id = i;
                            tL_chatlists_leaveChatlist.peers.addAll(arrayList4);
                            tL_chatlists_joinChatlistInvite = tL_chatlists_leaveChatlist;
                        } else if (tL_chatlists_chatlistUpdates != null) {
                            if (arrayList4.isEmpty()) {
                                TL_chatlists.TL_chatlists_hideChatlistUpdates tL_chatlists_hideChatlistUpdates = new TL_chatlists.TL_chatlists_hideChatlistUpdates();
                                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter2 = new TL_chatlists.TL_inputChatlistDialogFilter();
                                tL_chatlists_hideChatlistUpdates.chatlist = tL_inputChatlistDialogFilter2;
                                tL_inputChatlistDialogFilter2.filter_id = i;
                                eVar.getConnectionsManager().sendRequest(tL_chatlists_hideChatlistUpdates, null);
                                eVar.getMessagesController().i2(i);
                                no4Var.dismiss();
                                return;
                            }
                            TL_chatlists.TL_chatlists_joinChatlistUpdates tL_chatlists_joinChatlistUpdates = new TL_chatlists.TL_chatlists_joinChatlistUpdates();
                            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter3 = new TL_chatlists.TL_inputChatlistDialogFilter();
                            tL_chatlists_joinChatlistUpdates.chatlist = tL_inputChatlistDialogFilter3;
                            tL_inputChatlistDialogFilter3.filter_id = i;
                            tL_chatlists_joinChatlistUpdates.peers.addAll(arrayList4);
                            tL_chatlists_joinChatlistInvite = tL_chatlists_joinChatlistUpdates;
                        } else if ((chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && arrayList4.isEmpty()) {
                            no4Var.dismiss();
                            return;
                        } else {
                            TL_chatlists.TL_chatlists_joinChatlistInvite tL_chatlists_joinChatlistInvite2 = new TL_chatlists.TL_chatlists_joinChatlistInvite();
                            tL_chatlists_joinChatlistInvite2.slug = no4Var.S1;
                            tL_chatlists_joinChatlistInvite2.peers.addAll(arrayList4);
                            tL_chatlists_joinChatlistInvite = tL_chatlists_joinChatlistInvite2;
                        }
                        vl5 parentLayout = eVar.getParentLayout();
                        if (z2) {
                            if (parentLayout != null) {
                                e lastFragment = parentLayout.getLastFragment();
                                if (lastFragment instanceof cv1) {
                                    cv1 cv1Var = (cv1) lastFragment;
                                    cv1Var.h6();
                                    undoView = cv1Var.N3;
                                } else if (lastFragment instanceof dk3) {
                                    undoView = ((dk3) lastFragment).v3();
                                } else if (lastFragment instanceof FiltersSetupActivity) {
                                    undoView = ((FiltersSetupActivity) lastFragment).b0();
                                } else if (lastFragment instanceof kg4) {
                                    List fragmentStack = parentLayout.getFragmentStack();
                                    if (fragmentStack.size() >= 2 && (dp1.m(2, fragmentStack) instanceof FiltersSetupActivity)) {
                                        lastFragment.finishFragment();
                                        undoView = ((FiltersSetupActivity) dp1.m(2, fragmentStack)).b0();
                                    }
                                }
                                UndoView undoView2 = undoView;
                                if (undoView2 == null) {
                                    no4Var.g2.a(true);
                                    no4Var.u2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new fn0(no4Var, lastFragment, arrayList4, (byte) 26));
                                    return;
                                }
                                ArrayList arrayList5 = new ArrayList();
                                for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                                    arrayList5.add(Long.valueOf(fg3.m((TLRPC.InputPeer) arrayList4.get(i4))));
                                }
                                ce7 messagesController = eVar.getMessagesController();
                                ArrayList arrayList6 = messagesController.I0;
                                messagesController.H0 = new ArrayList(messagesController.G0);
                                int i5 = 0;
                                while (i5 < messagesController.H0.size()) {
                                    if (((id7) messagesController.H0.get(i5)).a == i) {
                                        messagesController.H0.remove(i5);
                                        i5--;
                                    }
                                    i5++;
                                }
                                arrayList6.clear();
                                arrayList6.addAll(arrayList5);
                                boolean isEmpty = arrayList6.isEmpty();
                                boolean z3 = !isEmpty;
                                messagesController.getNotificationCenter().k(185, new Object[0]);
                                if (!isEmpty) {
                                    messagesController.getNotificationCenter().k(3, new Object[0]);
                                }
                                Pair pair = new Pair(new c74(messagesController, i, z3, (byte) 2), new odc((byte) 28, messagesController, z3));
                                undoView2.k(0L, 88, no4Var.X1, Integer.valueOf(arrayList4.size()), new of4((byte) 6, no4Var, pair, tL_chatlists_joinChatlistInvite), (Runnable) pair.second);
                                no4Var.v2 = true;
                                no4Var.dismiss();
                                eVar.getMessagesController().i2(i);
                                return;
                            }
                            return;
                        } else if (parentLayout != null) {
                            ux1 ux1Var = new ux1(no4Var, arrayList4, (byte) 22);
                            if (tL_chatlists_chatlistUpdates != null) {
                                fo4Var = new fo4(ux1Var, parentLayout);
                            } else {
                                fo4Var = new fo4(parentLayout, ux1Var);
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < arrayList4.size()) {
                                    if (!no4Var.c2.contains(Long.valueOf(fg3.m((TLRPC.InputPeer) arrayList4.get(i6))))) {
                                        boolean[] zArr = new boolean[1];
                                        eVar.getMessagesController().q0(1, zArr);
                                        if (zArr[0]) {
                                            eVar.getNotificationCenter().k(3, new Object[0]);
                                        }
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                            no4Var.g2.a(true);
                            no4Var.u2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new vw3(no4Var, fo4Var, (byte) 5));
                            return;
                        } else {
                            return;
                        }
                    }
                }
                return;
            case 20:
                or4 or4Var = (or4) obj;
                ArrayList arrayList7 = or4Var.H;
                if (or4Var.e()) {
                    nr4 nr4Var = or4Var.J;
                    if (nr4Var != null && (kj3Var = ((gj3) nr4Var).a.D0) != null) {
                        kj3Var.S(false);
                    }
                    for (int i7 = 0; i7 < arrayList7.size(); i7++) {
                        if (or4Var.J != null && ((mi4) arrayList7.get(i7)).h) {
                            ((gj3) or4Var.J).a((mi4) arrayList7.get(i7));
                        }
                    }
                    or4Var.d();
                    return;
                }
                Runnable runnable2 = or4Var.E;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                } else {
                    or4Var.r.getText().clear();
                    return;
                }
            case 21:
                ((e52) obj).run();
                return;
            case 22:
                ((e52) obj).run();
                return;
            case 23:
                ((pw4) ((ow4) obj)).r.dismiss();
                return;
            case 24:
                lx4 lx4Var = (lx4) obj;
                TextView textView = lx4Var.t1;
                gv5 I = gv5.I(lx4Var.c, lx4Var.J0, textView);
                int[] iArr = lx4.G1;
                for (int i8 = 0; i8 < 6; i8++) {
                    int i9 = iArr[i8];
                    if (i9 == lx4Var.B1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    I.h(new rl3(lx4Var, i9, (byte) 10), sc6.G(i9 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                I.Y(5);
                lx4Var.C0(textView, I, true);
                return;
            case 25:
                yx4 yx4Var = (yx4) obj;
                LinkedHashMap linkedHashMap = yx4Var.Z1;
                if (!linkedHashMap.isEmpty()) {
                    ArrayList arrayList8 = new ArrayList(linkedHashMap.values());
                    yx4Var.dismiss();
                    yx4Var.U1.c.a(arrayList8);
                    return;
                }
                return;
            case 26:
                yy4 yy4Var = (yy4) obj;
                yy4Var.E0();
                yy4Var.dismiss();
                return;
            case 27:
                ((u95) obj).dismiss();
                return;
            case 28:
                hb5 hb5Var = (hb5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().stopScreenCapture();
                }
                hb5Var.O.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(180L).start();
                return;
            default:
                ((pb5) obj).f(false);
                return;
        }
    }
}
