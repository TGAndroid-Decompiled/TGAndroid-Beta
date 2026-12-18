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
public final class kk3 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public kk3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        lm3 lm3Var;
        TL_chatlists.TL_chatlists_joinChatlistInvite tL_chatlists_joinChatlistInvite;
        bv4 bv4Var;
        io3 io3Var;
        boolean z;
        byte b = this.a;
        UndoView undoView = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                final nk3 nk3Var = (nk3) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nk3Var.getContext());
                String M0 = on6.M0(2131752057, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = on6.M0(2131752055, null);
                alertDialog$Builder.g(on6.M0(2131752564, null), new wd() {
                    @Override
                    public final void p(ee eeVar2, int i) {
                        byte b2 = r2;
                        nk3 nk3Var2 = nk3Var;
                        switch (b2) {
                            case 0:
                                nk3Var2.dismiss();
                                return;
                            default:
                                nk3Var2.dismiss();
                                yk2 yk2Var = nk3Var2.T1;
                                ((c91) yk2Var.c).m0(nk3Var2.S1, nk3Var2.V1, nk3Var2.a2);
                                return;
                        }
                    }
                });
                alertDialog$Builder.j(on6.M0(2131752060, null), new wd() {
                    @Override
                    public final void p(ee eeVar2, int i) {
                        byte b2 = r2;
                        nk3 nk3Var2 = nk3Var;
                        switch (b2) {
                            case 0:
                                nk3Var2.dismiss();
                                return;
                            default:
                                nk3Var2.dismiss();
                                yk2 yk2Var = nk3Var2.T1;
                                ((c91) yk2Var.c).m0(nk3Var2.S1, nk3Var2.V1, nk3Var2.a2);
                                return;
                        }
                    }
                });
                eeVar.show();
                eeVar.i();
                return;
            case 1:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ((ActionBarPopupWindow$ActionBarPopupWindowLayout[]) obj)[0];
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                    return;
                }
                return;
            case 2:
                mp3 mp3Var = (mp3) obj;
                ep7.s1(mp3Var.J).s.clear();
                ep7.e1().edit().remove("installReferer").commit();
                mp3Var.f();
                return;
            case 3:
                ei9 ei9Var = ((zp3) obj).f;
                if (!ei9Var.b()) {
                    ei9Var.setProgress(0.0f);
                    ei9Var.d();
                    return;
                }
                return;
            case 4:
                ((qq3) obj).run();
                return;
            case 5:
                ((vv3) obj).a();
                return;
            case 6:
                ((h44) obj).C0();
                return;
            case 7:
                Runnable runnable = ((t44) obj).U;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 8:
                t64 t64Var = (t64) obj;
                i84 i84Var = t64Var.J;
                ArrayList arrayList = i84Var.r1;
                if (arrayList != null && !arrayList.isEmpty() && ((TLRPC.StickerSetCovered) arrayList.get(0)).set != null) {
                    ep7.s1(i84Var.g1).e4.edit().putLong("emoji_featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                    t64 t64Var2 = i84Var.V;
                    if (t64Var2 != null) {
                        t64Var2.q(1, 3);
                    }
                    o64 o64Var = i84Var.M;
                    if (o64Var != null) {
                        o64Var.p(i84Var.getEmojipacks());
                    }
                    t64Var.H();
                    return;
                }
                return;
            case 9:
                sf4 sf4Var = (sf4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = sf4Var.getStickerSet();
                i84 i84Var2 = ((d84) obj).U;
                LongSparseArray longSparseArray = i84Var2.C1;
                LongSparseArray longSparseArray2 = i84Var2.D1;
                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                    if (sf4Var.r) {
                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                        i84Var2.x1.i(sf4Var.getStickerSet());
                        return;
                    }
                    sf4Var.b(true, true);
                    longSparseArray.put(stickerSet.set.id, stickerSet);
                    i84Var2.x1.q(sf4Var.getStickerSet());
                    return;
                }
                return;
            case 10:
                ((pd4) obj).dismiss();
                return;
            case 11:
                ((vc0) obj).x0();
                return;
            case 12:
                ((pm4) obj).T0();
                return;
            case 13:
                ((pm4) ((ld) obj).b).dismiss();
                return;
            case 14:
                ei9 ei9Var2 = (ei9) ((ld) obj).b;
                if (!ei9Var2.b()) {
                    ei9Var2.setProgress(0.0f);
                    ei9Var2.d();
                    return;
                }
                return;
            case 15:
                ((vm4) obj).c();
                return;
            case 16:
                wn4 wn4Var = (wn4) ((iq0) obj).e;
                if (wn4Var.E0 && (lm3Var = wn4Var.H0) != null) {
                    lm3Var.run();
                    return;
                }
                return;
            case 17:
                vo4 vo4Var = (vo4) obj;
                um6 um6Var = vo4Var.s;
                if ((!vo4Var.r || um6Var.c()) && vo4Var.y != null) {
                    vo4Var.r = true;
                    um6Var.b = -1L;
                    um6Var.c = -1L;
                    vo4Var.n.invalidate();
                    pm4.V0(vo4Var.L, vo4Var.y, new b24(vo4Var, (byte) 29));
                    return;
                }
                return;
            case 18:
                ei9 ei9Var3 = ((wo4) obj).a;
                if (!ei9Var3.b()) {
                    ei9Var3.setProgress(0.0f);
                    ei9Var3.d();
                    return;
                }
                return;
            case 19:
                final zo4 zo4Var = (zo4) obj;
                vo4 vo4Var2 = (vo4) view.getParent();
                final ko7 currentFilter = vo4Var2.getCurrentFilter();
                FiltersSetupActivity filtersSetupActivity = zo4Var.e;
                y56 K = y56.K(filtersSetupActivity, vo4Var2);
                K.b(2131232130, on6.M0(2131750738, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        ko7 ko7Var = currentFilter;
                        zo4 zo4Var2 = zo4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = ko7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = zo4Var2.e;
                                if (z2) {
                                    Context context = zo4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new ig6(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new bn4(ko7Var, null));
                                return;
                            default:
                                boolean c = ko7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = zo4Var2.e;
                                if (c) {
                                    jv4.W0(filtersSetupActivity3, ko7Var.a, new gp3(zo4Var2, (byte) 8));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M02 = on6.M0(2131750749, null);
                                ee eeVar2 = alertDialog$Builder2.a;
                                eeVar2.V = M02;
                                eeVar2.X = on6.M0(2131750748, null);
                                alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                                alertDialog$Builder2.j(on6.M0(2131751557, null), new p34(zo4Var2, ko7Var, (byte) 4));
                                filtersSetupActivity3.showDialog(eeVar2);
                                TextView textView = (TextView) eeVar2.d(-1);
                                if (textView != null) {
                                    m7c.X(textView, j6c.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, false);
                K.b(2131232122, on6.M0(2131750746, null), new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        byte b2 = r3;
                        ko7 ko7Var = currentFilter;
                        zo4 zo4Var2 = zo4Var;
                        switch (b2) {
                            case 0:
                                boolean z2 = ko7Var.p;
                                FiltersSetupActivity filtersSetupActivity2 = zo4Var2.e;
                                if (z2) {
                                    Context context = zo4Var2.d;
                                    i = ((e) filtersSetupActivity2).currentAccount;
                                    filtersSetupActivity2.showDialog(new ig6(3, i, null, context, filtersSetupActivity2));
                                    return;
                                }
                                filtersSetupActivity2.presentFragment(new bn4(ko7Var, null));
                                return;
                            default:
                                boolean c = ko7Var.c();
                                FiltersSetupActivity filtersSetupActivity3 = zo4Var2.e;
                                if (c) {
                                    jv4.W0(filtersSetupActivity3, ko7Var.a, new gp3(zo4Var2, (byte) 8));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(filtersSetupActivity3.getParentActivity());
                                String M02 = on6.M0(2131750749, null);
                                ee eeVar2 = alertDialog$Builder2.a;
                                eeVar2.V = M02;
                                eeVar2.X = on6.M0(2131750748, null);
                                alertDialog$Builder2.g(on6.M0(2131752564, null), null);
                                alertDialog$Builder2.j(on6.M0(2131751557, null), new p34(zo4Var2, ko7Var, (byte) 4));
                                filtersSetupActivity3.showDialog(eeVar2);
                                TextView textView = (TextView) eeVar2.d(-1);
                                if (textView != null) {
                                    m7c.X(textView, j6c.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                }, true);
                if (on6.a0) {
                    K.i = (byte) 3;
                }
                K.Z(filtersSetupActivity.a.b1(vo4Var2, false));
                K.c0();
                return;
            case 20:
                jv4 jv4Var = (jv4) obj;
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = jv4Var.U1;
                TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = jv4Var.T1;
                ArrayList arrayList2 = jv4Var.c2;
                boolean z2 = jv4Var.V1;
                ArrayList arrayList3 = jv4Var.a2;
                int i = jv4Var.S1;
                e eVar = jv4Var.q1;
                fv4 fv4Var = jv4Var.f2;
                if (fv4Var == null || !fv4Var.r) {
                    if (arrayList3 == null) {
                        jv4Var.dismiss();
                        return;
                    } else if (arrayList3.isEmpty() && !z2) {
                        jv4Var.dismiss();
                        return;
                    } else if (arrayList2.isEmpty() && (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite)) {
                        fv4 fv4Var2 = jv4Var.f2;
                        int i2 = -jv4Var.w2;
                        jv4Var.w2 = i2;
                        cm.D3(i2, fv4Var2, null);
                        uy0.APP_ERROR.a();
                        return;
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                            long n = gl3.n((TLRPC.Peer) arrayList3.get(i3));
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
                                jv4Var.dismiss();
                                return;
                            }
                            TL_chatlists.TL_chatlists_joinChatlistUpdates tL_chatlists_joinChatlistUpdates = new TL_chatlists.TL_chatlists_joinChatlistUpdates();
                            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter3 = new TL_chatlists.TL_inputChatlistDialogFilter();
                            tL_chatlists_joinChatlistUpdates.chatlist = tL_inputChatlistDialogFilter3;
                            tL_inputChatlistDialogFilter3.filter_id = i;
                            tL_chatlists_joinChatlistUpdates.peers.addAll(arrayList4);
                            tL_chatlists_joinChatlistInvite = tL_chatlists_joinChatlistUpdates;
                        } else if ((chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && arrayList4.isEmpty()) {
                            jv4Var.dismiss();
                            return;
                        } else {
                            TL_chatlists.TL_chatlists_joinChatlistInvite tL_chatlists_joinChatlistInvite2 = new TL_chatlists.TL_chatlists_joinChatlistInvite();
                            tL_chatlists_joinChatlistInvite2.slug = jv4Var.R1;
                            tL_chatlists_joinChatlistInvite2.peers.addAll(arrayList4);
                            tL_chatlists_joinChatlistInvite = tL_chatlists_joinChatlistInvite2;
                        }
                        aw5 parentLayout = eVar.getParentLayout();
                        if (z2) {
                            if (parentLayout != null) {
                                e lastFragment = parentLayout.getLastFragment();
                                if (lastFragment instanceof zw1) {
                                    zw1 zw1Var = (zw1) lastFragment;
                                    zw1Var.o6();
                                    undoView = zw1Var.Q3;
                                } else if (lastFragment instanceof bp3) {
                                    undoView = ((bp3) lastFragment).D3();
                                } else if (lastFragment instanceof FiltersSetupActivity) {
                                    undoView = ((FiltersSetupActivity) lastFragment).k0();
                                } else if (lastFragment instanceof bn4) {
                                    List fragmentStack = parentLayout.getFragmentStack();
                                    if (fragmentStack.size() >= 2 && (fr1.n(2, fragmentStack) instanceof FiltersSetupActivity)) {
                                        lastFragment.finishFragment();
                                        undoView = ((FiltersSetupActivity) fr1.n(2, fragmentStack)).k0();
                                    }
                                }
                                UndoView undoView2 = undoView;
                                if (undoView2 == null) {
                                    jv4Var.f2.a(true);
                                    jv4Var.t2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new ep0(jv4Var, lastFragment, arrayList4, (byte) 26));
                                    return;
                                }
                                ArrayList arrayList5 = new ArrayList();
                                for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                                    arrayList5.add(Long.valueOf(gl3.m((TLRPC.InputPeer) arrayList4.get(i4))));
                                }
                                ep7 messagesController = eVar.getMessagesController();
                                ArrayList arrayList6 = messagesController.N0;
                                messagesController.M0 = new ArrayList(messagesController.L0);
                                int i5 = 0;
                                while (i5 < messagesController.M0.size()) {
                                    if (((ko7) messagesController.M0.get(i5)).a == i) {
                                        messagesController.M0.remove(i5);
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
                                Pair pair = new Pair(new wc4(messagesController, i, z3, (byte) 2), new ytc((byte) 28, messagesController, z3));
                                undoView2.k(0L, 88, jv4Var.W1, Integer.valueOf(arrayList4.size()), new dn4(jv4Var, tL_chatlists_joinChatlistInvite, pair, (byte) 3), (Runnable) pair.second);
                                jv4Var.u2 = true;
                                jv4Var.dismiss();
                                eVar.getMessagesController().i2(i);
                                return;
                            }
                            return;
                        } else if (parentLayout != null) {
                            py1 py1Var = new py1(jv4Var, arrayList4, (byte) 23);
                            if (tL_chatlists_chatlistUpdates != null) {
                                bv4Var = new bv4(py1Var, parentLayout);
                            } else {
                                bv4Var = new bv4(parentLayout, py1Var);
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < arrayList4.size()) {
                                    if (!jv4Var.b2.contains(Long.valueOf(gl3.m((TLRPC.InputPeer) arrayList4.get(i6))))) {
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
                            jv4Var.f2.a(true);
                            jv4Var.t2 = eVar.getConnectionsManager().sendRequest(tL_chatlists_joinChatlistInvite, new i24(jv4Var, bv4Var, (byte) 5));
                            return;
                        } else {
                            return;
                        }
                    }
                }
                return;
            case 21:
                ky4 ky4Var = (ky4) obj;
                ArrayList arrayList7 = ky4Var.K;
                if (ky4Var.e()) {
                    jy4 jy4Var = ky4Var.M;
                    if (jy4Var != null && (io3Var = ((fo3) jy4Var).a.G0) != null) {
                        io3Var.R(false);
                    }
                    for (int i7 = 0; i7 < arrayList7.size(); i7++) {
                        if (ky4Var.M != null && ((hp4) arrayList7.get(i7)).h) {
                            ((fo3) ky4Var.M).a((hp4) arrayList7.get(i7));
                        }
                    }
                    ky4Var.d();
                    return;
                }
                Runnable runnable2 = ky4Var.H;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                } else {
                    ky4Var.r.getText().clear();
                    return;
                }
            case 22:
                ((ju) obj).run();
                return;
            case 23:
                ((n72) obj).run();
                return;
            case 24:
                ((n72) obj).run();
                return;
            case 25:
                ((o45) ((n45) obj)).r.dismiss();
                return;
            case 26:
                a55 a55Var = (a55) obj;
                c55 c55Var = a55Var.c;
                int i8 = (c55Var.z1 + 1) % 3;
                c55Var.z1 = i8;
                w45 w45Var = a55Var.b;
                if (w45Var != null) {
                    w45Var.b(i8, true);
                }
                c55Var.y0();
                return;
            case 27:
                l65 l65Var = (l65) obj;
                TextView textView = l65Var.s1;
                y56 I = y56.I(l65Var.c, l65Var.K0, textView);
                int[] iArr = l65.F1;
                for (int i9 = 0; i9 < 6; i9++) {
                    int i10 = iArr[i9];
                    if (i10 == l65Var.A1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    I.h(new k43(l65Var, i10, (byte) 12), on6.G(i10 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                I.Y(5);
                l65Var.v0(textView, I, true);
                return;
            case 28:
                y65 y65Var = (y65) obj;
                LinkedHashMap linkedHashMap = y65Var.Y1;
                if (!linkedHashMap.isEmpty()) {
                    ArrayList arrayList8 = new ArrayList(linkedHashMap.values());
                    y65Var.dismiss();
                    y65Var.T1.c.a(arrayList8);
                    return;
                }
                return;
            default:
                x75 x75Var = (x75) obj;
                x75Var.x0();
                x75Var.dismiss();
                return;
        }
    }
}
