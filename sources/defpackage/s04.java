package defpackage;
public final class s04 implements cmc {
    public final boolean a;
    public final a34 b;

    public s04(a34 a34Var, boolean z) {
        this.b = a34Var;
        this.a = z;
    }

    @Override
    public final void a(int i) {
        boolean z;
        int i2;
        a34 a34Var = this.b;
        p04 p04Var = a34Var.h;
        boolean z2 = false;
        if (p04Var != null) {
            int currentItem = p04Var.getCurrentItem();
            if (currentItem == 2) {
                i2 = 1;
            } else if (currentItem == 1) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            if (a34Var.B1 != i2) {
                a34Var.B1 = i2;
                ef7.d1().edit().putInt("selected_page", i2).commit();
            }
        }
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        a34Var.K(z, true);
        if (i == 2 && (this.a || a34Var.w0)) {
            z2 = true;
        }
        a34Var.P(z2, true);
        if (a34Var.u1.z()) {
            if (i == 0) {
                a04 a04Var = a34Var.W;
                if (a04Var != null) {
                    a04Var.d.requestFocus();
                }
            } else if (i == 1) {
                f04 f04Var = a34Var.p0;
                if (f04Var != null) {
                    f04Var.d.requestFocus();
                }
            } else {
                m04 m04Var = a34Var.H0;
                if (m04Var != null) {
                    m04Var.d.requestFocus();
                }
            }
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        o24 o24Var;
        o24 o24Var2;
        int i3;
        int i4;
        int i5;
        a34 a34Var = this.b;
        o24 o24Var3 = a34Var.H0;
        o24 o24Var4 = a34Var.p0;
        o24 o24Var5 = a34Var.W;
        o04 o04Var = a34Var.D0;
        i04 i04Var = a34Var.E0;
        i14 i14Var = a34Var.q0;
        d04 d04Var = a34Var.i0;
        n14 n14Var = a34Var.Q;
        int i6 = 2;
        boolean z = true;
        if (a34Var.y0 != null && a34Var.h0 != null) {
            int i7 = 8;
            if (i == 0) {
                n14Var.setVisibility(0);
                int i8 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i8 == 0) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                d04Var.setVisibility(i4);
                if (i8 == 0) {
                    i5 = 8;
                } else {
                    i5 = 0;
                }
                i14Var.setVisibility(i5);
                i04Var.setVisibility(8);
                if (o04Var != null) {
                    o04Var.setVisibility(8);
                }
            } else if (i == 1) {
                n14Var.setVisibility(8);
                d04Var.setVisibility(0);
                i14Var.setVisibility(0);
                int i9 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i9 == 0) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                i04Var.setVisibility(i3);
                if (o04Var != null) {
                    if (i9 != 0) {
                        i7 = 0;
                    }
                    o04Var.setVisibility(i7);
                }
            } else if (i == 2) {
                n14Var.setVisibility(8);
                d04Var.setVisibility(8);
                i14Var.setVisibility(8);
                i04Var.setVisibility(0);
                if (o04Var != null) {
                    o04Var.setVisibility(0);
                }
            }
        }
        a34Var.getMeasuredWidth();
        a34Var.getPaddingLeft();
        a34Var.getPaddingRight();
        b24 b24Var = a34Var.u1;
        if (b24Var != null) {
            if (i == 1) {
                if (i2 == 0) {
                    i6 = 0;
                }
                b24Var.r(i6);
            } else if (i == 2) {
                b24Var.r(3);
            } else {
                b24Var.r(0);
            }
        }
        a34Var.L(true);
        int currentItem = a34Var.h.getCurrentItem();
        if (currentItem == 0) {
            o24Var = o24Var5;
        } else if (currentItem == 1) {
            o24Var = o24Var4;
        } else {
            o24Var = o24Var3;
        }
        String obj = o24Var.d.getText().toString();
        for (int i10 = 0; i10 < 3; i10++) {
            if (i10 == 0) {
                o24Var2 = o24Var5;
            } else if (i10 == 1) {
                o24Var2 = o24Var4;
            } else {
                o24Var2 = o24Var3;
            }
            if (o24Var2 != null) {
                m24 m24Var = o24Var2.d;
                if (o24Var2 != o24Var && m24Var != null && !m24Var.getText().toString().equals(obj)) {
                    m24Var.setText(obj);
                    m24Var.setSelection(obj.length());
                }
            }
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        a34Var.Q(z);
        a34Var.Z();
    }

    @Override
    public final void c(int i) {
    }
}
