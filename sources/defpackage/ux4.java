package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
public final class ux4 extends lf9 {
    public final ay4 c;

    public ux4(ay4 ay4Var) {
        this.c = ay4Var;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        if (eh9Var.f == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        tu6 tu6Var;
        int i2 = i - 2;
        ay4 ay4Var = this.c;
        ArrayList arrayList = ay4Var.c0;
        if (ay4Var.d0) {
            if (i2 != 0) {
                i2 = i - 3;
            } else {
                return null;
            }
        } else if (ay4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return hi6.e0(((dib) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = ay4Var.g0;
        if (list != null && i2 >= 0 && i2 < list.size() && (tu6Var = (tu6) ay4Var.g0.get(i2)) != null) {
            long j = tu6Var.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return hi6.e0(j, true);
        }
        return null;
    }

    @Override
    public final void G(dg9 dg9Var, float f, int[] iArr) {
        int i;
        int e = e();
        ay4 ay4Var = this.c;
        js0 js0Var = ay4Var.e;
        float f2 = js0Var.J;
        int width = (int) (((int) (((dg9Var.getWidth() - dg9Var.getPaddingLeft()) - dg9Var.getPaddingRight()) / f2)) * ay4Var.P);
        int ceil = (int) Math.ceil(e / f2);
        float X1 = (bm.X1(f, 0, Math.max(0, i - ((bm.q.y - dg9Var.getPaddingTop()) - dg9Var.getPaddingBottom()))) / (ceil * width)) * ceil;
        int round = Math.round(X1);
        iArr[0] = Math.max(0, js0Var.J * round) + 2;
        iArr[1] = dg9Var.getPaddingTop() + ((int) ((X1 - round) * width));
    }

    @Override
    public final float H(dg9 dg9Var) {
        ay4 ay4Var;
        int e = e();
        float f = this.c.e.J;
        return (Math.max(0, dg9Var.computeVerticalScrollOffset() - ay4Var.getPadding()) - dg9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (((dg9Var.getWidth() - dg9Var.getPaddingLeft()) - dg9Var.getPaddingRight()) / f)) * ay4Var.P))) - (bm.q.y - dg9Var.getPaddingTop()));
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
        ay4 ay4Var = this.c;
        List list = ay4Var.g0;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        if (ay4Var.d0) {
            return size + 1;
        }
        if (ay4Var.e0) {
            return ay4Var.c0.size() + size;
        }
        return size;
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        ay4 ay4Var = this.c;
        ArrayList arrayList = ay4Var.k0;
        ArrayList arrayList2 = ay4Var.c0;
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        int i3 = -1;
        if (i2 == 0) {
            xx4 xx4Var = (xx4) view;
            if (i == 0) {
                i3 = ay4Var.getPadding();
            }
            xx4Var.a = i3;
        } else if (i2 == 2) {
            wx4 wx4Var = (wx4) view;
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
            wx4Var.V = z;
            wx4Var.W = z2;
            wx4Var.N = new sx4(this, wx4Var, (byte) 0);
            wx4Var.O = new sx4(this, wx4Var, (byte) 1);
            int i4 = i - 2;
            if (ay4Var.d0) {
                if (i4 == 0) {
                    wx4Var.f(-1, false, false);
                    wx4Var.e(arrayList2.size(), (dib) arrayList2.get(0));
                    return;
                }
                i4 = i - 3;
            } else if (ay4Var.e0) {
                if (i4 >= 0 && i4 < arrayList2.size()) {
                    wx4Var.f(-1, false, false);
                    wx4Var.e(0, (dib) arrayList2.get(i4));
                    return;
                }
                i4 -= arrayList2.size();
            }
            List list = ay4Var.g0;
            if (list != null && i4 >= 0 && i4 < list.size()) {
                tu6 tu6Var = (tu6) ay4Var.g0.get(i4);
                if (arrayList.isEmpty() && !ay4Var.R) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int indexOf = arrayList.indexOf(tu6Var);
                if (wx4Var.T != tu6Var) {
                    z4 = false;
                }
                wx4Var.f(indexOf, z3, z4);
                wx4Var.T = tu6Var;
                if (tu6Var != null && tu6Var.b && !tu6Var.d()) {
                    str = bm.h0(tu6Var.E, false, false);
                } else {
                    str = null;
                }
                wx4Var.g(str);
                wx4Var.G = null;
                if (tu6Var == null) {
                    wx4Var.P = null;
                } else if (tu6Var.b) {
                    wx4Var.P = hi6.M0(2131753918, null) + ", " + hi6.z(tu6Var.E);
                } else {
                    wx4Var.P = hi6.M0(2131753933, null);
                }
                wx4Var.b(tu6Var);
                wx4Var.invalidate();
                if (ay4Var.N) {
                    wx4Var.J.setOnClickListener(new tx4(this, tu6Var, wx4Var, (byte) 0));
                }
            }
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        View wx4Var;
        float f;
        float f2;
        ay4 ay4Var = this.c;
        if (i == 0) {
            wx4Var = new xx4(ay4Var, ay4Var.getContext());
        } else if (i == 1) {
            Context context = ay4Var.getContext();
            boolean z = ay4Var.M;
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
            textView.setText(ay4Var.getTitle());
            if (z) {
                f2 = 32.0f;
            } else {
                f2 = 0.0f;
            }
            b6Var.addView(textView, h3f.d(-1, -1.0f, 119, 0.0f, 0.0f, f2, 0.0f));
            ay4Var.l0 = b6Var;
            wx4Var = b6Var;
        } else {
            wx4Var = new wx4(ay4Var.getContext(), ay4Var.b, ay4Var.P, ay4Var.N);
        }
        return new eh9(wx4Var);
    }

    @Override
    public final void y(eh9 eh9Var) {
        boolean z;
        ay4 ay4Var = this.c;
        ArrayList arrayList = ay4Var.k0;
        if (eh9Var.f == 2) {
            wx4 wx4Var = (wx4) eh9Var.a;
            Object obj = wx4Var.T;
            if (obj instanceof tu6) {
                tu6 tu6Var = (tu6) obj;
                if (arrayList.isEmpty() && !ay4Var.R) {
                    z = false;
                } else {
                    z = true;
                }
                wx4Var.f(arrayList.indexOf(tu6Var), z, false);
                return;
            }
            wx4Var.f(-1, false, false);
        }
    }
}
