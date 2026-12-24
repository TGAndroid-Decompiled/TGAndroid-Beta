package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Switch;
public final class hs8 extends ai9 {
    public final Context c;
    public final js8 d;

    public hs8(js8 js8Var, Context context) {
        this.d = js8Var;
        this.c = context;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        int i;
        int b = cj9Var.b();
        js8 js8Var = this.d;
        if (b != js8Var.j0 && b != js8Var.v0 && b != js8Var.w0) {
            if (js8Var.J && b >= (i = js8Var.o0) && b < js8Var.E + i) {
                if (b - i < js8Var.y) {
                    return false;
                }
            } else if (b != js8Var.p0 && b != js8Var.s0 && b != js8Var.t0 && (js8Var.O != 0 || b != js8Var.u0)) {
                return false;
            }
            return true;
        }
        return !js8Var.J;
    }

    @Override
    public final int b() {
        return this.d.y0;
    }

    @Override
    public final int d(int i) {
        js8 js8Var = this.d;
        if (i != js8Var.i0 && i != js8Var.n0 && i != js8Var.r0) {
            if (i == js8Var.m0) {
                return 1;
            }
            if (i != js8Var.q0 && i != js8Var.x0 && i != js8Var.l0) {
                if (i == js8Var.p0) {
                    return 3;
                }
                if (i == js8Var.j0) {
                    return 4;
                }
                if (i == js8Var.k0) {
                    return 7;
                }
                if (i != js8Var.s0 && i != js8Var.t0 && i != js8Var.u0 && i != js8Var.v0 && i != js8Var.w0) {
                    return 5;
                }
                return 6;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        js8 js8Var = this.d;
        byte b = js8Var.O;
        boolean z = js8Var.e0;
        int i6 = cj9Var.f;
        View view = cj9Var.a;
        boolean z2 = true;
        if (i6 != 0) {
            boolean z3 = false;
            if (i6 != 6) {
                Context context = this.c;
                if (i6 != 2) {
                    if (i6 == 3) {
                        gxb gxbVar = (gxb) view;
                        gxbVar.g(-1, p0c.k6);
                        Drawable drawable = context.getResources().getDrawable(2131232589);
                        Drawable drawable2 = context.getResources().getDrawable(2131232590);
                        int i7 = p0c.H6;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        r1c.x(gxbVar, drawable, i7, null, mode);
                        r1c.x(gxbVar, drawable2, p0c.e7, null, mode);
                        jp2 jp2Var = new jp2(drawable, drawable2);
                        if (z) {
                            i5 = 2131743543;
                        } else {
                            i5 = 2131754464;
                        }
                        gxbVar.p(wi6.M0(i5, null), jp2Var, false);
                        return;
                    }
                    return;
                }
                wxb wxbVar = (wxb) view;
                wxbVar.setFixedSize(0);
                r1c.Z(wxbVar, context, 2131231238, p0c.V6);
                if (i == js8Var.l0) {
                    wxbVar.setText(wi6.M0(2131754465, null));
                    return;
                } else if (i == js8Var.x0) {
                    wxbVar.setFixedSize(12);
                    wxbVar.setText(null);
                    return;
                } else {
                    int i8 = js8Var.n - js8Var.E;
                    if (i8 <= 0) {
                        if (z) {
                            i4 = 2131743583;
                        } else {
                            i4 = 2131754462;
                        }
                        wxbVar.setText(wi6.M0(i4, null));
                        return;
                    } else if (z) {
                        wxbVar.setText(wi6.H(',', "TodoNewTaskInfo", i8));
                        return;
                    } else {
                        wxbVar.setText(wi6.a0("AddAnOptionInfo", null, 2131754463, wi6.G(i8, "Option", new Object[0])));
                        return;
                    }
                }
            }
            kxb kxbVar = (kxb) view;
            kxbVar.setEnabled(!js8Var.J);
            Switch checkBox = kxbVar.getCheckBox();
            if (!js8Var.J) {
                f = 1.0f;
            } else {
                f = 0.6f;
            }
            checkBox.setAlpha(f);
            if (i == js8Var.v0) {
                kxbVar.f(wi6.M0(2131743568, null), js8Var.I, true);
                kxbVar.e(null, true);
                return;
            } else if (i == js8Var.w0) {
                kxbVar.f(wi6.M0(2131743567, null), js8Var.K, false);
                kxbVar.e(null, true);
                return;
            } else if (i == js8Var.s0) {
                String M0 = wi6.M0(2131746770, null);
                boolean z4 = js8Var.H;
                if (js8Var.t0 != -1 || js8Var.u0 != -1) {
                    z3 = true;
                }
                kxbVar.f(M0, z4, z3);
                kxbVar.e(null, true);
                return;
            } else if (i == js8Var.t0) {
                String M02 = wi6.M0(2131746758, null);
                boolean z5 = js8Var.L;
                if (js8Var.u0 != -1) {
                    z3 = true;
                }
                kxbVar.f(M02, z5, z3);
                kxbVar.e(null, true);
                return;
            } else if (i == js8Var.u0) {
                kxbVar.f(wi6.M0(2131746756, null), js8Var.M, false);
                if (b != 0) {
                    z2 = false;
                }
                kxbVar.e(null, z2);
                return;
            } else {
                return;
            }
        }
        jm5 jm5Var = (jm5) view;
        if (i == js8Var.i0) {
            if (z) {
                if (js8Var.A0 != null) {
                    i3 = 2131743549;
                } else {
                    i3 = 2131743529;
                }
            } else {
                i3 = 2131746757;
            }
            jm5Var.setText(wi6.M0(i3, null));
        } else if (i == js8Var.n0) {
            if (b == 1) {
                jm5Var.setText(wi6.M0(2131746039, null));
                return;
            }
            if (z) {
                i2 = 2131743547;
            } else {
                i2 = 2131754231;
            }
            jm5Var.setText(wi6.M0(i2, null));
        } else if (i == js8Var.r0) {
            jm5Var.setText(wi6.M0(2131745079, null));
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        gs8 gs8Var;
        js8 js8Var = this.d;
        boolean z = js8Var.d0;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 6) {
                                if (i != 7) {
                                    gs8 gs8Var2 = new gs8(this, context, z ? 1 : 0, new v17(js8Var, (byte) 25));
                                    r1c.h(p0c.X5, null, gs8Var2);
                                    gs8Var2.c(new c00(this, gs8Var2, (byte) 9));
                                    gs8Var2.setShowNextButton(true);
                                    EditTextBoldCursor textView = gs8Var2.getTextView();
                                    textView.setImeOptions(textView.getImeOptions() | 5);
                                    textView.setOnEditorActionListener(new cg(this, gs8Var2, (byte) 3));
                                    textView.setOnKeyListener(new y6(gs8Var2, (byte) 5));
                                    gs8Var = gs8Var2;
                                } else {
                                    fs8 fs8Var = new fs8(this, context, z ? 1 : 0);
                                    fs8Var.e();
                                    r1c.h(p0c.X5, null, fs8Var);
                                    fs8Var.c(new c00(this, fs8Var, (byte) 8));
                                    gs8Var = fs8Var;
                                }
                            } else {
                                View kxbVar = new kxb(context);
                                r1c.h(p0c.X5, null, kxbVar);
                                gs8Var = kxbVar;
                            }
                        } else {
                            es8 es8Var = new es8(this, context, z ? 1 : 0);
                            es8Var.e();
                            r1c.h(p0c.X5, null, es8Var);
                            es8Var.c(new c00(this, es8Var, (byte) 7));
                            gs8Var = es8Var;
                        }
                    } else {
                        View gxbVar = new gxb(context);
                        r1c.h(p0c.X5, null, gxbVar);
                        gs8Var = gxbVar;
                    }
                } else {
                    gs8Var = new wxb(context);
                }
            } else {
                gs8Var = new aoa(context, (nu9) null);
            }
        } else {
            View jm5Var = new jm5(this.c, p0c.F6, 21, 15, false, null);
            r1c.h(p0c.X5, null, jm5Var);
            gs8Var = jm5Var;
        }
        return j47.h(gs8Var, gs8Var, -1, -2);
    }

    @Override
    public final void y(cj9 cj9Var) {
        boolean z;
        int i;
        int i2;
        int i3;
        js8 js8Var = this.d;
        boolean z2 = js8Var.e0;
        int i4 = cj9Var.f;
        View view = cj9Var.a;
        float f = 0.6f;
        CharSequence charSequence = "";
        float f2 = 1.0f;
        if (i4 == 4) {
            ms8 ms8Var = (ms8) view;
            ms8Var.setTag(1);
            b00 b00Var = ms8Var.d;
            CharSequence charSequence2 = js8Var.F;
            if (charSequence2 != null) {
                charSequence = charSequence2;
            }
            if (z2) {
                i3 = 2131743528;
            } else {
                i3 = 2131746040;
            }
            ms8Var.o(charSequence, wi6.M0(i3, null), false);
            ms8Var.setTag(null);
            ms8Var.setEnabled(!js8Var.J);
            b00Var.setEnabled(!js8Var.J);
            int i5 = p0c.A6;
            if (!js8Var.J) {
                f = 1.0f;
            }
            r1c.Y(b00Var, r1c.K(f, i5), js8Var.getResourceProvider());
            js8Var.u0(cj9Var.b(), view);
        } else if (i4 == 5) {
            int b = cj9Var.b();
            ms8 ms8Var2 = (ms8) view;
            ms8Var2.setTag(1);
            b00 b00Var2 = ms8Var2.d;
            int i6 = b - js8Var.o0;
            if (js8Var.J && i6 < js8Var.y) {
                z = false;
            } else {
                z = true;
            }
            b00Var2.setEnabled(z);
            int i7 = p0c.A6;
            if (z) {
                f = 1.0f;
            }
            r1c.Y(b00Var2, r1c.K(f, i7), js8Var.getResourceProvider());
            CharSequence charSequence3 = js8Var.w[i6];
            if (z2) {
                i = 2131743530;
            } else {
                i = 2131747367;
            }
            ms8Var2.o(charSequence3, wi6.M0(i, null), true);
            ms8Var2.setTag(null);
            ImageView imageView = ms8Var2.f;
            if (imageView != null) {
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
            }
            ImageView imageView2 = ms8Var2.h;
            if (imageView2 != null) {
                if (!z) {
                    f2 = 0.45f;
                }
                imageView2.setAlpha(f2);
            }
            if (!js8Var.g0 && js8Var.h0 == b) {
                EditTextBoldCursor textView = ms8Var2.getTextView();
                textView.requestFocus();
                bm.I3(textView);
                js8Var.g0 = false;
                js8Var.h0 = -1;
            }
            js8Var.u0(b, view);
        } else if (i4 == 7) {
            ms8 ms8Var3 = (ms8) view;
            ms8Var3.setTag(1);
            CharSequence charSequence4 = js8Var.G;
            if (charSequence4 != null) {
                charSequence = charSequence4;
            }
            ms8Var3.o(charSequence, wi6.M0(2131754467, null), false);
            ms8Var3.setTag(null);
            js8Var.u0(cj9Var.b(), view);
        }
    }

    @Override
    public final void z(cj9 cj9Var) {
        int i = cj9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((ms8) cj9Var.a).getTextView();
            if (textView.isFocused()) {
                js8 js8Var = this.d;
                if (js8Var.d0) {
                    nrb nrbVar = js8Var.R;
                    if (nrbVar != null) {
                        nrbVar.f();
                    }
                    js8Var.m0(true);
                }
                js8Var.c0 = null;
                textView.clearFocus();
                bm.x1(textView);
            }
        }
    }
}
