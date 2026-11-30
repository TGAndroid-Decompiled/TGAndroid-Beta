package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
public final class nu4 extends t89 {
    public final tu4 c;

    public nu4(tu4 tu4Var) {
        this.c = tu4Var;
    }

    @Override
    public final boolean D(na9 na9Var) {
        if (na9Var.f == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        rp6 rp6Var;
        int i2 = i - 2;
        tu4 tu4Var = this.c;
        ArrayList arrayList = tu4Var.c0;
        if (tu4Var.d0) {
            if (i2 != 0) {
                i2 = i - 3;
            } else {
                return null;
            }
        } else if (tu4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return sc6.e0(((rab) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        ArrayList arrayList2 = tu4Var.g0;
        if (arrayList2 != null && i2 >= 0 && i2 < arrayList2.size() && (rp6Var = (rp6) tu4Var.g0.get(i2)) != null) {
            long j = rp6Var.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return sc6.e0(j, true);
        }
        return null;
    }

    @Override
    public final void G(l99 l99Var, float f, int[] iArr) {
        int i;
        int e = e();
        tu4 tu4Var = this.c;
        ar0 ar0Var = tu4Var.e;
        float f2 = ar0Var.J;
        int width = (int) (((int) (((l99Var.getWidth() - l99Var.getPaddingLeft()) - l99Var.getPaddingRight()) / f2)) * tu4Var.P);
        int ceil = (int) Math.ceil(e / f2);
        float V1 = (gl.V1(f, 0, Math.max(0, i - ((gl.q.y - l99Var.getPaddingTop()) - l99Var.getPaddingBottom()))) / (ceil * width)) * ceil;
        int round = Math.round(V1);
        iArr[0] = Math.max(0, ar0Var.J * round) + 2;
        iArr[1] = l99Var.getPaddingTop() + ((int) ((V1 - round) * width));
    }

    @Override
    public final float H(l99 l99Var) {
        tu4 tu4Var;
        int e = e();
        float f = this.c.e.J;
        return (Math.max(0, l99Var.computeVerticalScrollOffset() - tu4Var.getPadding()) - l99Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (((l99Var.getWidth() - l99Var.getPaddingLeft()) - l99Var.getPaddingRight()) / f)) * tu4Var.P))) - (gl.q.y - l99Var.getPaddingTop()));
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
        tu4 tu4Var = this.c;
        ArrayList arrayList = tu4Var.g0;
        if (arrayList == null) {
            size = 0;
        } else {
            size = arrayList.size();
        }
        if (tu4Var.d0) {
            return size + 1;
        }
        if (tu4Var.e0) {
            return tu4Var.c0.size() + size;
        }
        return size;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        tu4 tu4Var = this.c;
        ArrayList arrayList = tu4Var.i0;
        ArrayList arrayList2 = tu4Var.c0;
        int i2 = na9Var.f;
        View view = na9Var.a;
        int i3 = -1;
        if (i2 == 0) {
            qu4 qu4Var = (qu4) view;
            if (i == 0) {
                i3 = tu4Var.getPadding();
            }
            qu4Var.a = i3;
        } else if (i2 == 2) {
            pu4 pu4Var = (pu4) view;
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
            pu4Var.V = z;
            pu4Var.W = z2;
            pu4Var.N = new mu4(this, pu4Var, (byte) 0);
            pu4Var.O = new mu4(this, pu4Var, (byte) 1);
            int i4 = i - 2;
            if (tu4Var.d0) {
                if (i4 == 0) {
                    pu4Var.f(-1, false, false);
                    pu4Var.e(arrayList2.size(), (rab) arrayList2.get(0));
                    return;
                }
                i4 = i - 3;
            } else if (tu4Var.e0) {
                if (i4 >= 0 && i4 < arrayList2.size()) {
                    pu4Var.f(-1, false, false);
                    pu4Var.e(0, (rab) arrayList2.get(i4));
                    return;
                }
                i4 -= arrayList2.size();
            }
            ArrayList arrayList3 = tu4Var.g0;
            if (arrayList3 != null && i4 >= 0 && i4 < arrayList3.size()) {
                rp6 rp6Var = (rp6) tu4Var.g0.get(i4);
                if (arrayList.isEmpty() && !tu4Var.R) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int indexOf = arrayList.indexOf(rp6Var);
                if (pu4Var.T != rp6Var) {
                    z4 = false;
                }
                pu4Var.f(indexOf, z3, z4);
                pu4Var.T = rp6Var;
                if (rp6Var != null && rp6Var.b && !rp6Var.d()) {
                    str = gl.h0(rp6Var.E, false, false);
                } else {
                    str = null;
                }
                pu4Var.g(str);
                pu4Var.G = null;
                if (rp6Var == null) {
                    pu4Var.P = null;
                } else if (rp6Var.b) {
                    pu4Var.P = sc6.M0(2131753918, null) + ", " + sc6.z(rp6Var.E);
                } else {
                    pu4Var.P = sc6.M0(2131753933, null);
                }
                pu4Var.b(rp6Var);
                pu4Var.invalidate();
                if (tu4Var.N) {
                    pu4Var.J.setOnClickListener(new c0(this, rp6Var, pu4Var, (byte) 29));
                }
            }
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View pu4Var;
        float f;
        float f2;
        tu4 tu4Var = this.c;
        if (i == 0) {
            pu4Var = new qu4(tu4Var, tu4Var.getContext());
        } else if (i == 1) {
            Context context = tu4Var.getContext();
            boolean z = tu4Var.M;
            b6 b6Var = new b6(context, (byte) 15);
            if (z) {
                f = 14.0f;
            } else {
                f = 16.0f;
            }
            b6Var.setPadding(gl.M(f), gl.M(16.0f), gl.M(8.0f), gl.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(gl.o());
            textView.setText(tu4Var.getTitle());
            if (z) {
                f2 = 32.0f;
            } else {
                f2 = 0.0f;
            }
            b6Var.addView(textView, que.d(-1, -1.0f, 119, 0.0f, 0.0f, f2, 0.0f));
            tu4Var.j0 = b6Var;
            pu4Var = b6Var;
        } else {
            pu4Var = new pu4(tu4Var.getContext(), tu4Var.b, tu4Var.P, tu4Var.N);
        }
        return new na9(pu4Var);
    }

    @Override
    public final void y(na9 na9Var) {
        boolean z;
        tu4 tu4Var = this.c;
        ArrayList arrayList = tu4Var.i0;
        if (na9Var.f == 2) {
            pu4 pu4Var = (pu4) na9Var.a;
            Object obj = pu4Var.T;
            if (obj instanceof rp6) {
                rp6 rp6Var = (rp6) obj;
                if (arrayList.isEmpty() && !tu4Var.R) {
                    z = false;
                } else {
                    z = true;
                }
                pu4Var.f(arrayList.indexOf(rp6Var), z, false);
                return;
            }
            pu4Var.f(-1, false, false);
        }
    }
}
