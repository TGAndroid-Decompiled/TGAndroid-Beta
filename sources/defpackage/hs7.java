package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.LaunchActivity;
public final class hs7 extends d61 {
    public final RadialProgress2 g0;
    public TextPaint h0;
    public StaticLayout i0;
    public float j0;
    public StaticLayout k0;
    public Drawable l0;
    private Path m0;

    public hs7(qc2 qc2Var, int i, wue wueVar) {
        super(qc2Var, i, wueVar);
        this.g0 = new RadialProgress2(qc2Var, null);
    }

    @Override
    public final boolean A() {
        return X(37);
    }

    @Override
    public final boolean B() {
        return Y();
    }

    @Override
    public final boolean E(float f, float f2) {
        if (this.g0.i.q == 4) {
            if ((X(21) || X(22)) && this.s.contains(f, f2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean F(z77 z77Var) {
        return true;
    }

    @Override
    public final boolean G() {
        return X(22);
    }

    @Override
    public final void I(z77 z77Var, tl1 tl1Var) {
        ha7 ha7Var;
        wk wkVar;
        if (tl1Var != null) {
            int i = z77Var.D;
            s82 s82Var = this.a;
            if (i == 37) {
                s82Var.playSoundEffect(0);
                e T = LaunchActivity.T();
                if (T != null) {
                    new fp2(T, ((mac) z77Var.k.action).community_id, null, null).show();
                    return;
                }
                return;
            }
            boolean Y = Y();
            int i2 = this.c;
            if (Y && ((udc) z77Var.k.action).balance_too_low) {
                s82Var.playSoundEffect(0);
                fac facVar = this.i.k;
                if (facVar != null) {
                    b1d b1dVar = facVar.suggested_post;
                    if (b1dVar != null) {
                        ha7Var = ha7.b(b1dVar);
                    } else {
                        gac gacVar = facVar.action;
                        if (gacVar instanceof udc) {
                            udc udcVar = (udc) gacVar;
                            ha7Var = new ha7(wk.m(udcVar.price), udcVar.schedule_date);
                        }
                    }
                    wkVar = ha7Var.a;
                    if (wkVar == null && wkVar.a == xk.a) {
                        new c2b(s82Var.getContext(), this.d, ha7Var.a.a(), 13, xq4.h(i2, z77.E0(this.i.k)), null, z77.E0(this.i.k)).show();
                        return;
                    }
                }
                ha7Var = null;
                wkVar = ha7Var.a;
                if (wkVar == null) {
                }
            } else if (gg7.w1(i2).t4.get(z77Var.k.local_id) == null) {
                if (this.O) {
                    tl1Var.p(s82Var);
                } else {
                    tl1Var.o0(s82Var);
                }
            }
        }
    }

    @Override
    public final boolean L() {
        return !Y();
    }

    @Override
    public final void P(defpackage.z77 r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hs7.P(z77, boolean):void");
    }

    @Override
    public final boolean S() {
        if (this.g0.i.q == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final void T(z77 z77Var) {
        if (z77Var.D == 37) {
            this.o = pm.M(52.0f);
        }
    }

    @Override
    public final boolean U(Drawable drawable) {
        if (drawable != this.l0 && !super.U(drawable)) {
            return false;
        }
        return true;
    }

    public final void V(Canvas canvas, float f, float f2) {
        canvas.save();
        canvas.translate((this.n - this.H.d.getWidth()) / 2.0f, 0.0f);
        c61 c61Var = this.H;
        c61Var.a = ((this.n - c61Var.d.getWidth()) / 2.0f) + f;
        this.H.b = f2;
        TextPaint textPaint = this.g;
        int color = textPaint.getColor();
        c61 c61Var2 = this.H;
        AtomicReference atomicReference = c61Var2.g;
        StaticLayout staticLayout = c61Var2.d;
        ArrayList arrayList = c61Var2.f;
        s82 s82Var = this.a;
        ssa.g(s82Var, false, color, 0, atomicReference, 1, staticLayout, arrayList, canvas, false);
        c61 c61Var3 = this.H;
        pn.drawAnimatedEmojis(canvas, c61Var3.d, c61Var3.h, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, s82Var.K(textPaint.getColor()));
        canvas.restore();
    }

    public final float W(z77 z77Var) {
        gg7 w1;
        String str;
        if (z77Var != null) {
            try {
                if (z77Var.D == 22 && (str = (w1 = gg7.w1(this.c)).O2) != null && TextUtils.equals(z77Var.k.action.wallpaper.uploadingImage, str)) {
                    return w1.P2.r;
                }
                return 1.0f;
            } catch (Exception e) {
                qe4.g(e, true);
                return 1.0f;
            }
        }
        return 1.0f;
    }

    public final boolean X(int i) {
        z77 z77Var = this.i;
        if (z77Var != null && z77Var.D == i) {
            return true;
        }
        return false;
    }

    public final boolean Y() {
        fac facVar;
        z77 z77Var = this.i;
        if (z77Var != null && (facVar = z77Var.k) != null && (facVar.action instanceof udc)) {
            return true;
        }
        return false;
    }

    @Override
    public final int a(int i, CharSequence charSequence) {
        int a;
        z77 z77Var = this.i;
        if (charSequence != null && z77Var != null && z77Var.D == 22 && z77.E0(z77Var.k) >= 0 && (a = wj5.a(charSequence, this.g)) < i && a > i / 5.0f) {
            return a;
        }
        return i;
    }

    @Override
    public final void l(CharSequence charSequence) {
        CharSequence X2;
        long E0;
        CharSequence charSequence2;
        CharSequence charSequence3;
        boolean z;
        boolean z2;
        CharSequence a0;
        CharSequence M0;
        ArrayList<dbd> arrayList;
        TLRPC.Photo photo;
        ArrayList<dbd> arrayList2;
        CharSequence charSequence4;
        z77 z77Var = this.i;
        boolean Y = Y();
        int i = this.c;
        CharSequence charSequence5 = null;
        if (Y) {
            fac facVar = z77Var.k;
            if (((udc) facVar.action).balance_too_low && !gd2.z(i, 24, z77.E0(facVar))) {
                charSequence5 = rf6.M0(2131744569, null);
            }
            if (charSequence instanceof Spannable) {
                charSequence4 = jd2.i0(charSequence, (TextPaint) this.a.P("paintChatActionText3"));
            } else {
                charSequence4 = charSequence;
            }
            n(null, null, charSequence4, false, charSequence5, 11, null, this.n, false);
            return;
        }
        int i2 = z77Var.D;
        boolean z3 = false;
        long j = 0;
        if (i2 == 37) {
            fac facVar2 = z77Var.k;
            mac macVar = (mac) facVar2.action;
            long n = nth.n(facVar2.peer_id);
            boolean U = gd2.U(i, -n);
            if (n > 0) {
                z3 = true;
            }
            String r = nth.r(i, nth.n(z77Var.k.from_id));
            String r2 = nth.r(i, -macVar.community_id);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) qoh.a(z77Var, r2, r, U, z3));
            n(null, null, spannableStringBuilder, false, rf6.M0(2131749270, null), 11, null, this.n, true);
        } else if (i2 == 21) {
            tdc tdcVar = (tdc) z77Var.k.action;
            gg7 w1 = gg7.w1(i);
            if (!z77Var.c4()) {
                j = z77.E0(z77Var.k);
            }
            s8d b2 = w1.b2(Long.valueOf(j));
            if (!tdcVar.video && ((photo = tdcVar.photo) == null || (arrayList2 = photo.video_sizes) == null || arrayList2.isEmpty())) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (b2.id == zhf.h(i).n) {
                s8d b22 = gg7.w1(i).b2(Long.valueOf(z77.E0(z77Var.k)));
                if (z2) {
                    a0 = rf6.a0(null, null, 2131754537, b22.first_name);
                } else {
                    a0 = rf6.a0(null, null, 2131754541, b22.first_name);
                }
            } else {
                String str = b2.first_name;
                if (z2) {
                    a0 = rf6.a0(null, null, 2131754535, str);
                } else {
                    a0 = rf6.a0(null, null, 2131754539, str);
                }
            }
            CharSequence charSequence6 = a0;
            if (!tdcVar.video && ((arrayList = tdcVar.photo.video_sizes) == null || arrayList.isEmpty())) {
                M0 = rf6.M0(2131742956, null);
            } else {
                M0 = rf6.M0(2131742948, null);
            }
            n(null, null, charSequence6, false, M0, 11, null, this.n, true);
        } else if (i2 == 22) {
            gg7 w12 = gg7.w1(i);
            if (z77Var.c4()) {
                E0 = 0;
            } else {
                E0 = z77.E0(z77Var.k);
            }
            s8d b23 = w12.b2(Long.valueOf(E0));
            if (z77.E0(z77Var.k) < 0) {
                charSequence2 = z77Var.v;
            } else if (!z77Var.c4() && z77Var.m5() && z77Var.g3()) {
                CharSequence charSequence7 = z77Var.v;
                charSequence5 = rf6.M0(2131745817, null);
                charSequence3 = charSequence7;
                z = false;
                n(null, null, charSequence3, false, charSequence5, 11, null, this.n, z);
            } else if (b23 != null && b23.id == zhf.h(i).n) {
                charSequence2 = z77Var.v;
            } else {
                charSequence2 = z77Var.v;
                charSequence5 = rf6.M0(2131742947, null);
            }
            charSequence3 = charSequence2;
            z = true;
            n(null, null, charSequence3, false, charSequence5, 11, null, this.n, z);
        } else if (z77Var.M4()) {
            s8d b24 = gg7.w1(i).b2(Long.valueOf(z77Var.k.media.user_id));
            if (b24.self) {
                X2 = pm.X2(rf6.a0(null, null, 2131743852, gg7.w1(i).b2(Long.valueOf(z77.E0(z77Var.k))).first_name));
            } else {
                X2 = pm.X2(rf6.a0(null, null, 2131744028, b24.first_name));
            }
            n(null, null, X2, false, rf6.M0(2131744029, null), 11, null, this.n, true);
        }
    }

    @Override
    public final boolean m() {
        return Y();
    }

    @Override
    public final boolean p(Canvas canvas, z77 z77Var, float f, float f2) {
        float b;
        float f3;
        boolean z;
        int i;
        float b2;
        int i2;
        int i3;
        RadialProgress2 radialProgress2 = this.g0;
        fq6 fq6Var = radialProgress2.j;
        fq6 fq6Var2 = radialProgress2.i;
        if (z77Var.D != 22) {
            return false;
        }
        if (radialProgress2.c) {
            b = fq6Var.b();
        } else {
            b = fq6Var2.b();
        }
        if (b == 1.0f && fq6Var2.q == 4) {
            if (this.H != null) {
                V(canvas, f, f2);
            }
            return true;
        }
        if (this.i0 == null) {
            TextPaint textPaint = new TextPaint();
            this.h0 = textPaint;
            textPaint.setTextSize(pm.M(13.0f));
            ?? spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131754551, null));
            int indexOf = spannableStringBuilder.toString().indexOf("...");
            if (indexOf < 0) {
                indexOf = spannableStringBuilder.toString().indexOf("…");
                i2 = 1;
            } else {
                i2 = 3;
            }
            f3 = 1.0f;
            if (indexOf >= 0) {
                SpannableString spannableString = new SpannableString("…");
                qhf qhfVar = new qhf();
                qhfVar.r = true;
                z = true;
                qhfVar.a = this.a;
                qhfVar.n = false;
                spannableString.setSpan(qhfVar, 0, spannableString.length(), 33);
                spannableStringBuilder.replace(indexOf, i2 + indexOf, spannableString);
            } else {
                z = true;
            }
            TextPaint textPaint2 = this.h0;
            c61 c61Var = this.H;
            if (c61Var == null) {
                i3 = z;
            } else {
                i3 = c61Var.c;
            }
            this.i0 = new StaticLayout(spannableStringBuilder, textPaint2, i3, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            f3 = 1.0f;
            z = true;
        }
        float W = W(z77Var);
        StaticLayout staticLayout = this.k0;
        TextPaint textPaint3 = this.g;
        if (staticLayout == null || this.j0 != W) {
            this.j0 = W;
            String l = loa.l(new StringBuilder(), (int) (W * 100.0f), "%");
            c61 c61Var2 = this.H;
            if (c61Var2 == null) {
                i = z;
            } else {
                i = c61Var2.c;
            }
            this.k0 = new StaticLayout(l, textPaint3, i, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        }
        this.h0.setColor(textPaint3.getColor());
        if (fq6Var2.q == 4) {
            if (radialProgress2.c) {
                b2 = fq6Var.b();
            } else {
                b2 = fq6Var2.b();
            }
            int color = textPaint3.getColor();
            float f4 = f3 - b2;
            this.h0.setAlpha((int) (Color.alpha(color) * f4));
            textPaint3.setAlpha((int) (Color.alpha(color) * b2));
            textPaint3.linkColor = textPaint3.getColor();
            if (this.H != null) {
                float f5 = (b2 * 0.2f) + 0.8f;
                canvas.save();
                canvas.scale(f5, f5, this.n / 2.0f, this.H.d.getHeight() / 2.0f);
                V(canvas, f, f2);
                canvas.restore();
            }
            textPaint3.setAlpha((int) (Color.alpha(color) * f4));
            textPaint3.linkColor = textPaint3.getColor();
            float f6 = (f4 * 0.2f) + 0.8f;
            canvas.save();
            canvas.scale(f6, f6, this.n / 2.0f, this.i0.getHeight() / 2.0f);
            canvas.translate((this.n - this.i0.getWidth()) / 2.0f, 0.0f);
            this.i0.draw(canvas);
            canvas.restore();
            canvas.save();
            canvas.translate(0.0f, pm.M(4.0f) + this.i0.getHeight());
            canvas.scale(f6, f6, this.n / 2.0f, this.k0.getHeight() / 2.0f);
            canvas.translate((this.n - this.k0.getWidth()) / 2.0f, 0.0f);
            this.k0.draw(canvas);
            canvas.restore();
            textPaint3.setColor(color);
            textPaint3.linkColor = color;
            return z;
        }
        canvas.save();
        canvas.translate((this.n - this.i0.getWidth()) / 2.0f, 0.0f);
        this.i0.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate((this.n - this.k0.getWidth()) / 2.0f, pm.M(4.0f) + this.i0.getHeight());
        this.k0.draw(canvas);
        canvas.restore();
        return z;
    }

    @Override
    public final void q(Canvas canvas, z77 z77Var) {
        if (this.l0 != null) {
            canvas.save();
            canvas.translate(this.u, this.v);
            Path path = this.m0;
            if (path == null) {
                this.m0 = new Path();
            } else {
                path.rewind();
            }
            Path path2 = this.m0;
            float f = this.w / 2.0f;
            path2.addCircle(f, this.x / 2.0f, f, Path.Direction.CW);
            canvas.clipPath(this.m0);
            this.l0.setBounds(0, 0, (int) this.w, (int) this.x);
            this.l0.draw(canvas);
            canvas.restore();
        } else if (z77Var.M4()) {
            canvas.save();
            canvas.translate(-this.k, -this.l);
            f9b f9bVar = this.a.L0;
            mfc mfcVar = z77Var.k.media;
            f9bVar.d = mfcVar.storyItem;
            f9bVar.c = mfcVar.id;
            h9b.h(mfcVar.user_id, canvas, this.e, f9bVar);
            canvas.restore();
        } else {
            super.q(canvas, z77Var);
        }
    }

    @Override
    public final void r(Canvas canvas, z77 z77Var) {
        if (z77Var.D == 37) {
            ct3.a(canvas, ave.P0, this.u + pm.M(26.0f), this.v + pm.M(26.0f), pm.M(52.0f));
        }
        float f = this.u;
        float f2 = this.v;
        RadialProgress2 radialProgress2 = this.g0;
        radialProgress2.a.set(f, f2, this.w + f, this.x + f2);
        int i = z77Var.D;
        if (i == 21) {
            hr5 hr5Var = (hr5) gg7.w1(this.c).t4.get(z77Var.k.local_id);
            if (hr5Var != null) {
                radialProgress2.n(true, hr5Var.a0);
                radialProgress2.setCircleRadius(((int) (this.w * 0.5f)) + 1);
                radialProgress2.G = pm.M(24.0f);
                radialProgress2.f(ave.We, ave.Xe, ave.Ye, ave.Ze);
                if (hr5Var.a0 == 1.0f) {
                    radialProgress2.setIcon(4, true, true);
                } else {
                    radialProgress2.setIcon(3, true, true);
                }
            }
            radialProgress2.draw(canvas);
        } else if (i == 22) {
            float W = W(z77Var);
            radialProgress2.n(true, W);
            radialProgress2.setCircleRadius(pm.M(26.0f));
            radialProgress2.G = pm.M(24.0f);
            radialProgress2.f(ave.We, ave.Xe, ave.Ye, ave.Ze);
            if (W == 1.0f) {
                radialProgress2.setIcon(4, true, true);
            } else {
                radialProgress2.setIcon(3, true, true);
            }
            radialProgress2.draw(canvas);
        }
    }

    @Override
    public final int t(z77 z77Var) {
        float f;
        if (Y()) {
            return 0;
        }
        if (z77Var.D == 37) {
            f = 52.0f;
        } else {
            f = 78.0f;
        }
        return pm.M(f);
    }

    @Override
    public final int u() {
        if (X(37)) {
            return pm.M(14.0f);
        }
        return super.u();
    }

    @Override
    public final float v() {
        if (X(37)) {
            return pm.M(2.0f);
        }
        return 0.0f;
    }

    @Override
    public final float w(z77 z77Var) {
        if (!pm.S1() && Y()) {
            return 1.2f;
        }
        return 1.0f;
    }
}
