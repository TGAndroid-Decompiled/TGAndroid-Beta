package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
public final class hw4 extends za9 {
    public final nw4 c;

    public hw4(nw4 nw4Var) {
        this.c = nw4Var;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        if (rc9Var.f == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        ds6 ds6Var;
        int i2 = i - 2;
        nw4 nw4Var = this.c;
        ArrayList arrayList = nw4Var.f0;
        if (nw4Var.g0) {
            if (i2 != 0) {
                i2 = i - 3;
            } else {
                return null;
            }
        } else if (nw4Var.h0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return rf6.e0(((bbb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = nw4Var.j0;
        if (list != null && i2 >= 0 && i2 < list.size() && (ds6Var = (ds6) nw4Var.j0.get(i2)) != null) {
            long j = ds6Var.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return rf6.e0(j, true);
        }
        return null;
    }

    @Override
    public final void G(rb9 rb9Var, float f, int[] iArr) {
        int i;
        int e = e();
        nw4 nw4Var = this.c;
        o22 o22Var = nw4Var.e;
        float f2 = o22Var.J;
        int width = (int) (((int) (((rb9Var.getWidth() - rb9Var.getPaddingLeft()) - rb9Var.getPaddingRight()) / f2)) * nw4Var.S);
        int ceil = (int) Math.ceil(e / f2);
        float Y1 = (pm.Y1(f, 0, Math.max(0, i - ((pm.q.y - rb9Var.getPaddingTop()) - rb9Var.getPaddingBottom()))) / (ceil * width)) * ceil;
        int round = Math.round(Y1);
        iArr[0] = Math.max(0, o22Var.J * round) + 2;
        iArr[1] = rb9Var.getPaddingTop() + ((int) ((Y1 - round) * width));
    }

    @Override
    public final float H(rb9 rb9Var) {
        nw4 nw4Var;
        int e = e();
        float f = this.c.e.J;
        return (Math.max(0, rb9Var.computeVerticalScrollOffset() - nw4Var.getPadding()) - rb9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (((rb9Var.getWidth() - rb9Var.getPaddingLeft()) - rb9Var.getPaddingRight()) / f)) * nw4Var.S))) - (pm.q.y - rb9Var.getPaddingTop()));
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
        nw4 nw4Var = this.c;
        List list = nw4Var.j0;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        if (nw4Var.g0) {
            return size + 1;
        }
        if (nw4Var.h0) {
            return nw4Var.f0.size() + size;
        }
        return size;
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        nw4 nw4Var = this.c;
        ArrayList arrayList = nw4Var.n0;
        ArrayList arrayList2 = nw4Var.f0;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        int i3 = -1;
        if (i2 == 0) {
            kw4 kw4Var = (kw4) view;
            if (i == 0) {
                i3 = nw4Var.getPadding();
            }
            kw4Var.a = i3;
        } else if (i2 == 2) {
            jw4 jw4Var = (jw4) view;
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
            jw4Var.b0 = z;
            jw4Var.c0 = z2;
            jw4Var.Q = new gw4(this, jw4Var, (byte) 0);
            jw4Var.R = new gw4(this, jw4Var, (byte) 1);
            int i4 = i - 2;
            if (nw4Var.g0) {
                if (i4 == 0) {
                    jw4Var.f(-1, false, false);
                    jw4Var.e(arrayList2.size(), (bbb) arrayList2.get(0));
                    return;
                }
                i4 = i - 3;
            } else if (nw4Var.h0) {
                if (i4 >= 0 && i4 < arrayList2.size()) {
                    jw4Var.f(-1, false, false);
                    jw4Var.e(0, (bbb) arrayList2.get(i4));
                    return;
                }
                i4 -= arrayList2.size();
            }
            List list = nw4Var.j0;
            if (list != null && i4 >= 0 && i4 < list.size()) {
                ds6 ds6Var = (ds6) nw4Var.j0.get(i4);
                if (arrayList.isEmpty() && !nw4Var.U) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int indexOf = arrayList.indexOf(ds6Var);
                if (jw4Var.W != ds6Var) {
                    z4 = false;
                }
                jw4Var.f(indexOf, z3, z4);
                jw4Var.W = ds6Var;
                if (ds6Var != null && ds6Var.b && !ds6Var.d()) {
                    str = pm.h0(ds6Var.E, false, false);
                } else {
                    str = null;
                }
                jw4Var.g(str);
                jw4Var.J = null;
                if (ds6Var == null) {
                    jw4Var.S = null;
                } else if (ds6Var.b) {
                    jw4Var.S = rf6.M0(2131753886, null) + ", " + rf6.z(ds6Var.E);
                } else {
                    jw4Var.S = rf6.M0(2131753901, null);
                }
                jw4Var.b(ds6Var);
                jw4Var.invalidate();
                if (nw4Var.Q) {
                    jw4Var.M.setOnClickListener(new b0(this, ds6Var, jw4Var, (byte) 29));
                }
            }
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        View jw4Var;
        float f;
        float f2;
        nw4 nw4Var = this.c;
        if (i == 0) {
            jw4Var = new kw4(nw4Var, nw4Var.getContext());
        } else if (i == 1) {
            Context context = nw4Var.getContext();
            boolean z = nw4Var.P;
            c6 c6Var = new c6(context, (byte) 17);
            if (z) {
                f = 14.0f;
            } else {
                f = 16.0f;
            }
            c6Var.setPadding(pm.M(f), pm.M(16.0f), pm.M(8.0f), pm.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(pm.o());
            textView.setText(nw4Var.getTitle());
            if (z) {
                f2 = 32.0f;
            } else {
                f2 = 0.0f;
            }
            c6Var.addView(textView, g2i.d(-1, -1.0f, 119, 0.0f, 0.0f, f2, 0.0f));
            nw4Var.o0 = c6Var;
            jw4Var = c6Var;
        } else {
            jw4Var = new jw4(nw4Var.getContext(), nw4Var.b, nw4Var.S, nw4Var.Q);
        }
        return new rc9(jw4Var);
    }

    @Override
    public final void y(rc9 rc9Var) {
        boolean z;
        nw4 nw4Var = this.c;
        ArrayList arrayList = nw4Var.n0;
        if (rc9Var.f == 2) {
            jw4 jw4Var = (jw4) rc9Var.a;
            Object obj = jw4Var.W;
            if (obj instanceof ds6) {
                ds6 ds6Var = (ds6) obj;
                if (arrayList.isEmpty() && !nw4Var.U) {
                    z = false;
                } else {
                    z = true;
                }
                jw4Var.f(arrayList.indexOf(ds6Var), z, false);
                return;
            }
            jw4Var.f(-1, false, false);
        }
    }
}
