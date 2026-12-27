package defpackage;

import android.app.Activity;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class bo7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public bo7(xg8 xg8Var, TLObject tLObject, String str, e8c e8cVar, yg8 yg8Var, TLRPC.TL_error tL_error, us4 us4Var) {
        this.a = (byte) 15;
        this.b = xg8Var;
        this.f = tLObject;
        this.h = str;
        this.c = e8cVar;
        this.e = yg8Var;
        this.d = tL_error;
        this.n = us4Var;
    }

    private final void a() {
        sgb sgbVar = (sgb) this.b;
        List list = (List) this.f;
        b55 b55Var = (b55) this.h;
        TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) this.c;
        TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) this.d;
        yk0 yk0Var = (yk0) this.e;
        Activity activity = (Activity) this.n;
        if (list.isEmpty()) {
            an.h3(new gfb(b55Var, (byte) 0));
            return;
        }
        w59 w59Var = (w59) list.get(0);
        t59 a = w59Var.a();
        if (a == null) {
            an.h3(new gfb(b55Var, (byte) 1));
            return;
        }
        tL_inputStorePaymentStarsGift.currency = a.c;
        tL_inputStorePaymentStarsGift.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
        ?? tLMethod = new TLMethod();
        tLMethod.purpose = tL_inputStorePaymentStarsGift;
        ConnectionsManager.getInstance(sgbVar.a).sendRequest(tLMethod, new hq0(w59Var, yk0Var, (jhe) b55Var, activity, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGift, list, (byte) 5));
    }

    private final void b() {
        String str;
        sgb sgbVar = (sgb) this.b;
        TLObject tLObject = (TLObject) this.f;
        vh7 vh7Var = (vh7) this.h;
        TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) this.c;
        qhe qheVar = (qhe) this.e;
        x51 x51Var = (x51) this.n;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        if (tLObject instanceof TLRPC.TL_payments_paymentFormStars) {
            sgbVar.Y(vh7Var, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, qheVar);
            return;
        }
        qheVar.a(Boolean.FALSE);
        if (tL_error != null) {
            str = tL_error.text;
        } else {
            str = "FAILED_GETTING_FORM";
        }
        x51Var.Q(2131624012, 36, qo6.a0(null, null, 2131743327, str)).j();
    }

    private final void c() {
        njb njbVar = (njb) this.b;
        jm6[] jm6VarArr = (jm6[]) this.f;
        int[] iArr = (int[]) this.h;
        RectF rectF = (RectF) this.c;
        View view = (View) this.d;
        km9 km9Var = (km9) this.e;
        hm9 hm9Var = (hm9) this.n;
        if (njbVar.m1) {
            jm6 jm6Var = jm6VarArr[0];
            if (jm6Var == null) {
                jm6Var = njbVar.I1.c(njbVar.J1);
                jm6VarArr[0] = jm6Var;
            }
            if (jm6Var != null) {
                jm6Var.setDrawStar(false);
                jm6Var.getLocationInWindow(iArr);
                TextView textView = jm6Var.I;
                hr2[] hr2VarArr = jm6Var.K;
                if (hr2VarArr[0] != null && textView.getLayout() != null) {
                    float x = textView.getX() + textView.getPaddingLeft() + hr2VarArr[0].r;
                    float y = textView.getY() + textView.getPaddingTop();
                    hr2 hr2Var = hr2VarArr[0];
                    float f = y + hr2Var.s;
                    rectF.set(x, f, hr2Var.c.getBounds().width() + x, hr2VarArr[0].c.getBounds().height() + f);
                }
                rectF.offset(iArr[0], iArr[1]);
                return;
            }
            return;
        }
        view.getLocationInWindow(iArr);
        rectF.set(an.M(4.0f) + iArr[0] + km9Var.b + hm9Var.w, ((hm9Var.A - an.M(22.0f)) / 2.0f) + iArr[1] + km9Var.c + hm9Var.x, an.M(26.0f) + iArr[0] + km9Var.b + hm9Var.w, ((an.M(22.0f) + hm9Var.A) / 2.0f) + iArr[1] + km9Var.c + hm9Var.x);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bo7.run():void");
    }

    public bo7(rx1 rx1Var, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, kp1 kp1Var, String str, ws1 ws1Var) {
        this.a = (byte) 6;
        this.b = rx1Var;
        this.d = tL_error;
        this.f = tLObject;
        this.h = tLObject2;
        this.c = kp1Var;
        this.e = str;
        this.n = ws1Var;
    }

    public bo7(bx1 bx1Var, df dfVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, vh7 vh7Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.b = bx1Var;
        this.c = dfVar;
        this.f = tLObject;
        this.h = hashSet;
        this.e = tL_inputGroupCallInviteMessage;
        this.n = vh7Var;
        this.d = tL_error;
    }

    public bo7(sgb sgbVar, TLObject tLObject, vh7 vh7Var, TLRPC.InputInvoice inputInvoice, qhe qheVar, x51 x51Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 19;
        this.b = sgbVar;
        this.f = tLObject;
        this.h = vh7Var;
        this.c = inputInvoice;
        this.e = qheVar;
        this.n = x51Var;
        this.d = tL_error;
    }

    public bo7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.h = obj3;
        this.c = obj4;
        this.d = obj5;
        this.e = obj6;
        this.n = obj7;
    }

    public bo7(TLRPC.TL_error tL_error, qhe qheVar, TLObject tLObject, kq7 kq7Var, TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode, e eVar, qhe qheVar2, byte b) {
        this.a = b;
        this.d = tL_error;
        this.f = qheVar;
        this.h = tLObject;
        this.b = kq7Var;
        this.c = tL_inputInvoicePremiumGiftCode;
        this.e = eVar;
        this.n = qheVar2;
    }

    public bo7(LaunchActivity launchActivity, df dfVar, TLRPC.TL_error tL_error, String str, Bundle bundle, TLObject tLObject, cuc cucVar) {
        this.a = (byte) 12;
        this.b = launchActivity;
        this.c = dfVar;
        this.d = tL_error;
        this.f = str;
        this.h = bundle;
        this.e = tLObject;
        this.n = cucVar;
    }
}
