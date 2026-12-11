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
public final class qh implements mx7, rv2, ud, OnFailureListener, h69, okb, ox6, lj0 {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public qh(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }

    @Override
    public final void a(qj0 qj0Var, List list) {
        am.f3(new eg7((wm6) this.a, qj0Var, list, (String) this.b, (TLRPC.TL_inputStorePaymentAuthCode) this.c, (TLRPC.TL_payments_canPurchaseStore) this.d, (tb5) this.e, (byte) 13));
    }

    @Override
    public final void b(qj0 qj0Var, List list) {
        am.f3(new eg7((o5b) this.a, list, (iz4) this.b, (TLRPC.TL_inputStorePaymentStarsGift) this.c, (TL_stars.TL_starsGiftOption) this.d, qj0Var, (Activity) this.e, (byte) 19));
    }

    @Override
    public final void c(float f, Canvas canvas, RectF rectF, boolean z) {
        w64 w64Var = (w64) this.a;
        RectF rectF2 = (RectF) this.b;
        i39 i39Var = (i39) this.c;
        RectF rectF3 = (RectF) this.d;
        i39 i39Var2 = (i39) this.e;
        RectF rectF4 = i39Var.m;
        rectF2.set(rectF4);
        RectF rectF5 = i39Var2.m;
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
        ((gy8) w64Var.b).a(canvas, i39Var, i39Var2);
        rectF4.set(rectF2);
        rectF5.set(rectF3);
    }

    @Override
    public final void e(qj0 qj0Var) {
        Purchase purchase = (Purchase) this.a;
        ArrayList arrayList = (ArrayList) this.b;
        String str = (String) this.c;
        AtomicInteger atomicInteger = (AtomicInteger) this.d;
        ze7 ze7Var = (ze7) this.e;
        if (qj0Var.a == 0) {
            lf4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": OK");
            arrayList.add(str);
            if (atomicInteger.get() == arrayList.size()) {
                ze7Var.run();
                return;
            }
            return;
        }
        lf4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": " + qj0Var.a + " " + qj0Var.c);
        arrayList.add(null);
        if (atomicInteger.get() == arrayList.size()) {
            ze7Var.run();
        }
    }

    @Override
    public final void h(String str, ArrayList arrayList) {
        TLRPC.TL_availableReaction tL_availableReaction;
        e9a e9aVar = (e9a) this.a;
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        Runnable runnable = (Runnable) this.e;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (((nx6) arrayList.get(i)).a.startsWith("animated_")) {
                    linkedHashSet.add(Long.valueOf(Long.parseLong(((nx6) arrayList.get(i)).a.substring(9))));
                } else {
                    int i2 = e9aVar.a0;
                    if ((i2 == 1 || i2 == 11 || i2 == 2) && (tL_availableReaction = (TLRPC.TL_availableReaction) hashMap.get(((nx6) arrayList.get(i)).a)) != null) {
                        arrayList2.add(sc9.c(tL_availableReaction));
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override
    public final void i(ox7 ox7Var, int i) {
        ck.c((l61) this.a, (ox7) this.b, (ox7) this.c, (ox7) this.d, (ox7) this.e);
    }

    @Override
    public final void onFailure(Exception exc) {
        az4 az4Var = (az4) this.a;
        wy4 wy4Var = (wy4) this.b;
        n43 n43Var = (n43) this.c;
        Executor executor = (Executor) this.d;
        CancellationSignal cancellationSignal = (CancellationSignal) this.e;
        exc.getClass();
        CredentialProviderPlayServicesImpl.Companion.getClass();
        az4Var.getClass();
        for (p43 p43Var : az4Var.a) {
        }
        Log.w("GetCredentialController", "Pre-u credman get flow failed; retrying with gis flow");
        new u43(wy4Var.e).g(az4Var, cancellationSignal, executor, n43Var);
    }

    @Override
    public final void p(ce ceVar, int i) {
        hz0 hz0Var = (hz0) this.a;
        ((boolean[]) this.b)[0] = true;
        hz0Var.h(hz0Var.x, (gz0) this.c, true);
        ((xkc) this.d).a(Boolean.TRUE);
        ((ce[]) this.e)[0].dismiss();
    }
}
