package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.android.billingclient.api.Purchase;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class rh implements zx7, tv2, vd, OnFailureListener, r69, tkb, ay6, kj0 {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public rh(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }

    @Override
    public final void a(pj0 pj0Var, List list) {
        bm.f3(new rg7((wm6) this.a, pj0Var, list, (String) this.b, (TLRPC.TL_inputStorePaymentAuthCode) this.c, (TLRPC.TL_payments_canPurchaseStore) this.d, (tb5) this.e, (byte) 13));
    }

    @Override
    public final void b(pj0 pj0Var, List list) {
        bm.f3(new rg7((s5b) this.a, list, (kz4) this.b, (TLRPC.TL_inputStorePaymentStarsGift) this.c, (TL_stars.TL_starsGiftOption) this.d, pj0Var, (Activity) this.e, (byte) 19));
    }

    @Override
    public final void c(float f, Canvas canvas, RectF rectF, boolean z) {
        tm4 tm4Var = (tm4) this.a;
        RectF rectF2 = (RectF) this.b;
        t39 t39Var = (t39) this.c;
        RectF rectF3 = (RectF) this.d;
        t39 t39Var2 = (t39) this.e;
        RectF rectF4 = t39Var.m;
        rectF2.set(rectF4);
        RectF rectF5 = t39Var2.m;
        rectF3.set(rectF5);
        rectF4.set(rectF);
        try {
            float width = rectF.width() / rectF2.width();
            float centerX = rectF.centerX() - ((((1.0f - f) * 2.0f) + width) * (rectF2.centerX() - rectF3.centerX()));
            float centerY = rectF.centerY();
            float width2 = (rectF3.width() / 2.0f) * width;
            float height = (rectF3.height() / 2.0f) * width;
            rectF5.set(centerX - width2, centerY - height, centerX + width2, centerY + height);
        } catch (Exception unused) {
        }
        int i = ProfileStoriesView.t0;
        ((py8) tm4Var.b).a(canvas, t39Var, t39Var2);
        rectF4.set(rectF2);
        rectF5.set(rectF3);
    }

    @Override
    public final void e(pj0 pj0Var) {
        Purchase purchase = (Purchase) this.a;
        ArrayList arrayList = (ArrayList) this.b;
        String str = (String) this.c;
        AtomicInteger atomicInteger = (AtomicInteger) this.d;
        lf7 lf7Var = (lf7) this.e;
        if (pj0Var.a == 0) {
            mf4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": OK");
            arrayList.add(str);
            if (atomicInteger.get() == arrayList.size()) {
                lf7Var.run();
                return;
            }
            return;
        }
        mf4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": " + pj0Var.a + " " + pj0Var.c);
        arrayList.add(null);
        if (atomicInteger.get() == arrayList.size()) {
            lf7Var.run();
        }
    }

    @Override
    public final void h(String str, ArrayList arrayList) {
        TLRPC.TL_availableReaction tL_availableReaction;
        m9a m9aVar = (m9a) this.a;
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        Runnable runnable = (Runnable) this.e;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (((zx6) arrayList.get(i)).a.startsWith("animated_")) {
                    linkedHashSet.add(Long.valueOf(Long.parseLong(((zx6) arrayList.get(i)).a.substring(9))));
                } else {
                    int i2 = m9aVar.a0;
                    if ((i2 == 1 || i2 == 11 || i2 == 2) && (tL_availableReaction = (TLRPC.TL_availableReaction) hashMap.get(((zx6) arrayList.get(i)).a)) != null) {
                        arrayList2.add(bd9.c(tL_availableReaction));
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override
    public final void i(by7 by7Var, int i) {
        dk.c((l61) this.a, (by7) this.b, (by7) this.c, (by7) this.d, (by7) this.e);
    }

    @Override
    public final void m(de deVar, int i) {
        hz0 hz0Var = (hz0) this.a;
        ((boolean[]) this.b)[0] = true;
        hz0Var.h(hz0Var.x, (gz0) this.c, true);
        ((glc) this.d).a(Boolean.TRUE);
        ((de[]) this.e)[0].dismiss();
    }

    @Override
    public final void onFailure(Exception exc) {
        cz4 cz4Var = (cz4) this.a;
        yy4 yy4Var = (yy4) this.b;
        p43 p43Var = (p43) this.c;
        Executor executor = (Executor) this.d;
        CancellationSignal cancellationSignal = (CancellationSignal) this.e;
        exc.getClass();
        CredentialProviderPlayServicesImpl.Companion.getClass();
        cz4Var.getClass();
        for (r43 r43Var : cz4Var.a) {
        }
        Log.w("GetCredentialController", "Pre-u credman get flow failed; retrying with gis flow");
        new w43(yy4Var.e).g(cz4Var, cancellationSignal, executor, p43Var);
    }
}
