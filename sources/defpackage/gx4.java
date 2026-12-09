package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
public final class gx4 extends pe9 {
    public final mx4 c;

    public gx4(mx4 mx4Var) {
        this.c = mx4Var;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        if (ig9Var.f == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        hu6 hu6Var;
        int i2 = i - 2;
        mx4 mx4Var = this.c;
        ArrayList arrayList = mx4Var.c0;
        if (mx4Var.d0) {
            if (i2 != 0) {
                i2 = i - 3;
            } else {
                return null;
            }
        } else if (mx4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return kh6.e0(((pgb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = mx4Var.g0;
        if (list != null && i2 >= 0 && i2 < list.size() && (hu6Var = (hu6) mx4Var.g0.get(i2)) != null) {
            long j = hu6Var.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return kh6.e0(j, true);
        }
        return null;
    }

    @Override
    public final void G(hf9 hf9Var, float f, int[] iArr) {
        int i;
        int e = e();
        mx4 mx4Var = this.c;
        is0 is0Var = mx4Var.e;
        float f2 = is0Var.J;
        int width = (int) (((int) (((hf9Var.getWidth() - hf9Var.getPaddingLeft()) - hf9Var.getPaddingRight()) / f2)) * mx4Var.P);
        int ceil = (int) Math.ceil(e / f2);
        float X1 = (bm.X1(f, 0, Math.max(0, i - ((bm.q.y - hf9Var.getPaddingTop()) - hf9Var.getPaddingBottom()))) / (ceil * width)) * ceil;
        int round = Math.round(X1);
        iArr[0] = Math.max(0, is0Var.J * round) + 2;
        iArr[1] = hf9Var.getPaddingTop() + ((int) ((X1 - round) * width));
    }

    @Override
    public final float H(hf9 hf9Var) {
        mx4 mx4Var;
        int e = e();
        float f = this.c.e.J;
        return (Math.max(0, hf9Var.computeVerticalScrollOffset() - mx4Var.getPadding()) - hf9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (((hf9Var.getWidth() - hf9Var.getPaddingLeft()) - hf9Var.getPaddingRight()) / f)) * mx4Var.P))) - (bm.q.y - hf9Var.getPaddingTop()));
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
        mx4 mx4Var = this.c;
        List list = mx4Var.g0;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        if (mx4Var.d0) {
            return size + 1;
        }
        if (mx4Var.e0) {
            return mx4Var.c0.size() + size;
        }
        return size;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        mx4 mx4Var = this.c;
        ArrayList arrayList = mx4Var.k0;
        ArrayList arrayList2 = mx4Var.c0;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        int i3 = -1;
        if (i2 == 0) {
            jx4 jx4Var = (jx4) view;
            if (i == 0) {
                i3 = mx4Var.getPadding();
            }
            jx4Var.a = i3;
        } else if (i2 == 2) {
            ix4 ix4Var = (ix4) view;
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
            ix4Var.V = z;
            ix4Var.W = z2;
            ix4Var.N = new fx4(this, ix4Var, (byte) 0);
            ix4Var.O = new fx4(this, ix4Var, (byte) 1);
            int i4 = i - 2;
            if (mx4Var.d0) {
                if (i4 == 0) {
                    ix4Var.f(-1, false, false);
                    ix4Var.e(arrayList2.size(), (pgb) arrayList2.get(0));
                    return;
                }
                i4 = i - 3;
            } else if (mx4Var.e0) {
                if (i4 >= 0 && i4 < arrayList2.size()) {
                    ix4Var.f(-1, false, false);
                    ix4Var.e(0, (pgb) arrayList2.get(i4));
                    return;
                }
                i4 -= arrayList2.size();
            }
            List list = mx4Var.g0;
            if (list != null && i4 >= 0 && i4 < list.size()) {
                hu6 hu6Var = (hu6) mx4Var.g0.get(i4);
                if (arrayList.isEmpty() && !mx4Var.R) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int indexOf = arrayList.indexOf(hu6Var);
                if (ix4Var.T != hu6Var) {
                    z4 = false;
                }
                ix4Var.f(indexOf, z3, z4);
                ix4Var.T = hu6Var;
                if (hu6Var != null && hu6Var.b && !hu6Var.d()) {
                    str = bm.h0(hu6Var.E, false, false);
                } else {
                    str = null;
                }
                ix4Var.g(str);
                ix4Var.G = null;
                if (hu6Var == null) {
                    ix4Var.P = null;
                } else if (hu6Var.b) {
                    ix4Var.P = kh6.M0(2131753918, null) + ", " + kh6.z(hu6Var.E);
                } else {
                    ix4Var.P = kh6.M0(2131753933, null);
                }
                ix4Var.b(hu6Var);
                ix4Var.invalidate();
                if (mx4Var.N) {
                    ix4Var.J.setOnClickListener(new c0(this, hu6Var, ix4Var, (byte) 29));
                }
            }
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        View ix4Var;
        float f;
        float f2;
        mx4 mx4Var = this.c;
        if (i == 0) {
            ix4Var = new jx4(mx4Var, mx4Var.getContext());
        } else if (i == 1) {
            Context context = mx4Var.getContext();
            boolean z = mx4Var.M;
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
            textView.setText(mx4Var.getTitle());
            if (z) {
                f2 = 32.0f;
            } else {
                f2 = 0.0f;
            }
            b6Var.addView(textView, k1f.d(-1, -1.0f, 119, 0.0f, 0.0f, f2, 0.0f));
            mx4Var.l0 = b6Var;
            ix4Var = b6Var;
        } else {
            ix4Var = new ix4(mx4Var.getContext(), mx4Var.b, mx4Var.P, mx4Var.N);
        }
        return new ig9(ix4Var);
    }

    @Override
    public final void y(ig9 ig9Var) {
        boolean z;
        mx4 mx4Var = this.c;
        ArrayList arrayList = mx4Var.k0;
        if (ig9Var.f == 2) {
            ix4 ix4Var = (ix4) ig9Var.a;
            Object obj = ix4Var.T;
            if (obj instanceof hu6) {
                hu6 hu6Var = (hu6) obj;
                if (arrayList.isEmpty() && !mx4Var.R) {
                    z = false;
                } else {
                    z = true;
                }
                ix4Var.f(arrayList.indexOf(hu6Var), z, false);
                return;
            }
            ix4Var.f(-1, false, false);
        }
    }
}
