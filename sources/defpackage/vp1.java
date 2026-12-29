package defpackage;

import android.app.Activity;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LocalTranslate.LocalTranslate;
public final class vp1 implements d66, tm7 {
    public final String a;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public vp1(yv1 yv1Var, String[] strArr, String str, String str2, boolean z, boolean z2, a8 a8Var, AtomicBoolean atomicBoolean, AtomicReference atomicReference) {
        this.d = yv1Var;
        this.e = strArr;
        this.a = str;
        this.f = str2;
        this.b = z;
        this.c = z2;
        this.h = a8Var;
        this.n = atomicBoolean;
        this.r = atomicReference;
    }

    @Override
    public final void a(String str) {
        bxb bxbVar;
        boolean z;
        yv1 yv1Var = (yv1) this.d;
        String[] strArr = (String[]) this.e;
        String str2 = (String) this.f;
        a8 a8Var = (a8) this.h;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.n;
        AtomicReference atomicReference = (AtomicReference) this.r;
        strArr[0] = str;
        if (str != null) {
            String str3 = this.a;
            if ((!str.equals(str3) || !strArr[0].equals(str2) || strArr[0].equals("und")) && (((this.b && !zn9.k0().contains(strArr[0])) || ((((bxbVar = yv1Var.e) != null && (bxbVar.has_link || qe2.t0(bxbVar))) || yv1Var.A5.k.fwd_from != null) && ("uk".equals(strArr[0]) || "ru".equals(strArr[0])))) && (!(z = this.c) || LocalTranslate.i(strArr[0]) != null))) {
                a8Var.setVisibility(0);
                if (z) {
                    String str4 = strArr[0];
                    if (!str4.equals(str3)) {
                        str2 = str3;
                    }
                    yv1Var.ec(a8Var, str4, str2);
                }
            }
        }
        atomicBoolean.set(false);
        if (atomicReference.get() != null) {
            ((Runnable) atomicReference.get()).run();
            atomicReference.set(null);
        }
    }

    @Override
    public final void n(boolean z) {
        Activity activity = (Activity) this.d;
        bxb bxbVar = (bxb) this.e;
        k2d k2dVar = (k2d) this.f;
        g8c g8cVar = (g8c) this.h;
        e eVar = (e) this.n;
        j5 j5Var = (j5) this.r;
        String str = this.a;
        boolean z2 = this.b;
        boolean z3 = this.c;
        if (!z && str != null) {
            slf slfVar = new slf(activity, bxbVar, k2dVar, bxbVar, str, g8cVar, z2, z3, activity, eVar, j5Var);
            if (eVar != null) {
                eVar.showDialog(slfVar);
                return;
            }
            return;
        }
        ulf.b(k2dVar, bxbVar, str, g8cVar, !z, z2, z3, false, activity, eVar, j5Var, false, false, false);
    }

    public vp1(String str, Activity activity, bxb bxbVar, k2d k2dVar, g8c g8cVar, boolean z, boolean z2, e eVar, j5 j5Var) {
        this.a = str;
        this.d = activity;
        this.e = bxbVar;
        this.f = k2dVar;
        this.h = g8cVar;
        this.b = z;
        this.c = z2;
        this.n = eVar;
        this.r = j5Var;
    }
}
