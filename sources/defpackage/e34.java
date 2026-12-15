package defpackage;
public final class e34 implements dsc {
    public final boolean a;
    public final m54 b;

    public e34(m54 m54Var, boolean z) {
        this.b = m54Var;
        this.a = z;
    }

    @Override
    public final void a(int i) {
        boolean z;
        int i2;
        m54 m54Var = this.b;
        b34 b34Var = m54Var.h;
        boolean z2 = false;
        if (b34Var != null) {
            int currentItem = b34Var.getCurrentItem();
            if (currentItem == 2) {
                i2 = 1;
            } else if (currentItem == 1) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            if (m54Var.B1 != i2) {
                m54Var.B1 = i2;
                ij7.d1().edit().putInt("selected_page", i2).commit();
            }
        }
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        m54Var.L(z, true);
        if (i == 2 && (this.a || m54Var.w0)) {
            z2 = true;
        }
        m54Var.Q(z2, true);
        if (m54Var.u1.z()) {
            if (i == 0) {
                m24 m24Var = m54Var.W;
                if (m24Var != null) {
                    m24Var.d.requestFocus();
                }
            } else if (i == 1) {
                r24 r24Var = m54Var.p0;
                if (r24Var != null) {
                    r24Var.d.requestFocus();
                }
            } else {
                y24 y24Var = m54Var.H0;
                if (y24Var != null) {
                    y24Var.d.requestFocus();
                }
            }
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        a54 a54Var;
        a54 a54Var2;
        int i3;
        int i4;
        int i5;
        m54 m54Var = this.b;
        a54 a54Var3 = m54Var.H0;
        a54 a54Var4 = m54Var.p0;
        a54 a54Var5 = m54Var.W;
        a34 a34Var = m54Var.D0;
        u24 u24Var = m54Var.E0;
        u34 u34Var = m54Var.q0;
        p24 p24Var = m54Var.i0;
        z34 z34Var = m54Var.Q;
        int i6 = 2;
        boolean z = true;
        if (m54Var.y0 != null && m54Var.h0 != null) {
            int i7 = 8;
            if (i == 0) {
                z34Var.setVisibility(0);
                int i8 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i8 == 0) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                p24Var.setVisibility(i4);
                if (i8 == 0) {
                    i5 = 8;
                } else {
                    i5 = 0;
                }
                u34Var.setVisibility(i5);
                u24Var.setVisibility(8);
                if (a34Var != null) {
                    a34Var.setVisibility(8);
                }
            } else if (i == 1) {
                z34Var.setVisibility(8);
                p24Var.setVisibility(0);
                u34Var.setVisibility(0);
                int i9 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i9 == 0) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                u24Var.setVisibility(i3);
                if (a34Var != null) {
                    if (i9 != 0) {
                        i7 = 0;
                    }
                    a34Var.setVisibility(i7);
                }
            } else if (i == 2) {
                z34Var.setVisibility(8);
                p24Var.setVisibility(8);
                u34Var.setVisibility(8);
                u24Var.setVisibility(0);
                if (a34Var != null) {
                    a34Var.setVisibility(0);
                }
            }
        }
        m54Var.getMeasuredWidth();
        m54Var.getPaddingLeft();
        m54Var.getPaddingRight();
        n44 n44Var = m54Var.u1;
        if (n44Var != null) {
            if (i == 1) {
                if (i2 == 0) {
                    i6 = 0;
                }
                n44Var.r(i6);
            } else if (i == 2) {
                n44Var.r(3);
            } else {
                n44Var.r(0);
            }
        }
        m54Var.M(true);
        int currentItem = m54Var.h.getCurrentItem();
        if (currentItem == 0) {
            a54Var = a54Var5;
        } else if (currentItem == 1) {
            a54Var = a54Var4;
        } else {
            a54Var = a54Var3;
        }
        String obj = a54Var.d.getText().toString();
        for (int i10 = 0; i10 < 3; i10++) {
            if (i10 == 0) {
                a54Var2 = a54Var5;
            } else if (i10 == 1) {
                a54Var2 = a54Var4;
            } else {
                a54Var2 = a54Var3;
            }
            if (a54Var2 != null) {
                y44 y44Var = a54Var2.d;
                if (a54Var2 != a54Var && y44Var != null && !y44Var.getText().toString().equals(obj)) {
                    y44Var.setText(obj);
                    y44Var.setSelection(obj.length());
                }
            }
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        m54Var.R(z);
        m54Var.Z();
    }

    @Override
    public final void c(int i) {
    }
}
