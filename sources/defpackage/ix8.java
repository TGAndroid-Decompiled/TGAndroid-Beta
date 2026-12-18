package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Switch;
public final class ix8 extends an9 {
    public final Context c;
    public final kx8 d;

    public ix8(kx8 kx8Var, Context context) {
        this.d = kx8Var;
        this.c = context;
    }

    @Override
    public final boolean D(co9 co9Var) {
        int i;
        int b = co9Var.b();
        kx8 kx8Var = this.d;
        if (b != kx8Var.m0 && b != kx8Var.y0 && b != kx8Var.z0) {
            if (kx8Var.M && b >= (i = kx8Var.r0) && b < kx8Var.H + i) {
                if (b - i < kx8Var.y) {
                    return false;
                }
            } else if (b != kx8Var.s0 && b != kx8Var.v0 && b != kx8Var.w0 && (kx8Var.R != 0 || b != kx8Var.x0)) {
                return false;
            }
            return true;
        }
        return !kx8Var.M;
    }

    @Override
    public final int b() {
        return this.d.B0;
    }

    @Override
    public final int d(int i) {
        kx8 kx8Var = this.d;
        if (i != kx8Var.l0 && i != kx8Var.q0 && i != kx8Var.u0) {
            if (i == kx8Var.p0) {
                return 1;
            }
            if (i != kx8Var.t0 && i != kx8Var.A0 && i != kx8Var.o0) {
                if (i == kx8Var.s0) {
                    return 3;
                }
                if (i == kx8Var.m0) {
                    return 4;
                }
                if (i == kx8Var.n0) {
                    return 7;
                }
                if (i != kx8Var.v0 && i != kx8Var.w0 && i != kx8Var.x0 && i != kx8Var.y0 && i != kx8Var.z0) {
                    return 5;
                }
                return 6;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        kx8 kx8Var = this.d;
        byte b = kx8Var.R;
        boolean z = kx8Var.h0;
        int i6 = co9Var.f;
        View view = co9Var.a;
        boolean z2 = true;
        if (i6 != 0) {
            boolean z3 = false;
            if (i6 != 6) {
                Context context = this.c;
                if (i6 != 2) {
                    if (i6 == 3) {
                        b3c b3cVar = (b3c) view;
                        b3cVar.g(-1, j6c.k6);
                        Drawable drawable = context.getResources().getDrawable(2131232589);
                        Drawable drawable2 = context.getResources().getDrawable(2131232590);
                        int i7 = j6c.H6;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        m7c.x(b3cVar, drawable, i7, null, mode);
                        m7c.x(b3cVar, drawable2, j6c.e7, null, mode);
                        pq2 pq2Var = new pq2(drawable, drawable2);
                        if (z) {
                            i5 = 2131743588;
                        } else {
                            i5 = 2131754464;
                        }
                        b3cVar.p(on6.M0(i5, null), pq2Var, false);
                        return;
                    }
                    return;
                }
                r3c r3cVar = (r3c) view;
                r3cVar.setFixedSize(0);
                m7c.Z(r3cVar, context, 2131231238, j6c.V6);
                if (i == kx8Var.o0) {
                    r3cVar.setText(on6.M0(2131754465, null));
                    return;
                } else if (i == kx8Var.A0) {
                    r3cVar.setFixedSize(12);
                    r3cVar.setText(null);
                    return;
                } else {
                    int i8 = kx8Var.n - kx8Var.H;
                    if (i8 <= 0) {
                        if (z) {
                            i4 = 2131743628;
                        } else {
                            i4 = 2131754462;
                        }
                        r3cVar.setText(on6.M0(i4, null));
                        return;
                    } else if (z) {
                        r3cVar.setText(on6.H(',', "TodoNewTaskInfo", i8));
                        return;
                    } else {
                        r3cVar.setText(on6.a0("AddAnOptionInfo", null, 2131754463, on6.G(i8, "Option", new Object[0])));
                        return;
                    }
                }
            }
            f3c f3cVar = (f3c) view;
            f3cVar.setEnabled(!kx8Var.M);
            Switch checkBox = f3cVar.getCheckBox();
            if (!kx8Var.M) {
                f = 1.0f;
            } else {
                f = 0.6f;
            }
            checkBox.setAlpha(f);
            if (i == kx8Var.y0) {
                f3cVar.f(on6.M0(2131743613, null), kx8Var.L, true);
                f3cVar.e(null, true);
                return;
            } else if (i == kx8Var.z0) {
                f3cVar.f(on6.M0(2131743612, null), kx8Var.N, false);
                f3cVar.e(null, true);
                return;
            } else if (i == kx8Var.v0) {
                String M0 = on6.M0(2131746784, null);
                boolean z4 = kx8Var.K;
                if (kx8Var.w0 != -1 || kx8Var.x0 != -1) {
                    z3 = true;
                }
                f3cVar.f(M0, z4, z3);
                f3cVar.e(null, true);
                return;
            } else if (i == kx8Var.w0) {
                String M02 = on6.M0(2131746772, null);
                boolean z5 = kx8Var.O;
                if (kx8Var.x0 != -1) {
                    z3 = true;
                }
                f3cVar.f(M02, z5, z3);
                f3cVar.e(null, true);
                return;
            } else if (i == kx8Var.x0) {
                f3cVar.f(on6.M0(2131746770, null), kx8Var.P, false);
                if (b != 0) {
                    z2 = false;
                }
                f3cVar.e(null, z2);
                return;
            } else {
                return;
            }
        }
        qq5 qq5Var = (qq5) view;
        if (i == kx8Var.l0) {
            if (z) {
                if (kx8Var.D0 != null) {
                    i3 = 2131743594;
                } else {
                    i3 = 2131743574;
                }
            } else {
                i3 = 2131746771;
            }
            qq5Var.setText(on6.M0(i3, null));
        } else if (i == kx8Var.q0) {
            if (b == 1) {
                qq5Var.setText(on6.M0(2131746053, null));
                return;
            }
            if (z) {
                i2 = 2131743592;
            } else {
                i2 = 2131754231;
            }
            qq5Var.setText(on6.M0(i2, null));
        } else if (i == kx8Var.u0) {
            qq5Var.setText(on6.M0(2131745093, null));
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        hx8 hx8Var;
        kx8 kx8Var = this.d;
        boolean z = kx8Var.g0;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 6) {
                                if (i != 7) {
                                    hx8 hx8Var2 = new hx8(this, context, z ? 1 : 0, new k67(kx8Var, (byte) 25));
                                    m7c.h(j6c.X5, null, hx8Var2);
                                    hx8Var2.d(new h00(this, hx8Var2, (byte) 9));
                                    hx8Var2.setShowNextButton(true);
                                    EditTextBoldCursor textView = hx8Var2.getTextView();
                                    textView.setImeOptions(textView.getImeOptions() | 5);
                                    textView.setOnEditorActionListener(new dg(this, hx8Var2, (byte) 3));
                                    textView.setOnKeyListener(new y6(hx8Var2, (byte) 5));
                                    hx8Var = hx8Var2;
                                } else {
                                    gx8 gx8Var = new gx8(this, context, z ? 1 : 0);
                                    gx8Var.e();
                                    m7c.h(j6c.X5, null, gx8Var);
                                    gx8Var.d(new h00(this, gx8Var, (byte) 8));
                                    hx8Var = gx8Var;
                                }
                            } else {
                                View f3cVar = new f3c(context);
                                m7c.h(j6c.X5, null, f3cVar);
                                hx8Var = f3cVar;
                            }
                        } else {
                            fx8 fx8Var = new fx8(this, context, z ? 1 : 0);
                            fx8Var.e();
                            m7c.h(j6c.X5, null, fx8Var);
                            fx8Var.d(new h00(this, fx8Var, (byte) 7));
                            hx8Var = fx8Var;
                        }
                    } else {
                        View b3cVar = new b3c(context);
                        m7c.h(j6c.X5, null, b3cVar);
                        hx8Var = b3cVar;
                    }
                } else {
                    hx8Var = new r3c(context);
                }
            } else {
                hx8Var = new aua(context, (le9) null);
            }
        } else {
            View qq5Var = new qq5(this.c, j6c.F6, 21, 15, false, null);
            m7c.h(j6c.X5, null, qq5Var);
            hx8Var = qq5Var;
        }
        return ny6.g(hx8Var, hx8Var, -1, -2);
    }

    @Override
    public final void y(co9 co9Var) {
        boolean z;
        int i;
        int i2;
        int i3;
        kx8 kx8Var = this.d;
        boolean z2 = kx8Var.h0;
        int i4 = co9Var.f;
        View view = co9Var.a;
        float f = 0.6f;
        CharSequence charSequence = "";
        float f2 = 1.0f;
        if (i4 == 4) {
            nx8 nx8Var = (nx8) view;
            nx8Var.setTag(1);
            g00 g00Var = nx8Var.d;
            CharSequence charSequence2 = kx8Var.I;
            if (charSequence2 != null) {
                charSequence = charSequence2;
            }
            if (z2) {
                i3 = 2131743573;
            } else {
                i3 = 2131746054;
            }
            nx8Var.o(charSequence, on6.M0(i3, null), false);
            nx8Var.setTag(null);
            nx8Var.setEnabled(!kx8Var.M);
            g00Var.setEnabled(!kx8Var.M);
            int i5 = j6c.A6;
            if (!kx8Var.M) {
                f = 1.0f;
            }
            m7c.Y(g00Var, m7c.K(f, i5), kx8Var.getResourceProvider());
            kx8Var.B0(co9Var.b(), view);
        } else if (i4 == 5) {
            int b = co9Var.b();
            nx8 nx8Var2 = (nx8) view;
            nx8Var2.setTag(1);
            g00 g00Var2 = nx8Var2.d;
            int i6 = b - kx8Var.r0;
            if (kx8Var.M && i6 < kx8Var.y) {
                z = false;
            } else {
                z = true;
            }
            g00Var2.setEnabled(z);
            int i7 = j6c.A6;
            if (z) {
                f = 1.0f;
            }
            m7c.Y(g00Var2, m7c.K(f, i7), kx8Var.getResourceProvider());
            CharSequence charSequence3 = kx8Var.w[i6];
            if (z2) {
                i = 2131743575;
            } else {
                i = 2131747380;
            }
            nx8Var2.o(charSequence3, on6.M0(i, null), true);
            nx8Var2.setTag(null);
            ImageView imageView = nx8Var2.f;
            if (imageView != null) {
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
            }
            ImageView imageView2 = nx8Var2.h;
            if (imageView2 != null) {
                if (!z) {
                    f2 = 0.45f;
                }
                imageView2.setAlpha(f2);
            }
            if (!kx8Var.j0 && kx8Var.k0 == b) {
                EditTextBoldCursor textView = nx8Var2.getTextView();
                textView.requestFocus();
                cm.H3(textView);
                kx8Var.j0 = false;
                kx8Var.k0 = -1;
            }
            kx8Var.B0(b, view);
        } else if (i4 == 7) {
            nx8 nx8Var3 = (nx8) view;
            nx8Var3.setTag(1);
            CharSequence charSequence4 = kx8Var.J;
            if (charSequence4 != null) {
                charSequence = charSequence4;
            }
            nx8Var3.o(charSequence, on6.M0(2131754467, null), false);
            nx8Var3.setTag(null);
            kx8Var.B0(co9Var.b(), view);
        }
    }

    @Override
    public final void z(co9 co9Var) {
        int i = co9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((nx8) co9Var.a).getTextView();
            if (textView.isFocused()) {
                kx8 kx8Var = this.d;
                if (kx8Var.g0) {
                    gxb gxbVar = kx8Var.U;
                    if (gxbVar != null) {
                        gxbVar.f();
                    }
                    kx8Var.t0(true);
                }
                kx8Var.f0 = null;
                textView.clearFocus();
                cm.w1(textView);
            }
        }
    }
}
