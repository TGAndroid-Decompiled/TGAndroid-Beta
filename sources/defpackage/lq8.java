package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Switch;
public final class lq8 extends zf9 {
    public final Context c;
    public final nq8 d;

    public lq8(nq8 nq8Var, Context context) {
        this.d = nq8Var;
        this.c = context;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        int i;
        int b = bh9Var.b();
        nq8 nq8Var = this.d;
        if (b != nq8Var.j0 && b != nq8Var.v0 && b != nq8Var.w0) {
            if (nq8Var.J && b >= (i = nq8Var.o0) && b < nq8Var.E + i) {
                if (b - i < nq8Var.y) {
                    return false;
                }
            } else if (b != nq8Var.p0 && b != nq8Var.s0 && b != nq8Var.t0 && (nq8Var.O != 0 || b != nq8Var.u0)) {
                return false;
            }
            return true;
        }
        return !nq8Var.J;
    }

    @Override
    public final int b() {
        return this.d.y0;
    }

    @Override
    public final int d(int i) {
        nq8 nq8Var = this.d;
        if (i != nq8Var.i0 && i != nq8Var.n0 && i != nq8Var.r0) {
            if (i == nq8Var.m0) {
                return 1;
            }
            if (i != nq8Var.q0 && i != nq8Var.x0 && i != nq8Var.l0) {
                if (i == nq8Var.p0) {
                    return 3;
                }
                if (i == nq8Var.j0) {
                    return 4;
                }
                if (i == nq8Var.k0) {
                    return 7;
                }
                if (i != nq8Var.s0 && i != nq8Var.t0 && i != nq8Var.u0 && i != nq8Var.v0 && i != nq8Var.w0) {
                    return 5;
                }
                return 6;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        nq8 nq8Var = this.d;
        byte b = nq8Var.O;
        boolean z = nq8Var.e0;
        int i6 = bh9Var.f;
        View view = bh9Var.a;
        boolean z2 = true;
        if (i6 != 0) {
            boolean z3 = false;
            if (i6 != 6) {
                Context context = this.c;
                if (i6 != 2) {
                    if (i6 == 3) {
                        pub pubVar = (pub) view;
                        pubVar.g(-1, vxb.k6);
                        Drawable drawable = context.getResources().getDrawable(2131232585);
                        Drawable drawable2 = context.getResources().getDrawable(2131232586);
                        int i7 = vxb.H6;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        xyb.x(pubVar, drawable, i7, null, mode);
                        xyb.x(pubVar, drawable2, vxb.e7, null, mode);
                        lp2 lp2Var = new lp2(drawable, drawable2);
                        if (z) {
                            i5 = 2131743624;
                        } else {
                            i5 = 2131754464;
                        }
                        pubVar.p(fi6.M0(i5, null), lp2Var, false);
                        return;
                    }
                    return;
                }
                fvb fvbVar = (fvb) view;
                fvbVar.setFixedSize(0);
                xyb.Z(fvbVar, context, 2131231236, vxb.V6);
                if (i == nq8Var.l0) {
                    fvbVar.setText(fi6.M0(2131754465, null));
                    return;
                } else if (i == nq8Var.x0) {
                    fvbVar.setFixedSize(12);
                    fvbVar.setText(null);
                    return;
                } else {
                    int i8 = nq8Var.n - nq8Var.E;
                    if (i8 <= 0) {
                        if (z) {
                            i4 = 2131743664;
                        } else {
                            i4 = 2131754462;
                        }
                        fvbVar.setText(fi6.M0(i4, null));
                        return;
                    } else if (z) {
                        fvbVar.setText(fi6.H(',', "TodoNewTaskInfo", i8));
                        return;
                    } else {
                        fvbVar.setText(fi6.a0("AddAnOptionInfo", null, 2131754463, fi6.G(i8, "Option", new Object[0])));
                        return;
                    }
                }
            }
            tub tubVar = (tub) view;
            tubVar.setEnabled(!nq8Var.J);
            Switch checkBox = tubVar.getCheckBox();
            if (!nq8Var.J) {
                f = 1.0f;
            } else {
                f = 0.6f;
            }
            checkBox.setAlpha(f);
            if (i == nq8Var.v0) {
                tubVar.f(fi6.M0(2131743649, null), nq8Var.I, true);
                tubVar.e(null, true);
                return;
            } else if (i == nq8Var.w0) {
                tubVar.f(fi6.M0(2131743648, null), nq8Var.K, false);
                tubVar.e(null, true);
                return;
            } else if (i == nq8Var.s0) {
                String M0 = fi6.M0(2131746820, null);
                boolean z4 = nq8Var.H;
                if (nq8Var.t0 != -1 || nq8Var.u0 != -1) {
                    z3 = true;
                }
                tubVar.f(M0, z4, z3);
                tubVar.e(null, true);
                return;
            } else if (i == nq8Var.t0) {
                String M02 = fi6.M0(2131746808, null);
                boolean z5 = nq8Var.L;
                if (nq8Var.u0 != -1) {
                    z3 = true;
                }
                tubVar.f(M02, z5, z3);
                tubVar.e(null, true);
                return;
            } else if (i == nq8Var.u0) {
                tubVar.f(fi6.M0(2131746806, null), nq8Var.M, false);
                if (b != 0) {
                    z2 = false;
                }
                tubVar.e(null, z2);
                return;
            } else {
                return;
            }
        }
        tl5 tl5Var = (tl5) view;
        if (i == nq8Var.i0) {
            if (z) {
                if (nq8Var.A0 != null) {
                    i3 = 2131743630;
                } else {
                    i3 = 2131743610;
                }
            } else {
                i3 = 2131746807;
            }
            tl5Var.setText(fi6.M0(i3, null));
        } else if (i == nq8Var.n0) {
            if (b == 1) {
                tl5Var.setText(fi6.M0(2131746089, null));
                return;
            }
            if (z) {
                i2 = 2131743628;
            } else {
                i2 = 2131754231;
            }
            tl5Var.setText(fi6.M0(i2, null));
        } else if (i == nq8Var.r0) {
            tl5Var.setText(fi6.M0(2131745129, null));
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        kq8 kq8Var;
        nq8 nq8Var = this.d;
        boolean z = nq8Var.d0;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 6) {
                                if (i != 7) {
                                    kq8 kq8Var2 = new kq8(this, context, z ? 1 : 0, new zb7(nq8Var, (byte) 24));
                                    xyb.h(vxb.X5, null, kq8Var2);
                                    kq8Var2.c(new b00(this, kq8Var2, (byte) 9));
                                    kq8Var2.setShowNextButton(true);
                                    EditTextBoldCursor textView = kq8Var2.getTextView();
                                    textView.setImeOptions(textView.getImeOptions() | 5);
                                    textView.setOnEditorActionListener(new cg(this, kq8Var2, (byte) 3));
                                    textView.setOnKeyListener(new y6(kq8Var2, (byte) 5));
                                    kq8Var = kq8Var2;
                                } else {
                                    jq8 jq8Var = new jq8(this, context, z ? 1 : 0);
                                    jq8Var.e();
                                    xyb.h(vxb.X5, null, jq8Var);
                                    jq8Var.c(new b00(this, jq8Var, (byte) 8));
                                    kq8Var = jq8Var;
                                }
                            } else {
                                View tubVar = new tub(context);
                                xyb.h(vxb.X5, null, tubVar);
                                kq8Var = tubVar;
                            }
                        } else {
                            iq8 iq8Var = new iq8(this, context, z ? 1 : 0);
                            iq8Var.e();
                            xyb.h(vxb.X5, null, iq8Var);
                            iq8Var.c(new b00(this, iq8Var, (byte) 7));
                            kq8Var = iq8Var;
                        }
                    } else {
                        View pubVar = new pub(context);
                        xyb.h(vxb.X5, null, pubVar);
                        kq8Var = pubVar;
                    }
                } else {
                    kq8Var = new fvb(context);
                }
            } else {
                kq8Var = new wla(context, (ms9) null);
            }
        } else {
            View tl5Var = new tl5(this.c, vxb.F6, 21, 15, false, null);
            xyb.h(vxb.X5, null, tl5Var);
            kq8Var = tl5Var;
        }
        return a37.h(kq8Var, kq8Var, -1, -2);
    }

    @Override
    public final void y(bh9 bh9Var) {
        boolean z;
        int i;
        int i2;
        int i3;
        nq8 nq8Var = this.d;
        boolean z2 = nq8Var.e0;
        int i4 = bh9Var.f;
        View view = bh9Var.a;
        float f = 0.6f;
        CharSequence charSequence = "";
        float f2 = 1.0f;
        if (i4 == 4) {
            qq8 qq8Var = (qq8) view;
            qq8Var.setTag(1);
            a00 a00Var = qq8Var.d;
            CharSequence charSequence2 = nq8Var.F;
            if (charSequence2 != null) {
                charSequence = charSequence2;
            }
            if (z2) {
                i3 = 2131743609;
            } else {
                i3 = 2131746090;
            }
            qq8Var.o(charSequence, fi6.M0(i3, null), false);
            qq8Var.setTag(null);
            qq8Var.setEnabled(!nq8Var.J);
            a00Var.setEnabled(!nq8Var.J);
            int i5 = vxb.A6;
            if (!nq8Var.J) {
                f = 1.0f;
            }
            xyb.Y(a00Var, xyb.K(f, i5), nq8Var.getResourceProvider());
            nq8Var.u0(bh9Var.b(), view);
        } else if (i4 == 5) {
            int b = bh9Var.b();
            qq8 qq8Var2 = (qq8) view;
            qq8Var2.setTag(1);
            a00 a00Var2 = qq8Var2.d;
            int i6 = b - nq8Var.o0;
            if (nq8Var.J && i6 < nq8Var.y) {
                z = false;
            } else {
                z = true;
            }
            a00Var2.setEnabled(z);
            int i7 = vxb.A6;
            if (z) {
                f = 1.0f;
            }
            xyb.Y(a00Var2, xyb.K(f, i7), nq8Var.getResourceProvider());
            CharSequence charSequence3 = nq8Var.w[i6];
            if (z2) {
                i = 2131743611;
            } else {
                i = 2131747416;
            }
            qq8Var2.o(charSequence3, fi6.M0(i, null), true);
            qq8Var2.setTag(null);
            ImageView imageView = qq8Var2.f;
            if (imageView != null) {
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
            }
            ImageView imageView2 = qq8Var2.h;
            if (imageView2 != null) {
                if (!z) {
                    f2 = 0.45f;
                }
                imageView2.setAlpha(f2);
            }
            if (!nq8Var.g0 && nq8Var.h0 == b) {
                EditTextBoldCursor textView = qq8Var2.getTextView();
                textView.requestFocus();
                bm.H3(textView);
                nq8Var.g0 = false;
                nq8Var.h0 = -1;
            }
            nq8Var.u0(b, view);
        } else if (i4 == 7) {
            qq8 qq8Var3 = (qq8) view;
            qq8Var3.setTag(1);
            CharSequence charSequence4 = nq8Var.G;
            if (charSequence4 != null) {
                charSequence = charSequence4;
            }
            qq8Var3.o(charSequence, fi6.M0(2131754467, null), false);
            qq8Var3.setTag(null);
            nq8Var.u0(bh9Var.b(), view);
        }
    }

    @Override
    public final void z(bh9 bh9Var) {
        int i = bh9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((qq8) bh9Var.a).getTextView();
            if (textView.isFocused()) {
                nq8 nq8Var = this.d;
                if (nq8Var.d0) {
                    uob uobVar = nq8Var.R;
                    if (uobVar != null) {
                        uobVar.f();
                    }
                    nq8Var.n0(true);
                }
                nq8Var.c0 = null;
                textView.clearFocus();
                bm.w1(textView);
            }
        }
    }
}
