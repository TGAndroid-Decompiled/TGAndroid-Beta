package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class d9a extends yx0 {
    public final sy7 h1;
    public final EditTextBoldCursor i1;
    public final TextView j1;
    public final hn k1;
    public final o51 l1;
    public final hn m1;
    public final cqb n1;
    public final ImageView o1;
    public final ImageView p1;
    public final nj q1;
    public final nj r1;
    public final nj s1;
    public final nj t1;
    public nj u1;
    public int v1;

    public d9a(Context context, atb atbVar, int i, nj njVar, zv9 zv9Var) {
        super(1, atbVar, context, true);
        boolean z;
        float f;
        this.a = i;
        this.O0 = true;
        this.y = true;
        fr frVar = fg7.s1(i).l4;
        long max = Math.max(frVar.q.f(), 10000000L);
        oj ojVar = oj.b;
        this.s1 = nj.j(max, ojVar);
        this.t1 = nj.j(frVar.r.f(), ojVar);
        oj ojVar2 = oj.a;
        this.q1 = nj.h(frVar.o.f(), ojVar2);
        this.r1 = nj.h(frVar.p.f(), ojVar2);
        I(etb.h5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout i2 = nm9.i(context, 0);
        linearLayout.addView(i2, vxe.t(-1, 56, 55, 0, 0, 0, 0));
        hn hnVar = new hn(context, false, false, false);
        this.k1 = hnVar;
        int i3 = etb.G6;
        cub.U(hnVar, i3, null);
        hnVar.setTextSize(gl.M(20.0f));
        hnVar.setGravity(8388627);
        hnVar.setTypeface(gl.o());
        i2.addView(hnVar, vxe.q(-1, -1, 1.0f, 119, 22, 0, 22, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, vxe.l(1.0f, -1, -2));
        sy7 sy7Var = new sy7(context, null);
        this.h1 = sy7Var;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.i1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(gl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(gl.M(42.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        cub.X(editTextBoldCursor, i3, null);
        editTextBoldCursor.requestFocus();
        sy7Var.setLeftPadding(gl.M(28.0f));
        sy7Var.e(editTextBoldCursor);
        if (njVar != null && !njVar.l()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        sy7Var.b(1.0f, f, false);
        sy7Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new ft0(this, (byte) 18));
        sy7Var.addView(editTextBoldCursor, vxe.e(-1, -2, 48));
        linearLayout2.addView(sy7Var, vxe.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView = new ImageView(context);
        this.o1 = imageView;
        imageView.setImageResource(2131232779);
        sy7Var.addView(imageView, vxe.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.p1 = imageView2;
        imageView2.setImageResource(2131231964);
        sy7Var.addView(imageView2, vxe.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        hn hnVar2 = new hn(context, false, false, false);
        this.m1 = hnVar2;
        int i4 = etb.y6;
        cub.U(hnVar2, i4, null);
        hnVar2.setTextSize(gl.M(13.0f));
        hnVar2.setGravity(5);
        sy7Var.addView(hnVar2, vxe.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.j1 = textView;
        cub.X(textView, i4, null);
        textView.setTextSize(1, 13.0f);
        linearLayout2.addView(textView, vxe.t(-1, -2, 55, 33, 4, 33, 0));
        cqb cqbVar = new cqb(context);
        this.n1 = cqbVar;
        cqbVar.c.setLayoutParams(vxe.d(20, 20.0f, (ue6.a0 ? 5 : 3) | 48, 22.0f, 22.0f, 22.0f, 0.0f));
        cqbVar.b(ue6.M0(2131745845, null), ue6.M0(2131745846, null), true, false);
        cqbVar.setOnClickListener(new is8(this, (byte) 22));
        linearLayout2.addView(cqbVar, vxe.t(-1, -2, 55, 0, 16, 0, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(1);
        linearLayout.addView(linearLayout3, vxe.r(-1, -2, 80));
        o51 i5 = psb.i(24, atbVar, context, true);
        this.l1 = i5;
        i5.setOnClickListener(new f29(this, zv9Var, (byte) 11));
        i5.i(ue6.M0(2131745868, null), false, true);
        linearLayout3.addView(i5, vxe.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        if (njVar != null) {
            z0(nj.j(njVar.b, njVar.a), !njVar.l(), true, false);
        } else {
            z0(nj.j(0L, ojVar2), false, true, false);
        }
        this.N = linearLayout;
        editTextBoldCursor.addTextChangedListener(new uk6(this, (byte) 13));
    }

    @Override
    public final void show() {
        super.show();
        gl.e3(new n0a(this, (byte) 17), 50L);
    }

    public final nj y0() {
        if (this.u1.a == oj.b) {
            return this.t1;
        }
        return this.r1;
    }

    public final void z0(nj njVar, boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        boolean z6;
        int i;
        int i2;
        nj njVar2;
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
        nj njVar3;
        oj ojVar = oj.b;
        oj ojVar2 = oj.a;
        nj njVar4 = this.u1;
        int i3 = this.v1;
        this.v1 = 0;
        if (njVar != null) {
            this.u1 = njVar;
        } else {
            this.u1 = nj.j(0L, njVar4.a);
            this.v1 |= 1;
        }
        long j = y0().b;
        nj njVar5 = this.u1;
        if (j < njVar5.b) {
            this.v1 |= 4;
        }
        if (!njVar5.l()) {
            nj njVar6 = this.u1;
            if (njVar6.a == ojVar) {
                njVar3 = this.s1;
            } else {
                njVar3 = this.q1;
            }
            if (njVar3.b > njVar6.b) {
                this.v1 |= 2;
            }
        }
        if (!z2 && njVar4.a == this.u1.a) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z2 && njVar4.b == this.u1.b) {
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
            sy7 sy7Var = this.h1;
            if ((this.v1 & (-9)) == 0) {
                f11 = 0.0f;
            } else {
                f11 = 1.0f;
            }
            sy7Var.a(f11);
        }
        if (z4) {
            ImageView imageView = this.p1;
            hn hnVar = this.k1;
            EditTextBoldCursor editTextBoldCursor = this.i1;
            i = 0;
            oj ojVar3 = this.u1.a;
            if (ojVar3 == ojVar2) {
                hnVar.c(ue6.M0(2131745840, null), z3, true);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(y0().a()).length())});
            } else if (ojVar3 == ojVar) {
                hnVar.c(ue6.M0(2131745839, null), z3, true);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(y0().a()).length() + 3)});
            }
            qh2 qh2Var = this.n1.c;
            if (this.u1.a == ojVar) {
                z8 = true;
            } else {
                z8 = false;
            }
            qh2Var.a(z8, z3);
            ImageView imageView2 = this.o1;
            if (z3) {
                ViewPropertyAnimator animate = imageView2.animate();
                if (this.u1.a == ojVar2) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f5);
                if (this.u1.a == ojVar2) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f6);
                if (this.u1.a == ojVar2) {
                    f7 = 1.0f;
                } else {
                    f7 = 0.0f;
                }
                scaleX.scaleY(f7).setDuration(180L).start();
                ViewPropertyAnimator animate2 = imageView.animate();
                if (this.u1.a == ojVar) {
                    f8 = 1.0f;
                } else {
                    f8 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f8);
                if (this.u1.a == ojVar) {
                    f9 = 1.0f;
                } else {
                    f9 = 0.0f;
                }
                ViewPropertyAnimator scaleX2 = alpha2.scaleX(f9);
                if (this.u1.a == ojVar) {
                    f10 = 1.0f;
                } else {
                    f10 = 0.0f;
                }
                scaleX2.scaleY(f10).setDuration(180L).start();
            } else {
                if (this.u1.a == ojVar2) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                imageView2.setAlpha(f3);
                if (this.u1.a == ojVar) {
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
            sy7 sy7Var2 = this.h1;
            int i4 = this.v1;
            if ((i4 & 4) != 0) {
                Object[] objArr = new Object[1];
                objArr[i] = y0().g();
                sy7Var2.setText(ue6.a0(null, null, 2131745842, objArr));
            } else {
                int i5 = i4 & 2;
                nj njVar7 = this.u1;
                if (i5 != 0) {
                    if (njVar7.a == ojVar) {
                        njVar2 = this.s1;
                    } else {
                        njVar2 = this.q1;
                    }
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = njVar2.g();
                    sy7Var2.setText(ue6.a0(null, null, 2131745841, objArr2));
                } else {
                    if (njVar7.a == ojVar2) {
                        i2 = 2131745844;
                    } else {
                        i2 = 2131745843;
                    }
                    sy7Var2.setText(ue6.M0(i2, null));
                }
            }
        }
        if (z4 || z5 || z6) {
            o51 o51Var = this.l1;
            if (this.v1 == 0 && this.u1.b > 0) {
                z7 = 1;
            } else {
                z7 = i;
            }
            if (o51Var.e0 != z7) {
                o51Var.setEnabled(z7);
                o51Var.setClickable(z7);
                if (z3) {
                    ViewPropertyAnimator animate3 = o51Var.animate();
                    if (z7 != 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.6f;
                    }
                    zo8.s(animate3, f2, 180L);
                } else {
                    if (z7 != 0) {
                        f = 1.0f;
                    } else {
                        f = 0.6f;
                    }
                    o51Var.setAlpha(f);
                }
            }
        }
        if (z4 || z5) {
            fr frVar = fg7.s1(this.a).l4;
            nj njVar8 = this.u1;
            oj ojVar4 = njVar8.a;
            if (ojVar4 == ojVar2) {
                this.j1.setText(gl.T2(ue6.G((int) nj.j((njVar8.b * frVar.m.f()) / 1000, njVar8.a).a(), "ResellGiftInfo", new Object[i])));
            } else if (ojVar4 == ojVar) {
                this.j1.setText(gl.T2(ue6.a0(null, null, 2131745849, nj.j((njVar8.b * frVar.n.f()) / 1000, njVar8.a).b())));
            }
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            oj ojVar5 = this.u1.a;
            int i6 = this.a;
            if (ojVar5 == ojVar) {
                d = fg7.s1(i6).l4.k.i;
            } else {
                d = fg7.s1(i6).l4.B3.i * 1.0E-5d;
            }
            ni0.h();
            sb.append(ni0.f("USD", 2, (long) (this.u1.c() * d * 100.0d), false));
            this.m1.c(sb, z3, true);
        }
        if (z && z5) {
            String b = this.u1.b();
            this.i1.setText(b);
            this.i1.setSelection(b.length());
        }
    }
}
