package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Switch;
public final class gk8 extends t99 {
    public final Context c;
    public final ik8 d;

    public gk8(ik8 ik8Var, Context context) {
        this.d = ik8Var;
        this.c = context;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int i;
        int b = xa9Var.b();
        ik8 ik8Var = this.d;
        if (b != ik8Var.j0 && b != ik8Var.v0 && b != ik8Var.w0) {
            if (ik8Var.J && b >= (i = ik8Var.o0) && b < ik8Var.E + i) {
                if (b - i < ik8Var.y) {
                    return false;
                }
            } else if (b != ik8Var.p0 && b != ik8Var.s0 && b != ik8Var.t0 && (ik8Var.O != 0 || b != ik8Var.u0)) {
                return false;
            }
            return true;
        }
        return !ik8Var.J;
    }

    @Override
    public final int b() {
        return this.d.y0;
    }

    @Override
    public final int d(int i) {
        ik8 ik8Var = this.d;
        if (i != ik8Var.i0 && i != ik8Var.n0 && i != ik8Var.r0) {
            if (i == ik8Var.m0) {
                return 1;
            }
            if (i != ik8Var.q0 && i != ik8Var.x0 && i != ik8Var.l0) {
                if (i == ik8Var.p0) {
                    return 3;
                }
                if (i == ik8Var.j0) {
                    return 4;
                }
                if (i == ik8Var.k0) {
                    return 7;
                }
                if (i != ik8Var.s0 && i != ik8Var.t0 && i != ik8Var.u0 && i != ik8Var.v0 && i != ik8Var.w0) {
                    return 5;
                }
                return 6;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        ik8 ik8Var = this.d;
        byte b = ik8Var.O;
        boolean z = ik8Var.e0;
        int i6 = xa9Var.f;
        View view = xa9Var.a;
        boolean z2 = true;
        if (i6 != 0) {
            boolean z3 = false;
            if (i6 != 6) {
                Context context = this.c;
                if (i6 != 2) {
                    if (i6 == 3) {
                        tnb tnbVar = (tnb) view;
                        tnbVar.g(-1, brb.q6);
                        Drawable drawable = context.getResources().getDrawable(2131232576);
                        Drawable drawable2 = context.getResources().getDrawable(2131232577);
                        int i7 = brb.N6;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        asb.x(tnbVar, drawable, i7, null, mode);
                        asb.x(tnbVar, drawable2, brb.k7, null, mode);
                        go2 go2Var = new go2(drawable, drawable2);
                        if (z) {
                            i5 = 2131743689;
                        } else {
                            i5 = 2131754464;
                        }
                        tnbVar.p(nd6.M0(i5, null), go2Var, false);
                        return;
                    }
                    return;
                }
                job jobVar = (job) view;
                jobVar.setFixedSize(0);
                asb.Z(jobVar, context, 2131231234, brb.b7);
                if (i == ik8Var.l0) {
                    jobVar.setText(nd6.M0(2131754465, null));
                    return;
                } else if (i == ik8Var.x0) {
                    jobVar.setFixedSize(12);
                    jobVar.setText(null);
                    return;
                } else {
                    int i8 = ik8Var.n - ik8Var.E;
                    if (i8 <= 0) {
                        if (z) {
                            i4 = 2131743729;
                        } else {
                            i4 = 2131754462;
                        }
                        jobVar.setText(nd6.M0(i4, null));
                        return;
                    } else if (z) {
                        jobVar.setText(nd6.H(',', "TodoNewTaskInfo", i8));
                        return;
                    } else {
                        jobVar.setText(nd6.a0("AddAnOptionInfo", null, 2131754463, nd6.G(i8, "Option", new Object[0])));
                        return;
                    }
                }
            }
            xnb xnbVar = (xnb) view;
            xnbVar.setEnabled(!ik8Var.J);
            Switch checkBox = xnbVar.getCheckBox();
            if (!ik8Var.J) {
                f = 1.0f;
            } else {
                f = 0.6f;
            }
            checkBox.setAlpha(f);
            if (i == ik8Var.v0) {
                xnbVar.f(nd6.M0(2131743714, null), ik8Var.I, true);
                xnbVar.e(null, true);
                return;
            } else if (i == ik8Var.w0) {
                xnbVar.f(nd6.M0(2131743713, null), ik8Var.K, false);
                xnbVar.e(null, true);
                return;
            } else if (i == ik8Var.s0) {
                String M0 = nd6.M0(2131746873, null);
                boolean z4 = ik8Var.H;
                if (ik8Var.t0 != -1 || ik8Var.u0 != -1) {
                    z3 = true;
                }
                xnbVar.f(M0, z4, z3);
                xnbVar.e(null, true);
                return;
            } else if (i == ik8Var.t0) {
                String M02 = nd6.M0(2131746861, null);
                boolean z5 = ik8Var.L;
                if (ik8Var.u0 != -1) {
                    z3 = true;
                }
                xnbVar.f(M02, z5, z3);
                xnbVar.e(null, true);
                return;
            } else if (i == ik8Var.u0) {
                xnbVar.f(nd6.M0(2131746859, null), ik8Var.M, false);
                if (b != 0) {
                    z2 = false;
                }
                xnbVar.e(null, z2);
                return;
            } else {
                return;
            }
        }
        fh5 fh5Var = (fh5) view;
        if (i == ik8Var.i0) {
            if (z) {
                if (ik8Var.A0 != null) {
                    i3 = 2131743695;
                } else {
                    i3 = 2131743675;
                }
            } else {
                i3 = 2131746860;
            }
            fh5Var.setText(nd6.M0(i3, null));
        } else if (i == ik8Var.n0) {
            if (b == 1) {
                fh5Var.setText(nd6.M0(2131746142, null));
                return;
            }
            if (z) {
                i2 = 2131743693;
            } else {
                i2 = 2131754207;
            }
            fh5Var.setText(nd6.M0(i2, null));
        } else if (i == ik8Var.r0) {
            fh5Var.setText(nd6.M0(2131745191, null));
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        fk8 fk8Var;
        ik8 ik8Var = this.d;
        boolean z = ik8Var.d0;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 6) {
                                if (i != 7) {
                                    fk8 fk8Var2 = new fk8(this, context, z ? 1 : 0, new b97(ik8Var, (byte) 22));
                                    asb.h(brb.d6, null, fk8Var2);
                                    fk8Var2.c(new qz(this, fk8Var2, (byte) 9));
                                    fk8Var2.setShowNextButton(true);
                                    EditTextBoldCursor textView = fk8Var2.getTextView();
                                    textView.setImeOptions(textView.getImeOptions() | 5);
                                    textView.setOnEditorActionListener(new ig(this, fk8Var2, (byte) 3));
                                    textView.setOnKeyListener(new w6(fk8Var2, (byte) 5));
                                    fk8Var = fk8Var2;
                                } else {
                                    ek8 ek8Var = new ek8(this, context, z ? 1 : 0);
                                    ek8Var.e();
                                    asb.h(brb.d6, null, ek8Var);
                                    ek8Var.c(new qz(this, ek8Var, (byte) 8));
                                    fk8Var = ek8Var;
                                }
                            } else {
                                View xnbVar = new xnb(context);
                                asb.h(brb.d6, null, xnbVar);
                                fk8Var = xnbVar;
                            }
                        } else {
                            dk8 dk8Var = new dk8(this, context, z ? 1 : 0);
                            dk8Var.e();
                            asb.h(brb.d6, null, dk8Var);
                            dk8Var.c(new qz(this, dk8Var, (byte) 7));
                            fk8Var = dk8Var;
                        }
                    } else {
                        View tnbVar = new tnb(context);
                        asb.h(brb.d6, null, tnbVar);
                        fk8Var = tnbVar;
                    }
                } else {
                    fk8Var = new job(context);
                }
            } else {
                fk8Var = new kfa(context, (mk9) null);
            }
        } else {
            View fh5Var = new fh5(this.c, brb.L6, 21, 15, false, null);
            asb.h(brb.d6, null, fh5Var);
            fk8Var = fh5Var;
        }
        return ow6.h(fk8Var, fk8Var, -1, -2);
    }

    @Override
    public final void y(xa9 xa9Var) {
        boolean z;
        int i;
        int i2;
        int i3;
        ik8 ik8Var = this.d;
        boolean z2 = ik8Var.e0;
        int i4 = xa9Var.f;
        View view = xa9Var.a;
        float f = 0.6f;
        CharSequence charSequence = "";
        float f2 = 1.0f;
        if (i4 == 4) {
            lk8 lk8Var = (lk8) view;
            lk8Var.setTag(1);
            pz pzVar = lk8Var.d;
            CharSequence charSequence2 = ik8Var.F;
            if (charSequence2 != null) {
                charSequence = charSequence2;
            }
            if (z2) {
                i3 = 2131743674;
            } else {
                i3 = 2131746143;
            }
            lk8Var.o(charSequence, nd6.M0(i3, null), false);
            lk8Var.setTag(null);
            lk8Var.setEnabled(!ik8Var.J);
            pzVar.setEnabled(!ik8Var.J);
            int i5 = brb.G6;
            if (!ik8Var.J) {
                f = 1.0f;
            }
            asb.Y(pzVar, asb.K(f, i5), ik8Var.getResourceProvider());
            ik8Var.t0(xa9Var.b(), view);
        } else if (i4 == 5) {
            int b = xa9Var.b();
            lk8 lk8Var2 = (lk8) view;
            lk8Var2.setTag(1);
            pz pzVar2 = lk8Var2.d;
            int i6 = b - ik8Var.o0;
            if (ik8Var.J && i6 < ik8Var.y) {
                z = false;
            } else {
                z = true;
            }
            pzVar2.setEnabled(z);
            int i7 = brb.G6;
            if (z) {
                f = 1.0f;
            }
            asb.Y(pzVar2, asb.K(f, i7), ik8Var.getResourceProvider());
            CharSequence charSequence3 = ik8Var.w[i6];
            if (z2) {
                i = 2131743676;
            } else {
                i = 2131747469;
            }
            lk8Var2.o(charSequence3, nd6.M0(i, null), true);
            lk8Var2.setTag(null);
            ImageView imageView = lk8Var2.f;
            if (imageView != null) {
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
            }
            ImageView imageView2 = lk8Var2.h;
            if (imageView2 != null) {
                if (!z) {
                    f2 = 0.45f;
                }
                imageView2.setAlpha(f2);
            }
            if (!ik8Var.g0 && ik8Var.h0 == b) {
                EditTextBoldCursor textView = lk8Var2.getTextView();
                textView.requestFocus();
                hm.E3(textView);
                ik8Var.g0 = false;
                ik8Var.h0 = -1;
            }
            ik8Var.t0(b, view);
        } else if (i4 == 7) {
            lk8 lk8Var3 = (lk8) view;
            lk8Var3.setTag(1);
            CharSequence charSequence4 = ik8Var.G;
            if (charSequence4 != null) {
                charSequence = charSequence4;
            }
            lk8Var3.o(charSequence, nd6.M0(2131754467, null), false);
            lk8Var3.setTag(null);
            ik8Var.t0(xa9Var.b(), view);
        }
    }

    @Override
    public final void z(xa9 xa9Var) {
        int i = xa9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((lk8) xa9Var.a).getTextView();
            if (textView.isFocused()) {
                ik8 ik8Var = this.d;
                if (ik8Var.d0) {
                    aib aibVar = ik8Var.R;
                    if (aibVar != null) {
                        aibVar.f();
                    }
                    ik8Var.m0(true);
                }
                ik8Var.c0 = null;
                textView.clearFocus();
                hm.t1(textView);
            }
        }
    }
}
