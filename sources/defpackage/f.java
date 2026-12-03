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
public final class f implements jic {
    public final byte a;
    public final Object b;
    public final Object c;
    public final int d;
    public final Object e;

    public f(int i, e eVar, k11 k11Var, qd qdVar) {
        this.a = (byte) 6;
        this.d = i;
        this.b = eVar;
        this.c = k11Var;
        this.e = qdVar;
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
                ura uraVar = (ura) obj4;
                TLRPC.TL_messages_composeMessageWithAI tL_messages_composeMessageWithAI = (TLRPC.TL_messages_composeMessageWithAI) obj3;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                FrameLayout frameLayout = b1Var.z2;
                b1Var.S2 = -1;
                b1Var.T2 = false;
                if (tL_error != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text)) {
                        op8.u(frameLayout, b1Var.H0, tL_error, false);
                        uraVar.i(null);
                        b1Var.C2 = true;
                        b1Var.D2 = false;
                        b1Var.o1(true);
                        return;
                    }
                    new c41(frameLayout, b1Var.H0).I(2131624213, qf6.M0(2131754986, null), pl.U2(qf6.M0(2131754987, null))).j();
                    b1Var.D2 = true;
                    b1Var.o1(true);
                    return;
                } else if (tL_composedMessageWithAI == null) {
                    uraVar.i(null);
                    b1Var.C2 = true;
                    b1Var.D2 = false;
                    b1Var.o1(true);
                    return;
                } else {
                    uraVar.i(null);
                    b1Var.D2 = false;
                    b1Var.o1(true);
                    b1Var.U2[i] = tL_messages_composeMessageWithAI;
                    if (i == 0) {
                        b1Var.Q1 = false;
                        b1Var.R1 = u87.h0(tL_composedMessageWithAI.result_text, false);
                    } else if (i == 1) {
                        b1Var.T1 = false;
                        b1Var.U1 = u87.h0(tL_composedMessageWithAI.result_text, false);
                    } else if (i == 2) {
                        b1Var.W1 = false;
                        TLRPC.TL_textWithEntities tL_textWithEntities = tL_composedMessageWithAI.diff_text;
                        if (tL_textWithEntities != null) {
                            b1Var.X1 = u87.h0(tL_textWithEntities, false);
                            b1Var.Z1 = u87.h0(tL_composedMessageWithAI.result_text, false);
                        } else {
                            CharSequence h0 = u87.h0(tL_composedMessageWithAI.result_text, false);
                            b1Var.Z1 = h0;
                            b1Var.X1 = h0;
                        }
                    }
                    b1Var.M2.O(true);
                    return;
                }
            case 1:
                b1 b1Var2 = (b1) obj5;
                ura uraVar2 = (ura) obj4;
                TLRPC.TL_messages_composeRichMessageWithAI tL_messages_composeRichMessageWithAI = (TLRPC.TL_messages_composeRichMessageWithAI) obj3;
                TLRPC.TL_composedRichMessageWithAI tL_composedRichMessageWithAI = (TLRPC.TL_composedRichMessageWithAI) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                FrameLayout frameLayout2 = b1Var2.z2;
                b1Var2.S2 = -1;
                b1Var2.T2 = false;
                if (tL_error2 != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error2.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error2.text)) {
                        op8.u(frameLayout2, b1Var2.H0, tL_error2, false);
                        uraVar2.i(null);
                        b1Var2.C2 = true;
                        b1Var2.D2 = false;
                        b1Var2.o1(true);
                        return;
                    }
                    new c41(frameLayout2, b1Var2.H0).I(2131624213, qf6.M0(2131754986, null), pl.U2(qf6.M0(2131754987, null))).j();
                    b1Var2.D2 = true;
                    b1Var2.o1(true);
                    return;
                } else if (tL_composedRichMessageWithAI == null) {
                    uraVar2.i(null);
                    b1Var2.C2 = true;
                    b1Var2.D2 = false;
                    b1Var2.o1(true);
                    return;
                } else {
                    uraVar2.i(null);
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
                ru ruVar = (ru) obj5;
                TLRPC.TL_channels_joinChannel tL_channels_joinChannel = (TLRPC.TL_channels_joinChannel) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                int i2 = this.d;
                if (tL_error3 != null) {
                    pl.e3(new ft6(ruVar, i2, tL_error3, tL_channels_joinChannel, (byte) 3));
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
                    ah7.s1(i2).Z3(updates, false);
                    z2 = z;
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    pl.e3(new fj7(i2, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, chat, (byte) 4));
                    z2 = true;
                }
                if (!z2) {
                    ah7.s1(i2).B0(chat.id, true);
                }
                pl.e3(new c1(ruVar, (byte) 19));
                pl.f3(new he(i2, chat, (byte) 2), 1000L);
                pj7 a0 = pj7.a0(i2);
                long j = chat.id;
                a0.U1(-j, j, new ArrayList(), null);
                return;
            case 3:
                at0 at0Var = (at0) obj4;
                as7[] as7VarArr = (as7[]) obj3;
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
                                dt0 dt0Var = new dt0(j2, as7VarArr, i4, at0Var);
                                as7VarArr[0] = dt0Var;
                                es7.f(i4).a(dt0Var, 60);
                                return;
                            }
                            if (webPage2 instanceof TLRPC.TL_webPage) {
                                webPage = webPage2;
                            }
                            at0Var.a(webPage);
                            return;
                        }
                        at0Var.a(null);
                        return;
                    }
                }
                at0Var.a(null);
                return;
            case 4:
                a81 a81Var = (a81) obj5;
                Pair pair = (Pair) obj4;
                Long l = (Long) obj;
                if (a81Var.i(pair)) {
                    Object obj6 = this.e;
                    if (obj2 != null && a81Var.b(obj6)) {
                        a81Var.a(pair, obj2);
                        tg tgVar = new tg((Object) a81Var, (Object) pair, obj2, false, (byte) 2);
                        a81Var = a81Var;
                        pair = pair;
                        pl.e3(tgVar);
                    }
                    long longValue = l.longValue();
                    int i5 = this.d;
                    a81Var.f(i5, obj6, longValue, new z71(a81Var, pair, obj2, i5, obj6));
                    return;
                }
                a81Var.a(pair, obj2);
                pl.e3(new tg((Object) a81Var, (Object) pair, obj2, true, (byte) 2));
                return;
            case 5:
                qd[] qdVarArr = (qd[]) obj5;
                e eVar = (e) obj4;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                qd qdVar = qdVarArr[0];
                if (qdVar != null) {
                    qdVar.dismiss();
                    qdVarArr[0] = null;
                }
                if (tL_error5 != null) {
                    c41.b0(eVar).g0(tL_error5, false);
                    return;
                } else if (arrayList != null) {
                    if (arrayList.isEmpty()) {
                        zt2.v(null, 2131751862, c41.b0(eVar), 2131624068, 36);
                        return;
                    } else if (!arrayList.isEmpty()) {
                        eVar.showDialog(new oq2(eVar, 0L, arrayList, new h71(eVar, chat2, i, (byte) 1)));
                        return;
                    } else {
                        c41.b0(eVar).Q(2131624068, 36, "").j();
                        return;
                    }
                } else {
                    return;
                }
            case 6:
                e eVar2 = (e) obj5;
                k11 k11Var = (k11) obj4;
                qd qdVar2 = (qd) obj3;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (updates2 != null && tL_error6 == null) {
                    ah7.s1(i).Z3(updates2, false);
                }
                pl.e3(new ep1(eVar2, tL_error6, k11Var, qdVar2, false, (byte) 22));
                return;
            case 7:
                lfc lfcVar = (lfc) obj2;
                ((xq7) obj5).L0(i, (uq7) obj4, (Context) obj3, (ArrayList) obj);
                return;
            case 8:
                Context context = (Context) obj4;
                ly0 ly0Var = (ly0) obj3;
                TL_account.Passkey passkey = (TL_account.Passkey) obj;
                String str = (String) obj2;
                ((b61) obj5).setLoading(false);
                if (!"CANCELLED".equalsIgnoreCase(str)) {
                    if ("EMPTY".equalsIgnoreCase(str)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                        String M0 = qf6.M0(2131747346, null);
                        qd qdVar3 = alertDialog$Builder.a;
                        qdVar3.S = M0;
                        qdVar3.U = qf6.M0(2131747347, null);
                        alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                        qdVar3.setOnDismissListener(new o1(ly0Var, (byte) 28));
                        alertDialog$Builder.o();
                        return;
                    }
                    e S = LaunchActivity.S();
                    if (S != null) {
                        if (str != null) {
                            new c41(ly0Var.E, ly0Var.H0).f0(str, false);
                            return;
                        } else if (passkey != null) {
                            ah7.s1(i).w4(0L, "SETUP_PASSKEY");
                            if (S instanceof PasskeysActivity) {
                                ly0Var.dismiss();
                                ((PasskeysActivity) S).Z(passkey);
                                return;
                            } else if (S instanceof PrivacySettingsActivity) {
                                ly0Var.dismiss();
                                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) S;
                                ArrayList arrayList2 = privacySettingsActivity.e;
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                }
                                arrayList2.add(passkey);
                                privacySettingsActivity.F0(true);
                                S.presentFragment(new PasskeysActivity(arrayList2));
                                return;
                            } else {
                                ConnectionsManager.getInstance(i).sendRequestTyped(new TL_account.getPasskeys(), new qc((byte) 0), new p(ly0Var, passkey, str, (byte) 25));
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
                stb stbVar = (stb) obj3;
                Long l2 = (Long) obj;
                String str2 = (String) obj2;
                if (l2 != null && l2.longValue() != 0) {
                    int i6 = this.d;
                    yy4.c(i6).j(l2.longValue(), new i56(zArr, context2, stbVar, i6, str2, (byte) 1));
                    return;
                }
                zArr[0] = false;
                return;
            case 10:
                boolean[] zArr2 = (boolean[]) obj5;
                ArrayList arrayList3 = (ArrayList) obj4;
                jic jicVar = (jic) obj3;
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
                        jicVar.a(TextUtils.join("", arrayList3), Boolean.FALSE);
                        return;
                    }
                    zArr2[0] = true;
                    jicVar.a(null, bool);
                    return;
                }
                return;
            default:
                stb stbVar2 = (stb) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str4 = (String) obj2;
                ((Runnable[]) obj5)[0] = null;
                TextView textView = ((TextView[]) obj4)[0];
                if (textView != null && wallettransaction != null) {
                    long j3 = wallettransaction.fee;
                    if (j3 > 0) {
                        textView.setText(ywc.p0(i, j3, stbVar2));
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
