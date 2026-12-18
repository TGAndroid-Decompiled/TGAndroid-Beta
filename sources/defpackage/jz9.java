package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.messenger.MediaController;
public final class jz9 implements r18 {
    public final int a;
    public final e29 b;
    public ug7 c;
    public byc d;
    public String e;
    public boolean f;
    public boolean h;
    public boolean n;

    public jz9(int i, p07 p07Var, e29 e29Var) {
        this.a = i;
        this.b = e29Var;
    }

    public static boolean c(p07 p07Var) {
        ArrayList arrayList;
        if (!p07Var.b) {
            ArrayList arrayList2 = p07Var.q;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                arrayList = p07Var.q;
            } else {
                arrayList = p07Var.p;
            }
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    zxc zxcVar = (zxc) arrayList.get(i);
                    if (zxcVar != null) {
                        if (zxcVar.a == 0) {
                            byte b = zxcVar.b;
                            if ((b & 1) != 0 || (b & 4) != 0) {
                                return true;
                            }
                        }
                        ArrayList arrayList3 = zxcVar.k;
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
                    MediaController.x().c(this.c);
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
        e29 e29Var = this.b;
        ky9 ky9Var = (ky9) e29Var.d;
        IdentityHashMap identityHashMap = ky9Var.m4;
        nc7 nc7Var = (nc7) e29Var.b;
        identityHashMap.remove(nc7Var);
        nc7Var.a = (byte) 3;
        ky9Var.y4((mm0) e29Var.c, nc7Var);
        ky9Var.t3.onContentChanged();
    }

    public final void d() {
        v18 f = v18.f(this.a);
        f.n(this, v18.c2);
        f.n(this, v18.d2);
        f.n(this, v18.e2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        e29 e29Var = this.b;
        mm0 mm0Var = (mm0) e29Var.c;
        nc7 nc7Var = (nc7) e29Var.b;
        ky9 ky9Var = (ky9) e29Var.d;
        if (!this.h && !this.n && i2 == this.a && objArr.length != 0 && objArr[0] == this.c) {
            if (i == v18.d2) {
                long longValue = ((Long) objArr[3]).longValue();
                nc7Var.f = ((Float) objArr[4]).floatValue();
                View J1 = ky9Var.J1(mm0Var);
                if (J1 instanceof hz9) {
                    J1.requestLayout();
                    J1.invalidate();
                }
                if (longValue > 0) {
                    this.n = true;
                    d();
                    String str = this.e;
                    byc bycVar = this.d;
                    int i3 = bycVar.k;
                    int i4 = bycVar.l;
                    int ceil = (int) Math.ceil(bycVar.r / 1000.0d);
                    ky9Var.m4.remove(nc7Var);
                    nc7Var.b = true;
                    nc7Var.e = str;
                    if (i3 > 0) {
                        nc7Var.j = i3;
                    }
                    if (i4 > 0) {
                        nc7Var.k = i4;
                    }
                    nc7Var.l = 0;
                    nc7Var.m = 0;
                    nc7Var.f = 0.0f;
                    ky9Var.v4(mm0Var);
                    ky9Var.V4((mm0) e29Var.c, nc7Var, str, true, nc7Var.j, nc7Var.k, ceil);
                }
            } else if (i == v18.e2) {
                b();
            }
        }
    }
}
