package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class dla extends jz0 {
    public final l98 k1;
    public final EditTextBoldCursor l1;
    public final TextView m1;
    public final ko n1;
    public final f71 o1;
    public final ko p1;
    public final g3c q1;
    public final ImageView r1;
    public final ImageView s1;
    public final jk t1;
    public final jk u1;
    public final jk v1;
    public final jk w1;
    public jk x1;
    public int y1;

    public dla(Context context, f6c f6cVar, int i, jk jkVar, tv9 tv9Var) {
        super(1, f6cVar, context, true);
        boolean z;
        float f;
        this.a = i;
        this.R0 = true;
        this.y = true;
        hs hsVar = ep7.s1(i).q4;
        long max = Math.max(hsVar.q.f(), 10000000L);
        kk kkVar = kk.b;
        this.v1 = jk.j(max, kkVar);
        this.w1 = jk.j(hsVar.r.f(), kkVar);
        kk kkVar2 = kk.a;
        this.t1 = jk.h(hsVar.o.f(), kkVar2);
        this.u1 = jk.h(hsVar.p.f(), kkVar2);
        G(j6c.b5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout k = le9.k(context, 0);
        linearLayout.addView(k, zdf.t(-1, 56, 55, 0, 0, 0, 0));
        ko koVar = new ko(context, false, false, false);
        this.n1 = koVar;
        int i2 = j6c.A6;
        m7c.U(koVar, i2, null);
        koVar.setTextSize(cm.M(20.0f));
        koVar.setGravity(8388627);
        koVar.setTypeface(cm.o());
        k.addView(koVar, zdf.q(-1, -1, 1.0f, 119, 22, 0, 22, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, zdf.l(1.0f, -1, -2));
        l98 l98Var = new l98(context, null);
        this.k1 = l98Var;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.l1 = editTextBoldCursor;
        editTextBoldCursor.setCursorSize(cm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setImeOptions(268435462);
        editTextBoldCursor.setTextSize(1, 17.0f);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(cm.M(42.0f), cm.M(16.0f), cm.M(16.0f), cm.M(16.0f));
        m7c.X(editTextBoldCursor, i2, null);
        editTextBoldCursor.requestFocus();
        l98Var.setLeftPadding(cm.M(28.0f));
        l98Var.e(editTextBoldCursor);
        if (jkVar != null && !jkVar.l()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        l98Var.b(1.0f, f, false);
        l98Var.setForceUseCenter2(true);
        editTextBoldCursor.setOnFocusChangeListener(new qu0(this, (byte) 18));
        l98Var.addView(editTextBoldCursor, zdf.e(-1, -2, 48));
        linearLayout2.addView(l98Var, zdf.k(18.0f, 0.0f, 18.0f, 0.0f, -1, 58));
        ImageView imageView = new ImageView(context);
        this.r1 = imageView;
        imageView.setImageResource(2131232790);
        l98Var.addView(imageView, zdf.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.s1 = imageView2;
        imageView2.setImageResource(2131231970);
        l98Var.addView(imageView2, zdf.d(22, 22.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        ko koVar2 = new ko(context, false, false, false);
        this.p1 = koVar2;
        int i3 = j6c.s6;
        m7c.U(koVar2, i3, null);
        koVar2.setTextSize(cm.M(13.0f));
        koVar2.setGravity(5);
        l98Var.addView(koVar2, zdf.d(-2, -1.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        TextView textView = new TextView(context);
        this.m1 = textView;
        m7c.X(textView, i3, null);
        textView.setTextSize(1, 13.0f);
        linearLayout2.addView(textView, zdf.t(-1, -2, 55, 33, 4, 33, 0));
        g3c g3cVar = new g3c(context);
        this.q1 = g3cVar;
        g3cVar.c.setLayoutParams(zdf.d(20, 20.0f, (on6.a0 ? 5 : 3) | 48, 22.0f, 22.0f, 22.0f, 0.0f));
        g3cVar.b(on6.M0(2131745731, null), on6.M0(2131745732, null), true, false);
        g3cVar.setOnClickListener(new b19(this, (byte) 27));
        linearLayout2.addView(g3cVar, zdf.t(-1, -2, 55, 0, 16, 0, 16));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(1);
        linearLayout.addView(linearLayout3, zdf.r(-1, -2, 80));
        f71 f2 = cyb.f(24, f6cVar, context, true);
        this.o1 = f2;
        f2.setOnClickListener(new g59(this, tv9Var, (byte) 13));
        f2.i(on6.M0(2131745755, null), false, true);
        linearLayout3.addView(f2, zdf.k(18.0f, 0.0f, 18.0f, 8.0f, -1, 48));
        if (jkVar != null) {
            y0(jk.j(jkVar.b, jkVar.a), !jkVar.l(), true, false);
        } else {
            y0(jk.j(0L, kkVar2), false, true, false);
        }
        this.Q = linearLayout;
        editTextBoldCursor.addTextChangedListener(new xr6(this, (byte) 15));
    }

    @Override
    public final void show() {
        super.show();
        cm.g3(new cla(this, (byte) 0), 50L);
    }

    public final jk x0() {
        if (this.x1.a == kk.b) {
            return this.w1;
        }
        return this.u1;
    }

    public final void y0(jk jkVar, boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        boolean z6;
        int i;
        int i2;
        jk jkVar2;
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
        jk jkVar3;
        kk kkVar = kk.b;
        kk kkVar2 = kk.a;
        jk jkVar4 = this.x1;
        int i3 = this.y1;
        this.y1 = 0;
        if (jkVar != null) {
            this.x1 = jkVar;
        } else {
            this.x1 = jk.j(0L, jkVar4.a);
            this.y1 |= 1;
        }
        long j = x0().b;
        jk jkVar5 = this.x1;
        if (j < jkVar5.b) {
            this.y1 |= 4;
        }
        if (!jkVar5.l()) {
            jk jkVar6 = this.x1;
            if (jkVar6.a == kkVar) {
                jkVar3 = this.v1;
            } else {
                jkVar3 = this.t1;
            }
            if (jkVar3.b > jkVar6.b) {
                this.y1 |= 2;
            }
        }
        if (!z2 && jkVar4.a == this.x1.a) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z2 && jkVar4.b == this.x1.b) {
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
            l98 l98Var = this.k1;
            if ((this.y1 & (-9)) == 0) {
                f11 = 0.0f;
            } else {
                f11 = 1.0f;
            }
            l98Var.a(f11);
        }
        if (z4) {
            ImageView imageView = this.s1;
            ko koVar = this.n1;
            EditTextBoldCursor editTextBoldCursor = this.l1;
            i = 0;
            kk kkVar3 = this.x1.a;
            if (kkVar3 == kkVar2) {
                koVar.c(on6.M0(2131745726, null), z3, true);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(x0().a()).length())});
            } else if (kkVar3 == kkVar) {
                koVar.c(on6.M0(2131745725, null), z3, true);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(x0().a()).length() + 3)});
            }
            ck2 ck2Var = this.q1.c;
            if (this.x1.a == kkVar) {
                z8 = true;
            } else {
                z8 = false;
            }
            ck2Var.a(z8, z3);
            ImageView imageView2 = this.r1;
            if (z3) {
                ViewPropertyAnimator animate = imageView2.animate();
                if (this.x1.a == kkVar2) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f5);
                if (this.x1.a == kkVar2) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f6);
                if (this.x1.a == kkVar2) {
                    f7 = 1.0f;
                } else {
                    f7 = 0.0f;
                }
                scaleX.scaleY(f7).setDuration(180L).start();
                ViewPropertyAnimator animate2 = imageView.animate();
                if (this.x1.a == kkVar) {
                    f8 = 1.0f;
                } else {
                    f8 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f8);
                if (this.x1.a == kkVar) {
                    f9 = 1.0f;
                } else {
                    f9 = 0.0f;
                }
                ViewPropertyAnimator scaleX2 = alpha2.scaleX(f9);
                if (this.x1.a == kkVar) {
                    f10 = 1.0f;
                } else {
                    f10 = 0.0f;
                }
                scaleX2.scaleY(f10).setDuration(180L).start();
            } else {
                if (this.x1.a == kkVar2) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                imageView2.setAlpha(f3);
                if (this.x1.a == kkVar) {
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
            l98 l98Var2 = this.k1;
            int i4 = this.y1;
            if ((i4 & 4) != 0) {
                Object[] objArr = new Object[1];
                objArr[i] = x0().g();
                l98Var2.setText(on6.a0(null, null, 2131745728, objArr));
            } else {
                int i5 = i4 & 2;
                jk jkVar7 = this.x1;
                if (i5 != 0) {
                    if (jkVar7.a == kkVar) {
                        jkVar2 = this.v1;
                    } else {
                        jkVar2 = this.t1;
                    }
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = jkVar2.g();
                    l98Var2.setText(on6.a0(null, null, 2131745727, objArr2));
                } else {
                    if (jkVar7.a == kkVar2) {
                        i2 = 2131745730;
                    } else {
                        i2 = 2131745729;
                    }
                    l98Var2.setText(on6.M0(i2, null));
                }
            }
        }
        if (z4 || z5 || z6) {
            f71 f71Var = this.o1;
            if (this.y1 == 0 && this.x1.b > 0) {
                z7 = 1;
            } else {
                z7 = i;
            }
            if (f71Var.h0 != z7) {
                f71Var.setEnabled(z7);
                f71Var.setClickable(z7);
                if (z3) {
                    ViewPropertyAnimator animate3 = f71Var.animate();
                    if (z7 != 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.6f;
                    }
                    wz8.t(animate3, f2, 180L);
                } else {
                    if (z7 != 0) {
                        f = 1.0f;
                    } else {
                        f = 0.6f;
                    }
                    f71Var.setAlpha(f);
                }
            }
        }
        if (z4 || z5) {
            hs hsVar = ep7.s1(this.a).q4;
            jk jkVar8 = this.x1;
            kk kkVar4 = jkVar8.a;
            if (kkVar4 == kkVar2) {
                this.m1.setText(cm.V2(on6.G((int) jk.j((jkVar8.b * hsVar.m.f()) / 1000, jkVar8.a).a(), "ResellGiftInfo", new Object[i])));
            } else if (kkVar4 == kkVar) {
                this.m1.setText(cm.V2(on6.a0(null, null, 2131745735, jk.j((jkVar8.b * hsVar.n.f()) / 1000, jkVar8.a).b())));
            }
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            kk kkVar5 = this.x1.a;
            int i6 = this.a;
            if (kkVar5 == kkVar) {
                d = ep7.s1(i6).q4.k.i;
            } else {
                d = ep7.s1(i6).q4.C3.i * 1.0E-5d;
            }
            yj0.h();
            sb.append(yj0.f("USD", 2, (long) (this.x1.c() * d * 100.0d), false));
            this.p1.c(sb, z3, true);
        }
        if (z && z5) {
            String b = this.x1.b();
            this.l1.setText(b);
            this.l1.setSelection(b.length());
        }
    }
}
