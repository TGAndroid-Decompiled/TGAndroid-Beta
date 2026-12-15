package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.messenger.MediaController;
public final class ls9 implements qv7 {
    public final int a;
    public final en9 b;
    public db7 c;
    public bpc d;
    public String e;
    public boolean f;
    public boolean h;
    public boolean n;

    public ls9(int i, wu6 wu6Var, en9 en9Var) {
        this.a = i;
        this.b = en9Var;
    }

    public static boolean c(wu6 wu6Var) {
        ArrayList arrayList;
        if (!wu6Var.b) {
            ArrayList arrayList2 = wu6Var.q;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                arrayList = wu6Var.q;
            } else {
                arrayList = wu6Var.p;
            }
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    zoc zocVar = (zoc) arrayList.get(i);
                    if (zocVar != null) {
                        if (zocVar.a == 0) {
                            byte b = zocVar.b;
                            if ((b & 1) != 0 || (b & 4) != 0) {
                                return true;
                            }
                        }
                        ArrayList arrayList3 = zocVar.k;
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
        en9 en9Var = this.b;
        mr9 mr9Var = (mr9) en9Var.d;
        IdentityHashMap identityHashMap = mr9Var.j4;
        x67 x67Var = (x67) en9Var.b;
        identityHashMap.remove(x67Var);
        x67Var.a = (byte) 3;
        mr9Var.y4((wl0) en9Var.c, x67Var);
        mr9Var.q3.onContentChanged();
    }

    public final void d() {
        uv7 f = uv7.f(this.a);
        f.n(this, uv7.c2);
        f.n(this, uv7.d2);
        f.n(this, uv7.e2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        en9 en9Var = this.b;
        wl0 wl0Var = (wl0) en9Var.c;
        x67 x67Var = (x67) en9Var.b;
        mr9 mr9Var = (mr9) en9Var.d;
        if (!this.h && !this.n && i2 == this.a && objArr.length != 0 && objArr[0] == this.c) {
            if (i == uv7.d2) {
                long longValue = ((Long) objArr[3]).longValue();
                x67Var.f = ((Float) objArr[4]).floatValue();
                View J1 = mr9Var.J1(wl0Var);
                if (J1 instanceof js9) {
                    J1.requestLayout();
                    J1.invalidate();
                }
                if (longValue > 0) {
                    this.n = true;
                    d();
                    String str = this.e;
                    bpc bpcVar = this.d;
                    int i3 = bpcVar.k;
                    int i4 = bpcVar.l;
                    int ceil = (int) Math.ceil(bpcVar.r / 1000.0d);
                    mr9Var.j4.remove(x67Var);
                    x67Var.b = true;
                    x67Var.e = str;
                    if (i3 > 0) {
                        x67Var.j = i3;
                    }
                    if (i4 > 0) {
                        x67Var.k = i4;
                    }
                    x67Var.l = 0;
                    x67Var.m = 0;
                    x67Var.f = 0.0f;
                    mr9Var.v4(wl0Var);
                    mr9Var.V4((wl0) en9Var.c, x67Var, str, true, x67Var.j, x67Var.k, ceil);
                }
            } else if (i == uv7.e2) {
                b();
            }
        }
    }
}
