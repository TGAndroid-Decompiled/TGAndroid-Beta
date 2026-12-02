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
        aq4 aq4Var;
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
                zg7.s1(cm3Var.G).s.clear();
                zg7.e1().edit().remove("installReferer").commit();
                cm3Var.f();
                return;
            case 2:
                o79 o79Var = ((pm3) obj).f;
                if (!o79Var.b()) {
                    o79Var.setProgress(0.0f);
                    o79Var.d();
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
                    zg7.s1(r44Var.d1).Z3.edit().putLong("emoji_featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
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
                ib4 ib4Var = (ib4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = ib4Var.getStickerSet();
                r44 r44Var2 = ((m44) obj).R;
                LongSparseArray longSparseArray = r44Var2.z1;
                LongSparseArray longSparseArray2 = r44Var2.A1;
                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                    if (ib4Var.r) {
                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                        r44Var2.u1.i(ib4Var.getStickerSet());
                        return;
                    }
                    ib4Var.b(true, true);
                    longSparseArray.put(stickerSet.set.id, stickerSet);
                    r44Var2.u1.q(ib4Var.getStickerSet());
                    return;
                }
                return;
            case 9:
                ((rh5) obj).dismiss();
                return;
            case 10:
                ((xb0) obj).y0();
                return;
            case 11:
                ((th4) obj).T0();
                return;
            case 12:
                ((th4) ((gd) obj).b).dismiss();
                return;
            case 13:
                o79 o79Var2 = (o79) ((gd) obj).b;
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
                aj4 aj4Var = (aj4) ((gp0) obj).e;
                if (aj4Var.B0 && (aj3Var = aj4Var.E0) != null) {
                    aj3Var.run();
                    return;
                }
                return;
            case 16:
                zj4 zj4Var = (zj4) obj;
                ve6 ve6Var = zj4Var.s;
                if ((!zj4Var.r || ve6Var.c()) && zj4Var.y != null) {
                    zj4Var.r = true;
                    ve6Var.b = -1L;
                    ve6Var.c = -1L;
                    zj4Var.n.invalidate();
                    th4.V0(zj4Var.I, zj4Var.y, new xx3(zj4Var, (byte) 28));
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
                final fg7 currentFilter = zj4Var2.getCurrentFilter();
                FiltersSetupActivity filtersSetupActivity = dk4Var.e;
                cy5 K = cy5.K(filtersSetupActivity, zj4Var2);
                K.b(2131232124, pf6.M0(2131750736, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        fg7 fg7Var = currentFilter;
                        dk4 dk4Var2 = dk4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = fg7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = dk4Var2.e;
                                if (z2) {
                                    Context context = dk4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new j86(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new hi4(fg7Var, null));
                                return;
                            default:
                                boolean c = fg7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = dk4Var2.e;
                                if (c) {
                                    iq4.W0(filtersSetupActivity3, fg7Var.a, new wl3(dk4Var2, (byte) 8));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M0 = pf6.M0(2131750747, null);
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.S = M0;
                                pdVar.U = pf6.M0(2131750746, null);
                                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                                alertDialog$Builder.j(pf6.M0(2131751555, null), new x54(dk4Var2, fg7Var, (byte) 3));
                                filtersSetupActivity3.showDialog(pdVar);
                                TextView textView = (TextView) pdVar.c(-1);
                                if (textView != null) {
                                    vub.X(textView, xtb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                K.b(2131232116, pf6.M0(2131750744, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        fg7 fg7Var = currentFilter;
                        dk4 dk4Var2 = dk4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = fg7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = dk4Var2.e;
                                if (z2) {
                                    Context context = dk4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new j86(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new hi4(fg7Var, null));
                                return;
                            default:
                                boolean c = fg7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = dk4Var2.e;
                                if (c) {
                                    iq4.W0(filtersSetupActivity3, fg7Var.a, new wl3(dk4Var2, (byte) 8));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M0 = pf6.M0(2131750747, null);
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.S = M0;
                                pdVar.U = pf6.M0(2131750746, null);
                                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                                alertDialog$Builder.j(pf6.M0(2131751555, null), new x54(dk4Var2, fg7Var, (byte) 3));
                                filtersSetupActivity3.showDialog(pdVar);
                                TextView textView = (TextView) pdVar.c(-1);
                                if (textView != null) {
                                    vub.X(textView, xtb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, true);
                if (pf6.a0) {
                    K.i = (byte) 3;
                }
                K.Z(filtersSetupActivity.a.Z0(zj4Var2, false));
                K.c0();
                return;
            case 19:
                iq4 iq4Var = (iq4) obj;
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = iq4Var.R1;
                TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = iq4Var.Q1;
                ArrayList arrayList2 = iq4Var.Z1;
                boolean z2 = iq4Var.S1;
                ArrayList arrayList3 = iq4Var.X1;
                int i = iq4Var.P1;
                e eVar = iq4Var.n1;
                eq4 eq4Var = iq4Var.c2;
                if (eq4Var == null || !eq4Var.r) {
                    if (arrayList3 == null) {
                        iq4Var.dismiss();
                        return;
                    } else if (arrayList3.isEmpty() && !z2) {
                        iq4Var.dismiss();
                        return;
                    } else if (arrayList2.isEmpty() && (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite)) {
                        eq4 eq4Var2 = iq4Var.c2;
                        int i2 = -iq4Var.t2;
                        iq4Var.t2 = i2;
                        ol.B3(i2, eq4Var2, null);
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
                                iq4Var.dismiss();
                                return;
                            }
                            TL_chatlists.TL_chatlists_joinChatlistUpdates tL_chatlists_joinChatlistUpdates = new TL_chatlists.TL_chatlists_joinChatlistUpdates();
                            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter3 = new TL_chatlists.TL_inputChatlistDialogFilter();
                            tL_chatlists_joinChatlistUpdates.chatlist = tL_inputChatlistDialogFilter3;
                            tL_inputChatlistDialogFilter3.filter_id = i;
                            tL_chatlists_joinChatlistUpdates.peers.addAll(arrayList4);
                            tL_chatlists_joinChatlistInvite = tL_chatlists_joinChatlistUpdates;
                        } else if ((chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && arrayList4.isEmpty()) {
                            iq4Var.dismiss();
                            return;
                        } else {
                            TL_chatlists.TL_chatlists_joinChatlistInvite tL_chatlists_joinChatlistInvite2 = new TL_chatlists.TL_chatlists_joinChatlistInvite();
                            tL_chatlists_joinChatlistInvite2.slug = iq4Var.O1;
                            tL_chatlists_joinChatlistInvite2.peers.addAll(arrayList4);
                            tL_chatlists_joinChatlistInvite = tL_chatlists_joinChatlistInvite2;
                        }
                        ro5 parentLayout = eVar.getParentLayout();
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
                                } else if (lastFragment instanceof hi4) {
                                    List fragmentStack = parentLayout.getFragmentStack();
                                    if (fragmentStack.size() >= 2 && (cq1.m(2, fragmentStack) instanceof FiltersSetupActivity)) {
                                        lastFragment.finishFragment();
                                        undoView = ((FiltersSetupActivity) cq1.m(2, fragmentStack)).d0();
                                    }
                                }
                                UndoView undoView2 = undoView;
                                if (undoView2 == null) {
                                    iq4Var.c2.a(true);
                                    iq4Var.q2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new co0(iq4Var, lastFragment, arrayList4, (byte) 26));
                                    return;
                                }
                                ArrayList arrayList5 = new ArrayList();
                                for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                                    arrayList5.add(Long.valueOf(uh3.m((TLRPC.InputPeer) arrayList4.get(i4))));
                                }
                                zg7 messagesController = eVar.getMessagesController();
                                ArrayList arrayList6 = messagesController.I0;
                                messagesController.H0 = new ArrayList(messagesController.G0);
                                int i5 = 0;
                                while (i5 < messagesController.H0.size()) {
                                    if (((fg7) messagesController.H0.get(i5)).a == i) {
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
                                Pair pair = new Pair(new u84(messagesController, i, z3, (byte) 2), new xgc((byte) 28, messagesController, z3));
                                undoView2.k(0L, 88, iq4Var.T1, Integer.valueOf(arrayList4.size()), new ph4((byte) 5, iq4Var, pair, tL_chatlists_joinChatlistInvite), (Runnable) pair.second);
                                iq4Var.r2 = true;
                                iq4Var.dismiss();
                                eVar.getMessagesController().i2(i);
                                return;
                            }
                            return;
                        } else if (parentLayout != null) {
                            ty1 ty1Var = new ty1(iq4Var, arrayList4, (byte) 22);
                            if (tL_chatlists_chatlistUpdates != null) {
                                aq4Var = new aq4(ty1Var, parentLayout);
                            } else {
                                aq4Var = new aq4(parentLayout, ty1Var);
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < arrayList4.size()) {
                                    if (!iq4Var.Y1.contains(Long.valueOf(uh3.m((TLRPC.InputPeer) arrayList4.get(i6))))) {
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
                            iq4Var.c2.a(true);
                            iq4Var.q2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new py3(iq4Var, aq4Var, (byte) 5));
                            return;
                        } else {
                            return;
                        }
                    }
                }
                return;
            case 20:
                jt4 jt4Var = (jt4) obj;
                ArrayList arrayList7 = jt4Var.H;
                if (jt4Var.e()) {
                    it4 it4Var = jt4Var.J;
                    if (it4Var != null && (yk3Var = ((vk3) it4Var).a.D0) != null) {
                        yk3Var.Q(false);
                    }
                    for (int i7 = 0; i7 < arrayList7.size(); i7++) {
                        if (jt4Var.J != null && ((kk4) arrayList7.get(i7)).h) {
                            ((vk3) jt4Var.J).a((kk4) arrayList7.get(i7));
                        }
                    }
                    jt4Var.d();
                    return;
                }
                Runnable runnable2 = jt4Var.E;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                } else {
                    jt4Var.r.getText().clear();
                    return;
                }
            case 21:
                ((f62) obj).run();
                return;
            case 22:
                ((f62) obj).run();
                return;
            case 23:
                ((bz4) ((az4) obj)).r.dismiss();
                return;
            case 24:
                xz4 xz4Var = (xz4) obj;
                TextView textView = xz4Var.p1;
                cy5 I = cy5.I(xz4Var.c, xz4Var.H0, textView);
                int[] iArr = xz4.C1;
                for (int i8 = 0; i8 < 6; i8++) {
                    int i9 = iArr[i8];
                    if (i9 == xz4Var.x1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    I.h(new en3(xz4Var, i9, (byte) 11), pf6.G(i9 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                I.Y(5);
                xz4Var.w0(textView, I, true);
                return;
            case 25:
                k05 k05Var = (k05) obj;
                LinkedHashMap linkedHashMap = k05Var.V1;
                if (!linkedHashMap.isEmpty()) {
                    ArrayList arrayList8 = new ArrayList(linkedHashMap.values());
                    k05Var.dismiss();
                    k05Var.Q1.c.a(arrayList8);
                    return;
                }
                return;
            case 26:
                k15 k15Var = (k15) obj;
                k15Var.y0();
                k15Var.dismiss();
                return;
            case 27:
                ((qc5) obj).dismiss();
                return;
            case 28:
                fe5 fe5Var = (fe5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().stopScreenCapture();
                }
                fe5Var.O.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(180L).start();
                return;
            default:
                ((me5) obj).f(false);
                return;
        }
    }
}
