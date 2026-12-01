package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.messenger.MediaController;
public final class ho9 implements kr7 {
    public final int a;
    public final un3 b;
    public z77 c;
    public vjc d;
    public String e;
    public boolean f;
    public boolean h;
    public boolean n;

    public ho9(int i, rr6 rr6Var, un3 un3Var) {
        this.a = i;
        this.b = un3Var;
    }

    public static boolean c(rr6 rr6Var) {
        ArrayList arrayList;
        if (!rr6Var.b) {
            ArrayList arrayList2 = rr6Var.q;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                arrayList = rr6Var.q;
            } else {
                arrayList = rr6Var.p;
            }
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    tjc tjcVar = (tjc) arrayList.get(i);
                    if (tjcVar != null) {
                        if (tjcVar.a == 0) {
                            byte b = tjcVar.b;
                            if ((b & 1) != 0 || (b & 4) != 0) {
                                return true;
                            }
                        }
                        ArrayList arrayList3 = tjcVar.k;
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
        un3 un3Var = this.b;
        in9 in9Var = (in9) un3Var.d;
        IdentityHashMap identityHashMap = in9Var.i4;
        t37 t37Var = (t37) un3Var.b;
        identityHashMap.remove(t37Var);
        t37Var.a = (byte) 3;
        in9Var.x4((xk0) un3Var.c, t37Var);
        in9Var.p3.onContentChanged();
    }

    public final void d() {
        or7 f = or7.f(this.a);
        f.n(this, or7.a2);
        f.n(this, or7.b2);
        f.n(this, or7.c2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        un3 un3Var = this.b;
        xk0 xk0Var = (xk0) un3Var.c;
        t37 t37Var = (t37) un3Var.b;
        in9 in9Var = (in9) un3Var.d;
        if (!this.h && !this.n && i2 == this.a && objArr.length != 0 && objArr[0] == this.c) {
            if (i == or7.b2) {
                long longValue = ((Long) objArr[3]).longValue();
                t37Var.f = ((Float) objArr[4]).floatValue();
                View I1 = in9Var.I1(xk0Var);
                if (I1 instanceof fo9) {
                    I1.requestLayout();
                    I1.invalidate();
                }
                if (longValue > 0) {
                    this.n = true;
                    d();
                    String str = this.e;
                    vjc vjcVar = this.d;
                    int i3 = vjcVar.k;
                    int i4 = vjcVar.l;
                    int ceil = (int) Math.ceil(vjcVar.r / 1000.0d);
                    in9Var.i4.remove(t37Var);
                    t37Var.b = true;
                    t37Var.e = str;
                    if (i3 > 0) {
                        t37Var.j = i3;
                    }
                    if (i4 > 0) {
                        t37Var.k = i4;
                    }
                    t37Var.l = 0;
                    t37Var.m = 0;
                    t37Var.f = 0.0f;
                    in9Var.u4(xk0Var);
                    in9Var.U4((xk0) un3Var.c, t37Var, str, true, t37Var.j, t37Var.k, ceil);
                }
            } else if (i == or7.c2) {
                b();
            }
        }
    }
}
