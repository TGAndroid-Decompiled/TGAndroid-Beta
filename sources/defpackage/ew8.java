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
public final class ew8 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ew8(boolean[] zArr, hv0 hv0Var, TLRPC.UserFull userFull) {
        this.a = (byte) 15;
        this.b = zArr;
        this.d = hv0Var;
        this.c = userFull;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        xa7 xa7Var = null;
        r1 = null;
        r1 = null;
        am1 am1Var = null;
        xa7Var = null;
        boolean z = true;
        switch (this.a) {
            case 0:
                bm.f3(new y88((Object) ((fw8) this.b), tLObject, (Object) ((TLRPC.UserFull) this.c), (Object) ((TL_account.TL_birthday) this.d), tL_error, (byte) 8));
                return;
            case 1:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.getClass();
                bm.f3(new u37(privacySettingsActivity, (de) this.c, tLObject, (TL_account.setAccountTTL) this.d, (byte) 28));
                return;
            case 2:
                sz8 sz8Var = (sz8) this.d;
                RectF rectF = ProfileActivity.s7;
                bm.f3(new y88((Object) ((ProfileActivity) this.b), tLObject, (Object) ((TLRPC.TL_username) this.c), (Object) sz8Var, tL_error, (byte) 11));
                return;
            case 3:
                TLRPC.User user = (TLRPC.User) this.d;
                RectF rectF2 = ProfileActivity.s7;
                bm.f3(new y88((Object) ((ProfileActivity) this.b), tLObject, (Object) ((String) this.c), (Object) user, tL_error, (byte) 10));
                return;
            case 4:
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.d;
                RectF rectF3 = ProfileActivity.s7;
                bm.f3(new y88((Object) ((ProfileActivity) this.b), tLObject, (Object) ((TLRPC.UserFull) this.c), (Object) tL_birthday, tL_error, (byte) 12));
                return;
            case 5:
                bm.f3(new cy8((a09) this.b, tLObject, (wkc) this.c, (TLRPC.Photo) this.d, (byte) 4));
                return;
            case 6:
                bm.f3(new y88((Object) ((aa9) this.b), tLObject, (Object) ((ArrayList) this.c), (Object) ((TLRPC.TL_messages_sendQuickReplyMessages) this.d), tL_error, (byte) 15));
                return;
            case 7:
                bm.f3(new cy8(tLObject, (Object) ((HashMap) this.b), (Object) ((s05) this.c), (Object) ((w05) this.d), (byte) 12));
                return;
            case 8:
                bm.f3(new y88((xaa) this.b, tL_error, tLObject, (TwoStepVerificationActivity) this.c, (TLRPC.User) this.d, (byte) 19));
                return;
            case 9:
                bm.f3(new y88((vda) this.b, tLObject, (TLRPC.TL_inputStorePaymentGiftPremium) this.c, tL_error, (TLRPC.TL_payments_canPurchaseStore) this.d));
                return;
            case 10:
                bm.f3(new cy8((nga) this.b, tLObject, (zfa) this.c, (String) this.d, (byte) 18));
                return;
            case 11:
                nga ngaVar = (nga) this.b;
                e eVar = (e) this.c;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.d;
                if (tL_error == null) {
                    ngaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    bm.f3(new vfa(ngaVar, tL_error, eVar, tL_messages_editMessage, (byte) 1));
                    return;
                }
            case 12:
                bm.f3(new sea((nga) this.b, (String) this.c, (List) this.d, (byte) 1));
                return;
            case 13:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                sessionsActivity.getClass();
                bm.f3(new cy8((Object) sessionsActivity, (Object) ((de) this.c), tL_error, (Object) ((TLRPC.TL_authorization) this.d), (byte) 22));
                return;
            case 14:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                sessionsActivity2.getClass();
                bm.f3(new cy8((Object) sessionsActivity2, (Object) ((de) this.c), tL_error, (Object) ((TLRPC.TL_webAuthorization) this.d), (byte) 21));
                return;
            case 15:
                bm.f3(new cy8(tLObject, (Object) ((boolean[]) this.b), (Object) ((hv0) this.d), (Object) ((TLRPC.UserFull) this.c), (byte) 25));
                return;
            case 16:
                Utilities.d.b(new y88((byte) 25, (rua) this.b, tLObject, (HashSet) this.c, (aq9) this.d, tL_error));
                return;
            case 17:
                p4b p4bVar = (p4b) this.b;
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) this.c;
                de deVar = (de) this.d;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    ij7.s1(p4bVar.a).k4(messages_messages.users, false);
                    ij7.s1(p4bVar.a).d4(messages_messages.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i);
                            if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.id == tL_messageActionStarGift.upgrade_msg_id) {
                                xa7Var = new xa7(p4bVar.a, message, false, false);
                                xa7Var.P5();
                            } else {
                                i++;
                            }
                        }
                    }
                }
                if (xa7Var != null) {
                    bm.f3(new gza(p4bVar, deVar, xa7Var, (byte) 7));
                    return;
                } else {
                    bm.f3(new fd(deVar, (byte) 7));
                    return;
                }
            case 18:
                p4b p4bVar2 = (p4b) this.b;
                u11 u11Var = (u11) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (tLObject instanceof TLRPC.Updates) {
                    ij7.s1(p4bVar2.a).Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new gza(p4bVar2, u11Var, tL_starGiftUnique, (byte) 2));
                    return;
                } else if (tL_error != null) {
                    if (tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                        bm.f3(new ew6(p4bVar2, u11Var, Long.parseLong(tL_error.text.substring(26)), (byte) 26));
                        return;
                    } else {
                        bm.f3(new gza(p4bVar2, u11Var, tL_error, (byte) 3));
                        return;
                    }
                } else {
                    return;
                }
            case 19:
                bm.f3(new cy8((p4b) this.b, tLObject, (TL_wallet.nftItem) this.c, (String) this.d, (byte) 27));
                return;
            case 20:
                bm.f3(new k6b((a7b) this.b, tL_error, (jmc) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 0));
                return;
            case 21:
                bm.f3(new y88((a7b) this.b, tL_error, (wz4) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 27));
                return;
            case 22:
                bm.f3(new y88((a7b) this.b, tL_error, (xg2) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 26));
                return;
            case 23:
                abb abbVar = (abb) this.b;
                String str = (String) this.c;
                obb obbVar = (obb) this.d;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        JSONObject jSONObject = new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data);
                        bbb bbbVar = abbVar.r;
                        byte b = bbbVar.i;
                        if (bbbVar != abbVar.x.x) {
                            z = false;
                        }
                        am1Var = pbb.g0(jSONObject, b, z);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(abbVar.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                bm.f3(new x1b(abbVar, am1Var, str, obbVar, (byte) 3));
                return;
            case 24:
                bm.f3(new k6b((Object) ((meb) this.b), (Object) ((String) this.c), (TLObject) tL_error, tLObject, (KeyEvent.Callback) ((TextView) this.d), (byte) 3));
                return;
            case 25:
                bm.f3(new k6b((ljb) this.b, (de) this.c, tLObject, (TL_phone.getGroupCallStreamRtmpUrl) this.d, tL_error));
                return;
            case 26:
                bm.f3(new k6b((pob) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error));
                return;
            case 27:
                bm.f3(new x1b(tLObject, (txb) this.b, (uxb) this.c, (TLRPC.TL_theme) this.d, (byte) 13));
                return;
            case 28:
                bm.f3(new x1b((u7c) this.b, tLObject, (String) this.c, (de) this.d, (byte) 15));
                return;
            default:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                byte[] bArr = (byte[]) this.c;
                byte[] bArr2 = (byte[]) this.d;
                if (tL_error == null) {
                    Utilities.e.b(new x1b(twoStepVerificationActivity, bArr, tLObject, bArr2, (byte) 19));
                    return;
                } else {
                    bm.f3(new zrb(twoStepVerificationActivity, tL_error, (byte) 23));
                    return;
                }
        }
    }

    public ew8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
