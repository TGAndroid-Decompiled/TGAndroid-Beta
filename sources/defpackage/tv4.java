package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
public final class tv4 extends bb9 {
    public final zv4 c;

    public tv4(zv4 zv4Var) {
        this.c = zv4Var;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        if (yc9Var.f == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        sr6 sr6Var;
        int i2 = i - 2;
        zv4 zv4Var = this.c;
        ArrayList arrayList = zv4Var.c0;
        if (zv4Var.d0) {
            if (i2 != 0) {
                i2 = i - 3;
            } else {
                return null;
            }
        } else if (zv4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return ve6.e0(((cdb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = zv4Var.g0;
        if (list != null && i2 >= 0 && i2 < list.size() && (sr6Var = (sr6) zv4Var.g0.get(i2)) != null) {
            long j = sr6Var.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return ve6.e0(j, true);
        }
        return null;
    }

    @Override
    public final void G(tb9 tb9Var, float f, int[] iArr) {
        int i;
        int e = e();
        zv4 zv4Var = this.c;
        lr0 lr0Var = zv4Var.e;
        float f2 = lr0Var.J;
        int width = (int) (((int) (((tb9Var.getWidth() - tb9Var.getPaddingLeft()) - tb9Var.getPaddingRight()) / f2)) * zv4Var.P);
        int ceil = (int) Math.ceil(e / f2);
        float V1 = (gl.V1(f, 0, Math.max(0, i - ((gl.q.y - tb9Var.getPaddingTop()) - tb9Var.getPaddingBottom()))) / (ceil * width)) * ceil;
        int round = Math.round(V1);
        iArr[0] = Math.max(0, lr0Var.J * round) + 2;
        iArr[1] = tb9Var.getPaddingTop() + ((int) ((V1 - round) * width));
    }

    @Override
    public final float H(tb9 tb9Var) {
        zv4 zv4Var;
        int e = e();
        float f = this.c.e.J;
        return (Math.max(0, tb9Var.computeVerticalScrollOffset() - zv4Var.getPadding()) - tb9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (((tb9Var.getWidth() - tb9Var.getPaddingLeft()) - tb9Var.getPaddingRight()) / f)) * zv4Var.P))) - (gl.q.y - tb9Var.getPaddingTop()));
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
        zv4 zv4Var = this.c;
        List list = zv4Var.g0;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        if (zv4Var.d0) {
            return size + 1;
        }
        if (zv4Var.e0) {
            return zv4Var.c0.size() + size;
        }
        return size;
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        zv4 zv4Var = this.c;
        ArrayList arrayList = zv4Var.k0;
        ArrayList arrayList2 = zv4Var.c0;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        int i3 = -1;
        if (i2 == 0) {
            wv4 wv4Var = (wv4) view;
            if (i == 0) {
                i3 = zv4Var.getPadding();
            }
            wv4Var.a = i3;
        } else if (i2 == 2) {
            vv4 vv4Var = (vv4) view;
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
            vv4Var.V = z;
            vv4Var.W = z2;
            vv4Var.N = new sv4(this, vv4Var, (byte) 0);
            vv4Var.O = new sv4(this, vv4Var, (byte) 1);
            int i4 = i - 2;
            if (zv4Var.d0) {
                if (i4 == 0) {
                    vv4Var.f(-1, false, false);
                    vv4Var.e(arrayList2.size(), (cdb) arrayList2.get(0));
                    return;
                }
                i4 = i - 3;
            } else if (zv4Var.e0) {
                if (i4 >= 0 && i4 < arrayList2.size()) {
                    vv4Var.f(-1, false, false);
                    vv4Var.e(0, (cdb) arrayList2.get(i4));
                    return;
                }
                i4 -= arrayList2.size();
            }
            List list = zv4Var.g0;
            if (list != null && i4 >= 0 && i4 < list.size()) {
                sr6 sr6Var = (sr6) zv4Var.g0.get(i4);
                if (arrayList.isEmpty() && !zv4Var.R) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int indexOf = arrayList.indexOf(sr6Var);
                if (vv4Var.T != sr6Var) {
                    z4 = false;
                }
                vv4Var.f(indexOf, z3, z4);
                vv4Var.T = sr6Var;
                if (sr6Var != null && sr6Var.b && !sr6Var.d()) {
                    str = gl.h0(sr6Var.E, false, false);
                } else {
                    str = null;
                }
                vv4Var.g(str);
                vv4Var.G = null;
                if (sr6Var == null) {
                    vv4Var.P = null;
                } else if (sr6Var.b) {
                    vv4Var.P = ve6.M0(2131753918, null) + ", " + ve6.z(sr6Var.E);
                } else {
                    vv4Var.P = ve6.M0(2131753933, null);
                }
                vv4Var.b(sr6Var);
                vv4Var.invalidate();
                if (zv4Var.N) {
                    vv4Var.J.setOnClickListener(new c0(this, sr6Var, vv4Var, (byte) 29));
                }
            }
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        View vv4Var;
        float f;
        float f2;
        zv4 zv4Var = this.c;
        if (i == 0) {
            vv4Var = new wv4(zv4Var, zv4Var.getContext());
        } else if (i == 1) {
            Context context = zv4Var.getContext();
            boolean z = zv4Var.M;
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
            textView.setText(zv4Var.getTitle());
            if (z) {
                f2 = 32.0f;
            } else {
                f2 = 0.0f;
            }
            b6Var.addView(textView, uxe.d(-1, -1.0f, 119, 0.0f, 0.0f, f2, 0.0f));
            zv4Var.l0 = b6Var;
            vv4Var = b6Var;
        } else {
            vv4Var = new vv4(zv4Var.getContext(), zv4Var.b, zv4Var.P, zv4Var.N);
        }
        return new yc9(vv4Var);
    }

    @Override
    public final void y(yc9 yc9Var) {
        boolean z;
        zv4 zv4Var = this.c;
        ArrayList arrayList = zv4Var.k0;
        if (yc9Var.f == 2) {
            vv4 vv4Var = (vv4) yc9Var.a;
            Object obj = vv4Var.T;
            if (obj instanceof sr6) {
                sr6 sr6Var = (sr6) obj;
                if (arrayList.isEmpty() && !zv4Var.R) {
                    z = false;
                } else {
                    z = true;
                }
                vv4Var.f(arrayList.indexOf(sr6Var), z, false);
                return;
            }
            vv4Var.f(-1, false, false);
        }
    }
}
