package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
public final class c35 extends co9 {
    public final i35 c;

    public c35(i35 i35Var) {
        this.c = i35Var;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.f == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        a27 a27Var;
        int i2 = i - 2;
        i35 i35Var = this.c;
        ArrayList arrayList = i35Var.f0;
        if (i35Var.g0) {
            if (i2 != 0) {
                i2 = i - 3;
            } else {
                return null;
            }
        } else if (i35Var.h0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return xo6.e0(((bsb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = i35Var.j0;
        if (list != null && i2 >= 0 && i2 < list.size() && (a27Var = (a27) i35Var.j0.get(i2)) != null) {
            long j = a27Var.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return xo6.e0(j, true);
        }
        return null;
    }

    @Override
    public final void G(uo9 uo9Var, float f, int[] iArr) {
        int i;
        int e = e();
        i35 i35Var = this.c;
        w52 w52Var = i35Var.e;
        float f2 = w52Var.J;
        int width = (int) (((int) (((uo9Var.getWidth() - uo9Var.getPaddingLeft()) - uo9Var.getPaddingRight()) / f2)) * i35Var.S);
        int ceil = (int) Math.ceil(e / f2);
        float Y1 = (cn.Y1(f, 0, Math.max(0, i - ((cn.q.y - uo9Var.getPaddingTop()) - uo9Var.getPaddingBottom()))) / (ceil * width)) * ceil;
        int round = Math.round(Y1);
        iArr[0] = Math.max(0, w52Var.J * round) + 2;
        iArr[1] = uo9Var.getPaddingTop() + ((int) ((Y1 - round) * width));
    }

    @Override
    public final float H(uo9 uo9Var) {
        i35 i35Var;
        int e = e();
        float f = this.c.e.J;
        return (Math.max(0, uo9Var.computeVerticalScrollOffset() - i35Var.getPadding()) - uo9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (((uo9Var.getWidth() - uo9Var.getPaddingLeft()) - uo9Var.getPaddingRight()) / f)) * i35Var.S))) - (cn.q.y - uo9Var.getPaddingTop()));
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
        i35 i35Var = this.c;
        List list = i35Var.j0;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        if (i35Var.g0) {
            return size + 1;
        }
        if (i35Var.h0) {
            return i35Var.f0.size() + size;
        }
        return size;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        i35 i35Var = this.c;
        ArrayList arrayList = i35Var.n0;
        ArrayList arrayList2 = i35Var.f0;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        int i3 = -1;
        if (i2 == 0) {
            f35 f35Var = (f35) view;
            if (i == 0) {
                i3 = i35Var.getPadding();
            }
            f35Var.a = i3;
        } else if (i2 == 2) {
            e35 e35Var = (e35) view;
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
            e35Var.b0 = z;
            e35Var.c0 = z2;
            e35Var.Q = new b35(this, e35Var, (byte) 0);
            e35Var.R = new b35(this, e35Var, (byte) 1);
            int i4 = i - 2;
            if (i35Var.g0) {
                if (i4 == 0) {
                    e35Var.f(-1, false, false);
                    e35Var.e(arrayList2.size(), (bsb) arrayList2.get(0));
                    return;
                }
                i4 = i - 3;
            } else if (i35Var.h0) {
                if (i4 >= 0 && i4 < arrayList2.size()) {
                    e35Var.f(-1, false, false);
                    e35Var.e(0, (bsb) arrayList2.get(i4));
                    return;
                }
                i4 -= arrayList2.size();
            }
            List list = i35Var.j0;
            if (list != null && i4 >= 0 && i4 < list.size()) {
                a27 a27Var = (a27) i35Var.j0.get(i4);
                if (arrayList.isEmpty() && !i35Var.U) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int indexOf = arrayList.indexOf(a27Var);
                if (e35Var.W != a27Var) {
                    z4 = false;
                }
                e35Var.f(indexOf, z3, z4);
                e35Var.W = a27Var;
                if (a27Var != null && a27Var.b && !a27Var.d()) {
                    str = cn.h0(a27Var.E, false, false);
                } else {
                    str = null;
                }
                e35Var.g(str);
                e35Var.J = null;
                if (a27Var == null) {
                    e35Var.S = null;
                } else if (a27Var.b) {
                    e35Var.S = xo6.M0(2131753886, null) + ", " + xo6.z(a27Var.E);
                } else {
                    e35Var.S = xo6.M0(2131753901, null);
                }
                e35Var.b(a27Var);
                e35Var.invalidate();
                if (i35Var.Q) {
                    e35Var.M.setOnClickListener(new b0(this, a27Var, e35Var, (byte) 29));
                }
            }
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View e35Var;
        float f;
        float f2;
        i35 i35Var = this.c;
        if (i == 0) {
            e35Var = new f35(i35Var, i35Var.getContext());
        } else if (i == 1) {
            Context context = i35Var.getContext();
            boolean z = i35Var.P;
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
            textView.setText(i35Var.getTitle());
            if (z) {
                f2 = 32.0f;
            } else {
                f2 = 0.0f;
            }
            b6Var.addView(textView, mgf.d(-1, -1.0f, 119, 0.0f, 0.0f, f2, 0.0f));
            i35Var.o0 = b6Var;
            e35Var = b6Var;
        } else {
            e35Var = new e35(i35Var.getContext(), i35Var.b, i35Var.S, i35Var.Q);
        }
        return new vp9(e35Var);
    }

    @Override
    public final void y(vp9 vp9Var) {
        boolean z;
        i35 i35Var = this.c;
        ArrayList arrayList = i35Var.n0;
        if (vp9Var.f == 2) {
            e35 e35Var = (e35) vp9Var.a;
            Object obj = e35Var.W;
            if (obj instanceof a27) {
                a27 a27Var = (a27) obj;
                if (arrayList.isEmpty() && !i35Var.U) {
                    z = false;
                } else {
                    z = true;
                }
                e35Var.f(arrayList.indexOf(a27Var), z, false);
                return;
            }
            e35Var.f(-1, false, false);
        }
    }
}
