package defpackage;

import android.graphics.RectF;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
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
public final class ov8 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ov8(boolean[] zArr, hv0 hv0Var, TLRPC.UserFull userFull) {
        this.a = (byte) 15;
        this.b = zArr;
        this.d = hv0Var;
        this.c = userFull;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        pa7 pa7Var = null;
        r1 = null;
        r1 = null;
        am1 am1Var = null;
        pa7Var = null;
        boolean z = true;
        switch (this.a) {
            case 0:
                bm.f3(new ww7((pv8) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 9));
                return;
            case 1:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.getClass();
                bm.f3(new g47(privacySettingsActivity, (de) this.c, tLObject, (TL_account.setAccountTTL) this.d, (byte) 27));
                return;
            case 2:
                bz8 bz8Var = (bz8) this.d;
                RectF rectF = ProfileActivity.s7;
                bm.f3(new ww7((ProfileActivity) this.b, tLObject, (TLRPC.TL_username) this.c, bz8Var, tL_error, (byte) 12));
                return;
            case 3:
                TLRPC.User user = (TLRPC.User) this.d;
                RectF rectF2 = ProfileActivity.s7;
                bm.f3(new ww7((ProfileActivity) this.b, tLObject, (String) this.c, user, tL_error, (byte) 11));
                return;
            case 4:
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.d;
                RectF rectF3 = ProfileActivity.s7;
                bm.f3(new ww7((ProfileActivity) this.b, tLObject, (TLRPC.UserFull) this.c, tL_birthday, tL_error, (byte) 13));
                return;
            case 5:
                bm.f3(new nx8((iz8) this.b, tLObject, (njc) this.c, (TLRPC.Photo) this.d, (byte) 3));
                return;
            case 6:
                bm.f3(new ww7((i99) this.b, tLObject, (ArrayList) this.c, (TLRPC.TL_messages_sendQuickReplyMessages) this.d, tL_error));
                return;
            case 7:
                bm.f3(new nx8(tLObject, (HashMap) this.b, (c05) this.c, (g05) this.d, (byte) 11));
                return;
            case 8:
                bm.f3(new ww7((aaa) this.b, tL_error, tLObject, (TwoStepVerificationActivity) this.c, (TLRPC.User) this.d, (byte) 21));
                return;
            case 9:
                bm.f3(new ww7((yca) this.b, tLObject, (TLRPC.TL_inputStorePaymentGiftPremium) this.c, tL_error, (TLRPC.TL_payments_canPurchaseStore) this.d, (byte) 23));
                return;
            case 10:
                bm.f3(new nx8((zu7) ((qfa) this.b), tLObject, (Object) ((cfa) this.c), (String) this.d, (byte) 17));
                return;
            case 11:
                qfa qfaVar = (qfa) this.b;
                e eVar = (e) this.c;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.d;
                if (tL_error == null) {
                    qfaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    bm.f3(new yea(qfaVar, tL_error, eVar, tL_messages_editMessage, (byte) 1));
                    return;
                }
            case 12:
                bm.f3(new vda((qfa) this.b, (String) this.c, (List) this.d, (byte) 1));
                return;
            case 13:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                sessionsActivity.getClass();
                bm.f3(new nx8(sessionsActivity, (de) this.c, tL_error, (TLRPC.TL_authorization) this.d, (byte) 21));
                return;
            case 14:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                sessionsActivity2.getClass();
                bm.f3(new nx8(sessionsActivity2, (de) this.c, tL_error, (TLRPC.TL_webAuthorization) this.d, (byte) 20));
                return;
            case 15:
                bm.f3(new nx8(tLObject, (boolean[]) this.b, (hv0) this.d, (TLRPC.UserFull) this.c, (byte) 24));
                return;
            case 16:
                Utilities.d.b(new ww7((qta) this.b, tLObject, tL_error, (HashSet) this.c, (zt9) this.d, (byte) 27));
                return;
            case 17:
                h3b h3bVar = (h3b) this.b;
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) this.c;
                de deVar = (de) this.d;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    xi7.s1(h3bVar.a).k4(messages_messages.users, false);
                    xi7.s1(h3bVar.a).d4(messages_messages.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i);
                            if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.id == tL_messageActionStarGift.upgrade_msg_id) {
                                pa7Var = new pa7(h3bVar.a, message, false, false);
                                pa7Var.M5();
                            } else {
                                i++;
                            }
                        }
                    }
                }
                if (pa7Var != null) {
                    bm.f3(new n0b(h3bVar, deVar, pa7Var, (byte) 4));
                    return;
                } else {
                    bm.f3(new fd(deVar, (byte) 7));
                    return;
                }
            case 18:
                h3b h3bVar2 = (h3b) this.b;
                u11 u11Var = (u11) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (tLObject instanceof TLRPC.Updates) {
                    xi7.s1(h3bVar2.a).Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new n0b(h3bVar2, u11Var, tL_starGiftUnique, (byte) 0));
                    return;
                } else if (tL_error != null) {
                    if (tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                        bm.f3(new vv6(h3bVar2, u11Var, Long.parseLong(tL_error.text.substring(26)), (byte) 26));
                        return;
                    } else {
                        bm.f3(new n0b(h3bVar2, u11Var, tL_error, (byte) 1));
                        return;
                    }
                } else {
                    return;
                }
            case 19:
                bm.f3(new nx8((zu7) ((h3b) this.b), tLObject, (Object) ((TL_wallet.nftItem) this.c), (String) this.d, (byte) 27));
                return;
            case 20:
                bm.f3(new q4b((s5b) this.b, tL_error, (zkc) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d));
                return;
            case 21:
                bm.f3(new ww7((s5b) this.b, tL_error, (kz4) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 29));
                return;
            case 22:
                bm.f3(new ww7((s5b) this.b, tL_error, (pg2) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 28));
                return;
            case 23:
                s9b s9bVar = (s9b) this.b;
                String str = (String) this.c;
                gab gabVar = (gab) this.d;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        JSONObject jSONObject = new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data);
                        t9b t9bVar = s9bVar.r;
                        byte b = t9bVar.i;
                        if (t9bVar != s9bVar.x.x) {
                            z = false;
                        }
                        am1Var = hab.f0(jSONObject, b, z);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(s9bVar.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                bm.f3(new x0b(s9bVar, am1Var, str, gabVar, (byte) 2));
                return;
            case 24:
                bm.f3(new q4b((fdb) this.b, (String) this.c, tL_error, tLObject, (TextView) this.d));
                return;
            case 25:
                bm.f3(new q4b((fib) this.b, (de) this.c, tLObject, (TL_phone.getGroupCallStreamRtmpUrl) this.d, tL_error, (byte) 7));
                return;
            case 26:
                bm.f3(new q4b((inb) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 8));
                return;
            case 27:
                bm.f3(new x0b(tLObject, (lwb) this.b, (mwb) this.c, (TLRPC.TL_theme) this.d));
                return;
            case 28:
                bm.f3(new x0b((Object) ((h6c) this.b), tLObject, (Object) ((String) this.c), (Object) ((de) this.d), (byte) 14));
                return;
            default:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                byte[] bArr = (byte[]) this.c;
                byte[] bArr2 = (byte[]) this.d;
                if (tL_error == null) {
                    Utilities.e.b(new x0b(twoStepVerificationActivity, bArr, tLObject, bArr2, (byte) 19));
                    return;
                } else {
                    bm.f3(new rqb(twoStepVerificationActivity, tL_error, (byte) 23));
                    return;
                }
        }
    }

    public ov8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
