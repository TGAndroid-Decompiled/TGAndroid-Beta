package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.messenger.MediaController;
public final class js9 implements ov7 {
    public final int a;
    public final cn9 b;
    public bb7 c;
    public zoc d;
    public String e;
    public boolean f;
    public boolean h;
    public boolean n;

    public js9(int i, uu6 uu6Var, cn9 cn9Var) {
        this.a = i;
        this.b = cn9Var;
    }

    public static boolean c(uu6 uu6Var) {
        ArrayList arrayList;
        if (!uu6Var.b) {
            ArrayList arrayList2 = uu6Var.q;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                arrayList = uu6Var.q;
            } else {
                arrayList = uu6Var.p;
            }
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    xoc xocVar = (xoc) arrayList.get(i);
                    if (xocVar != null) {
                        if (xocVar.a == 0) {
                            byte b = xocVar.b;
                            if ((b & 1) != 0 || (b & 4) != 0) {
                                return true;
                            }
                        }
                        ArrayList arrayList3 = xocVar.k;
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
        cn9 cn9Var = this.b;
        kr9 kr9Var = (kr9) cn9Var.d;
        IdentityHashMap identityHashMap = kr9Var.j4;
        v67 v67Var = (v67) cn9Var.b;
        identityHashMap.remove(v67Var);
        v67Var.a = (byte) 3;
        kr9Var.y4((wl0) cn9Var.c, v67Var);
        kr9Var.q3.onContentChanged();
    }

    public final void d() {
        sv7 f = sv7.f(this.a);
        f.n(this, sv7.c2);
        f.n(this, sv7.d2);
        f.n(this, sv7.e2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        cn9 cn9Var = this.b;
        wl0 wl0Var = (wl0) cn9Var.c;
        v67 v67Var = (v67) cn9Var.b;
        kr9 kr9Var = (kr9) cn9Var.d;
        if (!this.h && !this.n && i2 == this.a && objArr.length != 0 && objArr[0] == this.c) {
            if (i == sv7.d2) {
                long longValue = ((Long) objArr[3]).longValue();
                v67Var.f = ((Float) objArr[4]).floatValue();
                View J1 = kr9Var.J1(wl0Var);
                if (J1 instanceof hs9) {
                    J1.requestLayout();
                    J1.invalidate();
                }
                if (longValue > 0) {
                    this.n = true;
                    d();
                    String str = this.e;
                    zoc zocVar = this.d;
                    int i3 = zocVar.k;
                    int i4 = zocVar.l;
                    int ceil = (int) Math.ceil(zocVar.r / 1000.0d);
                    kr9Var.j4.remove(v67Var);
                    v67Var.b = true;
                    v67Var.e = str;
                    if (i3 > 0) {
                        v67Var.j = i3;
                    }
                    if (i4 > 0) {
                        v67Var.k = i4;
                    }
                    v67Var.l = 0;
                    v67Var.m = 0;
                    v67Var.f = 0.0f;
                    kr9Var.v4(wl0Var);
                    kr9Var.V4((wl0) cn9Var.c, v67Var, str, true, v67Var.j, v67Var.k, ceil);
                }
            } else if (i == sv7.e2) {
                b();
            }
        }
    }
}
