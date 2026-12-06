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
public final class lh implements uw7, nv2, td, OnFailureListener, j59, xjb, vw6, fj0 {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public lh(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }

    @Override
    public final void a(kj0 kj0Var, List list) {
        ul.e3(new lf7((rl6) this.a, kj0Var, list, (String) this.b, (TLRPC.TL_inputStorePaymentAuthCode) this.c, (TLRPC.TL_payments_canPurchaseStore) this.d, (oa5) this.e, (byte) 13));
    }

    @Override
    public final void b(String str, ArrayList arrayList) {
        TLRPC.TL_availableReaction tL_availableReaction;
        r8a r8aVar = (r8a) this.a;
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        Runnable runnable = (Runnable) this.e;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (((uw6) arrayList.get(i)).a.startsWith("animated_")) {
                    linkedHashSet.add(Long.valueOf(Long.parseLong(((uw6) arrayList.get(i)).a.substring(9))));
                } else {
                    int i2 = r8aVar.a0;
                    if ((i2 == 1 || i2 == 11 || i2 == 2) && (tL_availableReaction = (TLRPC.TL_availableReaction) hashMap.get(((uw6) arrayList.get(i)).a)) != null) {
                        arrayList2.add(wb9.c(tL_availableReaction));
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override
    public final void c(float f, Canvas canvas, RectF rectF, boolean z) {
        cp8 cp8Var = (cp8) this.a;
        RectF rectF2 = (RectF) this.b;
        i29 i29Var = (i29) this.c;
        RectF rectF3 = (RectF) this.d;
        i29 i29Var2 = (i29) this.e;
        RectF rectF4 = i29Var.m;
        rectF2.set(rectF4);
        RectF rectF5 = i29Var2.m;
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
        ((jx8) cp8Var.b).a(canvas, i29Var, i29Var2);
        rectF4.set(rectF2);
        rectF5.set(rectF3);
    }

    @Override
    public final void e(kj0 kj0Var) {
        Purchase purchase = (Purchase) this.a;
        ArrayList arrayList = (ArrayList) this.b;
        String str = (String) this.c;
        AtomicInteger atomicInteger = (AtomicInteger) this.d;
        ge7 ge7Var = (ge7) this.e;
        if (kj0Var.a == 0) {
            if4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": OK");
            arrayList.add(str);
            if (atomicInteger.get() == arrayList.size()) {
                ge7Var.run();
                return;
            }
            return;
        }
        if4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": " + kj0Var.a + " " + kj0Var.c);
        arrayList.add(null);
        if (atomicInteger.get() == arrayList.size()) {
            ge7Var.run();
        }
    }

    @Override
    public final void g(kj0 kj0Var, List list) {
        ul.e3(new lf7((x4b) this.a, list, (gz4) this.b, (TLRPC.TL_inputStorePaymentStarsGift) this.c, (TL_stars.TL_starsGiftOption) this.d, kj0Var, (Activity) this.e, (byte) 19));
    }

    @Override
    public final void h(ww7 ww7Var, int i) {
        xj.c((g61) this.a, (ww7) this.b, (ww7) this.c, (ww7) this.d, (ww7) this.e);
    }

    @Override
    public final void onFailure(Exception exc) {
        yy4 yy4Var = (yy4) this.a;
        uy4 uy4Var = (uy4) this.b;
        j43 j43Var = (j43) this.c;
        Executor executor = (Executor) this.d;
        CancellationSignal cancellationSignal = (CancellationSignal) this.e;
        exc.getClass();
        CredentialProviderPlayServicesImpl.Companion.getClass();
        yy4Var.getClass();
        for (l43 l43Var : yy4Var.a) {
        }
        Log.w("GetCredentialController", "Pre-u credman get flow failed; retrying with gis flow");
        new q43(uy4Var.e).g(yy4Var, cancellationSignal, executor, j43Var);
    }

    @Override
    public final void r(wd wdVar, int i) {
        cz0 cz0Var = (cz0) this.a;
        ((boolean[]) this.b)[0] = true;
        cz0Var.h(cz0Var.x, (bz0) this.c, true);
        ((mkc) this.d).a(Boolean.TRUE);
        ((wd[]) this.e)[0].dismiss();
    }
}
