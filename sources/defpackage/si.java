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
import org.telegram.tlgen.TLMethod_payments_canPurchaseStore;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class si implements r58, ky2, we, OnFailureListener, ze9, hvb, f57, xk0 {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public si(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }

    @Override
    public final void a(bl0 bl0Var, List list) {
        cn.g3(new xn7((ku6) this.a, bl0Var, list, (String) this.b, (TLRPC.TL_inputStorePaymentAuthCode) this.c, (TLMethod_payments_canPurchaseStore) this.d, (ti5) this.e, (byte) 13));
    }

    @Override
    public final void b(bl0 bl0Var, List list) {
        cn.g3(new xn7((zfb) this.a, list, (e55) this.b, (TLRPC.TL_inputStorePaymentStarsGift) this.c, (TL_stars.TL_starsGiftOption) this.d, bl0Var, (Activity) this.e, (byte) 18));
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        TLRPC.TL_availableReaction tL_availableReaction;
        xia xiaVar = (xia) this.a;
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        Runnable runnable = (Runnable) this.e;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (((e57) arrayList.get(i)).a.startsWith("animated_")) {
                    linkedHashSet.add(Long.valueOf(Long.parseLong(((e57) arrayList.get(i)).a.substring(9))));
                } else {
                    int i2 = xiaVar.d0;
                    if ((i2 == 1 || i2 == 11 || i2 == 2) && (tL_availableReaction = (TLRPC.TL_availableReaction) hashMap.get(((e57) arrayList.get(i)).a)) != null) {
                        arrayList2.add(pl9.c(tL_availableReaction));
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override
    public final void d(bl0 bl0Var) {
        Purchase purchase = (Purchase) this.a;
        ArrayList arrayList = (ArrayList) this.b;
        String str = (String) this.c;
        AtomicInteger atomicInteger = (AtomicInteger) this.d;
        ol7 ol7Var = (ol7) this.e;
        if (bl0Var.a == 0) {
            rk4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": OK");
            arrayList.add(str);
            if (atomicInteger.get() == arrayList.size()) {
                ol7Var.run();
                return;
            }
            return;
        }
        rk4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": " + bl0Var.a + " " + bl0Var.c);
        arrayList.add(null);
        if (atomicInteger.get() == arrayList.size()) {
            ol7Var.run();
        }
    }

    @Override
    public final void g(t58 t58Var, int i) {
        el.c((d81) this.a, (t58) this.b, (t58) this.c, (t58) this.d, (t58) this.e);
    }

    @Override
    public final void j(float f, Canvas canvas, RectF rectF, boolean z) {
        dv8 dv8Var = (dv8) this.a;
        RectF rectF2 = (RectF) this.b;
        ac9 ac9Var = (ac9) this.c;
        RectF rectF3 = (RectF) this.d;
        ac9 ac9Var2 = (ac9) this.e;
        RectF rectF4 = ac9Var.m;
        rectF2.set(rectF4);
        RectF rectF5 = ac9Var2.m;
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
        int i = ProfileStoriesView.w0;
        ((w69) dv8Var.b).a(canvas, ac9Var, ac9Var2);
        rectF4.set(rectF2);
        rectF5.set(rectF3);
    }

    @Override
    public final void onFailure(Exception exc) {
        w45 w45Var = (w45) this.a;
        s45 s45Var = (s45) this.b;
        g73 g73Var = (g73) this.c;
        Executor executor = (Executor) this.d;
        CancellationSignal cancellationSignal = (CancellationSignal) this.e;
        exc.getClass();
        CredentialProviderPlayServicesImpl.Companion.getClass();
        w45Var.getClass();
        for (j73 j73Var : w45Var.a) {
        }
        Log.w("GetCredentialController", "Pre-u credman get flow failed; retrying with gis flow");
        new o73(s45Var.e).g(w45Var, cancellationSignal, executor, g73Var);
    }

    @Override
    public final void y(ef efVar, int i) {
        u01 u01Var = (u01) this.a;
        ((boolean[]) this.b)[0] = true;
        u01Var.h(u01Var.x, (t01) this.c, true);
        ((cxc) this.d).a(Boolean.TRUE);
        ((ef[]) this.e)[0].dismiss();
    }
}
