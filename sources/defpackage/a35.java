package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
public final class a35 extends cn9 {
    public final g35 c;

    public a35(g35 g35Var) {
        this.c = g35Var;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        if (vo9Var.f == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        l17 l17Var;
        int i2 = i - 2;
        g35 g35Var = this.c;
        ArrayList arrayList = g35Var.f0;
        if (g35Var.g0) {
            if (i2 != 0) {
                i2 = i - 3;
            } else {
                return null;
            }
        } else if (g35Var.h0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return uo6.e0(((crb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = g35Var.j0;
        if (list != null && i2 >= 0 && i2 < list.size() && (l17Var = (l17) g35Var.j0.get(i2)) != null) {
            long j = l17Var.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return uo6.e0(j, true);
        }
        return null;
    }

    @Override
    public final void G(un9 un9Var, float f, int[] iArr) {
        int i;
        int e = e();
        g35 g35Var = this.c;
        u52 u52Var = g35Var.e;
        float f2 = u52Var.J;
        int width = (int) (((int) (((un9Var.getWidth() - un9Var.getPaddingLeft()) - un9Var.getPaddingRight()) / f2)) * g35Var.S);
        int ceil = (int) Math.ceil(e / f2);
        float Y1 = (cn.Y1(f, 0, Math.max(0, i - ((cn.q.y - un9Var.getPaddingTop()) - un9Var.getPaddingBottom()))) / (ceil * width)) * ceil;
        int round = Math.round(Y1);
        iArr[0] = Math.max(0, u52Var.J * round) + 2;
        iArr[1] = un9Var.getPaddingTop() + ((int) ((Y1 - round) * width));
    }

    @Override
    public final float H(un9 un9Var) {
        g35 g35Var;
        int e = e();
        float f = this.c.e.J;
        return (Math.max(0, un9Var.computeVerticalScrollOffset() - g35Var.getPadding()) - un9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (((un9Var.getWidth() - un9Var.getPaddingLeft()) - un9Var.getPaddingRight()) / f)) * g35Var.S))) - (cn.q.y - un9Var.getPaddingTop()));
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
        g35 g35Var = this.c;
        List list = g35Var.j0;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        if (g35Var.g0) {
            return size + 1;
        }
        if (g35Var.h0) {
            return g35Var.f0.size() + size;
        }
        return size;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        g35 g35Var = this.c;
        ArrayList arrayList = g35Var.n0;
        ArrayList arrayList2 = g35Var.f0;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        int i3 = -1;
        if (i2 == 0) {
            d35 d35Var = (d35) view;
            if (i == 0) {
                i3 = g35Var.getPadding();
            }
            d35Var.a = i3;
        } else if (i2 == 2) {
            c35 c35Var = (c35) view;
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
            c35Var.b0 = z;
            c35Var.c0 = z2;
            c35Var.Q = new z25(this, c35Var, (byte) 0);
            c35Var.R = new z25(this, c35Var, (byte) 1);
            int i4 = i - 2;
            if (g35Var.g0) {
                if (i4 == 0) {
                    c35Var.f(-1, false, false);
                    c35Var.e(arrayList2.size(), (crb) arrayList2.get(0));
                    return;
                }
                i4 = i - 3;
            } else if (g35Var.h0) {
                if (i4 >= 0 && i4 < arrayList2.size()) {
                    c35Var.f(-1, false, false);
                    c35Var.e(0, (crb) arrayList2.get(i4));
                    return;
                }
                i4 -= arrayList2.size();
            }
            List list = g35Var.j0;
            if (list != null && i4 >= 0 && i4 < list.size()) {
                l17 l17Var = (l17) g35Var.j0.get(i4);
                if (arrayList.isEmpty() && !g35Var.U) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int indexOf = arrayList.indexOf(l17Var);
                if (c35Var.W != l17Var) {
                    z4 = false;
                }
                c35Var.f(indexOf, z3, z4);
                c35Var.W = l17Var;
                if (l17Var != null && l17Var.b && !l17Var.d()) {
                    str = cn.h0(l17Var.E, false, false);
                } else {
                    str = null;
                }
                c35Var.g(str);
                c35Var.J = null;
                if (l17Var == null) {
                    c35Var.S = null;
                } else if (l17Var.b) {
                    c35Var.S = uo6.M0(2131753886, null) + ", " + uo6.z(l17Var.E);
                } else {
                    c35Var.S = uo6.M0(2131753901, null);
                }
                c35Var.b(l17Var);
                c35Var.invalidate();
                if (g35Var.Q) {
                    c35Var.M.setOnClickListener(new b0(this, l17Var, c35Var, (byte) 29));
                }
            }
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View c35Var;
        float f;
        float f2;
        g35 g35Var = this.c;
        if (i == 0) {
            c35Var = new d35(g35Var, g35Var.getContext());
        } else if (i == 1) {
            Context context = g35Var.getContext();
            boolean z = g35Var.P;
            b6 b6Var = new b6(context, (byte) 15);
            if (z) {
                f = 14.0f;
            } else {
                f = 16.0f;
            }
            b6Var.setPadding(cn.M(f), cn.M(16.0f), cn.M(8.0f), cn.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(cn.o());
            textView.setText(g35Var.getTitle());
            if (z) {
                f2 = 32.0f;
            } else {
                f2 = 0.0f;
            }
            b6Var.addView(textView, eff.d(-1, -1.0f, 119, 0.0f, 0.0f, f2, 0.0f));
            g35Var.o0 = b6Var;
            c35Var = b6Var;
        } else {
            c35Var = new c35(g35Var.getContext(), g35Var.b, g35Var.S, g35Var.Q);
        }
        return new vo9(c35Var);
    }

    @Override
    public final void y(vo9 vo9Var) {
        boolean z;
        g35 g35Var = this.c;
        ArrayList arrayList = g35Var.n0;
        if (vo9Var.f == 2) {
            c35 c35Var = (c35) vo9Var.a;
            Object obj = c35Var.W;
            if (obj instanceof l17) {
                l17 l17Var = (l17) obj;
                if (arrayList.isEmpty() && !g35Var.U) {
                    z = false;
                } else {
                    z = true;
                }
                c35Var.f(arrayList.indexOf(l17Var), z, false);
                return;
            }
            c35Var.f(-1, false, false);
        }
    }
}
