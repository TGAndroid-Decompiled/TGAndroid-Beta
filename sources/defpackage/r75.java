package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class r75 extends h01 {
    public static final int[] F1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public int A1;
    public int B1;
    public final u9b C1;
    public final nr2[] D1;
    public final nr2[] E1;
    public final dh0 k1;
    public final TL_stars.TL_starGiftUnique l1;
    public final String m1;
    public final long n1;
    public final gu5 o1;
    public final TextView p1;
    public final EditTextBoldCursor q1;
    public final TextView r1;
    public final TextView s1;
    public final TextView t1;
    public final d81 u1;
    public final kp v1;
    public final ImageView w1;
    public final ImageView x1;
    public final m3a y1;
    public jl z1;

    public r75(final int r29, final long r30, defpackage.u9b r32, final defpackage.z6c r33, final android.content.Context r34, org.telegram.tgnet.tl.TL_stars.TL_starGiftUnique r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r75.<init>(int, long, u9b, z6c, android.content.Context, org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique):void");
    }

    public final void A0(jl jlVar, boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        boolean z6;
        ?? r16;
        int i;
        int i2;
        int i3;
        boolean z7;
        int i4;
        int i5;
        int i6;
        boolean z8;
        String E;
        nr2[] nr2VarArr;
        double d;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i7;
        jl jlVar2 = jlVar;
        kl klVar = kl.a;
        kl klVar2 = kl.b;
        jl jlVar3 = this.z1;
        int i8 = this.B1;
        this.B1 = 0;
        if (jlVar2 != null) {
            this.z1 = jlVar2;
        } else {
            jlVar2 = jl.j(0L, jlVar3.a);
            this.z1 = jlVar2;
            this.B1 |= 1;
        }
        long j = ((jl) ((la7[]) this.y1.b)[jlVar2.a.ordinal()].c).b;
        jl jlVar4 = this.z1;
        if (j < jlVar4.b) {
            this.B1 |= 4;
        }
        if (!jlVar4.l() && ((jl) ((la7[]) this.y1.b)[this.z1.a.ordinal()].b).b > this.z1.b) {
            this.B1 |= 2;
        }
        if (!z2 && jlVar3.a == this.z1.a) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z2 && jlVar3.b == this.z1.b) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!z2 && i8 == this.B1) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (z4) {
            ImageView imageView = this.x1;
            m3a m3aVar = this.y1;
            TextView textView = this.t1;
            EditTextBoldCursor editTextBoldCursor = this.q1;
            gu5 gu5Var = this.o1;
            boolean z9 = false;
            if (gu5Var != null) {
                if (this.z1.a == klVar) {
                    i7 = 0;
                } else {
                    i7 = 1;
                }
                gu5Var.a(i7, z3);
            }
            String s = im3.s(this.n1);
            kl klVar3 = this.z1.a;
            if (klVar3 == klVar) {
                hd9.q(null, null, 2131749577, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((jl) ((la7[]) m3aVar.b)[this.z1.a.ordinal()].c).a()).length())});
            } else if (klVar3 == klVar2) {
                hd9.q(null, null, 2131749576, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((jl) ((la7[]) m3aVar.b)[this.z1.a.ordinal()].c).a()).length() + 3)});
            }
            ImageView imageView2 = this.w1;
            float f7 = 0.0f;
            if (z3) {
                ViewPropertyAnimator animate = imageView2.animate();
                if (this.z1.a == klVar) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f2);
                if (this.z1.a == klVar) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f3);
                if (this.z1.a == klVar) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                scaleX.scaleY(f4).setDuration(180L).start();
                ViewPropertyAnimator animate2 = imageView.animate();
                if (this.z1.a == klVar2) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f5);
                if (this.z1.a == klVar2) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                ViewPropertyAnimator scaleX2 = alpha2.scaleX(f6);
                if (this.z1.a == klVar2) {
                    f7 = 1.0f;
                }
                scaleX2.scaleY(f7).setDuration(180L).start();
            } else {
                if (this.z1.a == klVar) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                imageView2.setAlpha(f);
                if (this.z1.a == klVar2) {
                    f7 = 1.0f;
                }
                imageView.setAlpha(f7);
            }
            dh0 dh0Var = this.k1;
            r16 = z9;
            if (dh0Var != null) {
                kl klVar4 = this.z1.a;
                r16 = z9;
                if (dh0Var.e != klVar4) {
                    dh0Var.e = klVar4;
                    dh0Var.b();
                    r16 = z9;
                }
            }
        } else {
            r16 = 0;
        }
        if (z4 || z6) {
            if (this.z1.a == klVar) {
                i = 2131749547;
            } else {
                i = 2131749539;
            }
            this.p1.setText(uo6.M0(i, null));
            m3a m3aVar2 = this.y1;
            String str = this.m1;
            TextView textView2 = this.r1;
            kl klVar5 = this.z1.a;
            int i9 = this.B1;
            if ((i9 & 4) != 0) {
                if (klVar5 == klVar) {
                    i6 = 2131749545;
                } else {
                    i6 = 2131749537;
                }
                Object[] objArr = new Object[2];
                objArr[r16] = ((jl) ((la7[]) m3aVar2.b)[klVar5.ordinal()].c).o(2).d();
                objArr[1] = str;
                hd9.q(null, null, i6, objArr, textView2);
            } else if ((i9 & 2) != 0) {
                if (klVar5 == klVar) {
                    i3 = 2131749544;
                } else {
                    i3 = 2131749536;
                }
                Object[] objArr2 = new Object[2];
                objArr2[r16] = ((jl) ((la7[]) m3aVar2.b)[klVar5.ordinal()].b).p().d();
                objArr2[1] = str;
                hd9.q(null, null, i3, objArr2, textView2);
            } else {
                if (klVar5 == klVar) {
                    i2 = 2131749546;
                } else {
                    i2 = 2131749538;
                }
                Object[] objArr3 = new Object[1];
                objArr3[r16] = str;
                hd9.q(null, null, i2, objArr3, textView2);
            }
            if ((this.B1 & (-9)) != 0) {
                z7 = true;
            } else {
                z7 = r16;
            }
            if (z7) {
                i4 = d7c.k7;
            } else {
                i4 = d7c.s6;
            }
            f8c.X(textView2, i4, this.K0);
            EditTextBoldCursor editTextBoldCursor2 = this.q1;
            if (z7) {
                i5 = d7c.k7;
            } else {
                i5 = d7c.A6;
            }
            f8c.X(editTextBoldCursor2, i5, this.K0);
        }
        if (z4 || z5 || z6) {
            jl jlVar5 = this.z1;
            if (jlVar5.a == klVar2) {
                z8 = true;
            } else {
                z8 = r16;
            }
            d81 d81Var = this.u1;
            if (z8) {
                E = jlVar5.b();
            } else {
                E = uo6.E(jlVar5.a(), ',');
            }
            Object[] objArr4 = new Object[1];
            objArr4[r16] = E;
            String a0 = uo6.a0(null, null, 2131749581, objArr4);
            if (z8) {
                nr2VarArr = this.E1;
            } else {
                nr2VarArr = this.D1;
            }
            d81Var.i(eib.B1(eib.h1(z8, a0, nr2VarArr), z8), z3, true);
            z0(z3);
        }
        if (z4 || z5) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            kl klVar6 = this.z1.a;
            int i10 = this.a;
            if (klVar6 == klVar2) {
                d = cq7.w1(i10).r4.k.i;
            } else {
                d = cq7.w1(i10).r4.H3.i * 1.0E-5d;
            }
            yk0.h();
            sb.append(yk0.f("USD", 2, (long) (this.z1.c() * d * 100.0d), r16));
            this.v1.c(sb, z3, true);
        }
        if (z && z5) {
            String b = this.z1.b();
            this.q1.setText(b);
            this.q1.setSelection(b.length());
        }
    }

    public final void B0(int i, boolean z) {
        if (this.A1 != i) {
            this.A1 = i;
            String G = uo6.G(i / 3600, "GiftOfferHours", new Object[0]);
            TextView textView = this.s1;
            textView.setText(G);
            Drawable mutate = getContext().getResources().getDrawable(2131230877).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(d7c.u0(d7c.i6, this.K0), PorterDuff.Mode.SRC_IN));
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
        }
        z0(z);
    }

    @Override
    public final void show() {
        super.show();
        cn.h3(new yo4(this, (byte) 27), 50L);
    }

    public final void z0(boolean z) {
        boolean z2;
        if (this.B1 == 0 && this.z1.b > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        d81 d81Var = this.u1;
        if (d81Var.h0 != z2) {
            d81Var.setEnabled(z2);
            d81Var.setClickable(z2);
            float f = 0.6f;
            if (z) {
                ViewPropertyAnimator animate = d81Var.animate();
                if (z2) {
                    f = 1.0f;
                }
                k09.t(animate, f, 180L);
                return;
            }
            if (z2) {
                f = 1.0f;
            }
            d81Var.setAlpha(f);
        }
    }
}
