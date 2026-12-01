package defpackage;
public final class p14 implements fnc {
    public final boolean a;
    public final x34 b;

    public p14(x34 x34Var, boolean z) {
        this.b = x34Var;
        this.a = z;
    }

    @Override
    public final void a(int i) {
        boolean z;
        int i2;
        x34 x34Var = this.b;
        m14 m14Var = x34Var.h;
        boolean z2 = false;
        if (m14Var != null) {
            int currentItem = m14Var.getCurrentItem();
            if (currentItem == 2) {
                i2 = 1;
            } else if (currentItem == 1) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            if (x34Var.B1 != i2) {
                x34Var.B1 = i2;
                fg7.d1().edit().putInt("selected_page", i2).commit();
            }
        }
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        x34Var.L(z, true);
        if (i == 2 && (this.a || x34Var.w0)) {
            z2 = true;
        }
        x34Var.Q(z2, true);
        if (x34Var.u1.z()) {
            if (i == 0) {
                x04 x04Var = x34Var.W;
                if (x04Var != null) {
                    x04Var.d.requestFocus();
                }
            } else if (i == 1) {
                c14 c14Var = x34Var.p0;
                if (c14Var != null) {
                    c14Var.d.requestFocus();
                }
            } else {
                j14 j14Var = x34Var.H0;
                if (j14Var != null) {
                    j14Var.d.requestFocus();
                }
            }
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        l34 l34Var;
        l34 l34Var2;
        int i3;
        int i4;
        int i5;
        x34 x34Var = this.b;
        l34 l34Var3 = x34Var.H0;
        l34 l34Var4 = x34Var.p0;
        l34 l34Var5 = x34Var.W;
        l14 l14Var = x34Var.D0;
        f14 f14Var = x34Var.E0;
        f24 f24Var = x34Var.q0;
        a14 a14Var = x34Var.i0;
        k24 k24Var = x34Var.Q;
        int i6 = 2;
        boolean z = true;
        if (x34Var.y0 != null && x34Var.h0 != null) {
            int i7 = 8;
            if (i == 0) {
                k24Var.setVisibility(0);
                int i8 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i8 == 0) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                a14Var.setVisibility(i4);
                if (i8 == 0) {
                    i5 = 8;
                } else {
                    i5 = 0;
                }
                f24Var.setVisibility(i5);
                f14Var.setVisibility(8);
                if (l14Var != null) {
                    l14Var.setVisibility(8);
                }
            } else if (i == 1) {
                k24Var.setVisibility(8);
                a14Var.setVisibility(0);
                f24Var.setVisibility(0);
                int i9 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i9 == 0) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                f14Var.setVisibility(i3);
                if (l14Var != null) {
                    if (i9 != 0) {
                        i7 = 0;
                    }
                    l14Var.setVisibility(i7);
                }
            } else if (i == 2) {
                k24Var.setVisibility(8);
                a14Var.setVisibility(8);
                f24Var.setVisibility(8);
                f14Var.setVisibility(0);
                if (l14Var != null) {
                    l14Var.setVisibility(0);
                }
            }
        }
        x34Var.getMeasuredWidth();
        x34Var.getPaddingLeft();
        x34Var.getPaddingRight();
        y24 y24Var = x34Var.u1;
        if (y24Var != null) {
            if (i == 1) {
                if (i2 == 0) {
                    i6 = 0;
                }
                y24Var.r(i6);
            } else if (i == 2) {
                y24Var.r(3);
            } else {
                y24Var.r(0);
            }
        }
        x34Var.M(true);
        int currentItem = x34Var.h.getCurrentItem();
        if (currentItem == 0) {
            l34Var = l34Var5;
        } else if (currentItem == 1) {
            l34Var = l34Var4;
        } else {
            l34Var = l34Var3;
        }
        String obj = l34Var.d.getText().toString();
        for (int i10 = 0; i10 < 3; i10++) {
            if (i10 == 0) {
                l34Var2 = l34Var5;
            } else if (i10 == 1) {
                l34Var2 = l34Var4;
            } else {
                l34Var2 = l34Var3;
            }
            if (l34Var2 != null) {
                j34 j34Var = l34Var2.d;
                if (l34Var2 != l34Var && j34Var != null && !j34Var.getText().toString().equals(obj)) {
                    j34Var.setText(obj);
                    j34Var.setSelection(obj.length());
                }
            }
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        x34Var.R(z);
        x34Var.Z();
    }

    @Override
    public final void c(int i) {
    }
}
