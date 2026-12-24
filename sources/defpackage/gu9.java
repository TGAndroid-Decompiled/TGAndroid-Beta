package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.messenger.MediaController;
public final class gu9 implements tw7 {
    public final int a;
    public final on9 b;
    public fc7 c;
    public fsc d;
    public String e;
    public boolean f;
    public boolean h;
    public boolean n;

    public gu9(int i, xv6 xv6Var, on9 on9Var) {
        this.a = i;
        this.b = on9Var;
    }

    public static boolean c(xv6 xv6Var) {
        ArrayList arrayList;
        if (!xv6Var.b) {
            ArrayList arrayList2 = xv6Var.q;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                arrayList = xv6Var.q;
            } else {
                arrayList = xv6Var.p;
            }
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    dsc dscVar = (dsc) arrayList.get(i);
                    if (dscVar != null) {
                        if (dscVar.a == 0) {
                            byte b = dscVar.b;
                            if ((b & 1) != 0 || (b & 4) != 0) {
                                return true;
                            }
                        }
                        ArrayList arrayList3 = dscVar.k;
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
        on9 on9Var = this.b;
        ht9 ht9Var = (ht9) on9Var.d;
        IdentityHashMap identityHashMap = ht9Var.i4;
        a87 a87Var = (a87) on9Var.b;
        identityHashMap.remove(a87Var);
        a87Var.a = (byte) 3;
        ht9Var.z4((vl0) on9Var.c, a87Var);
        ht9Var.p3.onContentChanged();
    }

    public final void d() {
        xw7 f = xw7.f(this.a);
        f.n(this, xw7.c2);
        f.n(this, xw7.d2);
        f.n(this, xw7.e2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        on9 on9Var = this.b;
        vl0 vl0Var = (vl0) on9Var.c;
        a87 a87Var = (a87) on9Var.b;
        ht9 ht9Var = (ht9) on9Var.d;
        if (!this.h && !this.n && i2 == this.a && objArr.length != 0 && objArr[0] == this.c) {
            if (i == xw7.d2) {
                long longValue = ((Long) objArr[3]).longValue();
                a87Var.f = ((Float) objArr[4]).floatValue();
                View K1 = ht9Var.K1(vl0Var);
                if (K1 instanceof eu9) {
                    K1.requestLayout();
                    K1.invalidate();
                }
                if (longValue > 0) {
                    this.n = true;
                    d();
                    String str = this.e;
                    fsc fscVar = this.d;
                    int i3 = fscVar.k;
                    int i4 = fscVar.l;
                    int ceil = (int) Math.ceil(fscVar.r / 1000.0d);
                    ht9Var.i4.remove(a87Var);
                    a87Var.b = true;
                    a87Var.e = str;
                    if (i3 > 0) {
                        a87Var.j = i3;
                    }
                    if (i4 > 0) {
                        a87Var.k = i4;
                    }
                    a87Var.l = 0;
                    a87Var.m = 0;
                    a87Var.f = 0.0f;
                    ht9Var.w4(vl0Var);
                    ht9Var.W4((vl0) on9Var.c, a87Var, str, true, a87Var.j, a87Var.k, ceil);
                }
            } else if (i == xw7.e2) {
                b();
            }
        }
    }
}
