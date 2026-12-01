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
        gp4 gp4Var;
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
                r69 r69Var = ((wl3) obj).f;
                if (!r69Var.b()) {
                    r69Var.setProgress(0.0f);
                    r69Var.d();
                    return;
                }
                return;
            case 3:
                ((ie3) obj).run();
                return;
            case 4:
                ((mr3) obj).a();
                return;
            case 5:
                ((tz3) obj).C0();
                return;
            case 6:
                Runnable runnable = ((f04) obj).R;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 7:
                g24 g24Var = (g24) obj;
                w34 w34Var = g24Var.G;
                ArrayList arrayList = w34Var.o1;
                if (arrayList != null && !arrayList.isEmpty() && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null) {
                    fg7.s1(w34Var.d1).Z3.edit().putLong("emoji_featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                    g24 g24Var2 = w34Var.S;
                    if (g24Var2 != null) {
                        g24Var2.q(1, 3);
                    }
                    b24 b24Var = w34Var.J;
                    if (b24Var != null) {
                        b24Var.p(w34Var.getEmojipacks());
                    }
                    g24Var.H();
                    return;
                }
                return;
            case 8:
                na4 na4Var = (na4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = na4Var.getStickerSet();
                w34 w34Var2 = ((r34) obj).R;
                LongSparseArray longSparseArray = w34Var2.z1;
                LongSparseArray longSparseArray2 = w34Var2.A1;
                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                    if (na4Var.r) {
                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                        w34Var2.u1.i(na4Var.getStickerSet());
                        return;
                    }
                    na4Var.b(true, true);
                    longSparseArray.put(stickerSet.set.id, stickerSet);
                    w34Var2.u1.q(na4Var.getStickerSet());
                    return;
                }
                return;
            case 9:
                ((wg5) obj).dismiss();
                return;
            case 10:
                ((kb0) obj).y0();
                return;
            case 11:
                ((xg4) obj).T0();
                return;
            case 12:
                ((xg4) ((yc) obj).b).dismiss();
                return;
            case 13:
                r69 r69Var2 = (r69) ((yc) obj).b;
                if (!r69Var2.b()) {
                    r69Var2.setProgress(0.0f);
                    r69Var2.d();
                    return;
                }
                return;
            case 14:
                ((fh4) obj).c();
                return;
            case 15:
                fi4 fi4Var = (fi4) ((uo0) obj).e;
                if (fi4Var.B0 && (hi3Var = fi4Var.E0) != null) {
                    hi3Var.run();
                    return;
                }
                return;
            case 16:
                ej4 ej4Var = (ej4) obj;
                ae6 ae6Var = ej4Var.s;
                if ((!ej4Var.r || ae6Var.c()) && ej4Var.y != null) {
                    ej4Var.r = true;
                    ae6Var.b = -1L;
                    ae6Var.c = -1L;
                    ej4Var.n.invalidate();
                    xg4.V0(ej4Var.I, ej4Var.y, new zw3(ej4Var, (byte) 29));
                    return;
                }
                return;
            case 17:
                r69 r69Var3 = ((fj4) obj).a;
                if (!r69Var3.b()) {
                    r69Var3.setProgress(0.0f);
                    r69Var3.d();
                    return;
                }
                return;
            case 18:
                final ij4 ij4Var = (ij4) obj;
                ej4 ej4Var2 = (ej4) view.getParent();
                final lf7 currentFilter = ej4Var2.getCurrentFilter();
                FiltersSetupActivity filtersSetupActivity = ij4Var.e;
                hx5 K = hx5.K(filtersSetupActivity, ej4Var2);
                K.b(2131232124, ue6.M0(2131750736, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        lf7 lf7Var = currentFilter;
                        ij4 ij4Var2 = ij4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = lf7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = ij4Var2.e;
                                if (z2) {
                                    Context context = ij4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new o76(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new lh4(lf7Var, null));
                                return;
                            default:
                                boolean c = lf7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = ij4Var2.e;
                                if (c) {
                                    op4.W0(filtersSetupActivity3, lf7Var.a, new dl3(ij4Var2, (byte) 8));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M0 = ue6.M0(2131750747, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                hdVar.U = ue6.M0(2131750746, null);
                                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                                alertDialog$Builder.j(ue6.M0(2131751555, null), new c54(ij4Var2, lf7Var, (byte) 3));
                                filtersSetupActivity3.showDialog(hdVar);
                                TextView textView = (TextView) hdVar.c(-1);
                                if (textView != null) {
                                    xtb.X(textView, zsb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                K.b(2131232116, ue6.M0(2131750744, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        lf7 lf7Var = currentFilter;
                        ij4 ij4Var2 = ij4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = lf7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = ij4Var2.e;
                                if (z2) {
                                    Context context = ij4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new o76(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new lh4(lf7Var, null));
                                return;
                            default:
                                boolean c = lf7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = ij4Var2.e;
                                if (c) {
                                    op4.W0(filtersSetupActivity3, lf7Var.a, new dl3(ij4Var2, (byte) 8));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M0 = ue6.M0(2131750747, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                hdVar.U = ue6.M0(2131750746, null);
                                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                                alertDialog$Builder.j(ue6.M0(2131751555, null), new c54(ij4Var2, lf7Var, (byte) 3));
                                filtersSetupActivity3.showDialog(hdVar);
                                TextView textView = (TextView) hdVar.c(-1);
                                if (textView != null) {
                                    xtb.X(textView, zsb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, true);
                if (ue6.a0) {
                    K.i = (byte) 3;
                }
                K.Z(filtersSetupActivity.a.Z0(ej4Var2, false));
                K.c0();
                return;
            case 19:
                op4 op4Var = (op4) obj;
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = op4Var.R1;
                TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = op4Var.Q1;
                ArrayList arrayList2 = op4Var.Z1;
                boolean z2 = op4Var.S1;
                ArrayList arrayList3 = op4Var.X1;
                int i = op4Var.P1;
                e eVar = op4Var.n1;
                kp4 kp4Var = op4Var.c2;
                if (kp4Var == null || !kp4Var.r) {
                    if (arrayList3 == null) {
                        op4Var.dismiss();
                        return;
                    } else if (arrayList3.isEmpty() && !z2) {
                        op4Var.dismiss();
                        return;
                    } else if (arrayList2.isEmpty() && (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite)) {
                        kp4 kp4Var2 = op4Var.c2;
                        int i2 = -op4Var.t2;
                        op4Var.t2 = i2;
                        gl.B3(i2, kp4Var2, null);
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
                                op4Var.dismiss();
                                return;
                            }
                            TL_chatlists.TL_chatlists_joinChatlistUpdates tL_chatlists_joinChatlistUpdates = new TL_chatlists.TL_chatlists_joinChatlistUpdates();
                            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter3 = new TL_chatlists.TL_inputChatlistDialogFilter();
                            tL_chatlists_joinChatlistUpdates.chatlist = tL_inputChatlistDialogFilter3;
                            tL_inputChatlistDialogFilter3.filter_id = i;
                            tL_chatlists_joinChatlistUpdates.peers.addAll(arrayList4);
                            tL_chatlists_joinChatlistInvite = tL_chatlists_joinChatlistUpdates;
                        } else if ((chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && arrayList4.isEmpty()) {
                            op4Var.dismiss();
                            return;
                        } else {
                            TL_chatlists.TL_chatlists_joinChatlistInvite tL_chatlists_joinChatlistInvite2 = new TL_chatlists.TL_chatlists_joinChatlistInvite();
                            tL_chatlists_joinChatlistInvite2.slug = op4Var.O1;
                            tL_chatlists_joinChatlistInvite2.peers.addAll(arrayList4);
                            tL_chatlists_joinChatlistInvite = tL_chatlists_joinChatlistInvite2;
                        }
                        wn5 parentLayout = eVar.getParentLayout();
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
                                } else if (lastFragment instanceof lh4) {
                                    List fragmentStack = parentLayout.getFragmentStack();
                                    if (fragmentStack.size() >= 2 && (pp1.m(2, fragmentStack) instanceof FiltersSetupActivity)) {
                                        lastFragment.finishFragment();
                                        undoView = ((FiltersSetupActivity) pp1.m(2, fragmentStack)).c0();
                                    }
                                }
                                UndoView undoView2 = undoView;
                                if (undoView2 == null) {
                                    op4Var.c2.a(true);
                                    op4Var.q2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new qn0(op4Var, lastFragment, arrayList4, (byte) 26));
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
                                Pair pair = new Pair(new z74(messagesController, i, z3, (byte) 2), new xfc((byte) 28, messagesController, z3));
                                undoView2.k(0L, 88, op4Var.T1, Integer.valueOf(arrayList4.size()), new tg4((byte) 5, op4Var, pair, tL_chatlists_joinChatlistInvite), (Runnable) pair.second);
                                op4Var.r2 = true;
                                op4Var.dismiss();
                                eVar.getMessagesController().i2(i);
                                return;
                            }
                            return;
                        } else if (parentLayout != null) {
                            gy1 gy1Var = new gy1(op4Var, arrayList4, (byte) 22);
                            if (tL_chatlists_chatlistUpdates != null) {
                                gp4Var = new gp4(gy1Var, parentLayout);
                            } else {
                                gp4Var = new gp4(parentLayout, gy1Var);
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < arrayList4.size()) {
                                    if (!op4Var.Y1.contains(Long.valueOf(bh3.m((TLRPC.InputPeer) arrayList4.get(i6))))) {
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
                            op4Var.c2.a(true);
                            op4Var.q2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new vx3(op4Var, gp4Var, (byte) 5));
                            return;
                        } else {
                            return;
                        }
                    }
                }
                return;
            case 20:
                ps4 ps4Var = (ps4) obj;
                ArrayList arrayList7 = ps4Var.H;
                if (ps4Var.e()) {
                    os4 os4Var = ps4Var.J;
                    if (os4Var != null && (fk3Var = ((ck3) os4Var).a.D0) != null) {
                        fk3Var.R(false);
                    }
                    for (int i7 = 0; i7 < arrayList7.size(); i7++) {
                        if (ps4Var.J != null && ((qj4) arrayList7.get(i7)).h) {
                            ((ck3) ps4Var.J).a((qj4) arrayList7.get(i7));
                        }
                    }
                    ps4Var.d();
                    return;
                }
                Runnable runnable2 = ps4Var.E;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                } else {
                    ps4Var.r.getText().clear();
                    return;
                }
            case 21:
                ((s52) obj).run();
                return;
            case 22:
                ((s52) obj).run();
                return;
            case 23:
                ((gy4) ((fy4) obj)).r.dismiss();
                return;
            case 24:
                cz4 cz4Var = (cz4) obj;
                TextView textView = cz4Var.p1;
                hx5 I = hx5.I(cz4Var.c, cz4Var.H0, textView);
                int[] iArr = cz4.C1;
                for (int i8 = 0; i8 < 6; i8++) {
                    int i9 = iArr[i8];
                    if (i9 == cz4Var.x1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    I.h(new lm3(cz4Var, i9, (byte) 10), ue6.G(i9 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                I.Y(5);
                cz4Var.w0(textView, I, true);
                return;
            case 25:
                pz4 pz4Var = (pz4) obj;
                LinkedHashMap linkedHashMap = pz4Var.V1;
                if (!linkedHashMap.isEmpty()) {
                    ArrayList arrayList8 = new ArrayList(linkedHashMap.values());
                    pz4Var.dismiss();
                    pz4Var.Q1.c.a(arrayList8);
                    return;
                }
                return;
            case 26:
                p05 p05Var = (p05) obj;
                p05Var.y0();
                p05Var.dismiss();
                return;
            case 27:
                ((wb5) obj).dismiss();
                return;
            case 28:
                kd5 kd5Var = (kd5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().stopScreenCapture();
                }
                kd5Var.O.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(180L).start();
                return;
            default:
                ((rd5) obj).f(false);
                return;
        }
    }
}
