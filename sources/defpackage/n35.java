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
public final class n35 extends dz0 {
    public static final int[] F1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public int A1;
    public int B1;
    public final lza C1;
    public final so2[] D1;
    public final so2[] E1;
    public final hg0 k1;
    public final TL_stars.TL_starGiftUnique l1;
    public final String m1;
    public final long n1;
    public final mo5 o1;
    public final TextView p1;
    public final EditTextBoldCursor q1;
    public final TextView r1;
    public final TextView s1;
    public final TextView t1;
    public final v61 u1;
    public final vo v1;
    public final ImageView w1;
    public final ImageView x1;
    public final yu9 y1;
    public uk z1;

    public n35(final int r29, final long r30, defpackage.lza r32, final defpackage.wie r33, final android.content.Context r34, org.telegram.tgnet.tl.TL_stars.TL_starGiftUnique r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n35.<init>(int, long, lza, wie, android.content.Context, org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique):void");
    }

    public final void A0(uk ukVar, boolean z, boolean z2, boolean z3) {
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
        so2[] so2VarArr;
        double d;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i7;
        uk ukVar2 = ukVar;
        vk vkVar = vk.a;
        vk vkVar2 = vk.b;
        uk ukVar3 = this.z1;
        int i8 = this.B1;
        this.B1 = 0;
        if (ukVar2 != null) {
            this.z1 = ukVar2;
        } else {
            ukVar2 = uk.j(0L, ukVar3.a);
            this.z1 = ukVar2;
            this.B1 |= 1;
        }
        long j = ((uk) ((v37[]) this.y1.b)[ukVar2.a.ordinal()].c).b;
        uk ukVar4 = this.z1;
        if (j < ukVar4.b) {
            this.B1 |= 4;
        }
        if (!ukVar4.l() && ((uk) ((v37[]) this.y1.b)[this.z1.a.ordinal()].b).b > this.z1.b) {
            this.B1 |= 2;
        }
        if (!z2 && ukVar3.a == this.z1.a) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z2 && ukVar3.b == this.z1.b) {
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
            yu9 yu9Var = this.y1;
            TextView textView = this.t1;
            EditTextBoldCursor editTextBoldCursor = this.q1;
            mo5 mo5Var = this.o1;
            boolean z9 = false;
            if (mo5Var != null) {
                if (this.z1.a == vkVar) {
                    i7 = 0;
                } else {
                    i7 = 1;
                }
                mo5Var.a(i7, z3);
            }
            String s = fj3.s(this.n1);
            vk vkVar3 = this.z1.a;
            if (vkVar3 == vkVar) {
                g59.q(null, null, 2131749577, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((uk) ((v37[]) yu9Var.b)[this.z1.a.ordinal()].c).a()).length())});
            } else if (vkVar3 == vkVar2) {
                g59.q(null, null, 2131749576, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((uk) ((v37[]) yu9Var.b)[this.z1.a.ordinal()].c).a()).length() + 3)});
            }
            ImageView imageView2 = this.w1;
            float f7 = 0.0f;
            if (z3) {
                ViewPropertyAnimator animate = imageView2.animate();
                if (this.z1.a == vkVar) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f2);
                if (this.z1.a == vkVar) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f3);
                if (this.z1.a == vkVar) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                scaleX.scaleY(f4).setDuration(180L).start();
                ViewPropertyAnimator animate2 = imageView.animate();
                if (this.z1.a == vkVar2) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f5);
                if (this.z1.a == vkVar2) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                ViewPropertyAnimator scaleX2 = alpha2.scaleX(f6);
                if (this.z1.a == vkVar2) {
                    f7 = 1.0f;
                }
                scaleX2.scaleY(f7).setDuration(180L).start();
            } else {
                if (this.z1.a == vkVar) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                imageView2.setAlpha(f);
                if (this.z1.a == vkVar2) {
                    f7 = 1.0f;
                }
                imageView.setAlpha(f7);
            }
            hg0 hg0Var = this.k1;
            r16 = z9;
            if (hg0Var != null) {
                vk vkVar4 = this.z1.a;
                r16 = z9;
                if (hg0Var.e != vkVar4) {
                    hg0Var.e = vkVar4;
                    hg0Var.b();
                    r16 = z9;
                }
            }
        } else {
            r16 = 0;
        }
        if (z4 || z6) {
            if (this.z1.a == vkVar) {
                i = 2131749547;
            } else {
                i = 2131749539;
            }
            this.p1.setText(ki6.M0(i, null));
            yu9 yu9Var2 = this.y1;
            String str = this.m1;
            TextView textView2 = this.r1;
            vk vkVar5 = this.z1.a;
            int i9 = this.B1;
            if ((i9 & 4) != 0) {
                if (vkVar5 == vkVar) {
                    i6 = 2131749545;
                } else {
                    i6 = 2131749537;
                }
                Object[] objArr = new Object[2];
                objArr[r16] = ((uk) ((v37[]) yu9Var2.b)[vkVar5.ordinal()].c).o(2).d();
                objArr[1] = str;
                g59.q(null, null, i6, objArr, textView2);
            } else if ((i9 & 2) != 0) {
                if (vkVar5 == vkVar) {
                    i3 = 2131749544;
                } else {
                    i3 = 2131749536;
                }
                Object[] objArr2 = new Object[2];
                objArr2[r16] = ((uk) ((v37[]) yu9Var2.b)[vkVar5.ordinal()].b).p().d();
                objArr2[1] = str;
                g59.q(null, null, i3, objArr2, textView2);
            } else {
                if (vkVar5 == vkVar) {
                    i2 = 2131749546;
                } else {
                    i2 = 2131749538;
                }
                Object[] objArr3 = new Object[1];
                objArr3[r16] = str;
                g59.q(null, null, i2, objArr3, textView2);
            }
            if ((this.B1 & (-9)) != 0) {
                z7 = true;
            } else {
                z7 = r16;
            }
            if (z7) {
                i4 = aje.k7;
            } else {
                i4 = aje.s6;
            }
            cke.X(textView2, i4, this.K0);
            EditTextBoldCursor editTextBoldCursor2 = this.q1;
            if (z7) {
                i5 = aje.k7;
            } else {
                i5 = aje.A6;
            }
            cke.X(editTextBoldCursor2, i5, this.K0);
        }
        if (z4 || z5 || z6) {
            uk ukVar5 = this.z1;
            if (ukVar5.a == vkVar2) {
                z8 = true;
            } else {
                z8 = r16;
            }
            v61 v61Var = this.u1;
            if (z8) {
                E = ukVar5.b();
            } else {
                E = ki6.E(ukVar5.a(), ',');
            }
            Object[] objArr4 = new Object[1];
            objArr4[r16] = E;
            String a0 = ki6.a0(null, null, 2131749581, objArr4);
            if (z8) {
                so2VarArr = this.E1;
            } else {
                so2VarArr = this.D1;
            }
            v61Var.i(s7b.B1(s7b.h1(z8, a0, so2VarArr), z8), z3, true);
            z0(z3);
        }
        if (z4 || z5) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            vk vkVar6 = this.z1.a;
            int i10 = this.a;
            if (vkVar6 == vkVar2) {
                d = gj7.w1(i10).r4.k.i;
            } else {
                d = gj7.w1(i10).r4.I3.i * 1.0E-5d;
            }
            ck0.h();
            sb.append(ck0.f("USD", 2, (long) (this.z1.c() * d * 100.0d), r16));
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
            String G = ki6.G(i / 3600, "GiftOfferHours", new Object[0]);
            TextView textView = this.s1;
            textView.setText(G);
            Drawable mutate = getContext().getResources().getDrawable(2131230877).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(aje.u0(aje.i6, this.K0), PorterDuff.Mode.SRC_IN));
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
        }
        z0(z);
    }

    @Override
    public final void show() {
        super.show();
        nm.i3(new zk4(this, (byte) 27), 50L);
    }

    public final void z0(boolean z) {
        boolean z2;
        if (this.B1 == 0 && this.z1.b > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        v61 v61Var = this.u1;
        if (v61Var.h0 != z2) {
            v61Var.setEnabled(z2);
            v61Var.setClickable(z2);
            float f = 0.6f;
            if (z) {
                ViewPropertyAnimator animate = v61Var.animate();
                if (z2) {
                    f = 1.0f;
                }
                vs8.t(animate, f, 180L);
                return;
            }
            if (z2) {
                f = 1.0f;
            }
            v61Var.setAlpha(f);
        }
    }
}
