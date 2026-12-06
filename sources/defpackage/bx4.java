package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
public final class bx4 extends kd9 {
    public final hx4 c;

    public bx4(hx4 hx4Var) {
        this.c = hx4Var;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        if (ef9Var.f == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        ct6 ct6Var;
        int i2 = i - 2;
        hx4 hx4Var = this.c;
        ArrayList arrayList = hx4Var.c0;
        if (hx4Var.d0) {
            if (i2 != 0) {
                i2 = i - 3;
            } else {
                return null;
            }
        } else if (hx4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return fg6.e0(((ufb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = hx4Var.g0;
        if (list != null && i2 >= 0 && i2 < list.size() && (ct6Var = (ct6) hx4Var.g0.get(i2)) != null) {
            long j = ct6Var.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return fg6.e0(j, true);
        }
        return null;
    }

    @Override
    public final void G(ce9 ce9Var, float f, int[] iArr) {
        int i;
        int e = e();
        hx4 hx4Var = this.c;
        ds0 ds0Var = hx4Var.e;
        float f2 = ds0Var.J;
        int width = (int) (((int) (((ce9Var.getWidth() - ce9Var.getPaddingLeft()) - ce9Var.getPaddingRight()) / f2)) * hx4Var.P);
        int ceil = (int) Math.ceil(e / f2);
        float W1 = (ul.W1(f, 0, Math.max(0, i - ((ul.q.y - ce9Var.getPaddingTop()) - ce9Var.getPaddingBottom()))) / (ceil * width)) * ceil;
        int round = Math.round(W1);
        iArr[0] = Math.max(0, ds0Var.J * round) + 2;
        iArr[1] = ce9Var.getPaddingTop() + ((int) ((W1 - round) * width));
    }

    @Override
    public final float H(ce9 ce9Var) {
        hx4 hx4Var;
        int e = e();
        float f = this.c.e.J;
        return (Math.max(0, ce9Var.computeVerticalScrollOffset() - hx4Var.getPadding()) - ce9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (((ce9Var.getWidth() - ce9Var.getPaddingLeft()) - ce9Var.getPaddingRight()) / f)) * hx4Var.P))) - (ul.q.y - ce9Var.getPaddingTop()));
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
        hx4 hx4Var = this.c;
        List list = hx4Var.g0;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        if (hx4Var.d0) {
            return size + 1;
        }
        if (hx4Var.e0) {
            return hx4Var.c0.size() + size;
        }
        return size;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        hx4 hx4Var = this.c;
        ArrayList arrayList = hx4Var.k0;
        ArrayList arrayList2 = hx4Var.c0;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        int i3 = -1;
        if (i2 == 0) {
            ex4 ex4Var = (ex4) view;
            if (i == 0) {
                i3 = hx4Var.getPadding();
            }
            ex4Var.a = i3;
        } else if (i2 == 2) {
            dx4 dx4Var = (dx4) view;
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
            dx4Var.V = z;
            dx4Var.W = z2;
            dx4Var.N = new ax4(this, dx4Var, (byte) 0);
            dx4Var.O = new ax4(this, dx4Var, (byte) 1);
            int i4 = i - 2;
            if (hx4Var.d0) {
                if (i4 == 0) {
                    dx4Var.f(-1, false, false);
                    dx4Var.e(arrayList2.size(), (ufb) arrayList2.get(0));
                    return;
                }
                i4 = i - 3;
            } else if (hx4Var.e0) {
                if (i4 >= 0 && i4 < arrayList2.size()) {
                    dx4Var.f(-1, false, false);
                    dx4Var.e(0, (ufb) arrayList2.get(i4));
                    return;
                }
                i4 -= arrayList2.size();
            }
            List list = hx4Var.g0;
            if (list != null && i4 >= 0 && i4 < list.size()) {
                ct6 ct6Var = (ct6) hx4Var.g0.get(i4);
                if (arrayList.isEmpty() && !hx4Var.R) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int indexOf = arrayList.indexOf(ct6Var);
                if (dx4Var.T != ct6Var) {
                    z4 = false;
                }
                dx4Var.f(indexOf, z3, z4);
                dx4Var.T = ct6Var;
                if (ct6Var != null && ct6Var.b && !ct6Var.d()) {
                    str = ul.h0(ct6Var.E, false, false);
                } else {
                    str = null;
                }
                dx4Var.g(str);
                dx4Var.G = null;
                if (ct6Var == null) {
                    dx4Var.P = null;
                } else if (ct6Var.b) {
                    dx4Var.P = fg6.M0(2131753918, null) + ", " + fg6.z(ct6Var.E);
                } else {
                    dx4Var.P = fg6.M0(2131753933, null);
                }
                dx4Var.b(ct6Var);
                dx4Var.invalidate();
                if (hx4Var.N) {
                    dx4Var.J.setOnClickListener(new c0(this, ct6Var, dx4Var, (byte) 29));
                }
            }
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        View dx4Var;
        float f;
        float f2;
        hx4 hx4Var = this.c;
        if (i == 0) {
            dx4Var = new ex4(hx4Var, hx4Var.getContext());
        } else if (i == 1) {
            Context context = hx4Var.getContext();
            boolean z = hx4Var.M;
            b6 b6Var = new b6(context, (byte) 15);
            if (z) {
                f = 14.0f;
            } else {
                f = 16.0f;
            }
            b6Var.setPadding(ul.M(f), ul.M(16.0f), ul.M(8.0f), ul.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(ul.o());
            textView.setText(hx4Var.getTitle());
            if (z) {
                f2 = 32.0f;
            } else {
                f2 = 0.0f;
            }
            b6Var.addView(textView, n0f.d(-1, -1.0f, 119, 0.0f, 0.0f, f2, 0.0f));
            hx4Var.l0 = b6Var;
            dx4Var = b6Var;
        } else {
            dx4Var = new dx4(hx4Var.getContext(), hx4Var.b, hx4Var.P, hx4Var.N);
        }
        return new ef9(dx4Var);
    }

    @Override
    public final void y(ef9 ef9Var) {
        boolean z;
        hx4 hx4Var = this.c;
        ArrayList arrayList = hx4Var.k0;
        if (ef9Var.f == 2) {
            dx4 dx4Var = (dx4) ef9Var.a;
            Object obj = dx4Var.T;
            if (obj instanceof ct6) {
                ct6 ct6Var = (ct6) obj;
                if (arrayList.isEmpty() && !hx4Var.R) {
                    z = false;
                } else {
                    z = true;
                }
                dx4Var.f(arrayList.indexOf(ct6Var), z, false);
                return;
            }
            dx4Var.f(-1, false, false);
        }
    }
}
