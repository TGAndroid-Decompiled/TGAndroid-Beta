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
public final class jg3 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public jg3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        ki3 ki3Var;
        TL_chatlists.TL_chatlists_joinChatlistInvite tL_chatlists_joinChatlistInvite;
        ko4 ko4Var;
        hk3 hk3Var;
        boolean z;
        byte b = this.a;
        UndoView undoView = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                final mg3 mg3Var = (mg3) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mg3Var.getContext());
                String M0 = nd6.M0(2131752031, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = nd6.M0(2131752029, null);
                alertDialog$Builder.g(nd6.M0(2131752538, null), new fe() {
                    @Override
                    public final void v(ie ieVar2, int i) {
                        byte b2 = r2;
                        mg3 mg3Var2 = mg3Var;
                        switch (b2) {
                            case 0:
                                mg3Var2.dismiss();
                                return;
                            default:
                                mg3Var2.dismiss();
                                si2 si2Var = mg3Var2.U1;
                                ((z71) si2Var.c).f0(mg3Var2.T1, mg3Var2.W1, mg3Var2.b2);
                                return;
                        }
                    }
                });
                alertDialog$Builder.j(nd6.M0(2131752034, null), new fe() {
                    @Override
                    public final void v(ie ieVar2, int i) {
                        byte b2 = r2;
                        mg3 mg3Var2 = mg3Var;
                        switch (b2) {
                            case 0:
                                mg3Var2.dismiss();
                                return;
                            default:
                                mg3Var2.dismiss();
                                si2 si2Var = mg3Var2.U1;
                                ((z71) si2Var.c).f0(mg3Var2.T1, mg3Var2.W1, mg3Var2.b2);
                                return;
                        }
                    }
                });
                ieVar.show();
                ieVar.h();
                return;
            case 1:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj)[0];
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                    return;
                }
                return;
            case 2:
                ml3 ml3Var = (ml3) obj;
                ye7.t1(ml3Var.G).s.clear();
                ye7.f1().edit().remove("installReferer").commit();
                ml3Var.f();
                return;
            case 3:
                t49 t49Var = ((zl3) obj).f;
                if (!t49Var.b()) {
                    t49Var.setProgress(0.0f);
                    t49Var.d();
                    return;
                }
                return;
            case 4:
                ((ke3) obj).run();
                return;
            case 5:
                ((mr3) obj).a();
                return;
            case 6:
                ((qz3) obj).I0();
                return;
            case 7:
                Runnable runnable = ((c04) obj).R;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 8:
                d24 d24Var = (d24) obj;
                t34 t34Var = d24Var.G;
                ArrayList arrayList = t34Var.o1;
                if (arrayList != null && !arrayList.isEmpty() && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null) {
                    ye7.t1(t34Var.d1).Z3.edit().putLong("emoji_featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                    d24 d24Var2 = t34Var.S;
                    if (d24Var2 != null) {
                        d24Var2.q(1, 3);
                    }
                    y14 y14Var = t34Var.J;
                    if (y14Var != null) {
                        y14Var.p(t34Var.getEmojipacks());
                    }
                    d24Var.H();
                    return;
                }
                return;
            case 9:
                ka4 ka4Var = (ka4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = ka4Var.getStickerSet();
                t34 t34Var2 = ((o34) obj).R;
                LongSparseArray longSparseArray = t34Var2.z1;
                LongSparseArray longSparseArray2 = t34Var2.A1;
                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                    if (ka4Var.r) {
                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                        t34Var2.u1.i(ka4Var.getStickerSet());
                        return;
                    }
                    ka4Var.b(true, true);
                    longSparseArray.put(stickerSet.set.id, stickerSet);
                    t34Var2.u1.q(ka4Var.getStickerSet());
                    return;
                }
                return;
            case 10:
                ((qf5) obj).dismiss();
                return;
            case 11:
                ((ac0) obj).E0();
                return;
            case 12:
                ((eg4) obj).Z0();
                return;
            case 13:
                ((eg4) ((zd) obj).b).dismiss();
                return;
            case 14:
                t49 t49Var2 = (t49) ((zd) obj).b;
                if (!t49Var2.b()) {
                    t49Var2.setProgress(0.0f);
                    t49Var2.d();
                    return;
                }
                return;
            case 15:
                ((lg4) obj).c();
                return;
            case 16:
                kh4 kh4Var = (kh4) ((jp0) obj).e;
                if (kh4Var.B0 && (ki3Var = kh4Var.E0) != null) {
                    ki3Var.run();
                    return;
                }
                return;
            case 17:
                ji4 ji4Var = (ji4) obj;
                uc6 uc6Var = ji4Var.s;
                if ((!ji4Var.r || uc6Var.c()) && ji4Var.y != null) {
                    ji4Var.r = true;
                    uc6Var.b = -1L;
                    uc6Var.c = -1L;
                    ji4Var.n.invalidate();
                    eg4.b1(ji4Var.I, ji4Var.y, new zw3(ji4Var, (byte) 29));
                    return;
                }
                return;
            case 18:
                t49 t49Var3 = ((ki4) obj).a;
                if (!t49Var3.b()) {
                    t49Var3.setProgress(0.0f);
                    t49Var3.d();
                    return;
                }
                return;
            case 19:
                final ni4 ni4Var = (ni4) obj;
                ji4 ji4Var2 = (ji4) view.getParent();
                final ee7 currentFilter = ji4Var2.getCurrentFilter();
                FiltersSetupActivity filtersSetupActivity = ni4Var.e;
                bw5 I = bw5.I(filtersSetupActivity, ji4Var2);
                I.b(2131232122, nd6.M0(2131750712, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        ee7 ee7Var = currentFilter;
                        ni4 ni4Var2 = ni4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = ee7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = ni4Var2.e;
                                if (z2) {
                                    Context context = ni4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new j66(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new rg4(ee7Var, null));
                                return;
                            default:
                                boolean c = ee7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = ni4Var2.e;
                                if (c) {
                                    so4.c1(filtersSetupActivity3, ee7Var.a, new gl3(ni4Var2, (byte) 8));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M02 = nd6.M0(2131750723, null);
                                ie ieVar2 = alertDialog$Builder2.a;
                                ieVar2.S = M02;
                                ieVar2.U = nd6.M0(2131750722, null);
                                alertDialog$Builder2.g(nd6.M0(2131752538, null), null);
                                alertDialog$Builder2.j(nd6.M0(2131751531, null), new z44(ni4Var2, ee7Var, (byte) 3));
                                filtersSetupActivity3.showDialog(ieVar2);
                                TextView textView = (TextView) ieVar2.c(-1);
                                if (textView != null) {
                                    asb.X(textView, brb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                I.b(2131232114, nd6.M0(2131750720, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        ee7 ee7Var = currentFilter;
                        ni4 ni4Var2 = ni4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = ee7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = ni4Var2.e;
                                if (z2) {
                                    Context context = ni4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new j66(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new rg4(ee7Var, null));
                                return;
                            default:
                                boolean c = ee7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = ni4Var2.e;
                                if (c) {
                                    so4.c1(filtersSetupActivity3, ee7Var.a, new gl3(ni4Var2, (byte) 8));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M02 = nd6.M0(2131750723, null);
                                ie ieVar2 = alertDialog$Builder2.a;
                                ieVar2.S = M02;
                                ieVar2.U = nd6.M0(2131750722, null);
                                alertDialog$Builder2.g(nd6.M0(2131752538, null), null);
                                alertDialog$Builder2.j(nd6.M0(2131751531, null), new z44(ni4Var2, ee7Var, (byte) 3));
                                filtersSetupActivity3.showDialog(ieVar2);
                                TextView textView = (TextView) ieVar2.c(-1);
                                if (textView != null) {
                                    asb.X(textView, brb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, true);
                if (nd6.a0) {
                    I.i = (byte) 3;
                }
                I.X(filtersSetupActivity.a.X0(ji4Var2, false));
                I.a0();
                return;
            case 20:
                so4 so4Var = (so4) obj;
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = so4Var.V1;
                TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = so4Var.U1;
                ArrayList arrayList2 = so4Var.d2;
                boolean z2 = so4Var.W1;
                ArrayList arrayList3 = so4Var.b2;
                int i = so4Var.T1;
                e eVar = so4Var.r1;
                oo4 oo4Var = so4Var.g2;
                if (oo4Var == null || !oo4Var.r) {
                    if (arrayList3 == null) {
                        so4Var.dismiss();
                        return;
                    } else if (arrayList3.isEmpty() && !z2) {
                        so4Var.dismiss();
                        return;
                    } else if (arrayList2.isEmpty() && (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite)) {
                        oo4 oo4Var2 = so4Var.g2;
                        int i2 = -so4Var.x2;
                        so4Var.x2 = i2;
                        hm.A3(i2, oo4Var2, null);
                        xx0.APP_ERROR.a();
                        return;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                            long n = fh3.n((TLRPC.Peer) arrayList3.get(i3));
                            if (arrayList2.contains(Long.valueOf(n))) {
                                arrayList4.add(eVar.getMessagesController().k1(n));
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
                                eVar.getMessagesController().j2(i);
                                so4Var.dismiss();
                                return;
                            }
                            TL_chatlists.TL_chatlists_joinChatlistUpdates tL_chatlists_joinChatlistUpdates = new TL_chatlists.TL_chatlists_joinChatlistUpdates();
                            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter3 = new TL_chatlists.TL_inputChatlistDialogFilter();
                            tL_chatlists_joinChatlistUpdates.chatlist = tL_inputChatlistDialogFilter3;
                            tL_inputChatlistDialogFilter3.filter_id = i;
                            tL_chatlists_joinChatlistUpdates.peers.addAll(arrayList4);
                            tL_chatlists_joinChatlistInvite = tL_chatlists_joinChatlistUpdates;
                        } else if ((chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && arrayList4.isEmpty()) {
                            so4Var.dismiss();
                            return;
                        } else {
                            TL_chatlists.TL_chatlists_joinChatlistInvite tL_chatlists_joinChatlistInvite2 = new TL_chatlists.TL_chatlists_joinChatlistInvite();
                            tL_chatlists_joinChatlistInvite2.slug = so4Var.S1;
                            tL_chatlists_joinChatlistInvite2.peers.addAll(arrayList4);
                            tL_chatlists_joinChatlistInvite = tL_chatlists_joinChatlistInvite2;
                        }
                        qm5 parentLayout = eVar.getParentLayout();
                        if (z2) {
                            if (parentLayout != null) {
                                e lastFragment = parentLayout.getLastFragment();
                                if (lastFragment instanceof zv1) {
                                    zv1 zv1Var = (zv1) lastFragment;
                                    zv1Var.i6();
                                    undoView = zv1Var.N3;
                                } else if (lastFragment instanceof bl3) {
                                    undoView = ((bl3) lastFragment).w3();
                                } else if (lastFragment instanceof FiltersSetupActivity) {
                                    undoView = ((FiltersSetupActivity) lastFragment).d0();
                                } else if (lastFragment instanceof rg4) {
                                    List fragmentStack = parentLayout.getFragmentStack();
                                    if (fragmentStack.size() >= 2 && (bq1.m(2, fragmentStack) instanceof FiltersSetupActivity)) {
                                        lastFragment.finishFragment();
                                        undoView = ((FiltersSetupActivity) bq1.m(2, fragmentStack)).d0();
                                    }
                                }
                                UndoView undoView2 = undoView;
                                if (undoView2 == null) {
                                    so4Var.g2.a(true);
                                    so4Var.u2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new fo0(so4Var, lastFragment, arrayList4, (byte) 26));
                                    return;
                                }
                                ArrayList arrayList5 = new ArrayList();
                                for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                                    arrayList5.add(Long.valueOf(fh3.m((TLRPC.InputPeer) arrayList4.get(i4))));
                                }
                                ye7 messagesController = eVar.getMessagesController();
                                ArrayList arrayList6 = messagesController.I0;
                                messagesController.H0 = new ArrayList(messagesController.G0);
                                int i5 = 0;
                                while (i5 < messagesController.H0.size()) {
                                    if (((ee7) messagesController.H0.get(i5)).a == i) {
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
                                Pair pair = new Pair(new w74(messagesController, i, z3, (byte) 2), new zdc((byte) 28, messagesController, z3));
                                undoView2.k(0L, 88, so4Var.X1, Integer.valueOf(arrayList4.size()), new wf4((Object) so4Var, (TLObject) tL_chatlists_joinChatlistInvite, (Object) pair, (byte) 6), (Runnable) pair.second);
                                so4Var.v2 = true;
                                so4Var.dismiss();
                                eVar.getMessagesController().j2(i);
                                return;
                            }
                            return;
                        } else if (parentLayout != null) {
                            ox1 ox1Var = new ox1(so4Var, arrayList4, (byte) 23);
                            if (tL_chatlists_chatlistUpdates != null) {
                                ko4Var = new ko4(ox1Var, parentLayout);
                            } else {
                                ko4Var = new ko4(parentLayout, ox1Var);
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < arrayList4.size()) {
                                    if (!so4Var.c2.contains(Long.valueOf(fh3.m((TLRPC.InputPeer) arrayList4.get(i6))))) {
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
                            so4Var.g2.a(true);
                            so4Var.u2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new sx3(so4Var, ko4Var, (byte) 5));
                            return;
                        } else {
                            return;
                        }
                    }
                }
                return;
            case 21:
                tr4 tr4Var = (tr4) obj;
                ArrayList arrayList7 = tr4Var.H;
                if (tr4Var.e()) {
                    sr4 sr4Var = tr4Var.J;
                    if (sr4Var != null && (hk3Var = ((ek3) sr4Var).a.D0) != null) {
                        hk3Var.S(false);
                    }
                    for (int i7 = 0; i7 < arrayList7.size(); i7++) {
                        if (tr4Var.J != null && ((vi4) arrayList7.get(i7)).h) {
                            ((ek3) tr4Var.J).a((vi4) arrayList7.get(i7));
                        }
                    }
                    tr4Var.d();
                    return;
                }
                Runnable runnable2 = tr4Var.E;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                } else {
                    tr4Var.r.getText().clear();
                    return;
                }
            case 22:
                ((a62) obj).run();
                return;
            case 23:
                ((a62) obj).run();
                return;
            case 24:
                ((kx4) ((jx4) obj)).r.dismiss();
                return;
            case 25:
                hy4 hy4Var = (hy4) obj;
                TextView textView = hy4Var.t1;
                bw5 G = bw5.G(hy4Var.c, hy4Var.J0, textView);
                int[] iArr = hy4.G1;
                for (int i8 = 0; i8 < 6; i8++) {
                    int i9 = iArr[i8];
                    if (i9 == hy4Var.B1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    G.h(new om3(hy4Var, i9, (byte) 10), nd6.G(i9 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                G.W(5);
                hy4Var.C0(textView, G, true);
                return;
            case 26:
                uy4 uy4Var = (uy4) obj;
                LinkedHashMap linkedHashMap = uy4Var.Z1;
                if (!linkedHashMap.isEmpty()) {
                    ArrayList arrayList8 = new ArrayList(linkedHashMap.values());
                    uy4Var.dismiss();
                    uy4Var.U1.c.a(arrayList8);
                    return;
                }
                return;
            case 27:
                uz4 uz4Var = (uz4) obj;
                uz4Var.E0();
                uz4Var.dismiss();
                return;
            case 28:
                ((qa5) obj).dismiss();
                return;
            default:
                ec5 ec5Var = (ec5) obj;
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().stopScreenCapture();
                }
                ec5Var.O.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setDuration(180L).start();
                return;
        }
    }
}
