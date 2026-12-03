package defpackage;
public final class k24 implements eoc {
    public final boolean a;
    public final s44 b;

    public k24(s44 s44Var, boolean z) {
        this.b = s44Var;
        this.a = z;
    }

    @Override
    public final void a(int i) {
        boolean z;
        int i2;
        s44 s44Var = this.b;
        h24 h24Var = s44Var.h;
        boolean z2 = false;
        if (h24Var != null) {
            int currentItem = h24Var.getCurrentItem();
            if (currentItem == 2) {
                i2 = 1;
            } else if (currentItem == 1) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            if (s44Var.B1 != i2) {
                s44Var.B1 = i2;
                ah7.d1().edit().putInt("selected_page", i2).commit();
            }
        }
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        s44Var.L(z, true);
        if (i == 2 && (this.a || s44Var.w0)) {
            z2 = true;
        }
        s44Var.Q(z2, true);
        if (s44Var.u1.z()) {
            if (i == 0) {
                s14 s14Var = s44Var.W;
                if (s14Var != null) {
                    s14Var.d.requestFocus();
                }
            } else if (i == 1) {
                x14 x14Var = s44Var.p0;
                if (x14Var != null) {
                    x14Var.d.requestFocus();
                }
            } else {
                e24 e24Var = s44Var.H0;
                if (e24Var != null) {
                    e24Var.d.requestFocus();
                }
            }
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        g44 g44Var;
        g44 g44Var2;
        int i3;
        int i4;
        int i5;
        s44 s44Var = this.b;
        g44 g44Var3 = s44Var.H0;
        g44 g44Var4 = s44Var.p0;
        g44 g44Var5 = s44Var.W;
        g24 g24Var = s44Var.D0;
        a24 a24Var = s44Var.E0;
        a34 a34Var = s44Var.q0;
        v14 v14Var = s44Var.i0;
        f34 f34Var = s44Var.Q;
        int i6 = 2;
        boolean z = true;
        if (s44Var.y0 != null && s44Var.h0 != null) {
            int i7 = 8;
            if (i == 0) {
                f34Var.setVisibility(0);
                int i8 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i8 == 0) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                v14Var.setVisibility(i4);
                if (i8 == 0) {
                    i5 = 8;
                } else {
                    i5 = 0;
                }
                a34Var.setVisibility(i5);
                a24Var.setVisibility(8);
                if (g24Var != null) {
                    g24Var.setVisibility(8);
                }
            } else if (i == 1) {
                f34Var.setVisibility(8);
                v14Var.setVisibility(0);
                a34Var.setVisibility(0);
                int i9 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i9 == 0) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                a24Var.setVisibility(i3);
                if (g24Var != null) {
                    if (i9 != 0) {
                        i7 = 0;
                    }
                    g24Var.setVisibility(i7);
                }
            } else if (i == 2) {
                f34Var.setVisibility(8);
                v14Var.setVisibility(8);
                a34Var.setVisibility(8);
                a24Var.setVisibility(0);
                if (g24Var != null) {
                    g24Var.setVisibility(0);
                }
            }
        }
        s44Var.getMeasuredWidth();
        s44Var.getPaddingLeft();
        s44Var.getPaddingRight();
        t34 t34Var = s44Var.u1;
        if (t34Var != null) {
            if (i == 1) {
                if (i2 == 0) {
                    i6 = 0;
                }
                t34Var.r(i6);
            } else if (i == 2) {
                t34Var.r(3);
            } else {
                t34Var.r(0);
            }
        }
        s44Var.M(true);
        int currentItem = s44Var.h.getCurrentItem();
        if (currentItem == 0) {
            g44Var = g44Var5;
        } else if (currentItem == 1) {
            g44Var = g44Var4;
        } else {
            g44Var = g44Var3;
        }
        String obj = g44Var.d.getText().toString();
        for (int i10 = 0; i10 < 3; i10++) {
            if (i10 == 0) {
                g44Var2 = g44Var5;
            } else if (i10 == 1) {
                g44Var2 = g44Var4;
            } else {
                g44Var2 = g44Var3;
            }
            if (g44Var2 != null) {
                e44 e44Var = g44Var2.d;
                if (g44Var2 != g44Var && e44Var != null && !e44Var.getText().toString().equals(obj)) {
                    e44Var.setText(obj);
                    e44Var.setSelection(obj.length());
                }
            }
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        s44Var.R(z);
        s44Var.Z();
    }

    @Override
    public final void c(int i) {
    }
}
