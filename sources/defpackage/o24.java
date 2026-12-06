package defpackage;
public final class o24 implements aqc {
    public final boolean a;
    public final w44 b;

    public o24(w44 w44Var, boolean z) {
        this.b = w44Var;
        this.a = z;
    }

    @Override
    public final void a(int i) {
        boolean z;
        int i2;
        w44 w44Var = this.b;
        l24 l24Var = w44Var.h;
        boolean z2 = false;
        if (l24Var != null) {
            int currentItem = l24Var.getCurrentItem();
            if (currentItem == 2) {
                i2 = 1;
            } else if (currentItem == 1) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            if (w44Var.B1 != i2) {
                w44Var.B1 = i2;
                qh7.d1().edit().putInt("selected_page", i2).commit();
            }
        }
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        w44Var.L(z, true);
        if (i == 2 && (this.a || w44Var.w0)) {
            z2 = true;
        }
        w44Var.Q(z2, true);
        if (w44Var.u1.z()) {
            if (i == 0) {
                w14 w14Var = w44Var.W;
                if (w14Var != null) {
                    w14Var.d.requestFocus();
                }
            } else if (i == 1) {
                b24 b24Var = w44Var.p0;
                if (b24Var != null) {
                    b24Var.d.requestFocus();
                }
            } else {
                i24 i24Var = w44Var.H0;
                if (i24Var != null) {
                    i24Var.d.requestFocus();
                }
            }
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        k44 k44Var;
        k44 k44Var2;
        int i3;
        int i4;
        int i5;
        w44 w44Var = this.b;
        k44 k44Var3 = w44Var.H0;
        k44 k44Var4 = w44Var.p0;
        k44 k44Var5 = w44Var.W;
        k24 k24Var = w44Var.D0;
        e24 e24Var = w44Var.E0;
        e34 e34Var = w44Var.q0;
        z14 z14Var = w44Var.i0;
        j34 j34Var = w44Var.Q;
        int i6 = 2;
        boolean z = true;
        if (w44Var.y0 != null && w44Var.h0 != null) {
            int i7 = 8;
            if (i == 0) {
                j34Var.setVisibility(0);
                int i8 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i8 == 0) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                z14Var.setVisibility(i4);
                if (i8 == 0) {
                    i5 = 8;
                } else {
                    i5 = 0;
                }
                e34Var.setVisibility(i5);
                e24Var.setVisibility(8);
                if (k24Var != null) {
                    k24Var.setVisibility(8);
                }
            } else if (i == 1) {
                j34Var.setVisibility(8);
                z14Var.setVisibility(0);
                e34Var.setVisibility(0);
                int i9 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i9 == 0) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                e24Var.setVisibility(i3);
                if (k24Var != null) {
                    if (i9 != 0) {
                        i7 = 0;
                    }
                    k24Var.setVisibility(i7);
                }
            } else if (i == 2) {
                j34Var.setVisibility(8);
                z14Var.setVisibility(8);
                e34Var.setVisibility(8);
                e24Var.setVisibility(0);
                if (k24Var != null) {
                    k24Var.setVisibility(0);
                }
            }
        }
        w44Var.getMeasuredWidth();
        w44Var.getPaddingLeft();
        w44Var.getPaddingRight();
        x34 x34Var = w44Var.u1;
        if (x34Var != null) {
            if (i == 1) {
                if (i2 == 0) {
                    i6 = 0;
                }
                x34Var.r(i6);
            } else if (i == 2) {
                x34Var.r(3);
            } else {
                x34Var.r(0);
            }
        }
        w44Var.M(true);
        int currentItem = w44Var.h.getCurrentItem();
        if (currentItem == 0) {
            k44Var = k44Var5;
        } else if (currentItem == 1) {
            k44Var = k44Var4;
        } else {
            k44Var = k44Var3;
        }
        String obj = k44Var.d.getText().toString();
        for (int i10 = 0; i10 < 3; i10++) {
            if (i10 == 0) {
                k44Var2 = k44Var5;
            } else if (i10 == 1) {
                k44Var2 = k44Var4;
            } else {
                k44Var2 = k44Var3;
            }
            if (k44Var2 != null) {
                i44 i44Var = k44Var2.d;
                if (k44Var2 != k44Var && i44Var != null && !i44Var.getText().toString().equals(obj)) {
                    i44Var.setText(obj);
                    i44Var.setSelection(obj.length());
                }
            }
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        w44Var.R(z);
        w44Var.Z();
    }

    @Override
    public final void c(int i) {
    }
}
