package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Switch;
public final class km8 extends tb9 {
    public final Context c;
    public final mm8 d;

    public km8(mm8 mm8Var, Context context) {
        this.d = mm8Var;
        this.c = context;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        int i;
        int b = zc9Var.b();
        mm8 mm8Var = this.d;
        if (b != mm8Var.j0 && b != mm8Var.v0 && b != mm8Var.w0) {
            if (mm8Var.J && b >= (i = mm8Var.o0) && b < mm8Var.E + i) {
                if (b - i < mm8Var.y) {
                    return false;
                }
            } else if (b != mm8Var.p0 && b != mm8Var.s0 && b != mm8Var.t0 && (mm8Var.O != 0 || b != mm8Var.u0)) {
                return false;
            }
            return true;
        }
        return !mm8Var.J;
    }

    @Override
    public final int b() {
        return this.d.y0;
    }

    @Override
    public final int d(int i) {
        mm8 mm8Var = this.d;
        if (i != mm8Var.i0 && i != mm8Var.n0 && i != mm8Var.r0) {
            if (i == mm8Var.m0) {
                return 1;
            }
            if (i != mm8Var.q0 && i != mm8Var.x0 && i != mm8Var.l0) {
                if (i == mm8Var.p0) {
                    return 3;
                }
                if (i == mm8Var.j0) {
                    return 4;
                }
                if (i == mm8Var.k0) {
                    return 7;
                }
                if (i != mm8Var.s0 && i != mm8Var.t0 && i != mm8Var.u0 && i != mm8Var.v0 && i != mm8Var.w0) {
                    return 5;
                }
                return 6;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        mm8 mm8Var = this.d;
        byte b = mm8Var.O;
        boolean z = mm8Var.e0;
        int i6 = zc9Var.f;
        View view = zc9Var.a;
        boolean z2 = true;
        if (i6 != 0) {
            boolean z3 = false;
            if (i6 != 6) {
                Context context = this.c;
                if (i6 != 2) {
                    if (i6 == 3) {
                        xpb xpbVar = (xpb) view;
                        xpbVar.g(-1, etb.q6);
                        Drawable drawable = context.getResources().getDrawable(2131232579);
                        Drawable drawable2 = context.getResources().getDrawable(2131232580);
                        int i7 = etb.N6;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        cub.x(xpbVar, drawable, i7, null, mode);
                        cub.x(xpbVar, drawable2, etb.k7, null, mode);
                        co2 co2Var = new co2(drawable, drawable2);
                        if (z) {
                            i5 = 2131743711;
                        } else {
                            i5 = 2131754464;
                        }
                        xpbVar.p(ue6.M0(i5, null), co2Var, false);
                        return;
                    }
                    return;
                }
                nqb nqbVar = (nqb) view;
                nqbVar.setFixedSize(0);
                cub.Z(nqbVar, context, 2131231236, etb.b7);
                if (i == mm8Var.l0) {
                    nqbVar.setText(ue6.M0(2131754465, null));
                    return;
                } else if (i == mm8Var.x0) {
                    nqbVar.setFixedSize(12);
                    nqbVar.setText(null);
                    return;
                } else {
                    int i8 = mm8Var.n - mm8Var.E;
                    if (i8 <= 0) {
                        if (z) {
                            i4 = 2131743751;
                        } else {
                            i4 = 2131754462;
                        }
                        nqbVar.setText(ue6.M0(i4, null));
                        return;
                    } else if (z) {
                        nqbVar.setText(ue6.H(',', "TodoNewTaskInfo", i8));
                        return;
                    } else {
                        nqbVar.setText(ue6.a0("AddAnOptionInfo", null, 2131754463, ue6.G(i8, "Option", new Object[0])));
                        return;
                    }
                }
            }
            bqb bqbVar = (bqb) view;
            bqbVar.setEnabled(!mm8Var.J);
            Switch checkBox = bqbVar.getCheckBox();
            if (!mm8Var.J) {
                f = 1.0f;
            } else {
                f = 0.6f;
            }
            checkBox.setAlpha(f);
            if (i == mm8Var.v0) {
                bqbVar.f(ue6.M0(2131743736, null), mm8Var.I, true);
                bqbVar.e(null, true);
                return;
            } else if (i == mm8Var.w0) {
                bqbVar.f(ue6.M0(2131743735, null), mm8Var.K, false);
                bqbVar.e(null, true);
                return;
            } else if (i == mm8Var.s0) {
                String M0 = ue6.M0(2131746895, null);
                boolean z4 = mm8Var.H;
                if (mm8Var.t0 != -1 || mm8Var.u0 != -1) {
                    z3 = true;
                }
                bqbVar.f(M0, z4, z3);
                bqbVar.e(null, true);
                return;
            } else if (i == mm8Var.t0) {
                String M02 = ue6.M0(2131746883, null);
                boolean z5 = mm8Var.L;
                if (mm8Var.u0 != -1) {
                    z3 = true;
                }
                bqbVar.f(M02, z5, z3);
                bqbVar.e(null, true);
                return;
            } else if (i == mm8Var.u0) {
                bqbVar.f(ue6.M0(2131746881, null), mm8Var.M, false);
                if (b != 0) {
                    z2 = false;
                }
                bqbVar.e(null, z2);
                return;
            } else {
                return;
            }
        }
        li5 li5Var = (li5) view;
        if (i == mm8Var.i0) {
            if (z) {
                if (mm8Var.A0 != null) {
                    i3 = 2131743717;
                } else {
                    i3 = 2131743697;
                }
            } else {
                i3 = 2131746882;
            }
            li5Var.setText(ue6.M0(i3, null));
        } else if (i == mm8Var.n0) {
            if (b == 1) {
                li5Var.setText(ue6.M0(2131746164, null));
                return;
            }
            if (z) {
                i2 = 2131743715;
            } else {
                i2 = 2131754231;
            }
            li5Var.setText(ue6.M0(i2, null));
        } else if (i == mm8Var.r0) {
            li5Var.setText(ue6.M0(2131745213, null));
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        jm8 jm8Var;
        mm8 mm8Var = this.d;
        boolean z = mm8Var.d0;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 6) {
                                if (i != 7) {
                                    jm8 jm8Var2 = new jm8(this, context, z ? 1 : 0, new yu7(mm8Var, (byte) 20));
                                    cub.h(etb.d6, null, jm8Var2);
                                    jm8Var2.c(new cz(this, jm8Var2, (byte) 9));
                                    jm8Var2.setShowNextButton(true);
                                    EditTextBoldCursor textView = jm8Var2.getTextView();
                                    textView.setImeOptions(textView.getImeOptions() | 5);
                                    textView.setOnEditorActionListener(new gf(this, jm8Var2, (byte) 3));
                                    textView.setOnKeyListener(new w6(jm8Var2, (byte) 5));
                                    jm8Var = jm8Var2;
                                } else {
                                    im8 im8Var = new im8(this, context, z ? 1 : 0);
                                    im8Var.e();
                                    cub.h(etb.d6, null, im8Var);
                                    im8Var.c(new cz(this, im8Var, (byte) 8));
                                    jm8Var = im8Var;
                                }
                            } else {
                                View bqbVar = new bqb(context);
                                cub.h(etb.d6, null, bqbVar);
                                jm8Var = bqbVar;
                            }
                        } else {
                            hm8 hm8Var = new hm8(this, context, z ? 1 : 0);
                            hm8Var.e();
                            cub.h(etb.d6, null, hm8Var);
                            hm8Var.c(new cz(this, hm8Var, (byte) 7));
                            jm8Var = hm8Var;
                        }
                    } else {
                        View xpbVar = new xpb(context);
                        cub.h(etb.d6, null, xpbVar);
                        jm8Var = xpbVar;
                    }
                } else {
                    jm8Var = new nqb(context);
                }
            } else {
                jm8Var = new pha(context, (nm9) null);
            }
        } else {
            View li5Var = new li5(this.c, etb.L6, 21, 15, false, null);
            cub.h(etb.d6, null, li5Var);
            jm8Var = li5Var;
        }
        return rw6.h(jm8Var, jm8Var, -1, -2);
    }

    @Override
    public final void y(zc9 zc9Var) {
        boolean z;
        int i;
        int i2;
        int i3;
        mm8 mm8Var = this.d;
        boolean z2 = mm8Var.e0;
        int i4 = zc9Var.f;
        View view = zc9Var.a;
        float f = 0.6f;
        CharSequence charSequence = "";
        float f2 = 1.0f;
        if (i4 == 4) {
            pm8 pm8Var = (pm8) view;
            pm8Var.setTag(1);
            bz bzVar = pm8Var.d;
            CharSequence charSequence2 = mm8Var.F;
            if (charSequence2 != null) {
                charSequence = charSequence2;
            }
            if (z2) {
                i3 = 2131743696;
            } else {
                i3 = 2131746165;
            }
            pm8Var.o(charSequence, ue6.M0(i3, null), false);
            pm8Var.setTag(null);
            pm8Var.setEnabled(!mm8Var.J);
            bzVar.setEnabled(!mm8Var.J);
            int i5 = etb.G6;
            if (!mm8Var.J) {
                f = 1.0f;
            }
            cub.Y(bzVar, cub.K(f, i5), mm8Var.getResourceProvider());
            mm8Var.t0(zc9Var.b(), view);
        } else if (i4 == 5) {
            int b = zc9Var.b();
            pm8 pm8Var2 = (pm8) view;
            pm8Var2.setTag(1);
            bz bzVar2 = pm8Var2.d;
            int i6 = b - mm8Var.o0;
            if (mm8Var.J && i6 < mm8Var.y) {
                z = false;
            } else {
                z = true;
            }
            bzVar2.setEnabled(z);
            int i7 = etb.G6;
            if (z) {
                f = 1.0f;
            }
            cub.Y(bzVar2, cub.K(f, i7), mm8Var.getResourceProvider());
            CharSequence charSequence3 = mm8Var.w[i6];
            if (z2) {
                i = 2131743698;
            } else {
                i = 2131747491;
            }
            pm8Var2.o(charSequence3, ue6.M0(i, null), true);
            pm8Var2.setTag(null);
            ImageView imageView = pm8Var2.f;
            if (imageView != null) {
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
            }
            ImageView imageView2 = pm8Var2.h;
            if (imageView2 != null) {
                if (!z) {
                    f2 = 0.45f;
                }
                imageView2.setAlpha(f2);
            }
            if (!mm8Var.g0 && mm8Var.h0 == b) {
                EditTextBoldCursor textView = pm8Var2.getTextView();
                textView.requestFocus();
                gl.F3(textView);
                mm8Var.g0 = false;
                mm8Var.h0 = -1;
            }
            mm8Var.t0(b, view);
        } else if (i4 == 7) {
            pm8 pm8Var3 = (pm8) view;
            pm8Var3.setTag(1);
            CharSequence charSequence4 = mm8Var.G;
            if (charSequence4 != null) {
                charSequence = charSequence4;
            }
            pm8Var3.o(charSequence, ue6.M0(2131754467, null), false);
            pm8Var3.setTag(null);
            mm8Var.t0(zc9Var.b(), view);
        }
    }

    @Override
    public final void z(zc9 zc9Var) {
        int i = zc9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((pm8) zc9Var.a).getTextView();
            if (textView.isFocused()) {
                mm8 mm8Var = this.d;
                if (mm8Var.d0) {
                    dkb dkbVar = mm8Var.R;
                    if (dkbVar != null) {
                        dkbVar.f();
                    }
                    mm8Var.m0(true);
                }
                mm8Var.c0 = null;
                textView.clearFocus();
                gl.u1(textView);
            }
        }
    }
}
