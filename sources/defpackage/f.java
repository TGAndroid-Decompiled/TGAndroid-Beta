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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PrivacySettingsActivity;
public final class f implements qkc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final int d;
    public final Object e;

    public f(int i, e eVar, u11 u11Var, ce ceVar) {
        this.a = (byte) 6;
        this.d = i;
        this.b = eVar;
        this.c = u11Var;
        this.e = ceVar;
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
                b1 b1Var = (b1) obj5;
                kua kuaVar = (kua) obj4;
                TLRPC.TL_messages_composeMessageWithAI tL_messages_composeMessageWithAI = (TLRPC.TL_messages_composeMessageWithAI) obj3;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                FrameLayout frameLayout = b1Var.z2;
                b1Var.S2 = -1;
                b1Var.T2 = false;
                if (tL_error != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text)) {
                        zr8.u(frameLayout, b1Var.H0, tL_error, false);
                        kuaVar.i(null);
                        b1Var.C2 = true;
                        b1Var.D2 = false;
                        b1Var.o1(true);
                        return;
                    }
                    new m41(frameLayout, b1Var.H0).I(2131624214, jh6.M0(2131754986, null), am.V2(jh6.M0(2131754987, null))).j();
                    b1Var.D2 = true;
                    b1Var.o1(true);
                    return;
                } else if (tL_composedMessageWithAI == null) {
                    kuaVar.i(null);
                    b1Var.C2 = true;
                    b1Var.D2 = false;
                    b1Var.o1(true);
                    return;
                } else {
                    kuaVar.i(null);
                    b1Var.D2 = false;
                    b1Var.o1(true);
                    b1Var.U2[i] = tL_messages_composeMessageWithAI;
                    if (i == 0) {
                        b1Var.Q1 = false;
                        b1Var.R1 = ca7.h0(tL_composedMessageWithAI.result_text, false);
                    } else if (i == 1) {
                        b1Var.T1 = false;
                        b1Var.U1 = ca7.h0(tL_composedMessageWithAI.result_text, false);
                    } else if (i == 2) {
                        b1Var.W1 = false;
                        TLRPC.TL_textWithEntities tL_textWithEntities = tL_composedMessageWithAI.diff_text;
                        if (tL_textWithEntities != null) {
                            b1Var.X1 = ca7.h0(tL_textWithEntities, false);
                            b1Var.Z1 = ca7.h0(tL_composedMessageWithAI.result_text, false);
                        } else {
                            CharSequence h0 = ca7.h0(tL_composedMessageWithAI.result_text, false);
                            b1Var.Z1 = h0;
                            b1Var.X1 = h0;
                        }
                    }
                    b1Var.M2.O(true);
                    return;
                }
            case 1:
                b1 b1Var2 = (b1) obj5;
                kua kuaVar2 = (kua) obj4;
                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = (TLRPC.TL_messages_composeRichMessageWithAI) obj3;
                TLRPC.TL_composedRichMessageWithAI tL_composedRichMessageWithAI = (TLRPC.TL_composedRichMessageWithAI) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                FrameLayout frameLayout2 = b1Var2.z2;
                b1Var2.S2 = -1;
                b1Var2.T2 = false;
                if (tL_error2 != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error2.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error2.text)) {
                        zr8.u(frameLayout2, b1Var2.H0, tL_error2, false);
                        kuaVar2.i(null);
                        b1Var2.C2 = true;
                        b1Var2.D2 = false;
                        b1Var2.o1(true);
                        return;
                    }
                    new m41(frameLayout2, b1Var2.H0).I(2131624214, jh6.M0(2131754986, null), am.V2(jh6.M0(2131754987, null))).j();
                    b1Var2.D2 = true;
                    b1Var2.o1(true);
                    return;
                } else if (tL_composedRichMessageWithAI == null) {
                    kuaVar2.i(null);
                    b1Var2.C2 = true;
                    b1Var2.D2 = false;
                    b1Var2.o1(true);
                    return;
                } else {
                    kuaVar2.i(null);
                    b1Var2.D2 = false;
                    b1Var2.o1(true);
                    b1Var2.V2[i] = tL_messages_composeRichMessageWithAI;
                    if (i == 0) {
                        b1Var2.Q1 = false;
                        b1Var2.S1 = tL_composedRichMessageWithAI.result;
                    } else if (i == 1) {
                        b1Var2.T1 = false;
                        b1Var2.V1 = tL_composedRichMessageWithAI.result;
                    } else if (i == 2) {
                        b1Var2.W1 = false;
                        b1Var2.Y1 = tL_composedRichMessageWithAI.result;
                    }
                    b1Var2.M2.O(true);
                    return;
                }
            case 2:
                av avVar = (av) obj5;
                TLRPC.TL_channels_joinChannel tL_channels_joinChannel = (TLRPC.TL_channels_joinChannel) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                int i2 = this.d;
                if (tL_error3 != null) {
                    am.f3(new ou6(avVar, i2, tL_error3, tL_channels_joinChannel, (byte) 3));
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
                    li7.s1(i2).Z3(updates, false);
                    z2 = z;
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    am.f3(new pk7(i2, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, chat, (byte) 4));
                    z2 = true;
                }
                if (!z2) {
                    li7.s1(i2).B0(chat.id, true);
                }
                am.f3(new c1(avVar, (byte) 20));
                am.g3(new ae(i2, chat, (byte) 3), 1000L);
                zk7 a0 = zk7.a0(i2);
                long j = chat.id;
                a0.U1(-j, j, new ArrayList(), null);
                return;
            case 3:
                kt0 kt0Var = (kt0) obj4;
                nu7[] nu7VarArr = (nu7[]) obj3;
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
                                nt0 nt0Var = new nt0(j2, nu7VarArr, i4, kt0Var);
                                nu7VarArr[0] = nt0Var;
                                ru7.f(i4).a(nt0Var, 62);
                                return;
                            }
                            if (webPage2 instanceof TLRPC.TL_webPage) {
                                webPage = webPage2;
                            }
                            kt0Var.a(webPage);
                            return;
                        }
                        kt0Var.a(null);
                        return;
                    }
                }
                kt0Var.a(null);
                return;
            case 4:
                k81 k81Var = (k81) obj5;
                Pair pair = (Pair) obj4;
                Long l = (Long) obj;
                if (k81Var.i(pair)) {
                    Object obj6 = this.e;
                    if (obj2 != null && k81Var.b(obj6)) {
                        k81Var.a(pair, obj2);
                        eh ehVar = new eh((Object) k81Var, (Object) pair, obj2, false, (byte) 2);
                        k81Var = k81Var;
                        pair = pair;
                        am.f3(ehVar);
                    }
                    long longValue = l.longValue();
                    int i5 = this.d;
                    k81Var.f(i5, obj6, longValue, new j81(k81Var, pair, obj2, i5, obj6));
                    return;
                }
                k81Var.a(pair, obj2);
                am.f3(new eh((Object) k81Var, (Object) pair, obj2, true, (byte) 2));
                return;
            case 5:
                ce[] ceVarArr = (ce[]) obj5;
                e eVar = (e) obj4;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                ce ceVar = ceVarArr[0];
                if (ceVar != null) {
                    ceVar.dismiss();
                    ceVarArr[0] = null;
                }
                if (tL_error5 != null) {
                    m41.b0(eVar).g0(tL_error5, false);
                    return;
                } else if (arrayList != null) {
                    if (arrayList.isEmpty()) {
                        ku2.u(null, 2131751864, m41.b0(eVar), 2131624069, 36);
                        return;
                    } else if (!arrayList.isEmpty()) {
                        eVar.showDialog(new wq2(eVar, 0L, arrayList, new r71(eVar, chat2, i, (byte) 1)));
                        return;
                    } else {
                        m41.b0(eVar).Q(2131624069, 36, "").j();
                        return;
                    }
                } else {
                    return;
                }
            case 6:
                e eVar2 = (e) obj5;
                u11 u11Var = (u11) obj4;
                ce ceVar2 = (ce) obj3;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (updates2 != null && tL_error6 == null) {
                    li7.s1(i).Z3(updates2, false);
                }
                am.f3(new lp1(eVar2, tL_error6, u11Var, ceVar2, false, (byte) 22));
                return;
            case 7:
                rhc rhcVar = (rhc) obj2;
                ((ms7) obj5).e1(i, (is7) obj4, (Context) obj3, (ArrayList) obj);
                return;
            case 8:
                Context context = (Context) obj4;
                vy0 vy0Var = (vy0) obj3;
                TL_account.Passkey passkey = (TL_account.Passkey) obj;
                String str = (String) obj2;
                ((l61) obj5).setLoading(false);
                if (!"CANCELLED".equalsIgnoreCase(str)) {
                    if ("EMPTY".equalsIgnoreCase(str)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                        String M0 = jh6.M0(2131747290, null);
                        ce ceVar3 = alertDialog$Builder.a;
                        ceVar3.S = M0;
                        ceVar3.U = jh6.M0(2131747291, null);
                        alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                        ceVar3.setOnDismissListener(new o1(vy0Var, (byte) 28));
                        alertDialog$Builder.o();
                        return;
                    }
                    e S = LaunchActivity.S();
                    if (S != null) {
                        if (str != null) {
                            new m41(vy0Var.E, vy0Var.H0).f0(str, false);
                            return;
                        } else if (passkey != null) {
                            li7.s1(i).w4(0L, "SETUP_PASSKEY");
                            if (S instanceof PasskeysActivity) {
                                vy0Var.dismiss();
                                ((PasskeysActivity) S).a0(passkey);
                                return;
                            } else if (S instanceof PrivacySettingsActivity) {
                                vy0Var.dismiss();
                                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) S;
                                ArrayList arrayList2 = privacySettingsActivity.e;
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                }
                                arrayList2.add(passkey);
                                privacySettingsActivity.G0(true);
                                S.presentFragment(new PasskeysActivity(arrayList2));
                                return;
                            } else {
                                ConnectionsManager.getInstance(i).sendRequestTyped(new TL_account.getPasskeys(), new sc((byte) 0), new p(vy0Var, passkey, str, (byte) 25));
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
                ewb ewbVar = (ewb) obj3;
                Long l2 = (Long) obj;
                String str2 = (String) obj2;
                if (l2 != null && l2.longValue() != 0) {
                    int i6 = this.d;
                    oz4.c(i6).j(l2.longValue(), new y66(zArr, context2, ewbVar, i6, str2, (byte) 1));
                    return;
                }
                zArr[0] = false;
                return;
            case 10:
                boolean[] zArr2 = (boolean[]) obj5;
                ArrayList arrayList3 = (ArrayList) obj4;
                qkc qkcVar = (qkc) obj3;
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
                        qkcVar.a(TextUtils.join("", arrayList3), Boolean.FALSE);
                        return;
                    }
                    zArr2[0] = true;
                    qkcVar.a(null, bool);
                    return;
                }
                return;
            default:
                ewb ewbVar2 = (ewb) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str4 = (String) obj2;
                ((Runnable[]) obj5)[0] = null;
                TextView textView = ((TextView[]) obj4)[0];
                if (textView != null && wallettransaction != null) {
                    long j3 = wallettransaction.fee;
                    if (j3 > 0) {
                        textView.setText(hzc.q0(i, j3, ewbVar2));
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
