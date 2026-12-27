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
public final class o75 extends d01 {
    public static final int[] F1 = {21600, 43200, 86400, 129600, 172800, 259200};
    public int A1;
    public int B1;
    public final mab C1;
    public final hr2[] D1;
    public final hr2[] E1;
    public final ah0 k1;
    public final TL_stars.TL_starGiftUnique l1;
    public final String m1;
    public final long n1;
    public final bu5 o1;
    public final TextView p1;
    public final EditTextBoldCursor q1;
    public final TextView r1;
    public final TextView s1;
    public final TextView t1;
    public final z71 u1;
    public final ip v1;
    public final ImageView w1;
    public final ImageView x1;
    public final g4a y1;
    public hl z1;

    public o75(final int r29, final long r30, defpackage.mab r32, final defpackage.krd r33, final android.content.Context r34, org.telegram.tgnet.tl.TL_stars.TL_starGiftUnique r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o75.<init>(int, long, mab, krd, android.content.Context, org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique):void");
    }

    public final void A0(hl hlVar, boolean z, boolean z2, boolean z3) {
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
        hr2[] hr2VarArr;
        double d;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i7;
        hl hlVar2 = hlVar;
        il ilVar = il.a;
        il ilVar2 = il.b;
        hl hlVar3 = this.z1;
        int i8 = this.B1;
        this.B1 = 0;
        if (hlVar2 != null) {
            this.z1 = hlVar2;
        } else {
            hlVar2 = hl.j(0L, hlVar3.a);
            this.z1 = hlVar2;
            this.B1 |= 1;
        }
        long j = ((hl) ((sa7[]) this.y1.b)[hlVar2.a.ordinal()].c).b;
        hl hlVar4 = this.z1;
        if (j < hlVar4.b) {
            this.B1 |= 4;
        }
        if (!hlVar4.l() && ((hl) ((sa7[]) this.y1.b)[this.z1.a.ordinal()].b).b > this.z1.b) {
            this.B1 |= 2;
        }
        if (!z2 && hlVar3.a == this.z1.a) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z2 && hlVar3.b == this.z1.b) {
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
            g4a g4aVar = this.y1;
            TextView textView = this.t1;
            EditTextBoldCursor editTextBoldCursor = this.q1;
            bu5 bu5Var = this.o1;
            boolean z9 = false;
            if (bu5Var != null) {
                if (this.z1.a == ilVar) {
                    i7 = 0;
                } else {
                    i7 = 1;
                }
                bu5Var.a(i7, z3);
            }
            String s = dm3.s(this.n1);
            il ilVar3 = this.z1.a;
            if (ilVar3 == ilVar) {
                de9.q(null, null, 2131749577, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((hl) ((sa7[]) g4aVar.b)[this.z1.a.ordinal()].c).a()).length())});
            } else if (ilVar3 == ilVar2) {
                de9.q(null, null, 2131749576, new Object[]{s}, textView);
                editTextBoldCursor.setInputType(8194);
                editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Long.toString(((hl) ((sa7[]) g4aVar.b)[this.z1.a.ordinal()].c).a()).length() + 3)});
            }
            ImageView imageView2 = this.w1;
            float f7 = 0.0f;
            if (z3) {
                ViewPropertyAnimator animate = imageView2.animate();
                if (this.z1.a == ilVar) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f2);
                if (this.z1.a == ilVar) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f3);
                if (this.z1.a == ilVar) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                scaleX.scaleY(f4).setDuration(180L).start();
                ViewPropertyAnimator animate2 = imageView.animate();
                if (this.z1.a == ilVar2) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f5);
                if (this.z1.a == ilVar2) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                ViewPropertyAnimator scaleX2 = alpha2.scaleX(f6);
                if (this.z1.a == ilVar2) {
                    f7 = 1.0f;
                }
                scaleX2.scaleY(f7).setDuration(180L).start();
            } else {
                if (this.z1.a == ilVar) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                imageView2.setAlpha(f);
                if (this.z1.a == ilVar2) {
                    f7 = 1.0f;
                }
                imageView.setAlpha(f7);
            }
            ah0 ah0Var = this.k1;
            r16 = z9;
            if (ah0Var != null) {
                il ilVar4 = this.z1.a;
                r16 = z9;
                if (ah0Var.e != ilVar4) {
                    ah0Var.e = ilVar4;
                    ah0Var.b();
                    r16 = z9;
                }
            }
        } else {
            r16 = 0;
        }
        if (z4 || z6) {
            if (this.z1.a == ilVar) {
                i = 2131749547;
            } else {
                i = 2131749539;
            }
            this.p1.setText(qo6.M0(i, null));
            g4a g4aVar2 = this.y1;
            String str = this.m1;
            TextView textView2 = this.r1;
            il ilVar5 = this.z1.a;
            int i9 = this.B1;
            if ((i9 & 4) != 0) {
                if (ilVar5 == ilVar) {
                    i6 = 2131749545;
                } else {
                    i6 = 2131749537;
                }
                Object[] objArr = new Object[2];
                objArr[r16] = ((hl) ((sa7[]) g4aVar2.b)[ilVar5.ordinal()].c).o(2).d();
                objArr[1] = str;
                de9.q(null, null, i6, objArr, textView2);
            } else if ((i9 & 2) != 0) {
                if (ilVar5 == ilVar) {
                    i3 = 2131749544;
                } else {
                    i3 = 2131749536;
                }
                Object[] objArr2 = new Object[2];
                objArr2[r16] = ((hl) ((sa7[]) g4aVar2.b)[ilVar5.ordinal()].b).p().d();
                objArr2[1] = str;
                de9.q(null, null, i3, objArr2, textView2);
            } else {
                if (ilVar5 == ilVar) {
                    i2 = 2131749546;
                } else {
                    i2 = 2131749538;
                }
                Object[] objArr3 = new Object[1];
                objArr3[r16] = str;
                de9.q(null, null, i2, objArr3, textView2);
            }
            if ((this.B1 & (-9)) != 0) {
                z7 = true;
            } else {
                z7 = r16;
            }
            if (z7) {
                i4 = ord.k7;
            } else {
                i4 = ord.s6;
            }
            qsd.X(textView2, i4, this.K0);
            EditTextBoldCursor editTextBoldCursor2 = this.q1;
            if (z7) {
                i5 = ord.k7;
            } else {
                i5 = ord.A6;
            }
            qsd.X(editTextBoldCursor2, i5, this.K0);
        }
        if (z4 || z5 || z6) {
            hl hlVar5 = this.z1;
            if (hlVar5.a == ilVar2) {
                z8 = true;
            } else {
                z8 = r16;
            }
            z71 z71Var = this.u1;
            if (z8) {
                E = hlVar5.b();
            } else {
                E = qo6.E(hlVar5.a(), ',');
            }
            Object[] objArr4 = new Object[1];
            objArr4[r16] = E;
            String a0 = qo6.a0(null, null, 2131749581, objArr4);
            if (z8) {
                hr2VarArr = this.E1;
            } else {
                hr2VarArr = this.D1;
            }
            z71Var.i(wib.B1(wib.h1(z8, a0, hr2VarArr), z8), z3, true);
            z0(z3);
        }
        if (z4 || z5) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            il ilVar6 = this.z1.a;
            int i10 = this.a;
            if (ilVar6 == ilVar2) {
                d = kq7.w1(i10).r4.k.i;
            } else {
                d = kq7.w1(i10).r4.J3.i * 1.0E-5d;
            }
            vk0.h();
            sb.append(vk0.f("USD", 2, (long) (this.z1.c() * d * 100.0d), r16));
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
            String G = qo6.G(i / 3600, "GiftOfferHours", new Object[0]);
            TextView textView = this.s1;
            textView.setText(G);
            Drawable mutate = getContext().getResources().getDrawable(2131230877).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(ord.u0(ord.i6, this.K0), PorterDuff.Mode.SRC_IN));
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, mutate, (Drawable) null);
        }
        z0(z);
    }

    @Override
    public final void show() {
        super.show();
        an.i3(new bp4(this, (byte) 25), 50L);
    }

    public final void z0(boolean z) {
        boolean z2;
        if (this.B1 == 0 && this.z1.b > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        z71 z71Var = this.u1;
        if (z71Var.h0 != z2) {
            z71Var.setEnabled(z2);
            z71Var.setClickable(z2);
            float f = 0.6f;
            if (z) {
                ViewPropertyAnimator animate = z71Var.animate();
                if (z2) {
                    f = 1.0f;
                }
                g19.t(animate, f, 180L);
                return;
            }
            if (z2) {
                f = 1.0f;
            }
            z71Var.setAlpha(f);
        }
    }
}
