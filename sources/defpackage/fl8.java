package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Switch;
public final class fl8 extends qa9 {
    public final Context c;
    public final hl8 d;

    public fl8(hl8 hl8Var, Context context) {
        this.d = hl8Var;
        this.c = context;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int i;
        int b = ub9Var.b();
        hl8 hl8Var = this.d;
        if (b != hl8Var.j0 && b != hl8Var.v0 && b != hl8Var.w0) {
            if (hl8Var.J && b >= (i = hl8Var.o0) && b < hl8Var.E + i) {
                if (b - i < hl8Var.y) {
                    return false;
                }
            } else if (b != hl8Var.p0 && b != hl8Var.s0 && b != hl8Var.t0 && (hl8Var.O != 0 || b != hl8Var.u0)) {
                return false;
            }
            return true;
        }
        return !hl8Var.J;
    }

    @Override
    public final int b() {
        return this.d.y0;
    }

    @Override
    public final int d(int i) {
        hl8 hl8Var = this.d;
        if (i != hl8Var.i0 && i != hl8Var.n0 && i != hl8Var.r0) {
            if (i == hl8Var.m0) {
                return 1;
            }
            if (i != hl8Var.q0 && i != hl8Var.x0 && i != hl8Var.l0) {
                if (i == hl8Var.p0) {
                    return 3;
                }
                if (i == hl8Var.j0) {
                    return 4;
                }
                if (i == hl8Var.k0) {
                    return 7;
                }
                if (i != hl8Var.s0 && i != hl8Var.t0 && i != hl8Var.u0 && i != hl8Var.v0 && i != hl8Var.w0) {
                    return 5;
                }
                return 6;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        hl8 hl8Var = this.d;
        byte b = hl8Var.O;
        boolean z = hl8Var.e0;
        int i6 = ub9Var.f;
        View view = ub9Var.a;
        boolean z2 = true;
        if (i6 != 0) {
            boolean z3 = false;
            if (i6 != 6) {
                Context context = this.c;
                if (i6 != 2) {
                    if (i6 == 3) {
                        pob pobVar = (pob) view;
                        pobVar.g(-1, xrb.q6);
                        Drawable drawable = context.getResources().getDrawable(2131232578);
                        Drawable drawable2 = context.getResources().getDrawable(2131232579);
                        int i7 = xrb.N6;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        vsb.x(pobVar, drawable, i7, null, mode);
                        vsb.x(pobVar, drawable2, xrb.k7, null, mode);
                        jn2 jn2Var = new jn2(drawable, drawable2);
                        if (z) {
                            i5 = 2131743713;
                        } else {
                            i5 = 2131754464;
                        }
                        pobVar.p(xd6.M0(i5, null), jn2Var, false);
                        return;
                    }
                    return;
                }
                fpb fpbVar = (fpb) view;
                fpbVar.setFixedSize(0);
                vsb.Z(fpbVar, context, 2131231236, xrb.b7);
                if (i == hl8Var.l0) {
                    fpbVar.setText(xd6.M0(2131754465, null));
                    return;
                } else if (i == hl8Var.x0) {
                    fpbVar.setFixedSize(12);
                    fpbVar.setText(null);
                    return;
                } else {
                    int i8 = hl8Var.n - hl8Var.E;
                    if (i8 <= 0) {
                        if (z) {
                            i4 = 2131743753;
                        } else {
                            i4 = 2131754462;
                        }
                        fpbVar.setText(xd6.M0(i4, null));
                        return;
                    } else if (z) {
                        fpbVar.setText(xd6.H(',', "TodoNewTaskInfo", i8));
                        return;
                    } else {
                        fpbVar.setText(xd6.a0("AddAnOptionInfo", null, 2131754463, xd6.G(i8, "Option", new Object[0])));
                        return;
                    }
                }
            }
            tob tobVar = (tob) view;
            tobVar.setEnabled(!hl8Var.J);
            Switch checkBox = tobVar.getCheckBox();
            if (!hl8Var.J) {
                f = 1.0f;
            } else {
                f = 0.6f;
            }
            checkBox.setAlpha(f);
            if (i == hl8Var.v0) {
                tobVar.f(xd6.M0(2131743738, null), hl8Var.I, true);
                tobVar.e(null, true);
                return;
            } else if (i == hl8Var.w0) {
                tobVar.f(xd6.M0(2131743737, null), hl8Var.K, false);
                tobVar.e(null, true);
                return;
            } else if (i == hl8Var.s0) {
                String M0 = xd6.M0(2131746897, null);
                boolean z4 = hl8Var.H;
                if (hl8Var.t0 != -1 || hl8Var.u0 != -1) {
                    z3 = true;
                }
                tobVar.f(M0, z4, z3);
                tobVar.e(null, true);
                return;
            } else if (i == hl8Var.t0) {
                String M02 = xd6.M0(2131746885, null);
                boolean z5 = hl8Var.L;
                if (hl8Var.u0 != -1) {
                    z3 = true;
                }
                tobVar.f(M02, z5, z3);
                tobVar.e(null, true);
                return;
            } else if (i == hl8Var.u0) {
                tobVar.f(xd6.M0(2131746883, null), hl8Var.M, false);
                if (b != 0) {
                    z2 = false;
                }
                tobVar.e(null, z2);
                return;
            } else {
                return;
            }
        }
        oh5 oh5Var = (oh5) view;
        if (i == hl8Var.i0) {
            if (z) {
                if (hl8Var.A0 != null) {
                    i3 = 2131743719;
                } else {
                    i3 = 2131743699;
                }
            } else {
                i3 = 2131746884;
            }
            oh5Var.setText(xd6.M0(i3, null));
        } else if (i == hl8Var.n0) {
            if (b == 1) {
                oh5Var.setText(xd6.M0(2131746166, null));
                return;
            }
            if (z) {
                i2 = 2131743717;
            } else {
                i2 = 2131754231;
            }
            oh5Var.setText(xd6.M0(i2, null));
        } else if (i == hl8Var.r0) {
            oh5Var.setText(xd6.M0(2131745215, null));
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        el8 el8Var;
        hl8 hl8Var = this.d;
        boolean z = hl8Var.d0;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 6) {
                                if (i != 7) {
                                    el8 el8Var2 = new el8(this, context, z ? 1 : 0, new tt7(hl8Var, (byte) 20));
                                    vsb.h(xrb.d6, null, el8Var2);
                                    el8Var2.c(new qy(this, el8Var2, (byte) 9));
                                    el8Var2.setShowNextButton(true);
                                    EditTextBoldCursor textView = el8Var2.getTextView();
                                    textView.setImeOptions(textView.getImeOptions() | 5);
                                    textView.setOnEditorActionListener(new hf(this, el8Var2, (byte) 3));
                                    textView.setOnKeyListener(new w6(el8Var2, (byte) 5));
                                    el8Var = el8Var2;
                                } else {
                                    dl8 dl8Var = new dl8(this, context, z ? 1 : 0);
                                    dl8Var.e();
                                    vsb.h(xrb.d6, null, dl8Var);
                                    dl8Var.c(new qy(this, dl8Var, (byte) 8));
                                    el8Var = dl8Var;
                                }
                            } else {
                                View tobVar = new tob(context);
                                vsb.h(xrb.d6, null, tobVar);
                                el8Var = tobVar;
                            }
                        } else {
                            cl8 cl8Var = new cl8(this, context, z ? 1 : 0);
                            cl8Var.e();
                            vsb.h(xrb.d6, null, cl8Var);
                            cl8Var.c(new qy(this, cl8Var, (byte) 7));
                            el8Var = cl8Var;
                        }
                    } else {
                        View pobVar = new pob(context);
                        vsb.h(xrb.d6, null, pobVar);
                        el8Var = pobVar;
                    }
                } else {
                    el8Var = new fpb(context);
                }
            } else {
                el8Var = new kga(context, (jl9) null);
            }
        } else {
            View oh5Var = new oh5(this.c, xrb.L6, 21, 15, false, null);
            vsb.h(xrb.d6, null, oh5Var);
            el8Var = oh5Var;
        }
        return uv6.h(el8Var, el8Var, -1, -2);
    }

    @Override
    public final void y(ub9 ub9Var) {
        boolean z;
        int i;
        int i2;
        int i3;
        hl8 hl8Var = this.d;
        boolean z2 = hl8Var.e0;
        int i4 = ub9Var.f;
        View view = ub9Var.a;
        float f = 0.6f;
        CharSequence charSequence = "";
        float f2 = 1.0f;
        if (i4 == 4) {
            kl8 kl8Var = (kl8) view;
            kl8Var.setTag(1);
            py pyVar = kl8Var.d;
            CharSequence charSequence2 = hl8Var.F;
            if (charSequence2 != null) {
                charSequence = charSequence2;
            }
            if (z2) {
                i3 = 2131743698;
            } else {
                i3 = 2131746167;
            }
            kl8Var.o(charSequence, xd6.M0(i3, null), false);
            kl8Var.setTag(null);
            kl8Var.setEnabled(!hl8Var.J);
            pyVar.setEnabled(!hl8Var.J);
            int i5 = xrb.G6;
            if (!hl8Var.J) {
                f = 1.0f;
            }
            vsb.Y(pyVar, vsb.K(f, i5), hl8Var.getResourceProvider());
            hl8Var.s0(ub9Var.b(), view);
        } else if (i4 == 5) {
            int b = ub9Var.b();
            kl8 kl8Var2 = (kl8) view;
            kl8Var2.setTag(1);
            py pyVar2 = kl8Var2.d;
            int i6 = b - hl8Var.o0;
            if (hl8Var.J && i6 < hl8Var.y) {
                z = false;
            } else {
                z = true;
            }
            pyVar2.setEnabled(z);
            int i7 = xrb.G6;
            if (z) {
                f = 1.0f;
            }
            vsb.Y(pyVar2, vsb.K(f, i7), hl8Var.getResourceProvider());
            CharSequence charSequence3 = hl8Var.w[i6];
            if (z2) {
                i = 2131743700;
            } else {
                i = 2131747493;
            }
            kl8Var2.o(charSequence3, xd6.M0(i, null), true);
            kl8Var2.setTag(null);
            ImageView imageView = kl8Var2.f;
            if (imageView != null) {
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
            }
            ImageView imageView2 = kl8Var2.h;
            if (imageView2 != null) {
                if (!z) {
                    f2 = 0.45f;
                }
                imageView2.setAlpha(f2);
            }
            if (!hl8Var.g0 && hl8Var.h0 == b) {
                EditTextBoldCursor textView = kl8Var2.getTextView();
                textView.requestFocus();
                hl.F3(textView);
                hl8Var.g0 = false;
                hl8Var.h0 = -1;
            }
            hl8Var.s0(b, view);
        } else if (i4 == 7) {
            kl8 kl8Var3 = (kl8) view;
            kl8Var3.setTag(1);
            CharSequence charSequence4 = hl8Var.G;
            if (charSequence4 != null) {
                charSequence = charSequence4;
            }
            kl8Var3.o(charSequence, xd6.M0(2131754467, null), false);
            kl8Var3.setTag(null);
            hl8Var.s0(ub9Var.b(), view);
        }
    }

    @Override
    public final void z(ub9 ub9Var) {
        int i = ub9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((kl8) ub9Var.a).getTextView();
            if (textView.isFocused()) {
                hl8 hl8Var = this.d;
                if (hl8Var.d0) {
                    xib xibVar = hl8Var.R;
                    if (xibVar != null) {
                        xibVar.f();
                    }
                    hl8Var.l0(true);
                }
                hl8Var.c0 = null;
                textView.clearFocus();
                hl.u1(textView);
            }
        }
    }
}
