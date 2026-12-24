package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
public final class by4 extends jh9 {
    public final hy4 c;

    public by4(hy4 hy4Var) {
        this.c = hy4Var;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        if (cj9Var.f == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        xv6 xv6Var;
        int i2 = i - 2;
        hy4 hy4Var = this.c;
        ArrayList arrayList = hy4Var.c0;
        if (hy4Var.d0) {
            if (i2 != 0) {
                i2 = i - 3;
            } else {
                return null;
            }
        } else if (hy4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return wi6.e0(((hkb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = hy4Var.g0;
        if (list != null && i2 >= 0 && i2 < list.size() && (xv6Var = (xv6) hy4Var.g0.get(i2)) != null) {
            long j = xv6Var.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return wi6.e0(j, true);
        }
        return null;
    }

    @Override
    public final void G(bi9 bi9Var, float f, int[] iArr) {
        int i;
        int e = e();
        hy4 hy4Var = this.c;
        r32 r32Var = hy4Var.e;
        float f2 = r32Var.J;
        int width = (int) (((int) (((bi9Var.getWidth() - bi9Var.getPaddingLeft()) - bi9Var.getPaddingRight()) / f2)) * hy4Var.P);
        int ceil = (int) Math.ceil(e / f2);
        float Y1 = (bm.Y1(f, 0, Math.max(0, i - ((bm.q.y - bi9Var.getPaddingTop()) - bi9Var.getPaddingBottom()))) / (ceil * width)) * ceil;
        int round = Math.round(Y1);
        iArr[0] = Math.max(0, r32Var.J * round) + 2;
        iArr[1] = bi9Var.getPaddingTop() + ((int) ((Y1 - round) * width));
    }

    @Override
    public final float H(bi9 bi9Var) {
        hy4 hy4Var;
        int e = e();
        float f = this.c.e.J;
        return (Math.max(0, bi9Var.computeVerticalScrollOffset() - hy4Var.getPadding()) - bi9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (((bi9Var.getWidth() - bi9Var.getPaddingLeft()) - bi9Var.getPaddingRight()) / f)) * hy4Var.P))) - (bm.q.y - bi9Var.getPaddingTop()));
    }

    @Override
    public final int b() {
        return e() + 3;
    }

    @Override
    public final int d(int i) {
        if (i != 0 && i != b() - 1) {
            if (i == 1) {
                return 1;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final int e() {
        int size;
        hy4 hy4Var = this.c;
        List list = hy4Var.g0;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        if (hy4Var.d0) {
            return size + 1;
        }
        if (hy4Var.e0) {
            return hy4Var.c0.size() + size;
        }
        return size;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        hy4 hy4Var = this.c;
        ArrayList arrayList = hy4Var.k0;
        ArrayList arrayList2 = hy4Var.c0;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        int i3 = -1;
        if (i2 == 0) {
            ey4 ey4Var = (ey4) view;
            if (i == 0) {
                i3 = hy4Var.getPadding();
            }
            ey4Var.a = i3;
        } else if (i2 == 2) {
            dy4 dy4Var = (dy4) view;
            boolean z4 = true;
            if (i == 2) {
                z = true;
            } else {
                z = false;
            }
            if (i == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            dy4Var.V = z;
            dy4Var.W = z2;
            dy4Var.N = new ay4(this, dy4Var, (byte) 0);
            dy4Var.O = new ay4(this, dy4Var, (byte) 1);
            int i4 = i - 2;
            if (hy4Var.d0) {
                if (i4 == 0) {
                    dy4Var.f(-1, false, false);
                    dy4Var.e(arrayList2.size(), (hkb) arrayList2.get(0));
                    return;
                }
                i4 = i - 3;
            } else if (hy4Var.e0) {
                if (i4 >= 0 && i4 < arrayList2.size()) {
                    dy4Var.f(-1, false, false);
                    dy4Var.e(0, (hkb) arrayList2.get(i4));
                    return;
                }
                i4 -= arrayList2.size();
            }
            List list = hy4Var.g0;
            if (list != null && i4 >= 0 && i4 < list.size()) {
                xv6 xv6Var = (xv6) hy4Var.g0.get(i4);
                if (arrayList.isEmpty() && !hy4Var.R) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int indexOf = arrayList.indexOf(xv6Var);
                if (dy4Var.T != xv6Var) {
                    z4 = false;
                }
                dy4Var.f(indexOf, z3, z4);
                dy4Var.T = xv6Var;
                if (xv6Var != null && xv6Var.b && !xv6Var.d()) {
                    str = bm.h0(xv6Var.E, false, false);
                } else {
                    str = null;
                }
                dy4Var.g(str);
                dy4Var.G = null;
                if (xv6Var == null) {
                    dy4Var.P = null;
                } else if (xv6Var.b) {
                    dy4Var.P = wi6.M0(2131753918, null) + ", " + wi6.z(xv6Var.E);
                } else {
                    dy4Var.P = wi6.M0(2131753933, null);
                }
                dy4Var.b(xv6Var);
                dy4Var.invalidate();
                if (hy4Var.N) {
                    dy4Var.J.setOnClickListener(new c0(this, xv6Var, dy4Var, (byte) 29));
                }
            }
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        View dy4Var;
        float f;
        float f2;
        hy4 hy4Var = this.c;
        if (i == 0) {
            dy4Var = new ey4(hy4Var, hy4Var.getContext());
        } else if (i == 1) {
            Context context = hy4Var.getContext();
            boolean z = hy4Var.M;
            b6 b6Var = new b6(context, (byte) 15);
            if (z) {
                f = 14.0f;
            } else {
                f = 16.0f;
            }
            b6Var.setPadding(bm.M(f), bm.M(16.0f), bm.M(8.0f), bm.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(bm.o());
            textView.setText(hy4Var.getTitle());
            if (z) {
                f2 = 32.0f;
            } else {
                f2 = 0.0f;
            }
            b6Var.addView(textView, n6f.d(-1, -1.0f, 119, 0.0f, 0.0f, f2, 0.0f));
            hy4Var.l0 = b6Var;
            dy4Var = b6Var;
        } else {
            dy4Var = new dy4(hy4Var.getContext(), hy4Var.b, hy4Var.P, hy4Var.N);
        }
        return new cj9(dy4Var);
    }

    @Override
    public final void y(cj9 cj9Var) {
        boolean z;
        hy4 hy4Var = this.c;
        ArrayList arrayList = hy4Var.k0;
        if (cj9Var.f == 2) {
            dy4 dy4Var = (dy4) cj9Var.a;
            Object obj = dy4Var.T;
            if (obj instanceof xv6) {
                xv6 xv6Var = (xv6) obj;
                if (arrayList.isEmpty() && !hy4Var.R) {
                    z = false;
                } else {
                    z = true;
                }
                dy4Var.f(arrayList.indexOf(xv6Var), z, false);
                return;
            }
            dy4Var.f(-1, false, false);
        }
    }
}
