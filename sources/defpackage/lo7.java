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
public final class lo7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public lo7(ch8 ch8Var, TLObject tLObject, String str, TLRPC.TL_secureRequiredType tL_secureRequiredType, dh8 dh8Var, TLRPC.TL_error tL_error, ct4 ct4Var) {
        this.a = (byte) 15;
        this.b = ch8Var;
        this.f = tLObject;
        this.h = str;
        this.c = tL_secureRequiredType;
        this.e = dh8Var;
        this.d = tL_error;
        this.n = ct4Var;
    }

    private final void a() {
        ygb ygbVar = (ygb) this.b;
        List list = (List) this.f;
        g55 g55Var = (g55) this.h;
        TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) this.c;
        TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) this.d;
        bl0 bl0Var = (bl0) this.e;
        Activity activity = (Activity) this.n;
        if (list.isEmpty()) {
            cn.g3(new mfb(g55Var, (byte) 0));
            return;
        }
        b69 b69Var = (b69) list.get(0);
        y59 a = b69Var.a();
        if (a == null) {
            cn.g3(new mfb(g55Var, (byte) 1));
            return;
        }
        tL_inputStorePaymentStarsGift.currency = a.c;
        tL_inputStorePaymentStarsGift.amount = (long) (Math.pow(10.0d, yk0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
        TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = new TLMethod_payments_canPurchaseStore();
        tLMethod_payments_canPurchaseStore.purpose = tL_inputStorePaymentStarsGift;
        ConnectionsManager.getInstance(ygbVar.a).sendRequest(tLMethod_payments_canPurchaseStore, new lq0(b69Var, bl0Var, (dyc) g55Var, activity, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGift, list, (byte) 5));
    }

    private final void b() {
        String str;
        ygb ygbVar = (ygb) this.b;
        TLObject tLObject = (TLObject) this.f;
        fi7 fi7Var = (fi7) this.h;
        TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) this.c;
        kyc kycVar = (kyc) this.e;
        d61 d61Var = (d61) this.n;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        if (tLObject instanceof TLRPC.TL_payments_paymentFormStars) {
            ygbVar.Y(fi7Var, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, kycVar);
            return;
        }
        kycVar.a(Boolean.FALSE);
        if (tL_error != null) {
            str = tL_error.text;
        } else {
            str = "FAILED_GETTING_FORM";
        }
        d61Var.Q(2131624012, 36, xo6.a0(null, null, 2131743324, str)).j();
    }

    private final void c() {
        ujb ujbVar = (ujb) this.b;
        qm6[] qm6VarArr = (qm6[]) this.f;
        int[] iArr = (int[]) this.h;
        RectF rectF = (RectF) this.c;
        View view = (View) this.d;
        qm9 qm9Var = (qm9) this.e;
        nm9 nm9Var = (nm9) this.n;
        if (ujbVar.m1) {
            qm6 qm6Var = qm6VarArr[0];
            if (qm6Var == null) {
                qm6Var = ujbVar.I1.c(ujbVar.J1);
                qm6VarArr[0] = qm6Var;
            }
            if (qm6Var != null) {
                qm6Var.setDrawStar(false);
                qm6Var.getLocationInWindow(iArr);
                TextView textView = qm6Var.I;
                pr2[] pr2VarArr = qm6Var.K;
                if (pr2VarArr[0] != null && textView.getLayout() != null) {
                    float x = textView.getX() + textView.getPaddingLeft() + pr2VarArr[0].r;
                    float y = textView.getY() + textView.getPaddingTop();
                    pr2 pr2Var = pr2VarArr[0];
                    float f = y + pr2Var.s;
                    rectF.set(x, f, pr2Var.c.getBounds().width() + x, pr2VarArr[0].c.getBounds().height() + f);
                }
                rectF.offset(iArr[0], iArr[1]);
                return;
            }
            return;
        }
        view.getLocationInWindow(iArr);
        rectF.set(cn.M(4.0f) + iArr[0] + qm9Var.b + nm9Var.w, ((nm9Var.A - cn.M(22.0f)) / 2.0f) + iArr[1] + qm9Var.c + nm9Var.x, cn.M(26.0f) + iArr[0] + qm9Var.b + nm9Var.w, ((cn.M(22.0f) + nm9Var.A) / 2.0f) + iArr[1] + qm9Var.c + nm9Var.x);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lo7.run():void");
    }

    public lo7(yx1 yx1Var, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, qp1 qp1Var, String str, ct1 ct1Var) {
        this.a = (byte) 6;
        this.b = yx1Var;
        this.d = tL_error;
        this.f = tLObject;
        this.h = tLObject2;
        this.c = qp1Var;
        this.e = str;
        this.n = ct1Var;
    }

    public lo7(ix1 ix1Var, ef efVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, fi7 fi7Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.b = ix1Var;
        this.c = efVar;
        this.f = tLObject;
        this.h = hashSet;
        this.e = tL_inputGroupCallInviteMessage;
        this.n = fi7Var;
        this.d = tL_error;
    }

    public lo7(ygb ygbVar, TLObject tLObject, fi7 fi7Var, TLRPC.InputInvoice inputInvoice, kyc kycVar, d61 d61Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 19;
        this.b = ygbVar;
        this.f = tLObject;
        this.h = fi7Var;
        this.c = inputInvoice;
        this.e = kycVar;
        this.n = d61Var;
        this.d = tL_error;
    }

    public lo7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.h = obj3;
        this.c = obj4;
        this.d = obj5;
        this.e = obj6;
        this.n = obj7;
    }

    public lo7(TLRPC.TL_error tL_error, kyc kycVar, TLObject tLObject, pq7 pq7Var, TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode, e eVar, kyc kycVar2, byte b) {
        this.a = b;
        this.d = tL_error;
        this.f = kycVar;
        this.h = tLObject;
        this.b = pq7Var;
        this.c = tL_inputInvoicePremiumGiftCode;
        this.e = eVar;
        this.n = kycVar2;
    }

    public lo7(LaunchActivity launchActivity, ef efVar, TLRPC.TL_error tL_error, String str, Bundle bundle, TLObject tLObject, TLMethod_account_sendConfirmPhoneCode tLMethod_account_sendConfirmPhoneCode) {
        this.a = (byte) 12;
        this.b = launchActivity;
        this.c = efVar;
        this.d = tL_error;
        this.f = str;
        this.h = bundle;
        this.e = tLObject;
        this.n = tLMethod_account_sendConfirmPhoneCode;
    }
}
