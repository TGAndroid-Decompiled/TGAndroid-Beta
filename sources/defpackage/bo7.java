package defpackage;

import android.content.Context;
import android.graphics.RectF;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;
public final class bo7 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public bo7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                hl.d3(new qf7((eo7) obj2, tLObject, (c55) obj, (byte) 9));
                return;
            case 1:
                ep7 ep7Var = (ep7) obj2;
                ep7Var.getClass();
                hl.d3(new qf7(ep7Var, tLObject, (TL_feed.TL_feed_setInterestCategories) obj, (byte) 10));
                return;
            case 2:
                ((n38) obj2).a(tL_error, (TLRPC.TL_secureValue) tLObject, (TLRPC.TL_secureValue) obj);
                return;
            case 3:
                hl.d3(new qf7((c48) obj2, tL_error, (TL_account.verifyPhone) obj, (byte) 25));
                return;
            case 4:
                p pVar = (p) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo) {
                    hl.d3(new i58(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, (byte) 1));
                    return;
                } else {
                    hl.d3(new h58(pVar, tL_error, tLObject2, (byte) 1));
                    return;
                }
            case 5:
                p pVar2 = (p) obj2;
                TLRPC.TL_payments_sendPaymentForm tL_payments_sendPaymentForm = (TLRPC.TL_payments_sendPaymentForm) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_payments_paymentResult) {
                        ngc ngcVar = pVar2.d1;
                        if (ngcVar != null) {
                            ngcVar.a((TLRPC.TL_payments_paymentResult) tLObject);
                            return;
                        }
                        TLRPC.Updates updates = ((TLRPC.TL_payments_paymentResult) tLObject).updates;
                        TLRPC.Message[] messageArr = new TLRPC.Message[1];
                        int size = updates.updates.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                TLRPC.Update update = updates.updates.get(i);
                                if (update instanceof TL_update.TL_updateNewMessage) {
                                    messageArr[0] = ((TL_update.TL_updateNewMessage) update).message;
                                } else if (update instanceof TL_update.TL_updateNewChannelMessage) {
                                    messageArr[0] = ((TL_update.TL_updateNewChannelMessage) update).message;
                                } else {
                                    i++;
                                }
                            }
                        }
                        pVar2.getMessagesController().Y3(updates, false);
                        hl.d3(new i58(pVar2, messageArr, (byte) 2));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_payments_paymentVerificationNeeded) {
                        hl.d3(new i58(pVar2, (TLRPC.TL_payments_paymentVerificationNeeded) tLObject, (byte) 3));
                        return;
                    } else {
                        return;
                    }
                }
                u12 u12Var = pVar2.f1;
                if (u12Var == null || !((Boolean) u12Var.a(tL_error)).booleanValue()) {
                    hl.d3(new qf7(pVar2, tL_error, tL_payments_sendPaymentForm, (byte) 28));
                    return;
                }
                return;
            case 6:
                hl.d3(new t07((p) obj2, tLObject, tL_error, (TL_account.getTmpPassword) obj, (byte) 17));
                return;
            case 7:
                o98 o98Var = (o98) obj2;
                udb udbVar = (udb) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    ef7.s1(o98Var.x.s2).Y3((TLRPC.Updates) tLObject, false);
                }
                hl.d3(new g98(udbVar, (byte) 0));
                return;
            case 8:
                hl.d3(new h98((gm8) obj2, (fm8) obj, tLObject, (byte) 9));
                return;
            case 9:
                tm8 tm8Var = (tm8) obj2;
                tm8Var.getClass();
                hl.d3(new t07(tm8Var, tL_error, tLObject, (TL_stars.updatePaidMessagesPrice) obj, (byte) 24));
                return;
            case 10:
                hl.d3(new t07((PrivacyControlActivity) obj2, tL_error, tLObject, (boolean[]) obj, (byte) 26));
                return;
            case 11:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                hl.d3(new er8(privacySettingsActivity, (tob) obj, (byte) 1));
                return;
            case 12:
                RectF rectF = ProfileActivity.Z6;
                hl.d3(new t07((ProfileActivity) obj2, tLObject, (TLRPC.TL_username) obj, tL_error, (byte) 29));
                return;
            case 13:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                RectF rectF2 = ProfileActivity.Z6;
                profileActivity.getClass();
                hl.d3(new at8(profileActivity, tLObject, tL_error, (int[]) obj, (byte) 0));
                return;
            case 14:
                ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                RectF rectF3 = ProfileActivity.Z6;
                profileActivity2.getClass();
                hl.d3(new at8((e) profileActivity2, tL_error, tLObject, (String) obj, (byte) 2));
                return;
            case 15:
                hl.d3(new at8((Object) ((dv8) obj2), tLObject, (Object) ((TLRPC.TL_username) obj), tL_error, (byte) 4));
                return;
            case 16:
                hl.d3(new h98((wja) obj2, tL_error, (e) obj, (byte) 15));
                return;
            case 17:
                hl.d3(new h98((vg9) obj2, tLObject, (String) obj, (byte) 24));
                return;
            case 18:
                hl.d3(new oq9((vu9) obj2, tLObject, (String) obj, (byte) 4));
                return;
            case 19:
                hl.d3(new oq9((vu9) obj2, tLObject, (TLRPC.ChatFull) obj, (byte) 5));
                return;
            case 20:
                hl.d3(new at8((Object) ((ex9) obj2), tLObject, (Object) ((ArrayList) obj), tL_error, (byte) 13));
                return;
            case 21:
                kba kbaVar = (kba) obj2;
                aq1 aq1Var = (aq1) obj;
                if (tLObject != null) {
                    kbaVar.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    if (aq1Var != null) {
                        hl.d3(aq1Var);
                        return;
                    }
                    return;
                }
                kbaVar.getClass();
                return;
            case 22:
                hl.d3(new oq9((Object) ((mea) obj2), tL_error, (TLObject) ((TLRPC.TL_authorization) obj), (byte) 16));
                return;
            case 23:
                hl.d3(new oq9((Object) ((nea) obj2), tL_error, (TLObject) ((TLRPC.TL_authorization) obj), (byte) 17));
                return;
            case 24:
                hl.d3(new at8((pea) obj2, tLObject, tL_error, (fa1) obj, (byte) 22));
                return;
            case 25:
                hl.d3(new yaa((mfa) obj2, (TLRPC.TL_attachMenuBot) obj, (byte) 5));
                return;
            case 26:
                mfa mfaVar = (mfa) obj2;
                mfaVar.getClass();
                hl.d3(new at8((e) mfaVar, tL_error, tLObject, (String) obj, (byte) 23));
                return;
            case 27:
                hl.d3(new yaa((dia) obj2, tLObject, (Context) obj));
                return;
            case 28:
                sya syaVar = (sya) obj2;
                id idVar = (id) obj;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    ef7.s1(syaVar.a).j4(tL_payments_uniqueStarGift.users, false);
                    ef7.s1(syaVar.a).c4(tL_payments_uniqueStarGift.chats, false);
                    if (tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        hl.d3(new yaa(syaVar, tL_payments_uniqueStarGift, (byte) 25));
                        return;
                    }
                }
                hl.d3(new yaa(idVar, tL_error, (byte) 26));
                return;
            default:
                hl.d3(new at8((Object) ((sya) obj2), tLObject, (Object) ((oq9) obj), tL_error, (byte) 28));
                return;
        }
    }
}
