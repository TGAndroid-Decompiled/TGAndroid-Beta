package defpackage;
public final class p04 implements ukc {
    public final boolean a;
    public final x24 b;

    public p04(x24 x24Var, boolean z) {
        this.b = x24Var;
        this.a = z;
    }

    @Override
    public final void a(int i) {
        boolean z;
        int i2;
        x24 x24Var = this.b;
        m04 m04Var = x24Var.h;
        boolean z2 = false;
        if (m04Var != null) {
            int currentItem = m04Var.getCurrentItem();
            if (currentItem == 2) {
                i2 = 1;
            } else if (currentItem == 1) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            if (x24Var.B1 != i2) {
                x24Var.B1 = i2;
                ce7.d1().edit().putInt("selected_page", i2).commit();
            }
        }
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        x24Var.K(z, true);
        if (i == 2 && (this.a || x24Var.w0)) {
            z2 = true;
        }
        x24Var.P(z2, true);
        if (x24Var.u1.z()) {
            if (i == 0) {
                xz3 xz3Var = x24Var.W;
                if (xz3Var != null) {
                    xz3Var.d.requestFocus();
                }
            } else if (i == 1) {
                c04 c04Var = x24Var.p0;
                if (c04Var != null) {
                    c04Var.d.requestFocus();
                }
            } else {
                j04 j04Var = x24Var.H0;
                if (j04Var != null) {
                    j04Var.d.requestFocus();
                }
            }
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        l24 l24Var;
        l24 l24Var2;
        int i3;
        int i4;
        int i5;
        x24 x24Var = this.b;
        l24 l24Var3 = x24Var.H0;
        l24 l24Var4 = x24Var.p0;
        l24 l24Var5 = x24Var.W;
        l04 l04Var = x24Var.D0;
        f04 f04Var = x24Var.E0;
        f14 f14Var = x24Var.q0;
        a04 a04Var = x24Var.i0;
        k14 k14Var = x24Var.Q;
        int i6 = 2;
        boolean z = true;
        if (x24Var.y0 != null && x24Var.h0 != null) {
            int i7 = 8;
            if (i == 0) {
                k14Var.setVisibility(0);
                int i8 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i8 == 0) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                a04Var.setVisibility(i4);
                if (i8 == 0) {
                    i5 = 8;
                } else {
                    i5 = 0;
                }
                f14Var.setVisibility(i5);
                f04Var.setVisibility(8);
                if (l04Var != null) {
                    l04Var.setVisibility(8);
                }
            } else if (i == 1) {
                k14Var.setVisibility(8);
                a04Var.setVisibility(0);
                f14Var.setVisibility(0);
                int i9 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i9 == 0) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                f04Var.setVisibility(i3);
                if (l04Var != null) {
                    if (i9 != 0) {
                        i7 = 0;
                    }
                    l04Var.setVisibility(i7);
                }
            } else if (i == 2) {
                k14Var.setVisibility(8);
                a04Var.setVisibility(8);
                f14Var.setVisibility(8);
                f04Var.setVisibility(0);
                if (l04Var != null) {
                    l04Var.setVisibility(0);
                }
            }
        }
        x24Var.getMeasuredWidth();
        x24Var.getPaddingLeft();
        x24Var.getPaddingRight();
        y14 y14Var = x24Var.u1;
        if (y14Var != null) {
            if (i == 1) {
                if (i2 == 0) {
                    i6 = 0;
                }
                y14Var.r(i6);
            } else if (i == 2) {
                y14Var.r(3);
            } else {
                y14Var.r(0);
            }
        }
        x24Var.L(true);
        int currentItem = x24Var.h.getCurrentItem();
        if (currentItem == 0) {
            l24Var = l24Var5;
        } else if (currentItem == 1) {
            l24Var = l24Var4;
        } else {
            l24Var = l24Var3;
        }
        String obj = l24Var.d.getText().toString();
        for (int i10 = 0; i10 < 3; i10++) {
            if (i10 == 0) {
                l24Var2 = l24Var5;
            } else if (i10 == 1) {
                l24Var2 = l24Var4;
            } else {
                l24Var2 = l24Var3;
            }
            if (l24Var2 != null) {
                j24 j24Var = l24Var2.d;
                if (l24Var2 != l24Var && j24Var != null && !j24Var.getText().toString().equals(obj)) {
                    j24Var.setText(obj);
                    j24Var.setSelection(obj.length());
                }
            }
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        x24Var.Q(z);
        x24Var.Y();
    }

    @Override
    public final void c(int i) {
    }
}
