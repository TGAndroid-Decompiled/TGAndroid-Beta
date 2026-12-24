package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
public final class rp {
    public final byte a;
    public int[] b;
    public int c;
    public int d;
    public int e;

    public rp(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                return;
            default:
                this.e = 7;
                this.b = new int[8];
                return;
        }
    }

    public final void a(int i) {
        int[] iArr = this.b;
        int i2 = this.d;
        iArr[i2] = i;
        int i3 = (i2 + 1) & this.e;
        this.d = i3;
        int i4 = this.c;
        if (i3 == i4) {
            int length = iArr.length;
            int i5 = length - i4;
            int i6 = length << 1;
            int[] iArr2 = new int[i6];
            System.arraycopy(iArr, i4, iArr2, 0, i5);
            System.arraycopy(this.b, 0, iArr2, i5, this.c);
            this.b = iArr2;
            this.c = 0;
            this.d = length;
            this.e = i6 - 1;
        }
    }

    public final void b(int i, int i2) {
        if (i >= 0) {
            if (i2 >= 0) {
                int i3 = this.e;
                int i4 = i3 << 1;
                int[] iArr = this.b;
                if (iArr == null) {
                    int[] iArr2 = new int[4];
                    this.b = iArr2;
                    Arrays.fill(iArr2, -1);
                } else if (i4 >= iArr.length) {
                    int[] iArr3 = new int[i3 << 2];
                    this.b = iArr3;
                    System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                }
                int[] iArr4 = this.b;
                iArr4[i4] = i;
                iArr4[i4 + 1] = i2;
                this.e++;
                return;
            }
            wo6.j("Pixel distance must be non-negative");
            return;
        }
        wo6.j("Layout positions must be non-negative");
    }

    public final void c(RecyclerView recyclerView, boolean z) {
        boolean z2;
        int i;
        this.e = 0;
        int[] iArr = this.b;
        int i2 = -1;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        gp9 gp9Var = recyclerView.y;
        if (recyclerView.x != null && gp9Var != null && gp9Var.h) {
            if (z) {
                if (!recyclerView.d.g()) {
                    int b = recyclerView.x.b();
                    di6 di6Var = (di6) gp9Var;
                    ci6 ci6Var = di6Var.B;
                    if (ci6Var != null && (i = ci6Var.a) >= 0) {
                        z2 = ci6Var.c;
                    } else {
                        di6Var.e1();
                        z2 = di6Var.v;
                        i = di6Var.y;
                        if (i == -1) {
                            i = z2 ? b - 1 : 0;
                        }
                    }
                    if (!z2) {
                        i2 = 1;
                    }
                    for (int i3 = 0; i3 < di6Var.E && i >= 0 && i < b; i3++) {
                        b(i, 0);
                        i += i2;
                    }
                }
            } else if (!recyclerView.d0()) {
                int i4 = this.c;
                int i5 = this.d;
                sp9 sp9Var = recyclerView.y0;
                di6 di6Var2 = (di6) gp9Var;
                if (di6Var2.o) {
                    i4 = i5;
                }
                if (di6Var2.r() != 0 && i4 != 0) {
                    di6Var2.F0();
                    if (i4 > 0) {
                        i2 = 1;
                    }
                    di6Var2.l1(i2, Math.abs(i4), true, sp9Var);
                    di6Var2.z0(sp9Var, di6Var2.p, this);
                }
            }
            int i6 = this.e;
            if (i6 > gp9Var.i) {
                gp9Var.i = i6;
                gp9Var.j = z;
                recyclerView.b.m();
            }
        }
    }

    public final void d() {
        int[] iArr = this.b;
        int i = hwc.w0;
        if (this.c != i) {
            j38.f(i).j(this.d);
            this.d = -1;
            this.c = i;
        }
        this.d = j38.f(i).p(iArr, this.d, true);
        this.e = j38.e().p(iArr, this.e, true);
    }

    public final void e() {
        j38.f(this.c).j(this.d);
        j38.e().j(this.e);
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                int[] iArr = this.b;
                StringBuilder sb = new StringBuilder("GalleryDiff[");
                for (int i = 0; i < this.c; i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    int i2 = i * 3;
                    sb.append("RIC".charAt(iArr[i2]));
                    sb.append(iArr[i2 + 1]);
                    sb.append('x');
                    sb.append(iArr[i2 + 2]);
                }
                sb.append(']');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public rp(int i, int i2, int i3, int[] iArr) {
        this.a = (byte) 2;
        this.b = iArr;
        this.c = i;
        this.d = i2;
        this.e = i3;
    }

    public rp(int[] iArr) {
        this.a = (byte) 0;
        this.c = hwc.w0;
        this.d = -1;
        this.e = -1;
        this.b = iArr;
    }
}
