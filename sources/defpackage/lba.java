package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class lba extends qy0 {
    public final x08 h1;
    public final EditTextBoldCursor i1;
    public final TextView j1;
    public final ao k1;
    public final g61 l1;
    public final ao m1;
    public final psb n1;
    public final ImageView o1;
    public final ImageView p1;
    public final ck q1;
    public final ck r1;
    public final ck s1;
    public final ck t1;
    public ck u1;
    public int v1;

    public lba(Context context, nvb nvbVar, int i, ck ckVar, iy9 iy9Var) {
        super(1, nvbVar, context, true);
        boolean z;
        float f;
        this.a = i;
        this.O0 = true;
        this.y = true;
        yr yrVar = qh7.s1(i).n4;
        long max = Math.max(yrVar.q.f(), 10000000L);
        dk dkVar = dk.b;
        this.s1 = ck.j(max, dkVar);
        this.t1 = ck.j(yrVar.r.f(), dkVar);
        dk dkVar2 = dk.a;
        this.q1 = ck.h(yrVar.o.f(), dkVar2);
        this.r1 = ck.h(yrVar.p.f(), dkVar2);
        H(svb.h5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = to9.j(context, 0);
        linearLayout.addView(j, n0f.t(-1, 56, 55, 0, 0, 0, 0));
        ao aoVar = new ao(context, false, false, false);
        this.k1 = aoVar;
        int i2 = svb.G6;
        qwb.U(aoVar, i2, null);
        aoVar.setTextSize(ul.M(20.0f));
        aoVar.setGravity(8388627);
        aoVar.setTypeface(ul.o());
        j.addView(aoVar, n0f.q(-1, -1, 1.0f, 119, 22, 0, 22, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, n0f.l(1.0f, -1, -2));
        x08 x08Var = new x08(context, null);
        this.h1 = x08Var;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.i1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(ul.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(ul.M(42.0f), ul.M(16.0f), ul.M(16.0f), ul.M(16.0f));
        qwb.X(editTextBoldCursor, i2, null);
        editTextBoldCursor.requestFocus();
        x08Var.setLeftPadding(ul.M(28.0f));
        x08Var.e(editTextBoldCursor);
        if (ckVar != null && !ckVar.l()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        x08Var.b(1.0f, f, false);
        x08Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new xt0(this, (byte) 18));
        x08Var.addView(editTextBoldCursor, n0f.e(-1, -2, 48));
        linearLayout2.addView(x08Var, n0f.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView = new ImageView(context);
        this.o1 = imageView;
        imageView.setImageResource(2131232783);
        x08Var.addView(imageView, n0f.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.p1 = imageView2;
        imageView2.setImageResource(2131231964);
        x08Var.addView(imageView2, n0f.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        ao aoVar2 = new ao(context, false, false, false);
        this.m1 = aoVar2;
        int i3 = svb.y6;
        qwb.U(aoVar2, i3, null);
        aoVar2.setTextSize(ul.M(13.0f));
        aoVar2.setGravity(5);
        x08Var.addView(aoVar2, n0f.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.j1 = textView;
        qwb.X(textView, i3, null);
        textView.setTextSize(1, 13.0f);
        linearLayout2.addView(textView, n0f.t(-1, -2, 55, 33, 4, 33, 0));
        psb psbVar = new psb(context);
        this.n1 = psbVar;
        psbVar.c.setLayoutParams(n0f.d(20, 20.0f, (fg6.a0 ? 5 : 3) | 48, 22.0f, 22.0f, 22.0f, 0.0f));
        psbVar.b(fg6.M0(2131745800, null), fg6.M0(2131745801, null), true, false);
        psbVar.setOnClickListener(new gu8(this, (byte) 23));
        linearLayout2.addView(psbVar, n0f.t(-1, -2, 55, 0, 16, 0, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(1);
        linearLayout.addView(linearLayout3, n0f.r(-1, -2, 80));
        g61 i4 = pvb.i(24, nvbVar, context, true);
        this.l1 = i4;
        i4.setOnClickListener(new x39(this, iy9Var, (byte) 12));
        i4.i(fg6.M0(2131745824, null), false, true);
        linearLayout3.addView(i4, n0f.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        if (ckVar != null) {
            z0(ck.j(ckVar.b, ckVar.a), !ckVar.l(), true, false);
        } else {
            z0(ck.j(0L, dkVar2), false, true, false);
        }
        this.N = linearLayout;
        editTextBoldCursor.addTextChangedListener(new fm6(this, (byte) 13));
    }

    @Override
    public final void show() {
        super.show();
        ul.f3(new lx9(this, (byte) 21), 50L);
    }

    public final ck y0() {
        if (this.u1.a == dk.b) {
            return this.t1;
        }
        return this.r1;
    }

    public final void z0(ck ckVar, boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        boolean z6;
        int i;
        int i2;
        ck ckVar2;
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
        ck ckVar3;
        dk dkVar = dk.b;
        dk dkVar2 = dk.a;
        ck ckVar4 = this.u1;
        int i3 = this.v1;
        this.v1 = 0;
        if (ckVar != null) {
            this.u1 = ckVar;
        } else {
            this.u1 = ck.j(0L, ckVar4.a);
            this.v1 |= 1;
        }
        long j = y0().b;
        ck ckVar5 = this.u1;
        if (j < ckVar5.b) {
            this.v1 |= 4;
        }
        if (!ckVar5.l()) {
            ck ckVar6 = this.u1;
            if (ckVar6.a == dkVar) {
                ckVar3 = this.s1;
            } else {
                ckVar3 = this.q1;
            }
            if (ckVar3.b > ckVar6.b) {
                this.v1 |= 2;
            }
        }
        if (!z2 && ckVar4.a == this.u1.a) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z2 && ckVar4.b == this.u1.b) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!z2 && i3 == this.v1) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (z6) {
            x08 x08Var = this.h1;
            if ((this.v1 & (-9)) == 0) {
                f11 = 0.0f;
            } else {
                f11 = 1.0f;
            }
            x08Var.a(f11);
        }
        if (z4) {
            ImageView imageView = this.p1;
            ao aoVar = this.k1;
            EditTextBoldCursor editTextBoldCursor = this.i1;
            i = 0;
            dk dkVar3 = this.u1.a;
            if (dkVar3 == dkVar2) {
                aoVar.c(fg6.M0(2131745795, null), z3, true);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(y0().a()).length())});
            } else if (dkVar3 == dkVar) {
                aoVar.c(fg6.M0(2131745794, null), z3, true);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(y0().a()).length() + 3)});
            }
            ii2 ii2Var = this.n1.c;
            if (this.u1.a == dkVar) {
                z8 = true;
            } else {
                z8 = false;
            }
            ii2Var.a(z8, z3);
            ImageView imageView2 = this.o1;
            if (z3) {
                ViewPropertyAnimator animate = imageView2.animate();
                if (this.u1.a == dkVar2) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f5);
                if (this.u1.a == dkVar2) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f6);
                if (this.u1.a == dkVar2) {
                    f7 = 1.0f;
                } else {
                    f7 = 0.0f;
                }
                scaleX.scaleY(f7).setDuration(180L).start();
                ViewPropertyAnimator animate2 = imageView.animate();
                if (this.u1.a == dkVar) {
                    f8 = 1.0f;
                } else {
                    f8 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f8);
                if (this.u1.a == dkVar) {
                    f9 = 1.0f;
                } else {
                    f9 = 0.0f;
                }
                ViewPropertyAnimator scaleX2 = alpha2.scaleX(f9);
                if (this.u1.a == dkVar) {
                    f10 = 1.0f;
                } else {
                    f10 = 0.0f;
                }
                scaleX2.scaleY(f10).setDuration(180L).start();
            } else {
                if (this.u1.a == dkVar2) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                imageView2.setAlpha(f3);
                if (this.u1.a == dkVar) {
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
            x08 x08Var2 = this.h1;
            int i4 = this.v1;
            if ((i4 & 4) != 0) {
                Object[] objArr = new Object[1];
                objArr[i] = y0().g();
                x08Var2.setText(fg6.a0(null, null, 2131745797, objArr));
            } else {
                int i5 = i4 & 2;
                ck ckVar7 = this.u1;
                if (i5 != 0) {
                    if (ckVar7.a == dkVar) {
                        ckVar2 = this.s1;
                    } else {
                        ckVar2 = this.q1;
                    }
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = ckVar2.g();
                    x08Var2.setText(fg6.a0(null, null, 2131745796, objArr2));
                } else {
                    if (ckVar7.a == dkVar2) {
                        i2 = 2131745799;
                    } else {
                        i2 = 2131745798;
                    }
                    x08Var2.setText(fg6.M0(i2, null));
                }
            }
        }
        if (z4 || z5 || z6) {
            g61 g61Var = this.l1;
            if (this.v1 == 0 && this.u1.b > 0) {
                z7 = 1;
            } else {
                z7 = i;
            }
            if (g61Var.e0 != z7) {
                g61Var.setEnabled(z7);
                g61Var.setClickable(z7);
                if (z3) {
                    ViewPropertyAnimator animate3 = g61Var.animate();
                    if (z7 != 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.6f;
                    }
                    er8.s(animate3, f2, 180L);
                } else {
                    if (z7 != 0) {
                        f = 1.0f;
                    } else {
                        f = 0.6f;
                    }
                    g61Var.setAlpha(f);
                }
            }
        }
        if (z4 || z5) {
            yr yrVar = qh7.s1(this.a).n4;
            ck ckVar8 = this.u1;
            dk dkVar4 = ckVar8.a;
            if (dkVar4 == dkVar2) {
                this.j1.setText(ul.U2(fg6.G((int) ck.j((ckVar8.b * yrVar.m.f()) / 1000, ckVar8.a).a(), "ResellGiftInfo", new Object[i])));
            } else if (dkVar4 == dkVar) {
                this.j1.setText(ul.U2(fg6.a0(null, null, 2131745804, ck.j((ckVar8.b * yrVar.n.f()) / 1000, ckVar8.a).b())));
            }
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            dk dkVar5 = this.u1.a;
            int i6 = this.a;
            if (dkVar5 == dkVar) {
                d = qh7.s1(i6).n4.k.i;
            } else {
                d = qh7.s1(i6).n4.D3.i * 1.0E-5d;
            }
            gj0.h();
            sb.append(gj0.f("USD", 2, (long) (this.u1.c() * d * 100.0d), false));
            this.m1.c(sb, z3, true);
        }
        if (z && z5) {
            String b = this.u1.b();
            this.i1.setText(b);
            this.i1.setSelection(b.length());
        }
    }
}
