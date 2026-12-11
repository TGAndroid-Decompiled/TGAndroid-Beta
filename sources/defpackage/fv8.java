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
public final class fv8 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public fv8(boolean[] zArr, hv0 hv0Var, TLRPC.UserFull userFull) {
        this.a = (byte) 15;
        this.b = zArr;
        this.d = hv0Var;
        this.c = userFull;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ca7 ca7Var = null;
        r1 = null;
        r1 = null;
        xl1 xl1Var = null;
        ca7Var = null;
        boolean z = true;
        switch (this.a) {
            case 0:
                am.f3(new w78((Object) ((gv8) this.b), tLObject, (Object) ((TLRPC.UserFull) this.c), (Object) ((TL_account.TL_birthday) this.d), tL_error, (byte) 8));
                return;
            case 1:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.getClass();
                am.f3(new u37(privacySettingsActivity, (ce) this.c, tLObject, (TL_account.setAccountTTL) this.d, (byte) 27));
                return;
            case 2:
                sy8 sy8Var = (sy8) this.d;
                RectF rectF = ProfileActivity.s7;
                am.f3(new w78((Object) ((ProfileActivity) this.b), tLObject, (Object) ((TLRPC.TL_username) this.c), (Object) sy8Var, tL_error, (byte) 11));
                return;
            case 3:
                TLRPC.User user = (TLRPC.User) this.d;
                RectF rectF2 = ProfileActivity.s7;
                am.f3(new w78((Object) ((ProfileActivity) this.b), tLObject, (Object) ((String) this.c), (Object) user, tL_error, (byte) 10));
                return;
            case 4:
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.d;
                RectF rectF3 = ProfileActivity.s7;
                am.f3(new w78((Object) ((ProfileActivity) this.b), tLObject, (Object) ((TLRPC.UserFull) this.c), (Object) tL_birthday, tL_error, (byte) 12));
                return;
            case 5:
                am.f3(new ex8((zy8) this.b, tLObject, (djc) this.c, (TLRPC.Photo) this.d, (byte) 3));
                return;
            case 6:
                am.f3(new w78((Object) ((z89) this.b), tLObject, (Object) ((ArrayList) this.c), (Object) ((TLRPC.TL_messages_sendQuickReplyMessages) this.d), tL_error, (byte) 15));
                return;
            case 7:
                am.f3(new ex8(tLObject, (HashMap) this.b, (c05) this.c, (g05) this.d, (byte) 11));
                return;
            case 8:
                am.f3(new w78((s9a) this.b, tL_error, tLObject, (TwoStepVerificationActivity) this.c, (TLRPC.User) this.d, (byte) 19));
                return;
            case 9:
                am.f3(new w78((rca) this.b, tLObject, (TLRPC.TL_inputStorePaymentGiftPremium) this.c, tL_error, (TLRPC.TL_payments_canPurchaseStore) this.d));
                return;
            case 10:
                am.f3(new ex8((nu7) ((ifa) this.b), tLObject, (Object) ((uea) this.c), (String) this.d, (byte) 17));
                return;
            case 11:
                ifa ifaVar = (ifa) this.b;
                e eVar = (e) this.c;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.d;
                if (tL_error == null) {
                    ifaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    am.f3(new qea(ifaVar, tL_error, eVar, tL_messages_editMessage, (byte) 1));
                    return;
                }
            case 12:
                am.f3(new oda((ifa) this.b, (String) this.c, (List) this.d, (byte) 1));
                return;
            case 13:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                sessionsActivity.getClass();
                am.f3(new ex8(sessionsActivity, (ce) this.c, tL_error, (TLRPC.TL_authorization) this.d, (byte) 21));
                return;
            case 14:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                sessionsActivity2.getClass();
                am.f3(new ex8(sessionsActivity2, (ce) this.c, tL_error, (TLRPC.TL_webAuthorization) this.d, (byte) 20));
                return;
            case 15:
                am.f3(new ex8(tLObject, (boolean[]) this.b, (hv0) this.d, (TLRPC.UserFull) this.c, (byte) 24));
                return;
            case 16:
                Utilities.d.b(new w78((byte) 25, (jta) this.b, tLObject, (HashSet) this.c, (ep9) this.d, tL_error));
                return;
            case 17:
                d3b d3bVar = (d3b) this.b;
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) this.c;
                ce ceVar = (ce) this.d;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    li7.s1(d3bVar.a).k4(messages_messages.users, false);
                    li7.s1(d3bVar.a).d4(messages_messages.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i);
                            if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.id == tL_messageActionStarGift.upgrade_msg_id) {
                                ca7Var = new ca7(d3bVar.a, message, false, false);
                                ca7Var.N5();
                            } else {
                                i++;
                            }
                        }
                    }
                }
                if (ca7Var != null) {
                    am.f3(new j0b(d3bVar, ceVar, ca7Var, (byte) 5));
                    return;
                } else {
                    am.f3(new ed(ceVar, (byte) 7));
                    return;
                }
            case 18:
                d3b d3bVar2 = (d3b) this.b;
                u11 u11Var = (u11) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (tLObject instanceof TLRPC.Updates) {
                    li7.s1(d3bVar2.a).Z3((TLRPC.Updates) tLObject, false);
                    am.f3(new j0b(d3bVar2, u11Var, tL_starGiftUnique, (byte) 0));
                    return;
                } else if (tL_error != null) {
                    if (tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                        am.f3(new jv6(d3bVar2, u11Var, Long.parseLong(tL_error.text.substring(26)), (byte) 27));
                        return;
                    } else {
                        am.f3(new j0b(d3bVar2, u11Var, tL_error, (byte) 1));
                        return;
                    }
                } else {
                    return;
                }
            case 19:
                am.f3(new ex8((nu7) ((d3b) this.b), tLObject, (Object) ((TL_wallet.nftItem) this.c), (String) this.d, (byte) 27));
                return;
            case 20:
                am.f3(new y4b((o5b) this.b, tL_error, (qkc) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 0));
                return;
            case 21:
                am.f3(new w78((o5b) this.b, tL_error, (iz4) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 27));
                return;
            case 22:
                am.f3(new w78((o5b) this.b, tL_error, (og2) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 26));
                return;
            case 23:
                n9b n9bVar = (n9b) this.b;
                String str = (String) this.c;
                bab babVar = (bab) this.d;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        JSONObject jSONObject = new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data);
                        o9b o9bVar = n9bVar.r;
                        byte b = o9bVar.i;
                        if (o9bVar != n9bVar.x.x) {
                            z = false;
                        }
                        xl1Var = cab.g0(jSONObject, b, z);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(n9bVar.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                am.f3(new p0b(n9bVar, xl1Var, str, babVar, (byte) 2));
                return;
            case 24:
                am.f3(new y4b((Object) ((adb) this.b), (Object) ((String) this.c), (TLObject) tL_error, tLObject, (KeyEvent.Callback) ((TextView) this.d), (byte) 3));
                return;
            case 25:
                am.f3(new y4b((zhb) this.b, (ce) this.c, tLObject, (TL_phone.getGroupCallStreamRtmpUrl) this.d, tL_error));
                return;
            case 26:
                am.f3(new y4b((enb) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error));
                return;
            case 27:
                am.f3(new p0b(tLObject, (hwb) this.b, (iwb) this.c, (TLRPC.TL_theme) this.d));
                return;
            case 28:
                am.f3(new p0b((Object) ((b6c) this.b), tLObject, (Object) ((String) this.c), (Object) ((ce) this.d), (byte) 14));
                return;
            default:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                byte[] bArr = (byte[]) this.c;
                byte[] bArr2 = (byte[]) this.d;
                if (tL_error == null) {
                    Utilities.e.b(new p0b(twoStepVerificationActivity, bArr, tLObject, bArr2, (byte) 18));
                    return;
                } else {
                    am.f3(new nqb(twoStepVerificationActivity, tL_error, (byte) 23));
                    return;
                }
        }
    }

    public fv8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
