package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Switch;
public final class lp8 extends xe9 {
    public final Context c;
    public final np8 d;

    public lp8(np8 np8Var, Context context) {
        this.d = np8Var;
        this.c = context;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        int i;
        int b = zf9Var.b();
        np8 np8Var = this.d;
        if (b != np8Var.j0 && b != np8Var.v0 && b != np8Var.w0) {
            if (np8Var.J && b >= (i = np8Var.o0) && b < np8Var.E + i) {
                if (b - i < np8Var.y) {
                    return false;
                }
            } else if (b != np8Var.p0 && b != np8Var.s0 && b != np8Var.t0 && (np8Var.O != 0 || b != np8Var.u0)) {
                return false;
            }
            return true;
        }
        return !np8Var.J;
    }

    @Override
    public final int b() {
        return this.d.y0;
    }

    @Override
    public final int d(int i) {
        np8 np8Var = this.d;
        if (i != np8Var.i0 && i != np8Var.n0 && i != np8Var.r0) {
            if (i == np8Var.m0) {
                return 1;
            }
            if (i != np8Var.q0 && i != np8Var.x0 && i != np8Var.l0) {
                if (i == np8Var.p0) {
                    return 3;
                }
                if (i == np8Var.j0) {
                    return 4;
                }
                if (i == np8Var.k0) {
                    return 7;
                }
                if (i != np8Var.s0 && i != np8Var.t0 && i != np8Var.u0 && i != np8Var.v0 && i != np8Var.w0) {
                    return 5;
                }
                return 6;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        np8 np8Var = this.d;
        byte b = np8Var.O;
        boolean z = np8Var.e0;
        int i6 = zf9Var.f;
        View view = zf9Var.a;
        boolean z2 = true;
        if (i6 != 0) {
            boolean z3 = false;
            if (i6 != 6) {
                Context context = this.c;
                if (i6 != 2) {
                    if (i6 == 3) {
                        btb btbVar = (btb) view;
                        btbVar.g(-1, jwb.q6);
                        Drawable drawable = context.getResources().getDrawable(2131232585);
                        Drawable drawable2 = context.getResources().getDrawable(2131232586);
                        int i7 = jwb.N6;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        hxb.x(btbVar, drawable, i7, null, mode);
                        hxb.x(btbVar, drawable2, jwb.k7, null, mode);
                        zo2 zo2Var = new zo2(drawable, drawable2);
                        if (z) {
                            i5 = 2131743640;
                        } else {
                            i5 = 2131754464;
                        }
                        btbVar.p(jh6.M0(i5, null), zo2Var, false);
                        return;
                    }
                    return;
                }
                rtb rtbVar = (rtb) view;
                rtbVar.setFixedSize(0);
                hxb.Z(rtbVar, context, 2131231236, jwb.b7);
                if (i == np8Var.l0) {
                    rtbVar.setText(jh6.M0(2131754465, null));
                    return;
                } else if (i == np8Var.x0) {
                    rtbVar.setFixedSize(12);
                    rtbVar.setText(null);
                    return;
                } else {
                    int i8 = np8Var.n - np8Var.E;
                    if (i8 <= 0) {
                        if (z) {
                            i4 = 2131743680;
                        } else {
                            i4 = 2131754462;
                        }
                        rtbVar.setText(jh6.M0(i4, null));
                        return;
                    } else if (z) {
                        rtbVar.setText(jh6.H(',', "TodoNewTaskInfo", i8));
                        return;
                    } else {
                        rtbVar.setText(jh6.a0("AddAnOptionInfo", null, 2131754463, jh6.G(i8, "Option", new Object[0])));
                        return;
                    }
                }
            }
            ftb ftbVar = (ftb) view;
            ftbVar.setEnabled(!np8Var.J);
            Switch checkBox = ftbVar.getCheckBox();
            if (!np8Var.J) {
                f = 1.0f;
            } else {
                f = 0.6f;
            }
            checkBox.setAlpha(f);
            if (i == np8Var.v0) {
                ftbVar.f(jh6.M0(2131743665, null), np8Var.I, true);
                ftbVar.e(null, true);
                return;
            } else if (i == np8Var.w0) {
                ftbVar.f(jh6.M0(2131743664, null), np8Var.K, false);
                ftbVar.e(null, true);
                return;
            } else if (i == np8Var.s0) {
                String M0 = jh6.M0(2131746836, null);
                boolean z4 = np8Var.H;
                if (np8Var.t0 != -1 || np8Var.u0 != -1) {
                    z3 = true;
                }
                ftbVar.f(M0, z4, z3);
                ftbVar.e(null, true);
                return;
            } else if (i == np8Var.t0) {
                String M02 = jh6.M0(2131746824, null);
                boolean z5 = np8Var.L;
                if (np8Var.u0 != -1) {
                    z3 = true;
                }
                ftbVar.f(M02, z5, z3);
                ftbVar.e(null, true);
                return;
            } else if (i == np8Var.u0) {
                ftbVar.f(jh6.M0(2131746822, null), np8Var.M, false);
                if (b != 0) {
                    z2 = false;
                }
                ftbVar.e(null, z2);
                return;
            } else {
                return;
            }
        }
        yk5 yk5Var = (yk5) view;
        if (i == np8Var.i0) {
            if (z) {
                if (np8Var.A0 != null) {
                    i3 = 2131743646;
                } else {
                    i3 = 2131743626;
                }
            } else {
                i3 = 2131746823;
            }
            yk5Var.setText(jh6.M0(i3, null));
        } else if (i == np8Var.n0) {
            if (b == 1) {
                yk5Var.setText(jh6.M0(2131746105, null));
                return;
            }
            if (z) {
                i2 = 2131743644;
            } else {
                i2 = 2131754231;
            }
            yk5Var.setText(jh6.M0(i2, null));
        } else if (i == np8Var.r0) {
            yk5Var.setText(jh6.M0(2131745145, null));
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        kp8 kp8Var;
        np8 np8Var = this.d;
        boolean z = np8Var.d0;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 6) {
                                if (i != 7) {
                                    kp8 kp8Var2 = new kp8(this, context, z ? 1 : 0, new fb7(np8Var, (byte) 24));
                                    hxb.h(jwb.d6, null, kp8Var2);
                                    kp8Var2.c(new a00(this, kp8Var2, (byte) 9));
                                    kp8Var2.setShowNextButton(true);
                                    EditTextBoldCursor textView = kp8Var2.getTextView();
                                    textView.setImeOptions(textView.getImeOptions() | 5);
                                    textView.setOnEditorActionListener(new bg(this, kp8Var2, (byte) 3));
                                    textView.setOnKeyListener(new y6(kp8Var2, (byte) 5));
                                    kp8Var = kp8Var2;
                                } else {
                                    jp8 jp8Var = new jp8(this, context, z ? 1 : 0);
                                    jp8Var.e();
                                    hxb.h(jwb.d6, null, jp8Var);
                                    jp8Var.c(new a00(this, jp8Var, (byte) 8));
                                    kp8Var = jp8Var;
                                }
                            } else {
                                View ftbVar = new ftb(context);
                                hxb.h(jwb.d6, null, ftbVar);
                                kp8Var = ftbVar;
                            }
                        } else {
                            ip8 ip8Var = new ip8(this, context, z ? 1 : 0);
                            ip8Var.e();
                            hxb.h(jwb.d6, null, ip8Var);
                            ip8Var.c(new a00(this, ip8Var, (byte) 7));
                            kp8Var = ip8Var;
                        }
                    } else {
                        View btbVar = new btb(context);
                        hxb.h(jwb.d6, null, btbVar);
                        kp8Var = btbVar;
                    }
                } else {
                    kp8Var = new rtb(context);
                }
            } else {
                kp8Var = new mka(context, (gp9) null);
            }
        } else {
            View yk5Var = new yk5(this.c, jwb.L6, 21, 15, false, null);
            hxb.h(jwb.d6, null, yk5Var);
            kp8Var = yk5Var;
        }
        return xz6.h(kp8Var, kp8Var, -1, -2);
    }

    @Override
    public final void y(zf9 zf9Var) {
        boolean z;
        int i;
        int i2;
        int i3;
        np8 np8Var = this.d;
        boolean z2 = np8Var.e0;
        int i4 = zf9Var.f;
        View view = zf9Var.a;
        float f = 0.6f;
        CharSequence charSequence = "";
        float f2 = 1.0f;
        if (i4 == 4) {
            qp8 qp8Var = (qp8) view;
            qp8Var.setTag(1);
            zz zzVar = qp8Var.d;
            CharSequence charSequence2 = np8Var.F;
            if (charSequence2 != null) {
                charSequence = charSequence2;
            }
            if (z2) {
                i3 = 2131743625;
            } else {
                i3 = 2131746106;
            }
            qp8Var.o(charSequence, jh6.M0(i3, null), false);
            qp8Var.setTag(null);
            qp8Var.setEnabled(!np8Var.J);
            zzVar.setEnabled(!np8Var.J);
            int i5 = jwb.G6;
            if (!np8Var.J) {
                f = 1.0f;
            }
            hxb.Y(zzVar, hxb.K(f, i5), np8Var.getResourceProvider());
            np8Var.u0(zf9Var.b(), view);
        } else if (i4 == 5) {
            int b = zf9Var.b();
            qp8 qp8Var2 = (qp8) view;
            qp8Var2.setTag(1);
            zz zzVar2 = qp8Var2.d;
            int i6 = b - np8Var.o0;
            if (np8Var.J && i6 < np8Var.y) {
                z = false;
            } else {
                z = true;
            }
            zzVar2.setEnabled(z);
            int i7 = jwb.G6;
            if (z) {
                f = 1.0f;
            }
            hxb.Y(zzVar2, hxb.K(f, i7), np8Var.getResourceProvider());
            CharSequence charSequence3 = np8Var.w[i6];
            if (z2) {
                i = 2131743627;
            } else {
                i = 2131747432;
            }
            qp8Var2.o(charSequence3, jh6.M0(i, null), true);
            qp8Var2.setTag(null);
            ImageView imageView = qp8Var2.f;
            if (imageView != null) {
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
            }
            ImageView imageView2 = qp8Var2.h;
            if (imageView2 != null) {
                if (!z) {
                    f2 = 0.45f;
                }
                imageView2.setAlpha(f2);
            }
            if (!np8Var.g0 && np8Var.h0 == b) {
                EditTextBoldCursor textView = qp8Var2.getTextView();
                textView.requestFocus();
                am.H3(textView);
                np8Var.g0 = false;
                np8Var.h0 = -1;
            }
            np8Var.u0(b, view);
        } else if (i4 == 7) {
            qp8 qp8Var3 = (qp8) view;
            qp8Var3.setTag(1);
            CharSequence charSequence4 = np8Var.G;
            if (charSequence4 != null) {
                charSequence = charSequence4;
            }
            qp8Var3.o(charSequence, jh6.M0(2131754467, null), false);
            qp8Var3.setTag(null);
            np8Var.u0(zf9Var.b(), view);
        }
    }

    @Override
    public final void z(zf9 zf9Var) {
        int i = zf9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((qp8) zf9Var.a).getTextView();
            if (textView.isFocused()) {
                np8 np8Var = this.d;
                if (np8Var.d0) {
                    jnb jnbVar = np8Var.R;
                    if (jnbVar != null) {
                        jnbVar.f();
                    }
                    np8Var.n0(true);
                }
                np8Var.c0 = null;
                textView.clearFocus();
                am.w1(textView);
            }
        }
    }
}
