package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class fca extends vy0 {
    public final c28 h1;
    public final EditTextBoldCursor i1;
    public final TextView j1;
    public final io k1;
    public final l61 l1;
    public final io m1;
    public final ltb n1;
    public final ImageView o1;
    public final ImageView p1;
    public final ik q1;
    public final ik r1;
    public final ik s1;
    public final ik t1;
    public ik u1;
    public int v1;

    public fca(Context context, iwb iwbVar, int i, ik ikVar, jp9 jp9Var) {
        super(1, iwbVar, context, true);
        boolean z;
        float f;
        this.a = i;
        this.O0 = true;
        this.y = true;
        fs fsVar = xi7.s1(i).n4;
        long max = Math.max(fsVar.q.f(), 10000000L);
        jk jkVar = jk.b;
        this.s1 = ik.j(max, jkVar);
        this.t1 = ik.j(fsVar.r.f(), jkVar);
        jk jkVar2 = jk.a;
        this.q1 = ik.h(fsVar.o.f(), jkVar2);
        this.r1 = ik.h(fsVar.p.f(), jkVar2);
        I(nwb.h5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = op9.j(context, 0);
        linearLayout.addView(j, k1f.t(-1, 56, 55, 0, 0, 0, 0));
        io ioVar = new io(context, false, false, false);
        this.k1 = ioVar;
        int i2 = nwb.G6;
        lxb.U(ioVar, i2, null);
        ioVar.setTextSize(bm.M(20.0f));
        ioVar.setGravity(8388627);
        ioVar.setTypeface(bm.o());
        j.addView(ioVar, k1f.q(-1, -1, 1.0f, 119, 22, 0, 22, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, k1f.l(1.0f, -1, -2));
        c28 c28Var = new c28(context, null);
        this.h1 = c28Var;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.i1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(bm.M(42.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        lxb.X(editTextBoldCursor, i2, null);
        editTextBoldCursor.requestFocus();
        c28Var.setLeftPadding(bm.M(28.0f));
        c28Var.e(editTextBoldCursor);
        if (ikVar != null && !ikVar.l()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        c28Var.b(1.0f, f, false);
        c28Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new cu0(this, (byte) 18));
        c28Var.addView(editTextBoldCursor, k1f.e(-1, -2, 48));
        linearLayout2.addView(c28Var, k1f.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView = new ImageView(context);
        this.o1 = imageView;
        imageView.setImageResource(2131232786);
        c28Var.addView(imageView, k1f.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.p1 = imageView2;
        imageView2.setImageResource(2131231966);
        c28Var.addView(imageView2, k1f.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        io ioVar2 = new io(context, false, false, false);
        this.m1 = ioVar2;
        int i3 = nwb.y6;
        lxb.U(ioVar2, i3, null);
        ioVar2.setTextSize(bm.M(13.0f));
        ioVar2.setGravity(5);
        c28Var.addView(ioVar2, k1f.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.j1 = textView;
        lxb.X(textView, i3, null);
        textView.setTextSize(1, 13.0f);
        linearLayout2.addView(textView, k1f.t(-1, -2, 55, 33, 4, 33, 0));
        ltb ltbVar = new ltb(context);
        this.n1 = ltbVar;
        ltbVar.c.setLayoutParams(k1f.d(20, 20.0f, (kh6.a0 ? 5 : 3) | 48, 22.0f, 22.0f, 22.0f, 0.0f));
        ltbVar.b(kh6.M0(2131745791, null), kh6.M0(2131745792, null), true, false);
        ltbVar.setOnClickListener(new zt8(this, (byte) 25));
        linearLayout2.addView(ltbVar, k1f.t(-1, -2, 55, 0, 16, 0, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(1);
        linearLayout.addView(linearLayout3, k1f.r(-1, -2, 80));
        l61 i4 = kwb.i(24, iwbVar, context, true);
        this.l1 = i4;
        i4.setOnClickListener(new px8(this, jp9Var, (byte) 14));
        i4.i(kh6.M0(2131745815, null), false, true);
        linearLayout3.addView(i4, k1f.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        if (ikVar != null) {
            z0(ik.j(ikVar.b, ikVar.a), !ikVar.l(), true, false);
        } else {
            z0(ik.j(0L, jkVar2), false, true, false);
        }
        this.N = linearLayout;
        editTextBoldCursor.addTextChangedListener(new sl6(this, (byte) 15));
    }

    @Override
    public final void show() {
        super.show();
        bm.g3(new ku9(this, (byte) 27), 50L);
    }

    public final ik y0() {
        if (this.u1.a == jk.b) {
            return this.t1;
        }
        return this.r1;
    }

    public final void z0(ik ikVar, boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        boolean z6;
        int i;
        int i2;
        ik ikVar2;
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
        ik ikVar3;
        jk jkVar = jk.b;
        jk jkVar2 = jk.a;
        ik ikVar4 = this.u1;
        int i3 = this.v1;
        this.v1 = 0;
        if (ikVar != null) {
            this.u1 = ikVar;
        } else {
            this.u1 = ik.j(0L, ikVar4.a);
            this.v1 |= 1;
        }
        long j = y0().b;
        ik ikVar5 = this.u1;
        if (j < ikVar5.b) {
            this.v1 |= 4;
        }
        if (!ikVar5.l()) {
            ik ikVar6 = this.u1;
            if (ikVar6.a == jkVar) {
                ikVar3 = this.s1;
            } else {
                ikVar3 = this.q1;
            }
            if (ikVar3.b > ikVar6.b) {
                this.v1 |= 2;
            }
        }
        if (!z2 && ikVar4.a == this.u1.a) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z2 && ikVar4.b == this.u1.b) {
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
            c28 c28Var = this.h1;
            if ((this.v1 & (-9)) == 0) {
                f11 = 0.0f;
            } else {
                f11 = 1.0f;
            }
            c28Var.a(f11);
        }
        if (z4) {
            ImageView imageView = this.p1;
            io ioVar = this.k1;
            EditTextBoldCursor editTextBoldCursor = this.i1;
            i = 0;
            jk jkVar3 = this.u1.a;
            if (jkVar3 == jkVar2) {
                ioVar.c(kh6.M0(2131745786, null), z3, true);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(y0().a()).length())});
            } else if (jkVar3 == jkVar) {
                ioVar.c(kh6.M0(2131745785, null), z3, true);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(y0().a()).length() + 3)});
            }
            mi2 mi2Var = this.n1.c;
            if (this.u1.a == jkVar) {
                z8 = true;
            } else {
                z8 = false;
            }
            mi2Var.a(z8, z3);
            ImageView imageView2 = this.o1;
            if (z3) {
                ViewPropertyAnimator animate = imageView2.animate();
                if (this.u1.a == jkVar2) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f5);
                if (this.u1.a == jkVar2) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f6);
                if (this.u1.a == jkVar2) {
                    f7 = 1.0f;
                } else {
                    f7 = 0.0f;
                }
                scaleX.scaleY(f7).setDuration(180L).start();
                ViewPropertyAnimator animate2 = imageView.animate();
                if (this.u1.a == jkVar) {
                    f8 = 1.0f;
                } else {
                    f8 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f8);
                if (this.u1.a == jkVar) {
                    f9 = 1.0f;
                } else {
                    f9 = 0.0f;
                }
                ViewPropertyAnimator scaleX2 = alpha2.scaleX(f9);
                if (this.u1.a == jkVar) {
                    f10 = 1.0f;
                } else {
                    f10 = 0.0f;
                }
                scaleX2.scaleY(f10).setDuration(180L).start();
            } else {
                if (this.u1.a == jkVar2) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                imageView2.setAlpha(f3);
                if (this.u1.a == jkVar) {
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
            c28 c28Var2 = this.h1;
            int i4 = this.v1;
            if ((i4 & 4) != 0) {
                Object[] objArr = new Object[1];
                objArr[i] = y0().g();
                c28Var2.setText(kh6.a0(null, null, 2131745788, objArr));
            } else {
                int i5 = i4 & 2;
                ik ikVar7 = this.u1;
                if (i5 != 0) {
                    if (ikVar7.a == jkVar) {
                        ikVar2 = this.s1;
                    } else {
                        ikVar2 = this.q1;
                    }
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = ikVar2.g();
                    c28Var2.setText(kh6.a0(null, null, 2131745787, objArr2));
                } else {
                    if (ikVar7.a == jkVar2) {
                        i2 = 2131745790;
                    } else {
                        i2 = 2131745789;
                    }
                    c28Var2.setText(kh6.M0(i2, null));
                }
            }
        }
        if (z4 || z5 || z6) {
            l61 l61Var = this.l1;
            if (this.v1 == 0 && this.u1.b > 0) {
                z7 = 1;
            } else {
                z7 = i;
            }
            if (l61Var.e0 != z7) {
                l61Var.setEnabled(z7);
                l61Var.setClickable(z7);
                if (z3) {
                    ViewPropertyAnimator animate3 = l61Var.animate();
                    if (z7 != 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.6f;
                    }
                    js8.s(animate3, f2, 180L);
                } else {
                    if (z7 != 0) {
                        f = 1.0f;
                    } else {
                        f = 0.6f;
                    }
                    l61Var.setAlpha(f);
                }
            }
        }
        if (z4 || z5) {
            fs fsVar = xi7.s1(this.a).n4;
            ik ikVar8 = this.u1;
            jk jkVar4 = ikVar8.a;
            if (jkVar4 == jkVar2) {
                this.j1.setText(bm.V2(kh6.G((int) ik.j((ikVar8.b * fsVar.m.f()) / 1000, ikVar8.a).a(), "ResellGiftInfo", new Object[i])));
            } else if (jkVar4 == jkVar) {
                this.j1.setText(bm.V2(kh6.a0(null, null, 2131745795, ik.j((ikVar8.b * fsVar.n.f()) / 1000, ikVar8.a).b())));
            }
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            jk jkVar5 = this.u1.a;
            int i6 = this.a;
            if (jkVar5 == jkVar) {
                d = xi7.s1(i6).n4.k.i;
            } else {
                d = xi7.s1(i6).n4.D3.i * 1.0E-5d;
            }
            lj0.h();
            sb.append(lj0.f("USD", 2, (long) (this.u1.c() * d * 100.0d), false));
            this.m1.c(sb, z3, true);
        }
        if (z && z5) {
            String b = this.u1.b();
            this.i1.setText(b);
            this.i1.setSelection(b.length());
        }
    }
}
