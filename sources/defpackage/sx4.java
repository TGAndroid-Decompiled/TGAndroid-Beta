package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
public final class sx4 extends if9 {
    public final yx4 c;

    public sx4(yx4 yx4Var) {
        this.c = yx4Var;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        if (bh9Var.f == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        qu6 qu6Var;
        int i2 = i - 2;
        yx4 yx4Var = this.c;
        ArrayList arrayList = yx4Var.c0;
        if (yx4Var.d0) {
            if (i2 != 0) {
                i2 = i - 3;
            } else {
                return null;
            }
        } else if (yx4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return fi6.e0(((whb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = yx4Var.g0;
        if (list != null && i2 >= 0 && i2 < list.size() && (qu6Var = (qu6) yx4Var.g0.get(i2)) != null) {
            long j = qu6Var.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return fi6.e0(j, true);
        }
        return null;
    }

    @Override
    public final void G(ag9 ag9Var, float f, int[] iArr) {
        int i;
        int e = e();
        yx4 yx4Var = this.c;
        js0 js0Var = yx4Var.e;
        float f2 = js0Var.J;
        int width = (int) (((int) (((ag9Var.getWidth() - ag9Var.getPaddingLeft()) - ag9Var.getPaddingRight()) / f2)) * yx4Var.P);
        int ceil = (int) Math.ceil(e / f2);
        float X1 = (bm.X1(f, 0, Math.max(0, i - ((bm.q.y - ag9Var.getPaddingTop()) - ag9Var.getPaddingBottom()))) / (ceil * width)) * ceil;
        int round = Math.round(X1);
        iArr[0] = Math.max(0, js0Var.J * round) + 2;
        iArr[1] = ag9Var.getPaddingTop() + ((int) ((X1 - round) * width));
    }

    @Override
    public final float H(ag9 ag9Var) {
        yx4 yx4Var;
        int e = e();
        float f = this.c.e.J;
        return (Math.max(0, ag9Var.computeVerticalScrollOffset() - yx4Var.getPadding()) - ag9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (((ag9Var.getWidth() - ag9Var.getPaddingLeft()) - ag9Var.getPaddingRight()) / f)) * yx4Var.P))) - (bm.q.y - ag9Var.getPaddingTop()));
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
        yx4 yx4Var = this.c;
        List list = yx4Var.g0;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        if (yx4Var.d0) {
            return size + 1;
        }
        if (yx4Var.e0) {
            return yx4Var.c0.size() + size;
        }
        return size;
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        yx4 yx4Var = this.c;
        ArrayList arrayList = yx4Var.k0;
        ArrayList arrayList2 = yx4Var.c0;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        int i3 = -1;
        if (i2 == 0) {
            vx4 vx4Var = (vx4) view;
            if (i == 0) {
                i3 = yx4Var.getPadding();
            }
            vx4Var.a = i3;
        } else if (i2 == 2) {
            ux4 ux4Var = (ux4) view;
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
            ux4Var.V = z;
            ux4Var.W = z2;
            ux4Var.N = new qx4(this, ux4Var, (byte) 0);
            ux4Var.O = new qx4(this, ux4Var, (byte) 1);
            int i4 = i - 2;
            if (yx4Var.d0) {
                if (i4 == 0) {
                    ux4Var.f(-1, false, false);
                    ux4Var.e(arrayList2.size(), (whb) arrayList2.get(0));
                    return;
                }
                i4 = i - 3;
            } else if (yx4Var.e0) {
                if (i4 >= 0 && i4 < arrayList2.size()) {
                    ux4Var.f(-1, false, false);
                    ux4Var.e(0, (whb) arrayList2.get(i4));
                    return;
                }
                i4 -= arrayList2.size();
            }
            List list = yx4Var.g0;
            if (list != null && i4 >= 0 && i4 < list.size()) {
                qu6 qu6Var = (qu6) yx4Var.g0.get(i4);
                if (arrayList.isEmpty() && !yx4Var.R) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int indexOf = arrayList.indexOf(qu6Var);
                if (ux4Var.T != qu6Var) {
                    z4 = false;
                }
                ux4Var.f(indexOf, z3, z4);
                ux4Var.T = qu6Var;
                if (qu6Var != null && qu6Var.b && !qu6Var.d()) {
                    str = bm.h0(qu6Var.E, false, false);
                } else {
                    str = null;
                }
                ux4Var.g(str);
                ux4Var.G = null;
                if (qu6Var == null) {
                    ux4Var.P = null;
                } else if (qu6Var.b) {
                    ux4Var.P = fi6.M0(2131753918, null) + ", " + fi6.z(qu6Var.E);
                } else {
                    ux4Var.P = fi6.M0(2131753933, null);
                }
                ux4Var.b(qu6Var);
                ux4Var.invalidate();
                if (yx4Var.N) {
                    ux4Var.J.setOnClickListener(new rx4(this, qu6Var, ux4Var, (byte) 0));
                }
            }
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        View ux4Var;
        float f;
        float f2;
        yx4 yx4Var = this.c;
        if (i == 0) {
            ux4Var = new vx4(yx4Var, yx4Var.getContext());
        } else if (i == 1) {
            Context context = yx4Var.getContext();
            boolean z = yx4Var.M;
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
            textView.setText(yx4Var.getTitle());
            if (z) {
                f2 = 32.0f;
            } else {
                f2 = 0.0f;
            }
            b6Var.addView(textView, x2f.d(-1, -1.0f, 119, 0.0f, 0.0f, f2, 0.0f));
            yx4Var.l0 = b6Var;
            ux4Var = b6Var;
        } else {
            ux4Var = new ux4(yx4Var.getContext(), yx4Var.b, yx4Var.P, yx4Var.N);
        }
        return new bh9(ux4Var);
    }

    @Override
    public final void y(bh9 bh9Var) {
        boolean z;
        yx4 yx4Var = this.c;
        ArrayList arrayList = yx4Var.k0;
        if (bh9Var.f == 2) {
            ux4 ux4Var = (ux4) bh9Var.a;
            Object obj = ux4Var.T;
            if (obj instanceof qu6) {
                qu6 qu6Var = (qu6) obj;
                if (arrayList.isEmpty() && !yx4Var.R) {
                    z = false;
                } else {
                    z = true;
                }
                ux4Var.f(arrayList.indexOf(qu6Var), z, false);
                return;
            }
            ux4Var.f(-1, false, false);
        }
    }
}
