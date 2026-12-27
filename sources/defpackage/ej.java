package defpackage;

import android.app.Activity;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class ej implements ve, vf9, uk0 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public ej(vk0 vk0Var, Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, lrf lrfVar) {
        this.a = (byte) 1;
        this.c = vk0Var;
        this.d = activity;
        this.b = k5Var;
        this.e = inputStorePaymentPurpose;
        this.f = list;
        this.h = lrfVar;
    }

    @Override
    public final void a(defpackage.yk0 r14, java.util.List r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ej.a(yk0, java.util.List):void");
    }

    @Override
    public final void b(yk0 yk0Var, List list) {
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
                t59 a = ((w59) list.get(0)).a();
                tL_inputStorePaymentPremiumGiftCode.currency = a.c;
                tL_inputStorePaymentPremiumGiftCode.amount = (long) (Math.pow(10.0d, vk0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (a.b / 1000000.0d));
                ?? tLMethod = new TLMethod();
                tLMethod.purpose = tL_inputStorePaymentPremiumGiftCode;
                ((ConnectionsManager) obj4).sendRequest(tLMethod, new hq0((qhe) obj3, list, yk0Var, (qhe) obj2, (e) obj, tL_inputStorePaymentPremiumGiftCode, (byte) 1));
                return;
            default:
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj6;
                t59 a2 = ((w59) list.get(0)).a();
                tL_inputStorePaymentPremiumGiveaway.currency = a2.c;
                tL_inputStorePaymentPremiumGiveaway.amount = (long) (Math.pow(10.0d, vk0.h().g(((TLRPC.TL_premiumGiftCodeOption) obj5).currency)) * (a2.b / 1000000.0d));
                ?? tLMethod2 = new TLMethod();
                tLMethod2.purpose = tL_inputStorePaymentPremiumGiveaway;
                ((ConnectionsManager) obj4).sendRequest(tLMethod2, new hq0((oq0) obj3, list, yk0Var, (oq0) obj2, (e) obj, tL_inputStorePaymentPremiumGiveaway, (byte) 0));
                return;
        }
    }

    @Override
    public final void o(df dfVar, int i) {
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
                rx1 rx1Var = (rx1) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                vh7 vh7Var = (vh7) obj2;
                al2[] al2VarArr = (al2[]) obj;
                if (user != null) {
                    at7 b0 = at7.b0(k5Var.a);
                    b0.a.b(new er7(b0, rx1Var.a(), user.id, (byte) 3));
                } else {
                    at7 b02 = at7.b0(k5Var.a);
                    b02.a.b(new er7(b02, rx1Var.a(), -chat.id, (byte) 3));
                }
                ?? tLMethod = new TLMethod();
                tLMethod.msg_id = vh7Var.i1();
                tLMethod.delete_message = true;
                tLMethod.delete_history = true;
                if (al2VarArr[0].b()) {
                    tLMethod.report_spam = true;
                    if (rx1Var.getParentActivity() != null) {
                        rx1Var.o6();
                        UndoView undoView = rx1Var.R3;
                        if (undoView != null) {
                            undoView.j(74, 0L, null);
                        }
                    }
                }
                ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod, new sg(k5Var, (byte) 0));
                return;
            default:
                ch8 ch8Var = (ch8) obj6;
                rh8 rh8Var = ch8Var.a;
                rh8Var.c0[0].setText((String) obj5);
                rh8Var.c0[1].setText((String) obj4);
                rh8Var.c0[2].setText((String) obj3);
                rh8Var.Y1(true, true);
                ch8Var.c((s28) obj2, (us4) obj);
                return;
        }
    }

    public ej(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public ej(TLRPC.User user, k5 k5Var, rx1 rx1Var, TLRPC.Chat chat, vh7 vh7Var, al2[] al2VarArr, krd krdVar) {
        this.a = (byte) 0;
        this.c = user;
        this.b = k5Var;
        this.d = rx1Var;
        this.e = chat;
        this.f = vh7Var;
        this.h = al2VarArr;
    }
}
