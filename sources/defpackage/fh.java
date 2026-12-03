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
public final class fh implements dv7, kv2, nd, OnFailureListener, r39, bib, fw6, aj0 {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public fh(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }

    @Override
    public final void a(fj0 fj0Var, List list) {
        pl.e3(new we7((bl6) this.a, fj0Var, list, (String) this.b, (TLRPC.TL_inputStorePaymentAuthCode) this.c, (TLRPC.TL_payments_canPurchaseStore) this.d, (aa5) this.e, (byte) 13));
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
                if (((ew6) arrayList.get(i)).a.startsWith("animated_")) {
                    linkedHashSet.add(Long.valueOf(Long.parseLong(((ew6) arrayList.get(i)).a.substring(9))));
                } else {
                    int i2 = y6aVar.a0;
                    if ((i2 == 1 || i2 == 11 || i2 == 2) && (tL_availableReaction = (TLRPC.TL_availableReaction) hashMap.get(((ew6) arrayList.get(i)).a)) != null) {
                        arrayList2.add(ga9.c(tL_availableReaction));
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override
    public final void d(fj0 fj0Var) {
        Purchase purchase = (Purchase) this.a;
        ArrayList arrayList = (ArrayList) this.b;
        String str = (String) this.c;
        AtomicInteger atomicInteger = (AtomicInteger) this.d;
        yc7 yc7Var = (yc7) this.e;
        if (fj0Var.a == 0) {
            ve4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": OK");
            arrayList.add(str);
            if (atomicInteger.get() == arrayList.size()) {
                yc7Var.run();
                return;
            }
            return;
        }
        ve4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": " + fj0Var.a + " " + fj0Var.c);
        arrayList.add(null);
        if (atomicInteger.get() == arrayList.size()) {
            yc7Var.run();
        }
    }

    @Override
    public final void e(fv7 fv7Var, int i) {
        rj.c((b61) this.a, (fv7) this.b, (fv7) this.c, (fv7) this.d, (fv7) this.e);
    }

    @Override
    public final void f(fj0 fj0Var, List list) {
        pl.e3(new we7((c3b) this.a, list, (sy4) this.b, (TLRPC.TL_inputStorePaymentStarsGift) this.c, (TL_stars.TL_starsGiftOption) this.d, fj0Var, (Activity) this.e, (byte) 19));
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
    public final void n(qd qdVar, int i) {
        xy0 xy0Var = (xy0) this.a;
        ((boolean[]) this.b)[0] = true;
        xy0Var.h(xy0Var.x, (wy0) this.c, true);
        ((qic) this.d).a(Boolean.TRUE);
        ((qd[]) this.e)[0].dismiss();
    }

    @Override
    public final void onFailure(Exception exc) {
        ky4 ky4Var = (ky4) this.a;
        gy4 gy4Var = (gy4) this.b;
        f43 f43Var = (f43) this.c;
        Executor executor = (Executor) this.d;
        CancellationSignal cancellationSignal = (CancellationSignal) this.e;
        exc.getClass();
        CredentialProviderPlayServicesImpl.Companion.getClass();
        ky4Var.getClass();
        for (i43 i43Var : ky4Var.a) {
        }
        Log.w("GetCredentialController", "Pre-u credman get flow failed; retrying with gis flow");
        new n43(gy4Var.e).g(ky4Var, cancellationSignal, executor, f43Var);
    }
}
