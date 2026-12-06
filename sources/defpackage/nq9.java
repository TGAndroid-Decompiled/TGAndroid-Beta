package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.messenger.MediaController;
public final class nq9 implements ut7 {
    public final int a;
    public final uo3 b;
    public k97 c;
    public lmc d;
    public String e;
    public boolean f;
    public boolean h;
    public boolean n;

    public nq9(int i, ct6 ct6Var, uo3 uo3Var) {
        this.a = i;
        this.b = uo3Var;
    }

    public static boolean c(ct6 ct6Var) {
        ArrayList arrayList;
        if (!ct6Var.b) {
            ArrayList arrayList2 = ct6Var.q;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                arrayList = ct6Var.q;
            } else {
                arrayList = ct6Var.p;
            }
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    jmc jmcVar = (jmc) arrayList.get(i);
                    if (jmcVar != null) {
                        if (jmcVar.a == 0) {
                            byte b = jmcVar.b;
                            if ((b & 1) != 0 || (b & 4) != 0) {
                                return true;
                            }
                        }
                        ArrayList arrayList3 = jmcVar.k;
                        if (arrayList3 != null && !arrayList3.isEmpty()) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void a() {
        if (!this.n && !this.h) {
            this.h = true;
            if (this.c != null && this.d != null) {
                try {
                    MediaController.z().d(this.c);
                } catch (Throwable unused) {
                }
            }
            d();
        }
    }

    public final void b() {
        if (this.n) {
            return;
        }
        this.n = true;
        d();
        uo3 uo3Var = this.b;
        op9 op9Var = (op9) uo3Var.d;
        IdentityHashMap identityHashMap = op9Var.j4;
        e57 e57Var = (e57) uo3Var.b;
        identityHashMap.remove(e57Var);
        e57Var.a = (byte) 3;
        op9Var.y4((ql0) uo3Var.c, e57Var);
        op9Var.q3.onContentChanged();
    }

    public final void d() {
        yt7 f = yt7.f(this.a);
        f.n(this, yt7.c2);
        f.n(this, yt7.d2);
        f.n(this, yt7.e2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        uo3 uo3Var = this.b;
        ql0 ql0Var = (ql0) uo3Var.c;
        e57 e57Var = (e57) uo3Var.b;
        op9 op9Var = (op9) uo3Var.d;
        if (!this.h && !this.n && i2 == this.a && objArr.length != 0 && objArr[0] == this.c) {
            if (i == yt7.d2) {
                long longValue = ((Long) objArr[3]).longValue();
                e57Var.f = ((Float) objArr[4]).floatValue();
                View J1 = op9Var.J1(ql0Var);
                if (J1 instanceof lq9) {
                    J1.requestLayout();
                    J1.invalidate();
                }
                if (longValue > 0) {
                    this.n = true;
                    d();
                    String str = this.e;
                    lmc lmcVar = this.d;
                    int i3 = lmcVar.k;
                    int i4 = lmcVar.l;
                    int ceil = (int) Math.ceil(lmcVar.r / 1000.0d);
                    op9Var.j4.remove(e57Var);
                    e57Var.b = true;
                    e57Var.e = str;
                    if (i3 > 0) {
                        e57Var.j = i3;
                    }
                    if (i4 > 0) {
                        e57Var.k = i4;
                    }
                    e57Var.l = 0;
                    e57Var.m = 0;
                    e57Var.f = 0.0f;
                    op9Var.v4(ql0Var);
                    op9Var.V4((ql0) uo3Var.c, e57Var, str, true, e57Var.j, e57Var.k, ceil);
                }
            } else if (i == yt7.e2) {
                b();
            }
        }
    }
}
