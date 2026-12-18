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
public final class f18 extends y61 {
    public final RadialProgress2 g0;
    public TextPaint h0;
    public StaticLayout i0;
    public float j0;
    public StaticLayout k0;
    public Drawable l0;
    private Path m0;

    public f18(mf2 mf2Var, int i, f6c f6cVar) {
        super(mf2Var, i, f6cVar);
        this.g0 = new RadialProgress2(mf2Var, null);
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
    public final boolean F(ug7 ug7Var) {
        return true;
    }

    @Override
    public final boolean G() {
        return X(22);
    }

    @Override
    public final void I(ug7 ug7Var, en1 en1Var) {
        ij7 ij7Var;
        jk jkVar;
        if (en1Var != null) {
            int i = ug7Var.D;
            hb2 hb2Var = this.a;
            if (i == 37) {
                hb2Var.playSoundEffect(0);
                e S = LaunchActivity.S();
                if (S != null) {
                    new ns2(S, ((TLRPC.TL_messageActionChangeCommunity) ug7Var.k.action).community_id, null, null).show();
                    return;
                }
                return;
            }
            boolean Y = Y();
            int i2 = this.c;
            if (Y && ((TLRPC.TL_messageActionSuggestedPostApproval) ug7Var.k.action).balance_too_low) {
                hb2Var.playSoundEffect(0);
                TLRPC.Message message = this.i.k;
                if (message != null) {
                    TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                    if (suggestedPost != null) {
                        ij7Var = ij7.b(suggestedPost);
                    } else {
                        TLRPC.MessageAction messageAction = message.action;
                        if (messageAction instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
                            TLRPC.TL_messageActionSuggestedPostApproval tL_messageActionSuggestedPostApproval = (TLRPC.TL_messageActionSuggestedPostApproval) messageAction;
                            ij7Var = new ij7(jk.m(tL_messageActionSuggestedPostApproval.price), tL_messageActionSuggestedPostApproval.schedule_date);
                        }
                    }
                    jkVar = ij7Var.a;
                    if (jkVar == null && jkVar.a == kk.a) {
                        new ugb(hb2Var.getContext(), this.d, ij7Var.a.a(), 13, lw4.h(i2, ug7.B0(this.i.k)), null, ug7.B0(this.i.k)).show();
                        return;
                    }
                }
                ij7Var = null;
                jkVar = ij7Var.a;
                if (jkVar == null) {
                }
            } else if (ep7.s1(i2).s4.get(ug7Var.k.local_id) == null) {
                if (this.O) {
                    en1Var.q(hb2Var);
                } else {
                    en1Var.w0(hb2Var);
                }
            }
        }
    }

    @Override
    public final boolean L() {
        return !Y();
    }

    @Override
    public final void P(defpackage.ug7 r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f18.P(ug7, boolean):void");
    }

    @Override
    public final boolean S() {
        if (this.g0.i.q == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final void T(ug7 ug7Var) {
        if (ug7Var.D == 37) {
            this.o = cm.M(52.0f);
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
        x61 x61Var = this.H;
        x61Var.a = ((this.n - x61Var.d.getWidth()) / 2.0f) + f;
        this.H.b = f2;
        TextPaint textPaint = this.g;
        int color = textPaint.getColor();
        x61 x61Var2 = this.H;
        AtomicReference atomicReference = x61Var2.g;
        StaticLayout staticLayout = x61Var2.d;
        ArrayList arrayList = x61Var2.f;
        hb2 hb2Var = this.a;
        b7b.g(hb2Var, false, color, 0, atomicReference, 1, staticLayout, arrayList, canvas, false);
        x61 x61Var3 = this.H;
        cn.drawAnimatedEmojis(canvas, x61Var3.d, x61Var3.h, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, hb2Var.N(textPaint.getColor()));
        canvas.restore();
    }

    public final float W(ug7 ug7Var) {
        ep7 s1;
        String str;
        if (ug7Var != null) {
            try {
                if (ug7Var.D == 22 && (str = (s1 = ep7.s1(this.c)).O2) != null && TextUtils.equals(ug7Var.k.action.wallpaper.uploadingImage, str)) {
                    return s1.P2.r;
                }
                return 1.0f;
            } catch (Exception e) {
                pj4.g(e, true);
                return 1.0f;
            }
        }
        return 1.0f;
    }

    public final boolean X(int i) {
        ug7 ug7Var = this.i;
        if (ug7Var != null && ug7Var.D == i) {
            return true;
        }
        return false;
    }

    public final boolean Y() {
        TLRPC.Message message;
        ug7 ug7Var = this.i;
        if (ug7Var != null && (message = ug7Var.k) != null && (message.action instanceof TLRPC.TL_messageActionSuggestedPostApproval)) {
            return true;
        }
        return false;
    }

    @Override
    public final int a(int i, CharSequence charSequence) {
        int a;
        ug7 ug7Var = this.i;
        if (charSequence != null && ug7Var != null && ug7Var.D == 22 && ug7.B0(ug7Var.k) >= 0 && (a = pr5.a(charSequence, this.g)) < i && a > i / 5.0f) {
            return a;
        }
        return i;
    }

    @Override
    public final void l(CharSequence charSequence) {
        CharSequence V2;
        long B0;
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
        ug7 ug7Var = this.i;
        boolean Y = Y();
        int i = this.c;
        CharSequence charSequence5 = null;
        if (Y) {
            TLRPC.Message message = ug7Var.k;
            if (((TLRPC.TL_messageActionSuggestedPostApproval) message.action).balance_too_low && !dg2.z(i, 24, ug7.B0(message))) {
                charSequence5 = on6.M0(2131744675, null);
            }
            if (charSequence instanceof Spannable) {
                charSequence4 = gg2.j0(charSequence, (TextPaint) this.a.T("paintChatActionText3"));
            } else {
                charSequence4 = charSequence;
            }
            n(null, null, charSequence4, false, charSequence5, 11, null, this.n, false);
            return;
        }
        int i2 = ug7Var.D;
        boolean z3 = false;
        long j = 0;
        if (i2 == 37) {
            TLRPC.Message message2 = ug7Var.k;
            TLRPC.TL_messageActionChangeCommunity tL_messageActionChangeCommunity = (TLRPC.TL_messageActionChangeCommunity) message2.action;
            long n = gl3.n(message2.peer_id);
            boolean U = dg2.U(i, -n);
            if (n > 0) {
                z3 = true;
            }
            String r = gl3.r(i, gl3.n(ug7Var.k.from_id));
            String r2 = gl3.r(i, -tL_messageActionChangeCommunity.community_id);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) ws2.a(ug7Var, r2, r, U, z3));
            n(null, null, spannableStringBuilder, false, on6.M0(2131749313, null), 11, null, this.n, true);
        } else if (i2 == 21) {
            TLRPC.TL_messageActionSuggestProfilePhoto tL_messageActionSuggestProfilePhoto = (TLRPC.TL_messageActionSuggestProfilePhoto) ug7Var.k.action;
            ep7 s1 = ep7.s1(i);
            if (!ug7Var.T3()) {
                j = ug7.B0(ug7Var.k);
            }
            TLRPC.User X1 = s1.X1(Long.valueOf(j));
            if (!tL_messageActionSuggestProfilePhoto.video && ((photo = tL_messageActionSuggestProfilePhoto.photo) == null || (arrayList2 = photo.video_sizes) == null || arrayList2.isEmpty())) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (X1.id == ztc.h(i).n) {
                TLRPC.User X12 = ep7.s1(i).X1(Long.valueOf(ug7.B0(ug7Var.k)));
                if (z2) {
                    a0 = on6.a0(null, null, 2131754537, X12.first_name);
                } else {
                    a0 = on6.a0(null, null, 2131754541, X12.first_name);
                }
            } else {
                String str = X1.first_name;
                if (z2) {
                    a0 = on6.a0(null, null, 2131754535, str);
                } else {
                    a0 = on6.a0(null, null, 2131754539, str);
                }
            }
            CharSequence charSequence6 = a0;
            if (!tL_messageActionSuggestProfilePhoto.video && ((arrayList = tL_messageActionSuggestProfilePhoto.photo.video_sizes) == null || arrayList.isEmpty())) {
                M0 = on6.M0(2131743066, null);
            } else {
                M0 = on6.M0(2131743058, null);
            }
            n(null, null, charSequence6, false, M0, 11, null, this.n, true);
        } else if (i2 == 22) {
            ep7 s12 = ep7.s1(i);
            if (ug7Var.T3()) {
                B0 = 0;
            } else {
                B0 = ug7.B0(ug7Var.k);
            }
            TLRPC.User X13 = s12.X1(Long.valueOf(B0));
            if (ug7.B0(ug7Var.k) < 0) {
                charSequence2 = ug7Var.v;
            } else if (!ug7Var.T3() && ug7Var.d5() && ug7Var.X2()) {
                CharSequence charSequence7 = ug7Var.v;
                charSequence5 = on6.M0(2131745892, null);
                charSequence3 = charSequence7;
                z = false;
                n(null, null, charSequence3, false, charSequence5, 11, null, this.n, z);
            } else if (X13 != null && X13.id == ztc.h(i).n) {
                charSequence2 = ug7Var.v;
            } else {
                charSequence2 = ug7Var.v;
                charSequence5 = on6.M0(2131743057, null);
            }
            charSequence3 = charSequence2;
            z = true;
            n(null, null, charSequence3, false, charSequence5, 11, null, this.n, z);
        } else if (ug7Var.D4()) {
            TLRPC.User X14 = ep7.s1(i).X1(Long.valueOf(ug7Var.k.media.user_id));
            if (X14.self) {
                V2 = cm.V2(on6.a0(null, null, 2131743959, ep7.s1(i).X1(Long.valueOf(ug7.B0(ug7Var.k))).first_name));
            } else {
                V2 = cm.V2(on6.a0(null, null, 2131744135, X14.first_name));
            }
            n(null, null, V2, false, on6.M0(2131744136, null), 11, null, this.n, true);
        }
    }

    @Override
    public final boolean m() {
        return Y();
    }

    @Override
    public final boolean p(Canvas canvas, ug7 ug7Var, float f, float f2) {
        float b;
        float f3;
        boolean z;
        int i;
        float b2;
        int i2;
        int i3;
        RadialProgress2 radialProgress2 = this.g0;
        py6 py6Var = radialProgress2.j;
        py6 py6Var2 = radialProgress2.i;
        if (ug7Var.D != 22) {
            return false;
        }
        if (radialProgress2.c) {
            b = py6Var.b();
        } else {
            b = py6Var2.b();
        }
        if (b == 1.0f && py6Var2.q == 4) {
            if (this.H != null) {
                V(canvas, f, f2);
            }
            return true;
        }
        if (this.i0 == null) {
            TextPaint textPaint = new TextPaint();
            this.h0 = textPaint;
            textPaint.setTextSize(cm.M(13.0f));
            ?? spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131754551, null));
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
                rtc rtcVar = new rtc();
                rtcVar.r = true;
                z = true;
                rtcVar.a = this.a;
                rtcVar.n = false;
                spannableString.setSpan(rtcVar, 0, spannableString.length(), 33);
                spannableStringBuilder.replace(indexOf, i2 + indexOf, spannableString);
            } else {
                z = true;
            }
            TextPaint textPaint2 = this.h0;
            x61 x61Var = this.H;
            if (x61Var == null) {
                i3 = z;
            } else {
                i3 = x61Var.c;
            }
            this.i0 = new StaticLayout(spannableStringBuilder, textPaint2, i3, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            f3 = 1.0f;
            z = true;
        }
        float W = W(ug7Var);
        StaticLayout staticLayout = this.k0;
        TextPaint textPaint3 = this.g;
        if (staticLayout == null || this.j0 != W) {
            this.j0 = W;
            String h = cyb.h(new StringBuilder(), (int) (W * 100.0f), "%");
            x61 x61Var2 = this.H;
            if (x61Var2 == null) {
                i = z;
            } else {
                i = x61Var2.c;
            }
            this.k0 = new StaticLayout(h, textPaint3, i, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        }
        this.h0.setColor(textPaint3.getColor());
        if (py6Var2.q == 4) {
            if (radialProgress2.c) {
                b2 = py6Var.b();
            } else {
                b2 = py6Var2.b();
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
            canvas.translate(0.0f, cm.M(4.0f) + this.i0.getHeight());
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
        canvas.translate((this.n - this.k0.getWidth()) / 2.0f, cm.M(4.0f) + this.i0.getHeight());
        this.k0.draw(canvas);
        canvas.restore();
        return z;
    }

    @Override
    public final void q(Canvas canvas, ug7 ug7Var) {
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
        } else if (ug7Var.D4()) {
            canvas.save();
            canvas.translate(-this.k, -this.l);
            job jobVar = this.a.L0;
            TLRPC.MessageMedia messageMedia = ug7Var.k.media;
            jobVar.d = messageMedia.storyItem;
            jobVar.c = messageMedia.id;
            mob.h(messageMedia.user_id, canvas, this.e, jobVar);
            canvas.restore();
        } else {
            super.q(canvas, ug7Var);
        }
    }

    @Override
    public final void r(Canvas canvas, ug7 ug7Var) {
        if (ug7Var.D == 37) {
            rw3.a(canvas, j6c.P0, this.u + cm.M(26.0f), this.v + cm.M(26.0f), cm.M(52.0f));
        }
        float f = this.u;
        float f2 = this.v;
        RadialProgress2 radialProgress2 = this.g0;
        radialProgress2.a.set(f, f2, this.w + f, this.x + f2);
        int i = ug7Var.D;
        if (i == 21) {
            fz5 fz5Var = (fz5) ep7.s1(this.c).s4.get(ug7Var.k.local_id);
            if (fz5Var != null) {
                radialProgress2.n(true, fz5Var.a0);
                radialProgress2.setCircleRadius(((int) (this.w * 0.5f)) + 1);
                radialProgress2.G = cm.M(24.0f);
                radialProgress2.f(j6c.We, j6c.Xe, j6c.Ye, j6c.Ze);
                if (fz5Var.a0 == 1.0f) {
                    radialProgress2.setIcon(4, true, true);
                } else {
                    radialProgress2.setIcon(3, true, true);
                }
            }
            radialProgress2.draw(canvas);
        } else if (i == 22) {
            float W = W(ug7Var);
            radialProgress2.n(true, W);
            radialProgress2.setCircleRadius(cm.M(26.0f));
            radialProgress2.G = cm.M(24.0f);
            radialProgress2.f(j6c.We, j6c.Xe, j6c.Ye, j6c.Ze);
            if (W == 1.0f) {
                radialProgress2.setIcon(4, true, true);
            } else {
                radialProgress2.setIcon(3, true, true);
            }
            radialProgress2.draw(canvas);
        }
    }

    @Override
    public final int t(ug7 ug7Var) {
        float f;
        if (Y()) {
            return 0;
        }
        if (ug7Var.D == 37) {
            f = 52.0f;
        } else {
            f = 78.0f;
        }
        return cm.M(f);
    }

    @Override
    public final int u() {
        if (X(37)) {
            return cm.M(14.0f);
        }
        return super.u();
    }

    @Override
    public final float v() {
        if (X(37)) {
            return cm.M(2.0f);
        }
        return 0.0f;
    }

    @Override
    public final float w(ug7 ug7Var) {
        if (!cm.R1() && Y()) {
            return 1.2f;
        }
        return 1.0f;
    }
}
