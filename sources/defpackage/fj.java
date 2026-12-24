package defpackage;

import android.app.Activity;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_contacts_blockFromReplies;
import org.telegram.tlgen.TLMethod_payments_canPurchaseStore;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class fj implements we, yf9, xk0 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public fj(yk0 yk0Var, Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, e8e e8eVar) {
        this.a = (byte) 1;
        this.c = yk0Var;
        this.d = activity;
        this.b = k5Var;
        this.e = inputStorePaymentPurpose;
        this.f = list;
        this.h = e8eVar;
    }

    @Override
    public final void a(defpackage.bl0 r14, java.util.List r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fj.a(bl0, java.util.List):void");
    }

    @Override
    public final void b(bl0 bl0Var, List list) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.b;
        Object obj6 = this.c;
        switch (b) {
            case 2:
                TLRPC.TL_inputStorePaymentPremiumGiftCode tL_inputStorePaymentPremiumGiftCode = (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj6;
                y59 a = ((b69) list.get(0)).a();
                tL_inputStorePaymentPremiumGiftCode.currency = a.c;
                tL_inputStorePaymentPremiumGiftCode.amount = (long) (Math.pow(10.0d, yk0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (a.b / 1000000.0d));
                TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = new TLMethod_payments_canPurchaseStore();
                tLMethod_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumGiftCode;
                ((ConnectionsManager) obj4).sendRequest(tLMethod_payments_canPurchaseStore, new lq0((kyc) obj3, list, bl0Var, (kyc) obj2, (e) obj, tL_inputStorePaymentPremiumGiftCode, (byte) 1));
                return;
            default:
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj6;
                y59 a2 = ((b69) list.get(0)).a();
                tL_inputStorePaymentPremiumGiveaway.currency = a2.c;
                tL_inputStorePaymentPremiumGiveaway.amount = (long) (Math.pow(10.0d, yk0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (a2.b / 1000000.0d));
                TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore2 = new TLMethod_payments_canPurchaseStore();
                tLMethod_payments_canPurchaseStore2.purpose = tL_inputStorePaymentPremiumGiveaway;
                ((ConnectionsManager) obj4).sendRequest(tLMethod_payments_canPurchaseStore2, new lq0((sq0) obj3, list, bl0Var, (sq0) obj2, (e) obj, tL_inputStorePaymentPremiumGiveaway, (byte) 0));
                return;
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.b;
        Object obj6 = this.c;
        switch (b) {
            case 0:
                TLRPC.User user = (TLRPC.User) obj6;
                k5 k5Var = (k5) obj5;
                yx1 yx1Var = (yx1) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                fi7 fi7Var = (fi7) obj2;
                jl2[] jl2VarArr = (jl2[]) obj;
                if (user != null) {
                    et7 a0 = et7.a0(k5Var.a);
                    a0.a.b(new jr7(a0, yx1Var.a(), user.id, (byte) 3));
                } else {
                    et7 a02 = et7.a0(k5Var.a);
                    a02.a.b(new jr7(a02, yx1Var.a(), -chat.id, (byte) 3));
                }
                TLMethod_contacts_blockFromReplies tLMethod_contacts_blockFromReplies = new TLMethod_contacts_blockFromReplies();
                tLMethod_contacts_blockFromReplies.msg_id = fi7Var.i1();
                tLMethod_contacts_blockFromReplies.delete_message = true;
                tLMethod_contacts_blockFromReplies.delete_history = true;
                if (jl2VarArr[0].b()) {
                    tLMethod_contacts_blockFromReplies.report_spam = true;
                    if (yx1Var.getParentActivity() != null) {
                        yx1Var.o6();
                        UndoView undoView = yx1Var.R3;
                        if (undoView != null) {
                            undoView.j(74, 0L, null);
                        }
                    }
                }
                ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod_contacts_blockFromReplies, new ug(k5Var, (byte) 0));
                return;
            default:
                hh8 hh8Var = (hh8) obj6;
                wh8 wh8Var = hh8Var.a;
                wh8Var.c0[0].setText((String) obj5);
                wh8Var.c0[1].setText((String) obj4);
                wh8Var.c0[2].setText((String) obj3);
                wh8Var.Y1(true, true);
                hh8Var.c((x28) obj2, (ct4) obj);
                return;
        }
    }

    public fj(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public fj(TLRPC.User user, k5 k5Var, yx1 yx1Var, TLRPC.Chat chat, fi7 fi7Var, jl2[] jl2VarArr, h8c h8cVar) {
        this.a = (byte) 0;
        this.c = user;
        this.b = k5Var;
        this.d = yx1Var;
        this.e = chat;
        this.f = fi7Var;
        this.h = jl2VarArr;
    }
}
