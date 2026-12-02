package defpackage;

import android.app.Activity;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class rh implements md, r39, zi0 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public rh(aj0 aj0Var, Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, cj0 cj0Var) {
        this.a = (byte) 1;
        this.c = aj0Var;
        this.d = activity;
        this.b = k5Var;
        this.e = inputStorePaymentPurpose;
        this.f = list;
        this.h = cj0Var;
    }

    @Override
    public final void a(defpackage.ej0 r14, java.util.List r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rh.a(ej0, java.util.List):void");
    }

    @Override
    public final void f(ej0 ej0Var, List list) {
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
                cu8 a = ((gu8) list.get(0)).a();
                tL_inputStorePaymentPremiumGiftCode.currency = a.c;
                tL_inputStorePaymentPremiumGiftCode.amount = (long) (Math.pow(10.0d, aj0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (a.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumGiftCode;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore, new jo0((qic) obj3, list, ej0Var, (qic) obj2, (e) obj, tL_inputStorePaymentPremiumGiftCode, (byte) 1));
                return;
            default:
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj6;
                cu8 a2 = ((gu8) list.get(0)).a();
                tL_inputStorePaymentPremiumGiveaway.currency = a2.c;
                tL_inputStorePaymentPremiumGiveaway.amount = (long) (Math.pow(10.0d, aj0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (a2.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore2 = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore2.purpose = tL_inputStorePaymentPremiumGiveaway;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore2, new jo0((qo0) obj3, list, ej0Var, (qo0) obj2, (e) obj, tL_inputStorePaymentPremiumGiveaway, (byte) 0));
                return;
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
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
                bw1 bw1Var = (bw1) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                t87 t87Var = (t87) obj2;
                ii2[] ii2VarArr = (ii2[]) obj;
                if (user != null) {
                    pj7 a0 = pj7.a0(k5Var.a);
                    a0.a.c(new gi7(a0, bw1Var.a(), user.id, (byte) 3));
                } else {
                    pj7 a02 = pj7.a0(k5Var.a);
                    a02.a.c(new gi7(a02, bw1Var.a(), -chat.id, (byte) 3));
                }
                TLRPC.TL_contacts_blockFromReplies tL_contacts_blockFromReplies = new TLRPC.TL_contacts_blockFromReplies();
                tL_contacts_blockFromReplies.msg_id = t87Var.e1();
                tL_contacts_blockFromReplies.delete_message = true;
                tL_contacts_blockFromReplies.delete_history = true;
                if (ii2VarArr[0].b()) {
                    tL_contacts_blockFromReplies.report_spam = true;
                    if (bw1Var.getParentActivity() != null) {
                        bw1Var.i6();
                        UndoView undoView = bw1Var.N3;
                        if (undoView != null) {
                            undoView.j(74, 0L, null);
                        }
                    }
                }
                ConnectionsManager.getInstance(k5Var.a).sendRequest(tL_contacts_blockFromReplies, new ff(k5Var, (byte) 0));
                return;
            default:
                l58 l58Var = (l58) obj6;
                b68 b68Var = l58Var.a;
                b68Var.Z[0].setText((String) obj5);
                b68Var.Z[1].setText((String) obj4);
                b68Var.Z[2].setText((String) obj3);
                b68Var.Q1(true, true);
                l58Var.c((of7) obj2, (tp4) obj);
                return;
        }
    }

    public rh(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public rh(TLRPC.User user, k5 k5Var, bw1 bw1Var, TLRPC.Chat chat, t87 t87Var, ii2[] ii2VarArr, stb stbVar) {
        this.a = (byte) 0;
        this.c = user;
        this.b = k5Var;
        this.d = bw1Var;
        this.e = chat;
        this.f = t87Var;
        this.h = ii2VarArr;
    }
}
