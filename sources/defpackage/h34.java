package defpackage;
public final class h34 implements nsc {
    public final boolean a;
    public final p54 b;

    public h34(p54 p54Var, boolean z) {
        this.b = p54Var;
        this.a = z;
    }

    @Override
    public final void a(int i) {
        boolean z;
        int i2;
        p54 p54Var = this.b;
        e34 e34Var = p54Var.h;
        boolean z2 = false;
        if (e34Var != null) {
            int currentItem = e34Var.getCurrentItem();
            if (currentItem == 2) {
                i2 = 1;
            } else if (currentItem == 1) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            if (p54Var.B1 != i2) {
                p54Var.B1 = i2;
                mj7.d1().edit().putInt("selected_page", i2).commit();
            }
        }
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        p54Var.L(z, true);
        if (i == 2 && (this.a || p54Var.w0)) {
            z2 = true;
        }
        p54Var.Q(z2, true);
        if (p54Var.u1.z()) {
            if (i == 0) {
                p24 p24Var = p54Var.W;
                if (p24Var != null) {
                    p24Var.d.requestFocus();
                }
            } else if (i == 1) {
                u24 u24Var = p54Var.p0;
                if (u24Var != null) {
                    u24Var.d.requestFocus();
                }
            } else {
                b34 b34Var = p54Var.H0;
                if (b34Var != null) {
                    b34Var.d.requestFocus();
                }
            }
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        d54 d54Var;
        d54 d54Var2;
        int i3;
        int i4;
        int i5;
        p54 p54Var = this.b;
        d54 d54Var3 = p54Var.H0;
        d54 d54Var4 = p54Var.p0;
        d54 d54Var5 = p54Var.W;
        d34 d34Var = p54Var.D0;
        x24 x24Var = p54Var.E0;
        x34 x34Var = p54Var.q0;
        s24 s24Var = p54Var.i0;
        c44 c44Var = p54Var.Q;
        int i6 = 2;
        boolean z = true;
        if (p54Var.y0 != null && p54Var.h0 != null) {
            int i7 = 8;
            if (i == 0) {
                c44Var.setVisibility(0);
                int i8 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i8 == 0) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                s24Var.setVisibility(i4);
                if (i8 == 0) {
                    i5 = 8;
                } else {
                    i5 = 0;
                }
                x34Var.setVisibility(i5);
                x24Var.setVisibility(8);
                if (d34Var != null) {
                    d34Var.setVisibility(8);
                }
            } else if (i == 1) {
                c44Var.setVisibility(8);
                s24Var.setVisibility(0);
                x34Var.setVisibility(0);
                int i9 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i9 == 0) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                x24Var.setVisibility(i3);
                if (d34Var != null) {
                    if (i9 != 0) {
                        i7 = 0;
                    }
                    d34Var.setVisibility(i7);
                }
            } else if (i == 2) {
                c44Var.setVisibility(8);
                s24Var.setVisibility(8);
                x34Var.setVisibility(8);
                x24Var.setVisibility(0);
                if (d34Var != null) {
                    d34Var.setVisibility(0);
                }
            }
        }
        p54Var.getMeasuredWidth();
        p54Var.getPaddingLeft();
        p54Var.getPaddingRight();
        q44 q44Var = p54Var.u1;
        if (q44Var != null) {
            if (i == 1) {
                if (i2 == 0) {
                    i6 = 0;
                }
                q44Var.r(i6);
            } else if (i == 2) {
                q44Var.r(3);
            } else {
                q44Var.r(0);
            }
        }
        p54Var.M(true);
        int currentItem = p54Var.h.getCurrentItem();
        if (currentItem == 0) {
            d54Var = d54Var5;
        } else if (currentItem == 1) {
            d54Var = d54Var4;
        } else {
            d54Var = d54Var3;
        }
        String obj = d54Var.d.getText().toString();
        for (int i10 = 0; i10 < 3; i10++) {
            if (i10 == 0) {
                d54Var2 = d54Var5;
            } else if (i10 == 1) {
                d54Var2 = d54Var4;
            } else {
                d54Var2 = d54Var3;
            }
            if (d54Var2 != null) {
                b54 b54Var = d54Var2.d;
                if (d54Var2 != d54Var && b54Var != null && !b54Var.getText().toString().equals(obj)) {
                    b54Var.setText(obj);
                    b54Var.setSelection(obj.length());
                }
            }
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        p54Var.R(z);
        p54Var.Z();
    }

    @Override
    public final void c(int i) {
    }
}
