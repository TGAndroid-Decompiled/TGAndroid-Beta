package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Switch;
public final class rq8 extends fg9 {
    public final Context c;
    public final tq8 d;

    public rq8(tq8 tq8Var, Context context) {
        this.d = tq8Var;
        this.c = context;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        int i;
        int b = hh9Var.b();
        tq8 tq8Var = this.d;
        if (b != tq8Var.j0 && b != tq8Var.v0 && b != tq8Var.w0) {
            if (tq8Var.J && b >= (i = tq8Var.o0) && b < tq8Var.E + i) {
                if (b - i < tq8Var.y) {
                    return false;
                }
            } else if (b != tq8Var.p0 && b != tq8Var.s0 && b != tq8Var.t0 && (tq8Var.O != 0 || b != tq8Var.u0)) {
                return false;
            }
            return true;
        }
        return !tq8Var.J;
    }

    @Override
    public final int b() {
        return this.d.y0;
    }

    @Override
    public final int d(int i) {
        tq8 tq8Var = this.d;
        if (i != tq8Var.i0 && i != tq8Var.n0 && i != tq8Var.r0) {
            if (i == tq8Var.m0) {
                return 1;
            }
            if (i != tq8Var.q0 && i != tq8Var.x0 && i != tq8Var.l0) {
                if (i == tq8Var.p0) {
                    return 3;
                }
                if (i == tq8Var.j0) {
                    return 4;
                }
                if (i == tq8Var.k0) {
                    return 7;
                }
                if (i != tq8Var.s0 && i != tq8Var.t0 && i != tq8Var.u0 && i != tq8Var.v0 && i != tq8Var.w0) {
                    return 5;
                }
                return 6;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        tq8 tq8Var = this.d;
        byte b = tq8Var.O;
        boolean z = tq8Var.e0;
        int i6 = hh9Var.f;
        View view = hh9Var.a;
        boolean z2 = true;
        if (i6 != 0) {
            boolean z3 = false;
            if (i6 != 6) {
                Context context = this.c;
                if (i6 != 2) {
                    if (i6 == 3) {
                        avb avbVar = (avb) view;
                        avbVar.g(-1, gyb.k6);
                        Drawable drawable = context.getResources().getDrawable(2131232585);
                        Drawable drawable2 = context.getResources().getDrawable(2131232586);
                        int i7 = gyb.H6;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        izb.x(avbVar, drawable, i7, null, mode);
                        izb.x(avbVar, drawable2, gyb.e7, null, mode);
                        lp2 lp2Var = new lp2(drawable, drawable2);
                        if (z) {
                            i5 = 2131743624;
                        } else {
                            i5 = 2131754464;
                        }
                        avbVar.p(ki6.M0(i5, null), lp2Var, false);
                        return;
                    }
                    return;
                }
                qvb qvbVar = (qvb) view;
                qvbVar.setFixedSize(0);
                izb.Z(qvbVar, context, 2131231236, gyb.V6);
                if (i == tq8Var.l0) {
                    qvbVar.setText(ki6.M0(2131754465, null));
                    return;
                } else if (i == tq8Var.x0) {
                    qvbVar.setFixedSize(12);
                    qvbVar.setText(null);
                    return;
                } else {
                    int i8 = tq8Var.n - tq8Var.E;
                    if (i8 <= 0) {
                        if (z) {
                            i4 = 2131743664;
                        } else {
                            i4 = 2131754462;
                        }
                        qvbVar.setText(ki6.M0(i4, null));
                        return;
                    } else if (z) {
                        qvbVar.setText(ki6.H(',', "TodoNewTaskInfo", i8));
                        return;
                    } else {
                        qvbVar.setText(ki6.a0("AddAnOptionInfo", null, 2131754463, ki6.G(i8, "Option", new Object[0])));
                        return;
                    }
                }
            }
            evb evbVar = (evb) view;
            evbVar.setEnabled(!tq8Var.J);
            Switch checkBox = evbVar.getCheckBox();
            if (!tq8Var.J) {
                f = 1.0f;
            } else {
                f = 0.6f;
            }
            checkBox.setAlpha(f);
            if (i == tq8Var.v0) {
                evbVar.f(ki6.M0(2131743649, null), tq8Var.I, true);
                evbVar.e(null, true);
                return;
            } else if (i == tq8Var.w0) {
                evbVar.f(ki6.M0(2131743648, null), tq8Var.K, false);
                evbVar.e(null, true);
                return;
            } else if (i == tq8Var.s0) {
                String M0 = ki6.M0(2131746820, null);
                boolean z4 = tq8Var.H;
                if (tq8Var.t0 != -1 || tq8Var.u0 != -1) {
                    z3 = true;
                }
                evbVar.f(M0, z4, z3);
                evbVar.e(null, true);
                return;
            } else if (i == tq8Var.t0) {
                String M02 = ki6.M0(2131746808, null);
                boolean z5 = tq8Var.L;
                if (tq8Var.u0 != -1) {
                    z3 = true;
                }
                evbVar.f(M02, z5, z3);
                evbVar.e(null, true);
                return;
            } else if (i == tq8Var.u0) {
                evbVar.f(ki6.M0(2131746806, null), tq8Var.M, false);
                if (b != 0) {
                    z2 = false;
                }
                evbVar.e(null, z2);
                return;
            } else {
                return;
            }
        }
        yl5 yl5Var = (yl5) view;
        if (i == tq8Var.i0) {
            if (z) {
                if (tq8Var.A0 != null) {
                    i3 = 2131743630;
                } else {
                    i3 = 2131743610;
                }
            } else {
                i3 = 2131746807;
            }
            yl5Var.setText(ki6.M0(i3, null));
        } else if (i == tq8Var.n0) {
            if (b == 1) {
                yl5Var.setText(ki6.M0(2131746089, null));
                return;
            }
            if (z) {
                i2 = 2131743628;
            } else {
                i2 = 2131754231;
            }
            yl5Var.setText(ki6.M0(i2, null));
        } else if (i == tq8Var.r0) {
            yl5Var.setText(ki6.M0(2131745129, null));
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        qq8 qq8Var;
        tq8 tq8Var = this.d;
        boolean z = tq8Var.d0;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 6) {
                                if (i != 7) {
                                    qq8 qq8Var2 = new qq8(this, context, z ? 1 : 0, new gc7(tq8Var, (byte) 24));
                                    izb.h(gyb.X5, null, qq8Var2);
                                    qq8Var2.c(new b00(this, qq8Var2, (byte) 9));
                                    qq8Var2.setShowNextButton(true);
                                    EditTextBoldCursor textView = qq8Var2.getTextView();
                                    textView.setImeOptions(textView.getImeOptions() | 5);
                                    textView.setOnEditorActionListener(new cg(this, qq8Var2, (byte) 3));
                                    textView.setOnKeyListener(new y6(qq8Var2, (byte) 5));
                                    qq8Var = qq8Var2;
                                } else {
                                    pq8 pq8Var = new pq8(this, context, z ? 1 : 0);
                                    pq8Var.e();
                                    izb.h(gyb.X5, null, pq8Var);
                                    pq8Var.c(new b00(this, pq8Var, (byte) 8));
                                    qq8Var = pq8Var;
                                }
                            } else {
                                View evbVar = new evb(context);
                                izb.h(gyb.X5, null, evbVar);
                                qq8Var = evbVar;
                            }
                        } else {
                            oq8 oq8Var = new oq8(this, context, z ? 1 : 0);
                            oq8Var.e();
                            izb.h(gyb.X5, null, oq8Var);
                            oq8Var.c(new b00(this, oq8Var, (byte) 7));
                            qq8Var = oq8Var;
                        }
                    } else {
                        View avbVar = new avb(context);
                        izb.h(gyb.X5, null, avbVar);
                        qq8Var = avbVar;
                    }
                } else {
                    qq8Var = new qvb(context);
                }
            } else {
                qq8Var = new cma(context, (ss9) null);
            }
        } else {
            View yl5Var = new yl5(this.c, gyb.F6, 21, 15, false, null);
            izb.h(gyb.X5, null, yl5Var);
            qq8Var = yl5Var;
        }
        return g37.h(qq8Var, qq8Var, -1, -2);
    }

    @Override
    public final void y(hh9 hh9Var) {
        boolean z;
        int i;
        int i2;
        int i3;
        tq8 tq8Var = this.d;
        boolean z2 = tq8Var.e0;
        int i4 = hh9Var.f;
        View view = hh9Var.a;
        float f = 0.6f;
        CharSequence charSequence = "";
        float f2 = 1.0f;
        if (i4 == 4) {
            wq8 wq8Var = (wq8) view;
            wq8Var.setTag(1);
            a00 a00Var = wq8Var.d;
            CharSequence charSequence2 = tq8Var.F;
            if (charSequence2 != null) {
                charSequence = charSequence2;
            }
            if (z2) {
                i3 = 2131743609;
            } else {
                i3 = 2131746090;
            }
            wq8Var.o(charSequence, ki6.M0(i3, null), false);
            wq8Var.setTag(null);
            wq8Var.setEnabled(!tq8Var.J);
            a00Var.setEnabled(!tq8Var.J);
            int i5 = gyb.A6;
            if (!tq8Var.J) {
                f = 1.0f;
            }
            izb.Y(a00Var, izb.K(f, i5), tq8Var.getResourceProvider());
            tq8Var.u0(hh9Var.b(), view);
        } else if (i4 == 5) {
            int b = hh9Var.b();
            wq8 wq8Var2 = (wq8) view;
            wq8Var2.setTag(1);
            a00 a00Var2 = wq8Var2.d;
            int i6 = b - tq8Var.o0;
            if (tq8Var.J && i6 < tq8Var.y) {
                z = false;
            } else {
                z = true;
            }
            a00Var2.setEnabled(z);
            int i7 = gyb.A6;
            if (z) {
                f = 1.0f;
            }
            izb.Y(a00Var2, izb.K(f, i7), tq8Var.getResourceProvider());
            CharSequence charSequence3 = tq8Var.w[i6];
            if (z2) {
                i = 2131743611;
            } else {
                i = 2131747416;
            }
            wq8Var2.o(charSequence3, ki6.M0(i, null), true);
            wq8Var2.setTag(null);
            ImageView imageView = wq8Var2.f;
            if (imageView != null) {
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
            }
            ImageView imageView2 = wq8Var2.h;
            if (imageView2 != null) {
                if (!z) {
                    f2 = 0.45f;
                }
                imageView2.setAlpha(f2);
            }
            if (!tq8Var.g0 && tq8Var.h0 == b) {
                EditTextBoldCursor textView = wq8Var2.getTextView();
                textView.requestFocus();
                bm.H3(textView);
                tq8Var.g0 = false;
                tq8Var.h0 = -1;
            }
            tq8Var.u0(b, view);
        } else if (i4 == 7) {
            wq8 wq8Var3 = (wq8) view;
            wq8Var3.setTag(1);
            CharSequence charSequence4 = tq8Var.G;
            if (charSequence4 != null) {
                charSequence = charSequence4;
            }
            wq8Var3.o(charSequence, ki6.M0(2131754467, null), false);
            wq8Var3.setTag(null);
            tq8Var.u0(hh9Var.b(), view);
        }
    }

    @Override
    public final void z(hh9 hh9Var) {
        int i = hh9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((wq8) hh9Var.a).getTextView();
            if (textView.isFocused()) {
                tq8 tq8Var = this.d;
                if (tq8Var.d0) {
                    hpb hpbVar = tq8Var.R;
                    if (hpbVar != null) {
                        hpbVar.f();
                    }
                    tq8Var.n0(true);
                }
                tq8Var.c0 = null;
                textView.clearFocus();
                bm.w1(textView);
            }
        }
    }
}
