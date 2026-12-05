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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.FiltersSetupActivity;
public final class kj3 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public kj3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        aj3 aj3Var;
        TL_chatlists.TL_chatlists_joinChatlistInvite tL_chatlists_joinChatlistInvite;
        jq4 jq4Var;
        yk3 yk3Var;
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
                cm3 cm3Var = (cm3) obj;
                kh7.s1(cm3Var.G).s.clear();
                kh7.e1().edit().remove("installReferer").commit();
                cm3Var.f();
                return;
            case 2:
                x89 x89Var = ((pm3) obj).f;
                if (!x89Var.b()) {
                    x89Var.setProgress(0.0f);
                    x89Var.d();
                    return;
                }
                return;
            case 3:
                ((bf3) obj).run();
                return;
            case 4:
                ((is3) obj).a();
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
                    kh7.s1(s44Var.d1).b4.edit().putLong("emoji_featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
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
                hb4 hb4Var = (hb4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = hb4Var.getStickerSet();
                s44 s44Var2 = ((n44) obj).R;
                LongSparseArray longSparseArray = s44Var2.z1;
                LongSparseArray longSparseArray2 = s44Var2.A1;
                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                    if (hb4Var.r) {
                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                        s44Var2.u1.i(hb4Var.getStickerSet());
                        return;
                    }
                    hb4Var.b(true, true);
                    longSparseArray.put(stickerSet.set.id, stickerSet);
                    s44Var2.u1.q(hb4Var.getStickerSet());
                    return;
                }
                return;
            case 9:
                ((ai5) obj).dismiss();
                return;
            case 10:
                ((yb0) obj).y0();
                return;
            case 11:
                ((ei4) obj).T0();
                return;
            case 12:
                ((ei4) ((hd) obj).b).dismiss();
                return;
            case 13:
                x89 x89Var2 = (x89) ((hd) obj).b;
                if (!x89Var2.b()) {
                    x89Var2.setProgress(0.0f);
                    x89Var2.d();
                    return;
                }
                return;
            case 14:
                ((li4) obj).c();
                return;
            case 15:
                kj4 kj4Var = (kj4) ((hp0) obj).e;
                if (kj4Var.B0 && (aj3Var = kj4Var.E0) != null) {
                    aj3Var.run();
                    return;
                }
                return;
            case 16:
                jk4 jk4Var = (jk4) obj;
                gf6 gf6Var = jk4Var.s;
                if ((!jk4Var.r || gf6Var.c()) && jk4Var.y != null) {
                    jk4Var.r = true;
                    gf6Var.b = -1L;
                    gf6Var.c = -1L;
                    jk4Var.n.invalidate();
                    ei4.V0(jk4Var.I, jk4Var.y, new zx3(jk4Var, (byte) 29));
                    return;
                }
                return;
            case 17:
                x89 x89Var3 = ((kk4) obj).a;
                if (!x89Var3.b()) {
                    x89Var3.setProgress(0.0f);
                    x89Var3.d();
                    return;
                }
                return;
            case 18:
                final nk4 nk4Var = (nk4) obj;
                jk4 jk4Var2 = (jk4) view.getParent();
                final qg7 currentFilter = jk4Var2.getCurrentFilter();
                FiltersSetupActivity filtersSetupActivity = nk4Var.e;
                ny5 K = ny5.K(filtersSetupActivity, jk4Var2);
                K.b(2131232124, ag6.M0(2131750736, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        qg7 qg7Var = currentFilter;
                        nk4 nk4Var2 = nk4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = qg7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = nk4Var2.e;
                                if (z2) {
                                    Context context = nk4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new u86(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new ri4(qg7Var, null));
                                return;
                            default:
                                boolean c = qg7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = nk4Var2.e;
                                if (c) {
                                    rq4.W0(filtersSetupActivity3, qg7Var.a, new wl3(nk4Var2, (byte) 8));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M0 = ag6.M0(2131750747, null);
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.S = M0;
                                qdVar.U = ag6.M0(2131750746, null);
                                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                alertDialog$Builder.j(ag6.M0(2131751555, null), new y54(nk4Var2, qg7Var, (byte) 3));
                                filtersSetupActivity3.showDialog(qdVar);
                                TextView textView = (TextView) qdVar.c(-1);
                                if (textView != null) {
                                    jwb.X(textView, lvb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                K.b(2131232116, ag6.M0(2131750744, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        qg7 qg7Var = currentFilter;
                        nk4 nk4Var2 = nk4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = qg7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = nk4Var2.e;
                                if (z2) {
                                    Context context = nk4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new u86(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new ri4(qg7Var, null));
                                return;
                            default:
                                boolean c = qg7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = nk4Var2.e;
                                if (c) {
                                    rq4.W0(filtersSetupActivity3, qg7Var.a, new wl3(nk4Var2, (byte) 8));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M0 = ag6.M0(2131750747, null);
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.S = M0;
                                qdVar.U = ag6.M0(2131750746, null);
                                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                alertDialog$Builder.j(ag6.M0(2131751555, null), new y54(nk4Var2, qg7Var, (byte) 3));
                                filtersSetupActivity3.showDialog(qdVar);
                                TextView textView = (TextView) qdVar.c(-1);
                                if (textView != null) {
                                    jwb.X(textView, lvb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, true);
                if (ag6.a0) {
                    K.i = (byte) 3;
                }
                K.Z(filtersSetupActivity.a.Z0(jk4Var2, false));
                K.c0();
                return;
            case 19:
                rq4 rq4Var = (rq4) obj;
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = rq4Var.R1;
                TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = rq4Var.Q1;
                ArrayList arrayList2 = rq4Var.Z1;
                boolean z2 = rq4Var.S1;
                ArrayList arrayList3 = rq4Var.X1;
                int i = rq4Var.P1;
                e eVar = rq4Var.n1;
                nq4 nq4Var = rq4Var.c2;
                if (nq4Var == null || !nq4Var.r) {
                    if (arrayList3 == null) {
                        rq4Var.dismiss();
                        return;
                    } else if (arrayList3.isEmpty() && !z2) {
                        rq4Var.dismiss();
                        return;
                    } else if (arrayList2.isEmpty() && (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite)) {
                        nq4 nq4Var2 = rq4Var.c2;
                        int i2 = -rq4Var.t2;
                        rq4Var.t2 = i2;
                        pl.C3(i2, nq4Var2, null);
                        wx0.APP_ERROR.a();
                        return;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                            long n = uh3.n((TLRPC.Peer) arrayList3.get(i3));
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
                                rq4Var.dismiss();
                                return;
                            }
                            TL_chatlists.TL_chatlists_joinChatlistUpdates tL_chatlists_joinChatlistUpdates = new TL_chatlists.TL_chatlists_joinChatlistUpdates();
                            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter3 = new TL_chatlists.TL_inputChatlistDialogFilter();
                            tL_chatlists_joinChatlistUpdates.chatlist = tL_inputChatlistDialogFilter3;
                            tL_inputChatlistDialogFilter3.filter_id = i;
                            tL_chatlists_joinChatlistUpdates.peers.addAll(arrayList4);
                            tL_chatlists_joinChatlistInvite = tL_chatlists_joinChatlistUpdates;
                        } else if ((chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && arrayList4.isEmpty()) {
                            rq4Var.dismiss();
                            return;
                        } else {
                            TL_chatlists.TL_chatlists_joinChatlistInvite tL_chatlists_joinChatlistInvite2 = new TL_chatlists.TL_chatlists_joinChatlistInvite();
                            tL_chatlists_joinChatlistInvite2.slug = rq4Var.O1;
                            tL_chatlists_joinChatlistInvite2.peers.addAll(arrayList4);
                            tL_chatlists_joinChatlistInvite = tL_chatlists_joinChatlistInvite2;
                        }
                        zo5 parentLayout = eVar.getParentLayout();
                        if (z2) {
                            if (parentLayout != null) {
                                e lastFragment = parentLayout.getLastFragment();
                                if (lastFragment instanceof bw1) {
                                    bw1 bw1Var = (bw1) lastFragment;
                                    bw1Var.i6();
                                    undoView = bw1Var.N3;
                                } else if (lastFragment instanceof rl3) {
                                    undoView = ((rl3) lastFragment).w3();
                                } else if (lastFragment instanceof FiltersSetupActivity) {
                                    undoView = ((FiltersSetupActivity) lastFragment).d0();
                                } else if (lastFragment instanceof ri4) {
                                    List fragmentStack = parentLayout.getFragmentStack();
                                    if (fragmentStack.size() >= 2 && (cq1.n(2, fragmentStack) instanceof FiltersSetupActivity)) {
                                        lastFragment.finishFragment();
                                        undoView = ((FiltersSetupActivity) cq1.n(2, fragmentStack)).d0();
                                    }
                                }
                                UndoView undoView2 = undoView;
                                if (undoView2 == null) {
                                    rq4Var.c2.a(true);
                                    rq4Var.q2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new do0(rq4Var, lastFragment, arrayList4, (byte) 26));
                                    return;
                                }
                                ArrayList arrayList5 = new ArrayList();
                                for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                                    arrayList5.add(Long.valueOf(uh3.m((TLRPC.InputPeer) arrayList4.get(i4))));
                                }
                                kh7 messagesController = eVar.getMessagesController();
                                ArrayList arrayList6 = messagesController.K0;
                                messagesController.J0 = new ArrayList(messagesController.I0);
                                int i5 = 0;
                                while (i5 < messagesController.J0.size()) {
                                    if (((qg7) messagesController.J0.get(i5)).a == i) {
                                        messagesController.J0.remove(i5);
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
                                Pair pair = new Pair(new u84(messagesController, i, z3, (byte) 2), new mic((byte) 28, messagesController, z3));
                                undoView2.k(0L, 88, rq4Var.T1, Integer.valueOf(arrayList4.size()), new ai4((Object) rq4Var, (TLObject) tL_chatlists_joinChatlistInvite, (Object) pair, (byte) 5), (Runnable) pair.second);
                                rq4Var.r2 = true;
                                rq4Var.dismiss();
                                eVar.getMessagesController().i2(i);
                                return;
                            }
                            return;
                        } else if (parentLayout != null) {
                            ty1 ty1Var = new ty1(rq4Var, arrayList4, (byte) 22);
                            if (tL_chatlists_chatlistUpdates != null) {
                                jq4Var = new jq4(ty1Var, parentLayout);
                            } else {
                                jq4Var = new jq4(parentLayout, ty1Var);
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < arrayList4.size()) {
                                    if (!rq4Var.Y1.contains(Long.valueOf(uh3.m((TLRPC.InputPeer) arrayList4.get(i6))))) {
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
                            rq4Var.c2.a(true);
                            rq4Var.q2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new ry3(rq4Var, jq4Var, (byte) 5));
                            return;
                        } else {
                            return;
                        }
                    }
                }
                return;
            case 20:
                st4 st4Var = (st4) obj;
                ArrayList arrayList7 = st4Var.H;
                if (st4Var.e()) {
                    rt4 rt4Var = st4Var.J;
                    if (rt4Var != null && (yk3Var = ((vk3) rt4Var).a.D0) != null) {
                        yk3Var.Q(false);
                    }
                    for (int i7 = 0; i7 < arrayList7.size(); i7++) {
                        if (st4Var.J != null && ((vk4) arrayList7.get(i7)).h) {
                            ((vk3) st4Var.J).a((vk4) arrayList7.get(i7));
                        }
                    }
                    st4Var.d();
                    return;
                }
                Runnable runnable2 = st4Var.E;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                } else {
                    st4Var.r.getText().clear();
                    return;
                }
            case 21:
                ((f62) obj).run();
                return;
            case 22:
                ((f62) obj).run();
                return;
            case 23:
                ((kz4) ((jz4) obj)).r.dismiss();
                return;
            case 24:
                g05 g05Var = (g05) obj;
                TextView textView = g05Var.p1;
                ny5 I = ny5.I(g05Var.c, g05Var.H0, textView);
                int[] iArr = g05.C1;
                for (int i8 = 0; i8 < 6; i8++) {
                    int i9 = iArr[i8];
                    if (i9 == g05Var.x1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    I.h(new en3(g05Var, i9, (byte) 11), ag6.G(i9 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                I.Y(5);
                g05Var.w0(textView, I, true);
                return;
            case 25:
                t05 t05Var = (t05) obj;
                LinkedHashMap linkedHashMap = t05Var.V1;
                if (!linkedHashMap.isEmpty()) {
                    ArrayList arrayList8 = new ArrayList(linkedHashMap.values());
                    t05Var.dismiss();
                    t05Var.Q1.c.a(arrayList8);
                    return;
                }
                return;
            case 26:
                t15 t15Var = (t15) obj;
                t15Var.y0();
                t15Var.dismiss();
                return;
            case 27:
                ((ad5) obj).dismiss();
                return;
            case 28:
                ne5 ne5Var = (ne5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().stopScreenCapture();
                }
                ne5Var.O.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(180L).start();
                return;
            default:
                ((ue5) obj).f(false);
                return;
        }
    }
}
