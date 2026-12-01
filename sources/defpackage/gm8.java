package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Switch;
public final class gm8 extends pb9 {
    public final Context c;
    public final im8 d;

    public gm8(im8 im8Var, Context context) {
        this.d = im8Var;
        this.c = context;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        int i;
        int b = vc9Var.b();
        im8 im8Var = this.d;
        if (b != im8Var.j0 && b != im8Var.v0 && b != im8Var.w0) {
            if (im8Var.J && b >= (i = im8Var.o0) && b < im8Var.E + i) {
                if (b - i < im8Var.y) {
                    return false;
                }
            } else if (b != im8Var.p0 && b != im8Var.s0 && b != im8Var.t0 && (im8Var.O != 0 || b != im8Var.u0)) {
                return false;
            }
            return true;
        }
        return !im8Var.J;
    }

    @Override
    public final int b() {
        return this.d.y0;
    }

    @Override
    public final int d(int i) {
        im8 im8Var = this.d;
        if (i != im8Var.i0 && i != im8Var.n0 && i != im8Var.r0) {
            if (i == im8Var.m0) {
                return 1;
            }
            if (i != im8Var.q0 && i != im8Var.x0 && i != im8Var.l0) {
                if (i == im8Var.p0) {
                    return 3;
                }
                if (i == im8Var.j0) {
                    return 4;
                }
                if (i == im8Var.k0) {
                    return 7;
                }
                if (i != im8Var.s0 && i != im8Var.t0 && i != im8Var.u0 && i != im8Var.v0 && i != im8Var.w0) {
                    return 5;
                }
                return 6;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        im8 im8Var = this.d;
        byte b = im8Var.O;
        boolean z = im8Var.e0;
        int i6 = vc9Var.f;
        View view = vc9Var.a;
        boolean z2 = true;
        if (i6 != 0) {
            boolean z3 = false;
            if (i6 != 6) {
                Context context = this.c;
                if (i6 != 2) {
                    if (i6 == 3) {
                        spb spbVar = (spb) view;
                        spbVar.g(-1, zsb.q6);
                        Drawable drawable = context.getResources().getDrawable(2131232578);
                        Drawable drawable2 = context.getResources().getDrawable(2131232579);
                        int i7 = zsb.N6;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        xtb.x(spbVar, drawable, i7, null, mode);
                        xtb.x(spbVar, drawable2, zsb.k7, null, mode);
                        co2 co2Var = new co2(drawable, drawable2);
                        if (z) {
                            i5 = 2131743713;
                        } else {
                            i5 = 2131754464;
                        }
                        spbVar.p(ue6.M0(i5, null), co2Var, false);
                        return;
                    }
                    return;
                }
                iqb iqbVar = (iqb) view;
                iqbVar.setFixedSize(0);
                xtb.Z(iqbVar, context, 2131231236, zsb.b7);
                if (i == im8Var.l0) {
                    iqbVar.setText(ue6.M0(2131754465, null));
                    return;
                } else if (i == im8Var.x0) {
                    iqbVar.setFixedSize(12);
                    iqbVar.setText(null);
                    return;
                } else {
                    int i8 = im8Var.n - im8Var.E;
                    if (i8 <= 0) {
                        if (z) {
                            i4 = 2131743753;
                        } else {
                            i4 = 2131754462;
                        }
                        iqbVar.setText(ue6.M0(i4, null));
                        return;
                    } else if (z) {
                        iqbVar.setText(ue6.H(',', "TodoNewTaskInfo", i8));
                        return;
                    } else {
                        iqbVar.setText(ue6.a0("AddAnOptionInfo", null, 2131754463, ue6.G(i8, "Option", new Object[0])));
                        return;
                    }
                }
            }
            wpb wpbVar = (wpb) view;
            wpbVar.setEnabled(!im8Var.J);
            Switch checkBox = wpbVar.getCheckBox();
            if (!im8Var.J) {
                f = 1.0f;
            } else {
                f = 0.6f;
            }
            checkBox.setAlpha(f);
            if (i == im8Var.v0) {
                wpbVar.f(ue6.M0(2131743738, null), im8Var.I, true);
                wpbVar.e(null, true);
                return;
            } else if (i == im8Var.w0) {
                wpbVar.f(ue6.M0(2131743737, null), im8Var.K, false);
                wpbVar.e(null, true);
                return;
            } else if (i == im8Var.s0) {
                String M0 = ue6.M0(2131746897, null);
                boolean z4 = im8Var.H;
                if (im8Var.t0 != -1 || im8Var.u0 != -1) {
                    z3 = true;
                }
                wpbVar.f(M0, z4, z3);
                wpbVar.e(null, true);
                return;
            } else if (i == im8Var.t0) {
                String M02 = ue6.M0(2131746885, null);
                boolean z5 = im8Var.L;
                if (im8Var.u0 != -1) {
                    z3 = true;
                }
                wpbVar.f(M02, z5, z3);
                wpbVar.e(null, true);
                return;
            } else if (i == im8Var.u0) {
                wpbVar.f(ue6.M0(2131746883, null), im8Var.M, false);
                if (b != 0) {
                    z2 = false;
                }
                wpbVar.e(null, z2);
                return;
            } else {
                return;
            }
        }
        li5 li5Var = (li5) view;
        if (i == im8Var.i0) {
            if (z) {
                if (im8Var.A0 != null) {
                    i3 = 2131743719;
                } else {
                    i3 = 2131743699;
                }
            } else {
                i3 = 2131746884;
            }
            li5Var.setText(ue6.M0(i3, null));
        } else if (i == im8Var.n0) {
            if (b == 1) {
                li5Var.setText(ue6.M0(2131746166, null));
                return;
            }
            if (z) {
                i2 = 2131743717;
            } else {
                i2 = 2131754231;
            }
            li5Var.setText(ue6.M0(i2, null));
        } else if (i == im8Var.r0) {
            li5Var.setText(ue6.M0(2131745215, null));
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        fm8 fm8Var;
        im8 im8Var = this.d;
        boolean z = im8Var.d0;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 6) {
                                if (i != 7) {
                                    fm8 fm8Var2 = new fm8(this, context, z ? 1 : 0, new uu7(im8Var, (byte) 20));
                                    xtb.h(zsb.d6, null, fm8Var2);
                                    fm8Var2.c(new cz(this, fm8Var2, (byte) 9));
                                    fm8Var2.setShowNextButton(true);
                                    EditTextBoldCursor textView = fm8Var2.getTextView();
                                    textView.setImeOptions(textView.getImeOptions() | 5);
                                    textView.setOnEditorActionListener(new gf(this, fm8Var2, (byte) 3));
                                    textView.setOnKeyListener(new w6(fm8Var2, (byte) 5));
                                    fm8Var = fm8Var2;
                                } else {
                                    em8 em8Var = new em8(this, context, z ? 1 : 0);
                                    em8Var.e();
                                    xtb.h(zsb.d6, null, em8Var);
                                    em8Var.c(new cz(this, em8Var, (byte) 8));
                                    fm8Var = em8Var;
                                }
                            } else {
                                View wpbVar = new wpb(context);
                                xtb.h(zsb.d6, null, wpbVar);
                                fm8Var = wpbVar;
                            }
                        } else {
                            dm8 dm8Var = new dm8(this, context, z ? 1 : 0);
                            dm8Var.e();
                            xtb.h(zsb.d6, null, dm8Var);
                            dm8Var.c(new cz(this, dm8Var, (byte) 7));
                            fm8Var = dm8Var;
                        }
                    } else {
                        View spbVar = new spb(context);
                        xtb.h(zsb.d6, null, spbVar);
                        fm8Var = spbVar;
                    }
                } else {
                    fm8Var = new iqb(context);
                }
            } else {
                fm8Var = new lha(context, (jm9) null);
            }
        } else {
            View li5Var = new li5(this.c, zsb.L6, 21, 15, false, null);
            xtb.h(zsb.d6, null, li5Var);
            fm8Var = li5Var;
        }
        return rw6.h(fm8Var, fm8Var, -1, -2);
    }

    @Override
    public final void y(vc9 vc9Var) {
        boolean z;
        int i;
        int i2;
        int i3;
        im8 im8Var = this.d;
        boolean z2 = im8Var.e0;
        int i4 = vc9Var.f;
        View view = vc9Var.a;
        float f = 0.6f;
        CharSequence charSequence = "";
        float f2 = 1.0f;
        if (i4 == 4) {
            lm8 lm8Var = (lm8) view;
            lm8Var.setTag(1);
            bz bzVar = lm8Var.d;
            CharSequence charSequence2 = im8Var.F;
            if (charSequence2 != null) {
                charSequence = charSequence2;
            }
            if (z2) {
                i3 = 2131743698;
            } else {
                i3 = 2131746167;
            }
            lm8Var.o(charSequence, ue6.M0(i3, null), false);
            lm8Var.setTag(null);
            lm8Var.setEnabled(!im8Var.J);
            bzVar.setEnabled(!im8Var.J);
            int i5 = zsb.G6;
            if (!im8Var.J) {
                f = 1.0f;
            }
            xtb.Y(bzVar, xtb.K(f, i5), im8Var.getResourceProvider());
            im8Var.s0(vc9Var.b(), view);
        } else if (i4 == 5) {
            int b = vc9Var.b();
            lm8 lm8Var2 = (lm8) view;
            lm8Var2.setTag(1);
            bz bzVar2 = lm8Var2.d;
            int i6 = b - im8Var.o0;
            if (im8Var.J && i6 < im8Var.y) {
                z = false;
            } else {
                z = true;
            }
            bzVar2.setEnabled(z);
            int i7 = zsb.G6;
            if (z) {
                f = 1.0f;
            }
            xtb.Y(bzVar2, xtb.K(f, i7), im8Var.getResourceProvider());
            CharSequence charSequence3 = im8Var.w[i6];
            if (z2) {
                i = 2131743700;
            } else {
                i = 2131747493;
            }
            lm8Var2.o(charSequence3, ue6.M0(i, null), true);
            lm8Var2.setTag(null);
            ImageView imageView = lm8Var2.f;
            if (imageView != null) {
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
            }
            ImageView imageView2 = lm8Var2.h;
            if (imageView2 != null) {
                if (!z) {
                    f2 = 0.45f;
                }
                imageView2.setAlpha(f2);
            }
            if (!im8Var.g0 && im8Var.h0 == b) {
                EditTextBoldCursor textView = lm8Var2.getTextView();
                textView.requestFocus();
                gl.F3(textView);
                im8Var.g0 = false;
                im8Var.h0 = -1;
            }
            im8Var.s0(b, view);
        } else if (i4 == 7) {
            lm8 lm8Var3 = (lm8) view;
            lm8Var3.setTag(1);
            CharSequence charSequence4 = im8Var.G;
            if (charSequence4 != null) {
                charSequence = charSequence4;
            }
            lm8Var3.o(charSequence, ue6.M0(2131754467, null), false);
            lm8Var3.setTag(null);
            im8Var.s0(vc9Var.b(), view);
        }
    }

    @Override
    public final void z(vc9 vc9Var) {
        int i = vc9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((lm8) vc9Var.a).getTextView();
            if (textView.isFocused()) {
                im8 im8Var = this.d;
                if (im8Var.d0) {
                    zjb zjbVar = im8Var.R;
                    if (zjbVar != null) {
                        zjbVar.f();
                    }
                    im8Var.l0(true);
                }
                im8Var.c0 = null;
                textView.clearFocus();
                gl.u1(textView);
            }
        }
    }
}
