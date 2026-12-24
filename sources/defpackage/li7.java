package defpackage;

import android.app.Activity;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_account_sendConfirmPhoneCode;
import org.telegram.tlgen.TLMethod_payments_canPurchaseStore;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class li7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public li7(pa8 pa8Var, TLObject tLObject, String str, TLRPC.TL_secureRequiredType tL_secureRequiredType, qa8 qa8Var, TLRPC.TL_error tL_error, xq4 xq4Var) {
        this.a = (byte) 15;
        this.b = pa8Var;
        this.f = tLObject;
        this.h = str;
        this.c = tL_secureRequiredType;
        this.e = qa8Var;
        this.d = tL_error;
        this.n = xq4Var;
    }

    private final void a() {
        a9b a9bVar = (a9b) this.b;
        List list = (List) this.f;
        f05 f05Var = (f05) this.h;
        TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) this.c;
        TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) this.d;
        pj0 pj0Var = (pj0) this.e;
        Activity activity = (Activity) this.n;
        if (list.isEmpty()) {
            bm.g3(new p7b(f05Var, (byte) 0));
            return;
        }
        jz8 jz8Var = (jz8) list.get(0);
        gz8 a = jz8Var.a();
        if (a == null) {
            bm.g3(new p7b(f05Var, (byte) 1));
            return;
        }
        tL_inputStorePaymentStarsGift.currency = a.c;
        tL_inputStorePaymentStarsGift.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
        TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = new TLMethod_payments_canPurchaseStore();
        tLMethod_payments_canPurchaseStore.purpose = tL_inputStorePaymentStarsGift;
        ConnectionsManager.getInstance(a9bVar.a).sendRequest(tLMethod_payments_canPurchaseStore, new to0(jz8Var, pj0Var, (vpc) f05Var, activity, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGift, list, (byte) 5));
    }

    private final void b() {
        String str;
        a9b a9bVar = (a9b) this.b;
        TLObject tLObject = (TLObject) this.f;
        fc7 fc7Var = (fc7) this.h;
        TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) this.c;
        cqc cqcVar = (cqc) this.e;
        j41 j41Var = (j41) this.n;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        if (tLObject instanceof TLRPC.TL_payments_paymentFormStars) {
            a9bVar.Y(fc7Var, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, cqcVar);
            return;
        }
        cqcVar.a(Boolean.FALSE);
        if (tL_error != null) {
            str = tL_error.text;
        } else {
            str = "FAILED_GETTING_FORM";
        }
        j41Var.Q(2131624012, 36, wi6.a0(null, null, 2131743355, str)).j();
    }

    private final void c() {
        wbb wbbVar = (wbb) this.b;
        pg6[] pg6VarArr = (pg6[]) this.f;
        int[] iArr = (int[]) this.h;
        RectF rectF = (RectF) this.c;
        View view = (View) this.d;
        wf9 wf9Var = (wf9) this.e;
        tf9 tf9Var = (tf9) this.n;
        if (wbbVar.j1) {
            pg6 pg6Var = pg6VarArr[0];
            if (pg6Var == null) {
                pg6Var = wbbVar.F1.c(wbbVar.G1);
                pg6VarArr[0] = pg6Var;
            }
            if (pg6Var != null) {
                pg6Var.setDrawStar(false);
                pg6Var.getLocationInWindow(iArr);
                TextView textView = pg6Var.F;
                gp2[] gp2VarArr = pg6Var.H;
                if (gp2VarArr[0] != null && textView.getLayout() != null) {
                    float x = textView.getX() + textView.getPaddingLeft() + gp2VarArr[0].r;
                    float y = textView.getY() + textView.getPaddingTop();
                    gp2 gp2Var = gp2VarArr[0];
                    float f = y + gp2Var.s;
                    rectF.set(x, f, gp2Var.c.getBounds().width() + x, gp2VarArr[0].c.getBounds().height() + f);
                }
                rectF.offset(iArr[0], iArr[1]);
                return;
            }
            return;
        }
        view.getLocationInWindow(iArr);
        rectF.set(bm.M(4.0f) + iArr[0] + wf9Var.b + tf9Var.w, ((tf9Var.A - bm.M(22.0f)) / 2.0f) + iArr[1] + wf9Var.c + tf9Var.x, bm.M(26.0f) + iArr[0] + wf9Var.b + tf9Var.w, ((bm.M(22.0f) + tf9Var.A) / 2.0f) + iArr[1] + wf9Var.c + tf9Var.x);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.li7.run():void");
    }

    public li7(zv1 zv1Var, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, tn1 tn1Var, String str, er1 er1Var) {
        this.a = (byte) 6;
        this.b = zv1Var;
        this.d = tL_error;
        this.f = tLObject;
        this.h = tLObject2;
        this.c = tn1Var;
        this.e = str;
        this.n = er1Var;
    }

    public li7(jv1 jv1Var, de deVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, fc7 fc7Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.b = jv1Var;
        this.c = deVar;
        this.f = tLObject;
        this.h = hashSet;
        this.e = tL_inputGroupCallInviteMessage;
        this.n = fc7Var;
        this.d = tL_error;
    }

    public li7(a9b a9bVar, TLObject tLObject, fc7 fc7Var, TLRPC.InputInvoice inputInvoice, cqc cqcVar, j41 j41Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 19;
        this.b = a9bVar;
        this.f = tLObject;
        this.h = fc7Var;
        this.c = inputInvoice;
        this.e = cqcVar;
        this.n = j41Var;
        this.d = tL_error;
    }

    public li7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.h = obj3;
        this.c = obj4;
        this.d = obj5;
        this.e = obj6;
        this.n = obj7;
    }

    public li7(TLRPC.TL_error tL_error, cqc cqcVar, TLObject tLObject, pk7 pk7Var, TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode, e eVar, cqc cqcVar2, byte b) {
        this.a = b;
        this.d = tL_error;
        this.f = cqcVar;
        this.h = tLObject;
        this.b = pk7Var;
        this.c = tL_inputInvoicePremiumGiftCode;
        this.e = eVar;
        this.n = cqcVar2;
    }

    public li7(LaunchActivity launchActivity, de deVar, TLRPC.TL_error tL_error, String str, Bundle bundle, TLObject tLObject, TLMethod_account_sendConfirmPhoneCode tLMethod_account_sendConfirmPhoneCode) {
        this.a = (byte) 12;
        this.b = launchActivity;
        this.c = deVar;
        this.d = tL_error;
        this.f = str;
        this.h = bundle;
        this.e = tLObject;
        this.n = tLMethod_account_sendConfirmPhoneCode;
    }
}
