package defpackage;

import android.app.Activity;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class ki implements fe, v09, cj0 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public ki(dj0 dj0Var, Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, nnd nndVar) {
        this.a = (byte) 1;
        this.c = dj0Var;
        this.d = activity;
        this.b = k5Var;
        this.e = inputStorePaymentPurpose;
        this.f = list;
        this.h = nndVar;
    }

    @Override
    public final void a(defpackage.gj0 r14, java.util.List r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ki.a(gj0, java.util.List):void");
    }

    @Override
    public final void b(gj0 gj0Var, List list) {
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
                hr8 a = ((kr8) list.get(0)).a();
                tL_inputStorePaymentPremiumGiftCode.currency = a.c;
                tL_inputStorePaymentPremiumGiftCode.amount = (long) (Math.pow(10.0d, dj0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (a.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumGiftCode;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore, new mo0((rfc) obj3, list, gj0Var, (rfc) obj2, (e) obj, tL_inputStorePaymentPremiumGiftCode, (byte) 1));
                return;
            default:
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj6;
                hr8 a2 = ((kr8) list.get(0)).a();
                tL_inputStorePaymentPremiumGiveaway.currency = a2.c;
                tL_inputStorePaymentPremiumGiveaway.amount = (long) (Math.pow(10.0d, dj0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (a2.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore2 = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore2.purpose = tL_inputStorePaymentPremiumGiveaway;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore2, new mo0((to0) obj3, list, gj0Var, (to0) obj2, (e) obj, tL_inputStorePaymentPremiumGiveaway, (byte) 0));
                return;
        }
    }

    @Override
    public final void v(ie ieVar, int i) {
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
                s67 s67Var = (s67) obj2;
                ai2[] ai2VarArr = (ai2[]) obj;
                if (user != null) {
                    nh7 a0 = nh7.a0(k5Var.a);
                    a0.a.c(new cg7(a0, zv1Var.a(), user.id, (byte) 3));
                } else {
                    nh7 a02 = nh7.a0(k5Var.a);
                    a02.a.c(new cg7(a02, zv1Var.a(), -chat.id, (byte) 3));
                }
                TLRPC.TL_contacts_blockFromReplies tL_contacts_blockFromReplies = new TLRPC.TL_contacts_blockFromReplies();
                tL_contacts_blockFromReplies.msg_id = s67Var.e1();
                tL_contacts_blockFromReplies.delete_message = true;
                tL_contacts_blockFromReplies.delete_history = true;
                if (ai2VarArr[0].b()) {
                    tL_contacts_blockFromReplies.report_spam = true;
                    if (zv1Var.getParentActivity() != null) {
                        zv1Var.i6();
                        UndoView undoView = zv1Var.N3;
                        if (undoView != null) {
                            undoView.j(74, 0L, null);
                        }
                    }
                }
                ConnectionsManager.getInstance(k5Var.a).sendRequest(tL_contacts_blockFromReplies, new zf(k5Var, (byte) 0));
                return;
            default:
                u28 u28Var = (u28) obj6;
                j38 j38Var = u28Var.a;
                j38Var.Z[0].setText((String) obj5);
                j38Var.Z[1].setText((String) obj4);
                j38Var.Z[2].setText((String) obj3);
                j38Var.Q1(true, true);
                u28Var.c((c97) obj2, (do4) obj);
                return;
        }
    }

    public ki(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public ki(TLRPC.User user, k5 k5Var, zv1 zv1Var, TLRPC.Chat chat, s67 s67Var, ai2[] ai2VarArr, wqb wqbVar) {
        this.a = (byte) 0;
        this.c = user;
        this.b = k5Var;
        this.d = zv1Var;
        this.e = chat;
        this.f = s67Var;
        this.h = ai2VarArr;
    }
}
