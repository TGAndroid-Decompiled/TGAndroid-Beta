package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class c8a extends sy0 {
    public final m08 k1;
    public final EditTextBoldCursor l1;
    public final TextView m1;
    public final xo n1;
    public final k61 o1;
    public final xo p1;
    public final wre q1;
    public final ImageView r1;
    public final ImageView s1;
    public final wk t1;
    public final wk u1;
    public final wk v1;
    public final wk w1;
    public wk x1;
    public int y1;

    public c8a(Context context, wue wueVar, int i, wk wkVar, li9 li9Var) {
        super(1, wueVar, context, true);
        boolean z;
        float f;
        this.a = i;
        this.R0 = true;
        this.y = true;
        us usVar = gg7.w1(i).r4;
        long max = Math.max(usVar.q.f(), 10000000L);
        xk xkVar = xk.b;
        this.v1 = wk.j(max, xkVar);
        this.w1 = wk.j(usVar.r.f(), xkVar);
        xk xkVar2 = xk.a;
        this.t1 = wk.h(usVar.o.f(), xkVar2);
        this.u1 = wk.h(usVar.p.f(), xkVar2);
        F(ave.b5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = dd8.j(context, 0);
        linearLayout.addView(j, g2i.t(-1, 56, 55, 0, 0, 0, 0));
        xo xoVar = new xo(context, false, false, false);
        this.n1 = xoVar;
        int i2 = ave.A6;
        bwe.U(xoVar, i2, null);
        xoVar.setTextSize(pm.M(20.0f));
        xoVar.setGravity(8388627);
        xoVar.setTypeface(pm.o());
        j.addView(xoVar, g2i.q(-1, -1, 1.0f, 119, 22, 0, 22, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, g2i.l(1.0f, -1, -2));
        m08 m08Var = new m08(context, null);
        this.k1 = m08Var;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.l1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(pm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(pm.M(42.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
        bwe.X(editTextBoldCursor, i2, null);
        editTextBoldCursor.requestFocus();
        m08Var.setLeftPadding(pm.M(28.0f));
        m08Var.e(editTextBoldCursor);
        if (wkVar != null && !wkVar.l()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        m08Var.b(1.0f, f, false);
        m08Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new au0(this, (byte) 18));
        m08Var.addView(editTextBoldCursor, g2i.e(-1, -2, 48));
        linearLayout2.addView(m08Var, g2i.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView = new ImageView(context);
        this.r1 = imageView;
        imageView.setImageResource(2131232791);
        m08Var.addView(imageView, g2i.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.s1 = imageView2;
        imageView2.setImageResource(2131231971);
        m08Var.addView(imageView2, g2i.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        xo xoVar2 = new xo(context, false, false, false);
        this.p1 = xoVar2;
        int i3 = ave.s6;
        bwe.U(xoVar2, i3, null);
        xoVar2.setTextSize(pm.M(13.0f));
        xoVar2.setGravity(5);
        m08Var.addView(xoVar2, g2i.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.m1 = textView;
        bwe.X(textView, i3, null);
        textView.setTextSize(1, 13.0f);
        linearLayout2.addView(textView, g2i.t(-1, -2, 55, 33, 4, 33, 0));
        wre wreVar = new wre(context);
        this.q1 = wreVar;
        wreVar.c.setLayoutParams(g2i.d(20, 20.0f, (rf6.a0 ? 5 : 3) | 48, 22.0f, 22.0f, 22.0f, 0.0f));
        wreVar.b(rf6.M0(2131745656, null), rf6.M0(2131745657, null), true, false);
        wreVar.setOnClickListener(new bo8(this, (byte) 29));
        linearLayout2.addView(wreVar, g2i.t(-1, -2, 55, 0, 16, 0, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(1);
        linearLayout.addView(linearLayout3, g2i.r(-1, -2, 80));
        k61 i4 = loa.i(24, wueVar, context, true);
        this.o1 = i4;
        i4.setOnClickListener(new su8(this, li9Var, (byte) 12));
        i4.i(rf6.M0(2131745680, null), false, true);
        linearLayout3.addView(i4, g2i.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        if (wkVar != null) {
            z0(wk.j(wkVar.b, wkVar.a), !wkVar.l(), true, false);
        } else {
            z0(wk.j(0L, xkVar2), false, true, false);
        }
        this.Q = linearLayout;
        editTextBoldCursor.addTextChangedListener(new ez4(this, (byte) 27));
    }

    @Override
    public final void show() {
        super.show();
        pm.i3(new d5a(this, (byte) 6), 50L);
    }

    public final wk y0() {
        if (this.x1.a == xk.b) {
            return this.w1;
        }
        return this.u1;
    }

    public final void z0(wk wkVar, boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        boolean z6;
        int i;
        int i2;
        wk wkVar2;
        boolean z7;
        float f;
        float f2;
        double d;
        boolean z8;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        wk wkVar3;
        xk xkVar = xk.b;
        xk xkVar2 = xk.a;
        wk wkVar4 = this.x1;
        int i3 = this.y1;
        this.y1 = 0;
        if (wkVar != null) {
            this.x1 = wkVar;
        } else {
            this.x1 = wk.j(0L, wkVar4.a);
            this.y1 |= 1;
        }
        long j = y0().b;
        wk wkVar5 = this.x1;
        if (j < wkVar5.b) {
            this.y1 |= 4;
        }
        if (!wkVar5.l()) {
            wk wkVar6 = this.x1;
            if (wkVar6.a == xkVar) {
                wkVar3 = this.v1;
            } else {
                wkVar3 = this.t1;
            }
            if (wkVar3.b > wkVar6.b) {
                this.y1 |= 2;
            }
        }
        if (!z2 && wkVar4.a == this.x1.a) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z2 && wkVar4.b == this.x1.b) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!z2 && i3 == this.y1) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (z6) {
            m08 m08Var = this.k1;
            if ((this.y1 & (-9)) == 0) {
                f11 = 0.0f;
            } else {
                f11 = 1.0f;
            }
            m08Var.a(f11);
        }
        if (z4) {
            ImageView imageView = this.s1;
            xo xoVar = this.n1;
            EditTextBoldCursor editTextBoldCursor = this.l1;
            i = 0;
            xk xkVar3 = this.x1.a;
            if (xkVar3 == xkVar2) {
                xoVar.c(rf6.M0(2131745651, null), z3, true);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(y0().a()).length())});
            } else if (xkVar3 == xkVar) {
                xoVar.c(rf6.M0(2131745650, null), z3, true);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(y0().a()).length() + 3)});
            }
            xg2 xg2Var = this.q1.c;
            if (this.x1.a == xkVar) {
                z8 = true;
            } else {
                z8 = false;
            }
            xg2Var.a(z8, z3);
            ImageView imageView2 = this.r1;
            if (z3) {
                ViewPropertyAnimator animate = imageView2.animate();
                if (this.x1.a == xkVar2) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f5);
                if (this.x1.a == xkVar2) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f6);
                if (this.x1.a == xkVar2) {
                    f7 = 1.0f;
                } else {
                    f7 = 0.0f;
                }
                scaleX.scaleY(f7).setDuration(180L).start();
                ViewPropertyAnimator animate2 = imageView.animate();
                if (this.x1.a == xkVar) {
                    f8 = 1.0f;
                } else {
                    f8 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f8);
                if (this.x1.a == xkVar) {
                    f9 = 1.0f;
                } else {
                    f9 = 0.0f;
                }
                ViewPropertyAnimator scaleX2 = alpha2.scaleX(f9);
                if (this.x1.a == xkVar) {
                    f10 = 1.0f;
                } else {
                    f10 = 0.0f;
                }
                scaleX2.scaleY(f10).setDuration(180L).start();
            } else {
                if (this.x1.a == xkVar2) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                imageView2.setAlpha(f3);
                if (this.x1.a == xkVar) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                imageView.setAlpha(f4);
            }
        } else {
            i = 0;
        }
        if (z4 || z6) {
            m08 m08Var2 = this.k1;
            int i4 = this.y1;
            if ((i4 & 4) != 0) {
                Object[] objArr = new Object[1];
                objArr[i] = y0().g();
                m08Var2.setText(rf6.a0(null, null, 2131745653, objArr));
            } else {
                int i5 = i4 & 2;
                wk wkVar7 = this.x1;
                if (i5 != 0) {
                    if (wkVar7.a == xkVar) {
                        wkVar2 = this.v1;
                    } else {
                        wkVar2 = this.t1;
                    }
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = wkVar2.g();
                    m08Var2.setText(rf6.a0(null, null, 2131745652, objArr2));
                } else {
                    if (wkVar7.a == xkVar2) {
                        i2 = 2131745655;
                    } else {
                        i2 = 2131745654;
                    }
                    m08Var2.setText(rf6.M0(i2, null));
                }
            }
        }
        if (z4 || z5 || z6) {
            k61 k61Var = this.o1;
            if (this.y1 == 0 && this.x1.b > 0) {
                z7 = 1;
            } else {
                z7 = i;
            }
            if (k61Var.h0 != z7) {
                k61Var.setEnabled(z7);
                k61Var.setClickable(z7);
                if (z3) {
                    ViewPropertyAnimator animate3 = k61Var.animate();
                    if (z7 != 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.6f;
                    }
                    qp8.t(animate3, f2, 180L);
                } else {
                    if (z7 != 0) {
                        f = 1.0f;
                    } else {
                        f = 0.6f;
                    }
                    k61Var.setAlpha(f);
                }
            }
        }
        if (z4 || z5) {
            us usVar = gg7.w1(this.a).r4;
            wk wkVar8 = this.x1;
            xk xkVar4 = wkVar8.a;
            if (xkVar4 == xkVar2) {
                this.m1.setText(pm.X2(rf6.G((int) wk.j((wkVar8.b * usVar.m.f()) / 1000, wkVar8.a).a(), "ResellGiftInfo", new Object[i])));
            } else if (xkVar4 == xkVar) {
                this.m1.setText(pm.X2(rf6.a0(null, null, 2131745660, wk.j((wkVar8.b * usVar.n.f()) / 1000, wkVar8.a).b())));
            }
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            xk xkVar5 = this.x1.a;
            int i6 = this.a;
            if (xkVar5 == xkVar) {
                d = gg7.w1(i6).r4.k.i;
            } else {
                d = gg7.w1(i6).r4.K3.i * 1.0E-5d;
            }
            wj0.h();
            sb.append(wj0.f("USD", 2, (long) (this.x1.c() * d * 100.0d), false));
            this.p1.c(sb, z3, true);
        }
        if (z && z5) {
            String b = this.x1.b();
            this.l1.setText(b);
            this.l1.setSelection(b.length());
        }
    }
}
