package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Switch;
public final class vp8 extends gf9 {
    public final Context c;
    public final xp8 d;

    public vp8(xp8 xp8Var, Context context) {
        this.d = xp8Var;
        this.c = context;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int i;
        int b = ig9Var.b();
        xp8 xp8Var = this.d;
        if (b != xp8Var.j0 && b != xp8Var.v0 && b != xp8Var.w0) {
            if (xp8Var.J && b >= (i = xp8Var.o0) && b < xp8Var.E + i) {
                if (b - i < xp8Var.y) {
                    return false;
                }
            } else if (b != xp8Var.p0 && b != xp8Var.s0 && b != xp8Var.t0 && (xp8Var.O != 0 || b != xp8Var.u0)) {
                return false;
            }
            return true;
        }
        return !xp8Var.J;
    }

    @Override
    public final int b() {
        return this.d.y0;
    }

    @Override
    public final int d(int i) {
        xp8 xp8Var = this.d;
        if (i != xp8Var.i0 && i != xp8Var.n0 && i != xp8Var.r0) {
            if (i == xp8Var.m0) {
                return 1;
            }
            if (i != xp8Var.q0 && i != xp8Var.x0 && i != xp8Var.l0) {
                if (i == xp8Var.p0) {
                    return 3;
                }
                if (i == xp8Var.j0) {
                    return 4;
                }
                if (i == xp8Var.k0) {
                    return 7;
                }
                if (i != xp8Var.s0 && i != xp8Var.t0 && i != xp8Var.u0 && i != xp8Var.v0 && i != xp8Var.w0) {
                    return 5;
                }
                return 6;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        xp8 xp8Var = this.d;
        byte b = xp8Var.O;
        boolean z = xp8Var.e0;
        int i6 = ig9Var.f;
        View view = ig9Var.a;
        boolean z2 = true;
        if (i6 != 0) {
            boolean z3 = false;
            if (i6 != 6) {
                Context context = this.c;
                if (i6 != 2) {
                    if (i6 == 3) {
                        gtb gtbVar = (gtb) view;
                        gtbVar.g(-1, nwb.q6);
                        Drawable drawable = context.getResources().getDrawable(2131232585);
                        Drawable drawable2 = context.getResources().getDrawable(2131232586);
                        int i7 = nwb.N6;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        lxb.x(gtbVar, drawable, i7, null, mode);
                        lxb.x(gtbVar, drawable2, nwb.k7, null, mode);
                        zo2 zo2Var = new zo2(drawable, drawable2);
                        if (z) {
                            i5 = 2131743654;
                        } else {
                            i5 = 2131754464;
                        }
                        gtbVar.p(kh6.M0(i5, null), zo2Var, false);
                        return;
                    }
                    return;
                }
                wtb wtbVar = (wtb) view;
                wtbVar.setFixedSize(0);
                lxb.Z(wtbVar, context, 2131231236, nwb.b7);
                if (i == xp8Var.l0) {
                    wtbVar.setText(kh6.M0(2131754465, null));
                    return;
                } else if (i == xp8Var.x0) {
                    wtbVar.setFixedSize(12);
                    wtbVar.setText(null);
                    return;
                } else {
                    int i8 = xp8Var.n - xp8Var.E;
                    if (i8 <= 0) {
                        if (z) {
                            i4 = 2131743694;
                        } else {
                            i4 = 2131754462;
                        }
                        wtbVar.setText(kh6.M0(i4, null));
                        return;
                    } else if (z) {
                        wtbVar.setText(kh6.H(',', "TodoNewTaskInfo", i8));
                        return;
                    } else {
                        wtbVar.setText(kh6.a0("AddAnOptionInfo", null, 2131754463, kh6.G(i8, "Option", new Object[0])));
                        return;
                    }
                }
            }
            ktb ktbVar = (ktb) view;
            ktbVar.setEnabled(!xp8Var.J);
            Switch checkBox = ktbVar.getCheckBox();
            if (!xp8Var.J) {
                f = 1.0f;
            } else {
                f = 0.6f;
            }
            checkBox.setAlpha(f);
            if (i == xp8Var.v0) {
                ktbVar.f(kh6.M0(2131743679, null), xp8Var.I, true);
                ktbVar.e(null, true);
                return;
            } else if (i == xp8Var.w0) {
                ktbVar.f(kh6.M0(2131743678, null), xp8Var.K, false);
                ktbVar.e(null, true);
                return;
            } else if (i == xp8Var.s0) {
                String M0 = kh6.M0(2131746844, null);
                boolean z4 = xp8Var.H;
                if (xp8Var.t0 != -1 || xp8Var.u0 != -1) {
                    z3 = true;
                }
                ktbVar.f(M0, z4, z3);
                ktbVar.e(null, true);
                return;
            } else if (i == xp8Var.t0) {
                String M02 = kh6.M0(2131746832, null);
                boolean z5 = xp8Var.L;
                if (xp8Var.u0 != -1) {
                    z3 = true;
                }
                ktbVar.f(M02, z5, z3);
                ktbVar.e(null, true);
                return;
            } else if (i == xp8Var.u0) {
                ktbVar.f(kh6.M0(2131746830, null), xp8Var.M, false);
                if (b != 0) {
                    z2 = false;
                }
                ktbVar.e(null, z2);
                return;
            } else {
                return;
            }
        }
        zk5 zk5Var = (zk5) view;
        if (i == xp8Var.i0) {
            if (z) {
                if (xp8Var.A0 != null) {
                    i3 = 2131743660;
                } else {
                    i3 = 2131743640;
                }
            } else {
                i3 = 2131746831;
            }
            zk5Var.setText(kh6.M0(i3, null));
        } else if (i == xp8Var.n0) {
            if (b == 1) {
                zk5Var.setText(kh6.M0(2131746113, null));
                return;
            }
            if (z) {
                i2 = 2131743658;
            } else {
                i2 = 2131754231;
            }
            zk5Var.setText(kh6.M0(i2, null));
        } else if (i == xp8Var.r0) {
            zk5Var.setText(kh6.M0(2131745159, null));
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        up8 up8Var;
        xp8 xp8Var = this.d;
        boolean z = xp8Var.d0;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 6) {
                                if (i != 7) {
                                    up8 up8Var2 = new up8(this, context, z ? 1 : 0, new sc7(xp8Var, (byte) 23));
                                    lxb.h(nwb.d6, null, up8Var2);
                                    up8Var2.c(new b00(this, up8Var2, (byte) 9));
                                    up8Var2.setShowNextButton(true);
                                    EditTextBoldCursor textView = up8Var2.getTextView();
                                    textView.setImeOptions(textView.getImeOptions() | 5);
                                    textView.setOnEditorActionListener(new cg(this, up8Var2, (byte) 3));
                                    textView.setOnKeyListener(new y6(up8Var2, (byte) 5));
                                    up8Var = up8Var2;
                                } else {
                                    tp8 tp8Var = new tp8(this, context, z ? 1 : 0);
                                    tp8Var.e();
                                    lxb.h(nwb.d6, null, tp8Var);
                                    tp8Var.c(new b00(this, tp8Var, (byte) 8));
                                    up8Var = tp8Var;
                                }
                            } else {
                                View ktbVar = new ktb(context);
                                lxb.h(nwb.d6, null, ktbVar);
                                up8Var = ktbVar;
                            }
                        } else {
                            sp8 sp8Var = new sp8(this, context, z ? 1 : 0);
                            sp8Var.e();
                            lxb.h(nwb.d6, null, sp8Var);
                            sp8Var.c(new b00(this, sp8Var, (byte) 7));
                            up8Var = sp8Var;
                        }
                    } else {
                        View gtbVar = new gtb(context);
                        lxb.h(nwb.d6, null, gtbVar);
                        up8Var = gtbVar;
                    }
                } else {
                    up8Var = new wtb(context);
                }
            } else {
                up8Var = new ska(context, (op9) null);
            }
        } else {
            View zk5Var = new zk5(this.c, nwb.L6, 21, 15, false, null);
            lxb.h(nwb.d6, null, zk5Var);
            up8Var = zk5Var;
        }
        return j07.h(up8Var, up8Var, -1, -2);
    }

    @Override
    public final void y(ig9 ig9Var) {
        boolean z;
        int i;
        int i2;
        int i3;
        xp8 xp8Var = this.d;
        boolean z2 = xp8Var.e0;
        int i4 = ig9Var.f;
        View view = ig9Var.a;
        float f = 0.6f;
        CharSequence charSequence = "";
        float f2 = 1.0f;
        if (i4 == 4) {
            aq8 aq8Var = (aq8) view;
            aq8Var.setTag(1);
            a00 a00Var = aq8Var.d;
            CharSequence charSequence2 = xp8Var.F;
            if (charSequence2 != null) {
                charSequence = charSequence2;
            }
            if (z2) {
                i3 = 2131743639;
            } else {
                i3 = 2131746114;
            }
            aq8Var.o(charSequence, kh6.M0(i3, null), false);
            aq8Var.setTag(null);
            aq8Var.setEnabled(!xp8Var.J);
            a00Var.setEnabled(!xp8Var.J);
            int i5 = nwb.G6;
            if (!xp8Var.J) {
                f = 1.0f;
            }
            lxb.Y(a00Var, lxb.K(f, i5), xp8Var.getResourceProvider());
            xp8Var.t0(ig9Var.b(), view);
        } else if (i4 == 5) {
            int b = ig9Var.b();
            aq8 aq8Var2 = (aq8) view;
            aq8Var2.setTag(1);
            a00 a00Var2 = aq8Var2.d;
            int i6 = b - xp8Var.o0;
            if (xp8Var.J && i6 < xp8Var.y) {
                z = false;
            } else {
                z = true;
            }
            a00Var2.setEnabled(z);
            int i7 = nwb.G6;
            if (z) {
                f = 1.0f;
            }
            lxb.Y(a00Var2, lxb.K(f, i7), xp8Var.getResourceProvider());
            CharSequence charSequence3 = xp8Var.w[i6];
            if (z2) {
                i = 2131743641;
            } else {
                i = 2131747440;
            }
            aq8Var2.o(charSequence3, kh6.M0(i, null), true);
            aq8Var2.setTag(null);
            ImageView imageView = aq8Var2.f;
            if (imageView != null) {
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
            }
            ImageView imageView2 = aq8Var2.h;
            if (imageView2 != null) {
                if (!z) {
                    f2 = 0.45f;
                }
                imageView2.setAlpha(f2);
            }
            if (!xp8Var.g0 && xp8Var.h0 == b) {
                EditTextBoldCursor textView = aq8Var2.getTextView();
                textView.requestFocus();
                bm.H3(textView);
                xp8Var.g0 = false;
                xp8Var.h0 = -1;
            }
            xp8Var.t0(b, view);
        } else if (i4 == 7) {
            aq8 aq8Var3 = (aq8) view;
            aq8Var3.setTag(1);
            CharSequence charSequence4 = xp8Var.G;
            if (charSequence4 != null) {
                charSequence = charSequence4;
            }
            aq8Var3.o(charSequence, kh6.M0(2131754467, null), false);
            aq8Var3.setTag(null);
            xp8Var.t0(ig9Var.b(), view);
        }
    }

    @Override
    public final void z(ig9 ig9Var) {
        int i = ig9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((aq8) ig9Var.a).getTextView();
            if (textView.isFocused()) {
                xp8 xp8Var = this.d;
                if (xp8Var.d0) {
                    nnb nnbVar = xp8Var.R;
                    if (nnbVar != null) {
                        nnbVar.f();
                    }
                    xp8Var.m0(true);
                }
                xp8Var.c0 = null;
                textView.clearFocus();
                bm.w1(textView);
            }
        }
    }
}
