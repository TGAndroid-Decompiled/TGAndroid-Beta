package defpackage;

import android.graphics.RectF;
import android.view.KeyEvent;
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
public final class hw8 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public hw8(boolean[] zArr, hv0 hv0Var, TLRPC.UserFull userFull) {
        this.a = (byte) 15;
        this.b = zArr;
        this.d = hv0Var;
        this.c = userFull;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ab7 ab7Var = null;
        r1 = null;
        r1 = null;
        am1 am1Var = null;
        ab7Var = null;
        boolean z = true;
        switch (this.a) {
            case 0:
                bm.f3(new b98((Object) ((iw8) this.b), tLObject, (Object) ((TLRPC.UserFull) this.c), (Object) ((TL_account.TL_birthday) this.d), tL_error, (byte) 8));
                return;
            case 1:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.getClass();
                bm.f3(new x37(privacySettingsActivity, (de) this.c, tLObject, (TL_account.setAccountTTL) this.d, (byte) 28));
                return;
            case 2:
                xz8 xz8Var = (xz8) this.d;
                RectF rectF = ProfileActivity.s7;
                bm.f3(new b98((Object) ((ProfileActivity) this.b), tLObject, (Object) ((TLRPC.TL_username) this.c), (Object) xz8Var, tL_error, (byte) 11));
                return;
            case 3:
                TLRPC.User user = (TLRPC.User) this.d;
                RectF rectF2 = ProfileActivity.s7;
                bm.f3(new b98((Object) ((ProfileActivity) this.b), tLObject, (Object) ((String) this.c), (Object) user, tL_error, (byte) 10));
                return;
            case 4:
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.d;
                RectF rectF3 = ProfileActivity.s7;
                bm.f3(new b98((Object) ((ProfileActivity) this.b), tLObject, (Object) ((TLRPC.UserFull) this.c), (Object) tL_birthday, tL_error, (byte) 12));
                return;
            case 5:
                bm.f3(new fy8((f09) this.b, tLObject, (dlc) this.c, (TLRPC.Photo) this.d, (byte) 4));
                return;
            case 6:
                bm.f3(new b98((Object) ((da9) this.b), tLObject, (Object) ((ArrayList) this.c), (Object) ((TLRPC.TL_messages_sendQuickReplyMessages) this.d), tL_error, (byte) 15));
                return;
            case 7:
                bm.f3(new fy8(tLObject, (Object) ((HashMap) this.b), (Object) ((u05) this.c), (Object) ((y05) this.d), (byte) 12));
                return;
            case 8:
                bm.f3(new b98((aba) this.b, tL_error, tLObject, (TwoStepVerificationActivity) this.c, (TLRPC.User) this.d, (byte) 19));
                return;
            case 9:
                bm.f3(new b98((yda) this.b, tLObject, (TLRPC.TL_inputStorePaymentGiftPremium) this.c, tL_error, (TLRPC.TL_payments_canPurchaseStore) this.d));
                return;
            case 10:
                bm.f3(new fy8((qga) this.b, tLObject, (cga) this.c, (String) this.d, (byte) 18));
                return;
            case 11:
                qga qgaVar = (qga) this.b;
                e eVar = (e) this.c;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.d;
                if (tL_error == null) {
                    qgaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    bm.f3(new yfa(qgaVar, tL_error, eVar, tL_messages_editMessage, (byte) 1));
                    return;
                }
            case 12:
                bm.f3(new vea((qga) this.b, (String) this.c, (List) this.d, (byte) 1));
                return;
            case 13:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                sessionsActivity.getClass();
                bm.f3(new fy8((Object) sessionsActivity, (Object) ((de) this.c), tL_error, (Object) ((TLRPC.TL_authorization) this.d), (byte) 22));
                return;
            case 14:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                sessionsActivity2.getClass();
                bm.f3(new fy8((Object) sessionsActivity2, (Object) ((de) this.c), tL_error, (Object) ((TLRPC.TL_webAuthorization) this.d), (byte) 21));
                return;
            case 15:
                bm.f3(new fy8(tLObject, (Object) ((boolean[]) this.b), (Object) ((hv0) this.d), (Object) ((TLRPC.UserFull) this.c), (byte) 25));
                return;
            case 16:
                Utilities.d.b(new b98((byte) 25, (uua) this.b, tLObject, (HashSet) this.c, (eq9) this.d, tL_error));
                return;
            case 17:
                s4b s4bVar = (s4b) this.b;
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) this.c;
                de deVar = (de) this.d;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    lj7.s1(s4bVar.a).k4(messages_messages.users, false);
                    lj7.s1(s4bVar.a).d4(messages_messages.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i);
                            if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.id == tL_messageActionStarGift.upgrade_msg_id) {
                                ab7Var = new ab7(s4bVar.a, message, false, false);
                                ab7Var.P5();
                            } else {
                                i++;
                            }
                        }
                    }
                }
                if (ab7Var != null) {
                    bm.f3(new jza(s4bVar, deVar, ab7Var, (byte) 7));
                    return;
                } else {
                    bm.f3(new fd(deVar, (byte) 7));
                    return;
                }
            case 18:
                s4b s4bVar2 = (s4b) this.b;
                u11 u11Var = (u11) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (tLObject instanceof TLRPC.Updates) {
                    lj7.s1(s4bVar2.a).Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new jza(s4bVar2, u11Var, tL_starGiftUnique, (byte) 2));
                    return;
                } else if (tL_error != null) {
                    if (tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                        bm.f3(new hw6(s4bVar2, u11Var, Long.parseLong(tL_error.text.substring(26)), (byte) 26));
                        return;
                    } else {
                        bm.f3(new jza(s4bVar2, u11Var, tL_error, (byte) 3));
                        return;
                    }
                } else {
                    return;
                }
            case 19:
                bm.f3(new fy8((s4b) this.b, tLObject, (TL_wallet.nftItem) this.c, (String) this.d, (byte) 27));
                return;
            case 20:
                bm.f3(new n6b((d7b) this.b, tL_error, (qmc) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 0));
                return;
            case 21:
                bm.f3(new b98((d7b) this.b, tL_error, (yz4) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 27));
                return;
            case 22:
                bm.f3(new b98((d7b) this.b, tL_error, (xg2) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 26));
                return;
            case 23:
                dbb dbbVar = (dbb) this.b;
                String str = (String) this.c;
                rbb rbbVar = (rbb) this.d;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        JSONObject jSONObject = new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data);
                        ebb ebbVar = dbbVar.r;
                        byte b = ebbVar.i;
                        if (ebbVar != dbbVar.x.x) {
                            z = false;
                        }
                        am1Var = sbb.g0(jSONObject, b, z);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(dbbVar.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                bm.f3(new a2b(dbbVar, am1Var, str, rbbVar, (byte) 3));
                return;
            case 24:
                bm.f3(new n6b((Object) ((peb) this.b), (Object) ((String) this.c), (TLObject) tL_error, tLObject, (KeyEvent.Callback) ((TextView) this.d), (byte) 3));
                return;
            case 25:
                bm.f3(new n6b((sjb) this.b, (de) this.c, tLObject, (TL_phone.getGroupCallStreamRtmpUrl) this.d, tL_error));
                return;
            case 26:
                bm.f3(new n6b((wob) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error));
                return;
            case 27:
                bm.f3(new a2b(tLObject, (ayb) this.b, (byb) this.c, (TLRPC.TL_theme) this.d, (byte) 13));
                return;
            case 28:
                bm.f3(new a2b((b8c) this.b, tLObject, (String) this.c, (de) this.d, (byte) 15));
                return;
            default:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                byte[] bArr = (byte[]) this.c;
                byte[] bArr2 = (byte[]) this.d;
                if (tL_error == null) {
                    Utilities.e.b(new a2b(twoStepVerificationActivity, bArr, tLObject, bArr2, (byte) 19));
                    return;
                } else {
                    bm.f3(new gsb(twoStepVerificationActivity, tL_error, (byte) 23));
                    return;
                }
        }
    }

    public hw8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
