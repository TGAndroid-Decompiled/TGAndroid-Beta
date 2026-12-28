package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Switch;
public final class gq8 extends jf9 {
    public final Context c;
    public final iq8 d;

    public gq8(iq8 iq8Var, Context context) {
        this.d = iq8Var;
        this.c = context;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        int i;
        int b = kg9Var.b();
        iq8 iq8Var = this.d;
        if (b != iq8Var.m0 && b != iq8Var.y0 && b != iq8Var.z0) {
            if (iq8Var.M && b >= (i = iq8Var.r0) && b < iq8Var.H + i) {
                if (b - i < iq8Var.y) {
                    return false;
                }
            } else if (b != iq8Var.s0 && b != iq8Var.v0 && b != iq8Var.w0 && (iq8Var.R != 0 || b != iq8Var.x0)) {
                return false;
            }
            return true;
        }
        return !iq8Var.M;
    }

    @Override
    public final int b() {
        return this.d.B0;
    }

    @Override
    public final int d(int i) {
        iq8 iq8Var = this.d;
        if (i != iq8Var.l0 && i != iq8Var.q0 && i != iq8Var.u0) {
            if (i == iq8Var.p0) {
                return 1;
            }
            if (i != iq8Var.t0 && i != iq8Var.A0 && i != iq8Var.o0) {
                if (i == iq8Var.s0) {
                    return 3;
                }
                if (i == iq8Var.m0) {
                    return 4;
                }
                if (i == iq8Var.n0) {
                    return 7;
                }
                if (i != iq8Var.v0 && i != iq8Var.w0 && i != iq8Var.x0 && i != iq8Var.y0 && i != iq8Var.z0) {
                    return 5;
                }
                return 6;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        iq8 iq8Var = this.d;
        byte b = iq8Var.R;
        boolean z = iq8Var.h0;
        int i6 = kg9Var.f;
        View view = kg9Var.a;
        boolean z2 = true;
        if (i6 != 0) {
            boolean z3 = false;
            if (i6 != 6) {
                Context context = this.c;
                if (i6 != 2) {
                    if (i6 == 3) {
                        tfe tfeVar = (tfe) view;
                        tfeVar.g(-1, aje.k6);
                        Drawable drawable = context.getResources().getDrawable(2131232590);
                        Drawable drawable2 = context.getResources().getDrawable(2131232591);
                        int i7 = aje.H6;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        cke.x(tfeVar, drawable, i7, null, mode);
                        cke.x(tfeVar, drawable2, aje.e7, null, mode);
                        vo2 vo2Var = new vo2(drawable, drawable2);
                        if (z) {
                            i5 = 2131743515;
                        } else {
                            i5 = 2131754464;
                        }
                        tfeVar.p(ki6.M0(i5, null), vo2Var, false);
                        return;
                    }
                    return;
                }
                jge jgeVar = (jge) view;
                jgeVar.setFixedSize(0);
                cke.Z(jgeVar, context, 2131231239, aje.V6);
                if (i == iq8Var.o0) {
                    jgeVar.setText(ki6.M0(2131754465, null));
                    return;
                } else if (i == iq8Var.A0) {
                    jgeVar.setFixedSize(12);
                    jgeVar.setText(null);
                    return;
                } else {
                    int i8 = iq8Var.n - iq8Var.H;
                    if (i8 <= 0) {
                        if (z) {
                            i4 = 2131743555;
                        } else {
                            i4 = 2131754462;
                        }
                        jgeVar.setText(ki6.M0(i4, null));
                        return;
                    } else if (z) {
                        jgeVar.setText(ki6.H(',', "TodoNewTaskInfo", i8));
                        return;
                    } else {
                        jgeVar.setText(ki6.a0("AddAnOptionInfo", null, 2131754463, ki6.G(i8, "Option", new Object[0])));
                        return;
                    }
                }
            }
            xfe xfeVar = (xfe) view;
            xfeVar.setEnabled(!iq8Var.M);
            Switch checkBox = xfeVar.getCheckBox();
            if (!iq8Var.M) {
                f = 1.0f;
            } else {
                f = 0.6f;
            }
            checkBox.setAlpha(f);
            if (i == iq8Var.y0) {
                xfeVar.f(ki6.M0(2131743540, null), iq8Var.L, true);
                xfeVar.e(null, true);
                return;
            } else if (i == iq8Var.z0) {
                xfeVar.f(ki6.M0(2131743539, null), iq8Var.N, false);
                xfeVar.e(null, true);
                return;
            } else if (i == iq8Var.v0) {
                String M0 = ki6.M0(2131746742, null);
                boolean z4 = iq8Var.K;
                if (iq8Var.w0 != -1 || iq8Var.x0 != -1) {
                    z3 = true;
                }
                xfeVar.f(M0, z4, z3);
                xfeVar.e(null, true);
                return;
            } else if (i == iq8Var.w0) {
                String M02 = ki6.M0(2131746730, null);
                boolean z5 = iq8Var.O;
                if (iq8Var.x0 != -1) {
                    z3 = true;
                }
                xfeVar.f(M02, z5, z3);
                xfeVar.e(null, true);
                return;
            } else if (i == iq8Var.x0) {
                xfeVar.f(ki6.M0(2131746728, null), iq8Var.P, false);
                if (b != 0) {
                    z2 = false;
                }
                xfeVar.e(null, z2);
                return;
            } else {
                return;
            }
        }
        zl5 zl5Var = (zl5) view;
        if (i == iq8Var.l0) {
            if (z) {
                if (iq8Var.D0 != null) {
                    i3 = 2131743521;
                } else {
                    i3 = 2131743501;
                }
            } else {
                i3 = 2131746729;
            }
            zl5Var.setText(ki6.M0(i3, null));
        } else if (i == iq8Var.q0) {
            if (b == 1) {
                zl5Var.setText(ki6.M0(2131746011, null));
                return;
            }
            if (z) {
                i2 = 2131743519;
            } else {
                i2 = 2131754199;
            }
            zl5Var.setText(ki6.M0(i2, null));
        } else if (i == iq8Var.u0) {
            zl5Var.setText(ki6.M0(2131745051, null));
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        fq8 fq8Var;
        iq8 iq8Var = this.d;
        boolean z = iq8Var.g0;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 6) {
                                if (i != 7) {
                                    fq8 fq8Var2 = new fq8(this, context, z ? 1 : 0, new hq6(iq8Var, (byte) 27));
                                    cke.h(aje.X5, null, fq8Var2);
                                    fq8Var2.d(new q00(this, fq8Var2, (byte) 9));
                                    fq8Var2.setShowNextButton(true);
                                    EditTextBoldCursor textView = fq8Var2.getTextView();
                                    textView.setImeOptions(textView.getImeOptions() | 5);
                                    textView.setOnEditorActionListener(new zg(this, fq8Var2, (byte) 3));
                                    textView.setOnKeyListener(new x6(fq8Var2, (byte) 5));
                                    fq8Var = fq8Var2;
                                } else {
                                    eq8 eq8Var = new eq8(this, context, z ? 1 : 0);
                                    eq8Var.e();
                                    cke.h(aje.X5, null, eq8Var);
                                    eq8Var.d(new q00(this, eq8Var, (byte) 8));
                                    fq8Var = eq8Var;
                                }
                            } else {
                                View xfeVar = new xfe(context);
                                cke.h(aje.X5, null, xfeVar);
                                fq8Var = xfeVar;
                            }
                        } else {
                            dq8 dq8Var = new dq8(this, context, z ? 1 : 0);
                            dq8Var.e();
                            cke.h(aje.X5, null, dq8Var);
                            dq8Var.d(new q00(this, dq8Var, (byte) 7));
                            fq8Var = dq8Var;
                        }
                    } else {
                        View tfeVar = new tfe(context);
                        cke.h(aje.X5, null, tfeVar);
                        fq8Var = tfeVar;
                    }
                } else {
                    fq8Var = new jge(context);
                }
            } else {
                fq8Var = new yka(context, (g59) null);
            }
        } else {
            View zl5Var = new zl5(this.c, aje.F6, 21, 15, false, null);
            cke.h(aje.X5, null, zl5Var);
            fq8Var = zl5Var;
        }
        return ss6.i(fq8Var, fq8Var, -1, -2);
    }

    @Override
    public final void y(kg9 kg9Var) {
        boolean z;
        int i;
        int i2;
        int i3;
        iq8 iq8Var = this.d;
        boolean z2 = iq8Var.h0;
        int i4 = kg9Var.f;
        View view = kg9Var.a;
        float f = 0.6f;
        CharSequence charSequence = "";
        float f2 = 1.0f;
        if (i4 == 4) {
            lq8 lq8Var = (lq8) view;
            lq8Var.setTag(1);
            p00 p00Var = lq8Var.d;
            CharSequence charSequence2 = iq8Var.I;
            if (charSequence2 != null) {
                charSequence = charSequence2;
            }
            if (z2) {
                i3 = 2131743500;
            } else {
                i3 = 2131746012;
            }
            lq8Var.o(charSequence, ki6.M0(i3, null), false);
            lq8Var.setTag(null);
            lq8Var.setEnabled(!iq8Var.M);
            p00Var.setEnabled(!iq8Var.M);
            int i5 = aje.A6;
            if (!iq8Var.M) {
                f = 1.0f;
            }
            cke.Y(p00Var, cke.K(f, i5), iq8Var.getResourceProvider());
            iq8Var.B0(kg9Var.b(), view);
        } else if (i4 == 5) {
            int b = kg9Var.b();
            lq8 lq8Var2 = (lq8) view;
            lq8Var2.setTag(1);
            p00 p00Var2 = lq8Var2.d;
            int i6 = b - iq8Var.r0;
            if (iq8Var.M && i6 < iq8Var.y) {
                z = false;
            } else {
                z = true;
            }
            p00Var2.setEnabled(z);
            int i7 = aje.A6;
            if (z) {
                f = 1.0f;
            }
            cke.Y(p00Var2, cke.K(f, i7), iq8Var.getResourceProvider());
            CharSequence charSequence3 = iq8Var.w[i6];
            if (z2) {
                i = 2131743502;
            } else {
                i = 2131747339;
            }
            lq8Var2.o(charSequence3, ki6.M0(i, null), true);
            lq8Var2.setTag(null);
            ImageView imageView = lq8Var2.f;
            if (imageView != null) {
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
            }
            ImageView imageView2 = lq8Var2.h;
            if (imageView2 != null) {
                if (!z) {
                    f2 = 0.45f;
                }
                imageView2.setAlpha(f2);
            }
            if (!iq8Var.j0 && iq8Var.k0 == b) {
                EditTextBoldCursor textView = lq8Var2.getTextView();
                textView.requestFocus();
                nm.J3(textView);
                iq8Var.j0 = false;
                iq8Var.k0 = -1;
            }
            iq8Var.B0(b, view);
        } else if (i4 == 7) {
            lq8 lq8Var3 = (lq8) view;
            lq8Var3.setTag(1);
            CharSequence charSequence4 = iq8Var.J;
            if (charSequence4 != null) {
                charSequence = charSequence4;
            }
            lq8Var3.o(charSequence, ki6.M0(2131754467, null), false);
            lq8Var3.setTag(null);
            iq8Var.B0(kg9Var.b(), view);
        }
    }

    @Override
    public final void z(kg9 kg9Var) {
        int i = kg9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((lq8) kg9Var.a).getTextView();
            if (textView.isFocused()) {
                iq8 iq8Var = this.d;
                if (iq8Var.g0) {
                    enb enbVar = iq8Var.U;
                    if (enbVar != null) {
                        enbVar.f();
                    }
                    iq8Var.u0(true);
                }
                iq8Var.f0 = null;
                textView.clearFocus();
                nm.x1(textView);
            }
        }
    }
}
