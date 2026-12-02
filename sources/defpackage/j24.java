package defpackage;
public final class j24 implements eoc {
    public final boolean a;
    public final r44 b;

    public j24(r44 r44Var, boolean z) {
        this.b = r44Var;
        this.a = z;
    }

    @Override
    public final void a(int i) {
        boolean z;
        int i2;
        r44 r44Var = this.b;
        g24 g24Var = r44Var.h;
        boolean z2 = false;
        if (g24Var != null) {
            int currentItem = g24Var.getCurrentItem();
            if (currentItem == 2) {
                i2 = 1;
            } else if (currentItem == 1) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            if (r44Var.B1 != i2) {
                r44Var.B1 = i2;
                zg7.d1().edit().putInt("selected_page", i2).commit();
            }
        }
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        r44Var.L(z, true);
        if (i == 2 && (this.a || r44Var.w0)) {
            z2 = true;
        }
        r44Var.Q(z2, true);
        if (r44Var.u1.z()) {
            if (i == 0) {
                r14 r14Var = r44Var.W;
                if (r14Var != null) {
                    r14Var.d.requestFocus();
                }
            } else if (i == 1) {
                w14 w14Var = r44Var.p0;
                if (w14Var != null) {
                    w14Var.d.requestFocus();
                }
            } else {
                d24 d24Var = r44Var.H0;
                if (d24Var != null) {
                    d24Var.d.requestFocus();
                }
            }
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        f44 f44Var;
        f44 f44Var2;
        int i3;
        int i4;
        int i5;
        r44 r44Var = this.b;
        f44 f44Var3 = r44Var.H0;
        f44 f44Var4 = r44Var.p0;
        f44 f44Var5 = r44Var.W;
        f24 f24Var = r44Var.D0;
        z14 z14Var = r44Var.E0;
        z24 z24Var = r44Var.q0;
        u14 u14Var = r44Var.i0;
        e34 e34Var = r44Var.Q;
        int i6 = 2;
        boolean z = true;
        if (r44Var.y0 != null && r44Var.h0 != null) {
            int i7 = 8;
            if (i == 0) {
                e34Var.setVisibility(0);
                int i8 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i8 == 0) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                u14Var.setVisibility(i4);
                if (i8 == 0) {
                    i5 = 8;
                } else {
                    i5 = 0;
                }
                z24Var.setVisibility(i5);
                z14Var.setVisibility(8);
                if (f24Var != null) {
                    f24Var.setVisibility(8);
                }
            } else if (i == 1) {
                e34Var.setVisibility(8);
                u14Var.setVisibility(0);
                z24Var.setVisibility(0);
                int i9 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i9 == 0) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                z14Var.setVisibility(i3);
                if (f24Var != null) {
                    if (i9 != 0) {
                        i7 = 0;
                    }
                    f24Var.setVisibility(i7);
                }
            } else if (i == 2) {
                e34Var.setVisibility(8);
                u14Var.setVisibility(8);
                z24Var.setVisibility(8);
                z14Var.setVisibility(0);
                if (f24Var != null) {
                    f24Var.setVisibility(0);
                }
            }
        }
        r44Var.getMeasuredWidth();
        r44Var.getPaddingLeft();
        r44Var.getPaddingRight();
        s34 s34Var = r44Var.u1;
        if (s34Var != null) {
            if (i == 1) {
                if (i2 == 0) {
                    i6 = 0;
                }
                s34Var.r(i6);
            } else if (i == 2) {
                s34Var.r(3);
            } else {
                s34Var.r(0);
            }
        }
        r44Var.M(true);
        int currentItem = r44Var.h.getCurrentItem();
        if (currentItem == 0) {
            f44Var = f44Var5;
        } else if (currentItem == 1) {
            f44Var = f44Var4;
        } else {
            f44Var = f44Var3;
        }
        String obj = f44Var.d.getText().toString();
        for (int i10 = 0; i10 < 3; i10++) {
            if (i10 == 0) {
                f44Var2 = f44Var5;
            } else if (i10 == 1) {
                f44Var2 = f44Var4;
            } else {
                f44Var2 = f44Var3;
            }
            if (f44Var2 != null) {
                d44 d44Var = f44Var2.d;
                if (f44Var2 != f44Var && d44Var != null && !d44Var.getText().toString().equals(obj)) {
                    d44Var.setText(obj);
                    d44Var.setSelection(obj.length());
                }
            }
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        r44Var.R(z);
        r44Var.Z();
    }

    @Override
    public final void c(int i) {
    }
}
