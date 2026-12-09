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
public final class kh3 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public kh3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        lj3 lj3Var;
        TL_chatlists.TL_chatlists_joinChatlistInvite tL_chatlists_joinChatlistInvite;
        rq4 rq4Var;
        il3 il3Var;
        boolean z;
        byte b = this.a;
        UndoView undoView = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                final nh3 nh3Var = (nh3) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nh3Var.getContext());
                String M0 = kh6.M0(2131752056, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = kh6.M0(2131752054, null);
                alertDialog$Builder.g(kh6.M0(2131752563, null), new vd() {
                    @Override
                    public final void m(de deVar2, int i) {
                        byte b2 = r2;
                        nh3 nh3Var2 = nh3Var;
                        switch (b2) {
                            case 0:
                                nh3Var2.dismiss();
                                return;
                            default:
                                nh3Var2.dismiss();
                                i37 i37Var = nh3Var2.Q1;
                                ((i81) i37Var.c).f0(nh3Var2.P1, nh3Var2.S1, nh3Var2.X1);
                                return;
                        }
                    }
                });
                alertDialog$Builder.j(kh6.M0(2131752059, null), new vd() {
                    @Override
                    public final void m(de deVar2, int i) {
                        byte b2 = r2;
                        nh3 nh3Var2 = nh3Var;
                        switch (b2) {
                            case 0:
                                nh3Var2.dismiss();
                                return;
                            default:
                                nh3Var2.dismiss();
                                i37 i37Var = nh3Var2.Q1;
                                ((i81) i37Var.c).f0(nh3Var2.P1, nh3Var2.S1, nh3Var2.X1);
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
                mm3 mm3Var = (mm3) obj;
                xi7.s1(mm3Var.G).s.clear();
                xi7.e1().edit().remove("installReferer").commit();
                mm3Var.f();
                return;
            case 3:
                la9 la9Var = ((zm3) obj).f;
                if (!la9Var.b()) {
                    la9Var.setProgress(0.0f);
                    la9Var.d();
                    return;
                }
                return;
            case 4:
                ((ed3) obj).run();
                return;
            case 5:
                ((qs3) obj).a();
                return;
            case 6:
                ((y04) obj).C0();
                return;
            case 7:
                Runnable runnable = ((k14) obj).R;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 8:
                k34 k34Var = (k34) obj;
                a54 a54Var = k34Var.G;
                ArrayList arrayList = a54Var.o1;
                if (arrayList != null && !arrayList.isEmpty() && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null) {
                    xi7.s1(a54Var.d1).b4.edit().putLong("emoji_featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                    k34 k34Var2 = a54Var.S;
                    if (k34Var2 != null) {
                        k34Var2.q(1, 3);
                    }
                    f34 f34Var = a54Var.J;
                    if (f34Var != null) {
                        f34Var.p(a54Var.getEmojipacks());
                    }
                    k34Var.H();
                    return;
                }
                return;
            case 9:
                pb4 pb4Var = (pb4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = pb4Var.getStickerSet();
                a54 a54Var2 = ((v44) obj).R;
                LongSparseArray longSparseArray = a54Var2.z1;
                LongSparseArray longSparseArray2 = a54Var2.A1;
                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                    if (pb4Var.r) {
                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                        a54Var2.u1.i(pb4Var.getStickerSet());
                        return;
                    }
                    pb4Var.b(true, true);
                    longSparseArray.put(stickerSet.set.id, stickerSet);
                    a54Var2.u1.q(pb4Var.getStickerSet());
                    return;
                }
                return;
            case 10:
                ((kj5) obj).dismiss();
                return;
            case 11:
                ((ic0) obj).y0();
                return;
            case 12:
                ((mi4) obj).T0();
                return;
            case 13:
                ((mi4) ((kd) obj).b).dismiss();
                return;
            case 14:
                la9 la9Var2 = (la9) ((kd) obj).b;
                if (!la9Var2.b()) {
                    la9Var2.setProgress(0.0f);
                    la9Var2.d();
                    return;
                }
                return;
            case 15:
                ((ti4) obj).c();
                return;
            case 16:
                rj4 rj4Var = (rj4) ((rp0) obj).e;
                if (rj4Var.B0 && (lj3Var = rj4Var.E0) != null) {
                    lj3Var.run();
                    return;
                }
                return;
            case 17:
                qk4 qk4Var = (qk4) obj;
                qg6 qg6Var = qk4Var.s;
                if ((!qk4Var.r || qg6Var.c()) && qk4Var.y != null) {
                    qk4Var.r = true;
                    qg6Var.b = -1L;
                    qg6Var.c = -1L;
                    qk4Var.n.invalidate();
                    mi4.V0(qk4Var.I, qk4Var.y, new ok4(qk4Var, (byte) 1));
                    return;
                }
                return;
            case 18:
                la9 la9Var3 = ((rk4) obj).a;
                if (!la9Var3.b()) {
                    la9Var3.setProgress(0.0f);
                    la9Var3.d();
                    return;
                }
                return;
            case 19:
                final uk4 uk4Var = (uk4) obj;
                qk4 qk4Var2 = (qk4) view.getParent();
                final di7 currentFilter = qk4Var2.getCurrentFilter();
                FiltersSetupActivity filtersSetupActivity = uk4Var.e;
                wz5 K = wz5.K(filtersSetupActivity, qk4Var2);
                K.b(2131232126, kh6.M0(2131750737, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        di7 di7Var = currentFilter;
                        uk4 uk4Var2 = uk4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = di7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = uk4Var2.e;
                                if (z2) {
                                    Context context = uk4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new fa6(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new zi4(di7Var, null));
                                return;
                            default:
                                boolean c = di7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = uk4Var2.e;
                                if (c) {
                                    zq4.W0(filtersSetupActivity3, di7Var.a, new gm3(uk4Var2, (byte) 8));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M02 = kh6.M0(2131750748, null);
                                de deVar2 = alertDialog$Builder2.a;
                                deVar2.S = M02;
                                deVar2.U = kh6.M0(2131750747, null);
                                alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
                                alertDialog$Builder2.j(kh6.M0(2131751556, null), new g64(uk4Var2, di7Var, (byte) 3));
                                filtersSetupActivity3.showDialog(deVar2);
                                TextView textView = (TextView) deVar2.d(-1);
                                if (textView != null) {
                                    lxb.X(textView, nwb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                K.b(2131232118, kh6.M0(2131750745, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        di7 di7Var = currentFilter;
                        uk4 uk4Var2 = uk4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = di7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = uk4Var2.e;
                                if (z2) {
                                    Context context = uk4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new fa6(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new zi4(di7Var, null));
                                return;
                            default:
                                boolean c = di7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = uk4Var2.e;
                                if (c) {
                                    zq4.W0(filtersSetupActivity3, di7Var.a, new gm3(uk4Var2, (byte) 8));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M02 = kh6.M0(2131750748, null);
                                de deVar2 = alertDialog$Builder2.a;
                                deVar2.S = M02;
                                deVar2.U = kh6.M0(2131750747, null);
                                alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
                                alertDialog$Builder2.j(kh6.M0(2131751556, null), new g64(uk4Var2, di7Var, (byte) 3));
                                filtersSetupActivity3.showDialog(deVar2);
                                TextView textView = (TextView) deVar2.d(-1);
                                if (textView != null) {
                                    lxb.X(textView, nwb.q7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, true);
                if (kh6.a0) {
                    K.i = (byte) 3;
                }
                K.Z(filtersSetupActivity.a.a1(qk4Var2, false));
                K.c0();
                return;
            case 20:
                zq4 zq4Var = (zq4) obj;
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = zq4Var.R1;
                TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = zq4Var.Q1;
                ArrayList arrayList2 = zq4Var.Z1;
                boolean z2 = zq4Var.S1;
                ArrayList arrayList3 = zq4Var.X1;
                int i = zq4Var.P1;
                e eVar = zq4Var.n1;
                vq4 vq4Var = zq4Var.c2;
                if (vq4Var == null || !vq4Var.r) {
                    if (arrayList3 == null) {
                        zq4Var.dismiss();
                        return;
                    } else if (arrayList3.isEmpty() && !z2) {
                        zq4Var.dismiss();
                        return;
                    } else if (arrayList2.isEmpty() && (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite)) {
                        vq4 vq4Var2 = zq4Var.c2;
                        int i2 = -zq4Var.t2;
                        zq4Var.t2 = i2;
                        bm.D3(i2, vq4Var2, null);
                        gy0.APP_ERROR.a();
                        return;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                            long n = gi3.n((TLRPC.Peer) arrayList3.get(i3));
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
                                zq4Var.dismiss();
                                return;
                            }
                            TL_chatlists.TL_chatlists_joinChatlistUpdates tL_chatlists_joinChatlistUpdates = new TL_chatlists.TL_chatlists_joinChatlistUpdates();
                            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter3 = new TL_chatlists.TL_inputChatlistDialogFilter();
                            tL_chatlists_joinChatlistUpdates.chatlist = tL_inputChatlistDialogFilter3;
                            tL_inputChatlistDialogFilter3.filter_id = i;
                            tL_chatlists_joinChatlistUpdates.peers.addAll(arrayList4);
                            tL_chatlists_joinChatlistInvite = tL_chatlists_joinChatlistUpdates;
                        } else if ((chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && arrayList4.isEmpty()) {
                            zq4Var.dismiss();
                            return;
                        } else {
                            TL_chatlists.TL_chatlists_joinChatlistInvite tL_chatlists_joinChatlistInvite2 = new TL_chatlists.TL_chatlists_joinChatlistInvite();
                            tL_chatlists_joinChatlistInvite2.slug = zq4Var.O1;
                            tL_chatlists_joinChatlistInvite2.peers.addAll(arrayList4);
                            tL_chatlists_joinChatlistInvite = tL_chatlists_joinChatlistInvite2;
                        }
                        jq5 parentLayout = eVar.getParentLayout();
                        if (z2) {
                            if (parentLayout != null) {
                                e lastFragment = parentLayout.getLastFragment();
                                if (lastFragment instanceof kw1) {
                                    kw1 kw1Var = (kw1) lastFragment;
                                    kw1Var.i6();
                                    undoView = kw1Var.N3;
                                } else if (lastFragment instanceof bm3) {
                                    undoView = ((bm3) lastFragment).v3();
                                } else if (lastFragment instanceof FiltersSetupActivity) {
                                    undoView = ((FiltersSetupActivity) lastFragment).d0();
                                } else if (lastFragment instanceof zi4) {
                                    List fragmentStack = parentLayout.getFragmentStack();
                                    if (fragmentStack.size() >= 2 && (nq1.o(2, fragmentStack) instanceof FiltersSetupActivity)) {
                                        lastFragment.finishFragment();
                                        undoView = ((FiltersSetupActivity) nq1.o(2, fragmentStack)).d0();
                                    }
                                }
                                UndoView undoView2 = undoView;
                                if (undoView2 == null) {
                                    zq4Var.c2.a(true);
                                    zq4Var.q2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new no0(zq4Var, lastFragment, arrayList4, (byte) 26));
                                    return;
                                }
                                ArrayList arrayList5 = new ArrayList();
                                for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                                    arrayList5.add(Long.valueOf(gi3.m((TLRPC.InputPeer) arrayList4.get(i4))));
                                }
                                xi7 messagesController = eVar.getMessagesController();
                                ArrayList arrayList6 = messagesController.K0;
                                messagesController.J0 = new ArrayList(messagesController.I0);
                                int i5 = 0;
                                while (i5 < messagesController.J0.size()) {
                                    if (((di7) messagesController.J0.get(i5)).a == i) {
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
                                Pair pair = new Pair(new c94(messagesController, i, z3, (byte) 2), new mjc((byte) 28, messagesController, z3));
                                undoView2.k(0L, 88, zq4Var.T1, Integer.valueOf(arrayList4.size()), new ii4((byte) 5, zq4Var, pair, tL_chatlists_joinChatlistInvite), (Runnable) pair.second);
                                zq4Var.r2 = true;
                                zq4Var.dismiss();
                                eVar.getMessagesController().i2(i);
                                return;
                            }
                            return;
                        } else if (parentLayout != null) {
                            xx1 xx1Var = new xx1(zq4Var, arrayList4, (byte) 23);
                            if (tL_chatlists_chatlistUpdates != null) {
                                rq4Var = new rq4(xx1Var, parentLayout);
                            } else {
                                rq4Var = new rq4(parentLayout, xx1Var);
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < arrayList4.size()) {
                                    if (!zq4Var.Y1.contains(Long.valueOf(gi3.m((TLRPC.InputPeer) arrayList4.get(i6))))) {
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
                            zq4Var.c2.a(true);
                            zq4Var.q2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new zy3(zq4Var, rq4Var, (byte) 5));
                            return;
                        } else {
                            return;
                        }
                    }
                }
                return;
            case 21:
                bu4 bu4Var = (bu4) obj;
                ArrayList arrayList7 = bu4Var.H;
                if (bu4Var.e()) {
                    au4 au4Var = bu4Var.J;
                    if (au4Var != null && (il3Var = ((fl3) au4Var).a.D0) != null) {
                        il3Var.R(false);
                    }
                    for (int i7 = 0; i7 < arrayList7.size(); i7++) {
                        if (bu4Var.J != null && ((bl4) arrayList7.get(i7)).h) {
                            ((fl3) bu4Var.J).a((bl4) arrayList7.get(i7));
                        }
                    }
                    bu4Var.d();
                    return;
                }
                Runnable runnable2 = bu4Var.E;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                } else {
                    bu4Var.r.getText().clear();
                    return;
                }
            case 22:
                ((o62) obj).run();
                return;
            case 23:
                ((o62) obj).run();
                return;
            case 24:
                ((uz4) ((tz4) obj)).r.dismiss();
                return;
            case 25:
                e05 e05Var = (e05) obj;
                g05 g05Var = e05Var.c;
                int i8 = (g05Var.v1 + 1) % 3;
                g05Var.v1 = i8;
                a05 a05Var = e05Var.b;
                if (a05Var != null) {
                    a05Var.b(i8, true);
                }
                g05Var.z0();
                return;
            case 26:
                q15 q15Var = (q15) obj;
                TextView textView = q15Var.p1;
                wz5 I = wz5.I(q15Var.c, q15Var.H0, textView);
                int[] iArr = q15.C1;
                for (int i9 = 0; i9 < 6; i9++) {
                    int i10 = iArr[i9];
                    if (i10 == q15Var.x1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    I.h(new v23(q15Var, i10, (byte) 12), kh6.G(i10 / 3600, "GiftOfferHours", new Object[0]), z);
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
