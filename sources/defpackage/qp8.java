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
public final class qp8 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public qp8(boolean[] zArr, yt0 yt0Var, TLRPC.UserFull userFull) {
        this.a = (byte) 14;
        this.b = zArr;
        this.d = yt0Var;
        this.c = userFull;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        y57 y57Var = null;
        r1 = null;
        r1 = null;
        qk1 qk1Var = null;
        y57Var = null;
        boolean z = true;
        switch (this.a) {
            case 0:
                gl.d3(new xq7((rp8) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 9));
                return;
            case 1:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.getClass();
                gl.d3(new sz6(privacySettingsActivity, (hd) this.c, tLObject, (TL_account.setAccountTTL) this.d, (byte) 27));
                return;
            case 2:
                at8 at8Var = (at8) this.d;
                RectF rectF = ProfileActivity.Z6;
                gl.d3(new xq7((ProfileActivity) this.b, tLObject, (TLRPC.TL_username) this.c, at8Var, tL_error, (byte) 11));
                return;
            case 3:
                TLRPC.User user = (TLRPC.User) this.d;
                RectF rectF2 = ProfileActivity.Z6;
                gl.d3(new xq7((ProfileActivity) this.b, tLObject, (String) this.c, user, tL_error, (byte) 12));
                return;
            case 4:
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.d;
                RectF rectF3 = ProfileActivity.Z6;
                gl.d3(new xq7((ProfileActivity) this.b, tLObject, (TLRPC.UserFull) this.c, tL_birthday, tL_error, (byte) 13));
                return;
            case 5:
                gl.d3(new rr8((it8) this.b, tLObject, (pdc) this.c, (TLRPC.Photo) this.d, (byte) 3));
                return;
            case 6:
                gl.d3(new xq7((Object) ((j39) this.b), (Object) tLObject, (ArrayList) this.c, (Object) ((TLRPC.TL_messages_sendQuickReplyMessages) this.d), (Object) tL_error, (byte) 16));
                return;
            case 7:
                gl.d3(new xq7((m4a) this.b, tL_error, tLObject, (TwoStepVerificationActivity) this.c, (TLRPC.User) this.d, (byte) 19));
                return;
            case 8:
                gl.d3(new xq7((l7a) this.b, tLObject, (TLRPC.TL_inputStorePaymentGiftPremium) this.c, tL_error, (TLRPC.TL_payments_canPurchaseStore) this.d, (byte) 21));
                return;
            case 9:
                gl.d3(new rr8((eaa) this.b, tLObject, (p9a) this.c, (String) this.d, (byte) 17));
                return;
            case 10:
                eaa eaaVar = (eaa) this.b;
                e eVar = (e) this.c;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.d;
                if (tL_error == null) {
                    eaaVar.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    gl.d3(new l9a(eaaVar, tL_error, eVar, tL_messages_editMessage, (byte) 1));
                    return;
                }
            case 11:
                gl.d3(new i8a((eaa) this.b, (String) this.c, (List) this.d, (byte) 1));
                return;
            case 12:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                sessionsActivity.getClass();
                gl.d3(new rr8(sessionsActivity, (hd) this.c, tL_error, (TLRPC.TL_authorization) this.d, (byte) 21));
                return;
            case 13:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                sessionsActivity2.getClass();
                gl.d3(new rr8(sessionsActivity2, (hd) this.c, tL_error, (TLRPC.TL_webAuthorization) this.d, (byte) 20));
                return;
            case 14:
                gl.d3(new rr8(tLObject, (boolean[]) this.b, (yt0) this.d, (TLRPC.UserFull) this.c));
                return;
            case 15:
                kxa kxaVar = (kxa) this.b;
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) this.c;
                hd hdVar = (hd) this.d;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    ce7.s1(kxaVar.a).j4(messages_messages.users, false);
                    ce7.s1(kxaVar.a).c4(messages_messages.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i);
                            if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.id == tL_messageActionStarGift.upgrade_msg_id) {
                                y57Var = new y57(kxaVar.a, message, false, false);
                                y57Var.K5();
                            } else {
                                i++;
                            }
                        }
                    }
                }
                if (y57Var != null) {
                    gl.d3(new dva(kxaVar, hdVar, y57Var, (byte) 2));
                    return;
                } else {
                    gl.d3(new tc(hdVar, (byte) 6));
                    return;
                }
            case 16:
                kxa kxaVar2 = (kxa) this.b;
                m01 m01Var = (m01) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (tLObject instanceof TLRPC.Updates) {
                    ce7.s1(kxaVar2.a).Y3((TLRPC.Updates) tLObject, false);
                    gl.d3(new hp9(kxaVar2, m01Var, tL_starGiftUnique, (byte) 28));
                    return;
                } else if (tL_error != null) {
                    if (tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                        gl.d3(new fr6(kxaVar2, m01Var, Long.parseLong(tL_error.text.substring(26)), (byte) 27));
                        return;
                    } else {
                        gl.d3(new hp9(kxaVar2, m01Var, tL_error, (byte) 29));
                        return;
                    }
                } else {
                    return;
                }
            case 17:
                gl.d3(new rr8((kxa) this.b, tLObject, (TL_wallet.nftItem) this.c, (String) this.d, (byte) 27));
                return;
            case 18:
                gl.d3(new xq7((wza) this.b, tL_error, (zec) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 29));
                return;
            case 19:
                gl.d3(new xq7((wza) this.b, tL_error, (fw4) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 26));
                return;
            case 20:
                gl.d3(new xq7((wza) this.b, tL_error, (ze2) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 25));
                return;
            case 21:
                v3b v3bVar = (v3b) this.b;
                String str = (String) this.c;
                j4b j4bVar = (j4b) this.d;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        JSONObject jSONObject = new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data);
                        w3b w3bVar = v3bVar.r;
                        byte b = w3bVar.i;
                        if (w3bVar != v3bVar.x.x) {
                            z = false;
                        }
                        qk1Var = k4b.d0(jSONObject, b, z);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(v3bVar.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                gl.d3(new uua(v3bVar, qk1Var, str, j4bVar, (byte) 2));
                return;
            case 22:
                gl.d3(new hza((i7b) this.b, (String) this.c, tL_error, tLObject, (TextView) this.d, (byte) 2));
                return;
            case 23:
                gl.d3(new hza((jcb) this.b, (hd) this.c, tLObject, (TL_phone.getGroupCallStreamRtmpUrl) this.d, tL_error, (byte) 4));
                return;
            case 24:
                gl.d3(new hza((lhb) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 5));
                return;
            case 25:
                gl.d3(new uua(tLObject, (nqb) this.b, (oqb) this.c, (TLRPC.TL_theme) this.d));
                return;
            case 26:
                gl.d3(new uua((Object) ((j0c) this.b), tLObject, (Object) ((String) this.c), (Object) ((hd) this.d), (byte) 14));
                return;
            case 27:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                byte[] bArr = (byte[]) this.c;
                byte[] bArr2 = (byte[]) this.d;
                if (tL_error == null) {
                    Utilities.e.c(new uua(twoStepVerificationActivity, bArr, tLObject, bArr2, (byte) 19));
                    return;
                } else {
                    gl.d3(new n9c(twoStepVerificationActivity, tL_error, (byte) 0));
                    return;
                }
            case 28:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$48((TL_phone.PhoneCall) this.c, (TL_phone.exportGroupCallInvite) this.d, tLObject, tL_error);
                return;
            default:
                VoIPService.lambda$startConferenceGroupCall$52((ArrayList) this.b, (ArrayList) this.c, (ioc) this.d, tLObject, tL_error);
                return;
        }
    }

    public qp8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
