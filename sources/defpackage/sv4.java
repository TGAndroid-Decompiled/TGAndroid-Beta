package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
public final class sv4 extends ya9 {
    public final yv4 c;

    public sv4(yv4 yv4Var) {
        this.c = yv4Var;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        if (vc9Var.f == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        rr6 rr6Var;
        int i2 = i - 2;
        yv4 yv4Var = this.c;
        ArrayList arrayList = yv4Var.c0;
        if (yv4Var.d0) {
            if (i2 != 0) {
                i2 = i - 3;
            } else {
                return null;
            }
        } else if (yv4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return ue6.e0(((zcb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = yv4Var.g0;
        if (list != null && i2 >= 0 && i2 < list.size() && (rr6Var = (rr6) yv4Var.g0.get(i2)) != null) {
            long j = rr6Var.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return ue6.e0(j, true);
        }
        return null;
    }

    @Override
    public final void G(qb9 qb9Var, float f, int[] iArr) {
        int i;
        int e = e();
        yv4 yv4Var = this.c;
        lr0 lr0Var = yv4Var.e;
        float f2 = lr0Var.J;
        int width = (int) (((int) (((qb9Var.getWidth() - qb9Var.getPaddingLeft()) - qb9Var.getPaddingRight()) / f2)) * yv4Var.P);
        int ceil = (int) Math.ceil(e / f2);
        float V1 = (gl.V1(f, 0, Math.max(0, i - ((gl.q.y - qb9Var.getPaddingTop()) - qb9Var.getPaddingBottom()))) / (ceil * width)) * ceil;
        int round = Math.round(V1);
        iArr[0] = Math.max(0, lr0Var.J * round) + 2;
        iArr[1] = qb9Var.getPaddingTop() + ((int) ((V1 - round) * width));
    }

    @Override
    public final float H(qb9 qb9Var) {
        yv4 yv4Var;
        int e = e();
        float f = this.c.e.J;
        return (Math.max(0, qb9Var.computeVerticalScrollOffset() - yv4Var.getPadding()) - qb9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (((qb9Var.getWidth() - qb9Var.getPaddingLeft()) - qb9Var.getPaddingRight()) / f)) * yv4Var.P))) - (gl.q.y - qb9Var.getPaddingTop()));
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
        yv4 yv4Var = this.c;
        List list = yv4Var.g0;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        if (yv4Var.d0) {
            return size + 1;
        }
        if (yv4Var.e0) {
            return yv4Var.c0.size() + size;
        }
        return size;
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        yv4 yv4Var = this.c;
        ArrayList arrayList = yv4Var.k0;
        ArrayList arrayList2 = yv4Var.c0;
        int i2 = vc9Var.f;
        View view = vc9Var.a;
        int i3 = -1;
        if (i2 == 0) {
            vv4 vv4Var = (vv4) view;
            if (i == 0) {
                i3 = yv4Var.getPadding();
            }
            vv4Var.a = i3;
        } else if (i2 == 2) {
            uv4 uv4Var = (uv4) view;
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
            uv4Var.V = z;
            uv4Var.W = z2;
            uv4Var.N = new rv4(this, uv4Var, (byte) 0);
            uv4Var.O = new rv4(this, uv4Var, (byte) 1);
            int i4 = i - 2;
            if (yv4Var.d0) {
                if (i4 == 0) {
                    uv4Var.f(-1, false, false);
                    uv4Var.e(arrayList2.size(), (zcb) arrayList2.get(0));
                    return;
                }
                i4 = i - 3;
            } else if (yv4Var.e0) {
                if (i4 >= 0 && i4 < arrayList2.size()) {
                    uv4Var.f(-1, false, false);
                    uv4Var.e(0, (zcb) arrayList2.get(i4));
                    return;
                }
                i4 -= arrayList2.size();
            }
            List list = yv4Var.g0;
            if (list != null && i4 >= 0 && i4 < list.size()) {
                rr6 rr6Var = (rr6) yv4Var.g0.get(i4);
                if (arrayList.isEmpty() && !yv4Var.R) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int indexOf = arrayList.indexOf(rr6Var);
                if (uv4Var.T != rr6Var) {
                    z4 = false;
                }
                uv4Var.f(indexOf, z3, z4);
                uv4Var.T = rr6Var;
                if (rr6Var != null && rr6Var.b && !rr6Var.d()) {
                    str = gl.h0(rr6Var.E, false, false);
                } else {
                    str = null;
                }
                uv4Var.g(str);
                uv4Var.G = null;
                if (rr6Var == null) {
                    uv4Var.P = null;
                } else if (rr6Var.b) {
                    uv4Var.P = ue6.M0(2131753918, null) + ", " + ue6.z(rr6Var.E);
                } else {
                    uv4Var.P = ue6.M0(2131753933, null);
                }
                uv4Var.b(rr6Var);
                uv4Var.invalidate();
                if (yv4Var.N) {
                    uv4Var.J.setOnClickListener(new c0(this, rr6Var, uv4Var, (byte) 29));
                }
            }
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        View uv4Var;
        float f;
        float f2;
        yv4 yv4Var = this.c;
        if (i == 0) {
            uv4Var = new vv4(yv4Var, yv4Var.getContext());
        } else if (i == 1) {
            Context context = yv4Var.getContext();
            boolean z = yv4Var.M;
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
            textView.setText(yv4Var.getTitle());
            if (z) {
                f2 = 32.0f;
            } else {
                f2 = 0.0f;
            }
            b6Var.addView(textView, rxe.d(-1, -1.0f, 119, 0.0f, 0.0f, f2, 0.0f));
            yv4Var.l0 = b6Var;
            uv4Var = b6Var;
        } else {
            uv4Var = new uv4(yv4Var.getContext(), yv4Var.b, yv4Var.P, yv4Var.N);
        }
        return new vc9(uv4Var);
    }

    @Override
    public final void y(vc9 vc9Var) {
        boolean z;
        yv4 yv4Var = this.c;
        ArrayList arrayList = yv4Var.k0;
        if (vc9Var.f == 2) {
            uv4 uv4Var = (uv4) vc9Var.a;
            Object obj = uv4Var.T;
            if (obj instanceof rr6) {
                rr6 rr6Var = (rr6) obj;
                if (arrayList.isEmpty() && !yv4Var.R) {
                    z = false;
                } else {
                    z = true;
                }
                uv4Var.f(arrayList.indexOf(rr6Var), z, false);
                return;
            }
            uv4Var.f(-1, false, false);
        }
    }
}
