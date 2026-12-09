package defpackage;
public final class s24 implements uqc {
    public final boolean a;
    public final a54 b;

    public s24(a54 a54Var, boolean z) {
        this.b = a54Var;
        this.a = z;
    }

    @Override
    public final void a(int i) {
        boolean z;
        int i2;
        a54 a54Var = this.b;
        p24 p24Var = a54Var.h;
        boolean z2 = false;
        if (p24Var != null) {
            int currentItem = p24Var.getCurrentItem();
            if (currentItem == 2) {
                i2 = 1;
            } else if (currentItem == 1) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            if (a54Var.B1 != i2) {
                a54Var.B1 = i2;
                xi7.d1().edit().putInt("selected_page", i2).commit();
            }
        }
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        a54Var.L(z, true);
        if (i == 2 && (this.a || a54Var.w0)) {
            z2 = true;
        }
        a54Var.Q(z2, true);
        if (a54Var.u1.z()) {
            if (i == 0) {
                b24 b24Var = a54Var.W;
                if (b24Var != null) {
                    b24Var.d.requestFocus();
                }
            } else if (i == 1) {
                g24 g24Var = a54Var.p0;
                if (g24Var != null) {
                    g24Var.d.requestFocus();
                }
            } else {
                m24 m24Var = a54Var.H0;
                if (m24Var != null) {
                    m24Var.d.requestFocus();
                }
            }
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        o44 o44Var;
        o44 o44Var2;
        int i3;
        int i4;
        int i5;
        a54 a54Var = this.b;
        o44 o44Var3 = a54Var.H0;
        o44 o44Var4 = a54Var.p0;
        o44 o44Var5 = a54Var.W;
        o24 o24Var = a54Var.D0;
        j24 j24Var = a54Var.E0;
        i34 i34Var = a54Var.q0;
        e24 e24Var = a54Var.i0;
        n34 n34Var = a54Var.Q;
        int i6 = 2;
        boolean z = true;
        if (a54Var.y0 != null && a54Var.h0 != null) {
            int i7 = 8;
            if (i == 0) {
                n34Var.setVisibility(0);
                int i8 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i8 == 0) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                e24Var.setVisibility(i4);
                if (i8 == 0) {
                    i5 = 8;
                } else {
                    i5 = 0;
                }
                i34Var.setVisibility(i5);
                j24Var.setVisibility(8);
                if (o24Var != null) {
                    o24Var.setVisibility(8);
                }
            } else if (i == 1) {
                n34Var.setVisibility(8);
                e24Var.setVisibility(0);
                i34Var.setVisibility(0);
                int i9 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i9 == 0) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                j24Var.setVisibility(i3);
                if (o24Var != null) {
                    if (i9 != 0) {
                        i7 = 0;
                    }
                    o24Var.setVisibility(i7);
                }
            } else if (i == 2) {
                n34Var.setVisibility(8);
                e24Var.setVisibility(8);
                i34Var.setVisibility(8);
                j24Var.setVisibility(0);
                if (o24Var != null) {
                    o24Var.setVisibility(0);
                }
            }
        }
        a54Var.getMeasuredWidth();
        a54Var.getPaddingLeft();
        a54Var.getPaddingRight();
        b44 b44Var = a54Var.u1;
        if (b44Var != null) {
            if (i == 1) {
                if (i2 == 0) {
                    i6 = 0;
                }
                b44Var.r(i6);
            } else if (i == 2) {
                b44Var.r(3);
            } else {
                b44Var.r(0);
            }
        }
        a54Var.M(true);
        int currentItem = a54Var.h.getCurrentItem();
        if (currentItem == 0) {
            o44Var = o44Var5;
        } else if (currentItem == 1) {
            o44Var = o44Var4;
        } else {
            o44Var = o44Var3;
        }
        String obj = o44Var.d.getText().toString();
        for (int i10 = 0; i10 < 3; i10++) {
            if (i10 == 0) {
                o44Var2 = o44Var5;
            } else if (i10 == 1) {
                o44Var2 = o44Var4;
            } else {
                o44Var2 = o44Var3;
            }
            if (o44Var2 != null) {
                m44 m44Var = o44Var2.d;
                if (o44Var2 != o44Var && m44Var != null && !m44Var.getText().toString().equals(obj)) {
                    m44Var.setText(obj);
                    m44Var.setSelection(obj.length());
                }
            }
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        a54Var.R(z);
        a54Var.Z();
    }

    @Override
    public final void c(int i) {
    }
}
