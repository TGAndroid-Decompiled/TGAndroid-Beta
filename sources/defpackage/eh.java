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
public final class eh implements dv7, jv2, md, OnFailureListener, r39, bib, ew6, zi0 {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public eh(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }

    @Override
    public final void a(ej0 ej0Var, List list) {
        ol.d3(new ve7((al6) this.a, ej0Var, list, (String) this.b, (TLRPC.TL_inputStorePaymentAuthCode) this.c, (TLRPC.TL_payments_canPurchaseStore) this.d, (z95) this.e, (byte) 13));
    }

    @Override
    public final void b(String str, ArrayList arrayList) {
        TLRPC.TL_availableReaction tL_availableReaction;
        y6a y6aVar = (y6a) this.a;
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        Runnable runnable = (Runnable) this.e;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (((dw6) arrayList.get(i)).a.startsWith("animated_")) {
                    linkedHashSet.add(Long.valueOf(Long.parseLong(((dw6) arrayList.get(i)).a.substring(9))));
                } else {
                    int i2 = y6aVar.a0;
                    if ((i2 == 1 || i2 == 11 || i2 == 2) && (tL_availableReaction = (TLRPC.TL_availableReaction) hashMap.get(((dw6) arrayList.get(i)).a)) != null) {
                        arrayList2.add(fa9.c(tL_availableReaction));
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override
    public final void d(ej0 ej0Var) {
        Purchase purchase = (Purchase) this.a;
        ArrayList arrayList = (ArrayList) this.b;
        String str = (String) this.c;
        AtomicInteger atomicInteger = (AtomicInteger) this.d;
        cd7 cd7Var = (cd7) this.e;
        if (ej0Var.a == 0) {
            ve4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": OK");
            arrayList.add(str);
            if (atomicInteger.get() == arrayList.size()) {
                cd7Var.run();
                return;
            }
            return;
        }
        ve4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": " + ej0Var.a + " " + ej0Var.c);
        arrayList.add(null);
        if (atomicInteger.get() == arrayList.size()) {
            cd7Var.run();
        }
    }

    @Override
    public final void e(fv7 fv7Var, int i) {
        qj.c((a61) this.a, (fv7) this.b, (fv7) this.c, (fv7) this.d, (fv7) this.e);
    }

    @Override
    public final void f(ej0 ej0Var, List list) {
        ol.d3(new ve7((c3b) this.a, list, (ry4) this.b, (TLRPC.TL_inputStorePaymentStarsGift) this.c, (TL_stars.TL_starsGiftOption) this.d, ej0Var, (Activity) this.e, (byte) 19));
    }

    @Override
    public final void h(float f, Canvas canvas, RectF rectF, boolean z) {
        yt8 yt8Var = (yt8) this.a;
        RectF rectF2 = (RectF) this.b;
        s09 s09Var = (s09) this.c;
        RectF rectF3 = (RectF) this.d;
        s09 s09Var2 = (s09) this.e;
        RectF rectF4 = s09Var.m;
        rectF2.set(rectF4);
        RectF rectF5 = s09Var2.m;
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
        ((uv8) yt8Var.b).a(canvas, s09Var, s09Var2);
        rectF4.set(rectF2);
        rectF5.set(rectF3);
    }

    @Override
    public final void n(pd pdVar, int i) {
        wy0 wy0Var = (wy0) this.a;
        ((boolean[]) this.b)[0] = true;
        wy0Var.h(wy0Var.x, (vy0) this.c, true);
        ((qic) this.d).a(Boolean.TRUE);
        ((pd[]) this.e)[0].dismiss();
    }

    @Override
    public final void onFailure(Exception exc) {
        jy4 jy4Var = (jy4) this.a;
        fy4 fy4Var = (fy4) this.b;
        e43 e43Var = (e43) this.c;
        Executor executor = (Executor) this.d;
        CancellationSignal cancellationSignal = (CancellationSignal) this.e;
        exc.getClass();
        CredentialProviderPlayServicesImpl.Companion.getClass();
        jy4Var.getClass();
        for (h43 h43Var : jy4Var.a) {
        }
        Log.w("GetCredentialController", "Pre-u credman get flow failed; retrying with gis flow");
        new m43(fy4Var.e).g(jy4Var, cancellationSignal, executor, e43Var);
    }
}
