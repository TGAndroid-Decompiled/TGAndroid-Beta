package defpackage;

import android.graphics.RectF;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
public final class ui8 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ui8(a38 a38Var, Object obj, String str, byte b) {
        this.a = b;
        this.b = a38Var;
        this.d = obj;
        this.c = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        vh7 vh7Var = null;
        r1 = null;
        r1 = null;
        on1 on1Var = null;
        vh7Var = null;
        boolean z = true;
        switch (this.a) {
            case 0:
                p pVar = (p) this.b;
                pVar.getClass();
                an.h3(new qs7(pVar, tL_error, tLObject, (String) this.c, (psc) this.d, (byte) 5));
                return;
            case 1:
                an.h3(new qb7((an8) this.b, tLObject, (TL_stories.StoryItem) this.c, (qhe) this.d, (byte) 19));
                return;
            case 2:
                an.h3(new qb7((yr8) this.b, tLObject, (mfe) this.c, (TLRPC.Photo) this.d, (byte) 23));
                return;
            case 3:
                an.h3(new qs7((m49) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 11));
                return;
            case 4:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.getClass();
                an.h3(new qb7(privacySettingsActivity, (df) this.c, tLObject, (fuc) this.d, (byte) 27));
                return;
            case 5:
                z79 z79Var = (z79) this.d;
                RectF rectF = ProfileActivity.o7;
                an.h3(new qs7((ProfileActivity) this.b, tLObject, (cgc) this.c, z79Var, tL_error, (byte) 14));
                return;
            case 6:
                TLRPC.User user = (TLRPC.User) this.d;
                RectF rectF2 = ProfileActivity.o7;
                an.h3(new qs7((ProfileActivity) this.b, tLObject, (String) this.c, user, tL_error, (byte) 13));
                return;
            case 7:
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.d;
                RectF rectF3 = ProfileActivity.o7;
                an.h3(new qs7((ProfileActivity) this.b, tLObject, (TLRPC.UserFull) this.c, tL_birthday, tL_error, (byte) 15));
                return;
            case 8:
                an.h3(new l69((i89) this.b, tLObject, (mfe) this.c, (TLRPC.Photo) this.d, (byte) 3));
                return;
            case 9:
                an.h3(new qs7((pi9) this.b, tLObject, (ArrayList) this.c, (cbd) this.d, tL_error, (byte) 18));
                return;
            case 10:
                an.h3(new qs7((gka) this.b, tL_error, tLObject, (TwoStepVerificationActivity) this.c, (TLRPC.User) this.d, (byte) 21));
                return;
            case 11:
                an.h3(new qs7((fna) this.b, tLObject, (TLRPC.TL_inputStorePaymentGiftPremium) this.c, tL_error, (tcd) this.d, (byte) 23));
                return;
            case 12:
                an.h3(new l69((a38) ((wpa) this.b), tLObject, (Object) ((ipa) this.d), (String) this.c, (byte) 16));
                return;
            case 13:
                wpa wpaVar = (wpa) this.b;
                e eVar = (e) this.c;
                a5d a5dVar = (a5d) this.d;
                if (tL_error == null) {
                    wpaVar.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    an.h3(new dpa(wpaVar, tL_error, eVar, a5dVar, (byte) 1));
                    return;
                }
            case 14:
                an.h3(new boa((wpa) this.b, (String) this.c, (List) this.d, (byte) 1));
                return;
            case 15:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                sessionsActivity.getClass();
                an.h3(new l69(sessionsActivity, (df) this.c, tL_error, (TLRPC.TL_authorization) this.d, (byte) 20));
                return;
            case 16:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                sessionsActivity2.getClass();
                an.h3(new l69(sessionsActivity2, (df) this.c, tL_error, (TLRPC.TL_webAuthorization) this.d, (byte) 19));
                return;
            case 17:
                an.h3(new l69(tLObject, (boolean[]) this.b, (pw0) this.c, (TLRPC.UserFull) this.d, (byte) 23));
                return;
            case 18:
                Utilities.d.b(new qs7((e4b) this.b, tLObject, tL_error, (HashSet) this.c, (kta) this.d, (byte) 27));
                return;
            case 19:
                geb gebVar = (geb) this.b;
                f31 f31Var = (f31) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (tLObject instanceof TLRPC.Updates) {
                    kq7.w1(gebVar.a).f4((TLRPC.Updates) tLObject, false);
                    an.h3(new kta(gebVar, f31Var, tL_starGiftUnique, (byte) 13));
                    return;
                } else if (tL_error != null) {
                    if (tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                        an.h3(new nya(gebVar, f31Var, Long.parseLong(tL_error.text.substring(26)), (byte) 1));
                        return;
                    } else {
                        an.h3(new kta(gebVar, f31Var, tL_error, (byte) 14));
                        return;
                    }
                } else {
                    return;
                }
            case 20:
                geb gebVar2 = (geb) this.b;
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) this.c;
                df dfVar = (df) this.d;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    kq7.w1(gebVar2.a).q4(messages_messages.users, false);
                    kq7.w1(gebVar2.a).j4(messages_messages.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i);
                            if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.id == tL_messageActionStarGift.upgrade_msg_id) {
                                vh7Var = new vh7(gebVar2.a, message, false, false);
                                vh7Var.Z5();
                            } else {
                                i++;
                            }
                        }
                    }
                }
                if (vh7Var != null) {
                    an.h3(new kta(gebVar2, dfVar, vh7Var, (byte) 18));
                    return;
                } else {
                    an.h3(new ge(dfVar, (byte) 7));
                    return;
                }
            case 21:
                an.h3(new l69((a38) ((geb) this.b), tLObject, (Object) ((TL_wallet.nftItem) this.d), (String) this.c, (byte) 28));
                return;
            case 22:
                an.h3(new pfb((sgb) this.b, tL_error, (jhe) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d));
                return;
            case 23:
                an.h3(new qs7((sgb) this.b, tL_error, (b55) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 29));
                return;
            case 24:
                an.h3(new qs7((sgb) this.b, tL_error, (vi2) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 28));
                return;
            case 25:
                qkb qkbVar = (qkb) this.b;
                String str = (String) this.c;
                jz jzVar = (jz) this.d;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        JSONObject jSONObject = new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data);
                        rkb rkbVar = qkbVar.r;
                        byte b = rkbVar.i;
                        if (rkbVar != qkbVar.x.x) {
                            z = false;
                        }
                        on1Var = elb.n0(jSONObject, b, z);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(qkbVar.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                an.h3(new nbb(qkbVar, on1Var, str, jzVar, (byte) 4));
                return;
            case 26:
                an.h3(new pfb((bob) this.b, (String) this.c, tL_error, tLObject, (TextView) this.d));
                return;
            case 27:
                an.h3(new pfb((ktb) this.b, (df) this.c, tLObject, (fgd) this.d, tL_error, (byte) 7));
                return;
            case 28:
                an.h3(new pfb((xyb) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 8));
                return;
            default:
                an.h3(new nbb(tLObject, (mrd) this.b, (nrd) this.c, (TLRPC.TL_theme) this.d));
                return;
        }
    }

    public ui8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
