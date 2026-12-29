package defpackage;
public final class s34 implements yif {
    public final boolean a;
    public final u54 b;

    public s34(u54 u54Var, boolean z) {
        this.b = u54Var;
        this.a = z;
    }

    @Override
    public final void a(int i) {
        boolean z;
        int i2;
        u54 u54Var = this.b;
        q34 q34Var = u54Var.h;
        boolean z2 = false;
        if (q34Var != null) {
            int currentItem = q34Var.getCurrentItem();
            if (currentItem == 2) {
                i2 = 1;
            } else if (currentItem == 1) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            if (u54Var.E1 != i2) {
                u54Var.E1 = i2;
                mk7.f1().edit().putInt("selected_page", i2).commit();
            }
        }
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        u54Var.K(z, true);
        if (i == 2 && (this.a || u54Var.z0)) {
            z2 = true;
        }
        u54Var.P(z2, true);
        if (u54Var.x1.y()) {
            if (i == 0) {
                i34 i34Var = u54Var.c0;
                if (i34Var != null) {
                    i34Var.d.requestFocus();
                }
            } else if (i == 1) {
                i34 i34Var2 = u54Var.s0;
                if (i34Var2 != null) {
                    i34Var2.d.requestFocus();
                }
            } else {
                i34 i34Var3 = u54Var.K0;
                if (i34Var3 != null) {
                    i34Var3.d.requestFocus();
                }
            }
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        i34 i34Var;
        i34 i34Var2;
        int i3;
        int i4;
        int i5;
        u54 u54Var = this.b;
        i34 i34Var3 = u54Var.K0;
        i34 i34Var4 = u54Var.s0;
        i34 i34Var5 = u54Var.c0;
        p8a p8aVar = u54Var.G0;
        k34 k34Var = u54Var.H0;
        e44 e44Var = u54Var.t0;
        k34 k34Var2 = u54Var.l0;
        i44 i44Var = u54Var.T;
        int i6 = 2;
        boolean z = true;
        if (u54Var.B0 != null && u54Var.k0 != null) {
            int i7 = 8;
            if (i == 0) {
                i44Var.setVisibility(0);
                int i8 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i8 == 0) {
                    i4 = 8;
                } else {
                    i4 = 0;
                }
                k34Var2.setVisibility(i4);
                if (i8 == 0) {
                    i5 = 8;
                } else {
                    i5 = 0;
                }
                e44Var.setVisibility(i5);
                k34Var.setVisibility(8);
                if (p8aVar != null) {
                    p8aVar.setVisibility(8);
                }
            } else if (i == 1) {
                i44Var.setVisibility(8);
                k34Var2.setVisibility(0);
                e44Var.setVisibility(0);
                int i9 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i9 == 0) {
                    i3 = 8;
                } else {
                    i3 = 0;
                }
                k34Var.setVisibility(i3);
                if (p8aVar != null) {
                    if (i9 != 0) {
                        i7 = 0;
                    }
                    p8aVar.setVisibility(i7);
                }
            } else if (i == 2) {
                i44Var.setVisibility(8);
                k34Var2.setVisibility(8);
                e44Var.setVisibility(8);
                k34Var.setVisibility(0);
                if (p8aVar != null) {
                    p8aVar.setVisibility(0);
                }
            }
        }
        u54Var.getMeasuredWidth();
        u54Var.getPaddingLeft();
        u54Var.getPaddingRight();
        w44 w44Var = u54Var.x1;
        if (w44Var != null) {
            if (i == 1) {
                if (i2 == 0) {
                    i6 = 0;
                }
                w44Var.q(i6);
            } else if (i == 2) {
                w44Var.q(3);
            } else {
                w44Var.q(0);
            }
        }
        u54Var.L(true);
        int currentItem = u54Var.h.getCurrentItem();
        if (currentItem == 0) {
            i34Var = i34Var5;
        } else if (currentItem == 1) {
            i34Var = i34Var4;
        } else {
            i34Var = i34Var3;
        }
        String obj = i34Var.d.getText().toString();
        for (int i10 = 0; i10 < 3; i10++) {
            if (i10 == 0) {
                i34Var2 = i34Var5;
            } else if (i10 == 1) {
                i34Var2 = i34Var4;
            } else {
                i34Var2 = i34Var3;
            }
            if (i34Var2 != null) {
                h54 h54Var = i34Var2.d;
                if (i34Var2 != i34Var && h54Var != null && !h54Var.getText().toString().equals(obj)) {
                    h54Var.setText(obj);
                    h54Var.setSelection(obj.length());
                }
            }
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        u54Var.Q(z);
        u54Var.Z();
    }

    @Override
    public final void c(int i) {
    }
}
