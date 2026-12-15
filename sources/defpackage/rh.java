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
public final class rh implements ny7, dw2, vd, OnFailureListener, m79, kmb, ny6, lj0 {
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
        bm.f3(new fh7((vn6) this.a, qj0Var, list, (String) this.b, (TLRPC.TL_inputStorePaymentAuthCode) this.c, (TLRPC.TL_payments_canPurchaseStore) this.d, (hb5) this.e, (byte) 13));
    }

    @Override
    public final void b(qj0 qj0Var, List list) {
        bm.f3(new fh7((e7b) this.a, list, (zz4) this.b, (TLRPC.TL_inputStorePaymentStarsGift) this.c, (TL_stars.TL_starsGiftOption) this.d, qj0Var, (Activity) this.e, (byte) 19));
    }

    @Override
    public final void d(qj0 qj0Var) {
        Purchase purchase = (Purchase) this.a;
        ArrayList arrayList = (ArrayList) this.b;
        String str = (String) this.c;
        AtomicInteger atomicInteger = (AtomicInteger) this.d;
        ag7 ag7Var = (ag7) this.e;
        if (qj0Var.a == 0) {
            cg4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": OK");
            arrayList.add(str);
            if (atomicInteger.get() == arrayList.size()) {
                ag7Var.run();
                return;
            }
            return;
        }
        cg4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": " + qj0Var.a + " " + qj0Var.c);
        arrayList.add(null);
        if (atomicInteger.get() == arrayList.size()) {
            ag7Var.run();
        }
    }

    @Override
    public final void g(float f, Canvas canvas, RectF rectF, boolean z) {
        jv8 jv8Var = (jv8) this.a;
        RectF rectF2 = (RectF) this.b;
        o49 o49Var = (o49) this.c;
        RectF rectF3 = (RectF) this.d;
        o49 o49Var2 = (o49) this.e;
        RectF rectF4 = o49Var.m;
        rectF2.set(rectF4);
        RectF rectF5 = o49Var2.m;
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
        ((lz8) jv8Var.b).a(canvas, o49Var, o49Var2);
        rectF4.set(rectF2);
        rectF5.set(rectF3);
    }

    @Override
    public final void i(String str, ArrayList arrayList) {
        TLRPC.TL_availableReaction tL_availableReaction;
        naa naaVar = (naa) this.a;
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        Runnable runnable = (Runnable) this.e;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (((my6) arrayList.get(i)).a.startsWith("animated_")) {
                    linkedHashSet.add(Long.valueOf(Long.parseLong(((my6) arrayList.get(i)).a.substring(9))));
                } else {
                    int i2 = naaVar.a0;
                    if ((i2 == 1 || i2 == 11 || i2 == 2) && (tL_availableReaction = (TLRPC.TL_availableReaction) hashMap.get(((my6) arrayList.get(i)).a)) != null) {
                        arrayList2.add(yd9.c(tL_availableReaction));
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override
    public final void k(py7 py7Var, int i) {
        dk.c((o61) this.a, (py7) this.b, (py7) this.c, (py7) this.d, (py7) this.e);
    }

    @Override
    public final void o(de deVar, int i) {
        hz0 hz0Var = (hz0) this.a;
        ((boolean[]) this.b)[0] = true;
        hz0Var.h(hz0Var.x, (gz0) this.c, true);
        ((zmc) this.d).a(Boolean.TRUE);
        ((de[]) this.e)[0].dismiss();
    }

    @Override
    public final void onFailure(Exception exc) {
        rz4 rz4Var = (rz4) this.a;
        nz4 nz4Var = (nz4) this.b;
        a53 a53Var = (a53) this.c;
        Executor executor = (Executor) this.d;
        CancellationSignal cancellationSignal = (CancellationSignal) this.e;
        exc.getClass();
        CredentialProviderPlayServicesImpl.Companion.getClass();
        rz4Var.getClass();
        for (d53 d53Var : rz4Var.a) {
        }
        Log.w("GetCredentialController", "Pre-u credman get flow failed; retrying with gis flow");
        new i53(nz4Var.e).g(rz4Var, cancellationSignal, executor, a53Var);
    }
}
