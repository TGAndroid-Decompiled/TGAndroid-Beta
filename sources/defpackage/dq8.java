package defpackage;

import android.graphics.RectF;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class dq8 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public dq8(Object obj, Object obj2, ie ieVar, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = ieVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        s67 s67Var = null;
        r2 = null;
        r2 = null;
        ol1 ol1Var = null;
        s67Var = null;
        boolean z = true;
        switch (this.a) {
            case 0:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.getClass();
                hm.c3(new l07(privacySettingsActivity, (ie) this.c, tLObject, (TL_account.setAccountTTL) this.d, (byte) 26));
                return;
            case 1:
                jt8 jt8Var = (jt8) this.d;
                RectF rectF = ProfileActivity.e7;
                hm.c3(new hr7((ProfileActivity) this.b, tLObject, (TLRPC.TL_username) this.c, jt8Var, tL_error, (byte) 11));
                return;
            case 2:
                TLRPC.User user = (TLRPC.User) this.d;
                RectF rectF2 = ProfileActivity.e7;
                hm.c3(new hr7((ProfileActivity) this.b, tLObject, (String) this.c, user, tL_error, (byte) 12));
                return;
            case 3:
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.d;
                RectF rectF3 = ProfileActivity.e7;
                hm.c3(new hr7((ProfileActivity) this.b, tLObject, (TLRPC.UserFull) this.c, tL_birthday, tL_error, (byte) 13));
                return;
            case 4:
                hm.c3(new as8((rt8) this.b, tLObject, (aec) this.c, (TLRPC.Photo) this.d, (byte) 2));
                return;
            case 5:
                hm.c3(new hr7((q39) this.b, tLObject, (ArrayList) this.c, (TLRPC.TL_messages_sendQuickReplyMessages) this.d, tL_error));
                return;
            case 6:
                hm.c3(new hr7((u4a) this.b, tL_error, tLObject, (TwoStepVerificationActivity) this.c, (TLRPC.User) this.d, (byte) 19));
                return;
            case 7:
                hm.c3(new hr7((s7a) this.b, tLObject, (TLRPC.TL_inputStorePaymentGiftPremium) this.c, tL_error, (TLRPC.TL_payments_canPurchaseStore) this.d, (byte) 21));
                return;
            case 8:
                hm.c3(new as8((jaa) this.b, tLObject, (v9a) this.c, (String) this.d, (byte) 16));
                return;
            case 9:
                jaa jaaVar = (jaa) this.b;
                e eVar = (e) this.c;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.d;
                if (tL_error == null) {
                    jaaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    hm.c3(new r9a(jaaVar, tL_error, eVar, tL_messages_editMessage, (byte) 1));
                    return;
                }
            case 10:
                hm.c3(new p8a((jaa) this.b, (String) this.c, (List) this.d, (byte) 1));
                return;
            case 11:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                sessionsActivity.getClass();
                hm.c3(new as8(sessionsActivity, (ie) this.c, tL_error, (TLRPC.TL_authorization) this.d, (byte) 20));
                return;
            case 12:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                sessionsActivity2.getClass();
                hm.c3(new as8(sessionsActivity2, (ie) this.c, tL_error, (TLRPC.TL_webAuthorization) this.d, (byte) 19));
                return;
            case 13:
                hm.c3(new as8(tLObject, (boolean[]) this.b, (yu0) this.c, (TLRPC.UserFull) this.d));
                return;
            case 14:
                sxa sxaVar = (sxa) this.b;
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) this.d;
                ie ieVar = (ie) this.c;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    ye7.t1(sxaVar.a).k4(messages_messages.users, false);
                    ye7.t1(sxaVar.a).d4(messages_messages.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i);
                            if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.id == tL_messageActionStarGift.upgrade_msg_id) {
                                s67Var = new s67(sxaVar.a, message, false, false);
                                s67Var.K5();
                            } else {
                                i++;
                            }
                        }
                    }
                }
                if (s67Var != null) {
                    hm.c3(new cu9(sxaVar, ieVar, s67Var, (byte) 26));
                    return;
                } else {
                    hm.c3(new ud(ieVar, (byte) 6));
                    return;
                }
            case 15:
                sxa sxaVar2 = (sxa) this.b;
                l11 l11Var = (l11) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (tLObject instanceof TLRPC.Updates) {
                    ye7.t1(sxaVar2.a).Z3((TLRPC.Updates) tLObject, false);
                    hm.c3(new cu9(sxaVar2, l11Var, tL_starGiftUnique, (byte) 22));
                    return;
                } else if (tL_error != null) {
                    if (tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                        hm.c3(new as6(sxaVar2, l11Var, Long.parseLong(tL_error.text.substring(26)), (byte) 27));
                        return;
                    } else {
                        hm.c3(new cu9(sxaVar2, l11Var, tL_error, (byte) 23));
                        return;
                    }
                } else {
                    return;
                }
            case 16:
                hm.c3(new as8((sxa) this.b, tLObject, (TL_wallet.nftItem) this.c, (String) this.d, (byte) 26));
                return;
            case 17:
                hm.c3(new hr7((e0b) this.b, tL_error, (kfc) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 29));
                return;
            case 18:
                hm.c3(new hr7((e0b) this.b, tL_error, (ax4) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 26));
                return;
            case 19:
                hm.c3(new hr7((e0b) this.b, tL_error, (wf2) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 25));
                return;
            case 20:
                b4b b4bVar = (b4b) this.b;
                String str = (String) this.c;
                p4b p4bVar = (p4b) this.d;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        JSONObject jSONObject = new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data);
                        c4b c4bVar = b4bVar.r;
                        byte b = c4bVar.i;
                        if (c4bVar != b4bVar.x.x) {
                            z = false;
                        }
                        ol1Var = q4b.f0(jSONObject, b, z);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(b4bVar.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                hm.c3(new gwa(b4bVar, ol1Var, str, p4bVar, (byte) 1));
                return;
            case 21:
                hm.c3(new pza((p7b) this.b, (String) this.c, tL_error, tLObject, (TextView) this.d, (byte) 2));
                return;
            case 22:
                hm.c3(new pza((rcb) this.b, (ie) this.c, tLObject, (TL_phone.getGroupCallStreamRtmpUrl) this.d, tL_error, (byte) 4));
                return;
            case 23:
                hm.c3(new pza((vhb) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 5));
                return;
            case 24:
                hm.c3(new gwa(tLObject, (zqb) this.b, (arb) this.c, (TLRPC.TL_theme) this.d, (byte) 11));
                return;
            case 25:
                hm.c3(new gwa((u0c) this.b, tLObject, (String) this.d, (ie) this.c, (byte) 13));
                return;
            case 26:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                byte[] bArr = (byte[]) this.c;
                byte[] bArr2 = (byte[]) this.d;
                if (tL_error == null) {
                    Utilities.e.c(new gwa(twoStepVerificationActivity, bArr, tLObject, bArr2, (byte) 18));
                    return;
                } else {
                    hm.c3(new wbb(twoStepVerificationActivity, tL_error, (byte) 28));
                    return;
                }
            case 27:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$48((TL_phone.PhoneCall) this.c, (TL_phone.exportGroupCallInvite) this.d, tLObject, tL_error);
                return;
            case 28:
                VoIPService.lambda$startConferenceGroupCall$52((ArrayList) this.b, (ArrayList) this.c, (soc) this.d, tLObject, tL_error);
                return;
            default:
                VoIPService.lambda$startConferenceGroupCall$44((ArrayList) this.b, (ArrayList) this.c, (soc) this.d, tLObject, tL_error);
                return;
        }
    }

    public dq8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
