package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Switch;
public final class an8 extends lc9 {
    public final Context c;
    public final cn8 d;

    public an8(cn8 cn8Var, Context context) {
        this.d = cn8Var;
        this.c = context;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int i;
        int b = pd9Var.b();
        cn8 cn8Var = this.d;
        if (b != cn8Var.j0 && b != cn8Var.v0 && b != cn8Var.w0) {
            if (cn8Var.J && b >= (i = cn8Var.o0) && b < cn8Var.E + i) {
                if (b - i < cn8Var.y) {
                    return false;
                }
            } else if (b != cn8Var.p0 && b != cn8Var.s0 && b != cn8Var.t0 && (cn8Var.O != 0 || b != cn8Var.u0)) {
                return false;
            }
            return true;
        }
        return !cn8Var.J;
    }

    @Override
    public final int b() {
        return this.d.y0;
    }

    @Override
    public final int d(int i) {
        cn8 cn8Var = this.d;
        if (i != cn8Var.i0 && i != cn8Var.n0 && i != cn8Var.r0) {
            if (i == cn8Var.m0) {
                return 1;
            }
            if (i != cn8Var.q0 && i != cn8Var.x0 && i != cn8Var.l0) {
                if (i == cn8Var.p0) {
                    return 3;
                }
                if (i == cn8Var.j0) {
                    return 4;
                }
                if (i == cn8Var.k0) {
                    return 7;
                }
                if (i != cn8Var.s0 && i != cn8Var.t0 && i != cn8Var.u0 && i != cn8Var.v0 && i != cn8Var.w0) {
                    return 5;
                }
                return 6;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        cn8 cn8Var = this.d;
        byte b = cn8Var.O;
        boolean z = cn8Var.e0;
        int i6 = pd9Var.f;
        View view = pd9Var.a;
        boolean z2 = true;
        if (i6 != 0) {
            boolean z3 = false;
            if (i6 != 6) {
                Context context = this.c;
                if (i6 != 2) {
                    if (i6 == 3) {
                        qqb qqbVar = (qqb) view;
                        qqbVar.g(-1, wtb.q6);
                        Drawable drawable = context.getResources().getDrawable(2131232579);
                        Drawable drawable2 = context.getResources().getDrawable(2131232580);
                        int i7 = wtb.N6;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        uub.x(qqbVar, drawable, i7, null, mode);
                        uub.x(qqbVar, drawable2, wtb.k7, null, mode);
                        qo2 qo2Var = new qo2(drawable, drawable2);
                        if (z) {
                            i5 = 2131743705;
                        } else {
                            i5 = 2131754464;
                        }
                        qqbVar.p(qf6.M0(i5, null), qo2Var, false);
                        return;
                    }
                    return;
                }
                grb grbVar = (grb) view;
                grbVar.setFixedSize(0);
                uub.Z(grbVar, context, 2131231236, wtb.b7);
                if (i == cn8Var.l0) {
                    grbVar.setText(qf6.M0(2131754465, null));
                    return;
                } else if (i == cn8Var.x0) {
                    grbVar.setFixedSize(12);
                    grbVar.setText(null);
                    return;
                } else {
                    int i8 = cn8Var.n - cn8Var.E;
                    if (i8 <= 0) {
                        if (z) {
                            i4 = 2131743745;
                        } else {
                            i4 = 2131754462;
                        }
                        grbVar.setText(qf6.M0(i4, null));
                        return;
                    } else if (z) {
                        grbVar.setText(qf6.H(',', "TodoNewTaskInfo", i8));
                        return;
                    } else {
                        grbVar.setText(qf6.a0("AddAnOptionInfo", null, 2131754463, qf6.G(i8, "Option", new Object[0])));
                        return;
                    }
                }
            }
            uqb uqbVar = (uqb) view;
            uqbVar.setEnabled(!cn8Var.J);
            Switch checkBox = uqbVar.getCheckBox();
            if (!cn8Var.J) {
                f = 1.0f;
            } else {
                f = 0.6f;
            }
            checkBox.setAlpha(f);
            if (i == cn8Var.v0) {
                uqbVar.f(qf6.M0(2131743730, null), cn8Var.I, true);
                uqbVar.e(null, true);
                return;
            } else if (i == cn8Var.w0) {
                uqbVar.f(qf6.M0(2131743729, null), cn8Var.K, false);
                uqbVar.e(null, true);
                return;
            } else if (i == cn8Var.s0) {
                String M0 = qf6.M0(2131746892, null);
                boolean z4 = cn8Var.H;
                if (cn8Var.t0 != -1 || cn8Var.u0 != -1) {
                    z3 = true;
                }
                uqbVar.f(M0, z4, z3);
                uqbVar.e(null, true);
                return;
            } else if (i == cn8Var.t0) {
                String M02 = qf6.M0(2131746880, null);
                boolean z5 = cn8Var.L;
                if (cn8Var.u0 != -1) {
                    z3 = true;
                }
                uqbVar.f(M02, z5, z3);
                uqbVar.e(null, true);
                return;
            } else if (i == cn8Var.u0) {
                uqbVar.f(qf6.M0(2131746878, null), cn8Var.M, false);
                if (b != 0) {
                    z2 = false;
                }
                uqbVar.e(null, z2);
                return;
            } else {
                return;
            }
        }
        hj5 hj5Var = (hj5) view;
        if (i == cn8Var.i0) {
            if (z) {
                if (cn8Var.A0 != null) {
                    i3 = 2131743711;
                } else {
                    i3 = 2131743691;
                }
            } else {
                i3 = 2131746879;
            }
            hj5Var.setText(qf6.M0(i3, null));
        } else if (i == cn8Var.n0) {
            if (b == 1) {
                hj5Var.setText(qf6.M0(2131746161, null));
                return;
            }
            if (z) {
                i2 = 2131743709;
            } else {
                i2 = 2131754231;
            }
            hj5Var.setText(qf6.M0(i2, null));
        } else if (i == cn8Var.r0) {
            hj5Var.setText(qf6.M0(2131745208, null));
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        zm8 zm8Var;
        cn8 cn8Var = this.d;
        boolean z = cn8Var.d0;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 6) {
                                if (i != 7) {
                                    zm8 zm8Var2 = new zm8(this, context, z ? 1 : 0, new ov7(cn8Var, (byte) 20));
                                    uub.h(wtb.d6, null, zm8Var2);
                                    zm8Var2.c(new qz(this, zm8Var2, (byte) 9));
                                    zm8Var2.setShowNextButton(true);
                                    EditTextBoldCursor textView = zm8Var2.getTextView();
                                    textView.setImeOptions(textView.getImeOptions() | 5);
                                    textView.setOnEditorActionListener(new qf(this, zm8Var2, (byte) 3));
                                    textView.setOnKeyListener(new w6(zm8Var2, (byte) 5));
                                    zm8Var = zm8Var2;
                                } else {
                                    ym8 ym8Var = new ym8(this, context, z ? 1 : 0);
                                    ym8Var.e();
                                    uub.h(wtb.d6, null, ym8Var);
                                    ym8Var.c(new qz(this, ym8Var, (byte) 8));
                                    zm8Var = ym8Var;
                                }
                            } else {
                                View uqbVar = new uqb(context);
                                uub.h(wtb.d6, null, uqbVar);
                                zm8Var = uqbVar;
                            }
                        } else {
                            xm8 xm8Var = new xm8(this, context, z ? 1 : 0);
                            xm8Var.e();
                            uub.h(wtb.d6, null, xm8Var);
                            xm8Var.c(new qz(this, xm8Var, (byte) 7));
                            zm8Var = xm8Var;
                        }
                    } else {
                        View qqbVar = new qqb(context);
                        uub.h(wtb.d6, null, qqbVar);
                        zm8Var = qqbVar;
                    }
                } else {
                    zm8Var = new grb(context);
                }
            } else {
                zm8Var = new fia(context, (ep9) null);
            }
        } else {
            View hj5Var = new hj5(this.c, wtb.L6, 21, 15, false, null);
            uub.h(wtb.d6, null, hj5Var);
            zm8Var = hj5Var;
        }
        return x07.h(zm8Var, zm8Var, -1, -2);
    }

    @Override
    public final void y(pd9 pd9Var) {
        boolean z;
        int i;
        int i2;
        int i3;
        cn8 cn8Var = this.d;
        boolean z2 = cn8Var.e0;
        int i4 = pd9Var.f;
        View view = pd9Var.a;
        float f = 0.6f;
        CharSequence charSequence = "";
        float f2 = 1.0f;
        if (i4 == 4) {
            fn8 fn8Var = (fn8) view;
            fn8Var.setTag(1);
            pz pzVar = fn8Var.d;
            CharSequence charSequence2 = cn8Var.F;
            if (charSequence2 != null) {
                charSequence = charSequence2;
            }
            if (z2) {
                i3 = 2131743690;
            } else {
                i3 = 2131746162;
            }
            fn8Var.o(charSequence, qf6.M0(i3, null), false);
            fn8Var.setTag(null);
            fn8Var.setEnabled(!cn8Var.J);
            pzVar.setEnabled(!cn8Var.J);
            int i5 = wtb.G6;
            if (!cn8Var.J) {
                f = 1.0f;
            }
            uub.Y(pzVar, uub.K(f, i5), cn8Var.getResourceProvider());
            cn8Var.t0(pd9Var.b(), view);
        } else if (i4 == 5) {
            int b = pd9Var.b();
            fn8 fn8Var2 = (fn8) view;
            fn8Var2.setTag(1);
            pz pzVar2 = fn8Var2.d;
            int i6 = b - cn8Var.o0;
            if (cn8Var.J && i6 < cn8Var.y) {
                z = false;
            } else {
                z = true;
            }
            pzVar2.setEnabled(z);
            int i7 = wtb.G6;
            if (z) {
                f = 1.0f;
            }
            uub.Y(pzVar2, uub.K(f, i7), cn8Var.getResourceProvider());
            CharSequence charSequence3 = cn8Var.w[i6];
            if (z2) {
                i = 2131743692;
            } else {
                i = 2131747488;
            }
            fn8Var2.o(charSequence3, qf6.M0(i, null), true);
            fn8Var2.setTag(null);
            ImageView imageView = fn8Var2.f;
            if (imageView != null) {
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
            }
            ImageView imageView2 = fn8Var2.h;
            if (imageView2 != null) {
                if (!z) {
                    f2 = 0.45f;
                }
                imageView2.setAlpha(f2);
            }
            if (!cn8Var.g0 && cn8Var.h0 == b) {
                EditTextBoldCursor textView = fn8Var2.getTextView();
                textView.requestFocus();
                pl.G3(textView);
                cn8Var.g0 = false;
                cn8Var.h0 = -1;
            }
            cn8Var.t0(b, view);
        } else if (i4 == 7) {
            fn8 fn8Var3 = (fn8) view;
            fn8Var3.setTag(1);
            CharSequence charSequence4 = cn8Var.G;
            if (charSequence4 != null) {
                charSequence = charSequence4;
            }
            fn8Var3.o(charSequence, qf6.M0(2131754467, null), false);
            fn8Var3.setTag(null);
            cn8Var.t0(pd9Var.b(), view);
        }
    }

    @Override
    public final void z(pd9 pd9Var) {
        int i = pd9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((fn8) pd9Var.a).getTextView();
            if (textView.isFocused()) {
                cn8 cn8Var = this.d;
                if (cn8Var.d0) {
                    wkb wkbVar = cn8Var.R;
                    if (wkbVar != null) {
                        wkbVar.f();
                    }
                    cn8Var.m0(true);
                }
                cn8Var.c0 = null;
                textView.clearFocus();
                pl.v1(textView);
            }
        }
    }
}
