package defpackage;
public final class c74 implements noe {
    public final boolean a;
    public final j94 b;

    public c74(j94 j94Var, boolean z) {
        this.b = j94Var;
        this.a = z;
    }

    @Override
    public final void a(int i) {
        boolean z;
        int i2;
        j94 j94Var = this.b;
        z64 z64Var = j94Var.h;
        boolean z2 = false;
        if (z64Var != null) {
            int currentItem = z64Var.getCurrentItem();
            if (currentItem == 2) {
                i2 = 1;
            } else if (currentItem == 1) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            if (j94Var.E1 != i2) {
                j94Var.E1 = i2;
                kq7.f1().edit().putInt("selected_page", i2).commit();
            }
        }
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        j94Var.J(z, true);
        if (i == 2 && (this.a || j94Var.z0)) {
            z2 = true;
        }
        j94Var.O(z2, true);
        if (j94Var.x1.z()) {
            if (i == 0) {
                l64 l64Var = j94Var.c0;
                if (l64Var != null) {
                    l64Var.d.requestFocus();
                }
            } else if (i == 1) {
                q64 q64Var = j94Var.s0;
                if (q64Var != null) {
                    q64Var.d.requestFocus();
                }
            } else {
                w64 w64Var = j94Var.K0;
                if (w64Var != null) {
                    w64Var.d.requestFocus();
                }
            }
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        x84 x84Var;
        x84 x84Var2;
        int i3;
        int i4;
        int i5;
        j94 j94Var = this.b;
        x84 x84Var3 = j94Var.K0;
        x84 x84Var4 = j94Var.s0;
        x84 x84Var5 = j94Var.c0;
        y64 y64Var = j94Var.G0;
        t64 t64Var = j94Var.H0;
        s74 s74Var = j94Var.t0;
        o64 o64Var = j94Var.l0;
        w74 w74Var = j94Var.T;
        int i6 = 2;
        boolean z = true;
        if (j94Var.B0 != null && j94Var.k0 != null) {
            int i7 = 8;
            if (i == 0) {
                w74Var.setVisibility(0);
                int i8 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i8 == 0) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                o64Var.setVisibility(i4);
                if (i8 == 0) {
                    i5 = 8;
                } else {
                    i5 = 0;
                }
                s74Var.setVisibility(i5);
                t64Var.setVisibility(8);
                if (y64Var != null) {
                    y64Var.setVisibility(8);
                }
            } else if (i == 1) {
                w74Var.setVisibility(8);
                o64Var.setVisibility(0);
                s74Var.setVisibility(0);
                int i9 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i9 == 0) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                t64Var.setVisibility(i3);
                if (y64Var != null) {
                    if (i9 != 0) {
                        i7 = 0;
                    }
                    y64Var.setVisibility(i7);
                }
            } else if (i == 2) {
                w74Var.setVisibility(8);
                o64Var.setVisibility(8);
                s74Var.setVisibility(8);
                t64Var.setVisibility(0);
                if (y64Var != null) {
                    y64Var.setVisibility(0);
                }
            }
        }
        j94Var.getMeasuredWidth();
        j94Var.getPaddingLeft();
        j94Var.getPaddingRight();
        k84 k84Var = j94Var.x1;
        if (k84Var != null) {
            if (i == 1) {
                if (i2 == 0) {
                    i6 = 0;
                }
                k84Var.r(i6);
            } else if (i == 2) {
                k84Var.r(3);
            } else {
                k84Var.r(0);
            }
        }
        j94Var.K(true);
        int currentItem = j94Var.h.getCurrentItem();
        if (currentItem == 0) {
            x84Var = x84Var5;
        } else if (currentItem == 1) {
            x84Var = x84Var4;
        } else {
            x84Var = x84Var3;
        }
        String obj = x84Var.d.getText().toString();
        for (int i10 = 0; i10 < 3; i10++) {
            if (i10 == 0) {
                x84Var2 = x84Var5;
            } else if (i10 == 1) {
                x84Var2 = x84Var4;
            } else {
                x84Var2 = x84Var3;
            }
            if (x84Var2 != null) {
                v84 v84Var = x84Var2.d;
                if (x84Var2 != x84Var && v84Var != null && !v84Var.getText().toString().equals(obj)) {
                    v84Var.setText(obj);
                    v84Var.setSelection(obj.length());
                }
            }
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        j94Var.Q(z);
        j94Var.Y();
    }

    @Override
    public final void c(int i) {
    }
}
