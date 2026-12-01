package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Switch;
public final class jm8 extends sb9 {
    public final Context c;
    public final lm8 d;

    public jm8(lm8 lm8Var, Context context) {
        this.d = lm8Var;
        this.c = context;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        int i;
        int b = yc9Var.b();
        lm8 lm8Var = this.d;
        if (b != lm8Var.j0 && b != lm8Var.v0 && b != lm8Var.w0) {
            if (lm8Var.J && b >= (i = lm8Var.o0) && b < lm8Var.E + i) {
                if (b - i < lm8Var.y) {
                    return false;
                }
            } else if (b != lm8Var.p0 && b != lm8Var.s0 && b != lm8Var.t0 && (lm8Var.O != 0 || b != lm8Var.u0)) {
                return false;
            }
            return true;
        }
        return !lm8Var.J;
    }

    @Override
    public final int b() {
        return this.d.y0;
    }

    @Override
    public final int d(int i) {
        lm8 lm8Var = this.d;
        if (i != lm8Var.i0 && i != lm8Var.n0 && i != lm8Var.r0) {
            if (i == lm8Var.m0) {
                return 1;
            }
            if (i != lm8Var.q0 && i != lm8Var.x0 && i != lm8Var.l0) {
                if (i == lm8Var.p0) {
                    return 3;
                }
                if (i == lm8Var.j0) {
                    return 4;
                }
                if (i == lm8Var.k0) {
                    return 7;
                }
                if (i != lm8Var.s0 && i != lm8Var.t0 && i != lm8Var.u0 && i != lm8Var.v0 && i != lm8Var.w0) {
                    return 5;
                }
                return 6;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        lm8 lm8Var = this.d;
        byte b = lm8Var.O;
        boolean z = lm8Var.e0;
        int i6 = yc9Var.f;
        View view = yc9Var.a;
        boolean z2 = true;
        if (i6 != 0) {
            boolean z3 = false;
            if (i6 != 6) {
                Context context = this.c;
                if (i6 != 2) {
                    if (i6 == 3) {
                        vpb vpbVar = (vpb) view;
                        vpbVar.g(-1, ctb.q6);
                        Drawable drawable = context.getResources().getDrawable(2131232578);
                        Drawable drawable2 = context.getResources().getDrawable(2131232579);
                        int i7 = ctb.N6;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        aub.x(vpbVar, drawable, i7, null, mode);
                        aub.x(vpbVar, drawable2, ctb.k7, null, mode);
                        co2 co2Var = new co2(drawable, drawable2);
                        if (z) {
                            i5 = 2131743713;
                        } else {
                            i5 = 2131754464;
                        }
                        vpbVar.p(ve6.M0(i5, null), co2Var, false);
                        return;
                    }
                    return;
                }
                lqb lqbVar = (lqb) view;
                lqbVar.setFixedSize(0);
                aub.Z(lqbVar, context, 2131231236, ctb.b7);
                if (i == lm8Var.l0) {
                    lqbVar.setText(ve6.M0(2131754465, null));
                    return;
                } else if (i == lm8Var.x0) {
                    lqbVar.setFixedSize(12);
                    lqbVar.setText(null);
                    return;
                } else {
                    int i8 = lm8Var.n - lm8Var.E;
                    if (i8 <= 0) {
                        if (z) {
                            i4 = 2131743753;
                        } else {
                            i4 = 2131754462;
                        }
                        lqbVar.setText(ve6.M0(i4, null));
                        return;
                    } else if (z) {
                        lqbVar.setText(ve6.H(',', "TodoNewTaskInfo", i8));
                        return;
                    } else {
                        lqbVar.setText(ve6.a0("AddAnOptionInfo", null, 2131754463, ve6.G(i8, "Option", new Object[0])));
                        return;
                    }
                }
            }
            zpb zpbVar = (zpb) view;
            zpbVar.setEnabled(!lm8Var.J);
            Switch checkBox = zpbVar.getCheckBox();
            if (!lm8Var.J) {
                f = 1.0f;
            } else {
                f = 0.6f;
            }
            checkBox.setAlpha(f);
            if (i == lm8Var.v0) {
                zpbVar.f(ve6.M0(2131743738, null), lm8Var.I, true);
                zpbVar.e(null, true);
                return;
            } else if (i == lm8Var.w0) {
                zpbVar.f(ve6.M0(2131743737, null), lm8Var.K, false);
                zpbVar.e(null, true);
                return;
            } else if (i == lm8Var.s0) {
                String M0 = ve6.M0(2131746897, null);
                boolean z4 = lm8Var.H;
                if (lm8Var.t0 != -1 || lm8Var.u0 != -1) {
                    z3 = true;
                }
                zpbVar.f(M0, z4, z3);
                zpbVar.e(null, true);
                return;
            } else if (i == lm8Var.t0) {
                String M02 = ve6.M0(2131746885, null);
                boolean z5 = lm8Var.L;
                if (lm8Var.u0 != -1) {
                    z3 = true;
                }
                zpbVar.f(M02, z5, z3);
                zpbVar.e(null, true);
                return;
            } else if (i == lm8Var.u0) {
                zpbVar.f(ve6.M0(2131746883, null), lm8Var.M, false);
                if (b != 0) {
                    z2 = false;
                }
                zpbVar.e(null, z2);
                return;
            } else {
                return;
            }
        }
        mi5 mi5Var = (mi5) view;
        if (i == lm8Var.i0) {
            if (z) {
                if (lm8Var.A0 != null) {
                    i3 = 2131743719;
                } else {
                    i3 = 2131743699;
                }
            } else {
                i3 = 2131746884;
            }
            mi5Var.setText(ve6.M0(i3, null));
        } else if (i == lm8Var.n0) {
            if (b == 1) {
                mi5Var.setText(ve6.M0(2131746166, null));
                return;
            }
            if (z) {
                i2 = 2131743717;
            } else {
                i2 = 2131754231;
            }
            mi5Var.setText(ve6.M0(i2, null));
        } else if (i == lm8Var.r0) {
            mi5Var.setText(ve6.M0(2131745215, null));
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        im8 im8Var;
        lm8 lm8Var = this.d;
        boolean z = lm8Var.d0;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 6) {
                                if (i != 7) {
                                    im8 im8Var2 = new im8(this, context, z ? 1 : 0, new xu7(lm8Var, (byte) 20));
                                    aub.h(ctb.d6, null, im8Var2);
                                    im8Var2.c(new cz(this, im8Var2, (byte) 9));
                                    im8Var2.setShowNextButton(true);
                                    EditTextBoldCursor textView = im8Var2.getTextView();
                                    textView.setImeOptions(textView.getImeOptions() | 5);
                                    textView.setOnEditorActionListener(new gf(this, im8Var2, (byte) 3));
                                    textView.setOnKeyListener(new w6(im8Var2, (byte) 5));
                                    im8Var = im8Var2;
                                } else {
                                    hm8 hm8Var = new hm8(this, context, z ? 1 : 0);
                                    hm8Var.e();
                                    aub.h(ctb.d6, null, hm8Var);
                                    hm8Var.c(new cz(this, hm8Var, (byte) 8));
                                    im8Var = hm8Var;
                                }
                            } else {
                                View zpbVar = new zpb(context);
                                aub.h(ctb.d6, null, zpbVar);
                                im8Var = zpbVar;
                            }
                        } else {
                            gm8 gm8Var = new gm8(this, context, z ? 1 : 0);
                            gm8Var.e();
                            aub.h(ctb.d6, null, gm8Var);
                            gm8Var.c(new cz(this, gm8Var, (byte) 7));
                            im8Var = gm8Var;
                        }
                    } else {
                        View vpbVar = new vpb(context);
                        aub.h(ctb.d6, null, vpbVar);
                        im8Var = vpbVar;
                    }
                } else {
                    im8Var = new lqb(context);
                }
            } else {
                im8Var = new oha(context, (mm9) null);
            }
        } else {
            View mi5Var = new mi5(this.c, ctb.L6, 21, 15, false, null);
            aub.h(ctb.d6, null, mi5Var);
            im8Var = mi5Var;
        }
        return sw6.h(im8Var, im8Var, -1, -2);
    }

    @Override
    public final void y(yc9 yc9Var) {
        boolean z;
        int i;
        int i2;
        int i3;
        lm8 lm8Var = this.d;
        boolean z2 = lm8Var.e0;
        int i4 = yc9Var.f;
        View view = yc9Var.a;
        float f = 0.6f;
        CharSequence charSequence = "";
        float f2 = 1.0f;
        if (i4 == 4) {
            om8 om8Var = (om8) view;
            om8Var.setTag(1);
            bz bzVar = om8Var.d;
            CharSequence charSequence2 = lm8Var.F;
            if (charSequence2 != null) {
                charSequence = charSequence2;
            }
            if (z2) {
                i3 = 2131743698;
            } else {
                i3 = 2131746167;
            }
            om8Var.o(charSequence, ve6.M0(i3, null), false);
            om8Var.setTag(null);
            om8Var.setEnabled(!lm8Var.J);
            bzVar.setEnabled(!lm8Var.J);
            int i5 = ctb.G6;
            if (!lm8Var.J) {
                f = 1.0f;
            }
            aub.Y(bzVar, aub.K(f, i5), lm8Var.getResourceProvider());
            lm8Var.s0(yc9Var.b(), view);
        } else if (i4 == 5) {
            int b = yc9Var.b();
            om8 om8Var2 = (om8) view;
            om8Var2.setTag(1);
            bz bzVar2 = om8Var2.d;
            int i6 = b - lm8Var.o0;
            if (lm8Var.J && i6 < lm8Var.y) {
                z = false;
            } else {
                z = true;
            }
            bzVar2.setEnabled(z);
            int i7 = ctb.G6;
            if (z) {
                f = 1.0f;
            }
            aub.Y(bzVar2, aub.K(f, i7), lm8Var.getResourceProvider());
            CharSequence charSequence3 = lm8Var.w[i6];
            if (z2) {
                i = 2131743700;
            } else {
                i = 2131747493;
            }
            om8Var2.o(charSequence3, ve6.M0(i, null), true);
            om8Var2.setTag(null);
            ImageView imageView = om8Var2.f;
            if (imageView != null) {
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
            }
            ImageView imageView2 = om8Var2.h;
            if (imageView2 != null) {
                if (!z) {
                    f2 = 0.45f;
                }
                imageView2.setAlpha(f2);
            }
            if (!lm8Var.g0 && lm8Var.h0 == b) {
                EditTextBoldCursor textView = om8Var2.getTextView();
                textView.requestFocus();
                gl.F3(textView);
                lm8Var.g0 = false;
                lm8Var.h0 = -1;
            }
            lm8Var.s0(b, view);
        } else if (i4 == 7) {
            om8 om8Var3 = (om8) view;
            om8Var3.setTag(1);
            CharSequence charSequence4 = lm8Var.G;
            if (charSequence4 != null) {
                charSequence = charSequence4;
            }
            om8Var3.o(charSequence, ve6.M0(2131754467, null), false);
            om8Var3.setTag(null);
            lm8Var.s0(yc9Var.b(), view);
        }
    }

    @Override
    public final void z(yc9 yc9Var) {
        int i = yc9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((om8) yc9Var.a).getTextView();
            if (textView.isFocused()) {
                lm8 lm8Var = this.d;
                if (lm8Var.d0) {
                    ckb ckbVar = lm8Var.R;
                    if (ckbVar != null) {
                        ckbVar.f();
                    }
                    lm8Var.l0(true);
                }
                lm8Var.c0 = null;
                textView.clearFocus();
                gl.u1(textView);
            }
        }
    }
}
