package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class eea extends dz0 {
    public final w48 k1;
    public final EditTextBoldCursor l1;
    public final TextView m1;
    public final vo n1;
    public final w61 o1;
    public final vo p1;
    public final uie q1;
    public final ImageView r1;
    public final ImageView s1;
    public final uk t1;
    public final uk u1;
    public final uk v1;
    public final uk w1;
    public uk x1;
    public int y1;

    public eea(Context context, ule uleVar, int i, uk ukVar, yn9 yn9Var) {
        super(1, uleVar, context, true);
        boolean z;
        float f;
        this.a = i;
        this.R0 = true;
        this.y = true;
        ss ssVar = mk7.w1(i).r4;
        long max = Math.max(ssVar.q.f(), 10000000L);
        vk vkVar = vk.b;
        this.v1 = uk.j(max, vkVar);
        this.w1 = uk.j(ssVar.r.f(), vkVar);
        vk vkVar2 = vk.a;
        this.t1 = uk.h(ssVar.o.f(), vkVar2);
        this.u1 = uk.h(ssVar.p.f(), vkVar2);
        F(yle.b5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout j = y69.j(context, 0);
        linearLayout.addView(j, euh.t(-1, 56, 55, 0, 0, 0, 0));
        vo voVar = new vo(context, false, false, false);
        this.n1 = voVar;
        int i2 = yle.A6;
        ane.U(voVar, i2, null);
        voVar.setTextSize(nm.M(20.0f));
        voVar.setGravity(8388627);
        voVar.setTypeface(nm.o());
        j.addView(voVar, euh.q(-1, -1, 1.0f, 119, 22, 0, 22, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, euh.l(1.0f, -1, -2));
        w48 w48Var = new w48(context, null);
        this.k1 = w48Var;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.l1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(nm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(nm.M(42.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
        ane.X(editTextBoldCursor, i2, null);
        editTextBoldCursor.requestFocus();
        w48Var.setLeftPadding(nm.M(28.0f));
        w48Var.e(editTextBoldCursor);
        if (ukVar != null && !ukVar.l()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        w48Var.b(1.0f, f, false);
        w48Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new lu0(this, (byte) 18));
        w48Var.addView(editTextBoldCursor, euh.e(-1, -2, 48));
        linearLayout2.addView(w48Var, euh.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView = new ImageView(context);
        this.r1 = imageView;
        imageView.setImageResource(2131232791);
        w48Var.addView(imageView, euh.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.s1 = imageView2;
        imageView2.setImageResource(2131231971);
        w48Var.addView(imageView2, euh.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        vo voVar2 = new vo(context, false, false, false);
        this.p1 = voVar2;
        int i3 = yle.s6;
        ane.U(voVar2, i3, null);
        voVar2.setTextSize(nm.M(13.0f));
        voVar2.setGravity(5);
        w48Var.addView(voVar2, euh.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.m1 = textView;
        ane.X(textView, i3, null);
        textView.setTextSize(1, 13.0f);
        linearLayout2.addView(textView, euh.t(-1, -2, 55, 33, 4, 33, 0));
        uie uieVar = new uie(context);
        this.q1 = uieVar;
        uieVar.c.setLayoutParams(euh.d(20, 20.0f, (fj6.a0 ? 5 : 3) | 48, 22.0f, 22.0f, 22.0f, 0.0f));
        uieVar.b(fj6.M0(2131745656, null), fj6.M0(2131745657, null), true, false);
        uieVar.setOnClickListener(new xs8(this, (byte) 29));
        linearLayout2.addView(uieVar, euh.t(-1, -2, 55, 0, 16, 0, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(1);
        linearLayout.addView(linearLayout3, euh.r(-1, -2, 80));
        w61 h = mob.h(24, uleVar, context, true);
        this.o1 = h;
        h.setOnClickListener(new rz8(this, yn9Var, (byte) 13));
        h.i(fj6.M0(2131745680, null), false, true);
        linearLayout3.addView(h, euh.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        if (ukVar != null) {
            A0(uk.j(ukVar.b, ukVar.a), !ukVar.l(), true, false);
        } else {
            A0(uk.j(0L, vkVar2), false, true, false);
        }
        this.Q = linearLayout;
        editTextBoldCursor.addTextChangedListener(new i25(this, (byte) 22));
    }

    public final void A0(uk ukVar, boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        boolean z6;
        int i;
        int i2;
        uk ukVar2;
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
        uk ukVar3;
        vk vkVar = vk.b;
        vk vkVar2 = vk.a;
        uk ukVar4 = this.x1;
        int i3 = this.y1;
        this.y1 = 0;
        if (ukVar != null) {
            this.x1 = ukVar;
        } else {
            this.x1 = uk.j(0L, ukVar4.a);
            this.y1 |= 1;
        }
        long j = z0().b;
        uk ukVar5 = this.x1;
        if (j < ukVar5.b) {
            this.y1 |= 4;
        }
        if (!ukVar5.l()) {
            uk ukVar6 = this.x1;
            if (ukVar6.a == vkVar) {
                ukVar3 = this.v1;
            } else {
                ukVar3 = this.t1;
            }
            if (ukVar3.b > ukVar6.b) {
                this.y1 |= 2;
            }
        }
        if (!z2 && ukVar4.a == this.x1.a) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z2 && ukVar4.b == this.x1.b) {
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
            w48 w48Var = this.k1;
            if ((this.y1 & (-9)) == 0) {
                f11 = 0.0f;
            } else {
                f11 = 1.0f;
            }
            w48Var.a(f11);
        }
        if (z4) {
            ImageView imageView = this.s1;
            vo voVar = this.n1;
            EditTextBoldCursor editTextBoldCursor = this.l1;
            i = 0;
            vk vkVar3 = this.x1.a;
            if (vkVar3 == vkVar2) {
                voVar.c(fj6.M0(2131745651, null), z3, true);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(z0().a()).length())});
            } else if (vkVar3 == vkVar) {
                voVar.c(fj6.M0(2131745650, null), z3, true);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(z0().a()).length() + 3)});
            }
            ki2 ki2Var = this.q1.c;
            if (this.x1.a == vkVar) {
                z8 = true;
            } else {
                z8 = false;
            }
            ki2Var.a(z8, z3);
            ImageView imageView2 = this.r1;
            if (z3) {
                ViewPropertyAnimator animate = imageView2.animate();
                if (this.x1.a == vkVar2) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f5);
                if (this.x1.a == vkVar2) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f6);
                if (this.x1.a == vkVar2) {
                    f7 = 1.0f;
                } else {
                    f7 = 0.0f;
                }
                scaleX.scaleY(f7).setDuration(180L).start();
                ViewPropertyAnimator animate2 = imageView.animate();
                if (this.x1.a == vkVar) {
                    f8 = 1.0f;
                } else {
                    f8 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f8);
                if (this.x1.a == vkVar) {
                    f9 = 1.0f;
                } else {
                    f9 = 0.0f;
                }
                ViewPropertyAnimator scaleX2 = alpha2.scaleX(f9);
                if (this.x1.a == vkVar) {
                    f10 = 1.0f;
                } else {
                    f10 = 0.0f;
                }
                scaleX2.scaleY(f10).setDuration(180L).start();
            } else {
                if (this.x1.a == vkVar2) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                imageView2.setAlpha(f3);
                if (this.x1.a == vkVar) {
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
            w48 w48Var2 = this.k1;
            int i4 = this.y1;
            if ((i4 & 4) != 0) {
                Object[] objArr = new Object[1];
                objArr[i] = z0().g();
                w48Var2.setText(fj6.a0(null, null, 2131745653, objArr));
            } else {
                int i5 = i4 & 2;
                uk ukVar7 = this.x1;
                if (i5 != 0) {
                    if (ukVar7.a == vkVar) {
                        ukVar2 = this.v1;
                    } else {
                        ukVar2 = this.t1;
                    }
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = ukVar2.g();
                    w48Var2.setText(fj6.a0(null, null, 2131745652, objArr2));
                } else {
                    if (ukVar7.a == vkVar2) {
                        i2 = 2131745655;
                    } else {
                        i2 = 2131745654;
                    }
                    w48Var2.setText(fj6.M0(i2, null));
                }
            }
        }
        if (z4 || z5 || z6) {
            w61 w61Var = this.o1;
            if (this.y1 == 0 && this.x1.b > 0) {
                z7 = 1;
            } else {
                z7 = i;
            }
            if (w61Var.h0 != z7) {
                w61Var.setEnabled(z7);
                w61Var.setClickable(z7);
                if (z3) {
                    ViewPropertyAnimator animate3 = w61Var.animate();
                    if (z7 != 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.6f;
                    }
                    nu8.t(animate3, f2, 180L);
                } else {
                    if (z7 != 0) {
                        f = 1.0f;
                    } else {
                        f = 0.6f;
                    }
                    w61Var.setAlpha(f);
                }
            }
        }
        if (z4 || z5) {
            ss ssVar = mk7.w1(this.a).r4;
            uk ukVar8 = this.x1;
            vk vkVar4 = ukVar8.a;
            if (vkVar4 == vkVar2) {
                this.m1.setText(nm.X2(fj6.G((int) uk.j((ukVar8.b * ssVar.m.f()) / 1000, ukVar8.a).a(), "ResellGiftInfo", new Object[i])));
            } else if (vkVar4 == vkVar) {
                this.m1.setText(nm.X2(fj6.a0(null, null, 2131745660, uk.j((ukVar8.b * ssVar.n.f()) / 1000, ukVar8.a).b())));
            }
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            vk vkVar5 = this.x1.a;
            int i6 = this.a;
            if (vkVar5 == vkVar) {
                d = mk7.w1(i6).r4.k.i;
            } else {
                d = mk7.w1(i6).r4.K3.i * 1.0E-5d;
            }
            ck0.h();
            sb.append(ck0.f("USD", 2, (long) (this.x1.c() * d * 100.0d), false));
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
        nm.i3(new l8a(this, (byte) 9), 50L);
    }

    public final uk z0() {
        if (this.x1.a == vk.b) {
            return this.w1;
        }
        return this.u1;
    }
}
