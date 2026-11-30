package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.messenger.MediaController;
public final class dn9 implements hq7 {
    public final int a;
    public final cn3 b;
    public a77 c;
    public nic d;
    public String e;
    public boolean f;
    public boolean h;
    public boolean n;

    public dn9(int i, uq6 uq6Var, cn3 cn3Var) {
        this.a = i;
        this.b = cn3Var;
    }

    public static boolean c(uq6 uq6Var) {
        ArrayList arrayList;
        if (!uq6Var.b) {
            ArrayList arrayList2 = uq6Var.q;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                arrayList = uq6Var.q;
            } else {
                arrayList = uq6Var.p;
            }
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    lic licVar = (lic) arrayList.get(i);
                    if (licVar != null) {
                        if (licVar.a == 0) {
                            byte b = licVar.b;
                            if ((b & 1) != 0 || (b & 4) != 0) {
                                return true;
                            }
                        }
                        ArrayList arrayList3 = licVar.k;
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
        cn3 cn3Var = this.b;
        em9 em9Var = (em9) cn3Var.d;
        IdentityHashMap identityHashMap = em9Var.i4;
        v27 v27Var = (v27) cn3Var.b;
        identityHashMap.remove(v27Var);
        v27Var.a = (byte) 3;
        em9Var.u4((mk0) cn3Var.c, v27Var);
        em9Var.p3.onContentChanged();
    }

    public final void d() {
        lq7 f = lq7.f(this.a);
        f.n(this, lq7.a2);
        f.n(this, lq7.b2);
        f.n(this, lq7.c2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        cn3 cn3Var = this.b;
        mk0 mk0Var = (mk0) cn3Var.c;
        v27 v27Var = (v27) cn3Var.b;
        em9 em9Var = (em9) cn3Var.d;
        if (!this.h && !this.n && i2 == this.a && objArr.length != 0 && objArr[0] == this.c) {
            if (i == lq7.b2) {
                long longValue = ((Long) objArr[3]).longValue();
                v27Var.f = ((Float) objArr[4]).floatValue();
                View F1 = em9Var.F1(mk0Var);
                if (F1 instanceof bn9) {
                    F1.requestLayout();
                    F1.invalidate();
                }
                if (longValue > 0) {
                    this.n = true;
                    d();
                    String str = this.e;
                    nic nicVar = this.d;
                    int i3 = nicVar.k;
                    int i4 = nicVar.l;
                    int ceil = (int) Math.ceil(nicVar.r / 1000.0d);
                    em9Var.i4.remove(v27Var);
                    v27Var.b = true;
                    v27Var.e = str;
                    if (i3 > 0) {
                        v27Var.j = i3;
                    }
                    if (i4 > 0) {
                        v27Var.k = i4;
                    }
                    v27Var.l = 0;
                    v27Var.m = 0;
                    v27Var.f = 0.0f;
                    em9Var.r4(mk0Var);
                    em9Var.R4((mk0) cn3Var.c, v27Var, str, true, v27Var.j, v27Var.k, ceil);
                }
            } else if (i == lq7.c2) {
                b();
            }
        }
    }
}
