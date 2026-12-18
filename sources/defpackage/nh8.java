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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
public final class nh8 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public nh8(r18 r18Var, Object obj, String str, byte b) {
        this.a = b;
        this.b = r18Var;
        this.d = obj;
        this.c = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ug7 ug7Var = null;
        r1 = null;
        r1 = null;
        wm1 wm1Var = null;
        ug7Var = null;
        boolean z = true;
        switch (this.a) {
            case 0:
                p pVar = (p) this.b;
                pVar.getClass();
                cm.f3(new uf8(pVar, tL_error, tLObject, (String) this.c, (TL_account.getPassword) this.d, (byte) 2));
                return;
            case 1:
                cm.f3(new j37((sl8) this.b, tLObject, (TL_stories.StoryItem) this.c, (yvc) this.d, (byte) 21));
                return;
            case 2:
                cm.f3(new j37((pq8) this.b, tLObject, (ztc) this.c, (TLRPC.Photo) this.d, (byte) 25));
                return;
            case 3:
                cm.f3(new uf8((Object) ((d39) this.b), tLObject, (Object) ((TLRPC.UserFull) this.c), (Object) ((TL_account.TL_birthday) this.d), tL_error, (byte) 8));
                return;
            case 4:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.getClass();
                cm.f3(new j37(privacySettingsActivity, (ee) this.c, tLObject, (TL_account.setAccountTTL) this.d, (byte) 29));
                return;
            case 5:
                s69 s69Var = (s69) this.d;
                RectF rectF = ProfileActivity.v7;
                cm.f3(new uf8((Object) ((ProfileActivity) this.b), tLObject, (Object) ((TLRPC.TL_username) this.c), (Object) s69Var, tL_error, (byte) 11));
                return;
            case 6:
                TLRPC.User user = (TLRPC.User) this.d;
                RectF rectF2 = ProfileActivity.v7;
                cm.f3(new uf8((Object) ((ProfileActivity) this.b), tLObject, (Object) ((String) this.c), (Object) user, tL_error, (byte) 10));
                return;
            case 7:
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.d;
                RectF rectF3 = ProfileActivity.v7;
                cm.f3(new uf8((Object) ((ProfileActivity) this.b), tLObject, (Object) ((TLRPC.UserFull) this.c), (Object) tL_birthday, tL_error, (byte) 12));
                return;
            case 8:
                cm.f3(new y49((z69) this.b, tLObject, (ztc) this.c, (TLRPC.Photo) this.d, (byte) 5, (byte) 0));
                return;
            case 9:
                cm.f3(new uf8((Object) ((bh9) this.b), tLObject, (Object) ((ArrayList) this.c), (Object) ((TLRPC.TL_messages_sendQuickReplyMessages) this.d), tL_error, (byte) 15));
                return;
            case 10:
                cm.f3(new y49((byte) 13, (HashMap) this.b, (y45) this.c, (c55) this.d, tLObject));
                return;
            case 11:
                cm.f3(new uf8((wia) this.b, tL_error, tLObject, (TwoStepVerificationActivity) this.c, (TLRPC.User) this.d, (byte) 19));
                return;
            case 12:
                cm.f3(new uf8((wla) this.b, tLObject, (TLRPC.TL_inputStorePaymentGiftPremium) this.c, tL_error, (TLRPC.TL_payments_canPurchaseStore) this.d));
                return;
            case 13:
                cm.f3(new y49((noa) this.b, tLObject, (zna) this.d, (String) this.c, (byte) 19, (byte) 0));
                return;
            case 14:
                noa noaVar = (noa) this.b;
                e eVar = (e) this.c;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.d;
                if (tL_error == null) {
                    noaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    cm.f3(new vna(noaVar, tL_error, eVar, tL_messages_editMessage, (byte) 1));
                    return;
                }
            case 15:
                cm.f3(new tma((noa) this.b, (String) this.c, (List) this.d, (byte) 1));
                return;
            case 16:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                sessionsActivity.getClass();
                cm.f3(new y49(sessionsActivity, (ee) this.c, tL_error, (TLRPC.TL_authorization) this.d, (byte) 23, (byte) 0));
                return;
            case 17:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                sessionsActivity2.getClass();
                cm.f3(new y49(sessionsActivity2, (ee) this.c, tL_error, (TLRPC.TL_webAuthorization) this.d, (byte) 22, (byte) 0));
                return;
            case 18:
                cm.f3(new y49((byte) 26, (boolean[]) this.b, (vv0) this.c, (TLRPC.UserFull) this.d, tLObject));
                return;
            case 19:
                Utilities.d.b(new uf8((byte) 25, (s2b) this.b, tLObject, (HashSet) this.c, (eza) this.d, tL_error));
                return;
            case 20:
                pcb pcbVar = (pcb) this.b;
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) this.c;
                ee eeVar = (ee) this.d;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    ep7.s1(pcbVar.a).k4(messages_messages.users, false);
                    ep7.s1(pcbVar.a).d4(messages_messages.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i);
                            if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.id == tL_messageActionStarGift.upgrade_msg_id) {
                                ug7Var = new ug7(pcbVar.a, message, false, false);
                                ug7Var.S5();
                            } else {
                                i++;
                            }
                        }
                    }
                }
                if (ug7Var != null) {
                    cm.f3(new eza(pcbVar, eeVar, ug7Var, (byte) 10));
                    return;
                } else {
                    cm.f3(new fd(eeVar, (byte) 7));
                    return;
                }
            case 21:
                pcb pcbVar2 = (pcb) this.b;
                k21 k21Var = (k21) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (tLObject instanceof TLRPC.Updates) {
                    ep7.s1(pcbVar2.a).Z3((TLRPC.Updates) tLObject, false);
                    cm.f3(new eza(pcbVar2, k21Var, tL_starGiftUnique, (byte) 5));
                    return;
                } else if (tL_error != null) {
                    if (tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                        cm.f3(new exa(pcbVar2, k21Var, Long.parseLong(tL_error.text.substring(26)), (byte) 1));
                        return;
                    } else {
                        cm.f3(new eza(pcbVar2, k21Var, tL_error, (byte) 6));
                        return;
                    }
                } else {
                    return;
                }
            case 22:
                cm.f3(new y49((pcb) this.b, tLObject, (TL_wallet.nftItem) this.d, (String) this.c, (byte) 29, (byte) 0));
                return;
            case 23:
                cm.f3(new keb((afb) this.b, tL_error, (rvc) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 0));
                return;
            case 24:
                cm.f3(new uf8((afb) this.b, tL_error, (c45) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 27));
                return;
            case 25:
                cm.f3(new uf8((afb) this.b, tL_error, (ai2) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 26));
                return;
            case 26:
                zib zibVar = (zib) this.b;
                String str = (String) this.c;
                ly lyVar = (ly) this.d;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        JSONObject jSONObject = new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data);
                        ajb ajbVar = zibVar.r;
                        byte b = ajbVar.i;
                        if (ajbVar != zibVar.x.x) {
                            z = false;
                        }
                        wm1Var = njb.m0(jSONObject, b, z);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(zibVar.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                cm.f3(new r9b(zibVar, wm1Var, str, lyVar, (byte) 4));
                return;
            case 27:
                cm.f3(new keb((Object) ((lmb) this.b), (Object) ((String) this.c), (TLObject) tL_error, tLObject, (KeyEvent.Callback) ((TextView) this.d), (byte) 3));
                return;
            case 28:
                cm.f3(new keb((prb) this.b, (ee) this.c, tLObject, (TL_phone.getGroupCallStreamRtmpUrl) this.d, tL_error));
                return;
            default:
                cm.f3(new keb((bxb) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error));
                return;
        }
    }

    public nh8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
