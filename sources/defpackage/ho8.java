package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Switch;
public final class ho8 extends sd9 {
    public final Context c;
    public final jo8 d;

    public ho8(jo8 jo8Var, Context context) {
        this.d = jo8Var;
        this.c = context;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        int i;
        int b = ue9Var.b();
        jo8 jo8Var = this.d;
        if (b != jo8Var.j0 && b != jo8Var.v0 && b != jo8Var.w0) {
            if (jo8Var.J && b >= (i = jo8Var.o0) && b < jo8Var.E + i) {
                if (b - i < jo8Var.y) {
                    return false;
                }
            } else if (b != jo8Var.p0 && b != jo8Var.s0 && b != jo8Var.t0 && (jo8Var.O != 0 || b != jo8Var.u0)) {
                return false;
            }
            return true;
        }
        return !jo8Var.J;
    }

    @Override
    public final int b() {
        return this.d.y0;
    }

    @Override
    public final int d(int i) {
        jo8 jo8Var = this.d;
        if (i != jo8Var.i0 && i != jo8Var.n0 && i != jo8Var.r0) {
            if (i == jo8Var.m0) {
                return 1;
            }
            if (i != jo8Var.q0 && i != jo8Var.x0 && i != jo8Var.l0) {
                if (i == jo8Var.p0) {
                    return 3;
                }
                if (i == jo8Var.j0) {
                    return 4;
                }
                if (i == jo8Var.k0) {
                    return 7;
                }
                if (i != jo8Var.s0 && i != jo8Var.t0 && i != jo8Var.u0 && i != jo8Var.v0 && i != jo8Var.w0) {
                    return 5;
                }
                return 6;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        jo8 jo8Var = this.d;
        byte b = jo8Var.O;
        boolean z = jo8Var.e0;
        int i6 = ue9Var.f;
        View view = ue9Var.a;
        boolean z2 = true;
        if (i6 != 0) {
            boolean z3 = false;
            if (i6 != 6) {
                Context context = this.c;
                if (i6 != 2) {
                    if (i6 == 3) {
                        dsb dsbVar = (dsb) view;
                        dsbVar.g(-1, lvb.q6);
                        Drawable drawable = context.getResources().getDrawable(2131232583);
                        Drawable drawable2 = context.getResources().getDrawable(2131232584);
                        int i7 = lvb.N6;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        jwb.x(dsbVar, drawable, i7, null, mode);
                        jwb.x(dsbVar, drawable2, lvb.k7, null, mode);
                        qo2 qo2Var = new qo2(drawable, drawable2);
                        if (z) {
                            i5 = 2131743662;
                        } else {
                            i5 = 2131754464;
                        }
                        dsbVar.p(ag6.M0(i5, null), qo2Var, false);
                        return;
                    }
                    return;
                }
                tsb tsbVar = (tsb) view;
                tsbVar.setFixedSize(0);
                jwb.Z(tsbVar, context, 2131231236, lvb.b7);
                if (i == jo8Var.l0) {
                    tsbVar.setText(ag6.M0(2131754465, null));
                    return;
                } else if (i == jo8Var.x0) {
                    tsbVar.setFixedSize(12);
                    tsbVar.setText(null);
                    return;
                } else {
                    int i8 = jo8Var.n - jo8Var.E;
                    if (i8 <= 0) {
                        if (z) {
                            i4 = 2131743702;
                        } else {
                            i4 = 2131754462;
                        }
                        tsbVar.setText(ag6.M0(i4, null));
                        return;
                    } else if (z) {
                        tsbVar.setText(ag6.H(',', "TodoNewTaskInfo", i8));
                        return;
                    } else {
                        tsbVar.setText(ag6.a0("AddAnOptionInfo", null, 2131754463, ag6.G(i8, "Option", new Object[0])));
                        return;
                    }
                }
            }
            hsb hsbVar = (hsb) view;
            hsbVar.setEnabled(!jo8Var.J);
            Switch checkBox = hsbVar.getCheckBox();
            if (!jo8Var.J) {
                f = 1.0f;
            } else {
                f = 0.6f;
            }
            checkBox.setAlpha(f);
            if (i == jo8Var.v0) {
                hsbVar.f(ag6.M0(2131743687, null), jo8Var.I, true);
                hsbVar.e(null, true);
                return;
            } else if (i == jo8Var.w0) {
                hsbVar.f(ag6.M0(2131743686, null), jo8Var.K, false);
                hsbVar.e(null, true);
                return;
            } else if (i == jo8Var.s0) {
                String M0 = ag6.M0(2131746852, null);
                boolean z4 = jo8Var.H;
                if (jo8Var.t0 != -1 || jo8Var.u0 != -1) {
                    z3 = true;
                }
                hsbVar.f(M0, z4, z3);
                hsbVar.e(null, true);
                return;
            } else if (i == jo8Var.t0) {
                String M02 = ag6.M0(2131746840, null);
                boolean z5 = jo8Var.L;
                if (jo8Var.u0 != -1) {
                    z3 = true;
                }
                hsbVar.f(M02, z5, z3);
                hsbVar.e(null, true);
                return;
            } else if (i == jo8Var.u0) {
                hsbVar.f(ag6.M0(2131746838, null), jo8Var.M, false);
                if (b != 0) {
                    z2 = false;
                }
                hsbVar.e(null, z2);
                return;
            } else {
                return;
            }
        }
        pj5 pj5Var = (pj5) view;
        if (i == jo8Var.i0) {
            if (z) {
                if (jo8Var.A0 != null) {
                    i3 = 2131743668;
                } else {
                    i3 = 2131743648;
                }
            } else {
                i3 = 2131746839;
            }
            pj5Var.setText(ag6.M0(i3, null));
        } else if (i == jo8Var.n0) {
            if (b == 1) {
                pj5Var.setText(ag6.M0(2131746121, null));
                return;
            }
            if (z) {
                i2 = 2131743666;
            } else {
                i2 = 2131754231;
            }
            pj5Var.setText(ag6.M0(i2, null));
        } else if (i == jo8Var.r0) {
            pj5Var.setText(ag6.M0(2131745167, null));
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        go8 go8Var;
        jo8 jo8Var = this.d;
        boolean z = jo8Var.d0;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 6) {
                                if (i != 7) {
                                    go8 go8Var2 = new go8(this, context, z ? 1 : 0, new is7(jo8Var, (byte) 21));
                                    jwb.h(lvb.d6, null, go8Var2);
                                    go8Var2.c(new qz(this, go8Var2, (byte) 9));
                                    go8Var2.setShowNextButton(true);
                                    EditTextBoldCursor textView = go8Var2.getTextView();
                                    textView.setImeOptions(textView.getImeOptions() | 5);
                                    textView.setOnEditorActionListener(new qf(this, go8Var2, (byte) 3));
                                    textView.setOnKeyListener(new x6(go8Var2, (byte) 5));
                                    go8Var = go8Var2;
                                } else {
                                    fo8 fo8Var = new fo8(this, context, z ? 1 : 0);
                                    fo8Var.e();
                                    jwb.h(lvb.d6, null, fo8Var);
                                    fo8Var.c(new qz(this, fo8Var, (byte) 8));
                                    go8Var = fo8Var;
                                }
                            } else {
                                View hsbVar = new hsb(context);
                                jwb.h(lvb.d6, null, hsbVar);
                                go8Var = hsbVar;
                            }
                        } else {
                            eo8 eo8Var = new eo8(this, context, z ? 1 : 0);
                            eo8Var.e();
                            jwb.h(lvb.d6, null, eo8Var);
                            eo8Var.c(new qz(this, eo8Var, (byte) 7));
                            go8Var = eo8Var;
                        }
                    } else {
                        View dsbVar = new dsb(context);
                        jwb.h(lvb.d6, null, dsbVar);
                        go8Var = dsbVar;
                    }
                } else {
                    go8Var = new tsb(context);
                }
            } else {
                go8Var = new mja(context, (io9) null);
            }
        } else {
            View pj5Var = new pj5(this.c, lvb.L6, 21, 15, false, null);
            jwb.h(lvb.d6, null, pj5Var);
            go8Var = pj5Var;
        }
        return wx6.h(go8Var, go8Var, -1, -2);
    }

    @Override
    public final void y(ue9 ue9Var) {
        boolean z;
        int i;
        int i2;
        int i3;
        jo8 jo8Var = this.d;
        boolean z2 = jo8Var.e0;
        int i4 = ue9Var.f;
        View view = ue9Var.a;
        float f = 0.6f;
        CharSequence charSequence = "";
        float f2 = 1.0f;
        if (i4 == 4) {
            mo8 mo8Var = (mo8) view;
            mo8Var.setTag(1);
            pz pzVar = mo8Var.d;
            CharSequence charSequence2 = jo8Var.F;
            if (charSequence2 != null) {
                charSequence = charSequence2;
            }
            if (z2) {
                i3 = 2131743647;
            } else {
                i3 = 2131746122;
            }
            mo8Var.o(charSequence, ag6.M0(i3, null), false);
            mo8Var.setTag(null);
            mo8Var.setEnabled(!jo8Var.J);
            pzVar.setEnabled(!jo8Var.J);
            int i5 = lvb.G6;
            if (!jo8Var.J) {
                f = 1.0f;
            }
            jwb.Y(pzVar, jwb.K(f, i5), jo8Var.getResourceProvider());
            jo8Var.t0(ue9Var.b(), view);
        } else if (i4 == 5) {
            int b = ue9Var.b();
            mo8 mo8Var2 = (mo8) view;
            mo8Var2.setTag(1);
            pz pzVar2 = mo8Var2.d;
            int i6 = b - jo8Var.o0;
            if (jo8Var.J && i6 < jo8Var.y) {
                z = false;
            } else {
                z = true;
            }
            pzVar2.setEnabled(z);
            int i7 = lvb.G6;
            if (z) {
                f = 1.0f;
            }
            jwb.Y(pzVar2, jwb.K(f, i7), jo8Var.getResourceProvider());
            CharSequence charSequence3 = jo8Var.w[i6];
            if (z2) {
                i = 2131743649;
            } else {
                i = 2131747448;
            }
            mo8Var2.o(charSequence3, ag6.M0(i, null), true);
            mo8Var2.setTag(null);
            ImageView imageView = mo8Var2.f;
            if (imageView != null) {
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
            }
            ImageView imageView2 = mo8Var2.h;
            if (imageView2 != null) {
                if (!z) {
                    f2 = 0.45f;
                }
                imageView2.setAlpha(f2);
            }
            if (!jo8Var.g0 && jo8Var.h0 == b) {
                EditTextBoldCursor textView = mo8Var2.getTextView();
                textView.requestFocus();
                pl.G3(textView);
                jo8Var.g0 = false;
                jo8Var.h0 = -1;
            }
            jo8Var.t0(b, view);
        } else if (i4 == 7) {
            mo8 mo8Var3 = (mo8) view;
            mo8Var3.setTag(1);
            CharSequence charSequence4 = jo8Var.G;
            if (charSequence4 != null) {
                charSequence = charSequence4;
            }
            mo8Var3.o(charSequence, ag6.M0(2131754467, null), false);
            mo8Var3.setTag(null);
            jo8Var.t0(ue9Var.b(), view);
        }
    }

    @Override
    public final void z(ue9 ue9Var) {
        int i = ue9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((mo8) ue9Var.a).getTextView();
            if (textView.isFocused()) {
                jo8 jo8Var = this.d;
                if (jo8Var.d0) {
                    jmb jmbVar = jo8Var.R;
                    if (jmbVar != null) {
                        jmbVar.f();
                    }
                    jo8Var.m0(true);
                }
                jo8Var.c0 = null;
                textView.clearFocus();
                pl.v1(textView);
            }
        }
    }
}
