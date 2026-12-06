package defpackage;

import android.graphics.RectF;
import android.view.KeyEvent;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashSet;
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
public final class ju8 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ju8(boolean[] zArr, cv0 cv0Var, TLRPC.UserFull userFull) {
        this.a = (byte) 14;
        this.b = zArr;
        this.d = cv0Var;
        this.c = userFull;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        k97 k97Var = null;
        r1 = null;
        r1 = null;
        vl1 vl1Var = null;
        k97Var = null;
        boolean z = true;
        switch (this.a) {
            case 0:
                ul.e3(new rv7((ku8) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 9));
                return;
            case 1:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.getClass();
                ul.e3(new c37(privacySettingsActivity, (wd) this.c, tLObject, (TL_account.setAccountTTL) this.d, (byte) 27));
                return;
            case 2:
                vx8 vx8Var = (vx8) this.d;
                RectF rectF = ProfileActivity.s7;
                ul.e3(new rv7((ProfileActivity) this.b, tLObject, (TLRPC.TL_username) this.c, vx8Var, tL_error, (byte) 12));
                return;
            case 3:
                TLRPC.User user = (TLRPC.User) this.d;
                RectF rectF2 = ProfileActivity.s7;
                ul.e3(new rv7((ProfileActivity) this.b, tLObject, (String) this.c, user, tL_error, (byte) 11));
                return;
            case 4:
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.d;
                RectF rectF3 = ProfileActivity.s7;
                ul.e3(new rv7((ProfileActivity) this.b, tLObject, (TLRPC.UserFull) this.c, tL_birthday, tL_error, (byte) 13));
                return;
            case 5:
                ul.e3(new iw8((cy8) this.b, tLObject, (uic) this.c, (TLRPC.Photo) this.d, (byte) 3));
                return;
            case 6:
                ul.e3(new rv7((d89) this.b, tLObject, (ArrayList) this.c, (TLRPC.TL_messages_sendQuickReplyMessages) this.d, tL_error));
                return;
            case 7:
                ul.e3(new rv7((f9a) this.b, tL_error, tLObject, (TwoStepVerificationActivity) this.c, (TLRPC.User) this.d, (byte) 19));
                return;
            case 8:
                ul.e3(new rv7((eca) this.b, tLObject, (TLRPC.TL_inputStorePaymentGiftPremium) this.c, tL_error, (TLRPC.TL_payments_canPurchaseStore) this.d, (byte) 21));
                return;
            case 9:
                ul.e3(new iw8((ut7) ((vea) this.b), tLObject, (Object) ((hea) this.c), (String) this.d, (byte) 17));
                return;
            case 10:
                vea veaVar = (vea) this.b;
                e eVar = (e) this.c;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.d;
                if (tL_error == null) {
                    veaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    ul.e3(new dea(veaVar, tL_error, eVar, tL_messages_editMessage, (byte) 1));
                    return;
                }
            case 11:
                ul.e3(new bda((vea) this.b, (String) this.c, (List) this.d, (byte) 1));
                return;
            case 12:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                sessionsActivity.getClass();
                ul.e3(new iw8(sessionsActivity, (wd) this.c, tL_error, (TLRPC.TL_authorization) this.d, (byte) 21));
                return;
            case 13:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                sessionsActivity2.getClass();
                ul.e3(new iw8(sessionsActivity2, (wd) this.c, tL_error, (TLRPC.TL_webAuthorization) this.d, (byte) 20));
                return;
            case 14:
                ul.e3(new iw8(tLObject, (boolean[]) this.b, (cv0) this.d, (TLRPC.UserFull) this.c, (byte) 24));
                return;
            case 15:
                Utilities.d.b(new rv7((tsa) this.b, tLObject, tL_error, (HashSet) this.c, (et9) this.d, (byte) 25));
                return;
            case 16:
                m2b m2bVar = (m2b) this.b;
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) this.c;
                wd wdVar = (wd) this.d;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    qh7.s1(m2bVar.a).k4(messages_messages.users, false);
                    qh7.s1(m2bVar.a).d4(messages_messages.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i);
                            if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.id == tL_messageActionStarGift.upgrade_msg_id) {
                                k97Var = new k97(m2bVar.a, message, false, false);
                                k97Var.M5();
                            } else {
                                i++;
                            }
                        }
                    }
                }
                if (k97Var != null) {
                    ul.e3(new vza(m2bVar, wdVar, k97Var, (byte) 4));
                    return;
                } else {
                    ul.e3(new ed(wdVar, (byte) 9));
                    return;
                }
            case 17:
                m2b m2bVar2 = (m2b) this.b;
                p11 p11Var = (p11) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (tLObject instanceof TLRPC.Updates) {
                    qh7.s1(m2bVar2.a).Z3((TLRPC.Updates) tLObject, false);
                    ul.e3(new vza(m2bVar2, p11Var, tL_starGiftUnique, (byte) 0));
                    return;
                } else if (tL_error != null) {
                    if (tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                        ul.e3(new qu6(m2bVar2, p11Var, Long.parseLong(tL_error.text.substring(26)), (byte) 27));
                        return;
                    } else {
                        ul.e3(new vza(m2bVar2, p11Var, tL_error, (byte) 1));
                        return;
                    }
                } else {
                    return;
                }
            case 18:
                ul.e3(new iw8((ut7) ((m2b) this.b), tLObject, (Object) ((TL_wallet.nftItem) this.c), (String) this.d, (byte) 27));
                return;
            case 19:
                ul.e3(new h4b((x4b) this.b, tL_error, (fkc) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 0));
                return;
            case 20:
                ul.e3(new rv7((x4b) this.b, tL_error, (gz4) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 27));
                return;
            case 21:
                ul.e3(new rv7((x4b) this.b, tL_error, (lg2) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 26));
                return;
            case 22:
                w8b w8bVar = (w8b) this.b;
                String str = (String) this.c;
                k9b k9bVar = (k9b) this.d;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        JSONObject jSONObject = new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data);
                        x8b x8bVar = w8bVar.r;
                        byte b = x8bVar.i;
                        if (x8bVar != w8bVar.x.x) {
                            z = false;
                        }
                        vl1Var = l9b.f0(jSONObject, b, z);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(w8bVar.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                ul.e3(new zza(w8bVar, vl1Var, str, k9bVar, (byte) 2));
                return;
            case 23:
                ul.e3(new h4b((Object) ((icb) this.b), (Object) ((String) this.c), (TLObject) tL_error, tLObject, (KeyEvent.Callback) ((TextView) this.d), (byte) 3));
                return;
            case 24:
                ul.e3(new h4b((jhb) this.b, (wd) this.c, tLObject, (TL_phone.getGroupCallStreamRtmpUrl) this.d, tL_error));
                return;
            case 25:
                ul.e3(new h4b((mmb) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error));
                return;
            case 26:
                ul.e3(new zza(tLObject, (qvb) this.b, (rvb) this.c, (TLRPC.TL_theme) this.d));
                return;
            case 27:
                ul.e3(new zza((Object) ((n5c) this.b), tLObject, (Object) ((String) this.c), (Object) ((wd) this.d), (byte) 14));
                return;
            case 28:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                byte[] bArr = (byte[]) this.c;
                byte[] bArr2 = (byte[]) this.d;
                if (tL_error == null) {
                    Utilities.e.b(new zza(twoStepVerificationActivity, bArr, tLObject, bArr2, (byte) 19));
                    return;
                } else {
                    ul.e3(new x0c(twoStepVerificationActivity, tL_error, (byte) 13));
                    return;
                }
            default:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$48((TL_phone.PhoneCall) this.c, (TL_phone.exportGroupCallInvite) this.d, tLObject, tL_error);
                return;
        }
    }

    public ju8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
