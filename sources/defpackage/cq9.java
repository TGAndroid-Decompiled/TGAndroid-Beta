package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.messenger.MediaController;
public final class cq9 implements nt7 {
    public final int a;
    public final oo3 b;
    public e97 c;
    public emc d;
    public String e;
    public boolean f;
    public boolean h;
    public boolean n;

    public cq9(int i, ws6 ws6Var, oo3 oo3Var) {
        this.a = i;
        this.b = oo3Var;
    }

    public static boolean c(ws6 ws6Var) {
        ArrayList arrayList;
        if (!ws6Var.b) {
            ArrayList arrayList2 = ws6Var.q;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                arrayList = ws6Var.q;
            } else {
                arrayList = ws6Var.p;
            }
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    cmc cmcVar = (cmc) arrayList.get(i);
                    if (cmcVar != null) {
                        if (cmcVar.a == 0) {
                            byte b = cmcVar.b;
                            if ((b & 1) != 0 || (b & 4) != 0) {
                                return true;
                            }
                        }
                        ArrayList arrayList3 = cmcVar.k;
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
        oo3 oo3Var = this.b;
        dp9 dp9Var = (dp9) oo3Var.d;
        IdentityHashMap identityHashMap = dp9Var.i4;
        y47 y47Var = (y47) oo3Var.b;
        identityHashMap.remove(y47Var);
        y47Var.a = (byte) 3;
        dp9Var.x4((kl0) oo3Var.c, y47Var);
        dp9Var.p3.onContentChanged();
    }

    public final void d() {
        rt7 f = rt7.f(this.a);
        f.n(this, rt7.c2);
        f.n(this, rt7.d2);
        f.n(this, rt7.e2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        oo3 oo3Var = this.b;
        kl0 kl0Var = (kl0) oo3Var.c;
        y47 y47Var = (y47) oo3Var.b;
        dp9 dp9Var = (dp9) oo3Var.d;
        if (!this.h && !this.n && i2 == this.a && objArr.length != 0 && objArr[0] == this.c) {
            if (i == rt7.d2) {
                long longValue = ((Long) objArr[3]).longValue();
                y47Var.f = ((Float) objArr[4]).floatValue();
                View I1 = dp9Var.I1(kl0Var);
                if (I1 instanceof aq9) {
                    I1.requestLayout();
                    I1.invalidate();
                }
                if (longValue > 0) {
                    this.n = true;
                    d();
                    String str = this.e;
                    emc emcVar = this.d;
                    int i3 = emcVar.k;
                    int i4 = emcVar.l;
                    int ceil = (int) Math.ceil(emcVar.r / 1000.0d);
                    dp9Var.i4.remove(y47Var);
                    y47Var.b = true;
                    y47Var.e = str;
                    if (i3 > 0) {
                        y47Var.j = i3;
                    }
                    if (i4 > 0) {
                        y47Var.k = i4;
                    }
                    y47Var.l = 0;
                    y47Var.m = 0;
                    y47Var.f = 0.0f;
                    dp9Var.u4(kl0Var);
                    dp9Var.U4((kl0) oo3Var.c, y47Var, str, true, y47Var.j, y47Var.k, ceil);
                }
            } else if (i == rt7.e2) {
                b();
            }
        }
    }
}
