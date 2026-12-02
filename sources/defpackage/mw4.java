package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
public final class mw4 extends ub9 {
    public final sw4 c;

    public mw4(sw4 sw4Var) {
        this.c = sw4Var;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        ls6 ls6Var;
        int i2 = i - 2;
        sw4 sw4Var = this.c;
        ArrayList arrayList = sw4Var.c0;
        if (sw4Var.d0) {
            if (i2 != 0) {
                i2 = i - 3;
            } else {
                return null;
            }
        } else if (sw4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return pf6.e0(((wdb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = sw4Var.g0;
        if (list != null && i2 >= 0 && i2 < list.size() && (ls6Var = (ls6) sw4Var.g0.get(i2)) != null) {
            long j = ls6Var.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return pf6.e0(j, true);
        }
        return null;
    }

    @Override
    public final void G(mc9 mc9Var, float f, int[] iArr) {
        int i;
        int e = e();
        sw4 sw4Var = this.c;
        xr0 xr0Var = sw4Var.e;
        float f2 = xr0Var.J;
        int width = (int) (((int) (((mc9Var.getWidth() - mc9Var.getPaddingLeft()) - mc9Var.getPaddingRight()) / f2)) * sw4Var.P);
        int ceil = (int) Math.ceil(e / f2);
        float V1 = (ol.V1(f, 0, Math.max(0, i - ((ol.q.y - mc9Var.getPaddingTop()) - mc9Var.getPaddingBottom()))) / (ceil * width)) * ceil;
        int round = Math.round(V1);
        iArr[0] = Math.max(0, xr0Var.J * round) + 2;
        iArr[1] = mc9Var.getPaddingTop() + ((int) ((V1 - round) * width));
    }

    @Override
    public final float H(mc9 mc9Var) {
        sw4 sw4Var;
        int e = e();
        float f = this.c.e.J;
        return (Math.max(0, mc9Var.computeVerticalScrollOffset() - sw4Var.getPadding()) - mc9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (((mc9Var.getWidth() - mc9Var.getPaddingLeft()) - mc9Var.getPaddingRight()) / f)) * sw4Var.P))) - (ol.q.y - mc9Var.getPaddingTop()));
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
        sw4 sw4Var = this.c;
        List list = sw4Var.g0;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        if (sw4Var.d0) {
            return size + 1;
        }
        if (sw4Var.e0) {
            return sw4Var.c0.size() + size;
        }
        return size;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        sw4 sw4Var = this.c;
        ArrayList arrayList = sw4Var.k0;
        ArrayList arrayList2 = sw4Var.c0;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        int i3 = -1;
        if (i2 == 0) {
            pw4 pw4Var = (pw4) view;
            if (i == 0) {
                i3 = sw4Var.getPadding();
            }
            pw4Var.a = i3;
        } else if (i2 == 2) {
            ow4 ow4Var = (ow4) view;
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
            ow4Var.V = z;
            ow4Var.W = z2;
            ow4Var.N = new lw4(this, ow4Var, (byte) 0);
            ow4Var.O = new lw4(this, ow4Var, (byte) 1);
            int i4 = i - 2;
            if (sw4Var.d0) {
                if (i4 == 0) {
                    ow4Var.f(-1, false, false);
                    ow4Var.e(arrayList2.size(), (wdb) arrayList2.get(0));
                    return;
                }
                i4 = i - 3;
            } else if (sw4Var.e0) {
                if (i4 >= 0 && i4 < arrayList2.size()) {
                    ow4Var.f(-1, false, false);
                    ow4Var.e(0, (wdb) arrayList2.get(i4));
                    return;
                }
                i4 -= arrayList2.size();
            }
            List list = sw4Var.g0;
            if (list != null && i4 >= 0 && i4 < list.size()) {
                ls6 ls6Var = (ls6) sw4Var.g0.get(i4);
                if (arrayList.isEmpty() && !sw4Var.R) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int indexOf = arrayList.indexOf(ls6Var);
                if (ow4Var.T != ls6Var) {
                    z4 = false;
                }
                ow4Var.f(indexOf, z3, z4);
                ow4Var.T = ls6Var;
                if (ls6Var != null && ls6Var.b && !ls6Var.d()) {
                    str = ol.h0(ls6Var.E, false, false);
                } else {
                    str = null;
                }
                ow4Var.g(str);
                ow4Var.G = null;
                if (ls6Var == null) {
                    ow4Var.P = null;
                } else if (ls6Var.b) {
                    ow4Var.P = pf6.M0(2131753918, null) + ", " + pf6.z(ls6Var.E);
                } else {
                    ow4Var.P = pf6.M0(2131753933, null);
                }
                ow4Var.b(ls6Var);
                ow4Var.invalidate();
                if (sw4Var.N) {
                    ow4Var.J.setOnClickListener(new c0(this, ls6Var, ow4Var, (byte) 29));
                }
            }
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View ow4Var;
        float f;
        float f2;
        sw4 sw4Var = this.c;
        if (i == 0) {
            ow4Var = new pw4(sw4Var, sw4Var.getContext());
        } else if (i == 1) {
            Context context = sw4Var.getContext();
            boolean z = sw4Var.M;
            b6 b6Var = new b6(context, (byte) 15);
            if (z) {
                f = 14.0f;
            } else {
                f = 16.0f;
            }
            b6Var.setPadding(ol.M(f), ol.M(16.0f), ol.M(8.0f), ol.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(ol.o());
            textView.setText(sw4Var.getTitle());
            if (z) {
                f2 = 32.0f;
            } else {
                f2 = 0.0f;
            }
            b6Var.addView(textView, tye.d(-1, -1.0f, 119, 0.0f, 0.0f, f2, 0.0f));
            sw4Var.l0 = b6Var;
            ow4Var = b6Var;
        } else {
            ow4Var = new ow4(sw4Var.getContext(), sw4Var.b, sw4Var.P, sw4Var.N);
        }
        return new pd9(ow4Var);
    }

    @Override
    public final void y(pd9 pd9Var) {
        boolean z;
        sw4 sw4Var = this.c;
        ArrayList arrayList = sw4Var.k0;
        if (pd9Var.f == 2) {
            ow4 ow4Var = (ow4) pd9Var.a;
            Object obj = ow4Var.T;
            if (obj instanceof ls6) {
                ls6 ls6Var = (ls6) obj;
                if (arrayList.isEmpty() && !sw4Var.R) {
                    z = false;
                } else {
                    z = true;
                }
                ow4Var.f(arrayList.indexOf(ls6Var), z, false);
                return;
            }
            ow4Var.f(-1, false, false);
        }
    }
}
