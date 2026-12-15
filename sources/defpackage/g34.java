package defpackage;
public final class g34 implements lsc {
    public final boolean a;
    public final o54 b;

    public g34(o54 o54Var, boolean z) {
        this.b = o54Var;
        this.a = z;
    }

    @Override
    public final void a(int i) {
        boolean z;
        int i2;
        o54 o54Var = this.b;
        d34 d34Var = o54Var.h;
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
            if (o54Var.B1 != i2) {
                o54Var.B1 = i2;
                lj7.d1().edit().putInt("selected_page", i2).commit();
            }
        }
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        o54Var.L(z, true);
        if (i == 2 && (this.a || o54Var.w0)) {
            z2 = true;
        }
        o54Var.Q(z2, true);
        if (o54Var.u1.z()) {
            if (i == 0) {
                o24 o24Var = o54Var.W;
                if (o24Var != null) {
                    o24Var.d.requestFocus();
                }
            } else if (i == 1) {
                t24 t24Var = o54Var.p0;
                if (t24Var != null) {
                    t24Var.d.requestFocus();
                }
            } else {
                a34 a34Var = o54Var.H0;
                if (a34Var != null) {
                    a34Var.d.requestFocus();
                }
            }
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        c54 c54Var;
        c54 c54Var2;
        int i3;
        int i4;
        int i5;
        o54 o54Var = this.b;
        c54 c54Var3 = o54Var.H0;
        c54 c54Var4 = o54Var.p0;
        c54 c54Var5 = o54Var.W;
        c34 c34Var = o54Var.D0;
        w24 w24Var = o54Var.E0;
        w34 w34Var = o54Var.q0;
        r24 r24Var = o54Var.i0;
        b44 b44Var = o54Var.Q;
        int i6 = 2;
        boolean z = true;
        if (o54Var.y0 != null && o54Var.h0 != null) {
            int i7 = 8;
            if (i == 0) {
                b44Var.setVisibility(0);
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
                b44Var.setVisibility(8);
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
                b44Var.setVisibility(8);
                r24Var.setVisibility(8);
                w34Var.setVisibility(8);
                w24Var.setVisibility(0);
                if (c34Var != null) {
                    c34Var.setVisibility(0);
                }
            }
        }
        o54Var.getMeasuredWidth();
        o54Var.getPaddingLeft();
        o54Var.getPaddingRight();
        p44 p44Var = o54Var.u1;
        if (p44Var != null) {
            if (i == 1) {
                if (i2 == 0) {
                    i6 = 0;
                }
                p44Var.r(i6);
            } else if (i == 2) {
                p44Var.r(3);
            } else {
                p44Var.r(0);
            }
        }
        o54Var.M(true);
        int currentItem = o54Var.h.getCurrentItem();
        if (currentItem == 0) {
            c54Var = c54Var5;
        } else if (currentItem == 1) {
            c54Var = c54Var4;
        } else {
            c54Var = c54Var3;
        }
        String obj = c54Var.d.getText().toString();
        for (int i10 = 0; i10 < 3; i10++) {
            if (i10 == 0) {
                c54Var2 = c54Var5;
            } else if (i10 == 1) {
                c54Var2 = c54Var4;
            } else {
                c54Var2 = c54Var3;
            }
            if (c54Var2 != null) {
                a54 a54Var = c54Var2.d;
                if (c54Var2 != c54Var && a54Var != null && !a54Var.getText().toString().equals(obj)) {
                    a54Var.setText(obj);
                    a54Var.setSelection(obj.length());
                }
            }
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        o54Var.R(z);
        o54Var.Z();
    }

    @Override
    public final void c(int i) {
    }
}
