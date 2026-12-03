package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class s9a extends ly0 {
    public final iz7 h1;
    public final EditTextBoldCursor i1;
    public final TextView j1;
    public final vn k1;
    public final b61 l1;
    public final vn m1;
    public final vqb n1;
    public final ImageView o1;
    public final ImageView p1;
    public final wj q1;
    public final wj r1;
    public final wj s1;
    public final wj t1;
    public wj u1;
    public int v1;

    public s9a(Context context, stb stbVar, int i, wj wjVar, pw9 pw9Var) {
        super(1, stbVar, context, true);
        boolean z;
        float f;
        this.a = i;
        this.O0 = true;
        this.y = true;
        tr trVar = ah7.s1(i).n4;
        long max = Math.max(trVar.q.f(), 10000000L);
        xj xjVar = xj.b;
        this.s1 = wj.j(max, xjVar);
        this.t1 = wj.j(trVar.r.f(), xjVar);
        xj xjVar2 = xj.a;
        this.q1 = wj.h(trVar.o.f(), xjVar2);
        this.r1 = wj.h(trVar.p.f(), xjVar2);
        I(wtb.h5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout i2 = ep9.i(context, 0);
        linearLayout.addView(i2, sye.t(-1, 56, 55, 0, 0, 0, 0));
        vn vnVar = new vn(context, false, false, false);
        this.k1 = vnVar;
        int i3 = wtb.G6;
        uub.U(vnVar, i3, null);
        vnVar.setTextSize(pl.M(20.0f));
        vnVar.setGravity(8388627);
        vnVar.setTypeface(pl.o());
        i2.addView(vnVar, sye.q(-1, -1, 1.0f, 119, 22, 0, 22, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, sye.l(1.0f, -1, -2));
        iz7 iz7Var = new iz7(context, null);
        this.h1 = iz7Var;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.i1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(pl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(pl.M(42.0f), pl.M(16.0f), pl.M(16.0f), pl.M(16.0f));
        uub.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.requestFocus();
        iz7Var.setLeftPadding(pl.M(28.0f));
        iz7Var.e(editTextBoldCursor);
        if (wjVar != null && !wjVar.l()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        iz7Var.b(1.0f, f, false);
        iz7Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new st0(this, (byte) 18));
        iz7Var.addView(editTextBoldCursor, sye.e(-1, -2, 48));
        linearLayout2.addView(iz7Var, sye.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView = new ImageView(context);
        this.o1 = imageView;
        imageView.setImageResource(2131232779);
        iz7Var.addView(imageView, sye.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.p1 = imageView2;
        imageView2.setImageResource(2131231964);
        iz7Var.addView(imageView2, sye.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        vn vnVar2 = new vn(context, false, false, false);
        this.m1 = vnVar2;
        int i4 = wtb.y6;
        uub.U(vnVar2, i4, null);
        vnVar2.setTextSize(pl.M(13.0f));
        vnVar2.setGravity(5);
        iz7Var.addView(vnVar2, sye.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.j1 = textView;
        uub.X(textView, i4, null);
        textView.setTextSize(1, 13.0f);
        linearLayout2.addView(textView, sye.t(-1, -2, 55, 33, 4, 33, 0));
        vqb vqbVar = new vqb(context);
        this.n1 = vqbVar;
        vqbVar.c.setLayoutParams(sye.d(20, 20.0f, (qf6.a0 ? 5 : 3) | 48, 22.0f, 22.0f, 22.0f, 0.0f));
        vqbVar.b(qf6.M0(2131745839, null), qf6.M0(2131745840, null), true, false);
        vqbVar.setOnClickListener(new xs8(this, (byte) 22));
        linearLayout2.addView(vqbVar, sye.t(-1, -2, 55, 0, 16, 0, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(1);
        linearLayout.addView(linearLayout3, sye.r(-1, -2, 80));
        b61 i5 = zzb.i(24, stbVar, context, true);
        this.l1 = i5;
        i5.setOnClickListener(new w29(this, pw9Var, (byte) 11));
        i5.i(qf6.M0(2131745863, null), false, true);
        linearLayout3.addView(i5, sye.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        if (wjVar != null) {
            z0(wj.j(wjVar.b, wjVar.a), !wjVar.l(), true, false);
        } else {
            z0(wj.j(0L, xjVar2), false, true, false);
        }
        this.N = linearLayout;
        editTextBoldCursor.addTextChangedListener(new ql6(this, (byte) 13));
    }

    @Override
    public final void show() {
        super.show();
        pl.f3(new d1a(this, (byte) 17), 50L);
    }

    public final wj y0() {
        if (this.u1.a == xj.b) {
            return this.t1;
        }
        return this.r1;
    }

    public final void z0(wj wjVar, boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        boolean z6;
        int i;
        int i2;
        wj wjVar2;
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
        wj wjVar3;
        xj xjVar = xj.b;
        xj xjVar2 = xj.a;
        wj wjVar4 = this.u1;
        int i3 = this.v1;
        this.v1 = 0;
        if (wjVar != null) {
            this.u1 = wjVar;
        } else {
            this.u1 = wj.j(0L, wjVar4.a);
            this.v1 |= 1;
        }
        long j = y0().b;
        wj wjVar5 = this.u1;
        if (j < wjVar5.b) {
            this.v1 |= 4;
        }
        if (!wjVar5.l()) {
            wj wjVar6 = this.u1;
            if (wjVar6.a == xjVar) {
                wjVar3 = this.s1;
            } else {
                wjVar3 = this.q1;
            }
            if (wjVar3.b > wjVar6.b) {
                this.v1 |= 2;
            }
        }
        if (!z2 && wjVar4.a == this.u1.a) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z2 && wjVar4.b == this.u1.b) {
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
            iz7 iz7Var = this.h1;
            if ((this.v1 & (-9)) == 0) {
                f11 = 0.0f;
            } else {
                f11 = 1.0f;
            }
            iz7Var.a(f11);
        }
        if (z4) {
            ImageView imageView = this.p1;
            vn vnVar = this.k1;
            EditTextBoldCursor editTextBoldCursor = this.i1;
            i = 0;
            xj xjVar3 = this.u1.a;
            if (xjVar3 == xjVar2) {
                vnVar.c(qf6.M0(2131745834, null), z3, true);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(y0().a()).length())});
            } else if (xjVar3 == xjVar) {
                vnVar.c(qf6.M0(2131745833, null), z3, true);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(y0().a()).length() + 3)});
            }
            ei2 ei2Var = this.n1.c;
            if (this.u1.a == xjVar) {
                z8 = true;
            } else {
                z8 = false;
            }
            ei2Var.a(z8, z3);
            ImageView imageView2 = this.o1;
            if (z3) {
                ViewPropertyAnimator animate = imageView2.animate();
                if (this.u1.a == xjVar2) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f5);
                if (this.u1.a == xjVar2) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f6);
                if (this.u1.a == xjVar2) {
                    f7 = 1.0f;
                } else {
                    f7 = 0.0f;
                }
                scaleX.scaleY(f7).setDuration(180L).start();
                ViewPropertyAnimator animate2 = imageView.animate();
                if (this.u1.a == xjVar) {
                    f8 = 1.0f;
                } else {
                    f8 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f8);
                if (this.u1.a == xjVar) {
                    f9 = 1.0f;
                } else {
                    f9 = 0.0f;
                }
                ViewPropertyAnimator scaleX2 = alpha2.scaleX(f9);
                if (this.u1.a == xjVar) {
                    f10 = 1.0f;
                } else {
                    f10 = 0.0f;
                }
                scaleX2.scaleY(f10).setDuration(180L).start();
            } else {
                if (this.u1.a == xjVar2) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                imageView2.setAlpha(f3);
                if (this.u1.a == xjVar) {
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
            iz7 iz7Var2 = this.h1;
            int i4 = this.v1;
            if ((i4 & 4) != 0) {
                Object[] objArr = new Object[1];
                objArr[i] = y0().g();
                iz7Var2.setText(qf6.a0(null, null, 2131745836, objArr));
            } else {
                int i5 = i4 & 2;
                wj wjVar7 = this.u1;
                if (i5 != 0) {
                    if (wjVar7.a == xjVar) {
                        wjVar2 = this.s1;
                    } else {
                        wjVar2 = this.q1;
                    }
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = wjVar2.g();
                    iz7Var2.setText(qf6.a0(null, null, 2131745835, objArr2));
                } else {
                    if (wjVar7.a == xjVar2) {
                        i2 = 2131745838;
                    } else {
                        i2 = 2131745837;
                    }
                    iz7Var2.setText(qf6.M0(i2, null));
                }
            }
        }
        if (z4 || z5 || z6) {
            b61 b61Var = this.l1;
            if (this.v1 == 0 && this.u1.b > 0) {
                z7 = 1;
            } else {
                z7 = i;
            }
            if (b61Var.e0 != z7) {
                b61Var.setEnabled(z7);
                b61Var.setClickable(z7);
                if (z3) {
                    ViewPropertyAnimator animate3 = b61Var.animate();
                    if (z7 != 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.6f;
                    }
                    op8.s(animate3, f2, 180L);
                } else {
                    if (z7 != 0) {
                        f = 1.0f;
                    } else {
                        f = 0.6f;
                    }
                    b61Var.setAlpha(f);
                }
            }
        }
        if (z4 || z5) {
            tr trVar = ah7.s1(this.a).n4;
            wj wjVar8 = this.u1;
            xj xjVar4 = wjVar8.a;
            if (xjVar4 == xjVar2) {
                this.j1.setText(pl.U2(qf6.G((int) wj.j((wjVar8.b * trVar.m.f()) / 1000, wjVar8.a).a(), "ResellGiftInfo", new Object[i])));
            } else if (xjVar4 == xjVar) {
                this.j1.setText(pl.U2(qf6.a0(null, null, 2131745843, wj.j((wjVar8.b * trVar.n.f()) / 1000, wjVar8.a).b())));
            }
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            xj xjVar5 = this.u1.a;
            int i6 = this.a;
            if (xjVar5 == xjVar) {
                d = ah7.s1(i6).n4.k.i;
            } else {
                d = ah7.s1(i6).n4.C3.i * 1.0E-5d;
            }
            bj0.h();
            sb.append(bj0.f("USD", 2, (long) (this.u1.c() * d * 100.0d), false));
            this.m1.c(sb, z3, true);
        }
        if (z && z5) {
            String b = this.u1.b();
            this.i1.setText(b);
            this.i1.setSelection(b.length());
        }
    }
}
