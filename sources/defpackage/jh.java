package defpackage;

import android.app.Activity;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class jh implements ed, z29, mi0 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public jh(ni0 ni0Var, Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, pi0 pi0Var) {
        this.a = (byte) 1;
        this.c = ni0Var;
        this.d = activity;
        this.b = k5Var;
        this.e = inputStorePaymentPurpose;
        this.f = list;
        this.h = pi0Var;
    }

    @Override
    public final void a(defpackage.ri0 r14, java.util.List r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jh.a(ri0, java.util.List):void");
    }

    @Override
    public final void b(ri0 ri0Var, List list) {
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
                lt8 a = ((ot8) list.get(0)).a();
                tL_inputStorePaymentPremiumGiftCode.currency = a.c;
                tL_inputStorePaymentPremiumGiftCode.amount = (long) (Math.pow(10.0d, ni0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (a.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumGiftCode;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore, new xn0((shc) obj3, list, ri0Var, (shc) obj2, (e) obj, tL_inputStorePaymentPremiumGiftCode, (byte) 1));
                return;
            default:
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj6;
                lt8 a2 = ((ot8) list.get(0)).a();
                tL_inputStorePaymentPremiumGiveaway.currency = a2.c;
                tL_inputStorePaymentPremiumGiveaway.amount = (long) (Math.pow(10.0d, ni0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (a2.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore2 = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore2.purpose = tL_inputStorePaymentPremiumGiveaway;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore2, new xn0((eo0) obj3, list, ri0Var, (eo0) obj2, (e) obj, tL_inputStorePaymentPremiumGiveaway, (byte) 0));
                return;
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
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
                ov1 ov1Var = (ov1) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                a87 a87Var = (a87) obj2;
                vh2[] vh2VarArr = (vh2[]) obj;
                if (user != null) {
                    vi7 a0 = vi7.a0(k5Var.a);
                    a0.a.c(new kh7(a0, ov1Var.a(), user.id, (byte) 3));
                } else {
                    vi7 a02 = vi7.a0(k5Var.a);
                    a02.a.c(new kh7(a02, ov1Var.a(), -chat.id, (byte) 3));
                }
                TLRPC.TL_contacts_blockFromReplies tL_contacts_blockFromReplies = new TLRPC.TL_contacts_blockFromReplies();
                tL_contacts_blockFromReplies.msg_id = a87Var.e1();
                tL_contacts_blockFromReplies.delete_message = true;
                tL_contacts_blockFromReplies.delete_history = true;
                if (vh2VarArr[0].b()) {
                    tL_contacts_blockFromReplies.report_spam = true;
                    if (ov1Var.getParentActivity() != null) {
                        ov1Var.h6();
                        UndoView undoView = ov1Var.N3;
                        if (undoView != null) {
                            undoView.j(74, 0L, null);
                        }
                    }
                }
                ConnectionsManager.getInstance(k5Var.a).sendRequest(tL_contacts_blockFromReplies, new xe(k5Var, (byte) 0));
                return;
            default:
                u48 u48Var = (u48) obj6;
                j58 j58Var = u48Var.a;
                j58Var.Z[0].setText((String) obj5);
                j58Var.Z[1].setText((String) obj4);
                j58Var.Z[2].setText((String) obj3);
                j58Var.P1(true, true);
                u48Var.c((gg7) obj2, (ap4) obj);
                return;
        }
    }

    public jh(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public jh(TLRPC.User user, k5 k5Var, ov1 ov1Var, TLRPC.Chat chat, a87 a87Var, vh2[] vh2VarArr, ysb ysbVar) {
        this.a = (byte) 0;
        this.c = user;
        this.b = k5Var;
        this.d = ov1Var;
        this.e = chat;
        this.f = a87Var;
        this.h = vh2VarArr;
    }
}
