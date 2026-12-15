package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Switch;
public final class pq8 extends dg9 {
    public final Context c;
    public final rq8 d;

    public pq8(rq8 rq8Var, Context context) {
        this.d = rq8Var;
        this.c = context;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        int i;
        int b = fh9Var.b();
        rq8 rq8Var = this.d;
        if (b != rq8Var.j0 && b != rq8Var.v0 && b != rq8Var.w0) {
            if (rq8Var.J && b >= (i = rq8Var.o0) && b < rq8Var.E + i) {
                if (b - i < rq8Var.y) {
                    return false;
                }
            } else if (b != rq8Var.p0 && b != rq8Var.s0 && b != rq8Var.t0 && (rq8Var.O != 0 || b != rq8Var.u0)) {
                return false;
            }
            return true;
        }
        return !rq8Var.J;
    }

    @Override
    public final int b() {
        return this.d.y0;
    }

    @Override
    public final int d(int i) {
        rq8 rq8Var = this.d;
        if (i != rq8Var.i0 && i != rq8Var.n0 && i != rq8Var.r0) {
            if (i == rq8Var.m0) {
                return 1;
            }
            if (i != rq8Var.q0 && i != rq8Var.x0 && i != rq8Var.l0) {
                if (i == rq8Var.p0) {
                    return 3;
                }
                if (i == rq8Var.j0) {
                    return 4;
                }
                if (i == rq8Var.k0) {
                    return 7;
                }
                if (i != rq8Var.s0 && i != rq8Var.t0 && i != rq8Var.u0 && i != rq8Var.v0 && i != rq8Var.w0) {
                    return 5;
                }
                return 6;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        rq8 rq8Var = this.d;
        byte b = rq8Var.O;
        boolean z = rq8Var.e0;
        int i6 = fh9Var.f;
        View view = fh9Var.a;
        boolean z2 = true;
        if (i6 != 0) {
            boolean z3 = false;
            if (i6 != 6) {
                Context context = this.c;
                if (i6 != 2) {
                    if (i6 == 3) {
                        yub yubVar = (yub) view;
                        yubVar.g(-1, eyb.k6);
                        Drawable drawable = context.getResources().getDrawable(2131232585);
                        Drawable drawable2 = context.getResources().getDrawable(2131232586);
                        int i7 = eyb.H6;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        gzb.x(yubVar, drawable, i7, null, mode);
                        gzb.x(yubVar, drawable2, eyb.e7, null, mode);
                        lp2 lp2Var = new lp2(drawable, drawable2);
                        if (z) {
                            i5 = 2131743624;
                        } else {
                            i5 = 2131754464;
                        }
                        yubVar.p(ii6.M0(i5, null), lp2Var, false);
                        return;
                    }
                    return;
                }
                ovb ovbVar = (ovb) view;
                ovbVar.setFixedSize(0);
                gzb.Z(ovbVar, context, 2131231236, eyb.V6);
                if (i == rq8Var.l0) {
                    ovbVar.setText(ii6.M0(2131754465, null));
                    return;
                } else if (i == rq8Var.x0) {
                    ovbVar.setFixedSize(12);
                    ovbVar.setText(null);
                    return;
                } else {
                    int i8 = rq8Var.n - rq8Var.E;
                    if (i8 <= 0) {
                        if (z) {
                            i4 = 2131743664;
                        } else {
                            i4 = 2131754462;
                        }
                        ovbVar.setText(ii6.M0(i4, null));
                        return;
                    } else if (z) {
                        ovbVar.setText(ii6.H(',', "TodoNewTaskInfo", i8));
                        return;
                    } else {
                        ovbVar.setText(ii6.a0("AddAnOptionInfo", null, 2131754463, ii6.G(i8, "Option", new Object[0])));
                        return;
                    }
                }
            }
            cvb cvbVar = (cvb) view;
            cvbVar.setEnabled(!rq8Var.J);
            Switch checkBox = cvbVar.getCheckBox();
            if (!rq8Var.J) {
                f = 1.0f;
            } else {
                f = 0.6f;
            }
            checkBox.setAlpha(f);
            if (i == rq8Var.v0) {
                cvbVar.f(ii6.M0(2131743649, null), rq8Var.I, true);
                cvbVar.e(null, true);
                return;
            } else if (i == rq8Var.w0) {
                cvbVar.f(ii6.M0(2131743648, null), rq8Var.K, false);
                cvbVar.e(null, true);
                return;
            } else if (i == rq8Var.s0) {
                String M0 = ii6.M0(2131746820, null);
                boolean z4 = rq8Var.H;
                if (rq8Var.t0 != -1 || rq8Var.u0 != -1) {
                    z3 = true;
                }
                cvbVar.f(M0, z4, z3);
                cvbVar.e(null, true);
                return;
            } else if (i == rq8Var.t0) {
                String M02 = ii6.M0(2131746808, null);
                boolean z5 = rq8Var.L;
                if (rq8Var.u0 != -1) {
                    z3 = true;
                }
                cvbVar.f(M02, z5, z3);
                cvbVar.e(null, true);
                return;
            } else if (i == rq8Var.u0) {
                cvbVar.f(ii6.M0(2131746806, null), rq8Var.M, false);
                if (b != 0) {
                    z2 = false;
                }
                cvbVar.e(null, z2);
                return;
            } else {
                return;
            }
        }
        wl5 wl5Var = (wl5) view;
        if (i == rq8Var.i0) {
            if (z) {
                if (rq8Var.A0 != null) {
                    i3 = 2131743630;
                } else {
                    i3 = 2131743610;
                }
            } else {
                i3 = 2131746807;
            }
            wl5Var.setText(ii6.M0(i3, null));
        } else if (i == rq8Var.n0) {
            if (b == 1) {
                wl5Var.setText(ii6.M0(2131746089, null));
                return;
            }
            if (z) {
                i2 = 2131743628;
            } else {
                i2 = 2131754231;
            }
            wl5Var.setText(ii6.M0(i2, null));
        } else if (i == rq8Var.r0) {
            wl5Var.setText(ii6.M0(2131745129, null));
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        oq8 oq8Var;
        rq8 rq8Var = this.d;
        boolean z = rq8Var.d0;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 6) {
                                if (i != 7) {
                                    oq8 oq8Var2 = new oq8(this, context, z ? 1 : 0, new ec7(rq8Var, (byte) 24));
                                    gzb.h(eyb.X5, null, oq8Var2);
                                    oq8Var2.c(new b00(this, oq8Var2, (byte) 9));
                                    oq8Var2.setShowNextButton(true);
                                    EditTextBoldCursor textView = oq8Var2.getTextView();
                                    textView.setImeOptions(textView.getImeOptions() | 5);
                                    textView.setOnEditorActionListener(new cg(this, oq8Var2, (byte) 3));
                                    textView.setOnKeyListener(new y6(oq8Var2, (byte) 5));
                                    oq8Var = oq8Var2;
                                } else {
                                    nq8 nq8Var = new nq8(this, context, z ? 1 : 0);
                                    nq8Var.e();
                                    gzb.h(eyb.X5, null, nq8Var);
                                    nq8Var.c(new b00(this, nq8Var, (byte) 8));
                                    oq8Var = nq8Var;
                                }
                            } else {
                                View cvbVar = new cvb(context);
                                gzb.h(eyb.X5, null, cvbVar);
                                oq8Var = cvbVar;
                            }
                        } else {
                            mq8 mq8Var = new mq8(this, context, z ? 1 : 0);
                            mq8Var.e();
                            gzb.h(eyb.X5, null, mq8Var);
                            mq8Var.c(new b00(this, mq8Var, (byte) 7));
                            oq8Var = mq8Var;
                        }
                    } else {
                        View yubVar = new yub(context);
                        gzb.h(eyb.X5, null, yubVar);
                        oq8Var = yubVar;
                    }
                } else {
                    oq8Var = new ovb(context);
                }
            } else {
                oq8Var = new ama(context, (qs9) null);
            }
        } else {
            View wl5Var = new wl5(this.c, eyb.F6, 21, 15, false, null);
            gzb.h(eyb.X5, null, wl5Var);
            oq8Var = wl5Var;
        }
        return e37.h(oq8Var, oq8Var, -1, -2);
    }

    @Override
    public final void y(fh9 fh9Var) {
        boolean z;
        int i;
        int i2;
        int i3;
        rq8 rq8Var = this.d;
        boolean z2 = rq8Var.e0;
        int i4 = fh9Var.f;
        View view = fh9Var.a;
        float f = 0.6f;
        CharSequence charSequence = "";
        float f2 = 1.0f;
        if (i4 == 4) {
            uq8 uq8Var = (uq8) view;
            uq8Var.setTag(1);
            a00 a00Var = uq8Var.d;
            CharSequence charSequence2 = rq8Var.F;
            if (charSequence2 != null) {
                charSequence = charSequence2;
            }
            if (z2) {
                i3 = 2131743609;
            } else {
                i3 = 2131746090;
            }
            uq8Var.o(charSequence, ii6.M0(i3, null), false);
            uq8Var.setTag(null);
            uq8Var.setEnabled(!rq8Var.J);
            a00Var.setEnabled(!rq8Var.J);
            int i5 = eyb.A6;
            if (!rq8Var.J) {
                f = 1.0f;
            }
            gzb.Y(a00Var, gzb.K(f, i5), rq8Var.getResourceProvider());
            rq8Var.u0(fh9Var.b(), view);
        } else if (i4 == 5) {
            int b = fh9Var.b();
            uq8 uq8Var2 = (uq8) view;
            uq8Var2.setTag(1);
            a00 a00Var2 = uq8Var2.d;
            int i6 = b - rq8Var.o0;
            if (rq8Var.J && i6 < rq8Var.y) {
                z = false;
            } else {
                z = true;
            }
            a00Var2.setEnabled(z);
            int i7 = eyb.A6;
            if (z) {
                f = 1.0f;
            }
            gzb.Y(a00Var2, gzb.K(f, i7), rq8Var.getResourceProvider());
            CharSequence charSequence3 = rq8Var.w[i6];
            if (z2) {
                i = 2131743611;
            } else {
                i = 2131747416;
            }
            uq8Var2.o(charSequence3, ii6.M0(i, null), true);
            uq8Var2.setTag(null);
            ImageView imageView = uq8Var2.f;
            if (imageView != null) {
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
            }
            ImageView imageView2 = uq8Var2.h;
            if (imageView2 != null) {
                if (!z) {
                    f2 = 0.45f;
                }
                imageView2.setAlpha(f2);
            }
            if (!rq8Var.g0 && rq8Var.h0 == b) {
                EditTextBoldCursor textView = uq8Var2.getTextView();
                textView.requestFocus();
                bm.H3(textView);
                rq8Var.g0 = false;
                rq8Var.h0 = -1;
            }
            rq8Var.u0(b, view);
        } else if (i4 == 7) {
            uq8 uq8Var3 = (uq8) view;
            uq8Var3.setTag(1);
            CharSequence charSequence4 = rq8Var.G;
            if (charSequence4 != null) {
                charSequence = charSequence4;
            }
            uq8Var3.o(charSequence, ii6.M0(2131754467, null), false);
            uq8Var3.setTag(null);
            rq8Var.u0(fh9Var.b(), view);
        }
    }

    @Override
    public final void z(fh9 fh9Var) {
        int i = fh9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((uq8) fh9Var.a).getTextView();
            if (textView.isFocused()) {
                rq8 rq8Var = this.d;
                if (rq8Var.d0) {
                    fpb fpbVar = rq8Var.R;
                    if (fpbVar != null) {
                        fpbVar.f();
                    }
                    rq8Var.n0(true);
                }
                rq8Var.c0 = null;
                textView.clearFocus();
                bm.w1(textView);
            }
        }
    }
}
