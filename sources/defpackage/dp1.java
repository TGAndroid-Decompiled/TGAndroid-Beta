package defpackage;

import android.app.Activity;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LocalTranslate.LocalTranslate;
public final class dp1 implements s26, ni7 {
    public final String a;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public dp1(wu1 wu1Var, String[] strArr, String str, String str2, boolean z, boolean z2, c8 c8Var, AtomicBoolean atomicBoolean, AtomicReference atomicReference) {
        this.d = wu1Var;
        this.e = strArr;
        this.a = str;
        this.f = str2;
        this.b = z;
        this.c = z2;
        this.h = c8Var;
        this.n = atomicBoolean;
        this.r = atomicReference;
    }

    @Override
    public final void a(String str) {
        iqb iqbVar;
        boolean z;
        wu1 wu1Var = (wu1) this.d;
        String[] strArr = (String[]) this.e;
        String str2 = (String) this.f;
        c8 c8Var = (c8) this.h;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.n;
        AtomicReference atomicReference = (AtomicReference) this.r;
        strArr[0] = str;
        if (str != null) {
            String str3 = this.a;
            if ((!str.equals(str3) || !strArr[0].equals(str2) || strArr[0].equals("und")) && (((this.b && !mi9.j0().contains(strArr[0])) || ((((iqbVar = wu1Var.e) != null && (iqbVar.has_link || gd2.t0(iqbVar))) || wu1Var.A5.k.fwd_from != null) && ("uk".equals(strArr[0]) || "ru".equals(strArr[0])))) && (!(z = this.c) || LocalTranslate.i(strArr[0]) != null))) {
                c8Var.setVisibility(0);
                if (z) {
                    String str4 = strArr[0];
                    if (!str4.equals(str3)) {
                        str2 = str3;
                    }
                    wu1Var.ec(c8Var, str4, str2);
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
    public final void s(boolean z) {
        Activity activity = (Activity) this.d;
        iqb iqbVar = (iqb) this.e;
        s8d s8dVar = (s8d) this.f;
        h4c h4cVar = (h4c) this.h;
        e eVar = (e) this.n;
        l5 l5Var = (l5) this.r;
        String str = this.a;
        boolean z2 = this.b;
        boolean z3 = this.c;
        if (!z && str != null) {
            wtf wtfVar = new wtf(activity, iqbVar, s8dVar, iqbVar, str, h4cVar, z2, z3, activity, eVar, l5Var);
            if (eVar != null) {
                eVar.showDialog(wtfVar);
                return;
            }
            return;
        }
        pei.b(s8dVar, iqbVar, str, h4cVar, !z, z2, z3, false, activity, eVar, l5Var, false, false, false);
    }

    public dp1(String str, Activity activity, iqb iqbVar, s8d s8dVar, h4c h4cVar, boolean z, boolean z2, e eVar, l5 l5Var) {
        this.a = str;
        this.d = activity;
        this.e = iqbVar;
        this.f = s8dVar;
        this.h = h4cVar;
        this.b = z;
        this.c = z2;
        this.n = eVar;
        this.r = l5Var;
    }
}
