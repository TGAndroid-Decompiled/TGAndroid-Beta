package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class ic5 {
    public final x20 a;
    public final ekd b;
    public final jc5 d;
    public int f;
    public int g;
    public boolean h;
    public float i;
    public int j;
    public ValueAnimator k;
    public lg9 n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public Object t;
    public byte e = 0;
    public final float[] l = new float[2];
    public final int[] m = new int[2];
    public int s = Integer.MIN_VALUE;
    public final int[] u = new int[2];
    public final hc5 v = new hc5(this, (byte) 0);
    public final ra5 w = new ra5(this, (byte) 2);
    public final kc5 c = new kc5();

    public ic5(x20 x20Var, ekd ekdVar) {
        this.a = x20Var;
        this.b = ekdVar;
        this.d = new jc5(x20Var, this);
    }

    public final void a(float f, float f2, int i, int i2) {
        this.r = true;
        try {
            this.b.F2(f, f2, i, i2);
        } finally {
            this.r = false;
        }
    }

    public final void b() {
        if (this.e != 0) {
            e();
            if (this.e == 3) {
                boolean z = false;
                this.e = (byte) 0;
                this.h = false;
                i();
                int i = this.j;
                if (i != this.f) {
                    z = true;
                }
                this.b.L2(i, z);
            }
        }
    }

    public final void c() {
        kc5 kc5Var = this.c;
        int i = (kc5Var.z > 0.0f ? 1 : (kc5Var.z == 0.0f ? 0 : -1));
        int i2 = kc5Var.r;
        if (i > 0) {
            i2++;
        }
        if (i2 > this.g) {
            this.g = i2;
            g();
        } else if (!this.h) {
            x20 x20Var = this.a;
            int[] iArr = this.m;
            if (kc5Var.f(x20Var.getHeight(), iArr)) {
                int childCount = x20Var.getChildCount();
                int i3 = Integer.MAX_VALUE;
                int i4 = Integer.MIN_VALUE;
                for (int i5 = 0; i5 < childCount; i5++) {
                    View childAt = x20Var.getChildAt(i5);
                    boolean z = ChatAttachAlertPhotoLayout.W1;
                    int c1 = ((ChatAttachAlertPhotoLayout) this.b.a).c1(childAt);
                    if (c1 >= 0) {
                        i3 = Math.min(i3, c1);
                        i4 = Math.max(i4, c1);
                    }
                }
                if (i3 > iArr[0] || i4 < iArr[1]) {
                    g();
                }
            }
        }
    }

    public final void d() {
        int i;
        int i2 = this.j;
        kc5 kc5Var = this.c;
        k(false, kc5Var.a[i2]);
        this.e = (byte) 3;
        this.g = this.j;
        if (kc5Var.c(0) == this.j) {
            i = 0;
        } else {
            i = 1;
        }
        float a = kc5Var.a(i);
        x20 x20Var = this.a;
        int[] iArr = this.m;
        if (kc5Var.f(x20Var.getHeight(), iArr)) {
            int i3 = iArr[0];
            float[] fArr = this.l;
            kc5Var.k(i, i3, fArr);
            a(a, fArr[1], this.j, i3);
        } else {
            a(a, 0.0f, this.j, Integer.MIN_VALUE);
        }
        x20Var.invalidate();
    }

    public final void e() {
        byte b = this.e;
        if (b == 1) {
            jc5 jc5Var = this.d;
            if (jc5Var.e == 2) {
                jc5Var.e = (byte) 3;
                jc5Var.g = -1;
                jc5Var.f = -1;
            }
            kc5 kc5Var = this.c;
            this.j = kc5Var.h(kc5Var.w);
            this.e = (byte) 2;
            b = 2;
        }
        if (b == 2) {
            ValueAnimator valueAnimator = this.k;
            if (valueAnimator != null) {
                this.k = null;
                valueAnimator.cancel();
            }
            d();
        }
    }

    public final void f() {
        if (!this.r && this.e != 0) {
            this.o = true;
            boolean z = this.p;
            x20 x20Var = this.a;
            if (!z) {
                this.p = true;
                x20Var.postOnAnimation(this.w);
            }
            x20Var.invalidate();
        }
    }

    public final void g() {
        this.h = true;
        kc5 kc5Var = this.c;
        int[] iArr = this.m;
        int i = 0;
        if (kc5Var.f(this.a.getHeight(), iArr)) {
            int i2 = (iArr[0] + iArr[1]) / 2;
            if (kc5Var.z > 0.0f) {
                i = 1;
            }
            float[] fArr = this.l;
            kc5Var.k(i, i2, fArr);
            a(kc5Var.a(i), fArr[1], this.g, i2);
            return;
        }
        a(kc5.g(kc5Var.a(0), kc5Var.a(1), kc5Var.z), 0.0f, this.g, Integer.MIN_VALUE);
    }

    public final void h() {
        int l;
        int i;
        int i2;
        int i3;
        if (!this.o) {
            kc5 kc5Var = this.c;
            int i4 = Integer.MIN_VALUE;
            if (kc5Var.r >= 0) {
                if (kc5Var.z < 0.5f) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                int c = kc5Var.c(i2);
                if (i2 == 0) {
                    i3 = kc5Var.v;
                } else {
                    i3 = 0;
                }
                int i5 = kc5Var.i(c, (Math.max(0, (int) Math.floor((kc5Var.o - kc5Var.a(i2)) / kc5Var.y)) * c) + Math.max(0, Math.min(c - 1, ((int) Math.floor((kc5Var.n - kc5Var.A) / kc5Var.y)) - i3)));
                if (kc5Var.f) {
                    if (i5 == 0) {
                        i4 = -1;
                    } else {
                        i5--;
                    }
                }
                ?? r6 = kc5Var.g;
                if (i5 < r6) {
                    i4 = (-3) - i5;
                } else {
                    int i6 = i5 - (r6 == true ? 1 : 0);
                    if (i6 >= 0 && i6 < kc5Var.h) {
                        i4 = i6;
                    }
                }
            }
            this.s = i4;
            Object obj = null;
            if (i4 >= 0 && i4 >= 0) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.X1;
                int size = arrayList.size();
                if (i4 < size) {
                    obj = arrayList.get(i4);
                } else {
                    int i7 = i4 - size;
                    kx4 kx4Var = ((ChatAttachAlertPhotoLayout) this.b.a).r1;
                    if (kx4Var != null) {
                        Object[] objArr = kx4Var.e;
                        if (i7 < objArr.length) {
                            obj = objArr[i7];
                        }
                    }
                }
            }
            this.t = obj;
            int i8 = this.s;
            for (int i9 = 0; i9 <= 1; i9++) {
                int c2 = kc5Var.c(i9);
                if (kc5Var.r < 0) {
                    l = -1;
                } else {
                    l = kc5Var.l(c2, i8);
                }
                if (l < 0) {
                    i = -1;
                } else {
                    i = l / c2;
                }
                this.u[i9] = i;
            }
        }
    }

    public final void i() {
        lg9 lg9Var = this.n;
        if (lg9Var != null) {
            lg9Var.a.unregisterObserver(this.v);
            this.n = null;
        }
        this.a.removeCallbacks(this.w);
        this.q = false;
        this.p = false;
        this.o = false;
        this.s = Integer.MIN_VALUE;
        this.t = null;
    }

    public final void j() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic5.j():void");
    }

    public final void k(boolean z, float f) {
        j();
        this.c.m(f);
        h();
        if (z) {
            c();
        }
        this.a.invalidate();
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b.a;
        boolean z2 = ChatAttachAlertPhotoLayout.W1;
        chatAttachAlertPhotoLayout.X0();
        chatAttachAlertPhotoLayout.o();
    }
}
