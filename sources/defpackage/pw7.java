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
public final class pw7 extends p61 {
    public final RadialProgress2 g0;
    public TextPaint h0;
    public StaticLayout i0;
    public float j0;
    public StaticLayout k0;
    public Drawable l0;
    private Path m0;

    public pw7(ae2 ae2Var, int i, ule uleVar) {
        super(ae2Var, i, uleVar);
        this.g0 = new RadialProgress2(ae2Var, null);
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
    public final boolean F(dc7 dc7Var) {
        return true;
    }

    @Override
    public final boolean G() {
        return X(22);
    }

    @Override
    public final void I(dc7 dc7Var, mm1 mm1Var) {
        ne7 ne7Var;
        uk ukVar;
        if (mm1Var != null) {
            int i = dc7Var.D;
            z92 z92Var = this.a;
            if (i == 37) {
                z92Var.playSoundEffect(0);
                e T = LaunchActivity.T();
                if (T != null) {
                    new uq2(T, ((eec) dc7Var.k.action).community_id, null, null).show();
                    return;
                }
                return;
            }
            boolean Y = Y();
            int i2 = this.c;
            if (Y && ((lhc) dc7Var.k.action).balance_too_low) {
                z92Var.playSoundEffect(0);
                TLRPC.Message message = this.i.k;
                if (message != null) {
                    zuc zucVar = message.suggested_post;
                    if (zucVar != null) {
                        ne7Var = ne7.b(zucVar);
                    } else {
                        aec aecVar = message.action;
                        if (aecVar instanceof lhc) {
                            lhc lhcVar = (lhc) aecVar;
                            ne7Var = new ne7(uk.m(lhcVar.price), lhcVar.schedule_date);
                        }
                    }
                    ukVar = ne7Var.a;
                    if (ukVar == null && ukVar.a == vk.a) {
                        new a9b(z92Var.getContext(), this.d, ne7Var.a.a(), 13, lt4.h(i2, dc7.E0(this.i.k)), null, dc7.E0(this.i.k)).show();
                        return;
                    }
                }
                ne7Var = null;
                ukVar = ne7Var.a;
                if (ukVar == null) {
                }
            } else if (mk7.w1(i2).t4.get(dc7Var.k.local_id) == null) {
                if (this.O) {
                    mm1Var.q(z92Var);
                } else {
                    mm1Var.i0(z92Var);
                }
            }
        }
    }

    @Override
    public final boolean L() {
        return !Y();
    }

    @Override
    public final void P(defpackage.dc7 r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pw7.P(dc7, boolean):void");
    }

    @Override
    public final boolean S() {
        if (this.g0.i.q == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final void T(dc7 dc7Var) {
        if (dc7Var.D == 37) {
            this.o = nm.M(52.0f);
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
        o61 o61Var = this.H;
        o61Var.a = ((this.n - o61Var.d.getWidth()) / 2.0f) + f;
        this.H.b = f2;
        TextPaint textPaint = this.g;
        int color = textPaint.getColor();
        o61 o61Var2 = this.H;
        AtomicReference atomicReference = o61Var2.g;
        StaticLayout staticLayout = o61Var2.d;
        ArrayList arrayList = o61Var2.f;
        z92 z92Var = this.a;
        kza.g(z92Var, false, color, 0, atomicReference, 1, staticLayout, arrayList, canvas, false);
        o61 o61Var3 = this.H;
        nn.drawAnimatedEmojis(canvas, o61Var3.d, o61Var3.h, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, z92Var.N(textPaint.getColor()));
        canvas.restore();
    }

    public final float W(dc7 dc7Var) {
        mk7 w1;
        String str;
        if (dc7Var != null) {
            try {
                if (dc7Var.D == 22 && (str = (w1 = mk7.w1(this.c)).O2) != null && TextUtils.equals(dc7Var.k.action.wallpaper.uploadingImage, str)) {
                    return w1.P2.r;
                }
                return 1.0f;
            } catch (Exception e) {
                ug4.g(e, true);
                return 1.0f;
            }
        }
        return 1.0f;
    }

    public final boolean X(int i) {
        dc7 dc7Var = this.i;
        if (dc7Var != null && dc7Var.D == i) {
            return true;
        }
        return false;
    }

    public final boolean Y() {
        TLRPC.Message message;
        dc7 dc7Var = this.i;
        if (dc7Var != null && (message = dc7Var.k) != null && (message.action instanceof lhc)) {
            return true;
        }
        return false;
    }

    @Override
    public final int a(int i, CharSequence charSequence) {
        int a;
        dc7 dc7Var = this.i;
        if (charSequence != null && dc7Var != null && dc7Var.D == 22 && dc7.E0(dc7Var.k) >= 0 && (a = an5.a(charSequence, this.g)) < i && a > i / 5.0f) {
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
        ArrayList<TLRPC.VideoSize> arrayList;
        TLRPC.Photo photo;
        ArrayList<TLRPC.VideoSize> arrayList2;
        CharSequence charSequence4;
        dc7 dc7Var = this.i;
        boolean Y = Y();
        int i = this.c;
        CharSequence charSequence5 = null;
        if (Y) {
            TLRPC.Message message = dc7Var.k;
            if (((lhc) message.action).balance_too_low && !qe2.z(i, 24, dc7.E0(message))) {
                charSequence5 = fj6.M0(2131744571, null);
            }
            if (charSequence instanceof Spannable) {
                charSequence4 = te2.k0(charSequence, (TextPaint) this.a.S("paintChatActionText3"));
            } else {
                charSequence4 = charSequence;
            }
            n(null, null, charSequence4, false, charSequence5, 11, null, this.n, false);
            return;
        }
        int i2 = dc7Var.D;
        boolean z3 = false;
        long j = 0;
        if (i2 == 37) {
            TLRPC.Message message2 = dc7Var.k;
            eec eecVar = (eec) message2.action;
            long n = gj3.n(message2.peer_id);
            boolean U = qe2.U(i, -n);
            if (n > 0) {
                z3 = true;
            }
            String r = gj3.r(i, gj3.n(dc7Var.k.from_id));
            String r2 = gj3.r(i, -eecVar.community_id);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) dr2.a(dc7Var, r2, r, U, z3));
            n(null, null, spannableStringBuilder, false, fj6.M0(2131749270, null), 11, null, this.n, true);
        } else if (i2 == 21) {
            khc khcVar = (khc) dc7Var.k.action;
            mk7 w1 = mk7.w1(i);
            if (!dc7Var.c4()) {
                j = dc7.E0(dc7Var.k);
            }
            k2d b2 = w1.b2(Long.valueOf(j));
            if (!khcVar.video && ((photo = khcVar.photo) == null || (arrayList2 = photo.video_sizes) == null || arrayList2.isEmpty())) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (b2.id == t9f.h(i).n) {
                k2d b22 = mk7.w1(i).b2(Long.valueOf(dc7.E0(dc7Var.k)));
                if (z2) {
                    a0 = fj6.a0(null, null, 2131754537, b22.first_name);
                } else {
                    a0 = fj6.a0(null, null, 2131754541, b22.first_name);
                }
            } else {
                String str = b2.first_name;
                if (z2) {
                    a0 = fj6.a0(null, null, 2131754535, str);
                } else {
                    a0 = fj6.a0(null, null, 2131754539, str);
                }
            }
            CharSequence charSequence6 = a0;
            if (!khcVar.video && ((arrayList = khcVar.photo.video_sizes) == null || arrayList.isEmpty())) {
                M0 = fj6.M0(2131742958, null);
            } else {
                M0 = fj6.M0(2131742950, null);
            }
            n(null, null, charSequence6, false, M0, 11, null, this.n, true);
        } else if (i2 == 22) {
            mk7 w12 = mk7.w1(i);
            if (dc7Var.c4()) {
                E0 = 0;
            } else {
                E0 = dc7.E0(dc7Var.k);
            }
            k2d b23 = w12.b2(Long.valueOf(E0));
            if (dc7.E0(dc7Var.k) < 0) {
                charSequence2 = dc7Var.v;
            } else if (!dc7Var.c4() && dc7Var.m5() && dc7Var.g3()) {
                CharSequence charSequence7 = dc7Var.v;
                charSequence5 = fj6.M0(2131745817, null);
                charSequence3 = charSequence7;
                z = false;
                n(null, null, charSequence3, false, charSequence5, 11, null, this.n, z);
            } else if (b23 != null && b23.id == t9f.h(i).n) {
                charSequence2 = dc7Var.v;
            } else {
                charSequence2 = dc7Var.v;
                charSequence5 = fj6.M0(2131742949, null);
            }
            charSequence3 = charSequence2;
            z = true;
            n(null, null, charSequence3, false, charSequence5, 11, null, this.n, z);
        } else if (dc7Var.M4()) {
            k2d b24 = mk7.w1(i).b2(Long.valueOf(dc7Var.k.media.user_id));
            if (b24.self) {
                X2 = nm.X2(fj6.a0(null, null, 2131743854, mk7.w1(i).b2(Long.valueOf(dc7.E0(dc7Var.k))).first_name));
            } else {
                X2 = nm.X2(fj6.a0(null, null, 2131744030, b24.first_name));
            }
            n(null, null, X2, false, fj6.M0(2131744031, null), 11, null, this.n, true);
        }
    }

    @Override
    public final boolean m() {
        return Y();
    }

    @Override
    public final boolean p(Canvas canvas, dc7 dc7Var, float f, float f2) {
        float b;
        float f3;
        boolean z;
        int i;
        float b2;
        int i2;
        int i3;
        RadialProgress2 radialProgress2 = this.g0;
        bu6 bu6Var = radialProgress2.j;
        bu6 bu6Var2 = radialProgress2.i;
        if (dc7Var.D != 22) {
            return false;
        }
        if (radialProgress2.c) {
            b = bu6Var.b();
        } else {
            b = bu6Var2.b();
        }
        if (b == 1.0f && bu6Var2.q == 4) {
            if (this.H != null) {
                V(canvas, f, f2);
            }
            return true;
        }
        if (this.i0 == null) {
            TextPaint textPaint = new TextPaint();
            this.h0 = textPaint;
            textPaint.setTextSize(nm.M(13.0f));
            ?? spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131754551, null));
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
                m9f m9fVar = new m9f();
                m9fVar.r = true;
                z = true;
                m9fVar.a = this.a;
                m9fVar.n = false;
                spannableString.setSpan(m9fVar, 0, spannableString.length(), 33);
                spannableStringBuilder.replace(indexOf, i2 + indexOf, spannableString);
            } else {
                z = true;
            }
            TextPaint textPaint2 = this.h0;
            o61 o61Var = this.H;
            if (o61Var == null) {
                i3 = z;
            } else {
                i3 = o61Var.c;
            }
            this.i0 = new StaticLayout(spannableStringBuilder, textPaint2, i3, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            f3 = 1.0f;
            z = true;
        }
        float W = W(dc7Var);
        StaticLayout staticLayout = this.k0;
        TextPaint textPaint3 = this.g;
        if (staticLayout == null || this.j0 != W) {
            this.j0 = W;
            String k = mob.k(new StringBuilder(), (int) (W * 100.0f), "%");
            o61 o61Var2 = this.H;
            if (o61Var2 == null) {
                i = z;
            } else {
                i = o61Var2.c;
            }
            this.k0 = new StaticLayout(k, textPaint3, i, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        }
        this.h0.setColor(textPaint3.getColor());
        if (bu6Var2.q == 4) {
            if (radialProgress2.c) {
                b2 = bu6Var.b();
            } else {
                b2 = bu6Var2.b();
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
            canvas.translate(0.0f, nm.M(4.0f) + this.i0.getHeight());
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
        canvas.translate((this.n - this.k0.getWidth()) / 2.0f, nm.M(4.0f) + this.i0.getHeight());
        this.k0.draw(canvas);
        canvas.restore();
        return z;
    }

    @Override
    public final void q(Canvas canvas, dc7 dc7Var) {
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
        } else if (dc7Var.M4()) {
            canvas.save();
            canvas.translate(-this.k, -this.l);
            jgb jgbVar = this.a.L0;
            TLRPC.MessageMedia messageMedia = dc7Var.k.media;
            jgbVar.d = messageMedia.storyItem;
            jgbVar.c = messageMedia.id;
            mgb.h(messageMedia.user_id, canvas, this.e, jgbVar);
            canvas.restore();
        } else {
            super.q(canvas, dc7Var);
        }
    }

    @Override
    public final void r(Canvas canvas, dc7 dc7Var) {
        if (dc7Var.D == 37) {
            su3.a(canvas, yle.P0, this.u + nm.M(26.0f), this.v + nm.M(26.0f), nm.M(52.0f));
        }
        float f = this.u;
        float f2 = this.v;
        RadialProgress2 radialProgress2 = this.g0;
        radialProgress2.a.set(f, f2, this.w + f, this.x + f2);
        int i = dc7Var.D;
        if (i == 21) {
            qu5 qu5Var = (qu5) mk7.w1(this.c).t4.get(dc7Var.k.local_id);
            if (qu5Var != null) {
                radialProgress2.n(true, qu5Var.a0);
                radialProgress2.setCircleRadius(((int) (this.w * 0.5f)) + 1);
                radialProgress2.G = nm.M(24.0f);
                radialProgress2.f(yle.We, yle.Xe, yle.Ye, yle.Ze);
                if (qu5Var.a0 == 1.0f) {
                    radialProgress2.setIcon(4, true, true);
                } else {
                    radialProgress2.setIcon(3, true, true);
                }
            }
            radialProgress2.draw(canvas);
        } else if (i == 22) {
            float W = W(dc7Var);
            radialProgress2.n(true, W);
            radialProgress2.setCircleRadius(nm.M(26.0f));
            radialProgress2.G = nm.M(24.0f);
            radialProgress2.f(yle.We, yle.Xe, yle.Ye, yle.Ze);
            if (W == 1.0f) {
                radialProgress2.setIcon(4, true, true);
            } else {
                radialProgress2.setIcon(3, true, true);
            }
            radialProgress2.draw(canvas);
        }
    }

    @Override
    public final int t(dc7 dc7Var) {
        float f;
        if (Y()) {
            return 0;
        }
        if (dc7Var.D == 37) {
            f = 52.0f;
        } else {
            f = 78.0f;
        }
        return nm.M(f);
    }

    @Override
    public final int u() {
        if (X(37)) {
            return nm.M(14.0f);
        }
        return super.u();
    }

    @Override
    public final float v() {
        if (X(37)) {
            return nm.M(2.0f);
        }
        return 0.0f;
    }

    @Override
    public final float w(dc7 dc7Var) {
        if (!nm.S1() && Y()) {
            return 1.2f;
        }
        return 1.0f;
    }
}
