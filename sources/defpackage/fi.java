package defpackage;

import android.app.Activity;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class fi implements wd, ge9, xj0 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public fi(yj0 yj0Var, Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, p5e p5eVar) {
        this.a = (byte) 1;
        this.c = yj0Var;
        this.d = activity;
        this.b = k5Var;
        this.e = inputStorePaymentPurpose;
        this.f = list;
        this.h = p5eVar;
    }

    @Override
    public final void a(defpackage.bk0 r14, java.util.List r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fi.a(bk0, java.util.List):void");
    }

    @Override
    public final void b(bk0 bk0Var, List list) {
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
                j49 a = ((n49) list.get(0)).a();
                tL_inputStorePaymentPremiumGiftCode.currency = a.c;
                tL_inputStorePaymentPremiumGiftCode.amount = (long) (Math.pow(10.0d, yj0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (a.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentPremiumGiftCode;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore, new lp0((yvc) obj3, list, bk0Var, (yvc) obj2, (e) obj, tL_inputStorePaymentPremiumGiftCode, (byte) 1));
                return;
            default:
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj6;
                j49 a2 = ((n49) list.get(0)).a();
                tL_inputStorePaymentPremiumGiveaway.currency = a2.c;
                tL_inputStorePaymentPremiumGiveaway.amount = (long) (Math.pow(10.0d, yj0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (a2.b / 1000000.0d));
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore2 = new TLRPC.TL_payments_canPurchaseStore();
                tL_payments_canPurchaseStore2.purpose = tL_inputStorePaymentPremiumGiveaway;
                ((ConnectionsManager) obj4).sendRequest(tL_payments_canPurchaseStore2, new lp0((sp0) obj3, list, bk0Var, (sp0) obj2, (e) obj, tL_inputStorePaymentPremiumGiveaway, (byte) 0));
                return;
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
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
                zw1 zw1Var = (zw1) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                ug7 ug7Var = (ug7) obj2;
                gk2[] gk2VarArr = (gk2[]) obj;
                if (user != null) {
                    sr7 a0 = sr7.a0(k5Var.a);
                    a0.a.b(new xp7(a0, zw1Var.a(), user.id, (byte) 3));
                } else {
                    sr7 a02 = sr7.a0(k5Var.a);
                    a02.a.b(new xp7(a02, zw1Var.a(), -chat.id, (byte) 3));
                }
                TLRPC.TL_contacts_blockFromReplies tL_contacts_blockFromReplies = new TLRPC.TL_contacts_blockFromReplies();
                tL_contacts_blockFromReplies.msg_id = ug7Var.f1();
                tL_contacts_blockFromReplies.delete_message = true;
                tL_contacts_blockFromReplies.delete_history = true;
                if (gk2VarArr[0].b()) {
                    tL_contacts_blockFromReplies.report_spam = true;
                    if (zw1Var.getParentActivity() != null) {
                        zw1Var.o6();
                        UndoView undoView = zw1Var.Q3;
                        if (undoView != null) {
                            undoView.j(74, 0L, null);
                        }
                    }
                }
                ConnectionsManager.getInstance(k5Var.a).sendRequest(tL_contacts_blockFromReplies, new uf(k5Var, (byte) 0));
                return;
            default:
                vf8 vf8Var = (vf8) obj6;
                lg8 lg8Var = vf8Var.a;
                lg8Var.c0[0].setText((String) obj5);
                lg8Var.c0[1].setText((String) obj4);
                lg8Var.c0[2].setText((String) obj3);
                lg8Var.Y1(true, true);
                vf8Var.c((p88) obj2, (lu4) obj);
                return;
        }
    }

    public fi(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public fi(TLRPC.User user, k5 k5Var, zw1 zw1Var, TLRPC.Chat chat, ug7 ug7Var, gk2[] gk2VarArr, f6c f6cVar) {
        this.a = (byte) 0;
        this.c = user;
        this.b = k5Var;
        this.d = zw1Var;
        this.e = chat;
        this.f = ug7Var;
        this.h = gk2VarArr;
    }
}
