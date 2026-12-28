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
public final class jv7 extends o61 {
    public final RadialProgress2 g0;
    public TextPaint h0;
    public StaticLayout i0;
    public float j0;
    public StaticLayout k0;
    public Drawable l0;
    private Path m0;

    public jv7(zd2 zd2Var, int i, wie wieVar) {
        super(zd2Var, i, wieVar);
        this.g0 = new RadialProgress2(zd2Var, null);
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
    public final boolean F(xa7 xa7Var) {
        return true;
    }

    @Override
    public final boolean G() {
        return X(22);
    }

    @Override
    public final void I(xa7 xa7Var, lm1 lm1Var) {
        hd7 hd7Var;
        uk ukVar;
        if (lm1Var != null) {
            int i = xa7Var.D;
            y92 y92Var = this.a;
            if (i == 37) {
                y92Var.playSoundEffect(0);
                e T = LaunchActivity.T();
                if (T != null) {
                    new tq2(T, ((mbc) xa7Var.k.action).community_id, null, null).show();
                    return;
                }
                return;
            }
            boolean Y = Y();
            int i2 = this.c;
            if (Y && ((tec) xa7Var.k.action).balance_too_low) {
                y92Var.playSoundEffect(0);
                TLRPC.Message message = this.i.k;
                if (message != null) {
                    gsc gscVar = message.suggested_post;
                    if (gscVar != null) {
                        hd7Var = hd7.b(gscVar);
                    } else {
                        ibc ibcVar = message.action;
                        if (ibcVar instanceof tec) {
                            tec tecVar = (tec) ibcVar;
                            hd7Var = new hd7(uk.m(tecVar.price), tecVar.schedule_date);
                        }
                    }
                    ukVar = hd7Var.a;
                    if (ukVar == null && ukVar.a == vk.a) {
                        new h7b(y92Var.getContext(), this.d, hd7Var.a.a(), 13, kt4.h(i2, xa7.E0(this.i.k)), null, xa7.E0(this.i.k)).show();
                        return;
                    }
                }
                hd7Var = null;
                ukVar = hd7Var.a;
                if (ukVar == null) {
                }
            } else if (gj7.w1(i2).t4.get(xa7Var.k.local_id) == null) {
                if (this.O) {
                    lm1Var.q(y92Var);
                } else {
                    lm1Var.g0(y92Var);
                }
            }
        }
    }

    @Override
    public final boolean L() {
        return !Y();
    }

    @Override
    public final void P(defpackage.xa7 r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv7.P(xa7, boolean):void");
    }

    @Override
    public final boolean S() {
        if (this.g0.i.q == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final void T(xa7 xa7Var) {
        if (xa7Var.D == 37) {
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
        n61 n61Var = this.H;
        n61Var.a = ((this.n - n61Var.d.getWidth()) / 2.0f) + f;
        this.H.b = f2;
        TextPaint textPaint = this.g;
        int color = textPaint.getColor();
        n61 n61Var2 = this.H;
        AtomicReference atomicReference = n61Var2.g;
        StaticLayout staticLayout = n61Var2.d;
        ArrayList arrayList = n61Var2.f;
        y92 y92Var = this.a;
        pxa.g(y92Var, false, color, 0, atomicReference, 1, staticLayout, arrayList, canvas, false);
        n61 n61Var3 = this.H;
        nn.drawAnimatedEmojis(canvas, n61Var3.d, n61Var3.h, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, y92Var.N(textPaint.getColor()));
        canvas.restore();
    }

    public final float W(xa7 xa7Var) {
        gj7 w1;
        String str;
        if (xa7Var != null) {
            try {
                if (xa7Var.D == 22 && (str = (w1 = gj7.w1(this.c)).O2) != null && TextUtils.equals(xa7Var.k.action.wallpaper.uploadingImage, str)) {
                    return w1.P2.r;
                }
                return 1.0f;
            } catch (Exception e) {
                tg4.g(e, true);
                return 1.0f;
            }
        }
        return 1.0f;
    }

    public final boolean X(int i) {
        xa7 xa7Var = this.i;
        if (xa7Var != null && xa7Var.D == i) {
            return true;
        }
        return false;
    }

    public final boolean Y() {
        TLRPC.Message message;
        xa7 xa7Var = this.i;
        if (xa7Var != null && (message = xa7Var.k) != null && (message.action instanceof tec)) {
            return true;
        }
        return false;
    }

    @Override
    public final int a(int i, CharSequence charSequence) {
        int a;
        xa7 xa7Var = this.i;
        if (charSequence != null && xa7Var != null && xa7Var.D == 22 && xa7.E0(xa7Var.k) >= 0 && (a = ym5.a(charSequence, this.g)) < i && a > i / 5.0f) {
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
        xa7 xa7Var = this.i;
        boolean Y = Y();
        int i = this.c;
        CharSequence charSequence5 = null;
        if (Y) {
            TLRPC.Message message = xa7Var.k;
            if (((tec) message.action).balance_too_low && !pe2.z(i, 24, xa7.E0(message))) {
                charSequence5 = ki6.M0(2131744604, null);
            }
            if (charSequence instanceof Spannable) {
                charSequence4 = se2.k0(charSequence, (TextPaint) this.a.S("paintChatActionText3"));
            } else {
                charSequence4 = charSequence;
            }
            n(null, null, charSequence4, false, charSequence5, 11, null, this.n, false);
            return;
        }
        int i2 = xa7Var.D;
        boolean z3 = false;
        long j = 0;
        if (i2 == 37) {
            TLRPC.Message message2 = xa7Var.k;
            mbc mbcVar = (mbc) message2.action;
            long n = fj3.n(message2.peer_id);
            boolean U = pe2.U(i, -n);
            if (n > 0) {
                z3 = true;
            }
            String r = fj3.r(i, fj3.n(xa7Var.k.from_id));
            String r2 = fj3.r(i, -mbcVar.community_id);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) cr2.a(xa7Var, r2, r, U, z3));
            n(null, null, spannableStringBuilder, false, ki6.M0(2131749270, null), 11, null, this.n, true);
        } else if (i2 == 21) {
            sec secVar = (sec) xa7Var.k.action;
            gj7 w1 = gj7.w1(i);
            if (!xa7Var.b4()) {
                j = xa7.E0(xa7Var.k);
            }
            qzc b2 = w1.b2(Long.valueOf(j));
            if (!secVar.video && ((photo = secVar.photo) == null || (arrayList2 = photo.video_sizes) == null || arrayList2.isEmpty())) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (b2.id == b6f.h(i).n) {
                qzc b22 = gj7.w1(i).b2(Long.valueOf(xa7.E0(xa7Var.k)));
                if (z2) {
                    a0 = ki6.a0(null, null, 2131754537, b22.first_name);
                } else {
                    a0 = ki6.a0(null, null, 2131754541, b22.first_name);
                }
            } else {
                String str = b2.first_name;
                if (z2) {
                    a0 = ki6.a0(null, null, 2131754535, str);
                } else {
                    a0 = ki6.a0(null, null, 2131754539, str);
                }
            }
            CharSequence charSequence6 = a0;
            if (!secVar.video && ((arrayList = secVar.photo.video_sizes) == null || arrayList.isEmpty())) {
                M0 = ki6.M0(2131742993, null);
            } else {
                M0 = ki6.M0(2131742985, null);
            }
            n(null, null, charSequence6, false, M0, 11, null, this.n, true);
        } else if (i2 == 22) {
            gj7 w12 = gj7.w1(i);
            if (xa7Var.b4()) {
                E0 = 0;
            } else {
                E0 = xa7.E0(xa7Var.k);
            }
            qzc b23 = w12.b2(Long.valueOf(E0));
            if (xa7.E0(xa7Var.k) < 0) {
                charSequence2 = xa7Var.v;
            } else if (!xa7Var.b4() && xa7Var.l5() && xa7Var.f3()) {
                CharSequence charSequence7 = xa7Var.v;
                charSequence5 = ki6.M0(2131745850, null);
                charSequence3 = charSequence7;
                z = false;
                n(null, null, charSequence3, false, charSequence5, 11, null, this.n, z);
            } else if (b23 != null && b23.id == b6f.h(i).n) {
                charSequence2 = xa7Var.v;
            } else {
                charSequence2 = xa7Var.v;
                charSequence5 = ki6.M0(2131742984, null);
            }
            charSequence3 = charSequence2;
            z = true;
            n(null, null, charSequence3, false, charSequence5, 11, null, this.n, z);
        } else if (xa7Var.L4()) {
            qzc b24 = gj7.w1(i).b2(Long.valueOf(xa7Var.k.media.user_id));
            if (b24.self) {
                X2 = nm.X2(ki6.a0(null, null, 2131743888, gj7.w1(i).b2(Long.valueOf(xa7.E0(xa7Var.k))).first_name));
            } else {
                X2 = nm.X2(ki6.a0(null, null, 2131744064, b24.first_name));
            }
            n(null, null, X2, false, ki6.M0(2131744065, null), 11, null, this.n, true);
        }
    }

    @Override
    public final boolean m() {
        return Y();
    }

    @Override
    public final boolean p(Canvas canvas, xa7 xa7Var, float f, float f2) {
        float b;
        float f3;
        boolean z;
        int i;
        float b2;
        int i2;
        int i3;
        RadialProgress2 radialProgress2 = this.g0;
        us6 us6Var = radialProgress2.j;
        us6 us6Var2 = radialProgress2.i;
        if (xa7Var.D != 22) {
            return false;
        }
        if (radialProgress2.c) {
            b = us6Var.b();
        } else {
            b = us6Var2.b();
        }
        if (b == 1.0f && us6Var2.q == 4) {
            if (this.H != null) {
                V(canvas, f, f2);
            }
            return true;
        }
        if (this.i0 == null) {
            TextPaint textPaint = new TextPaint();
            this.h0 = textPaint;
            textPaint.setTextSize(nm.M(13.0f));
            ?? spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131754551, null));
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
                u5f u5fVar = new u5f();
                u5fVar.r = true;
                z = true;
                u5fVar.a = this.a;
                u5fVar.n = false;
                spannableString.setSpan(u5fVar, 0, spannableString.length(), 33);
                spannableStringBuilder.replace(indexOf, i2 + indexOf, spannableString);
            } else {
                z = true;
            }
            TextPaint textPaint2 = this.h0;
            n61 n61Var = this.H;
            if (n61Var == null) {
                i3 = z;
            } else {
                i3 = n61Var.c;
            }
            this.i0 = new StaticLayout(spannableStringBuilder, textPaint2, i3, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            f3 = 1.0f;
            z = true;
        }
        float W = W(xa7Var);
        StaticLayout staticLayout = this.k0;
        TextPaint textPaint3 = this.g;
        if (staticLayout == null || this.j0 != W) {
            this.j0 = W;
            String k = emb.k(new StringBuilder(), (int) (W * 100.0f), "%");
            n61 n61Var2 = this.H;
            if (n61Var2 == null) {
                i = z;
            } else {
                i = n61Var2.c;
            }
            this.k0 = new StaticLayout(k, textPaint3, i, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        }
        this.h0.setColor(textPaint3.getColor());
        if (us6Var2.q == 4) {
            if (radialProgress2.c) {
                b2 = us6Var.b();
            } else {
                b2 = us6Var2.b();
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
    public final void q(Canvas canvas, xa7 xa7Var) {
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
        } else if (xa7Var.L4()) {
            canvas.save();
            canvas.translate(-this.k, -this.l);
            qeb qebVar = this.a.L0;
            TLRPC.MessageMedia messageMedia = xa7Var.k.media;
            qebVar.d = messageMedia.storyItem;
            qebVar.c = messageMedia.id;
            teb.h(messageMedia.user_id, canvas, this.e, qebVar);
            canvas.restore();
        } else {
            super.q(canvas, xa7Var);
        }
    }

    @Override
    public final void r(Canvas canvas, xa7 xa7Var) {
        if (xa7Var.D == 37) {
            ru3.a(canvas, aje.P0, this.u + nm.M(26.0f), this.v + nm.M(26.0f), nm.M(52.0f));
        }
        float f = this.u;
        float f2 = this.v;
        RadialProgress2 radialProgress2 = this.g0;
        radialProgress2.a.set(f, f2, this.w + f, this.x + f2);
        int i = xa7Var.D;
        if (i == 21) {
            ou5 ou5Var = (ou5) gj7.w1(this.c).t4.get(xa7Var.k.local_id);
            if (ou5Var != null) {
                radialProgress2.n(true, ou5Var.a0);
                radialProgress2.setCircleRadius(((int) (this.w * 0.5f)) + 1);
                radialProgress2.G = nm.M(24.0f);
                radialProgress2.f(aje.We, aje.Xe, aje.Ye, aje.Ze);
                if (ou5Var.a0 == 1.0f) {
                    radialProgress2.setIcon(4, true, true);
                } else {
                    radialProgress2.setIcon(3, true, true);
                }
            }
            radialProgress2.draw(canvas);
        } else if (i == 22) {
            float W = W(xa7Var);
            radialProgress2.n(true, W);
            radialProgress2.setCircleRadius(nm.M(26.0f));
            radialProgress2.G = nm.M(24.0f);
            radialProgress2.f(aje.We, aje.Xe, aje.Ye, aje.Ze);
            if (W == 1.0f) {
                radialProgress2.setIcon(4, true, true);
            } else {
                radialProgress2.setIcon(3, true, true);
            }
            radialProgress2.draw(canvas);
        }
    }

    @Override
    public final int t(xa7 xa7Var) {
        float f;
        if (Y()) {
            return 0;
        }
        if (xa7Var.D == 37) {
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
    public final float w(xa7 xa7Var) {
        if (!nm.S1() && Y()) {
            return 1.2f;
        }
        return 1.0f;
    }
}
