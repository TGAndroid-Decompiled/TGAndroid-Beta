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
public final class rp7 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public rp7(Object obj, Object obj2, byte b) {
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
                pl.e3(new vh7((up7) obj2, tLObject, (v65) obj, (byte) 9));
                return;
            case 1:
                xq7 xq7Var = (xq7) obj2;
                xq7Var.getClass();
                pl.e3(new vh7(xq7Var, tLObject, (TL_feed.TL_feed_setInterestCategories) obj, (byte) 10));
                return;
            case 2:
                ((h58) obj2).a(tL_error, (TLRPC.TL_secureValue) tLObject, (TLRPC.TL_secureValue) obj);
                return;
            case 3:
                pl.e3(new vh7((x58) obj2, tL_error, (TL_account.verifyPhone) obj, (byte) 25));
                return;
            case 4:
                p pVar = (p) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo) {
                    pl.e3(new d78(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, (byte) 1));
                    return;
                } else {
                    pl.e3(new c78(pVar, tL_error, tLObject2, (byte) 1));
                    return;
                }
            case 5:
                p pVar2 = (p) obj2;
                TLRPC.TL_payments_sendPaymentForm tL_payments_sendPaymentForm = (TLRPC.TL_payments_sendPaymentForm) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_payments_paymentResult) {
                        qic qicVar = pVar2.d1;
                        if (qicVar != null) {
                            qicVar.a((TLRPC.TL_payments_paymentResult) tLObject);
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
                        pl.e3(new d78(pVar2, messageArr, (byte) 2));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_payments_paymentVerificationNeeded) {
                        pl.e3(new d78(pVar2, (TLRPC.TL_payments_paymentVerificationNeeded) tLObject, (byte) 3));
                        return;
                    } else {
                        return;
                    }
                }
                z22 z22Var = pVar2.f1;
                if (z22Var == null || !((Boolean) z22Var.a(tL_error)).booleanValue()) {
                    pl.e3(new vh7(pVar2, tL_error, tL_payments_sendPaymentForm, (byte) 28));
                    return;
                }
                return;
            case 6:
                pl.e3(new m27((p) obj2, tLObject, tL_error, (TL_account.getTmpPassword) obj, (byte) 17));
                return;
            case 7:
                ib8 ib8Var = (ib8) obj2;
                sfb sfbVar = (sfb) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    ah7.s1(ib8Var.x.w2).Z3((TLRPC.Updates) tLObject, false);
                }
                pl.e3(new ab8(sfbVar, (byte) 0));
                return;
            case 8:
                pl.e3(new bb8((bo8) obj2, (ao8) obj, tLObject, (byte) 9));
                return;
            case 9:
                oo8 oo8Var = (oo8) obj2;
                oo8Var.getClass();
                pl.e3(new m27(oo8Var, tL_error, tLObject, (TL_stars.updatePaidMessagesPrice) obj, (byte) 24));
                return;
            case 10:
                pl.e3(new m27((PrivacyControlActivity) obj2, tL_error, tLObject, (boolean[]) obj, (byte) 26));
                return;
            case 11:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                pl.e3(new ns8(privacySettingsActivity, (uqb) obj, (byte) 2));
                return;
            case 12:
                RectF rectF = ProfileActivity.a7;
                pl.e3(new uu8((ProfileActivity) obj2, tLObject, (TLRPC.TL_username) obj, tL_error, (byte) 0));
                return;
            case 13:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                RectF rectF2 = ProfileActivity.a7;
                profileActivity.getClass();
                pl.e3(new uu8((Object) profileActivity, (Object) tLObject, tL_error, (Object) ((int[]) obj), (byte) 1));
                return;
            case 14:
                ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                RectF rectF3 = ProfileActivity.a7;
                profileActivity2.getClass();
                pl.e3(new m27(profileActivity2, tL_error, tLObject, (String) obj, (byte) 28));
                return;
            case 15:
                pl.e3(new uu8((yw8) obj2, tLObject, (TLRPC.TL_username) obj, tL_error, (byte) 4));
                return;
            case 16:
                pl.e3(new bb8((sla) obj2, tL_error, (e) obj, (byte) 15));
                return;
            case 17:
                pl.e3(new bb8((pi9) obj2, tLObject, (String) obj, (byte) 24));
                return;
            case 18:
                pl.e3(new is9((ow9) obj2, tLObject, (String) obj, (byte) 4));
                return;
            case 19:
                pl.e3(new is9((ow9) obj2, tLObject, (TLRPC.ChatFull) obj, (byte) 5));
                return;
            case 20:
                pl.e3(new uu8((xy9) obj2, tLObject, (ArrayList) obj, tL_error, (byte) 13));
                return;
            case 21:
                dda ddaVar = (dda) obj2;
                ar1 ar1Var = (ar1) obj;
                if (tLObject != null) {
                    ddaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    if (ar1Var != null) {
                        pl.e3(ar1Var);
                        return;
                    }
                    return;
                }
                ddaVar.getClass();
                return;
            case 22:
                pl.e3(new is9((Object) ((gga) obj2), tL_error, (TLObject) ((TLRPC.TL_authorization) obj), (byte) 16));
                return;
            case 23:
                pl.e3(new is9((Object) ((hga) obj2), tL_error, (TLObject) ((TLRPC.TL_authorization) obj), (byte) 17));
                return;
            case 24:
                pl.e3(new uu8((Object) ((jga) obj2), (Object) tLObject, tL_error, (Object) ((eb1) obj), (byte) 22));
                return;
            case 25:
                pl.e3(new kca((gha) obj2, (TLRPC.TL_attachMenuBot) obj, (byte) 6));
                return;
            case 26:
                gha ghaVar = (gha) obj2;
                ghaVar.getClass();
                pl.e3(new uu8(ghaVar, tL_error, tLObject, (String) obj));
                return;
            case 27:
                pl.e3(new kca((zja) obj2, tLObject, (Context) obj));
                return;
            case 28:
                q0b q0bVar = (q0b) obj2;
                qd qdVar = (qd) obj;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    ah7.s1(q0bVar.a).k4(tL_payments_uniqueStarGift.users, false);
                    ah7.s1(q0bVar.a).d4(tL_payments_uniqueStarGift.chats, false);
                    if (tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        pl.e3(new kca(q0bVar, tL_payments_uniqueStarGift, (byte) 26));
                        return;
                    }
                }
                pl.e3(new kca(qdVar, tL_error, (byte) 27));
                return;
            default:
                pl.e3(new uu8((q0b) obj2, tLObject, (is9) obj, tL_error, (byte) 28));
                return;
        }
    }
}
