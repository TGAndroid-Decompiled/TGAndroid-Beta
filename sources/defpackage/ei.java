package defpackage;

import android.app.Activity;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class ei implements vd, o79, lj0 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public ei(mj0 mj0Var, Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, oj0 oj0Var) {
        this.a = (byte) 1;
        this.c = mj0Var;
        this.d = activity;
        this.b = k5Var;
        this.e = inputStorePaymentPurpose;
        this.f = list;
        this.h = oj0Var;
    }

    @Override
    public final void a(defpackage.qj0 r14, java.util.List r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ei.a(qj0, java.util.List):void");
    }

    @Override
    public final void b(qj0 qj0Var, List list) {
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
                rx8 a = ((ux8) list.get(0)).a();
                tL_inputStorePaymentPremiumGiftCode.currency = a.c;
                tL_inputStorePaymentPremiumGiftCode.amount = (long) (Math.pow(10.0d, mj0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (a.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumGiftCode;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore, new vo0((cnc) obj3, list, qj0Var, (cnc) obj2, (e) obj, tL_inputStorePaymentPremiumGiftCode, (byte) 1));
                return;
            default:
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj6;
                rx8 a2 = ((ux8) list.get(0)).a();
                tL_inputStorePaymentPremiumGiveaway.currency = a2.c;
                tL_inputStorePaymentPremiumGiveaway.amount = (long) (Math.pow(10.0d, mj0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (a2.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore2 = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore2.purpose = tL_inputStorePaymentPremiumGiveaway;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore2, new vo0((cp0) obj3, list, qj0Var, (cp0) obj2, (e) obj, tL_inputStorePaymentPremiumGiveaway, (byte) 0));
                return;
        }
    }

    @Override
    public final void o(de deVar, int i) {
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
                gw1 gw1Var = (gw1) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                db7 db7Var = (db7) obj2;
                dj2[] dj2VarArr = (dj2[]) obj;
                if (user != null) {
                    cm7 a0 = cm7.a0(k5Var.a);
                    a0.a.b(new hk7(a0, gw1Var.a(), user.id, (byte) 3));
                } else {
                    cm7 a02 = cm7.a0(k5Var.a);
                    a02.a.b(new hk7(a02, gw1Var.a(), -chat.id, (byte) 3));
                }
                TLRPC.TL_contacts_blockFromReplies tL_contacts_blockFromReplies = new TLRPC.TL_contacts_blockFromReplies();
                tL_contacts_blockFromReplies.msg_id = db7Var.f1();
                tL_contacts_blockFromReplies.delete_message = true;
                tL_contacts_blockFromReplies.delete_history = true;
                if (dj2VarArr[0].b()) {
                    tL_contacts_blockFromReplies.report_spam = true;
                    if (gw1Var.getParentActivity() != null) {
                        gw1Var.h6();
                        UndoView undoView = gw1Var.N3;
                        if (undoView != null) {
                            undoView.j(74, 0L, null);
                        }
                    }
                }
                ConnectionsManager.getInstance(k5Var.a).sendRequest(tL_contacts_blockFromReplies, new tf(k5Var, (byte) 0));
                return;
            default:
                f98 f98Var = (f98) obj6;
                u98 u98Var = f98Var.a;
                u98Var.Z[0].setText((String) obj5);
                u98Var.Z[1].setText((String) obj4);
                u98Var.Z[2].setText((String) obj3);
                u98Var.R1(true, true);
                f98Var.c((j28) obj2, (yt4) obj);
                return;
        }
    }

    public ei(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public ei(TLRPC.User user, k5 k5Var, gw1 gw1Var, TLRPC.Chat chat, db7 db7Var, dj2[] dj2VarArr, cyb cybVar) {
        this.a = (byte) 0;
        this.c = user;
        this.b = k5Var;
        this.d = gw1Var;
        this.e = chat;
        this.f = db7Var;
        this.h = dj2VarArr;
    }
}
