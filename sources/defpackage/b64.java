package defpackage;
public final class b64 implements x2d {
    public final boolean a;
    public final i84 b;

    public b64(i84 i84Var, boolean z) {
        this.b = i84Var;
        this.a = z;
    }

    @Override
    public final void a(int i) {
        boolean z;
        int i2;
        i84 i84Var = this.b;
        y54 y54Var = i84Var.h;
        boolean z2 = false;
        if (y54Var != null) {
            int currentItem = y54Var.getCurrentItem();
            if (currentItem == 2) {
                i2 = 1;
            } else if (currentItem == 1) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            if (i84Var.E1 != i2) {
                i84Var.E1 = i2;
                ep7.d1().edit().putInt("selected_page", i2).commit();
            }
        }
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        i84Var.J(z, true);
        if (i == 2 && (this.a || i84Var.z0)) {
            z2 = true;
        }
        i84Var.P(z2, true);
        if (i84Var.x1.z()) {
            if (i == 0) {
                k54 k54Var = i84Var.c0;
                if (k54Var != null) {
                    k54Var.d.requestFocus();
                }
            } else if (i == 1) {
                p54 p54Var = i84Var.s0;
                if (p54Var != null) {
                    p54Var.d.requestFocus();
                }
            } else {
                v54 v54Var = i84Var.K0;
                if (v54Var != null) {
                    v54Var.d.requestFocus();
                }
            }
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        w74 w74Var;
        w74 w74Var2;
        int i3;
        int i4;
        int i5;
        i84 i84Var = this.b;
        w74 w74Var3 = i84Var.K0;
        w74 w74Var4 = i84Var.s0;
        w74 w74Var5 = i84Var.c0;
        x54 x54Var = i84Var.G0;
        s54 s54Var = i84Var.H0;
        r64 r64Var = i84Var.t0;
        n54 n54Var = i84Var.l0;
        v64 v64Var = i84Var.T;
        int i6 = 2;
        boolean z = true;
        if (i84Var.B0 != null && i84Var.k0 != null) {
            int i7 = 8;
            if (i == 0) {
                v64Var.setVisibility(0);
                int i8 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i8 == 0) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                n54Var.setVisibility(i4);
                if (i8 == 0) {
                    i5 = 8;
                } else {
                    i5 = 0;
                }
                r64Var.setVisibility(i5);
                s54Var.setVisibility(8);
                if (x54Var != null) {
                    x54Var.setVisibility(8);
                }
            } else if (i == 1) {
                v64Var.setVisibility(8);
                n54Var.setVisibility(0);
                r64Var.setVisibility(0);
                int i9 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i9 == 0) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                s54Var.setVisibility(i3);
                if (x54Var != null) {
                    if (i9 != 0) {
                        i7 = 0;
                    }
                    x54Var.setVisibility(i7);
                }
            } else if (i == 2) {
                v64Var.setVisibility(8);
                n54Var.setVisibility(8);
                r64Var.setVisibility(8);
                s54Var.setVisibility(0);
                if (x54Var != null) {
                    x54Var.setVisibility(0);
                }
            }
        }
        i84Var.getMeasuredWidth();
        i84Var.getPaddingLeft();
        i84Var.getPaddingRight();
        j74 j74Var = i84Var.x1;
        if (j74Var != null) {
            if (i == 1) {
                if (i2 == 0) {
                    i6 = 0;
                }
                j74Var.r(i6);
            } else if (i == 2) {
                j74Var.r(3);
            } else {
                j74Var.r(0);
            }
        }
        i84Var.K(true);
        int currentItem = i84Var.h.getCurrentItem();
        if (currentItem == 0) {
            w74Var = w74Var5;
        } else if (currentItem == 1) {
            w74Var = w74Var4;
        } else {
            w74Var = w74Var3;
        }
        String obj = w74Var.d.getText().toString();
        for (int i10 = 0; i10 < 3; i10++) {
            if (i10 == 0) {
                w74Var2 = w74Var5;
            } else if (i10 == 1) {
                w74Var2 = w74Var4;
            } else {
                w74Var2 = w74Var3;
            }
            if (w74Var2 != null) {
                u74 u74Var = w74Var2.d;
                if (w74Var2 != w74Var && u74Var != null && !u74Var.getText().toString().equals(obj)) {
                    u74Var.setText(obj);
                    u74Var.setSelection(obj.length());
                }
            }
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        i84Var.Q(z);
        i84Var.Y();
    }

    @Override
    public final void c(int i) {
    }
}
