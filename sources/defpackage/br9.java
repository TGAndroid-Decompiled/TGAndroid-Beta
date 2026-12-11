package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.messenger.MediaController;
public final class br9 implements nu7 {
    public final int a;
    public final op9 b;
    public ca7 c;
    public wmc d;
    public String e;
    public boolean f;
    public boolean h;
    public boolean n;

    public br9(int i, vt6 vt6Var, op9 op9Var) {
        this.a = i;
        this.b = op9Var;
    }

    public static boolean c(vt6 vt6Var) {
        ArrayList arrayList;
        if (!vt6Var.b) {
            ArrayList arrayList2 = vt6Var.q;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                arrayList = vt6Var.q;
            } else {
                arrayList = vt6Var.p;
            }
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    umc umcVar = (umc) arrayList.get(i);
                    if (umcVar != null) {
                        if (umcVar.a == 0) {
                            byte b = umcVar.b;
                            if ((b & 1) != 0 || (b & 4) != 0) {
                                return true;
                            }
                        }
                        ArrayList arrayList3 = umcVar.k;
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
                    MediaController.y().c(this.c);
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
        op9 op9Var = this.b;
        cq9 cq9Var = (cq9) op9Var.d;
        IdentityHashMap identityHashMap = cq9Var.j4;
        w57 w57Var = (w57) op9Var.b;
        identityHashMap.remove(w57Var);
        w57Var.a = (byte) 3;
        cq9Var.y4((wl0) op9Var.c, w57Var);
        cq9Var.q3.onContentChanged();
    }

    public final void d() {
        ru7 f = ru7.f(this.a);
        f.n(this, ru7.c2);
        f.n(this, ru7.d2);
        f.n(this, ru7.e2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        op9 op9Var = this.b;
        wl0 wl0Var = (wl0) op9Var.c;
        w57 w57Var = (w57) op9Var.b;
        cq9 cq9Var = (cq9) op9Var.d;
        if (!this.h && !this.n && i2 == this.a && objArr.length != 0 && objArr[0] == this.c) {
            if (i == ru7.d2) {
                long longValue = ((Long) objArr[3]).longValue();
                w57Var.f = ((Float) objArr[4]).floatValue();
                View J1 = cq9Var.J1(wl0Var);
                if (J1 instanceof zq9) {
                    J1.requestLayout();
                    J1.invalidate();
                }
                if (longValue > 0) {
                    this.n = true;
                    d();
                    String str = this.e;
                    wmc wmcVar = this.d;
                    int i3 = wmcVar.k;
                    int i4 = wmcVar.l;
                    int ceil = (int) Math.ceil(wmcVar.r / 1000.0d);
                    cq9Var.j4.remove(w57Var);
                    w57Var.b = true;
                    w57Var.e = str;
                    if (i3 > 0) {
                        w57Var.j = i3;
                    }
                    if (i4 > 0) {
                        w57Var.k = i4;
                    }
                    w57Var.l = 0;
                    w57Var.m = 0;
                    w57Var.f = 0.0f;
                    cq9Var.v4(wl0Var);
                    cq9Var.V4((wl0) op9Var.c, w57Var, str, true, w57Var.j, w57Var.k, ceil);
                }
            } else if (i == ru7.e2) {
                b();
            }
        }
    }
}
