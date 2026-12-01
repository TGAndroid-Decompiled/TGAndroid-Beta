package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.messenger.MediaController;
public final class go9 implements jr7 {
    public final int a;
    public final vn3 b;
    public a87 c;
    public sjc d;
    public String e;
    public boolean f;
    public boolean h;
    public boolean n;

    public go9(int i, sr6 sr6Var, vn3 vn3Var) {
        this.a = i;
        this.b = vn3Var;
    }

    public static boolean c(sr6 sr6Var) {
        ArrayList arrayList;
        if (!sr6Var.b) {
            ArrayList arrayList2 = sr6Var.q;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                arrayList = sr6Var.q;
            } else {
                arrayList = sr6Var.p;
            }
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    qjc qjcVar = (qjc) arrayList.get(i);
                    if (qjcVar != null) {
                        if (qjcVar.a == 0) {
                            byte b = qjcVar.b;
                            if ((b & 1) != 0 || (b & 4) != 0) {
                                return true;
                            }
                        }
                        ArrayList arrayList3 = qjcVar.k;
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
        vn3 vn3Var = this.b;
        hn9 hn9Var = (hn9) vn3Var.d;
        IdentityHashMap identityHashMap = hn9Var.i4;
        u37 u37Var = (u37) vn3Var.b;
        identityHashMap.remove(u37Var);
        u37Var.a = (byte) 3;
        hn9Var.x4((xk0) vn3Var.c, u37Var);
        hn9Var.p3.onContentChanged();
    }

    public final void d() {
        nr7 f = nr7.f(this.a);
        f.n(this, nr7.a2);
        f.n(this, nr7.b2);
        f.n(this, nr7.c2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vn3 vn3Var = this.b;
        xk0 xk0Var = (xk0) vn3Var.c;
        u37 u37Var = (u37) vn3Var.b;
        hn9 hn9Var = (hn9) vn3Var.d;
        if (!this.h && !this.n && i2 == this.a && objArr.length != 0 && objArr[0] == this.c) {
            if (i == nr7.b2) {
                long longValue = ((Long) objArr[3]).longValue();
                u37Var.f = ((Float) objArr[4]).floatValue();
                View I1 = hn9Var.I1(xk0Var);
                if (I1 instanceof eo9) {
                    I1.requestLayout();
                    I1.invalidate();
                }
                if (longValue > 0) {
                    this.n = true;
                    d();
                    String str = this.e;
                    sjc sjcVar = this.d;
                    int i3 = sjcVar.k;
                    int i4 = sjcVar.l;
                    int ceil = (int) Math.ceil(sjcVar.r / 1000.0d);
                    hn9Var.i4.remove(u37Var);
                    u37Var.b = true;
                    u37Var.e = str;
                    if (i3 > 0) {
                        u37Var.j = i3;
                    }
                    if (i4 > 0) {
                        u37Var.k = i4;
                    }
                    u37Var.l = 0;
                    u37Var.m = 0;
                    u37Var.f = 0.0f;
                    hn9Var.u4(xk0Var);
                    hn9Var.U4((xk0) vn3Var.c, u37Var, str, true, u37Var.j, u37Var.k, ceil);
                }
            } else if (i == nr7.c2) {
                b();
            }
        }
    }
}
