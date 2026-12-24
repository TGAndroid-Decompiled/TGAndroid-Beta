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
public final class t28 extends y71 {
    public final RadialProgress2 g0;
    public TextPaint h0;
    public StaticLayout i0;
    public float j0;
    public StaticLayout k0;
    public Drawable l0;
    private Path m0;

    public t28(qg2 qg2Var, int i, h8c h8cVar) {
        super(qg2Var, i, h8cVar);
        this.g0 = new RadialProgress2(qg2Var, null);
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
    public final boolean F(fi7 fi7Var) {
        return true;
    }

    @Override
    public final boolean G() {
        return X(22);
    }

    @Override
    public final void I(fi7 fi7Var, co1 co1Var) {
        uk7 uk7Var;
        jl jlVar;
        if (co1Var != null) {
            int i = fi7Var.D;
            ic2 ic2Var = this.a;
            if (i == 37) {
                ic2Var.playSoundEffect(0);
                e T = LaunchActivity.T();
                if (T != null) {
                    new qt2(T, ((TLRPC.TL_messageActionChangeCommunity) fi7Var.k.action).community_id, null, null).show();
                    return;
                }
                return;
            }
            boolean Y = Y();
            int i2 = this.c;
            if (Y && ((TLRPC.TL_messageActionSuggestedPostApproval) fi7Var.k.action).balance_too_low) {
                ic2Var.playSoundEffect(0);
                TLRPC.Message message = this.i.k;
                if (message != null) {
                    TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                    if (suggestedPost != null) {
                        uk7Var = uk7.b(suggestedPost);
                    } else {
                        TLRPC.MessageAction messageAction = message.action;
                        if (messageAction instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
                            TLRPC.TL_messageActionSuggestedPostApproval tL_messageActionSuggestedPostApproval = (TLRPC.TL_messageActionSuggestedPostApproval) messageAction;
                            uk7Var = new uk7(jl.m(tL_messageActionSuggestedPostApproval.price), tL_messageActionSuggestedPostApproval.schedule_date);
                        }
                    }
                    jlVar = uk7Var.a;
                    if (jlVar == null && jlVar.a == kl.a) {
                        new sib(ic2Var.getContext(), this.d, uk7Var.a.a(), 13, px4.h(i2, fi7.E0(this.i.k)), null, fi7.E0(this.i.k)).show();
                        return;
                    }
                }
                uk7Var = null;
                jlVar = uk7Var.a;
                if (jlVar == null) {
                }
            } else if (pq7.v1(i2).t4.get(fi7Var.k.local_id) == null) {
                if (this.O) {
                    co1Var.r(ic2Var);
                } else {
                    co1Var.u0(ic2Var);
                }
            }
        }
    }

    @Override
    public final boolean L() {
        return !Y();
    }

    @Override
    public final void P(defpackage.fi7 r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t28.P(fi7, boolean):void");
    }

    @Override
    public final boolean S() {
        if (this.g0.i.q == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final void T(fi7 fi7Var) {
        if (fi7Var.D == 37) {
            this.o = cn.M(52.0f);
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
        x71 x71Var = this.H;
        x71Var.a = ((this.n - x71Var.d.getWidth()) / 2.0f) + f;
        this.H.b = f2;
        TextPaint textPaint = this.g;
        int color = textPaint.getColor();
        x71 x71Var2 = this.H;
        AtomicReference atomicReference = x71Var2.g;
        StaticLayout staticLayout = x71Var2.d;
        ArrayList arrayList = x71Var2.f;
        ic2 ic2Var = this.a;
        y8b.g(ic2Var, false, color, 0, atomicReference, 1, staticLayout, arrayList, canvas, false);
        x71 x71Var3 = this.H;
        co.drawAnimatedEmojis(canvas, x71Var3.d, x71Var3.h, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, ic2Var.L(textPaint.getColor()));
        canvas.restore();
    }

    public final float W(fi7 fi7Var) {
        pq7 v1;
        String str;
        if (fi7Var != null) {
            try {
                if (fi7Var.D == 22 && (str = (v1 = pq7.v1(this.c)).O2) != null && TextUtils.equals(fi7Var.k.action.wallpaper.uploadingImage, str)) {
                    return v1.P2.r;
                }
                return 1.0f;
            } catch (Exception e) {
                tk4.g(e, true);
                return 1.0f;
            }
        }
        return 1.0f;
    }

    public final boolean X(int i) {
        fi7 fi7Var = this.i;
        if (fi7Var != null && fi7Var.D == i) {
            return true;
        }
        return false;
    }

    public final boolean Y() {
        TLRPC.Message message;
        fi7 fi7Var = this.i;
        if (fi7Var != null && (message = fi7Var.k) != null && (message.action instanceof TLRPC.TL_messageActionSuggestedPostApproval)) {
            return true;
        }
        return false;
    }

    @Override
    public final int a(int i, CharSequence charSequence) {
        int a;
        fi7 fi7Var = this.i;
        if (charSequence != null && fi7Var != null && fi7Var.D == 22 && fi7.E0(fi7Var.k) >= 0 && (a = ws5.a(charSequence, this.g)) < i && a > i / 5.0f) {
            return a;
        }
        return i;
    }

    @Override
    public final void l(CharSequence charSequence) {
        CharSequence W2;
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
        fi7 fi7Var = this.i;
        boolean Y = Y();
        int i = this.c;
        CharSequence charSequence5 = null;
        if (Y) {
            TLRPC.Message message = fi7Var.k;
            if (((TLRPC.TL_messageActionSuggestedPostApproval) message.action).balance_too_low && !hh2.z(i, 24, fi7.E0(message))) {
                charSequence5 = xo6.M0(2131744601, null);
            }
            if (charSequence instanceof Spannable) {
                charSequence4 = kh2.i0(charSequence, (TextPaint) this.a.Q("paintChatActionText3"));
            } else {
                charSequence4 = charSequence;
            }
            n(null, null, charSequence4, false, charSequence5, 11, null, this.n, false);
            return;
        }
        int i2 = fi7Var.D;
        boolean z3 = false;
        long j = 0;
        if (i2 == 37) {
            TLRPC.Message message2 = fi7Var.k;
            TLRPC.TL_messageActionChangeCommunity tL_messageActionChangeCommunity = (TLRPC.TL_messageActionChangeCommunity) message2.action;
            long n = km3.n(message2.peer_id);
            boolean U = hh2.U(i, -n);
            if (n > 0) {
                z3 = true;
            }
            String r = km3.r(i, km3.n(fi7Var.k.from_id));
            String r2 = km3.r(i, -tL_messageActionChangeCommunity.community_id);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) zt2.a(fi7Var, r2, r, U, z3));
            n(null, null, spannableStringBuilder, false, xo6.M0(2131749267, null), 11, null, this.n, true);
        } else if (i2 == 21) {
            TLRPC.TL_messageActionSuggestProfilePhoto tL_messageActionSuggestProfilePhoto = (TLRPC.TL_messageActionSuggestProfilePhoto) fi7Var.k.action;
            pq7 v1 = pq7.v1(i);
            if (!fi7Var.a4()) {
                j = fi7.E0(fi7Var.k);
            }
            TLRPC.User a2 = v1.a2(Long.valueOf(j));
            if (!tL_messageActionSuggestProfilePhoto.video && ((photo = tL_messageActionSuggestProfilePhoto.photo) == null || (arrayList2 = photo.video_sizes) == null || arrayList2.isEmpty())) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (a2.id == hwc.h(i).n) {
                TLRPC.User a22 = pq7.v1(i).a2(Long.valueOf(fi7.E0(fi7Var.k)));
                if (z2) {
                    a0 = xo6.a0(null, null, 2131754537, a22.first_name);
                } else {
                    a0 = xo6.a0(null, null, 2131754541, a22.first_name);
                }
            } else {
                String str = a2.first_name;
                if (z2) {
                    a0 = xo6.a0(null, null, 2131754535, str);
                } else {
                    a0 = xo6.a0(null, null, 2131754539, str);
                }
            }
            CharSequence charSequence6 = a0;
            if (!tL_messageActionSuggestProfilePhoto.video && ((arrayList = tL_messageActionSuggestProfilePhoto.photo.video_sizes) == null || arrayList.isEmpty())) {
                M0 = xo6.M0(2131742990, null);
            } else {
                M0 = xo6.M0(2131742982, null);
            }
            n(null, null, charSequence6, false, M0, 11, null, this.n, true);
        } else if (i2 == 22) {
            pq7 v12 = pq7.v1(i);
            if (fi7Var.a4()) {
                E0 = 0;
            } else {
                E0 = fi7.E0(fi7Var.k);
            }
            TLRPC.User a23 = v12.a2(Long.valueOf(E0));
            if (fi7.E0(fi7Var.k) < 0) {
                charSequence2 = fi7Var.v;
            } else if (!fi7Var.a4() && fi7Var.k5() && fi7Var.e3()) {
                CharSequence charSequence7 = fi7Var.v;
                charSequence5 = xo6.M0(2131745847, null);
                charSequence3 = charSequence7;
                z = false;
                n(null, null, charSequence3, false, charSequence5, 11, null, this.n, z);
            } else if (a23 != null && a23.id == hwc.h(i).n) {
                charSequence2 = fi7Var.v;
            } else {
                charSequence2 = fi7Var.v;
                charSequence5 = xo6.M0(2131742981, null);
            }
            charSequence3 = charSequence2;
            z = true;
            n(null, null, charSequence3, false, charSequence5, 11, null, this.n, z);
        } else if (fi7Var.K4()) {
            TLRPC.User a24 = pq7.v1(i).a2(Long.valueOf(fi7Var.k.media.user_id));
            if (a24.self) {
                W2 = cn.W2(xo6.a0(null, null, 2131743885, pq7.v1(i).a2(Long.valueOf(fi7.E0(fi7Var.k))).first_name));
            } else {
                W2 = cn.W2(xo6.a0(null, null, 2131744061, a24.first_name));
            }
            n(null, null, W2, false, xo6.M0(2131744062, null), 11, null, this.n, true);
        }
    }

    @Override
    public final boolean m() {
        return Y();
    }

    @Override
    public final boolean p(Canvas canvas, fi7 fi7Var, float f, float f2) {
        float b;
        float f3;
        boolean z;
        int i;
        float b2;
        int i2;
        int i3;
        RadialProgress2 radialProgress2 = this.g0;
        a07 a07Var = radialProgress2.j;
        a07 a07Var2 = radialProgress2.i;
        if (fi7Var.D != 22) {
            return false;
        }
        if (radialProgress2.c) {
            b = a07Var.b();
        } else {
            b = a07Var2.b();
        }
        if (b == 1.0f && a07Var2.q == 4) {
            if (this.H != null) {
                V(canvas, f, f2);
            }
            return true;
        }
        if (this.i0 == null) {
            TextPaint textPaint = new TextPaint();
            this.h0 = textPaint;
            textPaint.setTextSize(cn.M(13.0f));
            ?? spannableStringBuilder = new SpannableStringBuilder(xo6.M0(2131754551, null));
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
                zvc zvcVar = new zvc();
                zvcVar.r = true;
                z = true;
                zvcVar.a = this.a;
                zvcVar.n = false;
                spannableString.setSpan(zvcVar, 0, spannableString.length(), 33);
                spannableStringBuilder.replace(indexOf, i2 + indexOf, spannableString);
            } else {
                z = true;
            }
            TextPaint textPaint2 = this.h0;
            x71 x71Var = this.H;
            if (x71Var == null) {
                i3 = z;
            } else {
                i3 = x71Var.c;
            }
            this.i0 = new StaticLayout(spannableStringBuilder, textPaint2, i3, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            f3 = 1.0f;
            z = true;
        }
        float W = W(fi7Var);
        StaticLayout staticLayout = this.k0;
        TextPaint textPaint3 = this.g;
        if (staticLayout == null || this.j0 != W) {
            this.j0 = W;
            String i4 = xyb.i(new StringBuilder(), (int) (W * 100.0f), "%");
            x71 x71Var2 = this.H;
            if (x71Var2 == null) {
                i = z;
            } else {
                i = x71Var2.c;
            }
            this.k0 = new StaticLayout(i4, textPaint3, i, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        }
        this.h0.setColor(textPaint3.getColor());
        if (a07Var2.q == 4) {
            if (radialProgress2.c) {
                b2 = a07Var.b();
            } else {
                b2 = a07Var2.b();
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
            canvas.translate(0.0f, cn.M(4.0f) + this.i0.getHeight());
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
        canvas.translate((this.n - this.k0.getWidth()) / 2.0f, cn.M(4.0f) + this.i0.getHeight());
        this.k0.draw(canvas);
        canvas.restore();
        return z;
    }

    @Override
    public final void q(Canvas canvas, fi7 fi7Var) {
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
        } else if (fi7Var.K4()) {
            canvas.save();
            canvas.translate(-this.k, -this.l);
            hqb hqbVar = this.a.L0;
            TLRPC.MessageMedia messageMedia = fi7Var.k.media;
            hqbVar.d = messageMedia.storyItem;
            hqbVar.c = messageMedia.id;
            kqb.h(messageMedia.user_id, canvas, this.e, hqbVar);
            canvas.restore();
        } else {
            super.q(canvas, fi7Var);
        }
    }

    @Override
    public final void r(Canvas canvas, fi7 fi7Var) {
        if (fi7Var.D == 37) {
            yx3.a(canvas, l8c.P0, this.u + cn.M(26.0f), this.v + cn.M(26.0f), cn.M(52.0f));
        }
        float f = this.u;
        float f2 = this.v;
        RadialProgress2 radialProgress2 = this.g0;
        radialProgress2.a.set(f, f2, this.w + f, this.x + f2);
        int i = fi7Var.D;
        if (i == 21) {
            m06 m06Var = (m06) pq7.v1(this.c).t4.get(fi7Var.k.local_id);
            if (m06Var != null) {
                radialProgress2.n(true, m06Var.a0);
                radialProgress2.setCircleRadius(((int) (this.w * 0.5f)) + 1);
                radialProgress2.G = cn.M(24.0f);
                radialProgress2.f(l8c.We, l8c.Xe, l8c.Ye, l8c.Ze);
                if (m06Var.a0 == 1.0f) {
                    radialProgress2.setIcon(4, true, true);
                } else {
                    radialProgress2.setIcon(3, true, true);
                }
            }
            radialProgress2.draw(canvas);
        } else if (i == 22) {
            float W = W(fi7Var);
            radialProgress2.n(true, W);
            radialProgress2.setCircleRadius(cn.M(26.0f));
            radialProgress2.G = cn.M(24.0f);
            radialProgress2.f(l8c.We, l8c.Xe, l8c.Ye, l8c.Ze);
            if (W == 1.0f) {
                radialProgress2.setIcon(4, true, true);
            } else {
                radialProgress2.setIcon(3, true, true);
            }
            radialProgress2.draw(canvas);
        }
    }

    @Override
    public final int t(fi7 fi7Var) {
        float f;
        if (Y()) {
            return 0;
        }
        if (fi7Var.D == 37) {
            f = 52.0f;
        } else {
            f = 78.0f;
        }
        return cn.M(f);
    }

    @Override
    public final int u() {
        if (X(37)) {
            return cn.M(14.0f);
        }
        return super.u();
    }

    @Override
    public final float v() {
        if (X(37)) {
            return cn.M(2.0f);
        }
        return 0.0f;
    }

    @Override
    public final float w(fi7 fi7Var) {
        if (!cn.S1() && Y()) {
            return 1.2f;
        }
        return 1.0f;
    }
}
