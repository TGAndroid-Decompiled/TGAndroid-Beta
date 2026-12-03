package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
public final class lw4 extends tb9 {
    public final rw4 c;

    public lw4(rw4 rw4Var) {
        this.c = rw4Var;
    }

    @Override
    public final boolean D(od9 od9Var) {
        if (od9Var.f == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        ks6 ks6Var;
        int i2 = i - 2;
        rw4 rw4Var = this.c;
        ArrayList arrayList = rw4Var.c0;
        if (rw4Var.d0) {
            if (i2 != 0) {
                i2 = i - 3;
            } else {
                return null;
            }
        } else if (rw4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return of6.e0(((vdb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = rw4Var.g0;
        if (list != null && i2 >= 0 && i2 < list.size() && (ks6Var = (ks6) rw4Var.g0.get(i2)) != null) {
            long j = ks6Var.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return of6.e0(j, true);
        }
        return null;
    }

    @Override
    public final void G(lc9 lc9Var, float f, int[] iArr) {
        int i;
        int e = e();
        rw4 rw4Var = this.c;
        xr0 xr0Var = rw4Var.e;
        float f2 = xr0Var.J;
        int width = (int) (((int) (((lc9Var.getWidth() - lc9Var.getPaddingLeft()) - lc9Var.getPaddingRight()) / f2)) * rw4Var.P);
        int ceil = (int) Math.ceil(e / f2);
        float V1 = (ol.V1(f, 0, Math.max(0, i - ((ol.q.y - lc9Var.getPaddingTop()) - lc9Var.getPaddingBottom()))) / (ceil * width)) * ceil;
        int round = Math.round(V1);
        iArr[0] = Math.max(0, xr0Var.J * round) + 2;
        iArr[1] = lc9Var.getPaddingTop() + ((int) ((V1 - round) * width));
    }

    @Override
    public final float H(lc9 lc9Var) {
        rw4 rw4Var;
        int e = e();
        float f = this.c.e.J;
        return (Math.max(0, lc9Var.computeVerticalScrollOffset() - rw4Var.getPadding()) - lc9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (((lc9Var.getWidth() - lc9Var.getPaddingLeft()) - lc9Var.getPaddingRight()) / f)) * rw4Var.P))) - (ol.q.y - lc9Var.getPaddingTop()));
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
        rw4 rw4Var = this.c;
        List list = rw4Var.g0;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        if (rw4Var.d0) {
            return size + 1;
        }
        if (rw4Var.e0) {
            return rw4Var.c0.size() + size;
        }
        return size;
    }

    @Override
    public final void t(od9 od9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        rw4 rw4Var = this.c;
        ArrayList arrayList = rw4Var.k0;
        ArrayList arrayList2 = rw4Var.c0;
        int i2 = od9Var.f;
        View view = od9Var.a;
        int i3 = -1;
        if (i2 == 0) {
            ow4 ow4Var = (ow4) view;
            if (i == 0) {
                i3 = rw4Var.getPadding();
            }
            ow4Var.a = i3;
        } else if (i2 == 2) {
            nw4 nw4Var = (nw4) view;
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
            nw4Var.V = z;
            nw4Var.W = z2;
            nw4Var.N = new kw4(this, nw4Var, (byte) 0);
            nw4Var.O = new kw4(this, nw4Var, (byte) 1);
            int i4 = i - 2;
            if (rw4Var.d0) {
                if (i4 == 0) {
                    nw4Var.f(-1, false, false);
                    nw4Var.e(arrayList2.size(), (vdb) arrayList2.get(0));
                    return;
                }
                i4 = i - 3;
            } else if (rw4Var.e0) {
                if (i4 >= 0 && i4 < arrayList2.size()) {
                    nw4Var.f(-1, false, false);
                    nw4Var.e(0, (vdb) arrayList2.get(i4));
                    return;
                }
                i4 -= arrayList2.size();
            }
            List list = rw4Var.g0;
            if (list != null && i4 >= 0 && i4 < list.size()) {
                ks6 ks6Var = (ks6) rw4Var.g0.get(i4);
                if (arrayList.isEmpty() && !rw4Var.R) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int indexOf = arrayList.indexOf(ks6Var);
                if (nw4Var.T != ks6Var) {
                    z4 = false;
                }
                nw4Var.f(indexOf, z3, z4);
                nw4Var.T = ks6Var;
                if (ks6Var != null && ks6Var.b && !ks6Var.d()) {
                    str = ol.h0(ks6Var.E, false, false);
                } else {
                    str = null;
                }
                nw4Var.g(str);
                nw4Var.G = null;
                if (ks6Var == null) {
                    nw4Var.P = null;
                } else if (ks6Var.b) {
                    nw4Var.P = of6.M0(2131753918, null) + ", " + of6.z(ks6Var.E);
                } else {
                    nw4Var.P = of6.M0(2131753933, null);
                }
                nw4Var.b(ks6Var);
                nw4Var.invalidate();
                if (rw4Var.N) {
                    nw4Var.J.setOnClickListener(new c0(this, ks6Var, nw4Var, (byte) 29));
                }
            }
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        View nw4Var;
        float f;
        float f2;
        rw4 rw4Var = this.c;
        if (i == 0) {
            nw4Var = new ow4(rw4Var, rw4Var.getContext());
        } else if (i == 1) {
            Context context = rw4Var.getContext();
            boolean z = rw4Var.M;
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
            textView.setText(rw4Var.getTitle());
            if (z) {
                f2 = 32.0f;
            } else {
                f2 = 0.0f;
            }
            b6Var.addView(textView, sye.d(-1, -1.0f, 119, 0.0f, 0.0f, f2, 0.0f));
            rw4Var.l0 = b6Var;
            nw4Var = b6Var;
        } else {
            nw4Var = new nw4(rw4Var.getContext(), rw4Var.b, rw4Var.P, rw4Var.N);
        }
        return new od9(nw4Var);
    }

    @Override
    public final void y(od9 od9Var) {
        boolean z;
        rw4 rw4Var = this.c;
        ArrayList arrayList = rw4Var.k0;
        if (od9Var.f == 2) {
            nw4 nw4Var = (nw4) od9Var.a;
            Object obj = nw4Var.T;
            if (obj instanceof ks6) {
                ks6 ks6Var = (ks6) obj;
                if (arrayList.isEmpty() && !rw4Var.R) {
                    z = false;
                } else {
                    z = true;
                }
                nw4Var.f(arrayList.indexOf(ks6Var), z, false);
                return;
            }
            nw4Var.f(-1, false, false);
        }
    }
}
