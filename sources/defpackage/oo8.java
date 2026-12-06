package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Switch;
public final class oo8 extends be9 {
    public final Context c;
    public final qo8 d;

    public oo8(qo8 qo8Var, Context context) {
        this.d = qo8Var;
        this.c = context;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int i;
        int b = ef9Var.b();
        qo8 qo8Var = this.d;
        if (b != qo8Var.j0 && b != qo8Var.v0 && b != qo8Var.w0) {
            if (qo8Var.J && b >= (i = qo8Var.o0) && b < qo8Var.E + i) {
                if (b - i < qo8Var.y) {
                    return false;
                }
            } else if (b != qo8Var.p0 && b != qo8Var.s0 && b != qo8Var.t0 && (qo8Var.O != 0 || b != qo8Var.u0)) {
                return false;
            }
            return true;
        }
        return !qo8Var.J;
    }

    @Override
    public final int b() {
        return this.d.y0;
    }

    @Override
    public final int d(int i) {
        qo8 qo8Var = this.d;
        if (i != qo8Var.i0 && i != qo8Var.n0 && i != qo8Var.r0) {
            if (i == qo8Var.m0) {
                return 1;
            }
            if (i != qo8Var.q0 && i != qo8Var.x0 && i != qo8Var.l0) {
                if (i == qo8Var.p0) {
                    return 3;
                }
                if (i == qo8Var.j0) {
                    return 4;
                }
                if (i == qo8Var.k0) {
                    return 7;
                }
                if (i != qo8Var.s0 && i != qo8Var.t0 && i != qo8Var.u0 && i != qo8Var.v0 && i != qo8Var.w0) {
                    return 5;
                }
                return 6;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        qo8 qo8Var = this.d;
        byte b = qo8Var.O;
        boolean z = qo8Var.e0;
        int i6 = ef9Var.f;
        View view = ef9Var.a;
        boolean z2 = true;
        if (i6 != 0) {
            boolean z3 = false;
            if (i6 != 6) {
                Context context = this.c;
                if (i6 != 2) {
                    if (i6 == 3) {
                        ksb ksbVar = (ksb) view;
                        ksbVar.g(-1, svb.q6);
                        Drawable drawable = context.getResources().getDrawable(2131232583);
                        Drawable drawable2 = context.getResources().getDrawable(2131232584);
                        int i7 = svb.N6;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        qwb.x(ksbVar, drawable, i7, null, mode);
                        qwb.x(ksbVar, drawable2, svb.k7, null, mode);
                        uo2 uo2Var = new uo2(drawable, drawable2);
                        if (z) {
                            i5 = 2131743663;
                        } else {
                            i5 = 2131754464;
                        }
                        ksbVar.p(fg6.M0(i5, null), uo2Var, false);
                        return;
                    }
                    return;
                }
                atb atbVar = (atb) view;
                atbVar.setFixedSize(0);
                qwb.Z(atbVar, context, 2131231236, svb.b7);
                if (i == qo8Var.l0) {
                    atbVar.setText(fg6.M0(2131754465, null));
                    return;
                } else if (i == qo8Var.x0) {
                    atbVar.setFixedSize(12);
                    atbVar.setText(null);
                    return;
                } else {
                    int i8 = qo8Var.n - qo8Var.E;
                    if (i8 <= 0) {
                        if (z) {
                            i4 = 2131743703;
                        } else {
                            i4 = 2131754462;
                        }
                        atbVar.setText(fg6.M0(i4, null));
                        return;
                    } else if (z) {
                        atbVar.setText(fg6.H(',', "TodoNewTaskInfo", i8));
                        return;
                    } else {
                        atbVar.setText(fg6.a0("AddAnOptionInfo", null, 2131754463, fg6.G(i8, "Option", new Object[0])));
                        return;
                    }
                }
            }
            osb osbVar = (osb) view;
            osbVar.setEnabled(!qo8Var.J);
            Switch checkBox = osbVar.getCheckBox();
            if (!qo8Var.J) {
                f = 1.0f;
            } else {
                f = 0.6f;
            }
            checkBox.setAlpha(f);
            if (i == qo8Var.v0) {
                osbVar.f(fg6.M0(2131743688, null), qo8Var.I, true);
                osbVar.e(null, true);
                return;
            } else if (i == qo8Var.w0) {
                osbVar.f(fg6.M0(2131743687, null), qo8Var.K, false);
                osbVar.e(null, true);
                return;
            } else if (i == qo8Var.s0) {
                String M0 = fg6.M0(2131746853, null);
                boolean z4 = qo8Var.H;
                if (qo8Var.t0 != -1 || qo8Var.u0 != -1) {
                    z3 = true;
                }
                osbVar.f(M0, z4, z3);
                osbVar.e(null, true);
                return;
            } else if (i == qo8Var.t0) {
                String M02 = fg6.M0(2131746841, null);
                boolean z5 = qo8Var.L;
                if (qo8Var.u0 != -1) {
                    z3 = true;
                }
                osbVar.f(M02, z5, z3);
                osbVar.e(null, true);
                return;
            } else if (i == qo8Var.u0) {
                osbVar.f(fg6.M0(2131746839, null), qo8Var.M, false);
                if (b != 0) {
                    z2 = false;
                }
                osbVar.e(null, z2);
                return;
            } else {
                return;
            }
        }
        vj5 vj5Var = (vj5) view;
        if (i == qo8Var.i0) {
            if (z) {
                if (qo8Var.A0 != null) {
                    i3 = 2131743669;
                } else {
                    i3 = 2131743649;
                }
            } else {
                i3 = 2131746840;
            }
            vj5Var.setText(fg6.M0(i3, null));
        } else if (i == qo8Var.n0) {
            if (b == 1) {
                vj5Var.setText(fg6.M0(2131746122, null));
                return;
            }
            if (z) {
                i2 = 2131743667;
            } else {
                i2 = 2131754231;
            }
            vj5Var.setText(fg6.M0(i2, null));
        } else if (i == qo8Var.r0) {
            vj5Var.setText(fg6.M0(2131745168, null));
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        no8 no8Var;
        qo8 qo8Var = this.d;
        boolean z = qo8Var.d0;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 6) {
                                if (i != 7) {
                                    no8 no8Var2 = new no8(this, context, z ? 1 : 0, new os7(qo8Var, (byte) 21));
                                    qwb.h(svb.d6, null, no8Var2);
                                    no8Var2.c(new vz(this, no8Var2, (byte) 9));
                                    no8Var2.setShowNextButton(true);
                                    EditTextBoldCursor textView = no8Var2.getTextView();
                                    textView.setImeOptions(textView.getImeOptions() | 5);
                                    textView.setOnEditorActionListener(new wf(this, no8Var2, (byte) 3));
                                    textView.setOnKeyListener(new y6(no8Var2, (byte) 5));
                                    no8Var = no8Var2;
                                } else {
                                    mo8 mo8Var = new mo8(this, context, z ? 1 : 0);
                                    mo8Var.e();
                                    qwb.h(svb.d6, null, mo8Var);
                                    mo8Var.c(new vz(this, mo8Var, (byte) 8));
                                    no8Var = mo8Var;
                                }
                            } else {
                                View osbVar = new osb(context);
                                qwb.h(svb.d6, null, osbVar);
                                no8Var = osbVar;
                            }
                        } else {
                            lo8 lo8Var = new lo8(this, context, z ? 1 : 0);
                            lo8Var.e();
                            qwb.h(svb.d6, null, lo8Var);
                            lo8Var.c(new vz(this, lo8Var, (byte) 7));
                            no8Var = lo8Var;
                        }
                    } else {
                        View ksbVar = new ksb(context);
                        qwb.h(svb.d6, null, ksbVar);
                        no8Var = ksbVar;
                    }
                } else {
                    no8Var = new atb(context);
                }
            } else {
                no8Var = new xja(context, (to9) null);
            }
        } else {
            View vj5Var = new vj5(this.c, svb.L6, 21, 15, false, null);
            qwb.h(svb.d6, null, vj5Var);
            no8Var = vj5Var;
        }
        return ez6.h(no8Var, no8Var, -1, -2);
    }

    @Override
    public final void y(ef9 ef9Var) {
        boolean z;
        int i;
        int i2;
        int i3;
        qo8 qo8Var = this.d;
        boolean z2 = qo8Var.e0;
        int i4 = ef9Var.f;
        View view = ef9Var.a;
        float f = 0.6f;
        CharSequence charSequence = "";
        float f2 = 1.0f;
        if (i4 == 4) {
            to8 to8Var = (to8) view;
            to8Var.setTag(1);
            uz uzVar = to8Var.d;
            CharSequence charSequence2 = qo8Var.F;
            if (charSequence2 != null) {
                charSequence = charSequence2;
            }
            if (z2) {
                i3 = 2131743648;
            } else {
                i3 = 2131746123;
            }
            to8Var.o(charSequence, fg6.M0(i3, null), false);
            to8Var.setTag(null);
            to8Var.setEnabled(!qo8Var.J);
            uzVar.setEnabled(!qo8Var.J);
            int i5 = svb.G6;
            if (!qo8Var.J) {
                f = 1.0f;
            }
            qwb.Y(uzVar, qwb.K(f, i5), qo8Var.getResourceProvider());
            qo8Var.t0(ef9Var.b(), view);
        } else if (i4 == 5) {
            int b = ef9Var.b();
            to8 to8Var2 = (to8) view;
            to8Var2.setTag(1);
            uz uzVar2 = to8Var2.d;
            int i6 = b - qo8Var.o0;
            if (qo8Var.J && i6 < qo8Var.y) {
                z = false;
            } else {
                z = true;
            }
            uzVar2.setEnabled(z);
            int i7 = svb.G6;
            if (z) {
                f = 1.0f;
            }
            qwb.Y(uzVar2, qwb.K(f, i7), qo8Var.getResourceProvider());
            CharSequence charSequence3 = qo8Var.w[i6];
            if (z2) {
                i = 2131743650;
            } else {
                i = 2131747449;
            }
            to8Var2.o(charSequence3, fg6.M0(i, null), true);
            to8Var2.setTag(null);
            ImageView imageView = to8Var2.f;
            if (imageView != null) {
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
            }
            ImageView imageView2 = to8Var2.h;
            if (imageView2 != null) {
                if (!z) {
                    f2 = 0.45f;
                }
                imageView2.setAlpha(f2);
            }
            if (!qo8Var.g0 && qo8Var.h0 == b) {
                EditTextBoldCursor textView = to8Var2.getTextView();
                textView.requestFocus();
                ul.G3(textView);
                qo8Var.g0 = false;
                qo8Var.h0 = -1;
            }
            qo8Var.t0(b, view);
        } else if (i4 == 7) {
            to8 to8Var3 = (to8) view;
            to8Var3.setTag(1);
            CharSequence charSequence4 = qo8Var.G;
            if (charSequence4 != null) {
                charSequence = charSequence4;
            }
            to8Var3.o(charSequence, fg6.M0(2131754467, null), false);
            to8Var3.setTag(null);
            qo8Var.t0(ef9Var.b(), view);
        }
    }

    @Override
    public final void z(ef9 ef9Var) {
        int i = ef9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((to8) ef9Var.a).getTextView();
            if (textView.isFocused()) {
                qo8 qo8Var = this.d;
                if (qo8Var.d0) {
                    rmb rmbVar = qo8Var.R;
                    if (rmbVar != null) {
                        rmbVar.f();
                    }
                    qo8Var.m0(true);
                }
                qo8Var.c0 = null;
                textView.clearFocus();
                ul.v1(textView);
            }
        }
    }
}
