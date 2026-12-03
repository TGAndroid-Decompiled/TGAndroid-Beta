package defpackage;

import android.app.Activity;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class sh implements nd, r39, aj0 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public sh(bj0 bj0Var, Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, dj0 dj0Var) {
        this.a = (byte) 1;
        this.c = bj0Var;
        this.d = activity;
        this.b = k5Var;
        this.e = inputStorePaymentPurpose;
        this.f = list;
        this.h = dj0Var;
    }

    @Override
    public final void a(defpackage.fj0 r14, java.util.List r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sh.a(fj0, java.util.List):void");
    }

    @Override
    public final void f(fj0 fj0Var, List list) {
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
                tL_inputStorePaymentPremiumGiftCode.amount = (long) (Math.pow(10.0d, bj0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (a.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumGiftCode;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore, new ko0((qic) obj3, list, fj0Var, (qic) obj2, (e) obj, tL_inputStorePaymentPremiumGiftCode, (byte) 1));
                return;
            default:
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj6;
                cu8 a2 = ((gu8) list.get(0)).a();
                tL_inputStorePaymentPremiumGiveaway.currency = a2.c;
                tL_inputStorePaymentPremiumGiveaway.amount = (long) (Math.pow(10.0d, bj0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (a2.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore2 = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore2.purpose = tL_inputStorePaymentPremiumGiveaway;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore2, new ko0((ro0) obj3, list, fj0Var, (ro0) obj2, (e) obj, tL_inputStorePaymentPremiumGiveaway, (byte) 0));
                return;
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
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
                cw1 cw1Var = (cw1) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                u87 u87Var = (u87) obj2;
                ji2[] ji2VarArr = (ji2[]) obj;
                if (user != null) {
                    pj7 a0 = pj7.a0(k5Var.a);
                    a0.a.b(new hi7(a0, cw1Var.a(), user.id, (byte) 3));
                } else {
                    pj7 a02 = pj7.a0(k5Var.a);
                    a02.a.b(new hi7(a02, cw1Var.a(), -chat.id, (byte) 3));
                }
                TLRPC.TL_contacts_blockFromReplies tL_contacts_blockFromReplies = new TLRPC.TL_contacts_blockFromReplies();
                tL_contacts_blockFromReplies.msg_id = u87Var.f1();
                tL_contacts_blockFromReplies.delete_message = true;
                tL_contacts_blockFromReplies.delete_history = true;
                if (ji2VarArr[0].b()) {
                    tL_contacts_blockFromReplies.report_spam = true;
                    if (cw1Var.getParentActivity() != null) {
                        cw1Var.i6();
                        UndoView undoView = cw1Var.N3;
                        if (undoView != null) {
                            undoView.j(74, 0L, null);
                        }
                    }
                }
                ConnectionsManager.getInstance(k5Var.a).sendRequest(tL_contacts_blockFromReplies, new gf(k5Var, (byte) 0));
                return;
            default:
                l58 l58Var = (l58) obj6;
                b68 b68Var = l58Var.a;
                b68Var.Z[0].setText((String) obj5);
                b68Var.Z[1].setText((String) obj4);
                b68Var.Z[2].setText((String) obj3);
                b68Var.Q1(true, true);
                l58Var.c((pf7) obj2, (up4) obj);
                return;
        }
    }

    public sh(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public sh(TLRPC.User user, k5 k5Var, cw1 cw1Var, TLRPC.Chat chat, u87 u87Var, ji2[] ji2VarArr, stb stbVar) {
        this.a = (byte) 0;
        this.c = user;
        this.b = k5Var;
        this.d = cw1Var;
        this.e = chat;
        this.f = u87Var;
        this.h = ji2VarArr;
    }
}
