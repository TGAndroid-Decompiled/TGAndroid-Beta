package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class r9a extends ky0 {
    public final hz7 h1;
    public final EditTextBoldCursor i1;
    public final TextView j1;
    public final un k1;
    public final a61 l1;
    public final un m1;
    public final uqb n1;
    public final ImageView o1;
    public final ImageView p1;
    public final vj q1;
    public final vj r1;
    public final vj s1;
    public final vj t1;
    public vj u1;
    public int v1;

    public r9a(Context context, rtb rtbVar, int i, vj vjVar, ow9 ow9Var) {
        super(1, rtbVar, context, true);
        boolean z;
        float f;
        this.a = i;
        this.O0 = true;
        this.y = true;
        sr srVar = yg7.s1(i).l4;
        long max = Math.max(srVar.q.f(), 10000000L);
        wj wjVar = wj.b;
        this.s1 = vj.j(max, wjVar);
        this.t1 = vj.j(srVar.r.f(), wjVar);
        wj wjVar2 = wj.a;
        this.q1 = vj.h(srVar.o.f(), wjVar2);
        this.r1 = vj.h(srVar.p.f(), wjVar2);
        I(wtb.h5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = cn9.j(context, 0);
        linearLayout.addView(j, sye.t(-1, 56, 55, 0, 0, 0, 0));
        un unVar = new un(context, false, false, false);
        this.k1 = unVar;
        int i2 = wtb.G6;
        uub.U(unVar, i2, null);
        unVar.setTextSize(ol.M(20.0f));
        unVar.setGravity(8388627);
        unVar.setTypeface(ol.o());
        j.addView(unVar, sye.q(-1, -1, 1.0f, 119, 22, 0, 22, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, sye.l(1.0f, -1, -2));
        hz7 hz7Var = new hz7(context, null);
        this.h1 = hz7Var;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.i1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(ol.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(ol.M(42.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
        uub.X(editTextBoldCursor, i2, null);
        editTextBoldCursor.requestFocus();
        hz7Var.setLeftPadding(ol.M(28.0f));
        hz7Var.e(editTextBoldCursor);
        if (vjVar != null && !vjVar.l()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        hz7Var.b(1.0f, f, false);
        hz7Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new rt0(this, (byte) 18));
        hz7Var.addView(editTextBoldCursor, sye.e(-1, -2, 48));
        linearLayout2.addView(hz7Var, sye.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView = new ImageView(context);
        this.o1 = imageView;
        imageView.setImageResource(2131232779);
        hz7Var.addView(imageView, sye.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.p1 = imageView2;
        imageView2.setImageResource(2131231964);
        hz7Var.addView(imageView2, sye.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        un unVar2 = new un(context, false, false, false);
        this.m1 = unVar2;
        int i3 = wtb.y6;
        uub.U(unVar2, i3, null);
        unVar2.setTextSize(ol.M(13.0f));
        unVar2.setGravity(5);
        hz7Var.addView(unVar2, sye.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.j1 = textView;
        uub.X(textView, i3, null);
        textView.setTextSize(1, 13.0f);
        linearLayout2.addView(textView, sye.t(-1, -2, 55, 33, 4, 33, 0));
        uqb uqbVar = new uqb(context);
        this.n1 = uqbVar;
        uqbVar.c.setLayoutParams(sye.d(20, 20.0f, (of6.a0 ? 5 : 3) | 48, 22.0f, 22.0f, 22.0f, 0.0f));
        uqbVar.b(of6.M0(2131745842, null), of6.M0(2131745843, null), true, false);
        uqbVar.setOnClickListener(new ws8(this, (byte) 22));
        linearLayout2.addView(uqbVar, sye.t(-1, -2, 55, 0, 16, 0, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(1);
        linearLayout.addView(linearLayout3, sye.r(-1, -2, 80));
        a61 i4 = ttb.i(24, rtbVar, context, true);
        this.l1 = i4;
        i4.setOnClickListener(new v29(this, ow9Var, (byte) 11));
        i4.i(of6.M0(2131745865, null), false, true);
        linearLayout3.addView(i4, sye.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        if (vjVar != null) {
            z0(vj.j(vjVar.b, vjVar.a), !vjVar.l(), true, false);
        } else {
            z0(vj.j(0L, wjVar2), false, true, false);
        }
        this.N = linearLayout;
        editTextBoldCursor.addTextChangedListener(new ol6(this, (byte) 13));
    }

    @Override
    public final void show() {
        super.show();
        ol.e3(new e1a(this, (byte) 16), 50L);
    }

    public final vj y0() {
        if (this.u1.a == wj.b) {
            return this.t1;
        }
        return this.r1;
    }

    public final void z0(vj vjVar, boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        boolean z6;
        int i;
        int i2;
        vj vjVar2;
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
        vj vjVar3;
        wj wjVar = wj.b;
        wj wjVar2 = wj.a;
        vj vjVar4 = this.u1;
        int i3 = this.v1;
        this.v1 = 0;
        if (vjVar != null) {
            this.u1 = vjVar;
        } else {
            this.u1 = vj.j(0L, vjVar4.a);
            this.v1 |= 1;
        }
        long j = y0().b;
        vj vjVar5 = this.u1;
        if (j < vjVar5.b) {
            this.v1 |= 4;
        }
        if (!vjVar5.l()) {
            vj vjVar6 = this.u1;
            if (vjVar6.a == wjVar) {
                vjVar3 = this.s1;
            } else {
                vjVar3 = this.q1;
            }
            if (vjVar3.b > vjVar6.b) {
                this.v1 |= 2;
            }
        }
        if (!z2 && vjVar4.a == this.u1.a) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z2 && vjVar4.b == this.u1.b) {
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
            hz7 hz7Var = this.h1;
            if ((this.v1 & (-9)) == 0) {
                f11 = 0.0f;
            } else {
                f11 = 1.0f;
            }
            hz7Var.a(f11);
        }
        if (z4) {
            ImageView imageView = this.p1;
            un unVar = this.k1;
            EditTextBoldCursor editTextBoldCursor = this.i1;
            i = 0;
            wj wjVar3 = this.u1.a;
            if (wjVar3 == wjVar2) {
                unVar.c(of6.M0(2131745837, null), z3, true);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(y0().a()).length())});
            } else if (wjVar3 == wjVar) {
                unVar.c(of6.M0(2131745836, null), z3, true);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(y0().a()).length() + 3)});
            }
            di2 di2Var = this.n1.c;
            if (this.u1.a == wjVar) {
                z8 = true;
            } else {
                z8 = false;
            }
            di2Var.a(z8, z3);
            ImageView imageView2 = this.o1;
            if (z3) {
                ViewPropertyAnimator animate = imageView2.animate();
                if (this.u1.a == wjVar2) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f5);
                if (this.u1.a == wjVar2) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f6);
                if (this.u1.a == wjVar2) {
                    f7 = 1.0f;
                } else {
                    f7 = 0.0f;
                }
                scaleX.scaleY(f7).setDuration(180L).start();
                ViewPropertyAnimator animate2 = imageView.animate();
                if (this.u1.a == wjVar) {
                    f8 = 1.0f;
                } else {
                    f8 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f8);
                if (this.u1.a == wjVar) {
                    f9 = 1.0f;
                } else {
                    f9 = 0.0f;
                }
                ViewPropertyAnimator scaleX2 = alpha2.scaleX(f9);
                if (this.u1.a == wjVar) {
                    f10 = 1.0f;
                } else {
                    f10 = 0.0f;
                }
                scaleX2.scaleY(f10).setDuration(180L).start();
            } else {
                if (this.u1.a == wjVar2) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                imageView2.setAlpha(f3);
                if (this.u1.a == wjVar) {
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
            hz7 hz7Var2 = this.h1;
            int i4 = this.v1;
            if ((i4 & 4) != 0) {
                Object[] objArr = new Object[1];
                objArr[i] = y0().g();
                hz7Var2.setText(of6.a0(null, null, 2131745839, objArr));
            } else {
                int i5 = i4 & 2;
                vj vjVar7 = this.u1;
                if (i5 != 0) {
                    if (vjVar7.a == wjVar) {
                        vjVar2 = this.s1;
                    } else {
                        vjVar2 = this.q1;
                    }
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = vjVar2.g();
                    hz7Var2.setText(of6.a0(null, null, 2131745838, objArr2));
                } else {
                    if (vjVar7.a == wjVar2) {
                        i2 = 2131745841;
                    } else {
                        i2 = 2131745840;
                    }
                    hz7Var2.setText(of6.M0(i2, null));
                }
            }
        }
        if (z4 || z5 || z6) {
            a61 a61Var = this.l1;
            if (this.v1 == 0 && this.u1.b > 0) {
                z7 = 1;
            } else {
                z7 = i;
            }
            if (a61Var.e0 != z7) {
                a61Var.setEnabled(z7);
                a61Var.setClickable(z7);
                if (z3) {
                    ViewPropertyAnimator animate3 = a61Var.animate();
                    if (z7 != 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.6f;
                    }
                    np8.s(animate3, f2, 180L);
                } else {
                    if (z7 != 0) {
                        f = 1.0f;
                    } else {
                        f = 0.6f;
                    }
                    a61Var.setAlpha(f);
                }
            }
        }
        if (z4 || z5) {
            sr srVar = yg7.s1(this.a).l4;
            vj vjVar8 = this.u1;
            wj wjVar4 = vjVar8.a;
            if (wjVar4 == wjVar2) {
                this.j1.setText(ol.T2(of6.G((int) vj.j((vjVar8.b * srVar.m.f()) / 1000, vjVar8.a).a(), "ResellGiftInfo", new Object[i])));
            } else if (wjVar4 == wjVar) {
                this.j1.setText(ol.T2(of6.a0(null, null, 2131745846, vj.j((vjVar8.b * srVar.n.f()) / 1000, vjVar8.a).b())));
            }
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            wj wjVar5 = this.u1.a;
            int i6 = this.a;
            if (wjVar5 == wjVar) {
                d = yg7.s1(i6).l4.k.i;
            } else {
                d = yg7.s1(i6).l4.C3.i * 1.0E-5d;
            }
            aj0.h();
            sb.append(aj0.f("USD", 2, (long) (this.u1.c() * d * 100.0d), false));
            this.m1.c(sb, z3, true);
        }
        if (z && z5) {
            String b = this.u1.b();
            this.i1.setText(b);
            this.i1.setSelection(b.length());
        }
    }
}
