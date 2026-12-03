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
        zp4 zp4Var;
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
                yg7.s1(cm3Var.G).s.clear();
                yg7.e1().edit().remove("installReferer").commit();
                cm3Var.f();
                return;
            case 2:
                n79 n79Var = ((pm3) obj).f;
                if (!n79Var.b()) {
                    n79Var.setProgress(0.0f);
                    n79Var.d();
                    return;
                }
                return;
            case 3:
                ((bf3) obj).run();
                return;
            case 4:
                ((gs3) obj).a();
                return;
            case 5:
                ((o04) obj).C0();
                return;
            case 6:
                Runnable runnable = ((a14) obj).R;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 7:
                b34 b34Var = (b34) obj;
                r44 r44Var = b34Var.G;
                ArrayList arrayList = r44Var.o1;
                if (arrayList != null && !arrayList.isEmpty() && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null) {
                    yg7.s1(r44Var.d1).Z3.edit().putLong("emoji_featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                    b34 b34Var2 = r44Var.S;
                    if (b34Var2 != null) {
                        b34Var2.q(1, 3);
                    }
                    w24 w24Var = r44Var.J;
                    if (w24Var != null) {
                        w24Var.p(r44Var.getEmojipacks());
                    }
                    b34Var.H();
                    return;
                }
                return;
            case 8:
                hb4 hb4Var = (hb4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = hb4Var.getStickerSet();
                r44 r44Var2 = ((m44) obj).R;
                LongSparseArray longSparseArray = r44Var2.z1;
                LongSparseArray longSparseArray2 = r44Var2.A1;
                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                    if (hb4Var.r) {
                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                        r44Var2.u1.i(hb4Var.getStickerSet());
                        return;
                    }
                    hb4Var.b(true, true);
                    longSparseArray.put(stickerSet.set.id, stickerSet);
                    r44Var2.u1.q(hb4Var.getStickerSet());
                    return;
                }
                return;
            case 9:
                ((qh5) obj).dismiss();
                return;
            case 10:
                ((xb0) obj).y0();
                return;
            case 11:
                ((sh4) obj).T0();
                return;
            case 12:
                ((sh4) ((gd) obj).b).dismiss();
                return;
            case 13:
                n79 n79Var2 = (n79) ((gd) obj).b;
                if (!n79Var2.b()) {
                    n79Var2.setProgress(0.0f);
                    n79Var2.d();
                    return;
                }
                return;
            case 14:
                ((ai4) obj).c();
                return;
            case 15:
                zi4 zi4Var = (zi4) ((gp0) obj).e;
                if (zi4Var.B0 && (aj3Var = zi4Var.E0) != null) {
                    aj3Var.run();
                    return;
                }
                return;
            case 16:
                yj4 yj4Var = (yj4) obj;
                ue6 ue6Var = yj4Var.s;
                if ((!yj4Var.r || ue6Var.c()) && yj4Var.y != null) {
                    yj4Var.r = true;
                    ue6Var.b = -1L;
                    ue6Var.c = -1L;
                    yj4Var.n.invalidate();
                    sh4.V0(yj4Var.I, yj4Var.y, new xx3(yj4Var, (byte) 28));
                    return;
                }
                return;
            case 17:
                n79 n79Var3 = ((zj4) obj).a;
                if (!n79Var3.b()) {
                    n79Var3.setProgress(0.0f);
                    n79Var3.d();
                    return;
                }
                return;
            case 18:
                final ck4 ck4Var = (ck4) obj;
                yj4 yj4Var2 = (yj4) view.getParent();
                final eg7 currentFilter = yj4Var2.getCurrentFilter();
                FiltersSetupActivity filtersSetupActivity = ck4Var.e;
                by5 K = by5.K(filtersSetupActivity, yj4Var2);
                K.b(2131232124, of6.M0(2131750736, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        eg7 eg7Var = currentFilter;
                        ck4 ck4Var2 = ck4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = eg7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = ck4Var2.e;
                                if (z2) {
                                    Context context = ck4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new i86(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new gi4(eg7Var, null));
                                return;
                            default:
                                boolean c = eg7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = ck4Var2.e;
                                if (c) {
                                    hq4.W0(filtersSetupActivity3, eg7Var.a, new wl3(ck4Var2, (byte) 8));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M0 = of6.M0(2131750747, null);
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.S = M0;
                                pdVar.U = of6.M0(2131750746, null);
                                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                                alertDialog$Builder.j(of6.M0(2131751555, null), new x54(ck4Var2, eg7Var, (byte) 3));
                                filtersSetupActivity3.showDialog(pdVar);
                                TextView textView = (TextView) pdVar.c(-1);
                                if (textView != null) {
                                    uub.X(textView, wtb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                K.b(2131232116, of6.M0(2131750744, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        eg7 eg7Var = currentFilter;
                        ck4 ck4Var2 = ck4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = eg7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = ck4Var2.e;
                                if (z2) {
                                    Context context = ck4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new i86(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new gi4(eg7Var, null));
                                return;
                            default:
                                boolean c = eg7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = ck4Var2.e;
                                if (c) {
                                    hq4.W0(filtersSetupActivity3, eg7Var.a, new wl3(ck4Var2, (byte) 8));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M0 = of6.M0(2131750747, null);
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.S = M0;
                                pdVar.U = of6.M0(2131750746, null);
                                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                                alertDialog$Builder.j(of6.M0(2131751555, null), new x54(ck4Var2, eg7Var, (byte) 3));
                                filtersSetupActivity3.showDialog(pdVar);
                                TextView textView = (TextView) pdVar.c(-1);
                                if (textView != null) {
                                    uub.X(textView, wtb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, true);
                if (of6.a0) {
                    K.i = (byte) 3;
                }
                K.Z(filtersSetupActivity.a.Z0(yj4Var2, false));
                K.c0();
                return;
            case 19:
                hq4 hq4Var = (hq4) obj;
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = hq4Var.R1;
                TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = hq4Var.Q1;
                ArrayList arrayList2 = hq4Var.Z1;
                boolean z2 = hq4Var.S1;
                ArrayList arrayList3 = hq4Var.X1;
                int i = hq4Var.P1;
                e eVar = hq4Var.n1;
                dq4 dq4Var = hq4Var.c2;
                if (dq4Var == null || !dq4Var.r) {
                    if (arrayList3 == null) {
                        hq4Var.dismiss();
                        return;
                    } else if (arrayList3.isEmpty() && !z2) {
                        hq4Var.dismiss();
                        return;
                    } else if (arrayList2.isEmpty() && (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite)) {
                        dq4 dq4Var2 = hq4Var.c2;
                        int i2 = -hq4Var.t2;
                        hq4Var.t2 = i2;
                        ol.B3(i2, dq4Var2, null);
                        vx0.APP_ERROR.a();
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
                                hq4Var.dismiss();
                                return;
                            }
                            TL_chatlists.TL_chatlists_joinChatlistUpdates tL_chatlists_joinChatlistUpdates = new TL_chatlists.TL_chatlists_joinChatlistUpdates();
                            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter3 = new TL_chatlists.TL_inputChatlistDialogFilter();
                            tL_chatlists_joinChatlistUpdates.chatlist = tL_inputChatlistDialogFilter3;
                            tL_inputChatlistDialogFilter3.filter_id = i;
                            tL_chatlists_joinChatlistUpdates.peers.addAll(arrayList4);
                            tL_chatlists_joinChatlistInvite = tL_chatlists_joinChatlistUpdates;
                        } else if ((chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && arrayList4.isEmpty()) {
                            hq4Var.dismiss();
                            return;
                        } else {
                            TL_chatlists.TL_chatlists_joinChatlistInvite tL_chatlists_joinChatlistInvite2 = new TL_chatlists.TL_chatlists_joinChatlistInvite();
                            tL_chatlists_joinChatlistInvite2.slug = hq4Var.O1;
                            tL_chatlists_joinChatlistInvite2.peers.addAll(arrayList4);
                            tL_chatlists_joinChatlistInvite = tL_chatlists_joinChatlistInvite2;
                        }
                        qo5 parentLayout = eVar.getParentLayout();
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
                                } else if (lastFragment instanceof gi4) {
                                    List fragmentStack = parentLayout.getFragmentStack();
                                    if (fragmentStack.size() >= 2 && (cq1.m(2, fragmentStack) instanceof FiltersSetupActivity)) {
                                        lastFragment.finishFragment();
                                        undoView = ((FiltersSetupActivity) cq1.m(2, fragmentStack)).d0();
                                    }
                                }
                                UndoView undoView2 = undoView;
                                if (undoView2 == null) {
                                    hq4Var.c2.a(true);
                                    hq4Var.q2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new co0(hq4Var, lastFragment, arrayList4, (byte) 26));
                                    return;
                                }
                                ArrayList arrayList5 = new ArrayList();
                                for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                                    arrayList5.add(Long.valueOf(uh3.m((TLRPC.InputPeer) arrayList4.get(i4))));
                                }
                                yg7 messagesController = eVar.getMessagesController();
                                ArrayList arrayList6 = messagesController.I0;
                                messagesController.H0 = new ArrayList(messagesController.G0);
                                int i5 = 0;
                                while (i5 < messagesController.H0.size()) {
                                    if (((eg7) messagesController.H0.get(i5)).a == i) {
                                        messagesController.H0.remove(i5);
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
                                Pair pair = new Pair(new u84(messagesController, i, z3, (byte) 2), new wgc((byte) 28, messagesController, z3));
                                undoView2.k(0L, 88, hq4Var.T1, Integer.valueOf(arrayList4.size()), new oh4((byte) 5, hq4Var, pair, tL_chatlists_joinChatlistInvite), (Runnable) pair.second);
                                hq4Var.r2 = true;
                                hq4Var.dismiss();
                                eVar.getMessagesController().i2(i);
                                return;
                            }
                            return;
                        } else if (parentLayout != null) {
                            ty1 ty1Var = new ty1(hq4Var, arrayList4, (byte) 22);
                            if (tL_chatlists_chatlistUpdates != null) {
                                zp4Var = new zp4(ty1Var, parentLayout);
                            } else {
                                zp4Var = new zp4(parentLayout, ty1Var);
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < arrayList4.size()) {
                                    if (!hq4Var.Y1.contains(Long.valueOf(uh3.m((TLRPC.InputPeer) arrayList4.get(i6))))) {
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
                            hq4Var.c2.a(true);
                            hq4Var.q2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new py3(hq4Var, zp4Var, (byte) 5));
                            return;
                        } else {
                            return;
                        }
                    }
                }
                return;
            case 20:
                it4 it4Var = (it4) obj;
                ArrayList arrayList7 = it4Var.H;
                if (it4Var.e()) {
                    ht4 ht4Var = it4Var.J;
                    if (ht4Var != null && (yk3Var = ((vk3) ht4Var).a.D0) != null) {
                        yk3Var.Q(false);
                    }
                    for (int i7 = 0; i7 < arrayList7.size(); i7++) {
                        if (it4Var.J != null && ((jk4) arrayList7.get(i7)).h) {
                            ((vk3) it4Var.J).a((jk4) arrayList7.get(i7));
                        }
                    }
                    it4Var.d();
                    return;
                }
                Runnable runnable2 = it4Var.E;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                } else {
                    it4Var.r.getText().clear();
                    return;
                }
            case 21:
                ((f62) obj).run();
                return;
            case 22:
                ((f62) obj).run();
                return;
            case 23:
                ((az4) ((zy4) obj)).r.dismiss();
                return;
            case 24:
                wz4 wz4Var = (wz4) obj;
                TextView textView = wz4Var.p1;
                by5 I = by5.I(wz4Var.c, wz4Var.H0, textView);
                int[] iArr = wz4.C1;
                for (int i8 = 0; i8 < 6; i8++) {
                    int i9 = iArr[i8];
                    if (i9 == wz4Var.x1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    I.h(new en3(wz4Var, i9, (byte) 11), of6.G(i9 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                I.Y(5);
                wz4Var.w0(textView, I, true);
                return;
            case 25:
                j05 j05Var = (j05) obj;
                LinkedHashMap linkedHashMap = j05Var.V1;
                if (!linkedHashMap.isEmpty()) {
                    ArrayList arrayList8 = new ArrayList(linkedHashMap.values());
                    j05Var.dismiss();
                    j05Var.Q1.c.a(arrayList8);
                    return;
                }
                return;
            case 26:
                j15 j15Var = (j15) obj;
                j15Var.y0();
                j15Var.dismiss();
                return;
            case 27:
                ((pc5) obj).dismiss();
                return;
            case 28:
                ee5 ee5Var = (ee5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().stopScreenCapture();
                }
                ee5Var.O.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(180L).start();
                return;
            default:
                ((le5) obj).f(false);
                return;
        }
    }
}
