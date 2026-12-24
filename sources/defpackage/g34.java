package defpackage;
public final class g34 implements wvc {
    public final boolean a;
    public final n54 b;

    public g34(n54 n54Var, boolean z) {
        this.b = n54Var;
        this.a = z;
    }

    @Override
    public final void a(int i) {
        boolean z;
        int i2;
        n54 n54Var = this.b;
        d34 d34Var = n54Var.h;
        boolean z2 = false;
        if (d34Var != null) {
            int currentItem = d34Var.getCurrentItem();
            if (currentItem == 2) {
                i2 = 1;
            } else if (currentItem == 1) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            if (n54Var.B1 != i2) {
                n54Var.B1 = i2;
                pk7.d1().edit().putInt("selected_page", i2).commit();
            }
        }
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        n54Var.K(z, true);
        if (i == 2 && (this.a || n54Var.w0)) {
            z2 = true;
        }
        n54Var.P(z2, true);
        if (n54Var.u1.z()) {
            if (i == 0) {
                o24 o24Var = n54Var.W;
                if (o24Var != null) {
                    o24Var.d.requestFocus();
                }
            } else if (i == 1) {
                t24 t24Var = n54Var.p0;
                if (t24Var != null) {
                    t24Var.d.requestFocus();
                }
            } else {
                a34 a34Var = n54Var.H0;
                if (a34Var != null) {
                    a34Var.d.requestFocus();
                }
            }
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        b54 b54Var;
        b54 b54Var2;
        int i3;
        int i4;
        int i5;
        n54 n54Var = this.b;
        b54 b54Var3 = n54Var.H0;
        b54 b54Var4 = n54Var.p0;
        b54 b54Var5 = n54Var.W;
        c34 c34Var = n54Var.D0;
        w24 w24Var = n54Var.E0;
        w34 w34Var = n54Var.q0;
        r24 r24Var = n54Var.i0;
        a44 a44Var = n54Var.Q;
        int i6 = 2;
        boolean z = true;
        if (n54Var.y0 != null && n54Var.h0 != null) {
            int i7 = 8;
            if (i == 0) {
                a44Var.setVisibility(0);
                int i8 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i8 == 0) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                r24Var.setVisibility(i4);
                if (i8 == 0) {
                    i5 = 8;
                } else {
                    i5 = 0;
                }
                w34Var.setVisibility(i5);
                w24Var.setVisibility(8);
                if (c34Var != null) {
                    c34Var.setVisibility(8);
                }
            } else if (i == 1) {
                a44Var.setVisibility(8);
                r24Var.setVisibility(0);
                w34Var.setVisibility(0);
                int i9 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i9 == 0) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                w24Var.setVisibility(i3);
                if (c34Var != null) {
                    if (i9 != 0) {
                        i7 = 0;
                    }
                    c34Var.setVisibility(i7);
                }
            } else if (i == 2) {
                a44Var.setVisibility(8);
                r24Var.setVisibility(8);
                w34Var.setVisibility(8);
                w24Var.setVisibility(0);
                if (c34Var != null) {
                    c34Var.setVisibility(0);
                }
            }
        }
        n54Var.getMeasuredWidth();
        n54Var.getPaddingLeft();
        n54Var.getPaddingRight();
        o44 o44Var = n54Var.u1;
        if (o44Var != null) {
            if (i == 1) {
                if (i2 == 0) {
                    i6 = 0;
                }
                o44Var.r(i6);
            } else if (i == 2) {
                o44Var.r(3);
            } else {
                o44Var.r(0);
            }
        }
        n54Var.L(true);
        int currentItem = n54Var.h.getCurrentItem();
        if (currentItem == 0) {
            b54Var = b54Var5;
        } else if (currentItem == 1) {
            b54Var = b54Var4;
        } else {
            b54Var = b54Var3;
        }
        String obj = b54Var.d.getText().toString();
        for (int i10 = 0; i10 < 3; i10++) {
            if (i10 == 0) {
                b54Var2 = b54Var5;
            } else if (i10 == 1) {
                b54Var2 = b54Var4;
            } else {
                b54Var2 = b54Var3;
            }
            if (b54Var2 != null) {
                z44 z44Var = b54Var2.d;
                if (b54Var2 != b54Var && z44Var != null && !z44Var.getText().toString().equals(obj)) {
                    z44Var.setText(obj);
                    z44Var.setSelection(obj.length());
                }
            }
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        n54Var.Q(z);
        n54Var.Y();
    }

    @Override
    public final void c(int i) {
    }
}
