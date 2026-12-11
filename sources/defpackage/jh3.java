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
public final class jh3 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public jh3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        kj3 kj3Var;
        TL_chatlists.TL_chatlists_joinChatlistInvite tL_chatlists_joinChatlistInvite;
        pq4 pq4Var;
        hl3 hl3Var;
        boolean z;
        byte b = this.a;
        UndoView undoView = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                final mh3 mh3Var = (mh3) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mh3Var.getContext());
                String M0 = jh6.M0(2131752057, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = jh6.M0(2131752055, null);
                alertDialog$Builder.g(jh6.M0(2131752564, null), new ud() {
                    @Override
                    public final void p(ce ceVar2, int i) {
                        byte b2 = r2;
                        mh3 mh3Var2 = mh3Var;
                        switch (b2) {
                            case 0:
                                mh3Var2.dismiss();
                                return;
                            default:
                                mh3Var2.dismiss();
                                w27 w27Var = mh3Var2.Q1;
                                ((i81) w27Var.c).g0(mh3Var2.P1, mh3Var2.S1, mh3Var2.X1);
                                return;
                        }
                    }
                });
                alertDialog$Builder.j(jh6.M0(2131752060, null), new ud() {
                    @Override
                    public final void p(ce ceVar2, int i) {
                        byte b2 = r2;
                        mh3 mh3Var2 = mh3Var;
                        switch (b2) {
                            case 0:
                                mh3Var2.dismiss();
                                return;
                            default:
                                mh3Var2.dismiss();
                                w27 w27Var = mh3Var2.Q1;
                                ((i81) w27Var.c).g0(mh3Var2.P1, mh3Var2.S1, mh3Var2.X1);
                                return;
                        }
                    }
                });
                ceVar.show();
                ceVar.i();
                return;
            case 1:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj)[0];
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                    return;
                }
                return;
            case 2:
                lm3 lm3Var = (lm3) obj;
                li7.s1(lm3Var.G).s.clear();
                li7.e1().edit().remove("installReferer").commit();
                lm3Var.f();
                return;
            case 3:
                ca9 ca9Var = ((ym3) obj).f;
                if (!ca9Var.b()) {
                    ca9Var.setProgress(0.0f);
                    ca9Var.d();
                    return;
                }
                return;
            case 4:
                ((kf3) obj).run();
                return;
            case 5:
                ((os3) obj).a();
                return;
            case 6:
                ((w04) obj).C0();
                return;
            case 7:
                Runnable runnable = ((i14) obj).R;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 8:
                i34 i34Var = (i34) obj;
                y44 y44Var = i34Var.G;
                ArrayList arrayList = y44Var.o1;
                if (arrayList != null && !arrayList.isEmpty() && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null) {
                    li7.s1(y44Var.d1).b4.edit().putLong("emoji_featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                    i34 i34Var2 = y44Var.S;
                    if (i34Var2 != null) {
                        i34Var2.q(1, 3);
                    }
                    d34 d34Var = y44Var.J;
                    if (d34Var != null) {
                        d34Var.p(y44Var.getEmojipacks());
                    }
                    i34Var.H();
                    return;
                }
                return;
            case 9:
                ob4 ob4Var = (ob4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = ob4Var.getStickerSet();
                y44 y44Var2 = ((t44) obj).R;
                LongSparseArray longSparseArray = y44Var2.z1;
                LongSparseArray longSparseArray2 = y44Var2.A1;
                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                    if (ob4Var.r) {
                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                        y44Var2.u1.i(ob4Var.getStickerSet());
                        return;
                    }
                    ob4Var.b(true, true);
                    longSparseArray.put(stickerSet.set.id, stickerSet);
                    y44Var2.u1.q(ob4Var.getStickerSet());
                    return;
                }
                return;
            case 10:
                ((jj5) obj).dismiss();
                return;
            case 11:
                ((jc0) obj).y0();
                return;
            case 12:
                ((ki4) obj).T0();
                return;
            case 13:
                ((ki4) ((jd) obj).b).dismiss();
                return;
            case 14:
                ca9 ca9Var2 = (ca9) ((jd) obj).b;
                if (!ca9Var2.b()) {
                    ca9Var2.setProgress(0.0f);
                    ca9Var2.d();
                    return;
                }
                return;
            case 15:
                ((si4) obj).c();
                return;
            case 16:
                rj4 rj4Var = (rj4) ((sp0) obj).e;
                if (rj4Var.B0 && (kj3Var = rj4Var.E0) != null) {
                    kj3Var.run();
                    return;
                }
                return;
            case 17:
                pk4 pk4Var = (pk4) obj;
                pg6 pg6Var = pk4Var.s;
                if ((!pk4Var.r || pg6Var.c()) && pk4Var.y != null) {
                    pk4Var.r = true;
                    pg6Var.b = -1L;
                    pg6Var.c = -1L;
                    pk4Var.n.invalidate();
                    ki4.V0(pk4Var.I, pk4Var.y, new fy3(pk4Var, (byte) 29));
                    return;
                }
                return;
            case 18:
                ca9 ca9Var3 = ((qk4) obj).a;
                if (!ca9Var3.b()) {
                    ca9Var3.setProgress(0.0f);
                    ca9Var3.d();
                    return;
                }
                return;
            case 19:
                final tk4 tk4Var = (tk4) obj;
                pk4 pk4Var2 = (pk4) view.getParent();
                final qh7 currentFilter = pk4Var2.getCurrentFilter();
                FiltersSetupActivity filtersSetupActivity = tk4Var.e;
                uz5 K = uz5.K(filtersSetupActivity, pk4Var2);
                K.b(2131232126, jh6.M0(2131750738, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        qh7 qh7Var = currentFilter;
                        tk4 tk4Var2 = tk4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = qh7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = tk4Var2.e;
                                if (z2) {
                                    Context context = tk4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new da6(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new yi4(qh7Var, null));
                                return;
                            default:
                                boolean c = qh7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = tk4Var2.e;
                                if (c) {
                                    xq4.W0(filtersSetupActivity3, qh7Var.a, new fm3(tk4Var2, (byte) 8));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M02 = jh6.M0(2131750749, null);
                                ce ceVar2 = alertDialog$Builder2.a;
                                ceVar2.S = M02;
                                ceVar2.U = jh6.M0(2131750748, null);
                                alertDialog$Builder2.g(jh6.M0(2131752564, null), null);
                                alertDialog$Builder2.j(jh6.M0(2131751557, null), new e64(tk4Var2, qh7Var, (byte) 3));
                                filtersSetupActivity3.showDialog(ceVar2);
                                TextView textView = (TextView) ceVar2.d(-1);
                                if (textView != null) {
                                    hxb.X(textView, jwb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                K.b(2131232118, jh6.M0(2131750746, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        qh7 qh7Var = currentFilter;
                        tk4 tk4Var2 = tk4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = qh7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = tk4Var2.e;
                                if (z2) {
                                    Context context = tk4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new da6(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new yi4(qh7Var, null));
                                return;
                            default:
                                boolean c = qh7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = tk4Var2.e;
                                if (c) {
                                    xq4.W0(filtersSetupActivity3, qh7Var.a, new fm3(tk4Var2, (byte) 8));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M02 = jh6.M0(2131750749, null);
                                ce ceVar2 = alertDialog$Builder2.a;
                                ceVar2.S = M02;
                                ceVar2.U = jh6.M0(2131750748, null);
                                alertDialog$Builder2.g(jh6.M0(2131752564, null), null);
                                alertDialog$Builder2.j(jh6.M0(2131751557, null), new e64(tk4Var2, qh7Var, (byte) 3));
                                filtersSetupActivity3.showDialog(ceVar2);
                                TextView textView = (TextView) ceVar2.d(-1);
                                if (textView != null) {
                                    hxb.X(textView, jwb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, true);
                if (jh6.a0) {
                    K.i = (byte) 3;
                }
                K.Z(filtersSetupActivity.a.a1(pk4Var2, false));
                K.c0();
                return;
            case 20:
                xq4 xq4Var = (xq4) obj;
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = xq4Var.R1;
                TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = xq4Var.Q1;
                ArrayList arrayList2 = xq4Var.Z1;
                boolean z2 = xq4Var.S1;
                ArrayList arrayList3 = xq4Var.X1;
                int i = xq4Var.P1;
                e eVar = xq4Var.n1;
                tq4 tq4Var = xq4Var.c2;
                if (tq4Var == null || !tq4Var.r) {
                    if (arrayList3 == null) {
                        xq4Var.dismiss();
                        return;
                    } else if (arrayList3.isEmpty() && !z2) {
                        xq4Var.dismiss();
                        return;
                    } else if (arrayList2.isEmpty() && (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite)) {
                        tq4 tq4Var2 = xq4Var.c2;
                        int i2 = -xq4Var.t2;
                        xq4Var.t2 = i2;
                        am.D3(i2, tq4Var2, null);
                        gy0.APP_ERROR.a();
                        return;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                            long n = fi3.n((TLRPC.Peer) arrayList3.get(i3));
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
                                xq4Var.dismiss();
                                return;
                            }
                            TL_chatlists.TL_chatlists_joinChatlistUpdates tL_chatlists_joinChatlistUpdates = new TL_chatlists.TL_chatlists_joinChatlistUpdates();
                            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter3 = new TL_chatlists.TL_inputChatlistDialogFilter();
                            tL_chatlists_joinChatlistUpdates.chatlist = tL_inputChatlistDialogFilter3;
                            tL_inputChatlistDialogFilter3.filter_id = i;
                            tL_chatlists_joinChatlistUpdates.peers.addAll(arrayList4);
                            tL_chatlists_joinChatlistInvite = tL_chatlists_joinChatlistUpdates;
                        } else if ((chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && arrayList4.isEmpty()) {
                            xq4Var.dismiss();
                            return;
                        } else {
                            TL_chatlists.TL_chatlists_joinChatlistInvite tL_chatlists_joinChatlistInvite2 = new TL_chatlists.TL_chatlists_joinChatlistInvite();
                            tL_chatlists_joinChatlistInvite2.slug = xq4Var.O1;
                            tL_chatlists_joinChatlistInvite2.peers.addAll(arrayList4);
                            tL_chatlists_joinChatlistInvite = tL_chatlists_joinChatlistInvite2;
                        }
                        iq5 parentLayout = eVar.getParentLayout();
                        if (z2) {
                            if (parentLayout != null) {
                                e lastFragment = parentLayout.getLastFragment();
                                if (lastFragment instanceof hw1) {
                                    hw1 hw1Var = (hw1) lastFragment;
                                    hw1Var.j6();
                                    undoView = hw1Var.N3;
                                } else if (lastFragment instanceof am3) {
                                    undoView = ((am3) lastFragment).w3();
                                } else if (lastFragment instanceof FiltersSetupActivity) {
                                    undoView = ((FiltersSetupActivity) lastFragment).e0();
                                } else if (lastFragment instanceof yi4) {
                                    List fragmentStack = parentLayout.getFragmentStack();
                                    if (fragmentStack.size() >= 2 && (kq1.o(2, fragmentStack) instanceof FiltersSetupActivity)) {
                                        lastFragment.finishFragment();
                                        undoView = ((FiltersSetupActivity) kq1.o(2, fragmentStack)).e0();
                                    }
                                }
                                UndoView undoView2 = undoView;
                                if (undoView2 == null) {
                                    xq4Var.c2.a(true);
                                    xq4Var.q2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new oo0(xq4Var, lastFragment, arrayList4, (byte) 26));
                                    return;
                                }
                                ArrayList arrayList5 = new ArrayList();
                                for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                                    arrayList5.add(Long.valueOf(fi3.m((TLRPC.InputPeer) arrayList4.get(i4))));
                                }
                                li7 messagesController = eVar.getMessagesController();
                                ArrayList arrayList6 = messagesController.K0;
                                messagesController.J0 = new ArrayList(messagesController.I0);
                                int i5 = 0;
                                while (i5 < messagesController.J0.size()) {
                                    if (((qh7) messagesController.J0.get(i5)).a == i) {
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
                                Pair pair = new Pair(new b94(messagesController, i, z3, (byte) 2), new cjc((byte) 28, messagesController, z3));
                                undoView2.k(0L, 88, xq4Var.T1, Integer.valueOf(arrayList4.size()), new qi4(xq4Var, tL_chatlists_joinChatlistInvite, pair, (byte) 4), (Runnable) pair.second);
                                xq4Var.r2 = true;
                                xq4Var.dismiss();
                                eVar.getMessagesController().i2(i);
                                return;
                            }
                            return;
                        } else if (parentLayout != null) {
                            tx1 tx1Var = new tx1(xq4Var, arrayList4, (byte) 23);
                            if (tL_chatlists_chatlistUpdates != null) {
                                pq4Var = new pq4(tx1Var, parentLayout);
                            } else {
                                pq4Var = new pq4(parentLayout, tx1Var);
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < arrayList4.size()) {
                                    if (!xq4Var.Y1.contains(Long.valueOf(fi3.m((TLRPC.InputPeer) arrayList4.get(i6))))) {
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
                            xq4Var.c2.a(true);
                            xq4Var.q2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new xy3(xq4Var, pq4Var, (byte) 5));
                            return;
                        } else {
                            return;
                        }
                    }
                }
                return;
            case 21:
                zt4 zt4Var = (zt4) obj;
                ArrayList arrayList7 = zt4Var.H;
                if (zt4Var.e()) {
                    yt4 yt4Var = zt4Var.J;
                    if (yt4Var != null && (hl3Var = ((el3) yt4Var).a.D0) != null) {
                        hl3Var.Q(false);
                    }
                    for (int i7 = 0; i7 < arrayList7.size(); i7++) {
                        if (zt4Var.J != null && ((bl4) arrayList7.get(i7)).h) {
                            ((el3) zt4Var.J).a((bl4) arrayList7.get(i7));
                        }
                    }
                    zt4Var.d();
                    return;
                }
                Runnable runnable2 = zt4Var.E;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                } else {
                    zt4Var.r.getText().clear();
                    return;
                }
            case 22:
                ((l62) obj).run();
                return;
            case 23:
                ((l62) obj).run();
                return;
            case 24:
                ((sz4) ((rz4) obj)).r.dismiss();
                return;
            case 25:
                e05 e05Var = (e05) obj;
                g05 g05Var = e05Var.c;
                int i8 = (g05Var.w1 + 1) % 3;
                g05Var.w1 = i8;
                a05 a05Var = e05Var.b;
                if (a05Var != null) {
                    a05Var.b(i8, true);
                }
                g05Var.z0();
                return;
            case 26:
                q15 q15Var = (q15) obj;
                TextView textView = q15Var.p1;
                uz5 I = uz5.I(q15Var.c, q15Var.H0, textView);
                int[] iArr = q15.C1;
                for (int i9 = 0; i9 < 6; i9++) {
                    int i10 = iArr[i9];
                    if (i10 == q15Var.x1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    I.h(new t23(q15Var, i10, (byte) 12), jh6.G(i10 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                I.Y(5);
                q15Var.w0(textView, I, true);
                return;
            case 27:
                d25 d25Var = (d25) obj;
                LinkedHashMap linkedHashMap = d25Var.V1;
                if (!linkedHashMap.isEmpty()) {
                    ArrayList arrayList8 = new ArrayList(linkedHashMap.values());
                    d25Var.dismiss();
                    d25Var.Q1.c.a(arrayList8);
                    return;
                }
                return;
            case 28:
                e35 e35Var = (e35) obj;
                e35Var.y0();
                e35Var.dismiss();
                return;
            default:
                ((ke5) obj).dismiss();
                return;
        }
    }
}
