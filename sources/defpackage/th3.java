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
import org.telegram.tlgen.TLMethod_chatlists_hideChatlistUpdates;
import org.telegram.tlgen.TLMethod_chatlists_joinChatlistInvite;
import org.telegram.tlgen.TLMethod_chatlists_joinChatlistUpdates;
import org.telegram.tlgen.TLMethod_chatlists_leaveChatlist;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.FiltersSetupActivity;
public final class th3 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public th3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        yj3 yj3Var;
        TLMethod_chatlists_joinChatlistInvite tLMethod_chatlists_joinChatlistInvite;
        er4 er4Var;
        ul3 ul3Var;
        boolean z;
        byte b = this.a;
        UndoView undoView = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                final wh3 wh3Var = (wh3) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wh3Var.getContext());
                String M0 = wi6.M0(2131752054, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = wi6.M0(2131752052, null);
                alertDialog$Builder.g(wi6.M0(2131752564, null), new vd() {
                    @Override
                    public final void u(de deVar2, int i) {
                        byte b2 = r2;
                        wh3 wh3Var2 = wh3Var;
                        switch (b2) {
                            case 0:
                                wh3Var2.dismiss();
                                return;
                            default:
                                wh3Var2.dismiss();
                                vj2 vj2Var = wh3Var2.Q1;
                                ((i81) vj2Var.c).f0(wh3Var2.P1, wh3Var2.S1, wh3Var2.X1);
                                return;
                        }
                    }
                });
                alertDialog$Builder.j(wi6.M0(2131752057, null), new vd() {
                    @Override
                    public final void u(de deVar2, int i) {
                        byte b2 = r2;
                        wh3 wh3Var2 = wh3Var;
                        switch (b2) {
                            case 0:
                                wh3Var2.dismiss();
                                return;
                            default:
                                wh3Var2.dismiss();
                                vj2 vj2Var = wh3Var2.Q1;
                                ((i81) vj2Var.c).f0(wh3Var2.P1, wh3Var2.S1, wh3Var2.X1);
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
                pk7.u1(ym3Var.G).s.clear();
                pk7.e1().edit().remove("installReferer").commit();
                ym3Var.f();
                return;
            case 3:
                fd9 fd9Var = ((ln3) obj).f;
                if (!fd9Var.b()) {
                    fd9Var.setProgress(0.0f);
                    fd9Var.d();
                    return;
                }
                return;
            case 4:
                ((co3) obj).run();
                return;
            case 5:
                ((it3) obj).a();
                return;
            case 6:
                ((l14) obj).D0();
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
                n54 n54Var = y34Var.G;
                ArrayList arrayList = n54Var.o1;
                if (arrayList != null && !arrayList.isEmpty() && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null) {
                    pk7.u1(n54Var.d1).b4.edit().putLong("emoji_featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                    y34 y34Var2 = n54Var.S;
                    if (y34Var2 != null) {
                        y34Var2.q(1, 3);
                    }
                    t34 t34Var = n54Var.J;
                    if (t34Var != null) {
                        t34Var.p(n54Var.getEmojipacks());
                    }
                    y34Var.H();
                    return;
                }
                return;
            case 9:
                cc4 cc4Var = (cc4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = cc4Var.getStickerSet();
                n54 n54Var2 = ((i54) obj).R;
                LongSparseArray longSparseArray = n54Var2.z1;
                LongSparseArray longSparseArray2 = n54Var2.A1;
                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                    if (cc4Var.r) {
                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                        n54Var2.u1.i(cc4Var.getStickerSet());
                        return;
                    }
                    cc4Var.b(true, true);
                    longSparseArray.put(stickerSet.set.id, stickerSet);
                    n54Var2.u1.q(cc4Var.getStickerSet());
                    return;
                }
                return;
            case 10:
                ((uk5) obj).dismiss();
                return;
            case 11:
                ((kc0) obj).z0();
                return;
            case 12:
                ((yi4) obj).U0();
                return;
            case 13:
                ((yi4) ((kd) obj).b).dismiss();
                return;
            case 14:
                fd9 fd9Var2 = (fd9) ((kd) obj).b;
                if (!fd9Var2.b()) {
                    fd9Var2.setProgress(0.0f);
                    fd9Var2.d();
                    return;
                }
                return;
            case 15:
                ((ej4) obj).c();
                return;
            case 16:
                ck4 ck4Var = (ck4) ((qp0) obj).e;
                if (ck4Var.B0 && (yj3Var = ck4Var.E0) != null) {
                    yj3Var.run();
                    return;
                }
                return;
            case 17:
                bl4 bl4Var = (bl4) obj;
                ci6 ci6Var = bl4Var.s;
                if ((!bl4Var.r || ci6Var.c()) && bl4Var.y != null) {
                    bl4Var.r = true;
                    ci6Var.b = -1L;
                    ci6Var.c = -1L;
                    bl4Var.n.invalidate();
                    yi4.W0(bl4Var.I, bl4Var.y, new nz3(bl4Var, (byte) 27));
                    return;
                }
                return;
            case 18:
                fd9 fd9Var3 = ((cl4) obj).a;
                if (!fd9Var3.b()) {
                    fd9Var3.setProgress(0.0f);
                    fd9Var3.d();
                    return;
                }
                return;
            case 19:
                final fl4 fl4Var = (fl4) obj;
                bl4 bl4Var2 = (bl4) view.getParent();
                final vj7 currentFilter = bl4Var2.getCurrentFilter();
                FiltersSetupActivity filtersSetupActivity = fl4Var.e;
                g16 K = g16.K(filtersSetupActivity, bl4Var2);
                K.b(2131232130, wi6.M0(2131750735, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        vj7 vj7Var = currentFilter;
                        fl4 fl4Var2 = fl4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = vj7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = fl4Var2.e;
                                if (z2) {
                                    Context context = fl4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new qb6(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new kj4(vj7Var, null));
                                return;
                            default:
                                boolean c = vj7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = fl4Var2.e;
                                if (c) {
                                    mr4.X0(filtersSetupActivity3, vj7Var.a, new zh3(fl4Var2, (byte) 9));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M02 = wi6.M0(2131750746, null);
                                de deVar2 = alertDialog$Builder2.a;
                                deVar2.S = M02;
                                deVar2.U = wi6.M0(2131750745, null);
                                alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                                alertDialog$Builder2.j(wi6.M0(2131751554, null), new t64(fl4Var2, vj7Var, (byte) 3));
                                filtersSetupActivity3.showDialog(deVar2);
                                TextView textView = (TextView) deVar2.d(-1);
                                if (textView != null) {
                                    r1c.X(textView, p0c.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                K.b(2131232122, wi6.M0(2131750743, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        vj7 vj7Var = currentFilter;
                        fl4 fl4Var2 = fl4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = vj7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = fl4Var2.e;
                                if (z2) {
                                    Context context = fl4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new qb6(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new kj4(vj7Var, null));
                                return;
                            default:
                                boolean c = vj7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = fl4Var2.e;
                                if (c) {
                                    mr4.X0(filtersSetupActivity3, vj7Var.a, new zh3(fl4Var2, (byte) 9));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M02 = wi6.M0(2131750746, null);
                                de deVar2 = alertDialog$Builder2.a;
                                deVar2.S = M02;
                                deVar2.U = wi6.M0(2131750745, null);
                                alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
                                alertDialog$Builder2.j(wi6.M0(2131751554, null), new t64(fl4Var2, vj7Var, (byte) 3));
                                filtersSetupActivity3.showDialog(deVar2);
                                TextView textView = (TextView) deVar2.d(-1);
                                if (textView != null) {
                                    r1c.X(textView, p0c.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, true);
                if (wi6.a0) {
                    K.i = (byte) 3;
                }
                K.Z(filtersSetupActivity.a.c1(bl4Var2, false));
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
                        bm.E3(i2, ir4Var2, null);
                        cy0.APP_ERROR.a();
                        return;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                            long n = qi3.n((TLRPC.Peer) arrayList3.get(i3));
                            if (arrayList2.contains(Long.valueOf(n))) {
                                arrayList4.add(eVar.getMessagesController().l1(n));
                            }
                        }
                        if (z2) {
                            TLMethod_chatlists_leaveChatlist tLMethod_chatlists_leaveChatlist = new TLMethod_chatlists_leaveChatlist();
                            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                            tLMethod_chatlists_leaveChatlist.chatlist = tL_inputChatlistDialogFilter;
                            tL_inputChatlistDialogFilter.filter_id = i;
                            tLMethod_chatlists_leaveChatlist.peers.addAll(arrayList4);
                            tLMethod_chatlists_joinChatlistInvite = tLMethod_chatlists_leaveChatlist;
                        } else if (tL_chatlists_chatlistUpdates != null) {
                            if (arrayList4.isEmpty()) {
                                TLMethod_chatlists_hideChatlistUpdates tLMethod_chatlists_hideChatlistUpdates = new TLMethod_chatlists_hideChatlistUpdates();
                                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter2 = new TL_chatlists.TL_inputChatlistDialogFilter();
                                tLMethod_chatlists_hideChatlistUpdates.chatlist = tL_inputChatlistDialogFilter2;
                                tL_inputChatlistDialogFilter2.filter_id = i;
                                eVar.getConnectionsManager().sendRequest(tLMethod_chatlists_hideChatlistUpdates, null);
                                eVar.getMessagesController().k2(i);
                                mr4Var.dismiss();
                                return;
                            }
                            TLMethod_chatlists_joinChatlistUpdates tLMethod_chatlists_joinChatlistUpdates = new TLMethod_chatlists_joinChatlistUpdates();
                            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter3 = new TL_chatlists.TL_inputChatlistDialogFilter();
                            tLMethod_chatlists_joinChatlistUpdates.chatlist = tL_inputChatlistDialogFilter3;
                            tL_inputChatlistDialogFilter3.filter_id = i;
                            tLMethod_chatlists_joinChatlistUpdates.peers.addAll(arrayList4);
                            tLMethod_chatlists_joinChatlistInvite = tLMethod_chatlists_joinChatlistUpdates;
                        } else if ((chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && arrayList4.isEmpty()) {
                            mr4Var.dismiss();
                            return;
                        } else {
                            TLMethod_chatlists_joinChatlistInvite tLMethod_chatlists_joinChatlistInvite2 = new TLMethod_chatlists_joinChatlistInvite();
                            tLMethod_chatlists_joinChatlistInvite2.slug = mr4Var.O1;
                            tLMethod_chatlists_joinChatlistInvite2.peers.addAll(arrayList4);
                            tLMethod_chatlists_joinChatlistInvite = tLMethod_chatlists_joinChatlistInvite2;
                        }
                        tr5 parentLayout = eVar.getParentLayout();
                        if (z2) {
                            if (parentLayout != null) {
                                e lastFragment = parentLayout.getLastFragment();
                                if (lastFragment instanceof zv1) {
                                    zv1 zv1Var = (zv1) lastFragment;
                                    zv1Var.h6();
                                    undoView = zv1Var.O3;
                                } else if (lastFragment instanceof om3) {
                                    undoView = ((om3) lastFragment).w3();
                                } else if (lastFragment instanceof FiltersSetupActivity) {
                                    undoView = ((FiltersSetupActivity) lastFragment).d0();
                                } else if (lastFragment instanceof kj4) {
                                    List fragmentStack = parentLayout.getFragmentStack();
                                    if (fragmentStack.size() >= 2 && (xr1.p(2, fragmentStack) instanceof FiltersSetupActivity)) {
                                        lastFragment.finishFragment();
                                        undoView = ((FiltersSetupActivity) xr1.p(2, fragmentStack)).d0();
                                    }
                                }
                                UndoView undoView2 = undoView;
                                if (undoView2 == null) {
                                    mr4Var.c2.a(true);
                                    mr4Var.q2 = eVar.getConnectionsManager().sendRequest(tLMethod_chatlists_joinChatlistInvite, new mo0(mr4Var, lastFragment, arrayList4, (byte) 26));
                                    return;
                                }
                                ArrayList arrayList5 = new ArrayList();
                                for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                                    arrayList5.add(Long.valueOf(qi3.m((TLRPC.InputPeer) arrayList4.get(i4))));
                                }
                                pk7 messagesController = eVar.getMessagesController();
                                ArrayList arrayList6 = messagesController.K0;
                                messagesController.J0 = new ArrayList(messagesController.I0);
                                int i5 = 0;
                                while (i5 < messagesController.J0.size()) {
                                    if (((vj7) messagesController.J0.get(i5)).a == i) {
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
                                Pair pair = new Pair(new p94(messagesController, i, z3, (byte) 2), new ync((byte) 28, messagesController, z3));
                                undoView2.k(0L, 88, mr4Var.T1, Integer.valueOf(arrayList4.size()), new ui4(mr4Var, tLMethod_chatlists_joinChatlistInvite, pair, (byte) 5), (Runnable) pair.second);
                                mr4Var.r2 = true;
                                mr4Var.dismiss();
                                eVar.getMessagesController().k2(i);
                                return;
                            }
                            return;
                        } else if (parentLayout != null) {
                            nx1 nx1Var = new nx1(mr4Var, arrayList4, (byte) 24);
                            if (tL_chatlists_chatlistUpdates != null) {
                                er4Var = new er4(nx1Var, parentLayout);
                            } else {
                                er4Var = new er4(parentLayout, nx1Var);
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < arrayList4.size()) {
                                    if (!mr4Var.Y1.contains(Long.valueOf(qi3.m((TLRPC.InputPeer) arrayList4.get(i6))))) {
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
                            mr4Var.q2 = eVar.getConnectionsManager().sendRequest(tLMethod_chatlists_joinChatlistInvite, new oz3(mr4Var, er4Var, (byte) 6));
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
                    if (nu4Var != null && (ul3Var = ((rl3) nu4Var).a.D0) != null) {
                        ul3Var.R(false);
                    }
                    for (int i7 = 0; i7 < arrayList7.size(); i7++) {
                        if (ou4Var.J != null && ((ml4) arrayList7.get(i7)).h) {
                            ((rl3) ou4Var.J).a((ml4) arrayList7.get(i7));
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
                ((hu) obj).run();
                return;
            case 23:
                ((f62) obj).run();
                return;
            case 24:
                ((f62) obj).run();
                return;
            case 25:
                ((t05) ((s05) obj)).r.dismiss();
                return;
            case 26:
                g15 g15Var = (g15) obj;
                i15 i15Var = g15Var.c;
                int i8 = (i15Var.w1 + 1) % 3;
                i15Var.w1 = i8;
                c15 c15Var = g15Var.b;
                if (c15Var != null) {
                    c15Var.b(i8, true);
                }
                i15Var.A0();
                return;
            case 27:
                s25 s25Var = (s25) obj;
                TextView textView = s25Var.p1;
                g16 I = g16.I(s25Var.c, s25Var.H0, textView);
                int[] iArr = s25.C1;
                for (int i9 = 0; i9 < 6; i9++) {
                    int i10 = iArr[i9];
                    if (i10 == s25Var.x1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    I.h(new d33(s25Var, i10, (byte) 11), wi6.G(i10 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                I.Y(5);
                s25Var.x0(textView, I, true);
                return;
            case 28:
                e35 e35Var = (e35) obj;
                LinkedHashMap linkedHashMap = e35Var.V1;
                if (!linkedHashMap.isEmpty()) {
                    ArrayList arrayList8 = new ArrayList(linkedHashMap.values());
                    e35Var.dismiss();
                    e35Var.Q1.c.a(arrayList8);
                    return;
                }
                return;
            default:
                e45 e45Var = (e45) obj;
                e45Var.z0();
                e45Var.dismiss();
                return;
        }
    }
}
