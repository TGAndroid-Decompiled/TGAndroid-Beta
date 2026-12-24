package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.messenger.MediaController;
public final class a1a implements f38 {
    public final int a;
    public final xh8 b;
    public fi7 c;
    public n0d d;
    public String e;
    public boolean f;
    public boolean h;
    public boolean n;

    public a1a(int i, a27 a27Var, xh8 xh8Var) {
        this.a = i;
        this.b = xh8Var;
    }

    public static boolean c(a27 a27Var) {
        ArrayList arrayList;
        if (!a27Var.b) {
            ArrayList arrayList2 = a27Var.q;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                arrayList = a27Var.q;
            } else {
                arrayList = a27Var.p;
            }
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    l0d l0dVar = (l0d) arrayList.get(i);
                    if (l0dVar != null) {
                        if (l0dVar.a == 0) {
                            byte b = l0dVar.b;
                            if ((b & 1) != 0 || (b & 4) != 0) {
                                return true;
                            }
                        }
                        ArrayList arrayList3 = l0dVar.k;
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
        xh8 xh8Var = this.b;
        b0a b0aVar = (b0a) xh8Var.d;
        IdentityHashMap identityHashMap = b0aVar.l4;
        ae7 ae7Var = (ae7) xh8Var.b;
        identityHashMap.remove(ae7Var);
        ae7Var.a = (byte) 3;
        b0aVar.z4((nn0) xh8Var.c, ae7Var);
        b0aVar.s3.onContentChanged();
    }

    public final void d() {
        j38 f = j38.f(this.a);
        f.n(this, j38.c2);
        f.n(this, j38.d2);
        f.n(this, j38.e2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xh8 xh8Var = this.b;
        nn0 nn0Var = (nn0) xh8Var.c;
        ae7 ae7Var = (ae7) xh8Var.b;
        b0a b0aVar = (b0a) xh8Var.d;
        if (!this.h && !this.n && i2 == this.a && objArr.length != 0 && objArr[0] == this.c) {
            if (i == j38.d2) {
                long longValue = ((Long) objArr[3]).longValue();
                ae7Var.f = ((Float) objArr[4]).floatValue();
                View K1 = b0aVar.K1(nn0Var);
                if (K1 instanceof y0a) {
                    K1.requestLayout();
                    K1.invalidate();
                }
                if (longValue > 0) {
                    this.n = true;
                    d();
                    String str = this.e;
                    n0d n0dVar = this.d;
                    int i3 = n0dVar.k;
                    int i4 = n0dVar.l;
                    int ceil = (int) Math.ceil(n0dVar.r / 1000.0d);
                    b0aVar.l4.remove(ae7Var);
                    ae7Var.b = true;
                    ae7Var.e = str;
                    if (i3 > 0) {
                        ae7Var.j = i3;
                    }
                    if (i4 > 0) {
                        ae7Var.k = i4;
                    }
                    ae7Var.l = 0;
                    ae7Var.m = 0;
                    ae7Var.f = 0.0f;
                    b0aVar.w4(nn0Var);
                    b0aVar.W4((nn0) xh8Var.c, ae7Var, str, true, ae7Var.j, ae7Var.k, ceil);
                }
            } else if (i == j38.e2) {
                b();
            }
        }
    }
}
