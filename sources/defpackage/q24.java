package defpackage;
public final class q24 implements kqc {
    public final boolean a;
    public final y44 b;

    public q24(y44 y44Var, boolean z) {
        this.b = y44Var;
        this.a = z;
    }

    @Override
    public final void a(int i) {
        boolean z;
        int i2;
        y44 y44Var = this.b;
        n24 n24Var = y44Var.h;
        boolean z2 = false;
        if (n24Var != null) {
            int currentItem = n24Var.getCurrentItem();
            if (currentItem == 2) {
                i2 = 1;
            } else if (currentItem == 1) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            if (y44Var.B1 != i2) {
                y44Var.B1 = i2;
                li7.d1().edit().putInt("selected_page", i2).commit();
            }
        }
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        y44Var.L(z, true);
        if (i == 2 && (this.a || y44Var.w0)) {
            z2 = true;
        }
        y44Var.Q(z2, true);
        if (y44Var.u1.z()) {
            if (i == 0) {
                z14 z14Var = y44Var.W;
                if (z14Var != null) {
                    z14Var.d.requestFocus();
                }
            } else if (i == 1) {
                e24 e24Var = y44Var.p0;
                if (e24Var != null) {
                    e24Var.d.requestFocus();
                }
            } else {
                k24 k24Var = y44Var.H0;
                if (k24Var != null) {
                    k24Var.d.requestFocus();
                }
            }
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        m44 m44Var;
        m44 m44Var2;
        int i3;
        int i4;
        int i5;
        y44 y44Var = this.b;
        m44 m44Var3 = y44Var.H0;
        m44 m44Var4 = y44Var.p0;
        m44 m44Var5 = y44Var.W;
        m24 m24Var = y44Var.D0;
        h24 h24Var = y44Var.E0;
        g34 g34Var = y44Var.q0;
        c24 c24Var = y44Var.i0;
        l34 l34Var = y44Var.Q;
        int i6 = 2;
        boolean z = true;
        if (y44Var.y0 != null && y44Var.h0 != null) {
            int i7 = 8;
            if (i == 0) {
                l34Var.setVisibility(0);
                int i8 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i8 == 0) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                c24Var.setVisibility(i4);
                if (i8 == 0) {
                    i5 = 8;
                } else {
                    i5 = 0;
                }
                g34Var.setVisibility(i5);
                h24Var.setVisibility(8);
                if (m24Var != null) {
                    m24Var.setVisibility(8);
                }
            } else if (i == 1) {
                l34Var.setVisibility(8);
                c24Var.setVisibility(0);
                g34Var.setVisibility(0);
                int i9 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i9 == 0) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                h24Var.setVisibility(i3);
                if (m24Var != null) {
                    if (i9 != 0) {
                        i7 = 0;
                    }
                    m24Var.setVisibility(i7);
                }
            } else if (i == 2) {
                l34Var.setVisibility(8);
                c24Var.setVisibility(8);
                g34Var.setVisibility(8);
                h24Var.setVisibility(0);
                if (m24Var != null) {
                    m24Var.setVisibility(0);
                }
            }
        }
        y44Var.getMeasuredWidth();
        y44Var.getPaddingLeft();
        y44Var.getPaddingRight();
        z34 z34Var = y44Var.u1;
        if (z34Var != null) {
            if (i == 1) {
                if (i2 == 0) {
                    i6 = 0;
                }
                z34Var.r(i6);
            } else if (i == 2) {
                z34Var.r(3);
            } else {
                z34Var.r(0);
            }
        }
        y44Var.M(true);
        int currentItem = y44Var.h.getCurrentItem();
        if (currentItem == 0) {
            m44Var = m44Var5;
        } else if (currentItem == 1) {
            m44Var = m44Var4;
        } else {
            m44Var = m44Var3;
        }
        String obj = m44Var.d.getText().toString();
        for (int i10 = 0; i10 < 3; i10++) {
            if (i10 == 0) {
                m44Var2 = m44Var5;
            } else if (i10 == 1) {
                m44Var2 = m44Var4;
            } else {
                m44Var2 = m44Var3;
            }
            if (m44Var2 != null) {
                k44 k44Var = m44Var2.d;
                if (m44Var2 != m44Var && k44Var != null && !k44Var.getText().toString().equals(obj)) {
                    k44Var.setText(obj);
                    k44Var.setSelection(obj.length());
                }
            }
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        y44Var.R(z);
        y44Var.Z();
    }

    @Override
    public final void c(int i) {
    }
}
