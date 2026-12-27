package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class mma extends d01 {
    public final wa8 k1;
    public final EditTextBoldCursor l1;
    public final TextView m1;
    public final ip n1;
    public final z71 o1;
    public final ip p1;
    public final mod q1;
    public final ImageView r1;
    public final ImageView s1;
    public final hl t1;
    public final hl u1;
    public final hl v1;
    public final hl w1;
    public hl x1;
    public int y1;

    public mma(Context context, krd krdVar, int i, hl hlVar, pu9 pu9Var) {
        super(1, krdVar, context, true);
        boolean z;
        float f;
        this.a = i;
        this.R0 = true;
        this.y = true;
        ft ftVar = kq7.w1(i).r4;
        long max = Math.max(ftVar.q.f(), 10000000L);
        il ilVar = il.b;
        this.v1 = hl.j(max, ilVar);
        this.w1 = hl.j(ftVar.r.f(), ilVar);
        il ilVar2 = il.a;
        this.t1 = hl.h(ftVar.o.f(), ilVar2);
        this.u1 = hl.h(ftVar.p.f(), ilVar2);
        G(ord.b5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = de9.j(context, 0);
        linearLayout.addView(j, tzg.t(-1, 56, 55, 0, 0, 0, 0));
        ip ipVar = new ip(context, false, false, false);
        this.n1 = ipVar;
        int i2 = ord.A6;
        qsd.U(ipVar, i2, null);
        ipVar.setTextSize(an.M(20.0f));
        ipVar.setGravity(8388627);
        ipVar.setTypeface(an.o());
        j.addView(ipVar, tzg.q(-1, -1, 1.0f, 119, 22, 0, 22, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, tzg.l(1.0f, -1, -2));
        wa8 wa8Var = new wa8(context, null);
        this.k1 = wa8Var;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.l1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(an.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(an.M(42.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
        qsd.X(editTextBoldCursor, i2, null);
        editTextBoldCursor.requestFocus();
        wa8Var.setLeftPadding(an.M(28.0f));
        wa8Var.e(editTextBoldCursor);
        if (hlVar != null && !hlVar.l()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        wa8Var.b(1.0f, f, false);
        wa8Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new lv0(this, (byte) 18));
        wa8Var.addView(editTextBoldCursor, tzg.e(-1, -2, 48));
        linearLayout2.addView(wa8Var, tzg.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView = new ImageView(context);
        this.r1 = imageView;
        imageView.setImageResource(2131232791);
        wa8Var.addView(imageView, tzg.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.s1 = imageView2;
        imageView2.setImageResource(2131231971);
        wa8Var.addView(imageView2, tzg.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        ip ipVar2 = new ip(context, false, false, false);
        this.p1 = ipVar2;
        int i3 = ord.s6;
        qsd.U(ipVar2, i3, null);
        ipVar2.setTextSize(an.M(13.0f));
        ipVar2.setGravity(5);
        wa8Var.addView(ipVar2, tzg.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.m1 = textView;
        qsd.X(textView, i3, null);
        textView.setTextSize(1, 13.0f);
        linearLayout2.addView(textView, tzg.t(-1, -2, 55, 33, 4, 33, 0));
        mod modVar = new mod(context);
        this.q1 = modVar;
        modVar.c.setLayoutParams(tzg.d(20, 20.0f, (qo6.a0 ? 5 : 3) | 48, 22.0f, 22.0f, 22.0f, 0.0f));
        modVar.b(qo6.M0(2131745689, null), qo6.M0(2131745690, null), true, false);
        modVar.setOnClickListener(new pz8(this, (byte) 29));
        linearLayout2.addView(modVar, tzg.t(-1, -2, 55, 0, 16, 0, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(1);
        linearLayout.addView(linearLayout3, tzg.r(-1, -2, 80));
        z71 g = ayb.g(24, krdVar, context, true);
        this.o1 = g;
        g.setOnClickListener(new n69(this, pu9Var, (byte) 13));
        g.i(qo6.M0(2131745713, null), false, true);
        linearLayout3.addView(g, tzg.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        if (hlVar != null) {
            A0(hl.j(hlVar.b, hlVar.a), !hlVar.l(), true, false);
        } else {
            A0(hl.j(0L, ilVar2), false, true, false);
        }
        this.Q = linearLayout;
        editTextBoldCursor.addTextChangedListener(new is6(this, (byte) 17));
    }

    public final void A0(hl hlVar, boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        boolean z6;
        int i;
        int i2;
        hl hlVar2;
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
        hl hlVar3;
        il ilVar = il.b;
        il ilVar2 = il.a;
        hl hlVar4 = this.x1;
        int i3 = this.y1;
        this.y1 = 0;
        if (hlVar != null) {
            this.x1 = hlVar;
        } else {
            this.x1 = hl.j(0L, hlVar4.a);
            this.y1 |= 1;
        }
        long j = z0().b;
        hl hlVar5 = this.x1;
        if (j < hlVar5.b) {
            this.y1 |= 4;
        }
        if (!hlVar5.l()) {
            hl hlVar6 = this.x1;
            if (hlVar6.a == ilVar) {
                hlVar3 = this.v1;
            } else {
                hlVar3 = this.t1;
            }
            if (hlVar3.b > hlVar6.b) {
                this.y1 |= 2;
            }
        }
        if (!z2 && hlVar4.a == this.x1.a) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z2 && hlVar4.b == this.x1.b) {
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
            wa8 wa8Var = this.k1;
            if ((this.y1 & (-9)) == 0) {
                f11 = 0.0f;
            } else {
                f11 = 1.0f;
            }
            wa8Var.a(f11);
        }
        if (z4) {
            ImageView imageView = this.s1;
            ip ipVar = this.n1;
            EditTextBoldCursor editTextBoldCursor = this.l1;
            i = 0;
            il ilVar3 = this.x1.a;
            if (ilVar3 == ilVar2) {
                ipVar.c(qo6.M0(2131745684, null), z3, true);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(z0().a()).length())});
            } else if (ilVar3 == ilVar) {
                ipVar.c(qo6.M0(2131745683, null), z3, true);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(z0().a()).length() + 3)});
            }
            wk2 wk2Var = this.q1.c;
            if (this.x1.a == ilVar) {
                z8 = true;
            } else {
                z8 = false;
            }
            wk2Var.a(z8, z3);
            ImageView imageView2 = this.r1;
            if (z3) {
                ViewPropertyAnimator animate = imageView2.animate();
                if (this.x1.a == ilVar2) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f5);
                if (this.x1.a == ilVar2) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f6);
                if (this.x1.a == ilVar2) {
                    f7 = 1.0f;
                } else {
                    f7 = 0.0f;
                }
                scaleX.scaleY(f7).setDuration(180L).start();
                ViewPropertyAnimator animate2 = imageView.animate();
                if (this.x1.a == ilVar) {
                    f8 = 1.0f;
                } else {
                    f8 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f8);
                if (this.x1.a == ilVar) {
                    f9 = 1.0f;
                } else {
                    f9 = 0.0f;
                }
                ViewPropertyAnimator scaleX2 = alpha2.scaleX(f9);
                if (this.x1.a == ilVar) {
                    f10 = 1.0f;
                } else {
                    f10 = 0.0f;
                }
                scaleX2.scaleY(f10).setDuration(180L).start();
            } else {
                if (this.x1.a == ilVar2) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                imageView2.setAlpha(f3);
                if (this.x1.a == ilVar) {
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
            wa8 wa8Var2 = this.k1;
            int i4 = this.y1;
            if ((i4 & 4) != 0) {
                Object[] objArr = new Object[1];
                objArr[i] = z0().g();
                wa8Var2.setText(qo6.a0(null, null, 2131745686, objArr));
            } else {
                int i5 = i4 & 2;
                hl hlVar7 = this.x1;
                if (i5 != 0) {
                    if (hlVar7.a == ilVar) {
                        hlVar2 = this.v1;
                    } else {
                        hlVar2 = this.t1;
                    }
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = hlVar2.g();
                    wa8Var2.setText(qo6.a0(null, null, 2131745685, objArr2));
                } else {
                    if (hlVar7.a == ilVar2) {
                        i2 = 2131745688;
                    } else {
                        i2 = 2131745687;
                    }
                    wa8Var2.setText(qo6.M0(i2, null));
                }
            }
        }
        if (z4 || z5 || z6) {
            z71 z71Var = this.o1;
            if (this.y1 == 0 && this.x1.b > 0) {
                z7 = 1;
            } else {
                z7 = i;
            }
            if (z71Var.h0 != z7) {
                z71Var.setEnabled(z7);
                z71Var.setClickable(z7);
                if (z3) {
                    ViewPropertyAnimator animate3 = z71Var.animate();
                    if (z7 != 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.6f;
                    }
                    g19.t(animate3, f2, 180L);
                } else {
                    if (z7 != 0) {
                        f = 1.0f;
                    } else {
                        f = 0.6f;
                    }
                    z71Var.setAlpha(f);
                }
            }
        }
        if (z4 || z5) {
            ft ftVar = kq7.w1(this.a).r4;
            hl hlVar8 = this.x1;
            il ilVar4 = hlVar8.a;
            if (ilVar4 == ilVar2) {
                this.m1.setText(an.X2(qo6.G((int) hl.j((hlVar8.b * ftVar.m.f()) / 1000, hlVar8.a).a(), "ResellGiftInfo", new Object[i])));
            } else if (ilVar4 == ilVar) {
                this.m1.setText(an.X2(qo6.a0(null, null, 2131745693, hl.j((hlVar8.b * ftVar.n.f()) / 1000, hlVar8.a).b())));
            }
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            il ilVar5 = this.x1.a;
            int i6 = this.a;
            if (ilVar5 == ilVar) {
                d = kq7.w1(i6).r4.k.i;
            } else {
                d = kq7.w1(i6).r4.J3.i * 1.0E-5d;
            }
            vk0.h();
            sb.append(vk0.f("USD", 2, (long) (this.x1.c() * d * 100.0d), false));
            this.p1.c(sb, z3, true);
        }
        if (z && z5) {
            String b = this.x1.b();
            this.l1.setText(b);
            this.l1.setSelection(b.length());
        }
    }

    @Override
    public final void show() {
        super.show();
        an.i3(new yja(this, (byte) 4), 50L);
    }

    public final hl z0() {
        if (this.x1.a == il.b) {
            return this.w1;
        }
        return this.u1;
    }
}
