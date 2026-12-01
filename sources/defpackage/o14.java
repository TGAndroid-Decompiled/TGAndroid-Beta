package defpackage;
public final class o14 implements cnc {
    public final boolean a;
    public final w34 b;

    public o14(w34 w34Var, boolean z) {
        this.b = w34Var;
        this.a = z;
    }

    @Override
    public final void a(int i) {
        boolean z;
        int i2;
        w34 w34Var = this.b;
        l14 l14Var = w34Var.h;
        boolean z2 = false;
        if (l14Var != null) {
            int currentItem = l14Var.getCurrentItem();
            if (currentItem == 2) {
                i2 = 1;
            } else if (currentItem == 1) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            if (w34Var.B1 != i2) {
                w34Var.B1 = i2;
                fg7.d1().edit().putInt("selected_page", i2).commit();
            }
        }
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        w34Var.L(z, true);
        if (i == 2 && (this.a || w34Var.w0)) {
            z2 = true;
        }
        w34Var.Q(z2, true);
        if (w34Var.u1.z()) {
            if (i == 0) {
                w04 w04Var = w34Var.W;
                if (w04Var != null) {
                    w04Var.d.requestFocus();
                }
            } else if (i == 1) {
                b14 b14Var = w34Var.p0;
                if (b14Var != null) {
                    b14Var.d.requestFocus();
                }
            } else {
                i14 i14Var = w34Var.H0;
                if (i14Var != null) {
                    i14Var.d.requestFocus();
                }
            }
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        k34 k34Var;
        k34 k34Var2;
        int i3;
        int i4;
        int i5;
        w34 w34Var = this.b;
        k34 k34Var3 = w34Var.H0;
        k34 k34Var4 = w34Var.p0;
        k34 k34Var5 = w34Var.W;
        k14 k14Var = w34Var.D0;
        e14 e14Var = w34Var.E0;
        e24 e24Var = w34Var.q0;
        z04 z04Var = w34Var.i0;
        j24 j24Var = w34Var.Q;
        int i6 = 2;
        boolean z = true;
        if (w34Var.y0 != null && w34Var.h0 != null) {
            int i7 = 8;
            if (i == 0) {
                j24Var.setVisibility(0);
                int i8 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i8 == 0) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                z04Var.setVisibility(i4);
                if (i8 == 0) {
                    i5 = 8;
                } else {
                    i5 = 0;
                }
                e24Var.setVisibility(i5);
                e14Var.setVisibility(8);
                if (k14Var != null) {
                    k14Var.setVisibility(8);
                }
            } else if (i == 1) {
                j24Var.setVisibility(8);
                z04Var.setVisibility(0);
                e24Var.setVisibility(0);
                int i9 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i9 == 0) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                e14Var.setVisibility(i3);
                if (k14Var != null) {
                    if (i9 != 0) {
                        i7 = 0;
                    }
                    k14Var.setVisibility(i7);
                }
            } else if (i == 2) {
                j24Var.setVisibility(8);
                z04Var.setVisibility(8);
                e24Var.setVisibility(8);
                e14Var.setVisibility(0);
                if (k14Var != null) {
                    k14Var.setVisibility(0);
                }
            }
        }
        w34Var.getMeasuredWidth();
        w34Var.getPaddingLeft();
        w34Var.getPaddingRight();
        x24 x24Var = w34Var.u1;
        if (x24Var != null) {
            if (i == 1) {
                if (i2 == 0) {
                    i6 = 0;
                }
                x24Var.r(i6);
            } else if (i == 2) {
                x24Var.r(3);
            } else {
                x24Var.r(0);
            }
        }
        w34Var.M(true);
        int currentItem = w34Var.h.getCurrentItem();
        if (currentItem == 0) {
            k34Var = k34Var5;
        } else if (currentItem == 1) {
            k34Var = k34Var4;
        } else {
            k34Var = k34Var3;
        }
        String obj = k34Var.d.getText().toString();
        for (int i10 = 0; i10 < 3; i10++) {
            if (i10 == 0) {
                k34Var2 = k34Var5;
            } else if (i10 == 1) {
                k34Var2 = k34Var4;
            } else {
                k34Var2 = k34Var3;
            }
            if (k34Var2 != null) {
                i34 i34Var = k34Var2.d;
                if (k34Var2 != k34Var && i34Var != null && !i34Var.getText().toString().equals(obj)) {
                    i34Var.setText(obj);
                    i34Var.setSelection(obj.length());
                }
            }
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        w34Var.R(z);
        w34Var.Z();
    }

    @Override
    public final void c(int i) {
    }
}
