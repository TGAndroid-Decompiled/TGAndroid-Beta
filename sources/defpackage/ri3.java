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
public final class ri3 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public ri3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        hi3 hi3Var;
        TL_chatlists.TL_chatlists_joinChatlistInvite tL_chatlists_joinChatlistInvite;
        hp4 hp4Var;
        fk3 fk3Var;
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
                jl3 jl3Var = (jl3) obj;
                fg7.s1(jl3Var.G).s.clear();
                fg7.e1().edit().remove("installReferer").commit();
                jl3Var.f();
                return;
            case 2:
                u69 u69Var = ((wl3) obj).f;
                if (!u69Var.b()) {
                    u69Var.setProgress(0.0f);
                    u69Var.d();
                    return;
                }
                return;
            case 3:
                ((om3) obj).run();
                return;
            case 4:
                ((nr3) obj).a();
                return;
            case 5:
                ((uz3) obj).C0();
                return;
            case 6:
                Runnable runnable = ((g04) obj).R;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 7:
                h24 h24Var = (h24) obj;
                x34 x34Var = h24Var.G;
                ArrayList arrayList = x34Var.o1;
                if (arrayList != null && !arrayList.isEmpty() && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null) {
                    fg7.s1(x34Var.d1).Z3.edit().putLong("emoji_featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                    h24 h24Var2 = x34Var.S;
                    if (h24Var2 != null) {
                        h24Var2.q(1, 3);
                    }
                    c24 c24Var = x34Var.J;
                    if (c24Var != null) {
                        c24Var.p(x34Var.getEmojipacks());
                    }
                    h24Var.H();
                    return;
                }
                return;
            case 8:
                oa4 oa4Var = (oa4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = oa4Var.getStickerSet();
                x34 x34Var2 = ((s34) obj).R;
                LongSparseArray longSparseArray = x34Var2.z1;
                LongSparseArray longSparseArray2 = x34Var2.A1;
                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                    if (oa4Var.r) {
                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                        x34Var2.u1.i(oa4Var.getStickerSet());
                        return;
                    }
                    oa4Var.b(true, true);
                    longSparseArray.put(stickerSet.set.id, stickerSet);
                    x34Var2.u1.q(oa4Var.getStickerSet());
                    return;
                }
                return;
            case 9:
                ((xg5) obj).dismiss();
                return;
            case 10:
                ((kb0) obj).y0();
                return;
            case 11:
                ((yg4) obj).T0();
                return;
            case 12:
                ((yg4) ((yc) obj).b).dismiss();
                return;
            case 13:
                u69 u69Var2 = (u69) ((yc) obj).b;
                if (!u69Var2.b()) {
                    u69Var2.setProgress(0.0f);
                    u69Var2.d();
                    return;
                }
                return;
            case 14:
                ((gh4) obj).c();
                return;
            case 15:
                gi4 gi4Var = (gi4) ((uo0) obj).e;
                if (gi4Var.B0 && (hi3Var = gi4Var.E0) != null) {
                    hi3Var.run();
                    return;
                }
                return;
            case 16:
                fj4 fj4Var = (fj4) obj;
                be6 be6Var = fj4Var.s;
                if ((!fj4Var.r || be6Var.c()) && fj4Var.y != null) {
                    fj4Var.r = true;
                    be6Var.b = -1L;
                    be6Var.c = -1L;
                    fj4Var.n.invalidate();
                    yg4.V0(fj4Var.I, fj4Var.y, new px3(fj4Var, (byte) 27));
                    return;
                }
                return;
            case 17:
                u69 u69Var3 = ((gj4) obj).a;
                if (!u69Var3.b()) {
                    u69Var3.setProgress(0.0f);
                    u69Var3.d();
                    return;
                }
                return;
            case 18:
                final jj4 jj4Var = (jj4) obj;
                fj4 fj4Var2 = (fj4) view.getParent();
                final lf7 currentFilter = fj4Var2.getCurrentFilter();
                FiltersSetupActivity filtersSetupActivity = jj4Var.e;
                ix5 K = ix5.K(filtersSetupActivity, fj4Var2);
                K.b(2131232124, ve6.M0(2131750736, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        lf7 lf7Var = currentFilter;
                        jj4 jj4Var2 = jj4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = lf7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = jj4Var2.e;
                                if (z2) {
                                    Context context = jj4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new p76(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new mh4(lf7Var, null));
                                return;
                            default:
                                boolean c = lf7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = jj4Var2.e;
                                if (c) {
                                    pp4.W0(filtersSetupActivity3, lf7Var.a, new dl3(jj4Var2, (byte) 8));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M0 = ve6.M0(2131750747, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                hdVar.U = ve6.M0(2131750746, null);
                                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                                alertDialog$Builder.j(ve6.M0(2131751555, null), new d54(jj4Var2, lf7Var, (byte) 3));
                                filtersSetupActivity3.showDialog(hdVar);
                                TextView textView = (TextView) hdVar.c(-1);
                                if (textView != null) {
                                    aub.X(textView, ctb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                K.b(2131232116, ve6.M0(2131750744, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        lf7 lf7Var = currentFilter;
                        jj4 jj4Var2 = jj4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = lf7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = jj4Var2.e;
                                if (z2) {
                                    Context context = jj4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new p76(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new mh4(lf7Var, null));
                                return;
                            default:
                                boolean c = lf7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = jj4Var2.e;
                                if (c) {
                                    pp4.W0(filtersSetupActivity3, lf7Var.a, new dl3(jj4Var2, (byte) 8));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M0 = ve6.M0(2131750747, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                hdVar.U = ve6.M0(2131750746, null);
                                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                                alertDialog$Builder.j(ve6.M0(2131751555, null), new d54(jj4Var2, lf7Var, (byte) 3));
                                filtersSetupActivity3.showDialog(hdVar);
                                TextView textView = (TextView) hdVar.c(-1);
                                if (textView != null) {
                                    aub.X(textView, ctb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, true);
                if (ve6.a0) {
                    K.i = (byte) 3;
                }
                K.Z(filtersSetupActivity.a.Z0(fj4Var2, false));
                K.c0();
                return;
            case 19:
                pp4 pp4Var = (pp4) obj;
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = pp4Var.R1;
                TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = pp4Var.Q1;
                ArrayList arrayList2 = pp4Var.Z1;
                boolean z2 = pp4Var.S1;
                ArrayList arrayList3 = pp4Var.X1;
                int i = pp4Var.P1;
                e eVar = pp4Var.n1;
                lp4 lp4Var = pp4Var.c2;
                if (lp4Var == null || !lp4Var.r) {
                    if (arrayList3 == null) {
                        pp4Var.dismiss();
                        return;
                    } else if (arrayList3.isEmpty() && !z2) {
                        pp4Var.dismiss();
                        return;
                    } else if (arrayList2.isEmpty() && (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite)) {
                        lp4 lp4Var2 = pp4Var.c2;
                        int i2 = -pp4Var.t2;
                        pp4Var.t2 = i2;
                        gl.B3(i2, lp4Var2, null);
                        jx0.APP_ERROR.a();
                        return;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                            long n = bh3.n((TLRPC.Peer) arrayList3.get(i3));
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
                                pp4Var.dismiss();
                                return;
                            }
                            TL_chatlists.TL_chatlists_joinChatlistUpdates tL_chatlists_joinChatlistUpdates = new TL_chatlists.TL_chatlists_joinChatlistUpdates();
                            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter3 = new TL_chatlists.TL_inputChatlistDialogFilter();
                            tL_chatlists_joinChatlistUpdates.chatlist = tL_inputChatlistDialogFilter3;
                            tL_inputChatlistDialogFilter3.filter_id = i;
                            tL_chatlists_joinChatlistUpdates.peers.addAll(arrayList4);
                            tL_chatlists_joinChatlistInvite = tL_chatlists_joinChatlistUpdates;
                        } else if ((chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && arrayList4.isEmpty()) {
                            pp4Var.dismiss();
                            return;
                        } else {
                            TL_chatlists.TL_chatlists_joinChatlistInvite tL_chatlists_joinChatlistInvite2 = new TL_chatlists.TL_chatlists_joinChatlistInvite();
                            tL_chatlists_joinChatlistInvite2.slug = pp4Var.O1;
                            tL_chatlists_joinChatlistInvite2.peers.addAll(arrayList4);
                            tL_chatlists_joinChatlistInvite = tL_chatlists_joinChatlistInvite2;
                        }
                        xn5 parentLayout = eVar.getParentLayout();
                        if (z2) {
                            if (parentLayout != null) {
                                e lastFragment = parentLayout.getLastFragment();
                                if (lastFragment instanceof ov1) {
                                    ov1 ov1Var = (ov1) lastFragment;
                                    ov1Var.h6();
                                    undoView = ov1Var.N3;
                                } else if (lastFragment instanceof yk3) {
                                    undoView = ((yk3) lastFragment).v3();
                                } else if (lastFragment instanceof FiltersSetupActivity) {
                                    undoView = ((FiltersSetupActivity) lastFragment).c0();
                                } else if (lastFragment instanceof mh4) {
                                    List fragmentStack = parentLayout.getFragmentStack();
                                    if (fragmentStack.size() >= 2 && (pp1.m(2, fragmentStack) instanceof FiltersSetupActivity)) {
                                        lastFragment.finishFragment();
                                        undoView = ((FiltersSetupActivity) pp1.m(2, fragmentStack)).c0();
                                    }
                                }
                                UndoView undoView2 = undoView;
                                if (undoView2 == null) {
                                    pp4Var.c2.a(true);
                                    pp4Var.q2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new qn0(pp4Var, lastFragment, arrayList4, (byte) 26));
                                    return;
                                }
                                ArrayList arrayList5 = new ArrayList();
                                for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                                    arrayList5.add(Long.valueOf(bh3.m((TLRPC.InputPeer) arrayList4.get(i4))));
                                }
                                fg7 messagesController = eVar.getMessagesController();
                                ArrayList arrayList6 = messagesController.I0;
                                messagesController.H0 = new ArrayList(messagesController.G0);
                                int i5 = 0;
                                while (i5 < messagesController.H0.size()) {
                                    if (((lf7) messagesController.H0.get(i5)).a == i) {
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
                                Pair pair = new Pair(new a84(messagesController, i, z3, (byte) 2), new agc((byte) 28, messagesController, z3));
                                undoView2.k(0L, 88, pp4Var.T1, Integer.valueOf(arrayList4.size()), new ug4((byte) 5, pp4Var, pair, tL_chatlists_joinChatlistInvite), (Runnable) pair.second);
                                pp4Var.r2 = true;
                                pp4Var.dismiss();
                                eVar.getMessagesController().i2(i);
                                return;
                            }
                            return;
                        } else if (parentLayout != null) {
                            gy1 gy1Var = new gy1(pp4Var, arrayList4, (byte) 22);
                            if (tL_chatlists_chatlistUpdates != null) {
                                hp4Var = new hp4(gy1Var, parentLayout);
                            } else {
                                hp4Var = new hp4(parentLayout, gy1Var);
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < arrayList4.size()) {
                                    if (!pp4Var.Y1.contains(Long.valueOf(bh3.m((TLRPC.InputPeer) arrayList4.get(i6))))) {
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
                            pp4Var.c2.a(true);
                            pp4Var.q2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new wx3(pp4Var, hp4Var, (byte) 5));
                            return;
                        } else {
                            return;
                        }
                    }
                }
                return;
            case 20:
                qs4 qs4Var = (qs4) obj;
                ArrayList arrayList7 = qs4Var.H;
                if (qs4Var.e()) {
                    ps4 ps4Var = qs4Var.J;
                    if (ps4Var != null && (fk3Var = ((ck3) ps4Var).a.D0) != null) {
                        fk3Var.R(false);
                    }
                    for (int i7 = 0; i7 < arrayList7.size(); i7++) {
                        if (qs4Var.J != null && ((qj4) arrayList7.get(i7)).h) {
                            ((ck3) qs4Var.J).a((qj4) arrayList7.get(i7));
                        }
                    }
                    qs4Var.d();
                    return;
                }
                Runnable runnable2 = qs4Var.E;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                } else {
                    qs4Var.r.getText().clear();
                    return;
                }
            case 21:
                ((s52) obj).run();
                return;
            case 22:
                ((s52) obj).run();
                return;
            case 23:
                ((hy4) ((gy4) obj)).r.dismiss();
                return;
            case 24:
                dz4 dz4Var = (dz4) obj;
                TextView textView = dz4Var.p1;
                ix5 I = ix5.I(dz4Var.c, dz4Var.H0, textView);
                int[] iArr = dz4.C1;
                for (int i8 = 0; i8 < 6; i8++) {
                    int i9 = iArr[i8];
                    if (i9 == dz4Var.x1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    I.h(new lm3(dz4Var, i9, (byte) 10), ve6.G(i9 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                I.Y(5);
                dz4Var.w0(textView, I, true);
                return;
            case 25:
                qz4 qz4Var = (qz4) obj;
                LinkedHashMap linkedHashMap = qz4Var.V1;
                if (!linkedHashMap.isEmpty()) {
                    ArrayList arrayList8 = new ArrayList(linkedHashMap.values());
                    qz4Var.dismiss();
                    qz4Var.Q1.c.a(arrayList8);
                    return;
                }
                return;
            case 26:
                q05 q05Var = (q05) obj;
                q05Var.y0();
                q05Var.dismiss();
                return;
            case 27:
                ((wb5) obj).dismiss();
                return;
            case 28:
                ld5 ld5Var = (ld5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().stopScreenCapture();
                }
                ld5Var.O.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(180L).start();
                return;
            default:
                ((sd5) obj).f(false);
                return;
        }
    }
}
