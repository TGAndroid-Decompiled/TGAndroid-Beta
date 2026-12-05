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
public final class du8 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public du8(boolean[] zArr, xu0 xu0Var, TLRPC.UserFull userFull) {
        this.a = (byte) 14;
        this.b = zArr;
        this.d = xu0Var;
        this.c = userFull;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        e97 e97Var = null;
        r1 = null;
        r1 = null;
        pl1 pl1Var = null;
        e97Var = null;
        boolean z = true;
        switch (this.a) {
            case 0:
                pl.e3(new kv7((eu8) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 9));
                return;
            case 1:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.getClass();
                pl.e3(new w27(privacySettingsActivity, (qd) this.c, tLObject, (TL_account.setAccountTTL) this.d, (byte) 27));
                return;
            case 2:
                kx8 kx8Var = (kx8) this.d;
                RectF rectF = ProfileActivity.a7;
                pl.e3(new kv7((ProfileActivity) this.b, tLObject, (TLRPC.TL_username) this.c, kx8Var, tL_error, (byte) 11));
                return;
            case 3:
                TLRPC.User user = (TLRPC.User) this.d;
                RectF rectF2 = ProfileActivity.a7;
                pl.e3(new kv7((ProfileActivity) this.b, tLObject, (String) this.c, user, tL_error, (byte) 12));
                return;
            case 4:
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.d;
                RectF rectF3 = ProfileActivity.a7;
                pl.e3(new kv7((ProfileActivity) this.b, tLObject, (TLRPC.UserFull) this.c, tL_birthday, tL_error, (byte) 13));
                return;
            case 5:
                pl.e3(new bw8((sx8) this.b, tLObject, (nic) this.c, (TLRPC.Photo) this.d, (byte) 3));
                return;
            case 6:
                pl.e3(new kv7((u79) this.b, tLObject, (ArrayList) this.c, (TLRPC.TL_messages_sendQuickReplyMessages) this.d, tL_error));
                return;
            case 7:
                pl.e3(new kv7((u8a) this.b, tL_error, tLObject, (TwoStepVerificationActivity) this.c, (TLRPC.User) this.d, (byte) 19));
                return;
            case 8:
                pl.e3(new kv7((tba) this.b, tLObject, (TLRPC.TL_inputStorePaymentGiftPremium) this.c, tL_error, (TLRPC.TL_payments_canPurchaseStore) this.d, (byte) 21));
                return;
            case 9:
                pl.e3(new bw8((kea) this.b, tLObject, (wda) this.c, (String) this.d, (byte) 17));
                return;
            case 10:
                kea keaVar = (kea) this.b;
                e eVar = (e) this.c;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.d;
                if (tL_error == null) {
                    keaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    pl.e3(new sda(keaVar, tL_error, eVar, tL_messages_editMessage, (byte) 1));
                    return;
                }
            case 11:
                pl.e3(new qca((kea) this.b, (String) this.c, (List) this.d, (byte) 1));
                return;
            case 12:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                sessionsActivity.getClass();
                pl.e3(new bw8((Object) sessionsActivity, (Object) ((qd) this.c), tL_error, (Object) ((TLRPC.TL_authorization) this.d), (byte) 21));
                return;
            case 13:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                sessionsActivity2.getClass();
                pl.e3(new bw8((Object) sessionsActivity2, (Object) ((qd) this.c), tL_error, (Object) ((TLRPC.TL_webAuthorization) this.d), (byte) 20));
                return;
            case 14:
                pl.e3(new bw8(tLObject, (boolean[]) this.b, (xu0) this.d, (TLRPC.UserFull) this.c));
                return;
            case 15:
                Utilities.d.b(new kv7((gsa) this.b, tLObject, tL_error, (HashSet) this.c, (ts9) this.d, (byte) 25));
                return;
            case 16:
                d2b d2bVar = (d2b) this.b;
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) this.c;
                qd qdVar = (qd) this.d;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    kh7.s1(d2bVar.a).k4(messages_messages.users, false);
                    kh7.s1(d2bVar.a).d4(messages_messages.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i);
                            if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.id == tL_messageActionStarGift.upgrade_msg_id) {
                                e97Var = new e97(d2bVar.a, message, false, false);
                                e97Var.M5();
                            } else {
                                i++;
                            }
                        }
                    }
                }
                if (e97Var != null) {
                    pl.e3(new mza(d2bVar, qdVar, e97Var, (byte) 4));
                    return;
                } else {
                    pl.e3(new cd(qdVar, (byte) 6));
                    return;
                }
            case 17:
                d2b d2bVar2 = (d2b) this.b;
                k11 k11Var = (k11) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (tLObject instanceof TLRPC.Updates) {
                    kh7.s1(d2bVar2.a).Z3((TLRPC.Updates) tLObject, false);
                    pl.e3(new mza(d2bVar2, k11Var, tL_starGiftUnique, (byte) 0));
                    return;
                } else if (tL_error != null) {
                    if (tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                        pl.e3(new ku6(d2bVar2, k11Var, Long.parseLong(tL_error.text.substring(26)), (byte) 27));
                        return;
                    } else {
                        pl.e3(new mza(d2bVar2, k11Var, tL_error, (byte) 1));
                        return;
                    }
                } else {
                    return;
                }
            case 18:
                pl.e3(new bw8((d2b) this.b, tLObject, (TL_wallet.nftItem) this.c, (String) this.d, (byte) 27));
                return;
            case 19:
                pl.e3(new y3b((o4b) this.b, tL_error, (yjc) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 0));
                return;
            case 20:
                pl.e3(new kv7((o4b) this.b, tL_error, (az4) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 27));
                return;
            case 21:
                pl.e3(new kv7((o4b) this.b, tL_error, (gg2) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 26));
                return;
            case 22:
                n8b n8bVar = (n8b) this.b;
                String str = (String) this.c;
                b9b b9bVar = (b9b) this.d;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        JSONObject jSONObject = new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data);
                        o8b o8bVar = n8bVar.r;
                        byte b = o8bVar.i;
                        if (o8bVar != n8bVar.x.x) {
                            z = false;
                        }
                        pl1Var = c9b.f0(jSONObject, b, z);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(n8bVar.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                pl.e3(new qza(n8bVar, pl1Var, str, b9bVar, (byte) 2));
                return;
            case 23:
                pl.e3(new y3b((Object) ((zbb) this.b), (Object) ((String) this.c), (TLObject) tL_error, tLObject, (KeyEvent.Callback) ((TextView) this.d), (byte) 3));
                return;
            case 24:
                pl.e3(new y3b((ahb) this.b, (qd) this.c, tLObject, (TL_phone.getGroupCallStreamRtmpUrl) this.d, tL_error));
                return;
            case 25:
                pl.e3(new y3b((emb) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error));
                return;
            case 26:
                pl.e3(new qza(tLObject, (jvb) this.b, (kvb) this.c, (TLRPC.TL_theme) this.d));
                return;
            case 27:
                pl.e3(new qza((Object) ((g5c) this.b), tLObject, (Object) ((String) this.c), (Object) ((qd) this.d), (byte) 14));
                return;
            case 28:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                byte[] bArr = (byte[]) this.c;
                byte[] bArr2 = (byte[]) this.d;
                if (tL_error == null) {
                    Utilities.e.b(new qza(twoStepVerificationActivity, bArr, tLObject, bArr2, (byte) 19));
                    return;
                } else {
                    pl.e3(new q0c(twoStepVerificationActivity, tL_error, (byte) 13));
                    return;
                }
            default:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$48((TL_phone.PhoneCall) this.c, (TL_phone.exportGroupCallInvite) this.d, tLObject, tL_error);
                return;
        }
    }

    public du8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
