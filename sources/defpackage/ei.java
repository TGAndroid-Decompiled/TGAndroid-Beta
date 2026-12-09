package defpackage;

import android.app.Activity;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class ei implements vd, r69, kj0 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public ei(lj0 lj0Var, Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, nj0 nj0Var) {
        this.a = (byte) 1;
        this.c = lj0Var;
        this.d = activity;
        this.b = k5Var;
        this.e = inputStorePaymentPurpose;
        this.f = list;
        this.h = nj0Var;
    }

    @Override
    public final void a(defpackage.pj0 r14, java.util.List r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ei.a(pj0, java.util.List):void");
    }

    @Override
    public final void b(pj0 pj0Var, List list) {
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
                uw8 a = ((xw8) list.get(0)).a();
                tL_inputStorePaymentPremiumGiftCode.currency = a.c;
                tL_inputStorePaymentPremiumGiftCode.amount = (long) (Math.pow(10.0d, lj0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (a.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumGiftCode;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore, new uo0((glc) obj3, list, pj0Var, (glc) obj2, (e) obj, tL_inputStorePaymentPremiumGiftCode, (byte) 1));
                return;
            default:
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj6;
                uw8 a2 = ((xw8) list.get(0)).a();
                tL_inputStorePaymentPremiumGiveaway.currency = a2.c;
                tL_inputStorePaymentPremiumGiveaway.amount = (long) (Math.pow(10.0d, lj0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (a2.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore2 = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore2.purpose = tL_inputStorePaymentPremiumGiveaway;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore2, new uo0((bp0) obj3, list, pj0Var, (bp0) obj2, (e) obj, tL_inputStorePaymentPremiumGiveaway, (byte) 0));
                return;
        }
    }

    @Override
    public final void m(de deVar, int i) {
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
                kw1 kw1Var = (kw1) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                pa7 pa7Var = (pa7) obj2;
                ri2[] ri2VarArr = (ri2[]) obj;
                if (user != null) {
                    ml7 a0 = ml7.a0(k5Var.a);
                    a0.a.b(new ek7(a0, kw1Var.a(), user.id, (byte) 3));
                } else {
                    ml7 a02 = ml7.a0(k5Var.a);
                    a02.a.b(new ek7(a02, kw1Var.a(), -chat.id, (byte) 3));
                }
                TLRPC.TL_contacts_blockFromReplies tL_contacts_blockFromReplies = new TLRPC.TL_contacts_blockFromReplies();
                tL_contacts_blockFromReplies.msg_id = pa7Var.f1();
                tL_contacts_blockFromReplies.delete_message = true;
                tL_contacts_blockFromReplies.delete_history = true;
                if (ri2VarArr[0].b()) {
                    tL_contacts_blockFromReplies.report_spam = true;
                    if (kw1Var.getParentActivity() != null) {
                        kw1Var.i6();
                        UndoView undoView = kw1Var.N3;
                        if (undoView != null) {
                            undoView.j(74, 0L, null);
                        }
                    }
                }
                ConnectionsManager.getInstance(k5Var.a).sendRequest(tL_contacts_blockFromReplies, new tf(k5Var, (byte) 0));
                return;
            default:
                h88 h88Var = (h88) obj6;
                w88 w88Var = h88Var.a;
                w88Var.Z[0].setText((String) obj5);
                w88Var.Z[1].setText((String) obj4);
                w88Var.Z[2].setText((String) obj3);
                w88Var.Q1(true, true);
                h88Var.c((o28) obj2, (kt4) obj);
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

    public ei(TLRPC.User user, k5 k5Var, kw1 kw1Var, TLRPC.Chat chat, pa7 pa7Var, ri2[] ri2VarArr, iwb iwbVar) {
        this.a = (byte) 0;
        this.c = user;
        this.b = k5Var;
        this.d = kw1Var;
        this.e = chat;
        this.f = pa7Var;
        this.h = ri2VarArr;
    }
}
