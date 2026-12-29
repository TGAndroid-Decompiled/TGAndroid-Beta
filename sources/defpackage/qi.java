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
public final class qi implements a08, nv2, re, OnFailureListener, o89, fmb, wz6, bk0 {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public qi(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }

    @Override
    public final void a(fk0 fk0Var, List list) {
        nm.h3(new di7((uo6) this.a, fk0Var, list, (String) this.b, (ebc) this.c, (o7e) this.d, (me5) this.e, (byte) 13));
    }

    @Override
    public final void b(fk0 fk0Var) {
        Purchase purchase = (Purchase) this.a;
        ArrayList arrayList = (ArrayList) this.b;
        String str = (String) this.c;
        AtomicInteger atomicInteger = (AtomicInteger) this.d;
        qg7 qg7Var = (qg7) this.e;
        if (fk0Var.a == 0) {
            ug4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": OK");
            arrayList.add(str);
            if (atomicInteger.get() == arrayList.size()) {
                qg7Var.run();
                return;
            }
            return;
        }
        ug4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": " + fk0Var.a + " " + fk0Var.c);
        arrayList.add(null);
        if (atomicInteger.get() == arrayList.size()) {
            qg7Var.run();
        }
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        lsb lsbVar;
        qba qbaVar = (qba) this.a;
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        Runnable runnable = (Runnable) this.e;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (((vz6) arrayList.get(i)).a.startsWith("animated_")) {
                    linkedHashSet.add(Long.valueOf(Long.parseLong(((vz6) arrayList.get(i)).a.substring(9))));
                } else {
                    int i2 = qbaVar.d0;
                    if ((i2 == 1 || i2 == 11 || i2 == 2) && (lsbVar = (lsb) hashMap.get(((vz6) arrayList.get(i)).a)) != null) {
                        arrayList2.add(af9.b(lsbVar));
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override
    public final void e(fk0 fk0Var, List list) {
        nm.h3(new di7((h7b) this.a, list, (b15) this.b, (jbc) this.c, (dtc) this.d, fk0Var, (Activity) this.e, (byte) 17));
    }

    @Override
    public final void f(c08 c08Var, int i) {
        qk.c((w61) this.a, (c08) this.b, (c08) this.c, (c08) this.d, (c08) this.e);
    }

    @Override
    public final void l(float f, Canvas canvas, RectF rectF, boolean z) {
        v87 v87Var = (v87) this.a;
        RectF rectF2 = (RectF) this.b;
        r59 r59Var = (r59) this.c;
        RectF rectF3 = (RectF) this.d;
        r59 r59Var2 = (r59) this.e;
        RectF rectF4 = r59Var.m;
        rectF2.set(rectF4);
        RectF rectF5 = r59Var2.m;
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
        ((r09) v87Var.b).a(canvas, r59Var, r59Var2);
        rectF4.set(rectF2);
        rectF5.set(rectF3);
    }

    @Override
    public final void onFailure(Exception exc) {
        t05 t05Var = (t05) this.a;
        p05 p05Var = (p05) this.b;
        d43 d43Var = (d43) this.c;
        Executor executor = (Executor) this.d;
        CancellationSignal cancellationSignal = (CancellationSignal) this.e;
        exc.getClass();
        CredentialProviderPlayServicesImpl.Companion.getClass();
        t05Var.getClass();
        for (g43 g43Var : t05Var.a) {
        }
        Log.w("GetCredentialController", "Pre-u credman get flow failed; retrying with gis flow");
        new l43(p05Var.e).g(t05Var, cancellationSignal, executor, d43Var);
    }

    @Override
    public final void u(ze zeVar, int i) {
        oz0 oz0Var = (oz0) this.a;
        ((boolean[]) this.b)[0] = true;
        oz0Var.h(oz0Var.x, (nz0) this.c, true);
        ((ubf) this.d).a(Boolean.TRUE);
        ((ze[]) this.e)[0].dismiss();
    }
}
