package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class efa extends ry0 {
    public final n48 h1;
    public final EditTextBoldCursor i1;
    public final TextView j1;
    public final jo k1;
    public final l61 l1;
    public final jo m1;
    public final lxb n1;
    public final ImageView o1;
    public final ImageView p1;
    public final ik q1;
    public final ik r1;
    public final ik s1;
    public final ik t1;
    public ik u1;
    public int v1;

    public efa(Context context, k0c k0cVar, int i, ik ikVar, co9 co9Var) {
        super(1, k0cVar, context, true);
        boolean z;
        float f;
        this.a = i;
        this.O0 = true;
        this.y = true;
        gs gsVar = pk7.u1(i).n4;
        long max = Math.max(gsVar.q.f(), 10000000L);
        jk jkVar = jk.b;
        this.s1 = ik.j(max, jkVar);
        this.t1 = ik.j(gsVar.r.f(), jkVar);
        jk jkVar2 = jk.a;
        this.q1 = ik.h(gsVar.o.f(), jkVar2);
        this.r1 = ik.h(gsVar.p.f(), jkVar2);
        H(p0c.b5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout i2 = nu9.i(context, 0);
        linearLayout.addView(i2, n6f.t(-1, 56, 55, 0, 0, 0, 0));
        jo joVar = new jo(context, false, false, false);
        this.k1 = joVar;
        int i3 = p0c.A6;
        r1c.U(joVar, i3, null);
        joVar.setTextSize(bm.M(20.0f));
        joVar.setGravity(8388627);
        joVar.setTypeface(bm.o());
        i2.addView(joVar, n6f.q(-1, -1, 1.0f, 119, 22, 0, 22, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, n6f.l(1.0f, -1, -2));
        n48 n48Var = new n48(context, null);
        this.h1 = n48Var;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.i1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(bm.M(42.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        r1c.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.requestFocus();
        n48Var.setLeftPadding(bm.M(28.0f));
        n48Var.e(editTextBoldCursor);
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
        n48Var.b(1.0f, f, false);
        n48Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new yt0(this, (byte) 18));
        n48Var.addView(editTextBoldCursor, n6f.e(-1, -2, 48));
        linearLayout2.addView(n48Var, n6f.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView = new ImageView(context);
        this.o1 = imageView;
        imageView.setImageResource(2131232790);
        n48Var.addView(imageView, n6f.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.p1 = imageView2;
        imageView2.setImageResource(2131231970);
        n48Var.addView(imageView2, n6f.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        jo joVar2 = new jo(context, false, false, false);
        this.m1 = joVar2;
        int i4 = p0c.s6;
        r1c.U(joVar2, i4, null);
        joVar2.setTextSize(bm.M(13.0f));
        joVar2.setGravity(5);
        n48Var.addView(joVar2, n6f.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.j1 = textView;
        r1c.X(textView, i4, null);
        textView.setTextSize(1, 13.0f);
        linearLayout2.addView(textView, n6f.t(-1, -2, 55, 33, 4, 33, 0));
        lxb lxbVar = new lxb(context);
        this.n1 = lxbVar;
        lxbVar.c.setLayoutParams(n6f.d(20, 20.0f, (wi6.a0 ? 5 : 3) | 48, 22.0f, 22.0f, 22.0f, 0.0f));
        lxbVar.b(wi6.M0(2131745717, null), wi6.M0(2131745718, null), true, false);
        lxbVar.setOnClickListener(new aw8(this, (byte) 27));
        linearLayout2.addView(lxbVar, n6f.t(-1, -2, 55, 0, 16, 0, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(1);
        linearLayout.addView(linearLayout3, n6f.r(-1, -2, 80));
        l61 i5 = m0c.i(24, k0cVar, context, true);
        this.l1 = i5;
        i5.setOnClickListener(new b09(this, co9Var, (byte) 13));
        i5.i(wi6.M0(2131745741, null), false, true);
        linearLayout3.addView(i5, n6f.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        if (ikVar != null) {
            A0(ik.j(ikVar.b, ikVar.a), !ikVar.l(), true, false);
        } else {
            A0(ik.j(0L, jkVar2), false, true, false);
        }
        this.N = linearLayout;
        editTextBoldCursor.addTextChangedListener(new fn6(this, (byte) 15));
    }

    public final void A0(ik ikVar, boolean z, boolean z2, boolean z3) {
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
        long j = z0().b;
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
            n48 n48Var = this.h1;
            if ((this.v1 & (-9)) == 0) {
                f11 = 0.0f;
            } else {
                f11 = 1.0f;
            }
            n48Var.a(f11);
        }
        if (z4) {
            ImageView imageView = this.p1;
            jo joVar = this.k1;
            EditTextBoldCursor editTextBoldCursor = this.i1;
            i = 0;
            jk jkVar3 = this.u1.a;
            if (jkVar3 == jkVar2) {
                joVar.c(wi6.M0(2131745712, null), z3, true);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(z0().a()).length())});
            } else if (jkVar3 == jkVar) {
                joVar.c(wi6.M0(2131745711, null), z3, true);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(z0().a()).length() + 3)});
            }
            yi2 yi2Var = this.n1.c;
            if (this.u1.a == jkVar) {
                z8 = true;
            } else {
                z8 = false;
            }
            yi2Var.a(z8, z3);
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
            n48 n48Var2 = this.h1;
            int i4 = this.v1;
            if ((i4 & 4) != 0) {
                Object[] objArr = new Object[1];
                objArr[i] = z0().g();
                n48Var2.setText(wi6.a0(null, null, 2131745714, objArr));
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
                    n48Var2.setText(wi6.a0(null, null, 2131745713, objArr2));
                } else {
                    if (ikVar7.a == jkVar2) {
                        i2 = 2131745716;
                    } else {
                        i2 = 2131745715;
                    }
                    n48Var2.setText(wi6.M0(i2, null));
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
                    vu8.t(animate3, f2, 180L);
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
            gs gsVar = pk7.u1(this.a).n4;
            ik ikVar8 = this.u1;
            jk jkVar4 = ikVar8.a;
            if (jkVar4 == jkVar2) {
                this.j1.setText(bm.W2(wi6.G((int) ik.j((ikVar8.b * gsVar.m.f()) / 1000, ikVar8.a).a(), "ResellGiftInfo", new Object[i])));
            } else if (jkVar4 == jkVar) {
                this.j1.setText(bm.W2(wi6.a0(null, null, 2131745721, ik.j((ikVar8.b * gsVar.n.f()) / 1000, ikVar8.a).b())));
            }
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            jk jkVar5 = this.u1.a;
            int i6 = this.a;
            if (jkVar5 == jkVar) {
                d = pk7.u1(i6).n4.k.i;
            } else {
                d = pk7.u1(i6).n4.H3.i * 1.0E-5d;
            }
            mj0.h();
            sb.append(mj0.f("USD", 2, (long) (this.u1.c() * d * 100.0d), false));
            this.m1.c(sb, z3, true);
        }
        if (z && z5) {
            String b = this.u1.b();
            this.i1.setText(b);
            this.i1.setSelection(b.length());
        }
    }

    @Override
    public final void show() {
        super.show();
        bm.h3(new gx9(this, (byte) 27), 50L);
    }

    public final ik z0() {
        if (this.u1.a == jk.b) {
            return this.t1;
        }
        return this.r1;
    }
}
