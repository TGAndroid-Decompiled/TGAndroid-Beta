package defpackage;
public final class r34 implements bff {
    public final boolean a;
    public final t54 b;

    public r34(t54 t54Var, boolean z) {
        this.b = t54Var;
        this.a = z;
    }

    @Override
    public final void a(int i) {
        boolean z;
        int i2;
        t54 t54Var = this.b;
        p34 p34Var = t54Var.h;
        boolean z2 = false;
        if (p34Var != null) {
            int currentItem = p34Var.getCurrentItem();
            if (currentItem == 2) {
                i2 = 1;
            } else if (currentItem == 1) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            if (t54Var.E1 != i2) {
                t54Var.E1 = i2;
                gj7.f1().edit().putInt("selected_page", i2).commit();
            }
        }
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        t54Var.K(z, true);
        if (i == 2 && (this.a || t54Var.z0)) {
            z2 = true;
        }
        t54Var.P(z2, true);
        if (t54Var.x1.y()) {
            if (i == 0) {
                h34 h34Var = t54Var.c0;
                if (h34Var != null) {
                    h34Var.d.requestFocus();
                }
            } else if (i == 1) {
                h34 h34Var2 = t54Var.s0;
                if (h34Var2 != null) {
                    h34Var2.d.requestFocus();
                }
            } else {
                h34 h34Var3 = t54Var.K0;
                if (h34Var3 != null) {
                    h34Var3.d.requestFocus();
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
        t54 t54Var = this.b;
        h34 h34Var3 = t54Var.K0;
        h34 h34Var4 = t54Var.s0;
        h34 h34Var5 = t54Var.c0;
        u6a u6aVar = t54Var.G0;
        j34 j34Var = t54Var.H0;
        d44 d44Var = t54Var.t0;
        j34 j34Var2 = t54Var.l0;
        h44 h44Var = t54Var.T;
        int i6 = 2;
        boolean z = true;
        if (t54Var.B0 != null && t54Var.k0 != null) {
            int i7 = 8;
            if (i == 0) {
                h44Var.setVisibility(0);
                int i8 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i8 == 0) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                j34Var2.setVisibility(i4);
                if (i8 == 0) {
                    i5 = 8;
                } else {
                    i5 = 0;
                }
                d44Var.setVisibility(i5);
                j34Var.setVisibility(8);
                if (u6aVar != null) {
                    u6aVar.setVisibility(8);
                }
            } else if (i == 1) {
                h44Var.setVisibility(8);
                j34Var2.setVisibility(0);
                d44Var.setVisibility(0);
                int i9 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i9 == 0) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                j34Var.setVisibility(i3);
                if (u6aVar != null) {
                    if (i9 != 0) {
                        i7 = 0;
                    }
                    u6aVar.setVisibility(i7);
                }
            } else if (i == 2) {
                h44Var.setVisibility(8);
                j34Var2.setVisibility(8);
                d44Var.setVisibility(8);
                j34Var.setVisibility(0);
                if (u6aVar != null) {
                    u6aVar.setVisibility(0);
                }
            }
        }
        t54Var.getMeasuredWidth();
        t54Var.getPaddingLeft();
        t54Var.getPaddingRight();
        v44 v44Var = t54Var.x1;
        if (v44Var != null) {
            if (i == 1) {
                if (i2 == 0) {
                    i6 = 0;
                }
                v44Var.q(i6);
            } else if (i == 2) {
                v44Var.q(3);
            } else {
                v44Var.q(0);
            }
        }
        t54Var.L(true);
        int currentItem = t54Var.h.getCurrentItem();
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
                g54 g54Var = h34Var2.d;
                if (h34Var2 != h34Var && g54Var != null && !g54Var.getText().toString().equals(obj)) {
                    g54Var.setText(obj);
                    g54Var.setSelection(obj.length());
                }
            }
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        t54Var.Q(z);
        t54Var.Y();
    }

    @Override
    public final void c(int i) {
    }
}
