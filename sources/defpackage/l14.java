package defpackage;
public final class l14 implements flc {
    public final boolean a;
    public final t34 b;

    public l14(t34 t34Var, boolean z) {
        this.b = t34Var;
        this.a = z;
    }

    @Override
    public final void a(int i) {
        boolean z;
        int i2;
        t34 t34Var = this.b;
        i14 i14Var = t34Var.h;
        boolean z2 = false;
        if (i14Var != null) {
            int currentItem = i14Var.getCurrentItem();
            if (currentItem == 2) {
                i2 = 1;
            } else if (currentItem == 1) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            if (t34Var.B1 != i2) {
                t34Var.B1 = i2;
                ye7.e1().edit().putInt("selected_page", i2).commit();
            }
        }
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        t34Var.K(z, true);
        if (i == 2 && (this.a || t34Var.w0)) {
            z2 = true;
        }
        t34Var.P(z2, true);
        if (t34Var.u1.z()) {
            if (i == 0) {
                t04 t04Var = t34Var.W;
                if (t04Var != null) {
                    t04Var.d.requestFocus();
                }
            } else if (i == 1) {
                y04 y04Var = t34Var.p0;
                if (y04Var != null) {
                    y04Var.d.requestFocus();
                }
            } else {
                f14 f14Var = t34Var.H0;
                if (f14Var != null) {
                    f14Var.d.requestFocus();
                }
            }
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        h34 h34Var;
        h34 h34Var2;
        int i3;
        int i4;
        int i5;
        t34 t34Var = this.b;
        h34 h34Var3 = t34Var.H0;
        h34 h34Var4 = t34Var.p0;
        h34 h34Var5 = t34Var.W;
        h14 h14Var = t34Var.D0;
        b14 b14Var = t34Var.E0;
        b24 b24Var = t34Var.q0;
        w04 w04Var = t34Var.i0;
        g24 g24Var = t34Var.Q;
        int i6 = 2;
        boolean z = true;
        if (t34Var.y0 != null && t34Var.h0 != null) {
            int i7 = 8;
            if (i == 0) {
                g24Var.setVisibility(0);
                int i8 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i8 == 0) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                w04Var.setVisibility(i4);
                if (i8 == 0) {
                    i5 = 8;
                } else {
                    i5 = 0;
                }
                b24Var.setVisibility(i5);
                b14Var.setVisibility(8);
                if (h14Var != null) {
                    h14Var.setVisibility(8);
                }
            } else if (i == 1) {
                g24Var.setVisibility(8);
                w04Var.setVisibility(0);
                b24Var.setVisibility(0);
                int i9 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i9 == 0) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                b14Var.setVisibility(i3);
                if (h14Var != null) {
                    if (i9 != 0) {
                        i7 = 0;
                    }
                    h14Var.setVisibility(i7);
                }
            } else if (i == 2) {
                g24Var.setVisibility(8);
                w04Var.setVisibility(8);
                b24Var.setVisibility(8);
                b14Var.setVisibility(0);
                if (h14Var != null) {
                    h14Var.setVisibility(0);
                }
            }
        }
        t34Var.getMeasuredWidth();
        t34Var.getPaddingLeft();
        t34Var.getPaddingRight();
        u24 u24Var = t34Var.u1;
        if (u24Var != null) {
            if (i == 1) {
                if (i2 == 0) {
                    i6 = 0;
                }
                u24Var.r(i6);
            } else if (i == 2) {
                u24Var.r(3);
            } else {
                u24Var.r(0);
            }
        }
        t34Var.L(true);
        int currentItem = t34Var.h.getCurrentItem();
        if (currentItem == 0) {
            h34Var = h34Var5;
        } else if (currentItem == 1) {
            h34Var = h34Var4;
        } else {
            h34Var = h34Var3;
        }
        String obj = h34Var.d.getText().toString();
        for (int i10 = 0; i10 < 3; i10++) {
            if (i10 == 0) {
                h34Var2 = h34Var5;
            } else if (i10 == 1) {
                h34Var2 = h34Var4;
            } else {
                h34Var2 = h34Var3;
            }
            if (h34Var2 != null) {
                f34 f34Var = h34Var2.d;
                if (h34Var2 != h34Var && f34Var != null && !f34Var.getText().toString().equals(obj)) {
                    f34Var.setText(obj);
                    f34Var.setSelection(obj.length());
                }
            }
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        t34Var.Q(z);
        t34Var.Z();
    }

    @Override
    public final void c(int i) {
    }
}
