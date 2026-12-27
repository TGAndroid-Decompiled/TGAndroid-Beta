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
public final class o28 extends s71 {
    public final RadialProgress2 g0;
    public TextPaint h0;
    public StaticLayout i0;
    public float j0;
    public StaticLayout k0;
    public Drawable l0;
    private Path m0;

    public o28(hg2 hg2Var, int i, krd krdVar) {
        super(hg2Var, i, krdVar);
        this.g0 = new RadialProgress2(hg2Var, null);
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
    public final boolean F(vh7 vh7Var) {
        return true;
    }

    @Override
    public final boolean G() {
        return X(22);
    }

    @Override
    public final void I(vh7 vh7Var, wn1 wn1Var) {
        kk7 kk7Var;
        hl hlVar;
        if (wn1Var != null) {
            int i = vh7Var.D;
            ac2 ac2Var = this.a;
            if (i == 37) {
                ac2Var.playSoundEffect(0);
                e T = LaunchActivity.T();
                if (T != null) {
                    new it2(T, ((TLRPC.TL_messageActionChangeCommunity) vh7Var.k.action).community_id, null, null).show();
                    return;
                }
                return;
            }
            boolean Y = Y();
            int i2 = this.c;
            if (Y && ((TLRPC.TL_messageActionSuggestedPostApproval) vh7Var.k.action).balance_too_low) {
                ac2Var.playSoundEffect(0);
                TLRPC.Message message = this.i.k;
                if (message != null) {
                    TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                    if (suggestedPost != null) {
                        kk7Var = kk7.b(suggestedPost);
                    } else {
                        TLRPC.MessageAction messageAction = message.action;
                        if (messageAction instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
                            TLRPC.TL_messageActionSuggestedPostApproval tL_messageActionSuggestedPostApproval = (TLRPC.TL_messageActionSuggestedPostApproval) messageAction;
                            kk7Var = new kk7(hl.m(tL_messageActionSuggestedPostApproval.price), tL_messageActionSuggestedPostApproval.schedule_date);
                        }
                    }
                    hlVar = kk7Var.a;
                    if (hlVar == null && hlVar.a == il.a) {
                        new lib(ac2Var.getContext(), this.d, kk7Var.a.a(), 13, jx4.h(i2, vh7.E0(this.i.k)), null, vh7.E0(this.i.k)).show();
                        return;
                    }
                }
                kk7Var = null;
                hlVar = kk7Var.a;
                if (hlVar == null) {
                }
            } else if (kq7.w1(i2).t4.get(vh7Var.k.local_id) == null) {
                if (this.O) {
                    wn1Var.p(ac2Var);
                } else {
                    wn1Var.h0(ac2Var);
                }
            }
        }
    }

    @Override
    public final boolean L() {
        return !Y();
    }

    @Override
    public final void P(defpackage.vh7 r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o28.P(vh7, boolean):void");
    }

    @Override
    public final boolean S() {
        if (this.g0.i.q == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final void T(vh7 vh7Var) {
        if (vh7Var.D == 37) {
            this.o = an.M(52.0f);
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
        r71 r71Var = this.H;
        r71Var.a = ((this.n - r71Var.d.getWidth()) / 2.0f) + f;
        this.H.b = f2;
        TextPaint textPaint = this.g;
        int color = textPaint.getColor();
        r71 r71Var2 = this.H;
        AtomicReference atomicReference = r71Var2.g;
        StaticLayout staticLayout = r71Var2.d;
        ArrayList arrayList = r71Var2.f;
        ac2 ac2Var = this.a;
        r8b.g(ac2Var, false, color, 0, atomicReference, 1, staticLayout, arrayList, canvas, false);
        r71 r71Var3 = this.H;
        ao.drawAnimatedEmojis(canvas, r71Var3.d, r71Var3.h, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, ac2Var.J(textPaint.getColor()));
        canvas.restore();
    }

    public final float W(vh7 vh7Var) {
        kq7 w1;
        String str;
        if (vh7Var != null) {
            try {
                if (vh7Var.D == 22 && (str = (w1 = kq7.w1(this.c)).O2) != null && TextUtils.equals(vh7Var.k.action.wallpaper.uploadingImage, str)) {
                    return w1.P2.r;
                }
                return 1.0f;
            } catch (Exception e) {
                mk4.g(e, true);
                return 1.0f;
            }
        }
        return 1.0f;
    }

    public final boolean X(int i) {
        vh7 vh7Var = this.i;
        if (vh7Var != null && vh7Var.D == i) {
            return true;
        }
        return false;
    }

    public final boolean Y() {
        TLRPC.Message message;
        vh7 vh7Var = this.i;
        if (vh7Var != null && (message = vh7Var.k) != null && (message.action instanceof TLRPC.TL_messageActionSuggestedPostApproval)) {
            return true;
        }
        return false;
    }

    @Override
    public final int a(int i, CharSequence charSequence) {
        int a;
        vh7 vh7Var = this.i;
        if (charSequence != null && vh7Var != null && vh7Var.D == 22 && vh7.E0(vh7Var.k) >= 0 && (a = ns5.a(charSequence, this.g)) < i && a > i / 5.0f) {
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
        vh7 vh7Var = this.i;
        boolean Y = Y();
        int i = this.c;
        CharSequence charSequence5 = null;
        if (Y) {
            TLRPC.Message message = vh7Var.k;
            if (((TLRPC.TL_messageActionSuggestedPostApproval) message.action).balance_too_low && !yg2.z(i, 24, vh7.E0(message))) {
                charSequence5 = qo6.M0(2131744604, null);
            }
            if (charSequence instanceof Spannable) {
                charSequence4 = bh2.j0(charSequence, (TextPaint) this.a.Q("paintChatActionText3"));
            } else {
                charSequence4 = charSequence;
            }
            n(null, null, charSequence4, false, charSequence5, 11, null, this.n, false);
            return;
        }
        int i2 = vh7Var.D;
        boolean z3 = false;
        long j = 0;
        if (i2 == 37) {
            TLRPC.Message message2 = vh7Var.k;
            TLRPC.TL_messageActionChangeCommunity tL_messageActionChangeCommunity = (TLRPC.TL_messageActionChangeCommunity) message2.action;
            long n = dm3.n(message2.peer_id);
            boolean U = yg2.U(i, -n);
            if (n > 0) {
                z3 = true;
            }
            String r = dm3.r(i, dm3.n(vh7Var.k.from_id));
            String r2 = dm3.r(i, -tL_messageActionChangeCommunity.community_id);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) rt2.a(vh7Var, r2, r, U, z3));
            n(null, null, spannableStringBuilder, false, qo6.M0(2131749270, null), 11, null, this.n, true);
        } else if (i2 == 21) {
            TLRPC.TL_messageActionSuggestProfilePhoto tL_messageActionSuggestProfilePhoto = (TLRPC.TL_messageActionSuggestProfilePhoto) vh7Var.k.action;
            kq7 w1 = kq7.w1(i);
            if (!vh7Var.a4()) {
                j = vh7.E0(vh7Var.k);
            }
            TLRPC.User b2 = w1.b2(Long.valueOf(j));
            if (!tL_messageActionSuggestProfilePhoto.video && ((photo = tL_messageActionSuggestProfilePhoto.photo) == null || (arrayList2 = photo.video_sizes) == null || arrayList2.isEmpty())) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (b2.id == mfe.h(i).n) {
                TLRPC.User b22 = kq7.w1(i).b2(Long.valueOf(vh7.E0(vh7Var.k)));
                if (z2) {
                    a0 = qo6.a0(null, null, 2131754537, b22.first_name);
                } else {
                    a0 = qo6.a0(null, null, 2131754541, b22.first_name);
                }
            } else {
                String str = b2.first_name;
                if (z2) {
                    a0 = qo6.a0(null, null, 2131754535, str);
                } else {
                    a0 = qo6.a0(null, null, 2131754539, str);
                }
            }
            CharSequence charSequence6 = a0;
            if (!tL_messageActionSuggestProfilePhoto.video && ((arrayList = tL_messageActionSuggestProfilePhoto.photo.video_sizes) == null || arrayList.isEmpty())) {
                M0 = qo6.M0(2131742993, null);
            } else {
                M0 = qo6.M0(2131742985, null);
            }
            n(null, null, charSequence6, false, M0, 11, null, this.n, true);
        } else if (i2 == 22) {
            kq7 w12 = kq7.w1(i);
            if (vh7Var.a4()) {
                E0 = 0;
            } else {
                E0 = vh7.E0(vh7Var.k);
            }
            TLRPC.User b23 = w12.b2(Long.valueOf(E0));
            if (vh7.E0(vh7Var.k) < 0) {
                charSequence2 = vh7Var.v;
            } else if (!vh7Var.a4() && vh7Var.k5() && vh7Var.e3()) {
                CharSequence charSequence7 = vh7Var.v;
                charSequence5 = qo6.M0(2131745850, null);
                charSequence3 = charSequence7;
                z = false;
                n(null, null, charSequence3, false, charSequence5, 11, null, this.n, z);
            } else if (b23 != null && b23.id == mfe.h(i).n) {
                charSequence2 = vh7Var.v;
            } else {
                charSequence2 = vh7Var.v;
                charSequence5 = qo6.M0(2131742984, null);
            }
            charSequence3 = charSequence2;
            z = true;
            n(null, null, charSequence3, false, charSequence5, 11, null, this.n, z);
        } else if (vh7Var.K4()) {
            TLRPC.User b24 = kq7.w1(i).b2(Long.valueOf(vh7Var.k.media.user_id));
            if (b24.self) {
                X2 = an.X2(qo6.a0(null, null, 2131743888, kq7.w1(i).b2(Long.valueOf(vh7.E0(vh7Var.k))).first_name));
            } else {
                X2 = an.X2(qo6.a0(null, null, 2131744064, b24.first_name));
            }
            n(null, null, X2, false, qo6.M0(2131744065, null), 11, null, this.n, true);
        }
    }

    @Override
    public final boolean m() {
        return Y();
    }

    @Override
    public final boolean p(Canvas canvas, vh7 vh7Var, float f, float f2) {
        float b;
        float f3;
        boolean z;
        int i;
        float b2;
        int i2;
        int i3;
        RadialProgress2 radialProgress2 = this.g0;
        sz6 sz6Var = radialProgress2.j;
        sz6 sz6Var2 = radialProgress2.i;
        if (vh7Var.D != 22) {
            return false;
        }
        if (radialProgress2.c) {
            b = sz6Var.b();
        } else {
            b = sz6Var2.b();
        }
        if (b == 1.0f && sz6Var2.q == 4) {
            if (this.H != null) {
                V(canvas, f, f2);
            }
            return true;
        }
        if (this.i0 == null) {
            TextPaint textPaint = new TextPaint();
            this.h0 = textPaint;
            textPaint.setTextSize(an.M(13.0f));
            ?? spannableStringBuilder = new SpannableStringBuilder(qo6.M0(2131754551, null));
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
                efe efeVar = new efe();
                efeVar.r = true;
                z = true;
                efeVar.a = this.a;
                efeVar.n = false;
                spannableString.setSpan(efeVar, 0, spannableString.length(), 33);
                spannableStringBuilder.replace(indexOf, i2 + indexOf, spannableString);
            } else {
                z = true;
            }
            TextPaint textPaint2 = this.h0;
            r71 r71Var = this.H;
            if (r71Var == null) {
                i3 = z;
            } else {
                i3 = r71Var.c;
            }
            this.i0 = new StaticLayout(spannableStringBuilder, textPaint2, i3, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            f3 = 1.0f;
            z = true;
        }
        float W = W(vh7Var);
        StaticLayout staticLayout = this.k0;
        TextPaint textPaint3 = this.g;
        if (staticLayout == null || this.j0 != W) {
            this.j0 = W;
            String j = ayb.j(new StringBuilder(), (int) (W * 100.0f), "%");
            r71 r71Var2 = this.H;
            if (r71Var2 == null) {
                i = z;
            } else {
                i = r71Var2.c;
            }
            this.k0 = new StaticLayout(j, textPaint3, i, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        }
        this.h0.setColor(textPaint3.getColor());
        if (sz6Var2.q == 4) {
            if (radialProgress2.c) {
                b2 = sz6Var.b();
            } else {
                b2 = sz6Var2.b();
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
            canvas.translate(0.0f, an.M(4.0f) + this.i0.getHeight());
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
        canvas.translate((this.n - this.k0.getWidth()) / 2.0f, an.M(4.0f) + this.i0.getHeight());
        this.k0.draw(canvas);
        canvas.restore();
        return z;
    }

    @Override
    public final void q(Canvas canvas, vh7 vh7Var) {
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
        } else if (vh7Var.K4()) {
            canvas.save();
            canvas.translate(-this.k, -this.l);
            aqb aqbVar = this.a.L0;
            TLRPC.MessageMedia messageMedia = vh7Var.k.media;
            aqbVar.d = messageMedia.storyItem;
            aqbVar.c = messageMedia.id;
            dqb.h(messageMedia.user_id, canvas, this.e, aqbVar);
            canvas.restore();
        } else {
            super.q(canvas, vh7Var);
        }
    }

    @Override
    public final void r(Canvas canvas, vh7 vh7Var) {
        if (vh7Var.D == 37) {
            sx3.a(canvas, ord.P0, this.u + an.M(26.0f), this.v + an.M(26.0f), an.M(52.0f));
        }
        float f = this.u;
        float f2 = this.v;
        RadialProgress2 radialProgress2 = this.g0;
        radialProgress2.a.set(f, f2, this.w + f, this.x + f2);
        int i = vh7Var.D;
        if (i == 21) {
            e06 e06Var = (e06) kq7.w1(this.c).t4.get(vh7Var.k.local_id);
            if (e06Var != null) {
                radialProgress2.n(true, e06Var.a0);
                radialProgress2.setCircleRadius(((int) (this.w * 0.5f)) + 1);
                radialProgress2.G = an.M(24.0f);
                radialProgress2.f(ord.We, ord.Xe, ord.Ye, ord.Ze);
                if (e06Var.a0 == 1.0f) {
                    radialProgress2.setIcon(4, true, true);
                } else {
                    radialProgress2.setIcon(3, true, true);
                }
            }
            radialProgress2.draw(canvas);
        } else if (i == 22) {
            float W = W(vh7Var);
            radialProgress2.n(true, W);
            radialProgress2.setCircleRadius(an.M(26.0f));
            radialProgress2.G = an.M(24.0f);
            radialProgress2.f(ord.We, ord.Xe, ord.Ye, ord.Ze);
            if (W == 1.0f) {
                radialProgress2.setIcon(4, true, true);
            } else {
                radialProgress2.setIcon(3, true, true);
            }
            radialProgress2.draw(canvas);
        }
    }

    @Override
    public final int t(vh7 vh7Var) {
        float f;
        if (Y()) {
            return 0;
        }
        if (vh7Var.D == 37) {
            f = 52.0f;
        } else {
            f = 78.0f;
        }
        return an.M(f);
    }

    @Override
    public final int u() {
        if (X(37)) {
            return an.M(14.0f);
        }
        return super.u();
    }

    @Override
    public final float v() {
        if (X(37)) {
            return an.M(2.0f);
        }
        return 0.0f;
    }

    @Override
    public final float w(vh7 vh7Var) {
        if (!an.S1() && Y()) {
            return 1.2f;
        }
        return 1.0f;
    }
}
