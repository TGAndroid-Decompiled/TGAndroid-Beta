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
        er4 er4Var;
        vl3 vl3Var;
        boolean z;
        byte b = this.a;
        UndoView undoView = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                final yh3 yh3Var = (yh3) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yh3Var.getContext());
                String M0 = hi6.M0(2131752057, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = hi6.M0(2131752055, null);
                alertDialog$Builder.g(hi6.M0(2131752564, null), new vd() {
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
                                u37 u37Var = yh3Var2.Q1;
                                ((l81) u37Var.c).g0(yh3Var2.P1, yh3Var2.S1, yh3Var2.X1);
                                return;
                        }
                    }
                });
                alertDialog$Builder.j(hi6.M0(2131752060, null), new vd() {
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
                                u37 u37Var = yh3Var2.Q1;
                                ((l81) u37Var.c).g0(yh3Var2.P1, yh3Var2.S1, yh3Var2.X1);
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
                lj7.s1(ym3Var.G).s.clear();
                lj7.e1().edit().remove("installReferer").commit();
                ym3Var.f();
                return;
            case 3:
                gb9 gb9Var = ((ln3) obj).f;
                if (!gb9Var.b()) {
                    gb9Var.setProgress(0.0f);
                    gb9Var.d();
                    return;
                }
                return;
            case 4:
                ((xf3) obj).run();
                return;
            case 5:
                ((et3) obj).a();
                return;
            case 6:
                ((l14) obj).C0();
                return;
            case 7:
                Runnable runnable = ((x14) obj).R;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 8:
                y34 y34Var = (y34) obj;
                o54 o54Var = y34Var.G;
                ArrayList arrayList = o54Var.o1;
                if (arrayList != null && !arrayList.isEmpty() && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null) {
                    lj7.s1(o54Var.d1).b4.edit().putLong("emoji_featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                    y34 y34Var2 = o54Var.S;
                    if (y34Var2 != null) {
                        y34Var2.q(1, 3);
                    }
                    t34 t34Var = o54Var.J;
                    if (t34Var != null) {
                        t34Var.p(o54Var.getEmojipacks());
                    }
                    y34Var.H();
                    return;
                }
                return;
            case 9:
                ec4 ec4Var = (ec4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = ec4Var.getStickerSet();
                o54 o54Var2 = ((j54) obj).R;
                LongSparseArray longSparseArray = o54Var2.z1;
                LongSparseArray longSparseArray2 = o54Var2.A1;
                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                    if (ec4Var.r) {
                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                        o54Var2.u1.i(ec4Var.getStickerSet());
                        return;
                    }
                    ec4Var.b(true, true);
                    longSparseArray.put(stickerSet.set.id, stickerSet);
                    o54Var2.u1.q(ec4Var.getStickerSet());
                    return;
                }
                return;
            case 10:
                ((gk5) obj).dismiss();
                return;
            case 11:
                ((kc0) obj).y0();
                return;
            case 12:
                ((zi4) obj).T0();
                return;
            case 13:
                ((zi4) ((kd) obj).b).dismiss();
                return;
            case 14:
                gb9 gb9Var2 = (gb9) ((kd) obj).b;
                if (!gb9Var2.b()) {
                    gb9Var2.setProgress(0.0f);
                    gb9Var2.d();
                    return;
                }
                return;
            case 15:
                ((gj4) obj).c();
                return;
            case 16:
                fk4 fk4Var = (fk4) ((sp0) obj).e;
                if (fk4Var.B0 && (yj3Var = fk4Var.E0) != null) {
                    yj3Var.run();
                    return;
                }
                return;
            case 17:
                dl4 dl4Var = (dl4) obj;
                nh6 nh6Var = dl4Var.s;
                if ((!dl4Var.r || nh6Var.c()) && dl4Var.y != null) {
                    dl4Var.r = true;
                    nh6Var.b = -1L;
                    nh6Var.c = -1L;
                    dl4Var.n.invalidate();
                    zi4.V0(dl4Var.I, dl4Var.y, new vy3(dl4Var, (byte) 29));
                    return;
                }
                return;
            case 18:
                gb9 gb9Var3 = ((el4) obj).a;
                if (!gb9Var3.b()) {
                    gb9Var3.setProgress(0.0f);
                    gb9Var3.d();
                    return;
                }
                return;
            case 19:
                final hl4 hl4Var = (hl4) obj;
                dl4 dl4Var2 = (dl4) view.getParent();
                final qi7 currentFilter = dl4Var2.getCurrentFilter();
                FiltersSetupActivity filtersSetupActivity = hl4Var.e;
                s06 K = s06.K(filtersSetupActivity, dl4Var2);
                K.b(2131232126, hi6.M0(2131750738, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        qi7 qi7Var = currentFilter;
                        hl4 hl4Var2 = hl4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = qi7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = hl4Var2.e;
                                if (z2) {
                                    Context context = hl4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new bb6(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new mj4(qi7Var, null));
                                return;
                            default:
                                boolean c = qi7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = hl4Var2.e;
                                if (c) {
                                    mr4.W0(filtersSetupActivity3, qi7Var.a, new bi3(hl4Var2, (byte) 9));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M02 = hi6.M0(2131750749, null);
                                de deVar2 = alertDialog$Builder2.a;
                                deVar2.S = M02;
                                deVar2.U = hi6.M0(2131750748, null);
                                alertDialog$Builder2.g(hi6.M0(2131752564, null), null);
                                alertDialog$Builder2.j(hi6.M0(2131751557, null), new u64(hl4Var2, qi7Var, (byte) 3));
                                filtersSetupActivity3.showDialog(deVar2);
                                TextView textView = (TextView) deVar2.d(-1);
                                if (textView != null) {
                                    ezb.X(textView, cyb.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                K.b(2131232118, hi6.M0(2131750746, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        qi7 qi7Var = currentFilter;
                        hl4 hl4Var2 = hl4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = qi7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = hl4Var2.e;
                                if (z2) {
                                    Context context = hl4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new bb6(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new mj4(qi7Var, null));
                                return;
                            default:
                                boolean c = qi7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = hl4Var2.e;
                                if (c) {
                                    mr4.W0(filtersSetupActivity3, qi7Var.a, new bi3(hl4Var2, (byte) 9));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M02 = hi6.M0(2131750749, null);
                                de deVar2 = alertDialog$Builder2.a;
                                deVar2.S = M02;
                                deVar2.U = hi6.M0(2131750748, null);
                                alertDialog$Builder2.g(hi6.M0(2131752564, null), null);
                                alertDialog$Builder2.j(hi6.M0(2131751557, null), new u64(hl4Var2, qi7Var, (byte) 3));
                                filtersSetupActivity3.showDialog(deVar2);
                                TextView textView = (TextView) deVar2.d(-1);
                                if (textView != null) {
                                    ezb.X(textView, cyb.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, true);
                if (hi6.a0) {
                    K.i = (byte) 3;
                }
                K.Z(filtersSetupActivity.a.b1(dl4Var2, false));
                K.c0();
                return;
            case 20:
                mr4 mr4Var = (mr4) obj;
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = mr4Var.R1;
                TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = mr4Var.Q1;
                ArrayList arrayList2 = mr4Var.Z1;
                boolean z2 = mr4Var.S1;
                ArrayList arrayList3 = mr4Var.X1;
                int i = mr4Var.P1;
                e eVar = mr4Var.n1;
                ir4 ir4Var = mr4Var.c2;
                if (ir4Var == null || !ir4Var.r) {
                    if (arrayList3 == null) {
                        mr4Var.dismiss();
                        return;
                    } else if (arrayList3.isEmpty() && !z2) {
                        mr4Var.dismiss();
                        return;
                    } else if (arrayList2.isEmpty() && (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite)) {
                        ir4 ir4Var2 = mr4Var.c2;
                        int i2 = -mr4Var.t2;
                        mr4Var.t2 = i2;
                        bm.D3(i2, ir4Var2, null);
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
                                mr4Var.dismiss();
                                return;
                            }
                            TL_chatlists.TL_chatlists_joinChatlistUpdates tL_chatlists_joinChatlistUpdates = new TL_chatlists.TL_chatlists_joinChatlistUpdates();
                            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter3 = new TL_chatlists.TL_inputChatlistDialogFilter();
                            tL_chatlists_joinChatlistUpdates.chatlist = tL_inputChatlistDialogFilter3;
                            tL_inputChatlistDialogFilter3.filter_id = i;
                            tL_chatlists_joinChatlistUpdates.peers.addAll(arrayList4);
                            tL_chatlists_joinChatlistInvite = tL_chatlists_joinChatlistUpdates;
                        } else if ((chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && arrayList4.isEmpty()) {
                            mr4Var.dismiss();
                            return;
                        } else {
                            TL_chatlists.TL_chatlists_joinChatlistInvite tL_chatlists_joinChatlistInvite2 = new TL_chatlists.TL_chatlists_joinChatlistInvite();
                            tL_chatlists_joinChatlistInvite2.slug = mr4Var.O1;
                            tL_chatlists_joinChatlistInvite2.peers.addAll(arrayList4);
                            tL_chatlists_joinChatlistInvite = tL_chatlists_joinChatlistInvite2;
                        }
                        fr5 parentLayout = eVar.getParentLayout();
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
                                } else if (lastFragment instanceof mj4) {
                                    List fragmentStack = parentLayout.getFragmentStack();
                                    if (fragmentStack.size() >= 2 && (ds1.p(2, fragmentStack) instanceof FiltersSetupActivity)) {
                                        lastFragment.finishFragment();
                                        undoView = ((FiltersSetupActivity) ds1.p(2, fragmentStack)).e0();
                                    }
                                }
                                UndoView undoView2 = undoView;
                                if (undoView2 == null) {
                                    mr4Var.c2.a(true);
                                    mr4Var.q2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new oo0(mr4Var, lastFragment, arrayList4, (byte) 26));
                                    return;
                                }
                                ArrayList arrayList5 = new ArrayList();
                                for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                                    arrayList5.add(Long.valueOf(si3.m((TLRPC.InputPeer) arrayList4.get(i4))));
                                }
                                lj7 messagesController = eVar.getMessagesController();
                                ArrayList arrayList6 = messagesController.K0;
                                messagesController.J0 = new ArrayList(messagesController.I0);
                                int i5 = 0;
                                while (i5 < messagesController.J0.size()) {
                                    if (((qi7) messagesController.J0.get(i5)).a == i) {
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
                                Pair pair = new Pair(new r94(messagesController, i, z3, (byte) 2), new clc((byte) 28, messagesController, z3));
                                undoView2.k(0L, 88, mr4Var.T1, Integer.valueOf(arrayList4.size()), new oj4(mr4Var, tL_chatlists_joinChatlistInvite, pair, (byte) 3), (Runnable) pair.second);
                                mr4Var.r2 = true;
                                mr4Var.dismiss();
                                eVar.getMessagesController().i2(i);
                                return;
                            }
                            return;
                        } else if (parentLayout != null) {
                            ux1 ux1Var = new ux1(mr4Var, arrayList4, (byte) 23);
                            if (tL_chatlists_chatlistUpdates != null) {
                                er4Var = new er4(ux1Var, parentLayout);
                            } else {
                                er4Var = new er4(parentLayout, ux1Var);
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < arrayList4.size()) {
                                    if (!mr4Var.Y1.contains(Long.valueOf(si3.m((TLRPC.InputPeer) arrayList4.get(i6))))) {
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
                            mr4Var.c2.a(true);
                            mr4Var.q2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new nz3(mr4Var, er4Var, (byte) 5));
                            return;
                        } else {
                            return;
                        }
                    }
                }
                return;
            case 21:
                ou4 ou4Var = (ou4) obj;
                ArrayList arrayList7 = ou4Var.H;
                if (ou4Var.e()) {
                    nu4 nu4Var = ou4Var.J;
                    if (nu4Var != null && (vl3Var = ((sl3) nu4Var).a.D0) != null) {
                        vl3Var.R(false);
                    }
                    for (int i7 = 0; i7 < arrayList7.size(); i7++) {
                        if (ou4Var.J != null && ((pl4) arrayList7.get(i7)).h) {
                            ((sl3) ou4Var.J).a((pl4) arrayList7.get(i7));
                        }
                    }
                    ou4Var.d();
                    return;
                }
                Runnable runnable2 = ou4Var.E;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                } else {
                    ou4Var.r.getText().clear();
                    return;
                }
            case 22:
                ((l62) obj).run();
                return;
            case 23:
                ((l62) obj).run();
                return;
            case 24:
                ((k05) ((j05) obj)).r.dismiss();
                return;
            case 25:
                w05 w05Var = (w05) obj;
                y05 y05Var = w05Var.c;
                int i8 = (y05Var.w1 + 1) % 3;
                y05Var.w1 = i8;
                s05 s05Var = w05Var.b;
                if (s05Var != null) {
                    s05Var.b(i8, true);
                }
                y05Var.z0();
                return;
            case 26:
                g25 g25Var = (g25) obj;
                TextView textView = g25Var.p1;
                s06 I = s06.I(g25Var.c, g25Var.H0, textView);
                int[] iArr = g25.C1;
                for (int i9 = 0; i9 < 6; i9++) {
                    int i10 = iArr[i9];
                    if (i10 == g25Var.x1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    I.h(new f33(g25Var, i10, (byte) 12), hi6.G(i10 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                I.Y(5);
                g25Var.w0(textView, I, true);
                return;
            case 27:
                t25 t25Var = (t25) obj;
                LinkedHashMap linkedHashMap = t25Var.V1;
                if (!linkedHashMap.isEmpty()) {
                    ArrayList arrayList8 = new ArrayList(linkedHashMap.values());
                    t25Var.dismiss();
                    t25Var.Q1.c.a(arrayList8);
                    return;
                }
                return;
            case 28:
                s35 s35Var = (s35) obj;
                s35Var.y0();
                s35Var.dismiss();
                return;
            default:
                ((hf5) obj).dismiss();
                return;
        }
    }
}
