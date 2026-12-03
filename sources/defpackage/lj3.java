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
public final class lj3 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public lj3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        bj3 bj3Var;
        TL_chatlists.TL_chatlists_joinChatlistInvite tL_chatlists_joinChatlistInvite;
        bq4 bq4Var;
        zk3 zk3Var;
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
                dm3 dm3Var = (dm3) obj;
                ah7.s1(dm3Var.G).s.clear();
                ah7.e1().edit().remove("installReferer").commit();
                dm3Var.f();
                return;
            case 2:
                o79 o79Var = ((qm3) obj).f;
                if (!o79Var.b()) {
                    o79Var.setProgress(0.0f);
                    o79Var.d();
                    return;
                }
                return;
            case 3:
                ((cf3) obj).run();
                return;
            case 4:
                ((hs3) obj).a();
                return;
            case 5:
                ((p04) obj).C0();
                return;
            case 6:
                Runnable runnable = ((b14) obj).R;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 7:
                c34 c34Var = (c34) obj;
                s44 s44Var = c34Var.G;
                ArrayList arrayList = s44Var.o1;
                if (arrayList != null && !arrayList.isEmpty() && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null) {
                    ah7.s1(s44Var.d1).b4.edit().putLong("emoji_featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                    c34 c34Var2 = s44Var.S;
                    if (c34Var2 != null) {
                        c34Var2.q(1, 3);
                    }
                    x24 x24Var = s44Var.J;
                    if (x24Var != null) {
                        x24Var.p(s44Var.getEmojipacks());
                    }
                    c34Var.H();
                    return;
                }
                return;
            case 8:
                ib4 ib4Var = (ib4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = ib4Var.getStickerSet();
                s44 s44Var2 = ((n44) obj).R;
                LongSparseArray longSparseArray = s44Var2.z1;
                LongSparseArray longSparseArray2 = s44Var2.A1;
                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                    if (ib4Var.r) {
                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                        s44Var2.u1.i(ib4Var.getStickerSet());
                        return;
                    }
                    ib4Var.b(true, true);
                    longSparseArray.put(stickerSet.set.id, stickerSet);
                    s44Var2.u1.q(ib4Var.getStickerSet());
                    return;
                }
                return;
            case 9:
                ((sh5) obj).dismiss();
                return;
            case 10:
                ((yb0) obj).y0();
                return;
            case 11:
                ((th4) obj).T0();
                return;
            case 12:
                ((th4) ((hd) obj).b).dismiss();
                return;
            case 13:
                o79 o79Var2 = (o79) ((hd) obj).b;
                if (!o79Var2.b()) {
                    o79Var2.setProgress(0.0f);
                    o79Var2.d();
                    return;
                }
                return;
            case 14:
                ((bi4) obj).c();
                return;
            case 15:
                aj4 aj4Var = (aj4) ((hp0) obj).e;
                if (aj4Var.B0 && (bj3Var = aj4Var.E0) != null) {
                    bj3Var.run();
                    return;
                }
                return;
            case 16:
                zj4 zj4Var = (zj4) obj;
                we6 we6Var = zj4Var.s;
                if ((!zj4Var.r || we6Var.c()) && zj4Var.y != null) {
                    zj4Var.r = true;
                    we6Var.b = -1L;
                    we6Var.c = -1L;
                    zj4Var.n.invalidate();
                    th4.V0(zj4Var.I, zj4Var.y, new yx3(zj4Var, (byte) 28));
                    return;
                }
                return;
            case 17:
                o79 o79Var3 = ((ak4) obj).a;
                if (!o79Var3.b()) {
                    o79Var3.setProgress(0.0f);
                    o79Var3.d();
                    return;
                }
                return;
            case 18:
                final dk4 dk4Var = (dk4) obj;
                zj4 zj4Var2 = (zj4) view.getParent();
                final gg7 currentFilter = zj4Var2.getCurrentFilter();
                FiltersSetupActivity filtersSetupActivity = dk4Var.e;
                dy5 K = dy5.K(filtersSetupActivity, zj4Var2);
                K.b(2131232124, qf6.M0(2131750736, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        gg7 gg7Var = currentFilter;
                        dk4 dk4Var2 = dk4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = gg7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = dk4Var2.e;
                                if (z2) {
                                    Context context = dk4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new k86(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new hi4(gg7Var, null));
                                return;
                            default:
                                boolean c = gg7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = dk4Var2.e;
                                if (c) {
                                    jq4.W0(filtersSetupActivity3, gg7Var.a, new xl3(dk4Var2, (byte) 8));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M0 = qf6.M0(2131750747, null);
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.S = M0;
                                qdVar.U = qf6.M0(2131750746, null);
                                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                                alertDialog$Builder.j(qf6.M0(2131751555, null), new y54(dk4Var2, gg7Var, (byte) 3));
                                filtersSetupActivity3.showDialog(qdVar);
                                TextView textView = (TextView) qdVar.c(-1);
                                if (textView != null) {
                                    uub.X(textView, wtb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                K.b(2131232116, qf6.M0(2131750744, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        gg7 gg7Var = currentFilter;
                        dk4 dk4Var2 = dk4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = gg7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = dk4Var2.e;
                                if (z2) {
                                    Context context = dk4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new k86(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new hi4(gg7Var, null));
                                return;
                            default:
                                boolean c = gg7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = dk4Var2.e;
                                if (c) {
                                    jq4.W0(filtersSetupActivity3, gg7Var.a, new xl3(dk4Var2, (byte) 8));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M0 = qf6.M0(2131750747, null);
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.S = M0;
                                qdVar.U = qf6.M0(2131750746, null);
                                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                                alertDialog$Builder.j(qf6.M0(2131751555, null), new y54(dk4Var2, gg7Var, (byte) 3));
                                filtersSetupActivity3.showDialog(qdVar);
                                TextView textView = (TextView) qdVar.c(-1);
                                if (textView != null) {
                                    uub.X(textView, wtb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, true);
                if (qf6.a0) {
                    K.i = (byte) 3;
                }
                K.Z(filtersSetupActivity.a.Z0(zj4Var2, false));
                K.c0();
                return;
            case 19:
                jq4 jq4Var = (jq4) obj;
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = jq4Var.R1;
                TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = jq4Var.Q1;
                ArrayList arrayList2 = jq4Var.Z1;
                boolean z2 = jq4Var.S1;
                ArrayList arrayList3 = jq4Var.X1;
                int i = jq4Var.P1;
                e eVar = jq4Var.n1;
                fq4 fq4Var = jq4Var.c2;
                if (fq4Var == null || !fq4Var.r) {
                    if (arrayList3 == null) {
                        jq4Var.dismiss();
                        return;
                    } else if (arrayList3.isEmpty() && !z2) {
                        jq4Var.dismiss();
                        return;
                    } else if (arrayList2.isEmpty() && (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite)) {
                        fq4 fq4Var2 = jq4Var.c2;
                        int i2 = -jq4Var.t2;
                        jq4Var.t2 = i2;
                        pl.C3(i2, fq4Var2, null);
                        wx0.APP_ERROR.a();
                        return;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                            long n = vh3.n((TLRPC.Peer) arrayList3.get(i3));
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
                                jq4Var.dismiss();
                                return;
                            }
                            TL_chatlists.TL_chatlists_joinChatlistUpdates tL_chatlists_joinChatlistUpdates = new TL_chatlists.TL_chatlists_joinChatlistUpdates();
                            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter3 = new TL_chatlists.TL_inputChatlistDialogFilter();
                            tL_chatlists_joinChatlistUpdates.chatlist = tL_inputChatlistDialogFilter3;
                            tL_inputChatlistDialogFilter3.filter_id = i;
                            tL_chatlists_joinChatlistUpdates.peers.addAll(arrayList4);
                            tL_chatlists_joinChatlistInvite = tL_chatlists_joinChatlistUpdates;
                        } else if ((chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && arrayList4.isEmpty()) {
                            jq4Var.dismiss();
                            return;
                        } else {
                            TL_chatlists.TL_chatlists_joinChatlistInvite tL_chatlists_joinChatlistInvite2 = new TL_chatlists.TL_chatlists_joinChatlistInvite();
                            tL_chatlists_joinChatlistInvite2.slug = jq4Var.O1;
                            tL_chatlists_joinChatlistInvite2.peers.addAll(arrayList4);
                            tL_chatlists_joinChatlistInvite = tL_chatlists_joinChatlistInvite2;
                        }
                        so5 parentLayout = eVar.getParentLayout();
                        if (z2) {
                            if (parentLayout != null) {
                                e lastFragment = parentLayout.getLastFragment();
                                if (lastFragment instanceof cw1) {
                                    cw1 cw1Var = (cw1) lastFragment;
                                    cw1Var.i6();
                                    undoView = cw1Var.N3;
                                } else if (lastFragment instanceof sl3) {
                                    undoView = ((sl3) lastFragment).w3();
                                } else if (lastFragment instanceof FiltersSetupActivity) {
                                    undoView = ((FiltersSetupActivity) lastFragment).d0();
                                } else if (lastFragment instanceof hi4) {
                                    List fragmentStack = parentLayout.getFragmentStack();
                                    if (fragmentStack.size() >= 2 && (dq1.n(2, fragmentStack) instanceof FiltersSetupActivity)) {
                                        lastFragment.finishFragment();
                                        undoView = ((FiltersSetupActivity) dq1.n(2, fragmentStack)).d0();
                                    }
                                }
                                UndoView undoView2 = undoView;
                                if (undoView2 == null) {
                                    jq4Var.c2.a(true);
                                    jq4Var.q2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new do0(jq4Var, lastFragment, arrayList4, (byte) 26));
                                    return;
                                }
                                ArrayList arrayList5 = new ArrayList();
                                for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                                    arrayList5.add(Long.valueOf(vh3.m((TLRPC.InputPeer) arrayList4.get(i4))));
                                }
                                ah7 messagesController = eVar.getMessagesController();
                                ArrayList arrayList6 = messagesController.K0;
                                messagesController.J0 = new ArrayList(messagesController.I0);
                                int i5 = 0;
                                while (i5 < messagesController.J0.size()) {
                                    if (((gg7) messagesController.J0.get(i5)).a == i) {
                                        messagesController.J0.remove(i5);
                                        i5--;
                                    }
                                    i5++;
                                }
                                arrayList6.clear();
                                arrayList6.addAll(arrayList5);
                                boolean isEmpty = arrayList6.isEmpty();
                                boolean z3 = !isEmpty;
                                messagesController.getNotificationCenter().k(184, new Object[0]);
                                if (!isEmpty) {
                                    messagesController.getNotificationCenter().k(3, new Object[0]);
                                }
                                Pair pair = new Pair(new v84(messagesController, i, z3, (byte) 2), new xgc((byte) 28, messagesController, z3));
                                undoView2.k(0L, 88, jq4Var.T1, Integer.valueOf(arrayList4.size()), new ph4((byte) 5, jq4Var, pair, tL_chatlists_joinChatlistInvite), (Runnable) pair.second);
                                jq4Var.r2 = true;
                                jq4Var.dismiss();
                                eVar.getMessagesController().i2(i);
                                return;
                            }
                            return;
                        } else if (parentLayout != null) {
                            uy1 uy1Var = new uy1(jq4Var, arrayList4, (byte) 22);
                            if (tL_chatlists_chatlistUpdates != null) {
                                bq4Var = new bq4(uy1Var, parentLayout);
                            } else {
                                bq4Var = new bq4(parentLayout, uy1Var);
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < arrayList4.size()) {
                                    if (!jq4Var.Y1.contains(Long.valueOf(vh3.m((TLRPC.InputPeer) arrayList4.get(i6))))) {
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
                            jq4Var.c2.a(true);
                            jq4Var.q2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new qy3(jq4Var, bq4Var, (byte) 5));
                            return;
                        } else {
                            return;
                        }
                    }
                }
                return;
            case 20:
                kt4 kt4Var = (kt4) obj;
                ArrayList arrayList7 = kt4Var.H;
                if (kt4Var.e()) {
                    jt4 jt4Var = kt4Var.J;
                    if (jt4Var != null && (zk3Var = ((wk3) jt4Var).a.D0) != null) {
                        zk3Var.Q(false);
                    }
                    for (int i7 = 0; i7 < arrayList7.size(); i7++) {
                        if (kt4Var.J != null && ((kk4) arrayList7.get(i7)).h) {
                            ((wk3) kt4Var.J).a((kk4) arrayList7.get(i7));
                        }
                    }
                    kt4Var.d();
                    return;
                }
                Runnable runnable2 = kt4Var.E;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                } else {
                    kt4Var.r.getText().clear();
                    return;
                }
            case 21:
                ((g62) obj).run();
                return;
            case 22:
                ((g62) obj).run();
                return;
            case 23:
                ((cz4) ((bz4) obj)).r.dismiss();
                return;
            case 24:
                yz4 yz4Var = (yz4) obj;
                TextView textView = yz4Var.p1;
                dy5 I = dy5.I(yz4Var.c, yz4Var.H0, textView);
                int[] iArr = yz4.C1;
                for (int i8 = 0; i8 < 6; i8++) {
                    int i9 = iArr[i8];
                    if (i9 == yz4Var.x1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    I.h(new fn3(yz4Var, i9, (byte) 11), qf6.G(i9 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                I.Y(5);
                yz4Var.w0(textView, I, true);
                return;
            case 25:
                l05 l05Var = (l05) obj;
                LinkedHashMap linkedHashMap = l05Var.V1;
                if (!linkedHashMap.isEmpty()) {
                    ArrayList arrayList8 = new ArrayList(linkedHashMap.values());
                    l05Var.dismiss();
                    l05Var.Q1.c.a(arrayList8);
                    return;
                }
                return;
            case 26:
                l15 l15Var = (l15) obj;
                l15Var.y0();
                l15Var.dismiss();
                return;
            case 27:
                ((rc5) obj).dismiss();
                return;
            case 28:
                ge5 ge5Var = (ge5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().stopScreenCapture();
                }
                ge5Var.O.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(180L).start();
                return;
            default:
                ((ne5) obj).f(false);
                return;
        }
    }
}
