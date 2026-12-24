package defpackage;

import android.app.Activity;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_contacts_blockFromReplies;
import org.telegram.tlgen.TLMethod_payments_canPurchaseStore;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class ei implements vd, i99, lj0 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public ei(mj0 mj0Var, Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, syd sydVar) {
        this.a = (byte) 1;
        this.c = mj0Var;
        this.d = activity;
        this.b = k5Var;
        this.e = inputStorePaymentPurpose;
        this.f = list;
        this.h = sydVar;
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
                gz8 a = ((jz8) list.get(0)).a();
                tL_inputStorePaymentPremiumGiftCode.currency = a.c;
                tL_inputStorePaymentPremiumGiftCode.amount = (long) (Math.pow(10.0d, mj0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (a.b / 1000000.0d));
                TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = new TLMethod_payments_canPurchaseStore();
                tLMethod_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumGiftCode;
                ((ConnectionsManager) obj4).sendRequest(tLMethod_payments_canPurchaseStore, new to0((cqc) obj3, list, pj0Var, (cqc) obj2, (e) obj, tL_inputStorePaymentPremiumGiftCode, (byte) 1));
                return;
            default:
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj6;
                gz8 a2 = ((jz8) list.get(0)).a();
                tL_inputStorePaymentPremiumGiveaway.currency = a2.c;
                tL_inputStorePaymentPremiumGiveaway.amount = (long) (Math.pow(10.0d, mj0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (a2.b / 1000000.0d));
                TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore2 = new TLMethod_payments_canPurchaseStore();
                tLMethod_payments_canPurchaseStore2.purpose = tL_inputStorePaymentPremiumGiveaway;
                ((ConnectionsManager) obj4).sendRequest(tLMethod_payments_canPurchaseStore2, new to0((ap0) obj3, list, pj0Var, (ap0) obj2, (e) obj, tL_inputStorePaymentPremiumGiveaway, (byte) 0));
                return;
        }
    }

    @Override
    public final void u(de deVar, int i) {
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
                zv1 zv1Var = (zv1) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                fc7 fc7Var = (fc7) obj2;
                dj2[] dj2VarArr = (dj2[]) obj;
                if (user != null) {
                    en7 a0 = en7.a0(k5Var.a);
                    a0.a.b(new il7(a0, zv1Var.a(), user.id, (byte) 3));
                } else {
                    en7 a02 = en7.a0(k5Var.a);
                    a02.a.b(new il7(a02, zv1Var.a(), -chat.id, (byte) 3));
                }
                TLMethod_contacts_blockFromReplies tLMethod_contacts_blockFromReplies = new TLMethod_contacts_blockFromReplies();
                tLMethod_contacts_blockFromReplies.msg_id = fc7Var.i1();
                tLMethod_contacts_blockFromReplies.delete_message = true;
                tLMethod_contacts_blockFromReplies.delete_history = true;
                if (dj2VarArr[0].b()) {
                    tLMethod_contacts_blockFromReplies.report_spam = true;
                    if (zv1Var.getParentActivity() != null) {
                        zv1Var.h6();
                        UndoView undoView = zv1Var.O3;
                        if (undoView != null) {
                            undoView.j(74, 0L, null);
                        }
                    }
                }
                ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod_contacts_blockFromReplies, new tf(k5Var, (byte) 0));
                return;
            default:
                ua8 ua8Var = (ua8) obj6;
                jb8 jb8Var = ua8Var.a;
                jb8Var.Z[0].setText((String) obj5);
                jb8Var.Z[1].setText((String) obj4);
                jb8Var.Z[2].setText((String) obj3);
                jb8Var.R1(true, true);
                ua8Var.c((a58) obj2, (xq4) obj);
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

    public ei(TLRPC.User user, k5 k5Var, zv1 zv1Var, TLRPC.Chat chat, fc7 fc7Var, dj2[] dj2VarArr, k0c k0cVar) {
        this.a = (byte) 0;
        this.c = user;
        this.b = k5Var;
        this.d = zv1Var;
        this.e = chat;
        this.f = fc7Var;
        this.h = dj2VarArr;
    }
}
