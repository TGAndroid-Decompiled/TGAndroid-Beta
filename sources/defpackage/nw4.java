package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
public final class nw4 extends ub9 {
    public final tw4 c;

    public nw4(tw4 tw4Var) {
        this.c = tw4Var;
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
        ms6 ms6Var;
        int i2 = i - 2;
        tw4 tw4Var = this.c;
        ArrayList arrayList = tw4Var.c0;
        if (tw4Var.d0) {
            if (i2 != 0) {
                i2 = i - 3;
            } else {
                return null;
            }
        } else if (tw4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return qf6.e0(((wdb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = tw4Var.g0;
        if (list != null && i2 >= 0 && i2 < list.size() && (ms6Var = (ms6) tw4Var.g0.get(i2)) != null) {
            long j = ms6Var.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return qf6.e0(j, true);
        }
        return null;
    }

    @Override
    public final void G(mc9 mc9Var, float f, int[] iArr) {
        int i;
        int e = e();
        tw4 tw4Var = this.c;
        yr0 yr0Var = tw4Var.e;
        float f2 = yr0Var.J;
        int width = (int) (((int) (((mc9Var.getWidth() - mc9Var.getPaddingLeft()) - mc9Var.getPaddingRight()) / f2)) * tw4Var.P);
        int ceil = (int) Math.ceil(e / f2);
        float W1 = (pl.W1(f, 0, Math.max(0, i - ((pl.q.y - mc9Var.getPaddingTop()) - mc9Var.getPaddingBottom()))) / (ceil * width)) * ceil;
        int round = Math.round(W1);
        iArr[0] = Math.max(0, yr0Var.J * round) + 2;
        iArr[1] = mc9Var.getPaddingTop() + ((int) ((W1 - round) * width));
    }

    @Override
    public final float H(mc9 mc9Var) {
        tw4 tw4Var;
        int e = e();
        float f = this.c.e.J;
        return (Math.max(0, mc9Var.computeVerticalScrollOffset() - tw4Var.getPadding()) - mc9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (((mc9Var.getWidth() - mc9Var.getPaddingLeft()) - mc9Var.getPaddingRight()) / f)) * tw4Var.P))) - (pl.q.y - mc9Var.getPaddingTop()));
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
        tw4 tw4Var = this.c;
        List list = tw4Var.g0;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        if (tw4Var.d0) {
            return size + 1;
        }
        if (tw4Var.e0) {
            return tw4Var.c0.size() + size;
        }
        return size;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        tw4 tw4Var = this.c;
        ArrayList arrayList = tw4Var.k0;
        ArrayList arrayList2 = tw4Var.c0;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        int i3 = -1;
        if (i2 == 0) {
            qw4 qw4Var = (qw4) view;
            if (i == 0) {
                i3 = tw4Var.getPadding();
            }
            qw4Var.a = i3;
        } else if (i2 == 2) {
            pw4 pw4Var = (pw4) view;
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
            pw4Var.V = z;
            pw4Var.W = z2;
            pw4Var.N = new mw4(this, pw4Var, (byte) 0);
            pw4Var.O = new mw4(this, pw4Var, (byte) 1);
            int i4 = i - 2;
            if (tw4Var.d0) {
                if (i4 == 0) {
                    pw4Var.f(-1, false, false);
                    pw4Var.e(arrayList2.size(), (wdb) arrayList2.get(0));
                    return;
                }
                i4 = i - 3;
            } else if (tw4Var.e0) {
                if (i4 >= 0 && i4 < arrayList2.size()) {
                    pw4Var.f(-1, false, false);
                    pw4Var.e(0, (wdb) arrayList2.get(i4));
                    return;
                }
                i4 -= arrayList2.size();
            }
            List list = tw4Var.g0;
            if (list != null && i4 >= 0 && i4 < list.size()) {
                ms6 ms6Var = (ms6) tw4Var.g0.get(i4);
                if (arrayList.isEmpty() && !tw4Var.R) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int indexOf = arrayList.indexOf(ms6Var);
                if (pw4Var.T != ms6Var) {
                    z4 = false;
                }
                pw4Var.f(indexOf, z3, z4);
                pw4Var.T = ms6Var;
                if (ms6Var != null && ms6Var.b && !ms6Var.d()) {
                    str = pl.h0(ms6Var.E, false, false);
                } else {
                    str = null;
                }
                pw4Var.g(str);
                pw4Var.G = null;
                if (ms6Var == null) {
                    pw4Var.P = null;
                } else if (ms6Var.b) {
                    pw4Var.P = qf6.M0(2131753918, null) + ", " + qf6.z(ms6Var.E);
                } else {
                    pw4Var.P = qf6.M0(2131753933, null);
                }
                pw4Var.b(ms6Var);
                pw4Var.invalidate();
                if (tw4Var.N) {
                    pw4Var.J.setOnClickListener(new c0(this, ms6Var, pw4Var, (byte) 29));
                }
            }
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View pw4Var;
        float f;
        float f2;
        tw4 tw4Var = this.c;
        if (i == 0) {
            pw4Var = new qw4(tw4Var, tw4Var.getContext());
        } else if (i == 1) {
            Context context = tw4Var.getContext();
            boolean z = tw4Var.M;
            b6 b6Var = new b6(context, (byte) 15);
            if (z) {
                f = 14.0f;
            } else {
                f = 16.0f;
            }
            b6Var.setPadding(pl.M(f), pl.M(16.0f), pl.M(8.0f), pl.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(pl.o());
            textView.setText(tw4Var.getTitle());
            if (z) {
                f2 = 32.0f;
            } else {
                f2 = 0.0f;
            }
            b6Var.addView(textView, sye.d(-1, -1.0f, 119, 0.0f, 0.0f, f2, 0.0f));
            tw4Var.l0 = b6Var;
            pw4Var = b6Var;
        } else {
            pw4Var = new pw4(tw4Var.getContext(), tw4Var.b, tw4Var.P, tw4Var.N);
        }
        return new pd9(pw4Var);
    }

    @Override
    public final void y(pd9 pd9Var) {
        boolean z;
        tw4 tw4Var = this.c;
        ArrayList arrayList = tw4Var.k0;
        if (pd9Var.f == 2) {
            pw4 pw4Var = (pw4) pd9Var.a;
            Object obj = pw4Var.T;
            if (obj instanceof ms6) {
                ms6 ms6Var = (ms6) obj;
                if (arrayList.isEmpty() && !tw4Var.R) {
                    z = false;
                } else {
                    z = true;
                }
                pw4Var.f(arrayList.indexOf(ms6Var), z, false);
                return;
            }
            pw4Var.f(-1, false, false);
        }
    }
}
