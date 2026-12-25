package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_account_getPasskeys;
import org.telegram.tlgen.TLMethod_channels_joinChannel;
import org.telegram.tlgen.TLMethod_messages_composeMessageWithAI;
import org.telegram.tlgen.TLMethod_messages_composeRichMessageWithAI;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PrivacySettingsActivity;
public final class e implements vwc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final int d;
    public final Object e;

    public e(int i, org.telegram.ui.ActionBar.e eVar, j31 j31Var, ef efVar) {
        this.a = (byte) 6;
        this.d = i;
        this.b = eVar;
        this.c = j31Var;
        this.e = efVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        byte b = this.a;
        TLRPC.WebPage webPage = null;
        int i = this.d;
        boolean z2 = false;
        Object obj3 = this.e;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                a1 a1Var = (a1) obj5;
                q4b q4bVar = (q4b) obj4;
                TLMethod_messages_composeMessageWithAI tLMethod_messages_composeMessageWithAI = (TLMethod_messages_composeMessageWithAI) obj3;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                FrameLayout frameLayout = a1Var.C2;
                a1Var.V2 = -1;
                a1Var.W2 = false;
                if (tL_error != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text)) {
                        k09.v(frameLayout, a1Var.K0, tL_error, false);
                        q4bVar.i(null);
                        a1Var.F2 = true;
                        a1Var.G2 = false;
                        a1Var.p1(true);
                        return;
                    }
                    new b61(frameLayout, a1Var.K0).I(2131624228, uo6.M0(2131754986, null), cn.W2(uo6.M0(2131754987, null))).j();
                    a1Var.G2 = true;
                    a1Var.p1(true);
                    return;
                } else if (tL_composedMessageWithAI == null) {
                    q4bVar.i(null);
                    a1Var.F2 = true;
                    a1Var.G2 = false;
                    a1Var.p1(true);
                    return;
                } else {
                    q4bVar.i(null);
                    a1Var.G2 = false;
                    a1Var.p1(true);
                    a1Var.X2[i] = tLMethod_messages_composeMessageWithAI;
                    if (i == 0) {
                        a1Var.T1 = false;
                        a1Var.U1 = qh7.i0(tL_composedMessageWithAI.result_text, false);
                    } else if (i == 1) {
                        a1Var.W1 = false;
                        a1Var.X1 = qh7.i0(tL_composedMessageWithAI.result_text, false);
                    } else if (i == 2) {
                        a1Var.Z1 = false;
                        TLRPC.TL_textWithEntities tL_textWithEntities = tL_composedMessageWithAI.diff_text;
                        if (tL_textWithEntities != null) {
                            a1Var.a2 = qh7.i0(tL_textWithEntities, false);
                            a1Var.c2 = qh7.i0(tL_composedMessageWithAI.result_text, false);
                        } else {
                            CharSequence i0 = qh7.i0(tL_composedMessageWithAI.result_text, false);
                            a1Var.c2 = i0;
                            a1Var.a2 = i0;
                        }
                    }
                    a1Var.P2.O(true);
                    return;
                }
            case 1:
                a1 a1Var2 = (a1) obj5;
                q4b q4bVar2 = (q4b) obj4;
                TLMethod_messages_composeRichMessageWithAI tLMethod_messages_composeRichMessageWithAI = (TLMethod_messages_composeRichMessageWithAI) obj3;
                TLRPC.TL_composedRichMessageWithAI tL_composedRichMessageWithAI = (TLRPC.TL_composedRichMessageWithAI) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                FrameLayout frameLayout2 = a1Var2.C2;
                a1Var2.V2 = -1;
                a1Var2.W2 = false;
                if (tL_error2 != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error2.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error2.text)) {
                        k09.v(frameLayout2, a1Var2.K0, tL_error2, false);
                        q4bVar2.i(null);
                        a1Var2.F2 = true;
                        a1Var2.G2 = false;
                        a1Var2.p1(true);
                        return;
                    }
                    new b61(frameLayout2, a1Var2.K0).I(2131624228, uo6.M0(2131754986, null), cn.W2(uo6.M0(2131754987, null))).j();
                    a1Var2.G2 = true;
                    a1Var2.p1(true);
                    return;
                } else if (tL_composedRichMessageWithAI == null) {
                    q4bVar2.i(null);
                    a1Var2.F2 = true;
                    a1Var2.G2 = false;
                    a1Var2.p1(true);
                    return;
                } else {
                    q4bVar2.i(null);
                    a1Var2.G2 = false;
                    a1Var2.p1(true);
                    a1Var2.Y2[i] = tLMethod_messages_composeRichMessageWithAI;
                    if (i == 0) {
                        a1Var2.T1 = false;
                        a1Var2.V1 = tL_composedRichMessageWithAI.result;
                    } else if (i == 1) {
                        a1Var2.W1 = false;
                        a1Var2.Y1 = tL_composedRichMessageWithAI.result;
                    } else if (i == 2) {
                        a1Var2.Z1 = false;
                        a1Var2.b2 = tL_composedRichMessageWithAI.result;
                    }
                    a1Var2.P2.O(true);
                    return;
                }
            case 2:
                dw dwVar = (dw) obj5;
                TLMethod_channels_joinChannel tLMethod_channels_joinChannel = (TLMethod_channels_joinChannel) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                int i2 = this.d;
                if (tL_error3 != null) {
                    cn.g3(new g27(dwVar, i2, tL_error3, tLMethod_channels_joinChannel, (byte) 3));
                    return;
                }
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    TLRPC.Updates updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    int i3 = 0;
                    while (true) {
                        if (i3 < updates.updates.size()) {
                            TLRPC.Update update = updates.updates.get(i3);
                            if ((update instanceof TL_update.TL_updateNewChannelMessage) && (((TL_update.TL_updateNewChannelMessage) update).message.action instanceof TLRPC.TL_messageActionChatAddUser)) {
                                z = true;
                            } else {
                                i3++;
                            }
                        } else {
                            z = false;
                        }
                    }
                    cq7.w1(i2).e4(updates, false);
                    z2 = z;
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    cn.g3(new gs7(i2, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, chat, (byte) 4));
                    z2 = true;
                }
                if (!z2) {
                    cq7.w1(i2).C0(chat.id, true);
                }
                cn.g3(new b1(dwVar, (byte) 22));
                cn.h3(new cf(i2, chat, (byte) 3), 1000L);
                qs7 a0 = qs7.a0(i2);
                long j = chat.id;
                a0.W1(-j, j, new ArrayList(), null);
                return;
            case 3:
                xu0 xu0Var = (xu0) obj4;
                r28[] r28VarArr = (r28[]) obj3;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ((int[]) obj5)[0] = -1;
                TLRPC.MessageMedia messageMedia = ((TL_account.webPagePreview) obj).media;
                if (!(messageMedia instanceof TLRPC.TL_messageMediaEmpty)) {
                    TLRPC.WebPage webPage2 = messageMedia.webpage;
                    if (!(webPage2 instanceof TLRPC.TL_webPageEmpty)) {
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            if (webPage2 instanceof TLRPC.TL_webPagePending) {
                                long j2 = webPage2.id;
                                int i4 = this.d;
                                av0 av0Var = new av0(j2, r28VarArr, i4, xu0Var);
                                r28VarArr[0] = av0Var;
                                v28.f(i4).a(av0Var, 62);
                                return;
                            }
                            if (webPage2 instanceof TLRPC.TL_webPage) {
                                webPage = webPage2;
                            }
                            xu0Var.a(webPage);
                            return;
                        }
                        xu0Var.a(null);
                        return;
                    }
                }
                xu0Var.a(null);
                return;
            case 4:
                da1 da1Var = (da1) obj5;
                Pair pair = (Pair) obj4;
                Long l = (Long) obj;
                if (da1Var.i(pair)) {
                    Object obj6 = this.e;
                    if (obj2 != null && da1Var.b(obj6)) {
                        da1Var.a(pair, obj2);
                        gi giVar = new gi((Object) da1Var, (Object) pair, obj2, false, (byte) 2);
                        da1Var = da1Var;
                        pair = pair;
                        cn.g3(giVar);
                    }
                    long longValue = l.longValue();
                    int i5 = this.d;
                    da1Var.f(i5, obj6, longValue, new ca1(da1Var, pair, obj2, i5, obj6));
                    return;
                }
                da1Var.a(pair, obj2);
                cn.g3(new gi((Object) da1Var, (Object) pair, obj2, true, (byte) 2));
                return;
            case 5:
                ef[] efVarArr = (ef[]) obj5;
                org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) obj4;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                ef efVar = efVarArr[0];
                if (efVar != null) {
                    efVar.dismiss();
                    efVarArr[0] = null;
                }
                if (tL_error5 != null) {
                    b61.b0(eVar).g0(tL_error5, false);
                    return;
                } else if (arrayList != null) {
                    if (arrayList.isEmpty()) {
                        yw2.v(null, 2131751828, b61.b0(eVar), 2131624084, 36);
                        return;
                    } else if (!arrayList.isEmpty()) {
                        eVar.showDialog(new ot2(eVar, 0L, arrayList, new j91(eVar, chat2, i, (byte) 1)));
                        return;
                    } else {
                        b61.b0(eVar).Q(2131624084, 36, "").j();
                        return;
                    }
                } else {
                    return;
                }
            case 6:
                org.telegram.ui.ActionBar.e eVar2 = (org.telegram.ui.ActionBar.e) obj5;
                j31 j31Var = (j31) obj4;
                ef efVar2 = (ef) obj3;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (updates2 != null && tL_error6 == null) {
                    cq7.w1(i).e4(updates2, false);
                }
                cn.g3(new br1(eVar2, tL_error6, j31Var, efVar2));
                return;
            case 7:
                jtc jtcVar = (jtc) obj2;
                ((o08) obj5).h1(i, (k08) obj4, (Context) obj3, (ArrayList) obj);
                return;
            case 8:
                Context context = (Context) obj4;
                h01 h01Var = (h01) obj3;
                TL_account.Passkey passkey = (TL_account.Passkey) obj;
                String str = (String) obj2;
                ((d81) obj5).setLoading(false);
                if (!"CANCELLED".equalsIgnoreCase(str)) {
                    if ("EMPTY".equalsIgnoreCase(str)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                        String M0 = uo6.M0(2131747197, null);
                        ef efVar3 = alertDialog$Builder.a;
                        efVar3.V = M0;
                        efVar3.X = uo6.M0(2131747198, null);
                        alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                        efVar3.setOnDismissListener(new n1(h01Var, (byte) 28));
                        alertDialog$Builder.o();
                        return;
                    }
                    org.telegram.ui.ActionBar.e T = LaunchActivity.T();
                    if (T != null) {
                        if (str != null) {
                            new b61(h01Var.H, h01Var.K0).f0(str, false);
                            return;
                        } else if (passkey != null) {
                            cq7.w1(i).B4(0L, "SETUP_PASSKEY");
                            if (T instanceof PasskeysActivity) {
                                h01Var.dismiss();
                                ((PasskeysActivity) T).g0(passkey);
                                return;
                            } else if (T instanceof PrivacySettingsActivity) {
                                h01Var.dismiss();
                                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) T;
                                ArrayList arrayList2 = privacySettingsActivity.e;
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                }
                                arrayList2.add(passkey);
                                privacySettingsActivity.N0(true);
                                T.presentFragment(new PasskeysActivity(arrayList2));
                                return;
                            } else {
                                ConnectionsManager.getInstance(i).sendRequestTyped(new TLMethod_account_getPasskeys(), new oc((byte) 0), new o(h01Var, passkey, str, (byte) 26));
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
                Context context2 = (Context) obj4;
                z6c z6cVar = (z6c) obj3;
                Long l2 = (Long) obj;
                String str2 = (String) obj2;
                if (l2 != null && l2.longValue() != 0) {
                    int i6 = this.d;
                    k55.c(i6).j(l2.longValue(), new me6((byte) 1, i6, zArr, context2, z6cVar, str2));
                    return;
                }
                zArr[0] = false;
                return;
            case 10:
                boolean[] zArr2 = (boolean[]) obj5;
                ArrayList arrayList3 = (ArrayList) obj4;
                vwc vwcVar = (vwc) obj3;
                String str3 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (!zArr2[0]) {
                    if (str3 != null) {
                        arrayList3.set(i, str3);
                        for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                            if (arrayList3.get(i7) == null) {
                                return;
                            }
                        }
                        zArr2[0] = true;
                        vwcVar.a(TextUtils.join("", arrayList3), Boolean.FALSE);
                        return;
                    }
                    zArr2[0] = true;
                    vwcVar.a(null, bool);
                    return;
                }
                return;
            default:
                z6c z6cVar2 = (z6c) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str4 = (String) obj2;
                ((Runnable[]) obj5)[0] = null;
                TextView textView = ((TextView[]) obj4)[0];
                if (textView != null && wallettransaction != null) {
                    long j3 = wallettransaction.fee;
                    if (j3 > 0) {
                        textView.setText(ycd.x0(i, j3, z6cVar2));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public e(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = i;
        this.c = obj2;
        this.e = obj3;
    }

    public e(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = i;
        this.e = obj3;
    }

    public e(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.d = i;
    }
}
