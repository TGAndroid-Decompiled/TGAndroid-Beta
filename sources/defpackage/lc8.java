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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_account_getPassword;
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
import org.telegram.ui.p;
public final class lc8 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public lc8(tw7 tw7Var, Object obj, String str, byte b) {
        this.a = b;
        this.b = tw7Var;
        this.d = obj;
        this.c = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        fc7 fc7Var = null;
        r1 = null;
        r1 = null;
        xl1 xl1Var = null;
        fc7Var = null;
        boolean z = true;
        switch (this.a) {
            case 0:
                p pVar = (p) this.b;
                pVar.getClass();
                bm.g3(new ht7((Object) pVar, tL_error, (Object) tLObject, (Object) ((String) this.c), (TLObject) ((TLMethod_account_getPassword) this.d), (byte) 4));
                return;
            case 1:
                bm.g3(new h67((qg8) this.b, tLObject, (TL_stories.StoryItem) this.c, (cqc) this.d, (byte) 18));
                return;
            case 2:
                bm.g3(new h67((pl8) this.b, tLObject, (znc) this.c, (TLRPC.Photo) this.d, (byte) 22));
                return;
            case 3:
                bm.g3(new ht7((Object) ((ay8) this.b), tLObject, (Object) ((TLRPC.UserFull) this.c), (Object) ((TL_account.TL_birthday) this.d), tL_error, (byte) 10));
                return;
            case 4:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.getClass();
                bm.g3(new h67(privacySettingsActivity, (de) this.c, tLObject, (TLMethod_account_setAccountTTL) this.d, (byte) 26));
                return;
            case 5:
                l19 l19Var = (l19) this.d;
                RectF rectF = ProfileActivity.g7;
                bm.g3(new ht7((Object) ((ProfileActivity) this.b), tLObject, (Object) ((TLRPC.TL_username) this.c), (Object) l19Var, tL_error, (byte) 13));
                return;
            case 6:
                TLRPC.User user = (TLRPC.User) this.d;
                RectF rectF2 = ProfileActivity.g7;
                bm.g3(new ht7((Object) ((ProfileActivity) this.b), tLObject, (Object) ((String) this.c), (Object) user, tL_error, (byte) 12));
                return;
            case 7:
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.d;
                RectF rectF3 = ProfileActivity.g7;
                bm.g3(new ht7((Object) ((ProfileActivity) this.b), tLObject, (Object) ((TLRPC.UserFull) this.c), (Object) tL_birthday, tL_error, (byte) 14));
                return;
            case 8:
                bm.g3(new zz8((t19) this.b, tLObject, (znc) this.c, (TLRPC.Photo) this.d, (byte) 2));
                return;
            case 9:
                bm.g3(new ht7((Object) ((bc9) this.b), tLObject, (Object) ((ArrayList) this.c), (Object) ((TLMethod_messages_sendQuickReplyMessages) this.d), tL_error, (byte) 17));
                return;
            case 10:
                bm.g3(new zz8((byte) 10, (HashMap) this.b, (e15) this.c, (i15) this.d, tLObject));
                return;
            case 11:
                bm.g3(new ht7((Object) ((yca) this.b), tL_error, (Object) tLObject, (Object) ((TwoStepVerificationActivity) this.c), (TLObject) ((TLRPC.User) this.d), (byte) 21));
                return;
            case 12:
                bm.g3(new ht7((xfa) this.b, tLObject, (TLRPC.TL_inputStorePaymentGiftPremium) this.c, tL_error, (TLMethod_payments_canPurchaseStore) this.d, (byte) 23));
                return;
            case 13:
                bm.g3(new zz8((pia) this.b, tLObject, (bia) this.d, (String) this.c, (byte) 16));
                return;
            case 14:
                pia piaVar = (pia) this.b;
                e eVar = (e) this.c;
                TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) this.d;
                if (tL_error == null) {
                    piaVar.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    bm.g3(new wha(piaVar, tL_error, eVar, tLMethod_messages_editMessage, (byte) 1));
                    return;
                }
            case 15:
                bm.g3(new tga((pia) this.b, (String) this.c, (List) this.d, (byte) 1));
                return;
            case 16:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                sessionsActivity.getClass();
                bm.g3(new zz8(sessionsActivity, (de) this.c, tL_error, (TLRPC.TL_authorization) this.d, (byte) 20));
                return;
            case 17:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                sessionsActivity2.getClass();
                bm.g3(new zz8(sessionsActivity2, (de) this.c, tL_error, (TLRPC.TL_webAuthorization) this.d, (byte) 19));
                return;
            case 18:
                bm.g3(new zz8((byte) 23, (boolean[]) this.b, (dv0) this.c, (TLRPC.UserFull) this.d, tLObject));
                return;
            case 19:
                Utilities.d.b(new ht7((byte) 27, (uwa) this.b, tLObject, (HashSet) this.c, (dra) this.d, tL_error));
                return;
            case 20:
                o6b o6bVar = (o6b) this.b;
                r11 r11Var = (r11) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (tLObject instanceof TLRPC.Updates) {
                    pk7.u1(o6bVar.a).b4((TLRPC.Updates) tLObject, false);
                    bm.g3(new dra(o6bVar, r11Var, tL_starGiftUnique, (byte) 11));
                    return;
                } else if (tL_error != null) {
                    if (tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                        bm.g3(new kx6(o6bVar, r11Var, Long.parseLong(tL_error.text.substring(26)), (byte) 26));
                        return;
                    } else {
                        bm.g3(new dra(o6bVar, r11Var, tL_error, (byte) 12));
                        return;
                    }
                } else {
                    return;
                }
            case 21:
                o6b o6bVar2 = (o6b) this.b;
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) this.c;
                de deVar = (de) this.d;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    pk7.u1(o6bVar2.a).m4(messages_messages.users, false);
                    pk7.u1(o6bVar2.a).f4(messages_messages.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i);
                            if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.id == tL_messageActionStarGift.upgrade_msg_id) {
                                fc7Var = new fc7(o6bVar2.a, message, false, false);
                                fc7Var.X5();
                            } else {
                                i++;
                            }
                        }
                    }
                }
                if (fc7Var != null) {
                    bm.g3(new dra(o6bVar2, deVar, fc7Var, (byte) 16));
                    return;
                } else {
                    bm.g3(new fd(deVar, (byte) 7));
                    return;
                }
            case 22:
                bm.g3(new zz8((o6b) this.b, tLObject, (TL_wallet.nftItem) this.d, (String) this.c, (byte) 28));
                return;
            case 23:
                bm.g3(new y7b((a9b) this.b, tL_error, (vpc) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d));
                return;
            case 24:
                bm.g3(new ht7((Object) ((a9b) this.b), tL_error, (Object) ((f05) this.c), (Object) tLObject, (TLObject) ((TLRPC.TL_inputInvoiceStars) this.d), (byte) 29));
                return;
            case 25:
                bm.g3(new ht7((Object) ((a9b) this.b), tL_error, (Object) ((xg2) this.c), (Object) tLObject, (TLObject) ((TLRPC.TL_inputInvoiceStars) this.d), (byte) 28));
                return;
            case 26:
                adb adbVar = (adb) this.b;
                String str = (String) this.c;
                odb odbVar = (odb) this.d;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        JSONObject jSONObject = new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data);
                        bdb bdbVar = adbVar.r;
                        byte b = bdbVar.i;
                        if (bdbVar != adbVar.x.x) {
                            z = false;
                        }
                        xl1Var = pdb.f0(jSONObject, b, z);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(adbVar.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                bm.g3(new x3b(adbVar, xl1Var, str, odbVar, (byte) 4));
                return;
            case 27:
                bm.g3(new y7b((ngb) this.b, (String) this.c, tL_error, tLObject, (TextView) this.d));
                return;
            case 28:
                bm.g3(new y7b((vlb) this.b, (de) this.c, tLObject, (TLMethod_phone_getGroupCallStreamRtmpUrl) this.d, tL_error, (byte) 7));
                return;
            default:
                bm.g3(new y7b((irb) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 8));
                return;
        }
    }

    public lc8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
