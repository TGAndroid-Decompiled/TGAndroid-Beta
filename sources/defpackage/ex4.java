package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
public final class ex4 extends ge9 {
    public final kx4 c;

    public ex4(kx4 kx4Var) {
        this.c = kx4Var;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        if (zf9Var.f == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        vt6 vt6Var;
        int i2 = i - 2;
        kx4 kx4Var = this.c;
        ArrayList arrayList = kx4Var.c0;
        if (kx4Var.d0) {
            if (i2 != 0) {
                i2 = i - 3;
            } else {
                return null;
            }
        } else if (kx4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return jh6.e0(((kgb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = kx4Var.g0;
        if (list != null && i2 >= 0 && i2 < list.size() && (vt6Var = (vt6) kx4Var.g0.get(i2)) != null) {
            long j = vt6Var.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return jh6.e0(j, true);
        }
        return null;
    }

    @Override
    public final void G(ye9 ye9Var, float f, int[] iArr) {
        int i;
        int e = e();
        kx4 kx4Var = this.c;
        js0 js0Var = kx4Var.e;
        float f2 = js0Var.J;
        int width = (int) (((int) (((ye9Var.getWidth() - ye9Var.getPaddingLeft()) - ye9Var.getPaddingRight()) / f2)) * kx4Var.P);
        int ceil = (int) Math.ceil(e / f2);
        float X1 = (am.X1(f, 0, Math.max(0, i - ((am.q.y - ye9Var.getPaddingTop()) - ye9Var.getPaddingBottom()))) / (ceil * width)) * ceil;
        int round = Math.round(X1);
        iArr[0] = Math.max(0, js0Var.J * round) + 2;
        iArr[1] = ye9Var.getPaddingTop() + ((int) ((X1 - round) * width));
    }

    @Override
    public final float H(ye9 ye9Var) {
        kx4 kx4Var;
        int e = e();
        float f = this.c.e.J;
        return (Math.max(0, ye9Var.computeVerticalScrollOffset() - kx4Var.getPadding()) - ye9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (((ye9Var.getWidth() - ye9Var.getPaddingLeft()) - ye9Var.getPaddingRight()) / f)) * kx4Var.P))) - (am.q.y - ye9Var.getPaddingTop()));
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
        kx4 kx4Var = this.c;
        List list = kx4Var.g0;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        if (kx4Var.d0) {
            return size + 1;
        }
        if (kx4Var.e0) {
            return kx4Var.c0.size() + size;
        }
        return size;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        kx4 kx4Var = this.c;
        ArrayList arrayList = kx4Var.k0;
        ArrayList arrayList2 = kx4Var.c0;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        int i3 = -1;
        if (i2 == 0) {
            hx4 hx4Var = (hx4) view;
            if (i == 0) {
                i3 = kx4Var.getPadding();
            }
            hx4Var.a = i3;
        } else if (i2 == 2) {
            gx4 gx4Var = (gx4) view;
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
            gx4Var.V = z;
            gx4Var.W = z2;
            gx4Var.N = new dx4(this, gx4Var, (byte) 0);
            gx4Var.O = new dx4(this, gx4Var, (byte) 1);
            int i4 = i - 2;
            if (kx4Var.d0) {
                if (i4 == 0) {
                    gx4Var.f(-1, false, false);
                    gx4Var.e(arrayList2.size(), (kgb) arrayList2.get(0));
                    return;
                }
                i4 = i - 3;
            } else if (kx4Var.e0) {
                if (i4 >= 0 && i4 < arrayList2.size()) {
                    gx4Var.f(-1, false, false);
                    gx4Var.e(0, (kgb) arrayList2.get(i4));
                    return;
                }
                i4 -= arrayList2.size();
            }
            List list = kx4Var.g0;
            if (list != null && i4 >= 0 && i4 < list.size()) {
                vt6 vt6Var = (vt6) kx4Var.g0.get(i4);
                if (arrayList.isEmpty() && !kx4Var.R) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int indexOf = arrayList.indexOf(vt6Var);
                if (gx4Var.T != vt6Var) {
                    z4 = false;
                }
                gx4Var.f(indexOf, z3, z4);
                gx4Var.T = vt6Var;
                if (vt6Var != null && vt6Var.b && !vt6Var.d()) {
                    str = am.h0(vt6Var.E, false, false);
                } else {
                    str = null;
                }
                gx4Var.g(str);
                gx4Var.G = null;
                if (vt6Var == null) {
                    gx4Var.P = null;
                } else if (vt6Var.b) {
                    gx4Var.P = jh6.M0(2131753918, null) + ", " + jh6.z(vt6Var.E);
                } else {
                    gx4Var.P = jh6.M0(2131753933, null);
                }
                gx4Var.b(vt6Var);
                gx4Var.invalidate();
                if (kx4Var.N) {
                    gx4Var.J.setOnClickListener(new c0(this, vt6Var, gx4Var, (byte) 29));
                }
            }
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        View gx4Var;
        float f;
        float f2;
        kx4 kx4Var = this.c;
        if (i == 0) {
            gx4Var = new hx4(kx4Var, kx4Var.getContext());
        } else if (i == 1) {
            Context context = kx4Var.getContext();
            boolean z = kx4Var.M;
            b6 b6Var = new b6(context, (byte) 15);
            if (z) {
                f = 14.0f;
            } else {
                f = 16.0f;
            }
            b6Var.setPadding(am.M(f), am.M(16.0f), am.M(8.0f), am.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(am.o());
            textView.setText(kx4Var.getTitle());
            if (z) {
                f2 = 32.0f;
            } else {
                f2 = 0.0f;
            }
            b6Var.addView(textView, b1f.d(-1, -1.0f, 119, 0.0f, 0.0f, f2, 0.0f));
            kx4Var.l0 = b6Var;
            gx4Var = b6Var;
        } else {
            gx4Var = new gx4(kx4Var.getContext(), kx4Var.b, kx4Var.P, kx4Var.N);
        }
        return new zf9(gx4Var);
    }

    @Override
    public final void y(zf9 zf9Var) {
        boolean z;
        kx4 kx4Var = this.c;
        ArrayList arrayList = kx4Var.k0;
        if (zf9Var.f == 2) {
            gx4 gx4Var = (gx4) zf9Var.a;
            Object obj = gx4Var.T;
            if (obj instanceof vt6) {
                vt6 vt6Var = (vt6) obj;
                if (arrayList.isEmpty() && !kx4Var.R) {
                    z = false;
                } else {
                    z = true;
                }
                gx4Var.f(arrayList.indexOf(vt6Var), z, false);
                return;
            }
            gx4Var.f(-1, false, false);
        }
    }
}
