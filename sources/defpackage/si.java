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
import org.telegram.ui.Stories.ProfileStoriesView;
public final class si implements tv7, yt2, te, OnFailureListener, f39, yeb, zv6, vj0 {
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
    public final void a(zj0 zj0Var, List list) {
        pm.h3(new yd7((dl6) this.a, zj0Var, list, (String) this.b, (i7c) this.c, (pge) this.d, (tb5) this.e, (byte) 13));
    }

    @Override
    public final void b(zj0 zj0Var) {
        Purchase purchase = (Purchase) this.a;
        ArrayList arrayList = (ArrayList) this.b;
        String str = (String) this.c;
        AtomicInteger atomicInteger = (AtomicInteger) this.d;
        vb7 vb7Var = (vb7) this.e;
        if (zj0Var.a == 0) {
            qe4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": OK");
            arrayList.add(str);
            if (atomicInteger.get() == arrayList.size()) {
                vb7Var.run();
                return;
            }
            return;
        }
        qe4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": " + zj0Var.a + " " + zj0Var.c);
        arrayList.add(null);
        if (atomicInteger.get() == arrayList.size()) {
            vb7Var.run();
        }
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        blb blbVar;
        q5a q5aVar = (q5a) this.a;
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        Runnable runnable = (Runnable) this.e;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (((yv6) arrayList.get(i)).a.startsWith("animated_")) {
                    linkedHashSet.add(Long.valueOf(Long.parseLong(((yv6) arrayList.get(i)).a.substring(9))));
                } else {
                    int i2 = q5aVar.d0;
                    if ((i2 == 1 || i2 == 11 || i2 == 2) && (blbVar = (blb) hashMap.get(((yv6) arrayList.get(i)).a)) != null) {
                        arrayList2.add(p99.b(blbVar));
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override
    public final void d(zj0 zj0Var, List list) {
        pm.h3(new yd7((l0b) this.a, list, (ly4) this.b, (n7c) this.c, (ayc) this.d, zj0Var, (Activity) this.e, (byte) 17));
    }

    @Override
    public final void f(vv7 vv7Var, int i) {
        sk.c((k61) this.a, (vv7) this.b, (vv7) this.c, (vv7) this.d, (vv7) this.e);
    }

    @Override
    public final void k(float f, Canvas canvas, RectF rectF, boolean z) {
        g88 g88Var = (g88) this.a;
        RectF rectF2 = (RectF) this.b;
        l09 l09Var = (l09) this.c;
        RectF rectF3 = (RectF) this.d;
        l09 l09Var2 = (l09) this.e;
        RectF rectF4 = l09Var.m;
        rectF2.set(rectF4);
        RectF rectF5 = l09Var2.m;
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
        ((qv8) g88Var.b).a(canvas, l09Var, l09Var2);
        rectF4.set(rectF2);
        rectF5.set(rectF3);
    }

    @Override
    public final void onFailure(Exception exc) {
        dy4 dy4Var = (dy4) this.a;
        zx4 zx4Var = (zx4) this.b;
        p23 p23Var = (p23) this.c;
        Executor executor = (Executor) this.d;
        CancellationSignal cancellationSignal = (CancellationSignal) this.e;
        exc.getClass();
        CredentialProviderPlayServicesImpl.Companion.getClass();
        dy4Var.getClass();
        for (r23 r23Var : dy4Var.a) {
        }
        Log.w("GetCredentialController", "Pre-u credman get flow failed; retrying with gis flow");
        new w23(zx4Var.e).g(dy4Var, cancellationSignal, executor, p23Var);
    }

    @Override
    public final void q(bf bfVar, int i) {
        dz0 dz0Var = (dz0) this.a;
        ((boolean[]) this.b)[0] = true;
        dz0Var.h(dz0Var.x, (cz0) this.c, true);
        ((yjf) this.d).a(Boolean.TRUE);
        ((bf[]) this.e)[0].dismiss();
    }
}
