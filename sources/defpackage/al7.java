package defpackage;

import android.content.Context;
import android.graphics.RectF;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_account_getTmpPassword;
import org.telegram.tlgen.TLMethod_account_verifyPhone;
import org.telegram.tlgen.TLMethod_channels_updatePaidMessagesPrice;
import org.telegram.tlgen.TLMethod_feed_setInterestCategories;
import org.telegram.tlgen.TLMethod_payments_sendPaymentForm;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;
public final class al7 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public al7(Object obj, Object obj2, byte b) {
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
                cn.g3(new yt6((byte) 26, (pq7) obj2, (ArrayList) obj, tLObject));
                return;
            case 1:
                pq7 pq7Var = (pq7) obj2;
                ls2 ls2Var = (ls2) obj;
                if (tL_error == null) {
                    pq7Var.d4((TLRPC.Updates) tLObject, false);
                    if (ls2Var != null) {
                        cn.g3(ls2Var);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                cn.g3(new vn7((vz7) obj2, tLObject, (je5) obj, (byte) 15));
                return;
            case 3:
                cn.g3(new vn7((c18) obj2, tLObject, (y08) obj, (byte) 16));
                return;
            case 4:
                c18 c18Var = (c18) obj2;
                c18Var.getClass();
                cn.g3(new vn7(c18Var, tLObject, (TLMethod_feed_setInterestCategories) obj, (byte) 17));
                return;
            case 5:
                ((ch8) obj2).a(tL_error, (TLRPC.TL_secureValue) tLObject, (TLRPC.TL_secureValue) obj);
                return;
            case 6:
                cn.g3(new r98((sh8) obj2, tL_error, (TLMethod_account_verifyPhone) obj, (byte) 5));
                return;
            case 7:
                p pVar = (p) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo) {
                    cn.g3(new d28(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, (byte) 29));
                    return;
                } else {
                    cn.g3(new yi8(pVar, tL_error, tLObject2, (byte) 1));
                    return;
                }
            case 8:
                p pVar2 = (p) obj2;
                TLMethod_payments_sendPaymentForm tLMethod_payments_sendPaymentForm = (TLMethod_payments_sendPaymentForm) obj;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_payments_paymentResult) {
                        kyc kycVar = pVar2.g1;
                        if (kycVar != null) {
                            kycVar.a((TLRPC.TL_payments_paymentResult) tLObject);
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
                        pVar2.getMessagesController().d4(updates, false);
                        cn.g3(new bj8(pVar2, messageArr, (byte) 0));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_payments_paymentVerificationNeeded) {
                        cn.g3(new bj8(pVar2, (TLRPC.TL_payments_paymentVerificationNeeded) tLObject, (byte) 1));
                        return;
                    } else {
                        return;
                    }
                }
                c52 c52Var = pVar2.i1;
                if (c52Var == null || !((Boolean) c52Var.a(tL_error)).booleanValue()) {
                    cn.g3(new r98(pVar2, tL_error, tLMethod_payments_sendPaymentForm, (byte) 8));
                    return;
                }
                return;
            case 9:
                cn.g3(new yb7((p) obj2, tLObject, tL_error, (TLMethod_account_getTmpPassword) obj, (byte) 17));
                return;
            case 10:
                en8 en8Var = (en8) obj2;
                wtb wtbVar = (wtb) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    pq7.v1(en8Var.x.g2).d4((TLRPC.Updates) tLObject, false);
                }
                cn.g3(new xm8(wtbVar, (byte) 0));
                return;
            case 11:
                cn.g3(new r98((wz8) obj2, (vz8) obj, tLObject, (byte) 21));
                return;
            case 12:
                j09 j09Var = (j09) obj2;
                j09Var.getClass();
                cn.g3(new yb7(j09Var, tL_error, tLObject, (TLMethod_channels_updatePaidMessagesPrice) obj, (byte) 24));
                return;
            case 13:
                cn.g3(new yb7((PrivacyControlActivity) obj2, tL_error, tLObject, (boolean[]) obj, (byte) 26));
                return;
            case 14:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                cn.g3(new l49(privacySettingsActivity, (g5c) obj, (byte) 2));
                return;
            case 15:
                RectF rectF = ProfileActivity.o7;
                cn.g3(new yb7((ProfileActivity) obj2, tLObject, (TLRPC.TL_username) obj, tL_error, (byte) 29));
                return;
            case 16:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity.getClass();
                cn.g3(new q69(profileActivity, tLObject, tL_error, (int[]) obj, (byte) 1));
                return;
            case 17:
                ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                RectF rectF3 = ProfileActivity.o7;
                profileActivity2.getClass();
                cn.g3(new yb7(profileActivity2, tL_error, tLObject, (String) obj, (byte) 28));
                return;
            case 18:
                cn.g3(new q69((w89) obj2, tLObject, (TLRPC.TL_username) obj, tL_error, (byte) 4));
                return;
            case 19:
                cn.g3(new r98((dza) obj2, tL_error, (e) obj, (byte) 27));
                return;
            case 20:
                cn.g3(new dd9((f9a) obj2, tLObject, (String) obj, (byte) 16));
                return;
            case 21:
                cn.g3(new dd9((f9a) obj2, tLObject, (TLRPC.ChatFull) obj, (byte) 17));
                return;
            case 22:
                cn.g3(new q69((qba) obj2, tLObject, (ArrayList) obj, tL_error, (byte) 13));
                return;
            case 23:
                eqa eqaVar = (eqa) obj2;
                zs1 zs1Var = (zs1) obj;
                if (tLObject != null) {
                    eqaVar.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                    if (zs1Var != null) {
                        cn.g3(zs1Var);
                        return;
                    }
                    return;
                }
                eqaVar.getClass();
                return;
            case 24:
                cn.g3(new dd9((pta) obj2, tL_error, (TLRPC.TL_authorization) obj, (byte) 28));
                return;
            case 25:
                cn.g3(new dd9((qta) obj2, tL_error, (TLRPC.TL_authorization) obj, (byte) 29));
                return;
            case 26:
                cn.g3(new q69((tta) obj2, tLObject, tL_error, (hd1) obj, (byte) 22));
                return;
            case 27:
                rua ruaVar = (rua) obj2;
                ruaVar.getClass();
                cn.g3(new q69((f38) ruaVar, (TLObject) tL_error, (Object) tLObject, (String) obj, (byte) 23));
                return;
            case 28:
                cn.g3(new aha((rua) obj2, (TLRPC.TL_attachMenuBot) obj, (byte) 13));
                return;
            default:
                cn.g3(new aha((jxa) obj2, tLObject, (Context) obj));
                return;
        }
    }
}
