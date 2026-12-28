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
public final class qi implements uy7, mv2, re, OnFailureListener, v69, kkb, py6, bk0 {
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
        nm.h3(new xg7((zn6) this.a, fk0Var, list, (String) this.b, (n8c) this.c, (r4e) this.d, (ke5) this.e, (byte) 13));
    }

    @Override
    public final void b(fk0 fk0Var) {
        Purchase purchase = (Purchase) this.a;
        ArrayList arrayList = (ArrayList) this.b;
        String str = (String) this.c;
        AtomicInteger atomicInteger = (AtomicInteger) this.d;
        jf7 jf7Var = (jf7) this.e;
        if (fk0Var.a == 0) {
            tg4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": OK");
            arrayList.add(str);
            if (atomicInteger.get() == arrayList.size()) {
                jf7Var.run();
                return;
            }
            return;
        }
        tg4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": " + fk0Var.a + " " + fk0Var.c);
        arrayList.add(null);
        if (atomicInteger.get() == arrayList.size()) {
            jf7Var.run();
        }
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        dqb dqbVar;
        v9a v9aVar = (v9a) this.a;
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        Runnable runnable = (Runnable) this.e;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (((oy6) arrayList.get(i)).a.startsWith("animated_")) {
                    linkedHashSet.add(Long.valueOf(Long.parseLong(((oy6) arrayList.get(i)).a.substring(9))));
                } else {
                    int i2 = v9aVar.d0;
                    if ((i2 == 1 || i2 == 11 || i2 == 2) && (dqbVar = (dqb) hashMap.get(((oy6) arrayList.get(i)).a)) != null) {
                        arrayList2.add(id9.b(dqbVar));
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override
    public final void e(fk0 fk0Var, List list) {
        nm.h3(new xg7((o5b) this.a, list, (a15) this.b, (s8c) this.c, (lqc) this.d, fk0Var, (Activity) this.e, (byte) 17));
    }

    @Override
    public final void f(wy7 wy7Var, int i) {
        qk.c((v61) this.a, (wy7) this.b, (wy7) this.c, (wy7) this.d, (wy7) this.e);
    }

    @Override
    public final void k(float f, Canvas canvas, RectF rectF, boolean z) {
        p77 p77Var = (p77) this.a;
        RectF rectF2 = (RectF) this.b;
        z39 z39Var = (z39) this.c;
        RectF rectF3 = (RectF) this.d;
        z39 z39Var2 = (z39) this.e;
        RectF rectF4 = z39Var.m;
        rectF2.set(rectF4);
        RectF rectF5 = z39Var2.m;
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
        ((az8) p77Var.b).a(canvas, z39Var, z39Var2);
        rectF4.set(rectF2);
        rectF5.set(rectF3);
    }

    @Override
    public final void onFailure(Exception exc) {
        s05 s05Var = (s05) this.a;
        o05 o05Var = (o05) this.b;
        c43 c43Var = (c43) this.c;
        Executor executor = (Executor) this.d;
        CancellationSignal cancellationSignal = (CancellationSignal) this.e;
        exc.getClass();
        CredentialProviderPlayServicesImpl.Companion.getClass();
        s05Var.getClass();
        for (f43 f43Var : s05Var.a) {
        }
        Log.w("GetCredentialController", "Pre-u credman get flow failed; retrying with gis flow");
        new k43(o05Var.e).g(s05Var, cancellationSignal, executor, c43Var);
    }

    @Override
    public final void u(ze zeVar, int i) {
        oz0 oz0Var = (oz0) this.a;
        ((boolean[]) this.b)[0] = true;
        oz0Var.h(oz0Var.x, (nz0) this.c, true);
        ((d8f) this.d).a(Boolean.TRUE);
        ((ze[]) this.e)[0].dismiss();
    }
}
