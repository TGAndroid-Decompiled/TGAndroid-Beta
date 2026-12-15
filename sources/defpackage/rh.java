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
public final class rh implements jy7, dw2, vd, OnFailureListener, i79, amb, jy6, lj0 {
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
    public final void a(qj0 qj0Var, List list) {
        bm.f3(new bh7((sn6) this.a, qj0Var, list, (String) this.b, (TLRPC.TL_inputStorePaymentAuthCode) this.c, (TLRPC.TL_payments_canPurchaseStore) this.d, (eb5) this.e, (byte) 13));
    }

    @Override
    public final void b(qj0 qj0Var, List list) {
        bm.f3(new bh7((a7b) this.a, list, (wz4) this.b, (TLRPC.TL_inputStorePaymentStarsGift) this.c, (TL_stars.TL_starsGiftOption) this.d, qj0Var, (Activity) this.e, (byte) 19));
    }

    @Override
    public final void d(qj0 qj0Var) {
        Purchase purchase = (Purchase) this.a;
        ArrayList arrayList = (ArrayList) this.b;
        String str = (String) this.c;
        AtomicInteger atomicInteger = (AtomicInteger) this.d;
        wf7 wf7Var = (wf7) this.e;
        if (qj0Var.a == 0) {
            zf4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": OK");
            arrayList.add(str);
            if (atomicInteger.get() == arrayList.size()) {
                wf7Var.run();
                return;
            }
            return;
        }
        zf4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": " + qj0Var.a + " " + qj0Var.c);
        arrayList.add(null);
        if (atomicInteger.get() == arrayList.size()) {
            wf7Var.run();
        }
    }

    @Override
    public final void g(float f, Canvas canvas, RectF rectF, boolean z) {
        fv8 fv8Var = (fv8) this.a;
        RectF rectF2 = (RectF) this.b;
        k49 k49Var = (k49) this.c;
        RectF rectF3 = (RectF) this.d;
        k49 k49Var2 = (k49) this.e;
        RectF rectF4 = k49Var.m;
        rectF2.set(rectF4);
        RectF rectF5 = k49Var2.m;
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
        ((gz8) fv8Var.b).a(canvas, k49Var, k49Var2);
        rectF4.set(rectF2);
        rectF5.set(rectF3);
    }

    @Override
    public final void i(String str, ArrayList arrayList) {
        TLRPC.TL_availableReaction tL_availableReaction;
        jaa jaaVar = (jaa) this.a;
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        Runnable runnable = (Runnable) this.e;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (((iy6) arrayList.get(i)).a.startsWith("animated_")) {
                    linkedHashSet.add(Long.valueOf(Long.parseLong(((iy6) arrayList.get(i)).a.substring(9))));
                } else {
                    int i2 = jaaVar.a0;
                    if ((i2 == 1 || i2 == 11 || i2 == 2) && (tL_availableReaction = (TLRPC.TL_availableReaction) hashMap.get(((iy6) arrayList.get(i)).a)) != null) {
                        arrayList2.add(ud9.c(tL_availableReaction));
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override
    public final void k(ly7 ly7Var, int i) {
        dk.c((o61) this.a, (ly7) this.b, (ly7) this.c, (ly7) this.d, (ly7) this.e);
    }

    @Override
    public final void o(de deVar, int i) {
        hz0 hz0Var = (hz0) this.a;
        ((boolean[]) this.b)[0] = true;
        hz0Var.h(hz0Var.x, (gz0) this.c, true);
        ((qmc) this.d).a(Boolean.TRUE);
        ((de[]) this.e)[0].dismiss();
    }

    @Override
    public final void onFailure(Exception exc) {
        oz4 oz4Var = (oz4) this.a;
        kz4 kz4Var = (kz4) this.b;
        a53 a53Var = (a53) this.c;
        Executor executor = (Executor) this.d;
        CancellationSignal cancellationSignal = (CancellationSignal) this.e;
        exc.getClass();
        CredentialProviderPlayServicesImpl.Companion.getClass();
        oz4Var.getClass();
        for (d53 d53Var : oz4Var.a) {
        }
        Log.w("GetCredentialController", "Pre-u credman get flow failed; retrying with gis flow");
        new i53(kz4Var.e).g(oz4Var, cancellationSignal, executor, a53Var);
    }
}
