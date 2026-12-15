package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.messenger.MediaController;
public final class fs9 implements kv7 {
    public final int a;
    public final ym9 b;
    public xa7 c;
    public qoc d;
    public String e;
    public boolean f;
    public boolean h;
    public boolean n;

    public fs9(int i, qu6 qu6Var, ym9 ym9Var) {
        this.a = i;
        this.b = ym9Var;
    }

    public static boolean c(qu6 qu6Var) {
        ArrayList arrayList;
        if (!qu6Var.b) {
            ArrayList arrayList2 = qu6Var.q;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                arrayList = qu6Var.q;
            } else {
                arrayList = qu6Var.p;
            }
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ooc oocVar = (ooc) arrayList.get(i);
                    if (oocVar != null) {
                        if (oocVar.a == 0) {
                            byte b = oocVar.b;
                            if ((b & 1) != 0 || (b & 4) != 0) {
                                return true;
                            }
                        }
                        ArrayList arrayList3 = oocVar.k;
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
        ym9 ym9Var = this.b;
        gr9 gr9Var = (gr9) ym9Var.d;
        IdentityHashMap identityHashMap = gr9Var.j4;
        r67 r67Var = (r67) ym9Var.b;
        identityHashMap.remove(r67Var);
        r67Var.a = (byte) 3;
        gr9Var.y4((wl0) ym9Var.c, r67Var);
        gr9Var.q3.onContentChanged();
    }

    public final void d() {
        ov7 f = ov7.f(this.a);
        f.n(this, ov7.c2);
        f.n(this, ov7.d2);
        f.n(this, ov7.e2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ym9 ym9Var = this.b;
        wl0 wl0Var = (wl0) ym9Var.c;
        r67 r67Var = (r67) ym9Var.b;
        gr9 gr9Var = (gr9) ym9Var.d;
        if (!this.h && !this.n && i2 == this.a && objArr.length != 0 && objArr[0] == this.c) {
            if (i == ov7.d2) {
                long longValue = ((Long) objArr[3]).longValue();
                r67Var.f = ((Float) objArr[4]).floatValue();
                View J1 = gr9Var.J1(wl0Var);
                if (J1 instanceof ds9) {
                    J1.requestLayout();
                    J1.invalidate();
                }
                if (longValue > 0) {
                    this.n = true;
                    d();
                    String str = this.e;
                    qoc qocVar = this.d;
                    int i3 = qocVar.k;
                    int i4 = qocVar.l;
                    int ceil = (int) Math.ceil(qocVar.r / 1000.0d);
                    gr9Var.j4.remove(r67Var);
                    r67Var.b = true;
                    r67Var.e = str;
                    if (i3 > 0) {
                        r67Var.j = i3;
                    }
                    if (i4 > 0) {
                        r67Var.k = i4;
                    }
                    r67Var.l = 0;
                    r67Var.m = 0;
                    r67Var.f = 0.0f;
                    gr9Var.v4(wl0Var);
                    gr9Var.V4((wl0) ym9Var.c, r67Var, str, true, r67Var.j, r67Var.k, ceil);
                }
            } else if (i == ov7.e2) {
                b();
            }
        }
    }
}
