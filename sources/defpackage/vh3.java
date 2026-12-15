package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.util.Pair;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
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
        yj3 yj3Var;
        TL_chatlists.TL_chatlists_joinChatlistInvite tL_chatlists_joinChatlistInvite;
        fr4 fr4Var;
        vl3 vl3Var;
        boolean z;
        byte b = this.a;
        UndoView undoView = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                final yh3 yh3Var = (yh3) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yh3Var.getContext());
                String M0 = ii6.M0(2131752057, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = ii6.M0(2131752055, null);
                alertDialog$Builder.g(ii6.M0(2131752564, null), new vd() {
                    @Override
                    public final void o(de deVar2, int i) {
                        byte b2 = r2;
                        yh3 yh3Var2 = yh3Var;
                        switch (b2) {
                            case 0:
                                yh3Var2.dismiss();
                                return;
                            default:
                                yh3Var2.dismiss();
                                v37 v37Var = yh3Var2.Q1;
                                ((l81) v37Var.c).g0(yh3Var2.P1, yh3Var2.S1, yh3Var2.X1);
                                return;
                        }
                    }
                });
                alertDialog$Builder.j(ii6.M0(2131752060, null), new vd() {
                    @Override
                    public final void o(de deVar2, int i) {
                        byte b2 = r2;
                        yh3 yh3Var2 = yh3Var;
                        switch (b2) {
                            case 0:
                                yh3Var2.dismiss();
                                return;
                            default:
                                yh3Var2.dismiss();
                                v37 v37Var = yh3Var2.Q1;
                                ((l81) v37Var.c).g0(yh3Var2.P1, yh3Var2.S1, yh3Var2.X1);
                                return;
                        }
                    }
                });
                deVar.show();
                deVar.i();
                return;
            case 1:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj)[0];
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                    return;
                }
                return;
            case 2:
                ym3 ym3Var = (ym3) obj;
                mj7.s1(ym3Var.G).s.clear();
                mj7.e1().edit().remove("installReferer").commit();
                ym3Var.f();
                return;
            case 3:
                hb9 hb9Var = ((ln3) obj).f;
                if (!hb9Var.b()) {
                    hb9Var.setProgress(0.0f);
                    hb9Var.d();
                    return;
                }
                return;
            case 4:
                ((xf3) obj).run();
                return;
            case 5:
                ((ft3) obj).a();
                return;
            case 6:
                ((m14) obj).C0();
                return;
            case 7:
                Runnable runnable = ((y14) obj).R;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 8:
                z34 z34Var = (z34) obj;
                p54 p54Var = z34Var.G;
                ArrayList arrayList = p54Var.o1;
                if (arrayList != null && !arrayList.isEmpty() && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null) {
                    mj7.s1(p54Var.d1).b4.edit().putLong("emoji_featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                    z34 z34Var2 = p54Var.S;
                    if (z34Var2 != null) {
                        z34Var2.q(1, 3);
                    }
                    u34 u34Var = p54Var.J;
                    if (u34Var != null) {
                        u34Var.p(p54Var.getEmojipacks());
                    }
                    z34Var.H();
                    return;
                }
                return;
            case 9:
                fc4 fc4Var = (fc4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = fc4Var.getStickerSet();
                p54 p54Var2 = ((k54) obj).R;
                LongSparseArray longSparseArray = p54Var2.z1;
                LongSparseArray longSparseArray2 = p54Var2.A1;
                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                    if (fc4Var.r) {
                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                        p54Var2.u1.i(fc4Var.getStickerSet());
                        return;
                    }
                    fc4Var.b(true, true);
                    longSparseArray.put(stickerSet.set.id, stickerSet);
                    p54Var2.u1.q(fc4Var.getStickerSet());
                    return;
                }
                return;
            case 10:
                ((hk5) obj).dismiss();
                return;
            case 11:
                ((kc0) obj).y0();
                return;
            case 12:
                ((aj4) obj).T0();
                return;
            case 13:
                ((aj4) ((kd) obj).b).dismiss();
                return;
            case 14:
                hb9 hb9Var2 = (hb9) ((kd) obj).b;
                if (!hb9Var2.b()) {
                    hb9Var2.setProgress(0.0f);
                    hb9Var2.d();
                    return;
                }
                return;
            case 15:
                ((hj4) obj).c();
                return;
            case 16:
                gk4 gk4Var = (gk4) ((sp0) obj).e;
                if (gk4Var.B0 && (yj3Var = gk4Var.E0) != null) {
                    yj3Var.run();
                    return;
                }
                return;
            case 17:
                el4 el4Var = (el4) obj;
                oh6 oh6Var = el4Var.s;
                if ((!el4Var.r || oh6Var.c()) && el4Var.y != null) {
                    el4Var.r = true;
                    oh6Var.b = -1L;
                    oh6Var.c = -1L;
                    el4Var.n.invalidate();
                    aj4.V0(el4Var.I, el4Var.y, new wy3(el4Var, (byte) 29));
                    return;
                }
                return;
            case 18:
                hb9 hb9Var3 = ((fl4) obj).a;
                if (!hb9Var3.b()) {
                    hb9Var3.setProgress(0.0f);
                    hb9Var3.d();
                    return;
                }
                return;
            case 19:
                final il4 il4Var = (il4) obj;
                el4 el4Var2 = (el4) view.getParent();
                final ri7 currentFilter = el4Var2.getCurrentFilter();
                FiltersSetupActivity filtersSetupActivity = il4Var.e;
                t06 K = t06.K(filtersSetupActivity, el4Var2);
                K.b(2131232126, ii6.M0(2131750738, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        ri7 ri7Var = currentFilter;
                        il4 il4Var2 = il4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = ri7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = il4Var2.e;
                                if (z2) {
                                    Context context = il4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new cb6(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new nj4(ri7Var, null));
                                return;
                            default:
                                boolean c = ri7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = il4Var2.e;
                                if (c) {
                                    nr4.W0(filtersSetupActivity3, ri7Var.a, new bi3(il4Var2, (byte) 9));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M02 = ii6.M0(2131750749, null);
                                de deVar2 = alertDialog$Builder2.a;
                                deVar2.S = M02;
                                deVar2.U = ii6.M0(2131750748, null);
                                alertDialog$Builder2.g(ii6.M0(2131752564, null), null);
                                alertDialog$Builder2.j(ii6.M0(2131751557, null), new v64(il4Var2, ri7Var, (byte) 3));
                                filtersSetupActivity3.showDialog(deVar2);
                                TextView textView = (TextView) deVar2.d(-1);
                                if (textView != null) {
                                    gzb.X(textView, eyb.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                K.b(2131232118, ii6.M0(2131750746, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        ri7 ri7Var = currentFilter;
                        il4 il4Var2 = il4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = ri7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = il4Var2.e;
                                if (z2) {
                                    Context context = il4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new cb6(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new nj4(ri7Var, null));
                                return;
                            default:
                                boolean c = ri7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = il4Var2.e;
                                if (c) {
                                    nr4.W0(filtersSetupActivity3, ri7Var.a, new bi3(il4Var2, (byte) 9));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M02 = ii6.M0(2131750749, null);
                                de deVar2 = alertDialog$Builder2.a;
                                deVar2.S = M02;
                                deVar2.U = ii6.M0(2131750748, null);
                                alertDialog$Builder2.g(ii6.M0(2131752564, null), null);
                                alertDialog$Builder2.j(ii6.M0(2131751557, null), new v64(il4Var2, ri7Var, (byte) 3));
                                filtersSetupActivity3.showDialog(deVar2);
                                TextView textView = (TextView) deVar2.d(-1);
                                if (textView != null) {
                                    gzb.X(textView, eyb.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, true);
                if (ii6.a0) {
                    K.i = (byte) 3;
                }
                K.Z(filtersSetupActivity.a.b1(el4Var2, false));
                K.c0();
                return;
            case 20:
                nr4 nr4Var = (nr4) obj;
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = nr4Var.R1;
                TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = nr4Var.Q1;
                ArrayList arrayList2 = nr4Var.Z1;
                boolean z2 = nr4Var.S1;
                ArrayList arrayList3 = nr4Var.X1;
                int i = nr4Var.P1;
                e eVar = nr4Var.n1;
                jr4 jr4Var = nr4Var.c2;
                if (jr4Var == null || !jr4Var.r) {
                    if (arrayList3 == null) {
                        nr4Var.dismiss();
                        return;
                    } else if (arrayList3.isEmpty() && !z2) {
                        nr4Var.dismiss();
                        return;
                    } else if (arrayList2.isEmpty() && (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite)) {
                        jr4 jr4Var2 = nr4Var.c2;
                        int i2 = -nr4Var.t2;
                        nr4Var.t2 = i2;
                        bm.D3(i2, jr4Var2, null);
                        gy0.APP_ERROR.a();
                        return;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                            long n = si3.n((TLRPC.Peer) arrayList3.get(i3));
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
                                nr4Var.dismiss();
                                return;
                            }
                            TL_chatlists.TL_chatlists_joinChatlistUpdates tL_chatlists_joinChatlistUpdates = new TL_chatlists.TL_chatlists_joinChatlistUpdates();
                            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter3 = new TL_chatlists.TL_inputChatlistDialogFilter();
                            tL_chatlists_joinChatlistUpdates.chatlist = tL_inputChatlistDialogFilter3;
                            tL_inputChatlistDialogFilter3.filter_id = i;
                            tL_chatlists_joinChatlistUpdates.peers.addAll(arrayList4);
                            tL_chatlists_joinChatlistInvite = tL_chatlists_joinChatlistUpdates;
                        } else if ((chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && arrayList4.isEmpty()) {
                            nr4Var.dismiss();
                            return;
                        } else {
                            TL_chatlists.TL_chatlists_joinChatlistInvite tL_chatlists_joinChatlistInvite2 = new TL_chatlists.TL_chatlists_joinChatlistInvite();
                            tL_chatlists_joinChatlistInvite2.slug = nr4Var.O1;
                            tL_chatlists_joinChatlistInvite2.peers.addAll(arrayList4);
                            tL_chatlists_joinChatlistInvite = tL_chatlists_joinChatlistInvite2;
                        }
                        gr5 parentLayout = eVar.getParentLayout();
                        if (z2) {
                            if (parentLayout != null) {
                                e lastFragment = parentLayout.getLastFragment();
                                if (lastFragment instanceof gw1) {
                                    gw1 gw1Var = (gw1) lastFragment;
                                    gw1Var.h6();
                                    undoView = gw1Var.N3;
                                } else if (lastFragment instanceof om3) {
                                    undoView = ((om3) lastFragment).w3();
                                } else if (lastFragment instanceof FiltersSetupActivity) {
                                    undoView = ((FiltersSetupActivity) lastFragment).e0();
                                } else if (lastFragment instanceof nj4) {
                                    List fragmentStack = parentLayout.getFragmentStack();
                                    if (fragmentStack.size() >= 2 && (ds1.p(2, fragmentStack) instanceof FiltersSetupActivity)) {
                                        lastFragment.finishFragment();
                                        undoView = ((FiltersSetupActivity) ds1.p(2, fragmentStack)).e0();
                                    }
                                }
                                UndoView undoView2 = undoView;
                                if (undoView2 == null) {
                                    nr4Var.c2.a(true);
                                    nr4Var.q2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new oo0(nr4Var, lastFragment, arrayList4, (byte) 26));
                                    return;
                                }
                                ArrayList arrayList5 = new ArrayList();
                                for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                                    arrayList5.add(Long.valueOf(si3.m((TLRPC.InputPeer) arrayList4.get(i4))));
                                }
                                mj7 messagesController = eVar.getMessagesController();
                                ArrayList arrayList6 = messagesController.K0;
                                messagesController.J0 = new ArrayList(messagesController.I0);
                                int i5 = 0;
                                while (i5 < messagesController.J0.size()) {
                                    if (((ri7) messagesController.J0.get(i5)).a == i) {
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
                                Pair pair = new Pair(new s94(messagesController, i, z3, (byte) 2), new elc((byte) 28, messagesController, z3));
                                undoView2.k(0L, 88, nr4Var.T1, Integer.valueOf(arrayList4.size()), new pj4(nr4Var, tL_chatlists_joinChatlistInvite, pair, (byte) 3), (Runnable) pair.second);
                                nr4Var.r2 = true;
                                nr4Var.dismiss();
                                eVar.getMessagesController().i2(i);
                                return;
                            }
                            return;
                        } else if (parentLayout != null) {
                            ux1 ux1Var = new ux1(nr4Var, arrayList4, (byte) 23);
                            if (tL_chatlists_chatlistUpdates != null) {
                                fr4Var = new fr4(ux1Var, parentLayout);
                            } else {
                                fr4Var = new fr4(parentLayout, ux1Var);
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < arrayList4.size()) {
                                    if (!nr4Var.Y1.contains(Long.valueOf(si3.m((TLRPC.InputPeer) arrayList4.get(i6))))) {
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
                            nr4Var.c2.a(true);
                            nr4Var.q2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new oz3(nr4Var, fr4Var, (byte) 5));
                            return;
                        } else {
                            return;
                        }
                    }
                }
                return;
            case 21:
                pu4 pu4Var = (pu4) obj;
                ArrayList arrayList7 = pu4Var.H;
                if (pu4Var.e()) {
                    ou4 ou4Var = pu4Var.J;
                    if (ou4Var != null && (vl3Var = ((sl3) ou4Var).a.D0) != null) {
                        vl3Var.R(false);
                    }
                    for (int i7 = 0; i7 < arrayList7.size(); i7++) {
                        if (pu4Var.J != null && ((ql4) arrayList7.get(i7)).h) {
                            ((sl3) pu4Var.J).a((ql4) arrayList7.get(i7));
                        }
                    }
                    pu4Var.d();
                    return;
                }
                Runnable runnable2 = pu4Var.E;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                } else {
                    pu4Var.r.getText().clear();
                    return;
                }
            case 22:
                ((l62) obj).run();
                return;
            case 23:
                ((l62) obj).run();
                return;
            case 24:
                ((l05) ((k05) obj)).r.dismiss();
                return;
            case 25:
                x05 x05Var = (x05) obj;
                z05 z05Var = x05Var.c;
                int i8 = (z05Var.w1 + 1) % 3;
                z05Var.w1 = i8;
                t05 t05Var = x05Var.b;
                if (t05Var != null) {
                    t05Var.b(i8, true);
                }
                z05Var.z0();
                return;
            case 26:
                h25 h25Var = (h25) obj;
                TextView textView = h25Var.p1;
                t06 I = t06.I(h25Var.c, h25Var.H0, textView);
                int[] iArr = h25.C1;
                for (int i9 = 0; i9 < 6; i9++) {
                    int i10 = iArr[i9];
                    if (i10 == h25Var.x1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    I.h(new f33(h25Var, i10, (byte) 12), ii6.G(i10 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                I.Y(5);
                h25Var.w0(textView, I, true);
                return;
            case 27:
                u25 u25Var = (u25) obj;
                LinkedHashMap linkedHashMap = u25Var.V1;
                if (!linkedHashMap.isEmpty()) {
                    ArrayList arrayList8 = new ArrayList(linkedHashMap.values());
                    u25Var.dismiss();
                    u25Var.Q1.c.a(arrayList8);
                    return;
                }
                return;
            case 28:
                t35 t35Var = (t35) obj;
                t35Var.y0();
                t35Var.dismiss();
                return;
            default:
                ((if5) obj).dismiss();
                return;
        }
    }
}
