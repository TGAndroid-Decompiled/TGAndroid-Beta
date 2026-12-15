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
public final class fs7 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public fs7(Object obj, Object obj2, byte b) {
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
                bm.f3(new ij7((hs7) obj2, tLObject, (o85) obj, (byte) 11));
                return;
            case 1:
                pt7 pt7Var = (pt7) obj2;
                pt7Var.getClass();
                bm.f3(new ij7(pt7Var, tLObject, (TL_feed.TL_feed_setInterestCategories) obj, (byte) 12));
                return;
            case 2:
                ((z88) obj2).a(tL_error, (TLRPC.TL_secureValue) tLObject, (TLRPC.TL_secureValue) obj);
                return;
            case 3:
                bm.f3(new ij7((q98) obj2, tL_error, (TL_account.verifyPhone) obj, (byte) 29));
                return;
            case 4:
                p pVar = (p) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo) {
                    bm.f3(new k28(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, (byte) 14));
                    return;
                } else {
                    bm.f3(new va8(pVar, tL_error, tLObject2, (byte) 1));
                    return;
                }
            case 5:
                p pVar2 = (p) obj2;
                TLRPC.TL_payments_sendPaymentForm tL_payments_sendPaymentForm = (TLRPC.TL_payments_sendPaymentForm) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_payments_paymentResult) {
                        cnc cncVar = pVar2.d1;
                        if (cncVar != null) {
                            cncVar.a((TLRPC.TL_payments_paymentResult) tLObject);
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
                        pVar2.getMessagesController().Z3(updates, false);
                        bm.f3(new k28(pVar2, messageArr, (byte) 15));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_payments_paymentVerificationNeeded) {
                        bm.f3(new k28(pVar2, (TLRPC.TL_payments_paymentVerificationNeeded) tLObject, (byte) 16));
                        return;
                    } else {
                        return;
                    }
                }
                d32 d32Var = pVar2.f1;
                if (d32Var == null || !((Boolean) d32Var.a(tL_error)).booleanValue()) {
                    bm.f3(new xa8(pVar2, tL_error, tL_payments_sendPaymentForm, (byte) 2));
                    return;
                }
                return;
            case 6:
                bm.f3(new a47((p) obj2, tLObject, tL_error, (TL_account.getTmpPassword) obj, (byte) 18));
                return;
            case 7:
                cf8 cf8Var = (cf8) obj2;
                dkb dkbVar = (dkb) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    oj7.s1(cf8Var.x.d2).Z3((TLRPC.Updates) tLObject, false);
                }
                bm.f3(new ve8(dkbVar, (byte) 0));
                return;
            case 8:
                bm.f3(new xa8((sr8) obj2, (rr8) obj, tLObject, (byte) 13));
                return;
            case 9:
                fs8 fs8Var = (fs8) obj2;
                fs8Var.getClass();
                bm.f3(new a47(fs8Var, tL_error, tLObject, (TL_stars.updatePaidMessagesPrice) obj, (byte) 25));
                return;
            case 10:
                bm.f3(new a47((PrivacyControlActivity) obj2, tL_error, tLObject, (boolean[]) obj, (byte) 27));
                return;
            case 11:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                bm.f3(new hl8(privacySettingsActivity, (evb) obj, (byte) 16));
                return;
            case 12:
                RectF rectF = ProfileActivity.s7;
                bm.f3(new iy8((ProfileActivity) obj2, tLObject, (TLRPC.TL_username) obj, tL_error, (byte) 0));
                return;
            case 13:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                RectF rectF2 = ProfileActivity.s7;
                profileActivity.getClass();
                bm.f3(new iy8((Object) profileActivity, (Object) tLObject, tL_error, (Object) ((int[]) obj), (byte) 2));
                return;
            case 14:
                ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                RectF rectF3 = ProfileActivity.s7;
                profileActivity2.getClass();
                bm.f3(new a47(profileActivity2, tL_error, tLObject, (String) obj, (byte) 29));
                return;
            case 15:
                bm.f3(new iy8((t09) obj2, tLObject, (TLRPC.TL_username) obj, tL_error, (byte) 5));
                return;
            case 16:
                bm.f3(new xa8((opa) obj2, tL_error, (e) obj, (byte) 19));
                return;
            case 17:
                bm.f3(new hq9((f0a) obj2, tLObject, (String) obj, (byte) 8));
                return;
            case 18:
                bm.f3(new hq9((f0a) obj2, tLObject, (TLRPC.ChatFull) obj, (byte) 9));
                return;
            case 19:
                bm.f3(new iy8((n2a) obj2, tLObject, (ArrayList) obj, tL_error, (byte) 14));
                return;
            case 20:
                tga tgaVar = (tga) obj2;
                gr1 gr1Var = (gr1) obj;
                if (tLObject != null) {
                    tgaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    if (gr1Var != null) {
                        bm.f3(gr1Var);
                        return;
                    }
                    return;
                }
                tgaVar.getClass();
                return;
            case 21:
                bm.f3(new hq9((cka) obj2, tL_error, (TLRPC.TL_authorization) obj, (byte) 20));
                return;
            case 22:
                bm.f3(new hq9((dka) obj2, tL_error, (TLRPC.TL_authorization) obj, (byte) 21));
                return;
            case 23:
                bm.f3(new iy8((Object) ((fka) obj2), (Object) tLObject, tL_error, (Object) ((rb1) obj), (byte) 23));
                return;
            case 24:
                cla claVar = (cla) obj2;
                claVar.getClass();
                bm.f3(new iy8(claVar, tL_error, tLObject, (String) obj));
                return;
            case 25:
                bm.f3(new wy9((cla) obj2, (TLRPC.TL_attachMenuBot) obj, (byte) 25));
                return;
            case 26:
                bm.f3(new wy9((wna) obj2, tLObject, (Context) obj));
                return;
            case 27:
                v4b v4bVar = (v4b) obj2;
                de deVar = (de) obj;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    oj7.s1(v4bVar.a).k4(tL_payments_uniqueStarGift.users, false);
                    oj7.s1(v4bVar.a).d4(tL_payments_uniqueStarGift.chats, false);
                    if (tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        bm.f3(new dra(v4bVar, tL_payments_uniqueStarGift, (byte) 18));
                        return;
                    }
                }
                bm.f3(new dra(deVar, tL_error, (byte) 19));
                return;
            case 28:
                bm.f3(new iy8((v4b) obj2, tLObject, (mza) obj, tL_error, (byte) 29));
                return;
            default:
                v4b v4bVar2 = (v4b) obj2;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates2 = (TLRPC.Updates) tLObject;
                    oj7.s1(v4bVar2.a).k4(updates2.users, false);
                    oj7.s1(v4bVar2.a).d4(updates2.chats, false);
                }
                bm.f3(new d2b(v4bVar2, tL_error, tLObject, inputSavedStarGift, (byte) 1));
                return;
        }
    }
}
