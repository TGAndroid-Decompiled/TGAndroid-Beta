package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Switch;
public final class qy8 extends no9 {
    public final Context c;
    public final sy8 d;

    public qy8(sy8 sy8Var, Context context) {
        this.d = sy8Var;
        this.c = context;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int i;
        int b = pp9Var.b();
        sy8 sy8Var = this.d;
        if (b != sy8Var.m0 && b != sy8Var.y0 && b != sy8Var.z0) {
            if (sy8Var.M && b >= (i = sy8Var.r0) && b < sy8Var.H + i) {
                if (b - i < sy8Var.y) {
                    return false;
                }
            } else if (b != sy8Var.s0 && b != sy8Var.v0 && b != sy8Var.w0 && (sy8Var.R != 0 || b != sy8Var.x0)) {
                return false;
            }
            return true;
        }
        return !sy8Var.M;
    }

    @Override
    public final int b() {
        return this.d.B0;
    }

    @Override
    public final int d(int i) {
        sy8 sy8Var = this.d;
        if (i != sy8Var.l0 && i != sy8Var.q0 && i != sy8Var.u0) {
            if (i == sy8Var.p0) {
                return 1;
            }
            if (i != sy8Var.t0 && i != sy8Var.A0 && i != sy8Var.o0) {
                if (i == sy8Var.s0) {
                    return 3;
                }
                if (i == sy8Var.m0) {
                    return 4;
                }
                if (i == sy8Var.n0) {
                    return 7;
                }
                if (i != sy8Var.v0 && i != sy8Var.w0 && i != sy8Var.x0 && i != sy8Var.y0 && i != sy8Var.z0) {
                    return 5;
                }
                return 6;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        sy8 sy8Var = this.d;
        byte b = sy8Var.R;
        boolean z = sy8Var.h0;
        int i6 = pp9Var.f;
        View view = pp9Var.a;
        boolean z2 = true;
        if (i6 != 0) {
            boolean z3 = false;
            if (i6 != 6) {
                Context context = this.c;
                if (i6 != 2) {
                    if (i6 == 3) {
                        hod hodVar = (hod) view;
                        hodVar.g(-1, ord.k6);
                        Drawable drawable = context.getResources().getDrawable(2131232590);
                        Drawable drawable2 = context.getResources().getDrawable(2131232591);
                        int i7 = ord.H6;
                        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                        qsd.x(hodVar, drawable, i7, null, mode);
                        qsd.x(hodVar, drawable2, ord.e7, null, mode);
                        kr2 kr2Var = new kr2(drawable, drawable2);
                        if (z) {
                            i5 = 2131743515;
                        } else {
                            i5 = 2131754464;
                        }
                        hodVar.p(qo6.M0(i5, null), kr2Var, false);
                        return;
                    }
                    return;
                }
                xod xodVar = (xod) view;
                xodVar.setFixedSize(0);
                qsd.Z(xodVar, context, 2131231239, ord.V6);
                if (i == sy8Var.o0) {
                    xodVar.setText(qo6.M0(2131754465, null));
                    return;
                } else if (i == sy8Var.A0) {
                    xodVar.setFixedSize(12);
                    xodVar.setText(null);
                    return;
                } else {
                    int i8 = sy8Var.n - sy8Var.H;
                    if (i8 <= 0) {
                        if (z) {
                            i4 = 2131743555;
                        } else {
                            i4 = 2131754462;
                        }
                        xodVar.setText(qo6.M0(i4, null));
                        return;
                    } else if (z) {
                        xodVar.setText(qo6.H(',', "TodoNewTaskInfo", i8));
                        return;
                    } else {
                        xodVar.setText(qo6.a0("AddAnOptionInfo", null, 2131754463, qo6.G(i8, "Option", new Object[0])));
                        return;
                    }
                }
            }
            lod lodVar = (lod) view;
            lodVar.setEnabled(!sy8Var.M);
            Switch checkBox = lodVar.getCheckBox();
            if (!sy8Var.M) {
                f = 1.0f;
            } else {
                f = 0.6f;
            }
            checkBox.setAlpha(f);
            if (i == sy8Var.y0) {
                lodVar.f(qo6.M0(2131743540, null), sy8Var.L, true);
                lodVar.e(null, true);
                return;
            } else if (i == sy8Var.z0) {
                lodVar.f(qo6.M0(2131743539, null), sy8Var.N, false);
                lodVar.e(null, true);
                return;
            } else if (i == sy8Var.v0) {
                String M0 = qo6.M0(2131746742, null);
                boolean z4 = sy8Var.K;
                if (sy8Var.w0 != -1 || sy8Var.x0 != -1) {
                    z3 = true;
                }
                lodVar.f(M0, z4, z3);
                lodVar.e(null, true);
                return;
            } else if (i == sy8Var.w0) {
                String M02 = qo6.M0(2131746730, null);
                boolean z5 = sy8Var.O;
                if (sy8Var.x0 != -1) {
                    z3 = true;
                }
                lodVar.f(M02, z5, z3);
                lodVar.e(null, true);
                return;
            } else if (i == sy8Var.x0) {
                lodVar.f(qo6.M0(2131746728, null), sy8Var.P, false);
                if (b != 0) {
                    z2 = false;
                }
                lodVar.e(null, z2);
                return;
            } else {
                return;
            }
        }
        or5 or5Var = (or5) view;
        if (i == sy8Var.l0) {
            if (z) {
                if (sy8Var.D0 != null) {
                    i3 = 2131743521;
                } else {
                    i3 = 2131743501;
                }
            } else {
                i3 = 2131746729;
            }
            or5Var.setText(qo6.M0(i3, null));
        } else if (i == sy8Var.q0) {
            if (b == 1) {
                or5Var.setText(qo6.M0(2131746011, null));
                return;
            }
            if (z) {
                i2 = 2131743519;
            } else {
                i2 = 2131754199;
            }
            or5Var.setText(qo6.M0(i2, null));
        } else if (i == sy8Var.u0) {
            or5Var.setText(qo6.M0(2131745051, null));
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        py8 py8Var;
        sy8 sy8Var = this.d;
        boolean z = sy8Var.g0;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 6) {
                                if (i != 7) {
                                    py8 py8Var2 = new py8(this, context, z ? 1 : 0, new pw6(sy8Var, (byte) 27));
                                    qsd.h(ord.X5, null, py8Var2);
                                    py8Var2.d(new f10(this, py8Var2, (byte) 9));
                                    py8Var2.setShowNextButton(true);
                                    EditTextBoldCursor textView = py8Var2.getTextView();
                                    textView.setImeOptions(textView.getImeOptions() | 5);
                                    textView.setOnEditorActionListener(new ch(this, py8Var2, (byte) 3));
                                    textView.setOnKeyListener(new y6(py8Var2, (byte) 5));
                                    py8Var = py8Var2;
                                } else {
                                    oy8 oy8Var = new oy8(this, context, z ? 1 : 0);
                                    oy8Var.e();
                                    qsd.h(ord.X5, null, oy8Var);
                                    oy8Var.d(new f10(this, oy8Var, (byte) 8));
                                    py8Var = oy8Var;
                                }
                            } else {
                                View lodVar = new lod(context);
                                qsd.h(ord.X5, null, lodVar);
                                py8Var = lodVar;
                            }
                        } else {
                            ny8 ny8Var = new ny8(this, context, z ? 1 : 0);
                            ny8Var.e();
                            qsd.h(ord.X5, null, ny8Var);
                            ny8Var.d(new f10(this, ny8Var, (byte) 7));
                            py8Var = ny8Var;
                        }
                    } else {
                        View hodVar = new hod(context);
                        qsd.h(ord.X5, null, hodVar);
                        py8Var = hodVar;
                    }
                } else {
                    py8Var = new xod(context);
                }
            } else {
                py8Var = new iva(context, (de9) null);
            }
        } else {
            View or5Var = new or5(this.c, ord.F6, 21, 15, false, null);
            qsd.h(ord.X5, null, or5Var);
            py8Var = or5Var;
        }
        return qz6.h(py8Var, py8Var, -1, -2);
    }

    @Override
    public final void y(pp9 pp9Var) {
        boolean z;
        int i;
        int i2;
        int i3;
        sy8 sy8Var = this.d;
        boolean z2 = sy8Var.h0;
        int i4 = pp9Var.f;
        View view = pp9Var.a;
        float f = 0.6f;
        CharSequence charSequence = "";
        float f2 = 1.0f;
        if (i4 == 4) {
            vy8 vy8Var = (vy8) view;
            vy8Var.setTag(1);
            e10 e10Var = vy8Var.d;
            CharSequence charSequence2 = sy8Var.I;
            if (charSequence2 != null) {
                charSequence = charSequence2;
            }
            if (z2) {
                i3 = 2131743500;
            } else {
                i3 = 2131746012;
            }
            vy8Var.o(charSequence, qo6.M0(i3, null), false);
            vy8Var.setTag(null);
            vy8Var.setEnabled(!sy8Var.M);
            e10Var.setEnabled(!sy8Var.M);
            int i5 = ord.A6;
            if (!sy8Var.M) {
                f = 1.0f;
            }
            qsd.Y(e10Var, qsd.K(f, i5), sy8Var.getResourceProvider());
            sy8Var.B0(pp9Var.b(), view);
        } else if (i4 == 5) {
            int b = pp9Var.b();
            vy8 vy8Var2 = (vy8) view;
            vy8Var2.setTag(1);
            e10 e10Var2 = vy8Var2.d;
            int i6 = b - sy8Var.r0;
            if (sy8Var.M && i6 < sy8Var.y) {
                z = false;
            } else {
                z = true;
            }
            e10Var2.setEnabled(z);
            int i7 = ord.A6;
            if (z) {
                f = 1.0f;
            }
            qsd.Y(e10Var2, qsd.K(f, i7), sy8Var.getResourceProvider());
            CharSequence charSequence3 = sy8Var.w[i6];
            if (z2) {
                i = 2131743502;
            } else {
                i = 2131747339;
            }
            vy8Var2.o(charSequence3, qo6.M0(i, null), true);
            vy8Var2.setTag(null);
            ImageView imageView = vy8Var2.f;
            if (imageView != null) {
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
            }
            ImageView imageView2 = vy8Var2.h;
            if (imageView2 != null) {
                if (!z) {
                    f2 = 0.45f;
                }
                imageView2.setAlpha(f2);
            }
            if (!sy8Var.j0 && sy8Var.k0 == b) {
                EditTextBoldCursor textView = vy8Var2.getTextView();
                textView.requestFocus();
                an.J3(textView);
                sy8Var.j0 = false;
                sy8Var.k0 = -1;
            }
            sy8Var.B0(b, view);
        } else if (i4 == 7) {
            vy8 vy8Var3 = (vy8) view;
            vy8Var3.setTag(1);
            CharSequence charSequence4 = sy8Var.J;
            if (charSequence4 != null) {
                charSequence = charSequence4;
            }
            vy8Var3.o(charSequence, qo6.M0(2131754467, null), false);
            vy8Var3.setTag(null);
            sy8Var.B0(pp9Var.b(), view);
        }
    }

    @Override
    public final void z(pp9 pp9Var) {
        int i = pp9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((vy8) pp9Var.a).getTextView();
            if (textView.isFocused()) {
                sy8 sy8Var = this.d;
                if (sy8Var.g0) {
                    czb czbVar = sy8Var.U;
                    if (czbVar != null) {
                        czbVar.f();
                    }
                    sy8Var.u0(true);
                }
                sy8Var.f0 = null;
                textView.clearFocus();
                an.x1(textView);
            }
        }
    }
}
