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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_account_setAccountTTL;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.tlgen.TLMethod_messages_sendQuickReplyMessages;
import org.telegram.tlgen.TLMethod_payments_canPurchaseStore;
import org.telegram.tlgen.TLMethod_phone_getGroupCallStreamRtmpUrl;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class q39 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public q39(boolean[] zArr, tw0 tw0Var, TLRPC.UserFull userFull) {
        this.a = (byte) 15;
        this.b = zArr;
        this.d = tw0Var;
        this.c = userFull;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        qh7 qh7Var = null;
        r1 = null;
        r1 = null;
        sn1 sn1Var = null;
        qh7Var = null;
        boolean z = true;
        switch (this.a) {
            case 0:
                cn.g3(new fz7((Object) ((r39) this.b), tLObject, (Object) ((TLRPC.UserFull) this.c), (Object) ((TL_account.TL_birthday) this.d), tL_error, (byte) 10));
                return;
            case 1:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.getClass();
                cn.g3(new jb7(privacySettingsActivity, (ef) this.c, tLObject, (TLMethod_account_setAccountTTL) this.d, (byte) 27));
                return;
            case 2:
                f79 f79Var = (f79) this.d;
                RectF rectF = ProfileActivity.o7;
                cn.g3(new fz7((Object) ((ProfileActivity) this.b), tLObject, (Object) ((TLRPC.TL_username) this.c), (Object) f79Var, tL_error, (byte) 13));
                return;
            case 3:
                TLRPC.User user = (TLRPC.User) this.d;
                RectF rectF2 = ProfileActivity.o7;
                cn.g3(new fz7((Object) ((ProfileActivity) this.b), tLObject, (Object) ((String) this.c), (Object) user, tL_error, (byte) 12));
                return;
            case 4:
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.d;
                RectF rectF3 = ProfileActivity.o7;
                cn.g3(new fz7((Object) ((ProfileActivity) this.b), tLObject, (Object) ((TLRPC.UserFull) this.c), (Object) tL_birthday, tL_error, (byte) 14));
                return;
            case 5:
                cn.g3(new r59((n79) this.b, tLObject, (yuc) this.c, (TLRPC.Photo) this.d, (byte) 3));
                return;
            case 6:
                cn.g3(new fz7((Object) ((vh9) this.b), tLObject, (Object) ((ArrayList) this.c), (Object) ((TLMethod_messages_sendQuickReplyMessages) this.d), tL_error, (byte) 17));
                return;
            case 7:
                cn.g3(new r59(tLObject, (HashMap) this.b, (c65) this.c, (g65) this.d, (byte) 11));
                return;
            case 8:
                cn.g3(new fz7((Object) ((mja) this.b), tL_error, (Object) tLObject, (Object) ((TwoStepVerificationActivity) this.c), (TLObject) ((TLRPC.User) this.d), (byte) 21));
                return;
            case 9:
                cn.g3(new fz7((nma) this.b, tLObject, (TLRPC.TL_inputStorePaymentGiftPremium) this.c, tL_error, (TLMethod_payments_canPurchaseStore) this.d, (byte) 23));
                return;
            case 10:
                cn.g3(new r59((r28) ((epa) this.b), tLObject, (Object) ((qoa) this.c), (String) this.d, (byte) 17));
                return;
            case 11:
                epa epaVar = (epa) this.b;
                e eVar = (e) this.c;
                TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) this.d;
                if (tL_error == null) {
                    epaVar.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    cn.g3(new loa(epaVar, tL_error, eVar, tLMethod_messages_editMessage, (byte) 1));
                    return;
                }
            case 12:
                cn.g3(new jna((epa) this.b, (String) this.c, (List) this.d, (byte) 1));
                return;
            case 13:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                sessionsActivity.getClass();
                cn.g3(new r59(sessionsActivity, (ef) this.c, tL_error, (TLRPC.TL_authorization) this.d, (byte) 21));
                return;
            case 14:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                sessionsActivity2.getClass();
                cn.g3(new r59(sessionsActivity2, (ef) this.c, tL_error, (TLRPC.TL_webAuthorization) this.d, (byte) 20));
                return;
            case 15:
                cn.g3(new r59(tLObject, (boolean[]) this.b, (tw0) this.d, (TLRPC.UserFull) this.c, (byte) 24));
                return;
            case 16:
                Utilities.d.b(new fz7((byte) 27, (m3b) this.b, tLObject, (HashSet) this.c, (pxa) this.d, tL_error));
                return;
            case 17:
                ndb ndbVar = (ndb) this.b;
                j31 j31Var = (j31) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (tLObject instanceof TLRPC.Updates) {
                    cq7.w1(ndbVar.a).e4((TLRPC.Updates) tLObject, false);
                    cn.g3(new pxa(ndbVar, j31Var, tL_starGiftUnique, (byte) 12));
                    return;
                } else if (tL_error != null) {
                    if (tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                        cn.g3(new wxa(ndbVar, j31Var, Long.parseLong(tL_error.text.substring(26)), (byte) 1));
                        return;
                    } else {
                        cn.g3(new pxa(ndbVar, j31Var, tL_error, (byte) 13));
                        return;
                    }
                } else {
                    return;
                }
            case 18:
                ndb ndbVar2 = (ndb) this.b;
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) this.c;
                ef efVar = (ef) this.d;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    cq7.w1(ndbVar2.a).p4(messages_messages.users, false);
                    cq7.w1(ndbVar2.a).i4(messages_messages.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i);
                            if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.id == tL_messageActionStarGift.upgrade_msg_id) {
                                qh7Var = new qh7(ndbVar2.a, message, false, false);
                                qh7Var.Z5();
                            } else {
                                i++;
                            }
                        }
                    }
                }
                if (qh7Var != null) {
                    cn.g3(new pxa(ndbVar2, efVar, qh7Var, (byte) 17));
                    return;
                } else {
                    cn.g3(new ge(efVar, (byte) 7));
                    return;
                }
            case 19:
                cn.g3(new r59((r28) ((ndb) this.b), tLObject, (Object) ((TL_wallet.nftItem) this.c), (String) this.d, (byte) 29));
                return;
            case 20:
                cn.g3(new web((zfb) this.b, tL_error, (vwc) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d));
                return;
            case 21:
                cn.g3(new fz7((Object) ((zfb) this.b), tL_error, (Object) ((e55) this.c), (Object) tLObject, (TLObject) ((TLRPC.TL_inputInvoiceStars) this.d), (byte) 29));
                return;
            case 22:
                cn.g3(new fz7((Object) ((zfb) this.b), tL_error, (Object) ((cj2) this.c), (Object) tLObject, (TLObject) ((TLRPC.TL_inputInvoiceStars) this.d), (byte) 28));
                return;
            case 23:
                yjb yjbVar = (yjb) this.b;
                String str = (String) this.c;
                lz lzVar = (lz) this.d;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        JSONObject jSONObject = new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data);
                        zjb zjbVar = yjbVar.r;
                        byte b = zjbVar.i;
                        if (zjbVar != yjbVar.x.x) {
                            z = false;
                        }
                        sn1Var = mkb.m0(jSONObject, b, z);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(yjbVar.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                cn.g3(new bab(yjbVar, sn1Var, str, lzVar, (byte) 5));
                return;
            case 24:
                cn.g3(new web((jnb) this.b, (String) this.c, tL_error, tLObject, (TextView) this.d));
                return;
            case 25:
                cn.g3(new web((ssb) this.b, (ef) this.c, tLObject, (TLMethod_phone_getGroupCallStreamRtmpUrl) this.d, tL_error, (byte) 7));
                return;
            case 26:
                cn.g3(new web((xxb) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 8));
                return;
            case 27:
                cn.g3(new bab(tLObject, (b7c) this.b, (c7c) this.c, (TLRPC.TL_theme) this.d, (byte) 15));
                return;
            case 28:
                cn.g3(new bab((ihc) this.b, tLObject, (String) this.c, (ef) this.d, (byte) 17));
                return;
            default:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                byte[] bArr = (byte[]) this.c;
                byte[] bArr2 = (byte[]) this.d;
                if (tL_error == null) {
                    Utilities.e.b(new bab(twoStepVerificationActivity, bArr, tLObject, bArr2, (byte) 21));
                    return;
                } else {
                    cn.g3(new wbc(twoStepVerificationActivity, tL_error, (byte) 16));
                    return;
                }
        }
    }

    public q39(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
