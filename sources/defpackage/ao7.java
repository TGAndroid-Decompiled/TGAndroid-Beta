package defpackage;

import android.content.Context;
import android.graphics.RectF;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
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
public final class ao7 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public ao7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                cq7 cq7Var = (cq7) this.b;
                js2 js2Var = (js2) this.c;
                if (tL_error == null) {
                    cq7Var.e4((TLRPC.Updates) tLObject, false);
                    if (js2Var != null) {
                        cn.g3(js2Var);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                cn.g3(new gn7((hz7) this.b, tLObject, (fe5) this.c, (byte) 15));
                return;
            case 2:
                cn.g3(new gn7((o08) this.b, tLObject, (k08) this.c, (byte) 16));
                return;
            case 3:
                o08 o08Var = (o08) this.b;
                o08Var.getClass();
                cn.g3(new gn7(o08Var, tLObject, (TLMethod_feed_setInterestCategories) this.c, (byte) 17));
                return;
            case 4:
                ((cg8) this.b).a(tL_error, (TLRPC.TL_secureValue) tLObject, (TLRPC.TL_secureValue) this.c);
                return;
            case 5:
                cn.g3(new m98((sg8) this.b, tL_error, (TLMethod_account_verifyPhone) this.c, (byte) 4));
                return;
            case 6:
                p pVar = (p) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                pVar.getClass();
                if (tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo) {
                    cn.g3(new t18(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, (byte) 26));
                    return;
                } else {
                    cn.g3(new yh8(pVar, tL_error, tLObject2, (byte) 1));
                    return;
                }
            case 7:
                p pVar2 = (p) this.b;
                TLMethod_payments_sendPaymentForm tLMethod_payments_sendPaymentForm = (TLMethod_payments_sendPaymentForm) this.c;
                if (tLObject != null) {
                    if (tLObject instanceof TLRPC.TL_payments_paymentResult) {
                        cxc cxcVar = pVar2.g1;
                        if (cxcVar != null) {
                            cxcVar.a((TLRPC.TL_payments_paymentResult) tLObject);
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
                        pVar2.getMessagesController().e4(updates, false);
                        cn.g3(new t18(pVar2, messageArr, (byte) 27));
                        return;
                    } else if (tLObject instanceof TLRPC.TL_payments_paymentVerificationNeeded) {
                        cn.g3(new t18(pVar2, (TLRPC.TL_payments_paymentVerificationNeeded) tLObject, (byte) 28));
                        return;
                    } else {
                        return;
                    }
                }
                a52 a52Var = pVar2.i1;
                if (a52Var == null || !((Boolean) a52Var.a(tL_error)).booleanValue()) {
                    cn.g3(new m98(pVar2, tL_error, tLMethod_payments_sendPaymentForm, (byte) 7));
                    return;
                }
                return;
            case 8:
                cn.g3(new jb7((p) this.b, tLObject, tL_error, (TLMethod_account_getTmpPassword) this.c, (byte) 17));
                return;
            case 9:
                em8 em8Var = (em8) this.b;
                ysb ysbVar = (ysb) this.c;
                if (tLObject instanceof TLRPC.Updates) {
                    cq7.w1(em8Var.x.g2).e4((TLRPC.Updates) tLObject, false);
                }
                cn.g3(new xl8(ysbVar, (byte) 0));
                return;
            case 10:
                cn.g3(new m98((xy8) this.b, (wy8) this.c, tLObject, (byte) 20));
                return;
            case 11:
                kz8 kz8Var = (kz8) this.b;
                kz8Var.getClass();
                cn.g3(new jb7(kz8Var, tL_error, tLObject, (TLMethod_channels_updatePaidMessagesPrice) this.c, (byte) 24));
                return;
            case 12:
                cn.g3(new jb7((PrivacyControlActivity) this.b, tL_error, tLObject, (boolean[]) this.c, (byte) 26));
                return;
            case 13:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.getClass();
                cn.g3(new vk8(privacySettingsActivity, (a4c) this.c, (byte) 29));
                return;
            case 14:
                RectF rectF = ProfileActivity.o7;
                cn.g3(new jb7((ProfileActivity) this.b, tLObject, (TLRPC.TL_username) this.c, tL_error, (byte) 29));
                return;
            case 15:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                int[] iArr = (int[]) this.c;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity.getClass();
                cn.g3(new r59(profileActivity, tLObject, tL_error, iArr, (byte) 1));
                return;
            case 16:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String str = (String) this.c;
                RectF rectF3 = ProfileActivity.o7;
                profileActivity2.getClass();
                cn.g3(new jb7(profileActivity2, tL_error, tLObject, str, (byte) 28));
                return;
            case 17:
                cn.g3(new r59((z79) this.b, tLObject, (TLRPC.TL_username) this.c, tL_error, (byte) 4));
                return;
            case 18:
                cn.g3(new m98((dya) this.b, tL_error, (e) this.c, (byte) 26));
                return;
            case 19:
                cn.g3(new ig9((f8a) this.b, tLObject, (String) this.c, (byte) 15));
                return;
            case 20:
                cn.g3(new ig9((f8a) this.b, tLObject, (TLRPC.ChatFull) this.c, (byte) 16));
                return;
            case 21:
                cn.g3(new r59((qaa) this.b, tLObject, (ArrayList) this.c, tL_error, (byte) 13));
                return;
            case 22:
                epa epaVar = (epa) this.b;
                xs1 xs1Var = (xs1) this.c;
                if (tLObject != null) {
                    epaVar.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                    if (xs1Var != null) {
                        cn.g3(xs1Var);
                        return;
                    }
                    return;
                }
                epaVar.getClass();
                return;
            case 23:
                cn.g3(new ig9((psa) this.b, tL_error, (TLRPC.TL_authorization) this.c, (byte) 27));
                return;
            case 24:
                cn.g3(new ig9((qsa) this.b, tL_error, (TLRPC.TL_authorization) this.c, (byte) 28));
                return;
            case 25:
                cn.g3(new r59((ssa) this.b, tLObject, tL_error, (fd1) this.c, (byte) 22));
                return;
            case 26:
                rta rtaVar = (rta) this.b;
                rtaVar.getClass();
                cn.g3(new r59((r28) rtaVar, (TLObject) tL_error, (Object) tLObject, (String) this.c, (byte) 23));
                return;
            case 27:
                cn.g3(new yka((rta) this.b, (TLRPC.TL_attachMenuBot) this.c, (byte) 9));
                return;
            case 28:
                cn.g3(new yka((jwa) this.b, tLObject, (Context) this.c));
                return;
            default:
                Utilities.d.b(new r59((k3b) this.b, tLObject, tL_error, (TL_account.inputSimStatus) this.c, (byte) 26));
                return;
        }
    }
}
