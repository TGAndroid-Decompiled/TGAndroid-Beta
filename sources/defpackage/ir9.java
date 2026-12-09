package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.messenger.MediaController;
public final class ir9 implements zu7 {
    public final int a;
    public final xo3 b;
    public pa7 c;
    public gnc d;
    public String e;
    public boolean f;
    public boolean h;
    public boolean n;

    public ir9(int i, hu6 hu6Var, xo3 xo3Var) {
        this.a = i;
        this.b = xo3Var;
    }

    public static boolean c(hu6 hu6Var) {
        ArrayList arrayList;
        if (!hu6Var.b) {
            ArrayList arrayList2 = hu6Var.q;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                arrayList = hu6Var.q;
            } else {
                arrayList = hu6Var.p;
            }
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    enc encVar = (enc) arrayList.get(i);
                    if (encVar != null) {
                        if (encVar.a == 0) {
                            byte b = encVar.b;
                            if ((b & 1) != 0 || (b & 4) != 0) {
                                return true;
                            }
                        }
                        ArrayList arrayList3 = encVar.k;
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
        xo3 xo3Var = this.b;
        jq9 jq9Var = (jq9) xo3Var.d;
        IdentityHashMap identityHashMap = jq9Var.j4;
        i67 i67Var = (i67) xo3Var.b;
        identityHashMap.remove(i67Var);
        i67Var.a = (byte) 3;
        jq9Var.y4((vl0) xo3Var.c, i67Var);
        jq9Var.q3.onContentChanged();
    }

    public final void d() {
        dv7 f = dv7.f(this.a);
        f.n(this, dv7.c2);
        f.n(this, dv7.d2);
        f.n(this, dv7.e2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xo3 xo3Var = this.b;
        vl0 vl0Var = (vl0) xo3Var.c;
        i67 i67Var = (i67) xo3Var.b;
        jq9 jq9Var = (jq9) xo3Var.d;
        if (!this.h && !this.n && i2 == this.a && objArr.length != 0 && objArr[0] == this.c) {
            if (i == dv7.d2) {
                long longValue = ((Long) objArr[3]).longValue();
                i67Var.f = ((Float) objArr[4]).floatValue();
                View J1 = jq9Var.J1(vl0Var);
                if (J1 instanceof gr9) {
                    J1.requestLayout();
                    J1.invalidate();
                }
                if (longValue > 0) {
                    this.n = true;
                    d();
                    String str = this.e;
                    gnc gncVar = this.d;
                    int i3 = gncVar.k;
                    int i4 = gncVar.l;
                    int ceil = (int) Math.ceil(gncVar.r / 1000.0d);
                    jq9Var.j4.remove(i67Var);
                    i67Var.b = true;
                    i67Var.e = str;
                    if (i3 > 0) {
                        i67Var.j = i3;
                    }
                    if (i4 > 0) {
                        i67Var.k = i4;
                    }
                    i67Var.l = 0;
                    i67Var.m = 0;
                    i67Var.f = 0.0f;
                    jq9Var.v4(vl0Var);
                    jq9Var.V4((vl0) xo3Var.c, i67Var, str, true, i67Var.j, i67Var.k, ceil);
                }
            } else if (i == dv7.e2) {
                b();
            }
        }
    }
}
