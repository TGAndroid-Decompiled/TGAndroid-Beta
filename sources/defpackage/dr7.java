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
public final class dr7 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public dr7(Object obj, Object obj2, byte b) {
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
                am.f3(new fi7((fr7) obj2, tLObject, (t75) obj, (byte) 11));
                return;
            case 1:
                ms7 ms7Var = (ms7) obj2;
                ms7Var.getClass();
                am.f3(new fi7(ms7Var, tLObject, (TL_feed.TL_feed_setInterestCategories) obj, (byte) 12));
                return;
            case 2:
                ((s78) obj2).a(tL_error, (TLRPC.TL_secureValue) tLObject, (TLRPC.TL_secureValue) obj);
                return;
            case 3:
                am.f3(new fi7((i88) obj2, tL_error, (TL_account.verifyPhone) obj, (byte) 27));
                return;
            case 4:
                p pVar = (p) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo) {
                    am.f3(new m38(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, (byte) 13));
                    return;
                } else {
                    am.f3(new n98(pVar, tL_error, tLObject2, (byte) 1));
                    return;
                }
            case 5:
                p pVar2 = (p) obj2;
                TLRPC.TL_payments_sendPaymentForm tL_payments_sendPaymentForm = (TLRPC.TL_payments_sendPaymentForm) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_payments_paymentResult) {
                        xkc xkcVar = pVar2.d1;
                        if (xkcVar != null) {
                            xkcVar.a((TLRPC.TL_payments_paymentResult) tLObject);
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
                        am.f3(new m38(pVar2, messageArr, (byte) 14));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_payments_paymentVerificationNeeded) {
                        am.f3(new m38(pVar2, (TLRPC.TL_payments_paymentVerificationNeeded) tLObject, (byte) 15));
                        return;
                    } else {
                        return;
                    }
                }
                d32 d32Var = pVar2.f1;
                if (d32Var == null || !((Boolean) d32Var.a(tL_error)).booleanValue()) {
                    am.f3(new p98(pVar2, tL_error, tL_payments_sendPaymentForm, (byte) 0));
                    return;
                }
                return;
            case 6:
                am.f3(new u37((p) obj2, tLObject, tL_error, (TL_account.getTmpPassword) obj, (byte) 17));
                return;
            case 7:
                ud8 ud8Var = (ud8) obj2;
                eib eibVar = (eib) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    li7.s1(ud8Var.x.c2).Z3((TLRPC.Updates) tLObject, false);
                }
                am.f3(new nd8(eibVar, (byte) 0));
                return;
            case 8:
                am.f3(new p98((mq8) obj2, (lq8) obj, tLObject, (byte) 11));
                return;
            case 9:
                zq8 zq8Var = (zq8) obj2;
                zq8Var.getClass();
                am.f3(new u37(zq8Var, tL_error, tLObject, (TL_stars.updatePaidMessagesPrice) obj, (byte) 24));
                return;
            case 10:
                am.f3(new u37((PrivacyControlActivity) obj2, tL_error, tLObject, (boolean[]) obj, (byte) 26));
                return;
            case 11:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                am.f3(new bk8(privacySettingsActivity, (ftb) obj, (byte) 15));
                return;
            case 12:
                RectF rectF = ProfileActivity.s7;
                am.f3(new u37((ProfileActivity) obj2, tLObject, (TLRPC.TL_username) obj, tL_error, (byte) 29));
                return;
            case 13:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                RectF rectF2 = ProfileActivity.s7;
                profileActivity.getClass();
                am.f3(new ex8(profileActivity, tLObject, tL_error, (int[]) obj, (byte) 1));
                return;
            case 14:
                ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                RectF rectF3 = ProfileActivity.s7;
                profileActivity2.getClass();
                am.f3(new u37(profileActivity2, tL_error, tLObject, (String) obj, (byte) 28));
                return;
            case 15:
                am.f3(new ex8((mz8) obj2, tLObject, (TLRPC.TL_username) obj, tL_error, (byte) 4));
                return;
            case 16:
                am.f3(new p98((aoa) obj2, tL_error, (e) obj, (byte) 17));
                return;
            case 17:
                am.f3(new ep9((uy9) obj2, tLObject, (String) obj, (byte) 6));
                return;
            case 18:
                am.f3(new ep9((uy9) obj2, tLObject, (TLRPC.ChatFull) obj, (byte) 7));
                return;
            case 19:
                am.f3(new ex8((b1a) obj2, tLObject, (ArrayList) obj, tL_error, (byte) 13));
                return;
            case 20:
                ifa ifaVar = (ifa) obj2;
                ir1 ir1Var = (ir1) obj;
                if (tLObject != null) {
                    ifaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    if (ir1Var != null) {
                        am.f3(ir1Var);
                        return;
                    }
                    return;
                }
                ifaVar.getClass();
                return;
            case 21:
                am.f3(new ep9((mia) obj2, tL_error, (TLRPC.TL_authorization) obj, (byte) 18));
                return;
            case 22:
                am.f3(new ep9((nia) obj2, tL_error, (TLRPC.TL_authorization) obj, (byte) 19));
                return;
            case 23:
                am.f3(new ex8((pia) obj2, tLObject, tL_error, (ob1) obj, (byte) 22));
                return;
            case 24:
                mja mjaVar = (mja) obj2;
                mjaVar.getClass();
                am.f3(new ex8((nu7) mjaVar, (TLObject) tL_error, (Object) tLObject, (String) obj, (byte) 23));
                return;
            case 25:
                am.f3(new nx9((mja) obj2, (TLRPC.TL_attachMenuBot) obj, (byte) 24));
                return;
            case 26:
                am.f3(new nx9((gma) obj2, tLObject, (Context) obj));
                return;
            case 27:
                d3b d3bVar = (d3b) obj2;
                ce ceVar = (ce) obj;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    li7.s1(d3bVar.a).k4(tL_payments_uniqueStarGift.users, false);
                    li7.s1(d3bVar.a).d4(tL_payments_uniqueStarGift.chats, false);
                    if (tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        am.f3(new zpa(d3bVar, tL_payments_uniqueStarGift, (byte) 15));
                        return;
                    }
                }
                am.f3(new zpa(ceVar, tL_error, (byte) 16));
                return;
            case 28:
                am.f3(new ex8((d3b) obj2, tLObject, (ep9) obj, tL_error, (byte) 28));
                return;
            default:
                d3b d3bVar2 = (d3b) obj2;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates2 = (TLRPC.Updates) tLObject;
                    li7.s1(d3bVar2.a).k4(updates2.users, false);
                    li7.s1(d3bVar2.a).d4(updates2.chats, false);
                }
                am.f3(new p0b((Object) d3bVar2, (Object) tL_error, (Object) tLObject, (Object) inputSavedStarGift, (byte) 0));
                return;
        }
    }
}
