package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PrivacySettingsActivity;
public final class f implements kfc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final int d;
    public final Object e;

    public f(int i, e eVar, l11 l11Var, ie ieVar) {
        this.a = (byte) 6;
        this.d = i;
        this.b = eVar;
        this.c = l11Var;
        this.e = ieVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        int i;
        ViewGroup k0;
        ArrayList arrayList;
        byte b = this.a;
        TLRPC.WebPage webPage = null;
        int i2 = this.d;
        Object obj3 = this.e;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                b1 b1Var = (b1) obj5;
                yoa yoaVar = (yoa) obj4;
                TLRPC.TL_messages_composeMessageWithAI tL_messages_composeMessageWithAI = (TLRPC.TL_messages_composeMessageWithAI) obj3;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                FrameLayout frameLayout = b1Var.D2;
                b1Var.W2 = -1;
                b1Var.X2 = false;
                if (tL_error != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text)) {
                        um8.u(frameLayout, b1Var.J0, tL_error, false);
                        yoaVar.i(null);
                        b1Var.G2 = true;
                        b1Var.H2 = false;
                        b1Var.u1(true);
                        return;
                    }
                    new d41(frameLayout, b1Var.J0).I(2131624211, nd6.M0(2131754986, null), hm.S2(nd6.M0(2131754987, null))).j();
                    b1Var.H2 = true;
                    b1Var.u1(true);
                    return;
                } else if (tL_composedMessageWithAI == null) {
                    yoaVar.i(null);
                    b1Var.G2 = true;
                    b1Var.H2 = false;
                    b1Var.u1(true);
                    return;
                } else {
                    yoaVar.i(null);
                    b1Var.H2 = false;
                    b1Var.u1(true);
                    b1Var.Y2[i2] = tL_messages_composeMessageWithAI;
                    if (i2 == 0) {
                        b1Var.U1 = false;
                        b1Var.V1 = s67.h0(tL_composedMessageWithAI.result_text, false);
                    } else if (i2 == 1) {
                        b1Var.X1 = false;
                        b1Var.Y1 = s67.h0(tL_composedMessageWithAI.result_text, false);
                    } else if (i2 == 2) {
                        b1Var.a2 = false;
                        TLRPC.TL_textWithEntities tL_textWithEntities = tL_composedMessageWithAI.diff_text;
                        if (tL_textWithEntities != null) {
                            b1Var.b2 = s67.h0(tL_textWithEntities, false);
                            b1Var.d2 = s67.h0(tL_composedMessageWithAI.result_text, false);
                        } else {
                            CharSequence h0 = s67.h0(tL_composedMessageWithAI.result_text, false);
                            b1Var.d2 = h0;
                            b1Var.b2 = h0;
                        }
                    }
                    b1Var.Q2.O(true);
                    return;
                }
            case 1:
                b1 b1Var2 = (b1) obj5;
                yoa yoaVar2 = (yoa) obj4;
                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = (TLRPC.TL_messages_composeRichMessageWithAI) obj3;
                TLRPC.TL_composedRichMessageWithAI tL_composedRichMessageWithAI = (TLRPC.TL_composedRichMessageWithAI) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                FrameLayout frameLayout2 = b1Var2.D2;
                b1Var2.W2 = -1;
                b1Var2.X2 = false;
                if (tL_error2 != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error2.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error2.text)) {
                        um8.u(frameLayout2, b1Var2.J0, tL_error2, false);
                        yoaVar2.i(null);
                        b1Var2.G2 = true;
                        b1Var2.H2 = false;
                        b1Var2.u1(true);
                        return;
                    }
                    new d41(frameLayout2, b1Var2.J0).I(2131624211, nd6.M0(2131754986, null), hm.S2(nd6.M0(2131754987, null))).j();
                    b1Var2.H2 = true;
                    b1Var2.u1(true);
                    return;
                } else if (tL_composedRichMessageWithAI == null) {
                    yoaVar2.i(null);
                    b1Var2.G2 = true;
                    b1Var2.H2 = false;
                    b1Var2.u1(true);
                    return;
                } else {
                    yoaVar2.i(null);
                    b1Var2.H2 = false;
                    b1Var2.u1(true);
                    b1Var2.Z2[i2] = tL_messages_composeRichMessageWithAI;
                    if (i2 == 0) {
                        b1Var2.U1 = false;
                        b1Var2.W1 = tL_composedRichMessageWithAI.result;
                    } else if (i2 == 1) {
                        b1Var2.X1 = false;
                        b1Var2.Z1 = tL_composedRichMessageWithAI.result;
                    } else if (i2 == 2) {
                        b1Var2.a2 = false;
                        b1Var2.c2 = tL_composedRichMessageWithAI.result;
                    }
                    b1Var2.Q2.O(true);
                    return;
                }
            case 2:
                ev evVar = (ev) obj5;
                TLRPC.TL_channels_joinChannel tL_channels_joinChannel = (TLRPC.TL_channels_joinChannel) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                int i3 = this.d;
                if (tL_error3 != null) {
                    hm.c3(new er6(evVar, i3, tL_error3, tL_channels_joinChannel, (byte) 3));
                    return;
                }
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    TLRPC.Updates updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    int i4 = 0;
                    while (true) {
                        if (i4 < updates.updates.size()) {
                            TLRPC.Update update = updates.updates.get(i4);
                            if ((update instanceof TL_update.TL_updateNewChannelMessage) && (((TL_update.TL_updateNewChannelMessage) update).message.action instanceof TLRPC.TL_messageActionChatAddUser)) {
                                z = true;
                            } else {
                                i4++;
                            }
                        } else {
                            z = false;
                        }
                    }
                    ye7.t1(i3).Z3(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    hm.c3(new eh7(i3, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, chat, (byte) 4));
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    ye7.t1(i3).B0(chat.id, true);
                }
                hm.c3(new c1(evVar, (byte) 21));
                hm.d3(new ze(i3, chat, (byte) 2), 1000L);
                nh7 a0 = nh7.a0(i3);
                long j = chat.id;
                a0.T1(-j, j, new ArrayList(), null);
                return;
            case 3:
                ct0 ct0Var = (ct0) obj4;
                kp7[] kp7VarArr = (kp7[]) obj3;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ((int[]) obj5)[0] = -1;
                TLRPC.MessageMedia messageMedia = ((TL_account.webPagePreview) obj).media;
                if (!(messageMedia instanceof TLRPC.TL_messageMediaEmpty)) {
                    TLRPC.WebPage webPage2 = messageMedia.webpage;
                    if (!(webPage2 instanceof TLRPC.TL_webPageEmpty)) {
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            if (webPage2 instanceof TLRPC.TL_webPagePending) {
                                long j2 = webPage2.id;
                                int i5 = this.d;
                                ft0 ft0Var = new ft0(j2, kp7VarArr, i5, ct0Var);
                                kp7VarArr[0] = ft0Var;
                                op7.f(i5).a(ft0Var, 60);
                                return;
                            }
                            if (webPage2 instanceof TLRPC.TL_webPage) {
                                webPage = webPage2;
                            }
                            ct0Var.a(webPage);
                            return;
                        }
                        ct0Var.a(null);
                        return;
                    }
                }
                ct0Var.a(null);
                return;
            case 4:
                b81 b81Var = (b81) obj5;
                Pair pair = (Pair) obj4;
                Long l = (Long) obj;
                if (b81Var.i(pair)) {
                    Object obj6 = this.e;
                    if (obj2 != null && b81Var.b(obj6)) {
                        b81Var.a(pair, obj2);
                        lh lhVar = new lh((Object) b81Var, (Object) pair, obj2, false, (byte) 2);
                        b81Var = b81Var;
                        pair = pair;
                        hm.c3(lhVar);
                    }
                    long longValue = l.longValue();
                    int i6 = this.d;
                    b81Var.f(i6, obj6, longValue, new a81(b81Var, pair, obj2, i6, obj6));
                    return;
                }
                b81Var.a(pair, obj2);
                hm.c3(new lh((Object) b81Var, (Object) pair, obj2, true, (byte) 2));
                return;
            case 5:
                ie[] ieVarArr = (ie[]) obj5;
                e eVar = (e) obj4;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                ie ieVar = ieVarArr[0];
                if (ieVar != null) {
                    ieVar.dismiss();
                    ieVarArr[0] = null;
                }
                if (tL_error5 != null) {
                    d41.b0(eVar).g0(tL_error5, false);
                    return;
                } else if (arrayList2 != null) {
                    if (arrayList2.isEmpty()) {
                        ht2.v(null, 2131751838, d41.b0(eVar), 2131624068, 36);
                        return;
                    } else if (!arrayList2.isEmpty()) {
                        eVar.showDialog(new dq2(eVar, 0L, arrayList2, new i71(eVar, chat2, i2, (byte) 1)));
                        return;
                    } else {
                        d41.b0(eVar).Q(2131624068, 36, "").j();
                        return;
                    }
                } else {
                    return;
                }
            case 6:
                e eVar2 = (e) obj5;
                l11 l11Var = (l11) obj4;
                ie ieVar2 = (ie) obj3;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (updates2 != null && tL_error6 == null) {
                    ye7.t1(i2).Z3(updates2, false);
                }
                hm.c3(new bp1(eVar2, tL_error6, l11Var, ieVar2, false, (byte) 22));
                return;
            case 7:
                qo7 qo7Var = (qo7) obj5;
                oo7 oo7Var = (oo7) obj4;
                Context context = (Context) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                ncc nccVar = (ncc) obj2;
                ArrayList arrayList4 = qo7Var.c;
                if (i2 != 2 || !TextUtils.isEmpty(qo7Var.Q)) {
                    ArrayList arrayList5 = oo7Var.a;
                    int size = arrayList5.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj7 = arrayList5.get(i7);
                        i7++;
                        if (obj7 instanceof s67) {
                            s67 s67Var = (s67) obj7;
                            ArrayList arrayList6 = (ArrayList) oo7Var.c.get(s67Var);
                            int i8 = va4.b;
                            ebc K = ebc.K(va4.class);
                            K.H = s67Var;
                            if (arrayList6 == null) {
                                arrayList = null;
                            } else {
                                arrayList = new ArrayList(arrayList6);
                            }
                            K.I = arrayList;
                            K.d = s67Var.e1();
                            K.C = s67.B0(s67Var.k);
                            arrayList3.add(K);
                        } else if (!arrayList4.isEmpty()) {
                            HashSet hashSet = qo7Var.d;
                            nk7 nk7Var = new nk7(qo7Var, (byte) 4);
                            int i9 = qa4.b;
                            ebc K2 = ebc.K(qa4.class);
                            K2.H = new ra4(arrayList4, hashSet, nk7Var);
                            arrayList3.add(K2);
                        } else if (qo7Var.r) {
                            arrayList3.add(ebc.e(-2, nd6.M0(2131745747, null)));
                        }
                    }
                    if ((i2 != 2 && oo7Var.p) || (!oo7Var.k && oo7Var.l)) {
                        if (oo7Var.n) {
                            ViewGroup viewGroup = oo7Var.i;
                            if (viewGroup == null) {
                                if (i2 == 2) {
                                    viewGroup = qo7Var.l0(context);
                                } else {
                                    viewGroup = qo7Var.k0(context, oo7Var.j);
                                }
                                oo7Var.i = viewGroup;
                            }
                            ebc ebcVar = new ebc(-3);
                            ebcVar.c = viewGroup;
                            ebcVar.A = 0;
                            ebcVar.z = 1;
                            arrayList3.add(ebcVar);
                        } else if (!oo7Var.k && oo7Var.l && (arrayList3.isEmpty() || (oo7Var.m && i2 != 2))) {
                            if (oo7Var.i == null) {
                                if (i2 == 2) {
                                    k0 = qo7Var.l0(context);
                                } else {
                                    k0 = qo7Var.k0(context, oo7Var.j);
                                }
                                oo7Var.i = k0;
                            }
                            if (arrayList3.isEmpty()) {
                                ViewGroup viewGroup2 = oo7Var.i;
                                ebc ebcVar2 = new ebc(-3);
                                ebcVar2.c = viewGroup2;
                                ebcVar2.A = 0;
                                ebcVar2.z = 1;
                                arrayList3.add(ebcVar2);
                            } else {
                                ((ebc) b10.g(1, arrayList3)).j = true;
                                ViewGroup viewGroup3 = oo7Var.i;
                                ebc ebcVar3 = new ebc(-1);
                                ebcVar3.c = viewGroup3;
                                ebcVar3.A = -2;
                                arrayList3.add(ebcVar3);
                            }
                        }
                    } else {
                        int i10 = 0;
                        while (true) {
                            if (oo7Var.a.isEmpty()) {
                                i = 3;
                            } else {
                                i = 1;
                            }
                            if (i10 < i) {
                                arrayList3.add(ebc.q((-10) - i10, 39));
                                i10++;
                            }
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        ((ebc) b10.g(1, arrayList3)).j = true;
                        return;
                    }
                    return;
                }
                return;
            case 8:
                Context context2 = (Context) obj4;
                my0 my0Var = (my0) obj3;
                TL_account.Passkey passkey = (TL_account.Passkey) obj;
                String str = (String) obj2;
                ((c61) obj5).setLoading(false);
                if (!"CANCELLED".equalsIgnoreCase(str)) {
                    if ("EMPTY".equalsIgnoreCase(str)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context2);
                        String M0 = nd6.M0(2131747327, null);
                        ie ieVar3 = alertDialog$Builder.a;
                        ieVar3.S = M0;
                        ieVar3.U = nd6.M0(2131747328, null);
                        alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                        ieVar3.setOnDismissListener(new o1(my0Var, (byte) 27));
                        alertDialog$Builder.o();
                        return;
                    }
                    e S = LaunchActivity.S();
                    if (S != null) {
                        if (str != null) {
                            new d41(my0Var.F, my0Var.J0).f0(str, false);
                            return;
                        } else if (passkey != null) {
                            ye7.t1(i2).w4(0L, "SETUP_PASSKEY");
                            if (S instanceof PasskeysActivity) {
                                my0Var.dismiss();
                                ((PasskeysActivity) S).Z(passkey);
                                return;
                            } else if (S instanceof PrivacySettingsActivity) {
                                my0Var.dismiss();
                                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) S;
                                ArrayList arrayList7 = privacySettingsActivity.e;
                                if (arrayList7 == null) {
                                    arrayList7 = new ArrayList();
                                }
                                arrayList7.add(passkey);
                                privacySettingsActivity.F0(true);
                                S.presentFragment(new PasskeysActivity(arrayList7));
                                return;
                            } else {
                                ConnectionsManager.getInstance(i2).sendRequestTyped(new TL_account.getPasskeys(), new lc((byte) 0), new p(my0Var, passkey, str, (byte) 24));
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 9:
                boolean[] zArr = (boolean[]) obj5;
                Context context3 = (Context) obj4;
                wqb wqbVar = (wqb) obj3;
                Long l2 = (Long) obj;
                String str2 = (String) obj2;
                if (l2 != null && l2.longValue() != 0) {
                    int i11 = this.d;
                    gx4.c(i11).j(l2.longValue(), new h36(zArr, context3, wqbVar, i11, str2, (byte) 1));
                    return;
                }
                zArr[0] = false;
                return;
            case 10:
                boolean[] zArr2 = (boolean[]) obj5;
                ArrayList arrayList8 = (ArrayList) obj4;
                kfc kfcVar = (kfc) obj3;
                String str3 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (!zArr2[0]) {
                    if (str3 != null) {
                        arrayList8.set(i2, str3);
                        for (int i12 = 0; i12 < arrayList8.size(); i12++) {
                            if (arrayList8.get(i12) == null) {
                                return;
                            }
                        }
                        zArr2[0] = true;
                        kfcVar.a(TextUtils.join("", arrayList8), Boolean.FALSE);
                        return;
                    }
                    zArr2[0] = true;
                    kfcVar.a(null, bool);
                    return;
                }
                return;
            default:
                wqb wqbVar2 = (wqb) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str4 = (String) obj2;
                ((Runnable[]) obj5)[0] = null;
                TextView textView = ((TextView[]) obj4)[0];
                if (textView != null && wallettransaction != null) {
                    long j3 = wallettransaction.fee;
                    if (j3 > 0) {
                        textView.setText(ytc.p0(i2, j3, wqbVar2));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public f(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = i;
        this.c = obj2;
        this.e = obj3;
    }

    public f(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = i;
        this.e = obj3;
    }

    public f(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.d = i;
    }
}
