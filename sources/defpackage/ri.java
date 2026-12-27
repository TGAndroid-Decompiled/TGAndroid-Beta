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
public final class ri implements a68, ey2, ve, OnFailureListener, vf9, yvb, n57, uk0 {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ri(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }

    @Override
    public final void a(yk0 yk0Var, List list) {
        an.h3(new bo7((hu6) this.a, yk0Var, list, (String) this.b, (TLRPC.TL_inputStorePaymentAuthCode) this.c, (tcd) this.d, (oi5) this.e, (byte) 13));
    }

    @Override
    public final void b(yk0 yk0Var, List list) {
        an.h3(new bo7((sgb) this.a, list, (b55) this.b, (TLRPC.TL_inputStorePaymentStarsGift) this.c, (TL_stars.TL_starsGiftOption) this.d, yk0Var, (Activity) this.e, (byte) 18));
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        TLRPC.TL_availableReaction tL_availableReaction;
        pja pjaVar = (pja) this.a;
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        Runnable runnable = (Runnable) this.e;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (((m57) arrayList.get(i)).a.startsWith("animated_")) {
                    linkedHashSet.add(Long.valueOf(Long.parseLong(((m57) arrayList.get(i)).a.substring(9))));
                } else {
                    int i2 = pjaVar.d0;
                    if ((i2 == 1 || i2 == 11 || i2 == 2) && (tL_availableReaction = (TLRPC.TL_availableReaction) hashMap.get(((m57) arrayList.get(i)).a)) != null) {
                        arrayList2.add(jm9.c(tL_availableReaction));
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override
    public final void e(yk0 yk0Var) {
        Purchase purchase = (Purchase) this.a;
        ArrayList arrayList = (ArrayList) this.b;
        String str = (String) this.c;
        AtomicInteger atomicInteger = (AtomicInteger) this.d;
        ul7 ul7Var = (ul7) this.e;
        if (yk0Var.a == 0) {
            mk4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": OK");
            arrayList.add(str);
            if (atomicInteger.get() == arrayList.size()) {
                ul7Var.run();
                return;
            }
            return;
        }
        mk4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": " + yk0Var.a + " " + yk0Var.c);
        arrayList.add(null);
        if (atomicInteger.get() == arrayList.size()) {
            ul7Var.run();
        }
    }

    @Override
    public final void f(c68 c68Var, int i) {
        dl.c((z71) this.a, (c68) this.b, (c68) this.c, (c68) this.d, (c68) this.e);
    }

    @Override
    public final void l(float f, Canvas canvas, RectF rectF, boolean z) {
        c89 c89Var = (c89) this.a;
        RectF rectF2 = (RectF) this.b;
        vc9 vc9Var = (vc9) this.c;
        RectF rectF3 = (RectF) this.d;
        vc9 vc9Var2 = (vc9) this.e;
        RectF rectF4 = vc9Var.m;
        rectF2.set(rectF4);
        RectF rectF5 = vc9Var2.m;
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
        ((q79) c89Var.b).a(canvas, vc9Var, vc9Var2);
        rectF4.set(rectF2);
        rectF5.set(rectF3);
    }

    @Override
    public final void o(df dfVar, int i) {
        p01 p01Var = (p01) this.a;
        ((boolean[]) this.b)[0] = true;
        p01Var.h(p01Var.x, (o01) this.c, true);
        ((qhe) this.d).a(Boolean.TRUE);
        ((df[]) this.e)[0].dismiss();
    }

    @Override
    public final void onFailure(Exception exc) {
        t45 t45Var = (t45) this.a;
        p45 p45Var = (p45) this.b;
        a73 a73Var = (a73) this.c;
        Executor executor = (Executor) this.d;
        CancellationSignal cancellationSignal = (CancellationSignal) this.e;
        exc.getClass();
        CredentialProviderPlayServicesImpl.Companion.getClass();
        t45Var.getClass();
        for (c73 c73Var : t45Var.a) {
        }
        Log.w("GetCredentialController", "Pre-u credman get flow failed; retrying with gis flow");
        new h73(p45Var.e).g(t45Var, cancellationSignal, executor, a73Var);
    }
}
