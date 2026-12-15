package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Switch;
public final class oq8 extends cg9 {
    public final Context c;
    public final qq8 d;

    public oq8(qq8 qq8Var, Context context) {
        this.d = qq8Var;
        this.c = context;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        int i;
        int b = eh9Var.b();
        qq8 qq8Var = this.d;
        if (b != qq8Var.j0 && b != qq8Var.v0 && b != qq8Var.w0) {
            if (qq8Var.J && b >= (i = qq8Var.o0) && b < qq8Var.E + i) {
                if (b - i < qq8Var.y) {
                    return false;
                }
            } else if (b != qq8Var.p0 && b != qq8Var.s0 && b != qq8Var.t0 && (qq8Var.O != 0 || b != qq8Var.u0)) {
                return false;
            }
            return true;
        }
        return !qq8Var.J;
    }

    @Override
    public final int b() {
        return this.d.y0;
    }

    @Override
    public final int d(int i) {
        qq8 qq8Var = this.d;
        if (i != qq8Var.i0 && i != qq8Var.n0 && i != qq8Var.r0) {
            if (i == qq8Var.m0) {
                return 1;
            }
            if (i != qq8Var.q0 && i != qq8Var.x0 && i != qq8Var.l0) {
                if (i == qq8Var.p0) {
                    return 3;
                }
                if (i == qq8Var.j0) {
                    return 4;
                }
                if (i == qq8Var.k0) {
                    return 7;
                }
                if (i != qq8Var.s0 && i != qq8Var.t0 && i != qq8Var.u0 && i != qq8Var.v0 && i != qq8Var.w0) {
                    return 5;
                }
                return 6;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        qq8 qq8Var = this.d;
        byte b = qq8Var.O;
        boolean z = qq8Var.e0;
        int i6 = eh9Var.f;
        View view = eh9Var.a;
        boolean z2 = true;
        if (i6 != 0) {
            boolean z3 = false;
            if (i6 != 6) {
                Context context = this.c;
                if (i6 != 2) {
                    if (i6 == 3) {
                        wub wubVar = (wub) view;
                        wubVar.g(-1, cyb.k6);
                        Drawable drawable = context.getResources().getDrawable(2131232585);
                        Drawable drawable2 = context.getResources().getDrawable(2131232586);
                        int i7 = cyb.H6;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        ezb.x(wubVar, drawable, i7, null, mode);
                        ezb.x(wubVar, drawable2, cyb.e7, null, mode);
                        lp2 lp2Var = new lp2(drawable, drawable2);
                        if (z) {
                            i5 = 2131743624;
                        } else {
                            i5 = 2131754464;
                        }
                        wubVar.p(hi6.M0(i5, null), lp2Var, false);
                        return;
                    }
                    return;
                }
                mvb mvbVar = (mvb) view;
                mvbVar.setFixedSize(0);
                ezb.Z(mvbVar, context, 2131231236, cyb.V6);
                if (i == qq8Var.l0) {
                    mvbVar.setText(hi6.M0(2131754465, null));
                    return;
                } else if (i == qq8Var.x0) {
                    mvbVar.setFixedSize(12);
                    mvbVar.setText(null);
                    return;
                } else {
                    int i8 = qq8Var.n - qq8Var.E;
                    if (i8 <= 0) {
                        if (z) {
                            i4 = 2131743664;
                        } else {
                            i4 = 2131754462;
                        }
                        mvbVar.setText(hi6.M0(i4, null));
                        return;
                    } else if (z) {
                        mvbVar.setText(hi6.H(',', "TodoNewTaskInfo", i8));
                        return;
                    } else {
                        mvbVar.setText(hi6.a0("AddAnOptionInfo", null, 2131754463, hi6.G(i8, "Option", new Object[0])));
                        return;
                    }
                }
            }
            avb avbVar = (avb) view;
            avbVar.setEnabled(!qq8Var.J);
            Switch checkBox = avbVar.getCheckBox();
            if (!qq8Var.J) {
                f = 1.0f;
            } else {
                f = 0.6f;
            }
            checkBox.setAlpha(f);
            if (i == qq8Var.v0) {
                avbVar.f(hi6.M0(2131743649, null), qq8Var.I, true);
                avbVar.e(null, true);
                return;
            } else if (i == qq8Var.w0) {
                avbVar.f(hi6.M0(2131743648, null), qq8Var.K, false);
                avbVar.e(null, true);
                return;
            } else if (i == qq8Var.s0) {
                String M0 = hi6.M0(2131746820, null);
                boolean z4 = qq8Var.H;
                if (qq8Var.t0 != -1 || qq8Var.u0 != -1) {
                    z3 = true;
                }
                avbVar.f(M0, z4, z3);
                avbVar.e(null, true);
                return;
            } else if (i == qq8Var.t0) {
                String M02 = hi6.M0(2131746808, null);
                boolean z5 = qq8Var.L;
                if (qq8Var.u0 != -1) {
                    z3 = true;
                }
                avbVar.f(M02, z5, z3);
                avbVar.e(null, true);
                return;
            } else if (i == qq8Var.u0) {
                avbVar.f(hi6.M0(2131746806, null), qq8Var.M, false);
                if (b != 0) {
                    z2 = false;
                }
                avbVar.e(null, z2);
                return;
            } else {
                return;
            }
        }
        vl5 vl5Var = (vl5) view;
        if (i == qq8Var.i0) {
            if (z) {
                if (qq8Var.A0 != null) {
                    i3 = 2131743630;
                } else {
                    i3 = 2131743610;
                }
            } else {
                i3 = 2131746807;
            }
            vl5Var.setText(hi6.M0(i3, null));
        } else if (i == qq8Var.n0) {
            if (b == 1) {
                vl5Var.setText(hi6.M0(2131746089, null));
                return;
            }
            if (z) {
                i2 = 2131743628;
            } else {
                i2 = 2131754231;
            }
            vl5Var.setText(hi6.M0(i2, null));
        } else if (i == qq8Var.r0) {
            vl5Var.setText(hi6.M0(2131745129, null));
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        nq8 nq8Var;
        qq8 qq8Var = this.d;
        boolean z = qq8Var.d0;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 6) {
                                if (i != 7) {
                                    nq8 nq8Var2 = new nq8(this, context, z ? 1 : 0, new dc7(qq8Var, (byte) 24));
                                    ezb.h(cyb.X5, null, nq8Var2);
                                    nq8Var2.c(new b00(this, nq8Var2, (byte) 9));
                                    nq8Var2.setShowNextButton(true);
                                    EditTextBoldCursor textView = nq8Var2.getTextView();
                                    textView.setImeOptions(textView.getImeOptions() | 5);
                                    textView.setOnEditorActionListener(new cg(this, nq8Var2, (byte) 3));
                                    textView.setOnKeyListener(new y6(nq8Var2, (byte) 5));
                                    nq8Var = nq8Var2;
                                } else {
                                    mq8 mq8Var = new mq8(this, context, z ? 1 : 0);
                                    mq8Var.e();
                                    ezb.h(cyb.X5, null, mq8Var);
                                    mq8Var.c(new b00(this, mq8Var, (byte) 8));
                                    nq8Var = mq8Var;
                                }
                            } else {
                                View avbVar = new avb(context);
                                ezb.h(cyb.X5, null, avbVar);
                                nq8Var = avbVar;
                            }
                        } else {
                            lq8 lq8Var = new lq8(this, context, z ? 1 : 0);
                            lq8Var.e();
                            ezb.h(cyb.X5, null, lq8Var);
                            lq8Var.c(new b00(this, lq8Var, (byte) 7));
                            nq8Var = lq8Var;
                        }
                    } else {
                        View wubVar = new wub(context);
                        ezb.h(cyb.X5, null, wubVar);
                        nq8Var = wubVar;
                    }
                } else {
                    nq8Var = new mvb(context);
                }
            } else {
                nq8Var = new zla(context, (ps9) null);
            }
        } else {
            View vl5Var = new vl5(this.c, cyb.F6, 21, 15, false, null);
            ezb.h(cyb.X5, null, vl5Var);
            nq8Var = vl5Var;
        }
        return d37.h(nq8Var, nq8Var, -1, -2);
    }

    @Override
    public final void y(eh9 eh9Var) {
        boolean z;
        int i;
        int i2;
        int i3;
        qq8 qq8Var = this.d;
        boolean z2 = qq8Var.e0;
        int i4 = eh9Var.f;
        View view = eh9Var.a;
        float f = 0.6f;
        CharSequence charSequence = "";
        float f2 = 1.0f;
        if (i4 == 4) {
            tq8 tq8Var = (tq8) view;
            tq8Var.setTag(1);
            a00 a00Var = tq8Var.d;
            CharSequence charSequence2 = qq8Var.F;
            if (charSequence2 != null) {
                charSequence = charSequence2;
            }
            if (z2) {
                i3 = 2131743609;
            } else {
                i3 = 2131746090;
            }
            tq8Var.o(charSequence, hi6.M0(i3, null), false);
            tq8Var.setTag(null);
            tq8Var.setEnabled(!qq8Var.J);
            a00Var.setEnabled(!qq8Var.J);
            int i5 = cyb.A6;
            if (!qq8Var.J) {
                f = 1.0f;
            }
            ezb.Y(a00Var, ezb.K(f, i5), qq8Var.getResourceProvider());
            qq8Var.u0(eh9Var.b(), view);
        } else if (i4 == 5) {
            int b = eh9Var.b();
            tq8 tq8Var2 = (tq8) view;
            tq8Var2.setTag(1);
            a00 a00Var2 = tq8Var2.d;
            int i6 = b - qq8Var.o0;
            if (qq8Var.J && i6 < qq8Var.y) {
                z = false;
            } else {
                z = true;
            }
            a00Var2.setEnabled(z);
            int i7 = cyb.A6;
            if (z) {
                f = 1.0f;
            }
            ezb.Y(a00Var2, ezb.K(f, i7), qq8Var.getResourceProvider());
            CharSequence charSequence3 = qq8Var.w[i6];
            if (z2) {
                i = 2131743611;
            } else {
                i = 2131747416;
            }
            tq8Var2.o(charSequence3, hi6.M0(i, null), true);
            tq8Var2.setTag(null);
            ImageView imageView = tq8Var2.f;
            if (imageView != null) {
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
            }
            ImageView imageView2 = tq8Var2.h;
            if (imageView2 != null) {
                if (!z) {
                    f2 = 0.45f;
                }
                imageView2.setAlpha(f2);
            }
            if (!qq8Var.g0 && qq8Var.h0 == b) {
                EditTextBoldCursor textView = tq8Var2.getTextView();
                textView.requestFocus();
                bm.H3(textView);
                qq8Var.g0 = false;
                qq8Var.h0 = -1;
            }
            qq8Var.u0(b, view);
        } else if (i4 == 7) {
            tq8 tq8Var3 = (tq8) view;
            tq8Var3.setTag(1);
            CharSequence charSequence4 = qq8Var.G;
            if (charSequence4 != null) {
                charSequence = charSequence4;
            }
            tq8Var3.o(charSequence, hi6.M0(2131754467, null), false);
            tq8Var3.setTag(null);
            qq8Var.u0(eh9Var.b(), view);
        }
    }

    @Override
    public final void z(eh9 eh9Var) {
        int i = eh9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((tq8) eh9Var.a).getTextView();
            if (textView.isFocused()) {
                qq8 qq8Var = this.d;
                if (qq8Var.d0) {
                    bpb bpbVar = qq8Var.R;
                    if (bpbVar != null) {
                        bpbVar.f();
                    }
                    qq8Var.n0(true);
                }
                qq8Var.c0 = null;
                textView.clearFocus();
                bm.w1(textView);
            }
        }
    }
}
