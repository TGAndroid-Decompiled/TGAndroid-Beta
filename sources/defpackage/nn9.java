package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.messenger.MediaController;
public final class nn9 implements ss7 {
    public final int a;
    public final c27 b;
    public z77 c;
    public bmf d;
    public String e;
    public boolean f;
    public boolean h;
    public boolean n;

    public nn9(int i, ds6 ds6Var, c27 c27Var) {
        this.a = i;
        this.b = c27Var;
    }

    public static boolean c(ds6 ds6Var) {
        ArrayList arrayList;
        if (!ds6Var.b) {
            ArrayList arrayList2 = ds6Var.q;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                arrayList = ds6Var.q;
            } else {
                arrayList = ds6Var.p;
            }
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    zlf zlfVar = (zlf) arrayList.get(i);
                    if (zlfVar != null) {
                        if (zlfVar.a == 0) {
                            byte b = zlfVar.b;
                            if ((b & 1) != 0 || (b & 4) != 0) {
                                return true;
                            }
                        }
                        ArrayList arrayList3 = zlfVar.k;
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
        c27 c27Var = this.b;
        om9 om9Var = (om9) c27Var.d;
        IdentityHashMap identityHashMap = om9Var.l4;
        f47 f47Var = (f47) c27Var.b;
        identityHashMap.remove(f47Var);
        f47Var.a = (byte) 3;
        om9Var.A4((hm0) c27Var.c, f47Var);
        om9Var.s3.onContentChanged();
    }

    public final void d() {
        ws7 f = ws7.f(this.a);
        f.n(this, ws7.c2);
        f.n(this, ws7.d2);
        f.n(this, ws7.e2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        c27 c27Var = this.b;
        hm0 hm0Var = (hm0) c27Var.c;
        f47 f47Var = (f47) c27Var.b;
        om9 om9Var = (om9) c27Var.d;
        if (!this.h && !this.n && i2 == this.a && objArr.length != 0 && objArr[0] == this.c) {
            if (i == ws7.d2) {
                long longValue = ((Long) objArr[3]).longValue();
                f47Var.f = ((Float) objArr[4]).floatValue();
                View L1 = om9Var.L1(hm0Var);
                if (L1 instanceof ln9) {
                    L1.requestLayout();
                    L1.invalidate();
                }
                if (longValue > 0) {
                    this.n = true;
                    d();
                    String str = this.e;
                    bmf bmfVar = this.d;
                    int i3 = bmfVar.k;
                    int i4 = bmfVar.l;
                    int ceil = (int) Math.ceil(bmfVar.r / 1000.0d);
                    om9Var.l4.remove(f47Var);
                    f47Var.b = true;
                    f47Var.e = str;
                    if (i3 > 0) {
                        f47Var.j = i3;
                    }
                    if (i4 > 0) {
                        f47Var.k = i4;
                    }
                    f47Var.l = 0;
                    f47Var.m = 0;
                    f47Var.f = 0.0f;
                    om9Var.x4(hm0Var);
                    om9Var.X4((hm0) c27Var.c, f47Var, str, true, f47Var.j, f47Var.k, ceil);
                }
            } else if (i == ws7.e2) {
                b();
            }
        }
    }
}
