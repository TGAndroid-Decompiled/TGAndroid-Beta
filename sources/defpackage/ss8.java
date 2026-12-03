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
public final class ss8 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ss8(boolean[] zArr, wu0 wu0Var, TLRPC.UserFull userFull) {
        this.a = (byte) 14;
        this.b = zArr;
        this.d = wu0Var;
        this.c = userFull;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        s87 s87Var = null;
        r1 = null;
        r1 = null;
        pl1 pl1Var = null;
        s87Var = null;
        boolean z = true;
        switch (this.a) {
            case 0:
                ol.d3(new yt7((ts8) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 9));
                return;
            case 1:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.getClass();
                ol.d3(new k27(privacySettingsActivity, (pd) this.c, tLObject, (TL_account.setAccountTTL) this.d, (byte) 27));
                return;
            case 2:
                cw8 cw8Var = (cw8) this.d;
                RectF rectF = ProfileActivity.Z6;
                ol.d3(new yt7((ProfileActivity) this.b, tLObject, (TLRPC.TL_username) this.c, cw8Var, tL_error, (byte) 11));
                return;
            case 3:
                TLRPC.User user = (TLRPC.User) this.d;
                RectF rectF2 = ProfileActivity.Z6;
                ol.d3(new yt7((ProfileActivity) this.b, tLObject, (String) this.c, user, tL_error, (byte) 12));
                return;
            case 4:
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.d;
                RectF rectF3 = ProfileActivity.Z6;
                ol.d3(new yt7((ProfileActivity) this.b, tLObject, (TLRPC.UserFull) this.c, tL_birthday, tL_error, (byte) 13));
                return;
            case 5:
                ol.d3(new uu8((lw8) this.b, tLObject, (xgc) this.c, (TLRPC.Photo) this.d, (byte) 3));
                return;
            case 6:
                ol.d3(new yt7((k69) this.b, tLObject, (ArrayList) this.c, (TLRPC.TL_messages_sendQuickReplyMessages) this.d, tL_error));
                return;
            case 7:
                ol.d3(new yt7((m7a) this.b, tL_error, tLObject, (TwoStepVerificationActivity) this.c, (TLRPC.User) this.d, (byte) 19));
                return;
            case 8:
                ol.d3(new yt7((kaa) this.b, tLObject, (TLRPC.TL_inputStorePaymentGiftPremium) this.c, tL_error, (TLRPC.TL_payments_canPurchaseStore) this.d, (byte) 21));
                return;
            case 9:
                ol.d3(new uu8((cda) this.b, tLObject, (oca) this.c, (String) this.d, (byte) 17));
                return;
            case 10:
                cda cdaVar = (cda) this.b;
                e eVar = (e) this.c;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.d;
                if (tL_error == null) {
                    cdaVar.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    ol.d3(new kca(cdaVar, tL_error, eVar, tL_messages_editMessage, (byte) 1));
                    return;
                }
            case 11:
                ol.d3(new hba((cda) this.b, (String) this.c, (List) this.d, (byte) 1));
                return;
            case 12:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                sessionsActivity.getClass();
                ol.d3(new uu8(sessionsActivity, (pd) this.c, tL_error, (TLRPC.TL_authorization) this.d, (byte) 21));
                return;
            case 13:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                sessionsActivity2.getClass();
                ol.d3(new uu8(sessionsActivity2, (pd) this.c, tL_error, (TLRPC.TL_webAuthorization) this.d, (byte) 20));
                return;
            case 14:
                ol.d3(new uu8(tLObject, (boolean[]) this.b, (wu0) this.d, (TLRPC.UserFull) this.c));
                return;
            case 15:
                p0b p0bVar = (p0b) this.b;
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) this.c;
                pd pdVar = (pd) this.d;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    yg7.s1(p0bVar.a).i4(messages_messages.users, false);
                    yg7.s1(p0bVar.a).b4(messages_messages.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i);
                            if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.id == tL_messageActionStarGift.upgrade_msg_id) {
                                s87Var = new s87(p0bVar.a, message, false, false);
                                s87Var.L5();
                            } else {
                                i++;
                            }
                        }
                    }
                }
                if (s87Var != null) {
                    ol.d3(new iya(p0bVar, pdVar, s87Var, (byte) 2));
                    return;
                } else {
                    ol.d3(new bd(pdVar, (byte) 6));
                    return;
                }
            case 16:
                p0b p0bVar2 = (p0b) this.b;
                j11 j11Var = (j11) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (tLObject instanceof TLRPC.Updates) {
                    yg7.s1(p0bVar2.a).X3((TLRPC.Updates) tLObject, false);
                    ol.d3(new hs9(p0bVar2, j11Var, tL_starGiftUnique, (byte) 28));
                    return;
                } else if (tL_error != null) {
                    if (tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                        ol.d3(new yt6(p0bVar2, j11Var, Long.parseLong(tL_error.text.substring(26)), (byte) 27));
                        return;
                    } else {
                        ol.d3(new hs9(p0bVar2, j11Var, tL_error, (byte) 29));
                        return;
                    }
                } else {
                    return;
                }
            case 17:
                ol.d3(new uu8((p0b) this.b, tLObject, (TL_wallet.nftItem) this.c, (String) this.d, (byte) 27));
                return;
            case 18:
                ol.d3(new yt7((b3b) this.b, tL_error, (iic) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 29));
                return;
            case 19:
                ol.d3(new yt7((b3b) this.b, tL_error, (qy4) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 26));
                return;
            case 20:
                ol.d3(new yt7((b3b) this.b, tL_error, (gg2) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 25));
                return;
            case 21:
                z6b z6bVar = (z6b) this.b;
                String str = (String) this.c;
                n7b n7bVar = (n7b) this.d;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        JSONObject jSONObject = new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data);
                        a7b a7bVar = z6bVar.r;
                        byte b = a7bVar.i;
                        if (a7bVar != z6bVar.x.x) {
                            z = false;
                        }
                        pl1Var = o7b.f0(jSONObject, b, z);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(z6bVar.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                ol.d3(new zxa(z6bVar, pl1Var, str, n7bVar, (byte) 2));
                return;
            case 22:
                ol.d3(new l2b((mab) this.b, (String) this.c, tL_error, tLObject, (TextView) this.d, (byte) 2));
                return;
            case 23:
                ol.d3(new l2b((mfb) this.b, (pd) this.c, tLObject, (TL_phone.getGroupCallStreamRtmpUrl) this.d, tL_error, (byte) 4));
                return;
            case 24:
                ol.d3(new l2b((qkb) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 5));
                return;
            case 25:
                ol.d3(new zxa(tLObject, (utb) this.b, (vtb) this.c, (TLRPC.TL_theme) this.d));
                return;
            case 26:
                ol.d3(new zxa((Object) ((r3c) this.b), tLObject, (Object) ((String) this.c), (Object) ((pd) this.d), (byte) 14));
                return;
            case 27:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                byte[] bArr = (byte[]) this.c;
                byte[] bArr2 = (byte[]) this.d;
                if (tL_error == null) {
                    Utilities.e.c(new zxa(twoStepVerificationActivity, bArr, tLObject, bArr2, (byte) 19));
                    return;
                } else {
                    ol.d3(new bac(twoStepVerificationActivity, tL_error, (byte) 2));
                    return;
                }
            case 28:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$48((TL_phone.PhoneCall) this.c, (TL_phone.exportGroupCallInvite) this.d, tLObject, tL_error);
                return;
            default:
                VoIPService.lambda$startConferenceGroupCall$52((ArrayList) this.b, (ArrayList) this.c, (src) this.d, tLObject, tL_error);
                return;
        }
    }

    public ss8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
