package defpackage;
public final class g74 implements w3d {
    public final boolean a;
    public final n94 b;

    public g74(n94 n94Var, boolean z) {
        this.b = n94Var;
        this.a = z;
    }

    @Override
    public final void a(int i) {
        boolean z;
        int i2;
        n94 n94Var = this.b;
        d74 d74Var = n94Var.h;
        boolean z2 = false;
        if (d74Var != null) {
            int currentItem = d74Var.getCurrentItem();
            if (currentItem == 2) {
                i2 = 1;
            } else if (currentItem == 1) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            if (n94Var.E1 != i2) {
                n94Var.E1 = i2;
                cq7.f1().edit().putInt("selected_page", i2).commit();
            }
        }
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        n94Var.K(z, true);
        if (i == 2 && (this.a || n94Var.z0)) {
            z2 = true;
        }
        n94Var.P(z2, true);
        if (n94Var.x1.z()) {
            if (i == 0) {
                p64 p64Var = n94Var.c0;
                if (p64Var != null) {
                    p64Var.d.requestFocus();
                }
            } else if (i == 1) {
                u64 u64Var = n94Var.s0;
                if (u64Var != null) {
                    u64Var.d.requestFocus();
                }
            } else {
                a74 a74Var = n94Var.K0;
                if (a74Var != null) {
                    a74Var.d.requestFocus();
                }
            }
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        b94 b94Var;
        b94 b94Var2;
        int i3;
        int i4;
        int i5;
        n94 n94Var = this.b;
        b94 b94Var3 = n94Var.K0;
        b94 b94Var4 = n94Var.s0;
        b94 b94Var5 = n94Var.c0;
        c74 c74Var = n94Var.G0;
        x64 x64Var = n94Var.H0;
        w74 w74Var = n94Var.t0;
        s64 s64Var = n94Var.l0;
        a84 a84Var = n94Var.T;
        int i6 = 2;
        boolean z = true;
        if (n94Var.B0 != null && n94Var.k0 != null) {
            int i7 = 8;
            if (i == 0) {
                a84Var.setVisibility(0);
                int i8 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i8 == 0) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                s64Var.setVisibility(i4);
                if (i8 == 0) {
                    i5 = 8;
                } else {
                    i5 = 0;
                }
                w74Var.setVisibility(i5);
                x64Var.setVisibility(8);
                if (c74Var != null) {
                    c74Var.setVisibility(8);
                }
            } else if (i == 1) {
                a84Var.setVisibility(8);
                s64Var.setVisibility(0);
                w74Var.setVisibility(0);
                int i9 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i9 == 0) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                x64Var.setVisibility(i3);
                if (c74Var != null) {
                    if (i9 != 0) {
                        i7 = 0;
                    }
                    c74Var.setVisibility(i7);
                }
            } else if (i == 2) {
                a84Var.setVisibility(8);
                s64Var.setVisibility(8);
                w74Var.setVisibility(8);
                x64Var.setVisibility(0);
                if (c74Var != null) {
                    c74Var.setVisibility(0);
                }
            }
        }
        n94Var.getMeasuredWidth();
        n94Var.getPaddingLeft();
        n94Var.getPaddingRight();
        o84 o84Var = n94Var.x1;
        if (o84Var != null) {
            if (i == 1) {
                if (i2 == 0) {
                    i6 = 0;
                }
                o84Var.r(i6);
            } else if (i == 2) {
                o84Var.r(3);
            } else {
                o84Var.r(0);
            }
        }
        n94Var.L(true);
        int currentItem = n94Var.h.getCurrentItem();
        if (currentItem == 0) {
            b94Var = b94Var5;
        } else if (currentItem == 1) {
            b94Var = b94Var4;
        } else {
            b94Var = b94Var3;
        }
        String obj = b94Var.d.getText().toString();
        for (int i10 = 0; i10 < 3; i10++) {
            if (i10 == 0) {
                b94Var2 = b94Var5;
            } else if (i10 == 1) {
                b94Var2 = b94Var4;
            } else {
                b94Var2 = b94Var3;
            }
            if (b94Var2 != null) {
                z84 z84Var = b94Var2.d;
                if (b94Var2 != b94Var && z84Var != null && !z84Var.getText().toString().equals(obj)) {
                    z84Var.setText(obj);
                    z84Var.setSelection(obj.length());
                }
            }
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        n94Var.Q(z);
        n94Var.Y();
    }

    @Override
    public final void c(int i) {
    }
}
