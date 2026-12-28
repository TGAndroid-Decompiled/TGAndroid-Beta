package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.messenger.MediaController;
public final class lr9 implements uv7 {
    public final int a;
    public final wa7 b;
    public xa7 c;
    public daf d;
    public String e;
    public boolean f;
    public boolean h;
    public boolean n;

    public lr9(int i, uu6 uu6Var, wa7 wa7Var) {
        this.a = i;
        this.b = wa7Var;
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
                    baf bafVar = (baf) arrayList.get(i);
                    if (bafVar != null) {
                        if (bafVar.a == 0) {
                            byte b = bafVar.b;
                            if ((b & 1) != 0 || (b & 4) != 0) {
                                return true;
                            }
                        }
                        ArrayList arrayList3 = bafVar.k;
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
        wa7 wa7Var = this.b;
        mq9 mq9Var = (mq9) wa7Var.d;
        IdentityHashMap identityHashMap = mq9Var.l4;
        v67 v67Var = (v67) wa7Var.b;
        identityHashMap.remove(v67Var);
        v67Var.a = (byte) 3;
        mq9Var.A4((nm0) wa7Var.c, v67Var);
        mq9Var.s3.onContentChanged();
    }

    public final void d() {
        yv7 f = yv7.f(this.a);
        f.n(this, yv7.c2);
        f.n(this, yv7.d2);
        f.n(this, yv7.e2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wa7 wa7Var = this.b;
        nm0 nm0Var = (nm0) wa7Var.c;
        v67 v67Var = (v67) wa7Var.b;
        mq9 mq9Var = (mq9) wa7Var.d;
        if (!this.h && !this.n && i2 == this.a && objArr.length != 0 && objArr[0] == this.c) {
            if (i == yv7.d2) {
                long longValue = ((Long) objArr[3]).longValue();
                v67Var.f = ((Float) objArr[4]).floatValue();
                View L1 = mq9Var.L1(nm0Var);
                if (L1 instanceof jr9) {
                    L1.requestLayout();
                    L1.invalidate();
                }
                if (longValue > 0) {
                    this.n = true;
                    d();
                    String str = this.e;
                    daf dafVar = this.d;
                    int i3 = dafVar.k;
                    int i4 = dafVar.l;
                    int ceil = (int) Math.ceil(dafVar.r / 1000.0d);
                    mq9Var.l4.remove(v67Var);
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
                    mq9Var.x4(nm0Var);
                    mq9Var.X4((nm0) wa7Var.c, v67Var, str, true, v67Var.j, v67Var.k, ceil);
                }
            } else if (i == yv7.e2) {
                b();
            }
        }
    }
}
