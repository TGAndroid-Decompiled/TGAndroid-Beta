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
public final class bp7 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public bp7(Object obj, Object obj2, byte b) {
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
                gl.d3(new zg7((ep7) obj2, tLObject, (a65) obj, (byte) 8));
                return;
            case 1:
                gq7 gq7Var = (gq7) obj2;
                gq7Var.getClass();
                gl.d3(new zg7(gq7Var, tLObject, (TL_feed.TL_feed_setInterestCategories) obj, (byte) 9));
                return;
            case 2:
                ((q48) obj2).a(tL_error, (TLRPC.TL_secureValue) tLObject, (TLRPC.TL_secureValue) obj);
                return;
            case 3:
                gl.d3(new zg7((f58) obj2, tL_error, (TL_account.verifyPhone) obj, (byte) 24));
                return;
            case 4:
                p pVar = (p) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo) {
                    gl.d3(new l68(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, (byte) 0));
                    return;
                } else {
                    gl.d3(new k68(pVar, tL_error, tLObject2, (byte) 1));
                    return;
                }
            case 5:
                p pVar2 = (p) obj2;
                TLRPC.TL_payments_sendPaymentForm tL_payments_sendPaymentForm = (TLRPC.TL_payments_sendPaymentForm) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_payments_paymentResult) {
                        shc shcVar = pVar2.d1;
                        if (shcVar != null) {
                            shcVar.a((TLRPC.TL_payments_paymentResult) tLObject);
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
                        gl.d3(new l68(pVar2, messageArr, (byte) 1));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_payments_paymentVerificationNeeded) {
                        gl.d3(new l68(pVar2, (TLRPC.TL_payments_paymentVerificationNeeded) tLObject, (byte) 2));
                        return;
                    } else {
                        return;
                    }
                }
                l22 l22Var = pVar2.f1;
                if (l22Var == null || !((Boolean) l22Var.a(tL_error)).booleanValue()) {
                    gl.d3(new zg7(pVar2, tL_error, tL_payments_sendPaymentForm, (byte) 27));
                    return;
                }
                return;
            case 6:
                gl.d3(new s17((p) obj2, tLObject, tL_error, (TL_account.getTmpPassword) obj, (byte) 17));
                return;
            case 7:
                ra8 ra8Var = (ra8) obj2;
                yeb yebVar = (yeb) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    fg7.s1(ra8Var.x.s2).Y3((TLRPC.Updates) tLObject, false);
                }
                gl.d3(new ja8(yebVar, (byte) 0));
                return;
            case 8:
                gl.d3(new pa8((ln8) obj2, (kn8) obj, tLObject, (byte) 8));
                return;
            case 9:
                yn8 yn8Var = (yn8) obj2;
                yn8Var.getClass();
                gl.d3(new s17(yn8Var, tL_error, tLObject, (TL_stars.updatePaidMessagesPrice) obj, (byte) 24));
                return;
            case 10:
                gl.d3(new s17((PrivacyControlActivity) obj2, tL_error, tLObject, (boolean[]) obj, (byte) 26));
                return;
            case 11:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                gl.d3(new is8(privacySettingsActivity, (zpb) obj, (byte) 1));
                return;
            case 12:
                RectF rectF = ProfileActivity.Z6;
                gl.d3(new s17((ProfileActivity) obj2, tLObject, (TLRPC.TL_username) obj, tL_error, (byte) 29));
                return;
            case 13:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                RectF rectF2 = ProfileActivity.Z6;
                profileActivity.getClass();
                gl.d3(new du8(profileActivity, tLObject, tL_error, (int[]) obj, (byte) 0));
                return;
            case 14:
                ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                RectF rectF3 = ProfileActivity.Z6;
                profileActivity2.getClass();
                gl.d3(new du8((e) profileActivity2, tL_error, tLObject, (String) obj, (byte) 2));
                return;
            case 15:
                gl.d3(new du8((Object) ((gw8) obj2), tLObject, (Object) ((TLRPC.TL_username) obj), tL_error, (byte) 4));
                return;
            case 16:
                gl.d3(new pa8((bla) obj2, tL_error, (e) obj, (byte) 14));
                return;
            case 17:
                gl.d3(new pa8((zh9) obj2, tLObject, (String) obj, (byte) 23));
                return;
            case 18:
                gl.d3(new os9((xv9) obj2, tLObject, (String) obj, (byte) 3));
                return;
            case 19:
                gl.d3(new os9((xv9) obj2, tLObject, (TLRPC.ChatFull) obj, (byte) 4));
                return;
            case 20:
                gl.d3(new du8((Object) ((gy9) obj2), tLObject, (Object) ((ArrayList) obj), tL_error, (byte) 13));
                return;
            case 21:
                nca ncaVar = (nca) obj2;
                mq1 mq1Var = (mq1) obj;
                if (tLObject != null) {
                    ncaVar.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    if (mq1Var != null) {
                        gl.d3(mq1Var);
                        return;
                    }
                    return;
                }
                ncaVar.getClass();
                return;
            case 22:
                gl.d3(new os9((qfa) obj2, tL_error, (TLRPC.TL_authorization) obj, (byte) 15));
                return;
            case 23:
                gl.d3(new os9((rfa) obj2, tL_error, (TLRPC.TL_authorization) obj, (byte) 16));
                return;
            case 24:
                gl.d3(new du8((tfa) obj2, tLObject, tL_error, (ra1) obj, (byte) 22));
                return;
            case 25:
                gl.d3(new bca((qga) obj2, (TLRPC.TL_attachMenuBot) obj, (byte) 5));
                return;
            case 26:
                qga qgaVar = (qga) obj2;
                qgaVar.getClass();
                gl.d3(new du8((e) qgaVar, tL_error, tLObject, (String) obj, (byte) 23));
                return;
            case 27:
                gl.d3(new bca((ija) obj2, tLObject, (Context) obj));
                return;
            case 28:
                wza wzaVar = (wza) obj2;
                hd hdVar = (hd) obj;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    fg7.s1(wzaVar.a).j4(tL_payments_uniqueStarGift.users, false);
                    fg7.s1(wzaVar.a).c4(tL_payments_uniqueStarGift.chats, false);
                    if (tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        gl.d3(new bca(wzaVar, tL_payments_uniqueStarGift, (byte) 25));
                        return;
                    }
                }
                gl.d3(new bca(hdVar, tL_error, (byte) 26));
                return;
            default:
                gl.d3(new du8((Object) ((wza) obj2), tLObject, (Object) ((os9) obj), tL_error, (byte) 28));
                return;
        }
    }
}
