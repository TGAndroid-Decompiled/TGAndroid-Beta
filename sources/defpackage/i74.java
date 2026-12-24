package defpackage;
public final class i74 implements h5d {
    public final boolean a;
    public final p94 b;

    public i74(p94 p94Var, boolean z) {
        this.b = p94Var;
        this.a = z;
    }

    @Override
    public final void a(int i) {
        boolean z;
        int i2;
        p94 p94Var = this.b;
        f74 f74Var = p94Var.h;
        boolean z2 = false;
        if (f74Var != null) {
            int currentItem = f74Var.getCurrentItem();
            if (currentItem == 2) {
                i2 = 1;
            } else if (currentItem == 1) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            if (p94Var.E1 != i2) {
                p94Var.E1 = i2;
                pq7.e1().edit().putInt("selected_page", i2).commit();
            }
        }
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        p94Var.K(z, true);
        if (i == 2 && (this.a || p94Var.z0)) {
            z2 = true;
        }
        p94Var.P(z2, true);
        if (p94Var.x1.z()) {
            if (i == 0) {
                r64 r64Var = p94Var.c0;
                if (r64Var != null) {
                    r64Var.d.requestFocus();
                }
            } else if (i == 1) {
                w64 w64Var = p94Var.s0;
                if (w64Var != null) {
                    w64Var.d.requestFocus();
                }
            } else {
                c74 c74Var = p94Var.K0;
                if (c74Var != null) {
                    c74Var.d.requestFocus();
                }
            }
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        d94 d94Var;
        d94 d94Var2;
        int i3;
        int i4;
        int i5;
        p94 p94Var = this.b;
        d94 d94Var3 = p94Var.K0;
        d94 d94Var4 = p94Var.s0;
        d94 d94Var5 = p94Var.c0;
        e74 e74Var = p94Var.G0;
        z64 z64Var = p94Var.H0;
        y74 y74Var = p94Var.t0;
        u64 u64Var = p94Var.l0;
        c84 c84Var = p94Var.T;
        int i6 = 2;
        boolean z = true;
        if (p94Var.B0 != null && p94Var.k0 != null) {
            int i7 = 8;
            if (i == 0) {
                c84Var.setVisibility(0);
                int i8 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i8 == 0) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                u64Var.setVisibility(i4);
                if (i8 == 0) {
                    i5 = 8;
                } else {
                    i5 = 0;
                }
                y74Var.setVisibility(i5);
                z64Var.setVisibility(8);
                if (e74Var != null) {
                    e74Var.setVisibility(8);
                }
            } else if (i == 1) {
                c84Var.setVisibility(8);
                u64Var.setVisibility(0);
                y74Var.setVisibility(0);
                int i9 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i9 == 0) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                z64Var.setVisibility(i3);
                if (e74Var != null) {
                    if (i9 != 0) {
                        i7 = 0;
                    }
                    e74Var.setVisibility(i7);
                }
            } else if (i == 2) {
                c84Var.setVisibility(8);
                u64Var.setVisibility(8);
                y74Var.setVisibility(8);
                z64Var.setVisibility(0);
                if (e74Var != null) {
                    e74Var.setVisibility(0);
                }
            }
        }
        p94Var.getMeasuredWidth();
        p94Var.getPaddingLeft();
        p94Var.getPaddingRight();
        q84 q84Var = p94Var.x1;
        if (q84Var != null) {
            if (i == 1) {
                if (i2 == 0) {
                    i6 = 0;
                }
                q84Var.r(i6);
            } else if (i == 2) {
                q84Var.r(3);
            } else {
                q84Var.r(0);
            }
        }
        p94Var.L(true);
        int currentItem = p94Var.h.getCurrentItem();
        if (currentItem == 0) {
            d94Var = d94Var5;
        } else if (currentItem == 1) {
            d94Var = d94Var4;
        } else {
            d94Var = d94Var3;
        }
        String obj = d94Var.d.getText().toString();
        for (int i10 = 0; i10 < 3; i10++) {
            if (i10 == 0) {
                d94Var2 = d94Var5;
            } else if (i10 == 1) {
                d94Var2 = d94Var4;
            } else {
                d94Var2 = d94Var3;
            }
            if (d94Var2 != null) {
                b94 b94Var = d94Var2.d;
                if (d94Var2 != d94Var && b94Var != null && !b94Var.getText().toString().equals(obj)) {
                    b94Var.setText(obj);
                    b94Var.setSelection(obj.length());
                }
            }
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        p94Var.Q(z);
        p94Var.Y();
    }

    @Override
    public final void c(int i) {
    }
}
