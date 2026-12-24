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
public final class iw7 extends e61 {
    public final RadialProgress2 g0;
    public TextPaint h0;
    public StaticLayout i0;
    public float j0;
    public StaticLayout k0;
    public Drawable l0;
    private Path m0;

    public iw7(je2 je2Var, int i, k0c k0cVar) {
        super(je2Var, i, k0cVar);
        this.g0 = new RadialProgress2(je2Var, null);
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
    public final boolean F(fc7 fc7Var) {
        return true;
    }

    @Override
    public final boolean G() {
        return X(22);
    }

    @Override
    public final void I(fc7 fc7Var, fm1 fm1Var) {
        te7 te7Var;
        ik ikVar;
        if (fm1Var != null) {
            int i = fc7Var.D;
            da2 da2Var = this.a;
            if (i == 37) {
                da2Var.playSoundEffect(0);
                e T = LaunchActivity.T();
                if (T != null) {
                    new gr2(T, ((TLRPC.TL_messageActionChangeCommunity) fc7Var.k.action).community_id, null, null).show();
                    return;
                }
                return;
            }
            boolean Y = Y();
            int i2 = this.c;
            if (Y && ((TLRPC.TL_messageActionSuggestedPostApproval) fc7Var.k.action).balance_too_low) {
                da2Var.playSoundEffect(0);
                TLRPC.Message message = this.i.k;
                if (message != null) {
                    TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                    if (suggestedPost != null) {
                        te7Var = te7.b(suggestedPost);
                    } else {
                        TLRPC.MessageAction messageAction = message.action;
                        if (messageAction instanceof TLRPC.TL_messageActionSuggestedPostApproval) {
                            TLRPC.TL_messageActionSuggestedPostApproval tL_messageActionSuggestedPostApproval = (TLRPC.TL_messageActionSuggestedPostApproval) messageAction;
                            te7Var = new te7(ik.m(tL_messageActionSuggestedPostApproval.price), tL_messageActionSuggestedPostApproval.schedule_date);
                        }
                    }
                    ikVar = te7Var.a;
                    if (ikVar == null && ikVar.a == jk.a) {
                        new uab(da2Var.getContext(), this.d, te7Var.a.a(), 13, ps4.h(i2, fc7.E0(this.i.k)), null, fc7.E0(this.i.k)).show();
                        return;
                    }
                }
                te7Var = null;
                ikVar = te7Var.a;
                if (ikVar == null) {
                }
            } else if (pk7.u1(i2).p4.get(fc7Var.k.local_id) == null) {
                if (this.O) {
                    fm1Var.n(da2Var);
                } else {
                    fm1Var.A(da2Var);
                }
            }
        }
    }

    @Override
    public final boolean L() {
        return !Y();
    }

    @Override
    public final void P(defpackage.fc7 r29, boolean r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw7.P(fc7, boolean):void");
    }

    @Override
    public final boolean S() {
        if (this.g0.i.q == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final void T(fc7 fc7Var) {
        if (fc7Var.D == 37) {
            this.o = bm.M(52.0f);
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
        d61 d61Var = this.H;
        d61Var.a = ((this.n - d61Var.d.getWidth()) / 2.0f) + f;
        this.H.b = f2;
        TextPaint textPaint = this.g;
        int color = textPaint.getColor();
        d61 d61Var2 = this.H;
        AtomicReference atomicReference = d61Var2.g;
        StaticLayout staticLayout = d61Var2.d;
        ArrayList arrayList = d61Var2.f;
        da2 da2Var = this.a;
        d1b.g(da2Var, false, color, 0, atomicReference, 1, staticLayout, arrayList, canvas, false);
        d61 d61Var3 = this.H;
        bn.drawAnimatedEmojis(canvas, d61Var3.d, d61Var3.h, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, da2Var.O(textPaint.getColor()));
        canvas.restore();
    }

    public final float W(fc7 fc7Var) {
        pk7 u1;
        String str;
        if (fc7Var != null) {
            try {
                if (fc7Var.D == 22 && (str = (u1 = pk7.u1(this.c)).L2) != null && TextUtils.equals(fc7Var.k.action.wallpaper.uploadingImage, str)) {
                    return u1.M2.r;
                }
                return 1.0f;
            } catch (Exception e) {
                zf4.g(e, true);
                return 1.0f;
            }
        }
        return 1.0f;
    }

    public final boolean X(int i) {
        fc7 fc7Var = this.i;
        if (fc7Var != null && fc7Var.D == i) {
            return true;
        }
        return false;
    }

    public final boolean Y() {
        TLRPC.Message message;
        fc7 fc7Var = this.i;
        if (fc7Var != null && (message = fc7Var.k) != null && (message.action instanceof TLRPC.TL_messageActionSuggestedPostApproval)) {
            return true;
        }
        return false;
    }

    @Override
    public final int a(int i, CharSequence charSequence) {
        int a;
        fc7 fc7Var = this.i;
        if (charSequence != null && fc7Var != null && fc7Var.D == 22 && fc7.E0(fc7Var.k) >= 0 && (a = in5.a(charSequence, this.g)) < i && a > i / 5.0f) {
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
        fc7 fc7Var = this.i;
        boolean Y = Y();
        int i = this.c;
        CharSequence charSequence5 = null;
        if (Y) {
            TLRPC.Message message = fc7Var.k;
            if (((TLRPC.TL_messageActionSuggestedPostApproval) message.action).balance_too_low && !bf2.z(i, 24, fc7.E0(message))) {
                charSequence5 = wi6.M0(2131744632, null);
            }
            if (charSequence instanceof Spannable) {
                charSequence4 = ef2.j0(charSequence, (TextPaint) this.a.T("paintChatActionText3"));
            } else {
                charSequence4 = charSequence;
            }
            n(null, null, charSequence4, false, charSequence5, 11, null, this.n, false);
            return;
        }
        int i2 = fc7Var.D;
        boolean z3 = false;
        long j = 0;
        if (i2 == 37) {
            TLRPC.Message message2 = fc7Var.k;
            TLRPC.TL_messageActionChangeCommunity tL_messageActionChangeCommunity = (TLRPC.TL_messageActionChangeCommunity) message2.action;
            long n = qi3.n(message2.peer_id);
            boolean U = bf2.U(i, -n);
            if (n > 0) {
                z3 = true;
            }
            String r = qi3.r(i, qi3.n(fc7Var.k.from_id));
            String r2 = qi3.r(i, -tL_messageActionChangeCommunity.community_id);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) pr2.a(fc7Var, r2, r, U, z3));
            n(null, null, spannableStringBuilder, false, wi6.M0(2131749300, null), 11, null, this.n, true);
        } else if (i2 == 21) {
            TLRPC.TL_messageActionSuggestProfilePhoto tL_messageActionSuggestProfilePhoto = (TLRPC.TL_messageActionSuggestProfilePhoto) fc7Var.k.action;
            pk7 u1 = pk7.u1(i);
            if (!fc7Var.Y3()) {
                j = fc7.E0(fc7Var.k);
            }
            TLRPC.User Z1 = u1.Z1(Long.valueOf(j));
            if (!tL_messageActionSuggestProfilePhoto.video && ((photo = tL_messageActionSuggestProfilePhoto.photo) == null || (arrayList2 = photo.video_sizes) == null || arrayList2.isEmpty())) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (Z1.id == znc.h(i).n) {
                TLRPC.User Z12 = pk7.u1(i).Z1(Long.valueOf(fc7.E0(fc7Var.k)));
                if (z2) {
                    a0 = wi6.a0(null, null, 2131754537, Z12.first_name);
                } else {
                    a0 = wi6.a0(null, null, 2131754541, Z12.first_name);
                }
            } else {
                String str = Z1.first_name;
                if (z2) {
                    a0 = wi6.a0(null, null, 2131754535, str);
                } else {
                    a0 = wi6.a0(null, null, 2131754539, str);
                }
            }
            CharSequence charSequence6 = a0;
            if (!tL_messageActionSuggestProfilePhoto.video && ((arrayList = tL_messageActionSuggestProfilePhoto.photo.video_sizes) == null || arrayList.isEmpty())) {
                M0 = wi6.M0(2131743021, null);
            } else {
                M0 = wi6.M0(2131743013, null);
            }
            n(null, null, charSequence6, false, M0, 11, null, this.n, true);
        } else if (i2 == 22) {
            pk7 u12 = pk7.u1(i);
            if (fc7Var.Y3()) {
                E0 = 0;
            } else {
                E0 = fc7.E0(fc7Var.k);
            }
            TLRPC.User Z13 = u12.Z1(Long.valueOf(E0));
            if (fc7.E0(fc7Var.k) < 0) {
                charSequence2 = fc7Var.v;
            } else if (!fc7Var.Y3() && fc7Var.i5() && fc7Var.c3()) {
                CharSequence charSequence7 = fc7Var.v;
                charSequence5 = wi6.M0(2131745878, null);
                charSequence3 = charSequence7;
                z = false;
                n(null, null, charSequence3, false, charSequence5, 11, null, this.n, z);
            } else if (Z13 != null && Z13.id == znc.h(i).n) {
                charSequence2 = fc7Var.v;
            } else {
                charSequence2 = fc7Var.v;
                charSequence5 = wi6.M0(2131743012, null);
            }
            charSequence3 = charSequence2;
            z = true;
            n(null, null, charSequence3, false, charSequence5, 11, null, this.n, z);
        } else if (fc7Var.I4()) {
            TLRPC.User Z14 = pk7.u1(i).Z1(Long.valueOf(fc7Var.k.media.user_id));
            if (Z14.self) {
                W2 = bm.W2(wi6.a0(null, null, 2131743916, pk7.u1(i).Z1(Long.valueOf(fc7.E0(fc7Var.k))).first_name));
            } else {
                W2 = bm.W2(wi6.a0(null, null, 2131744092, Z14.first_name));
            }
            n(null, null, W2, false, wi6.M0(2131744093, null), 11, null, this.n, true);
        }
    }

    @Override
    public final boolean m() {
        return Y();
    }

    @Override
    public final boolean p(Canvas canvas, fc7 fc7Var, float f, float f2) {
        float b;
        float f3;
        boolean z;
        int i;
        float b2;
        int i2;
        int i3;
        RadialProgress2 radialProgress2 = this.g0;
        wt6 wt6Var = radialProgress2.j;
        wt6 wt6Var2 = radialProgress2.i;
        if (fc7Var.D != 22) {
            return false;
        }
        if (radialProgress2.c) {
            b = wt6Var.b();
        } else {
            b = wt6Var2.b();
        }
        if (b == 1.0f && wt6Var2.q == 4) {
            if (this.H != null) {
                V(canvas, f, f2);
            }
            return true;
        }
        if (this.i0 == null) {
            TextPaint textPaint = new TextPaint();
            this.h0 = textPaint;
            textPaint.setTextSize(bm.M(13.0f));
            ?? spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131754551, null));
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
                rnc rncVar = new rnc();
                rncVar.r = true;
                z = true;
                rncVar.a = this.a;
                rncVar.n = false;
                spannableString.setSpan(rncVar, 0, spannableString.length(), 33);
                spannableStringBuilder.replace(indexOf, i2 + indexOf, spannableString);
            } else {
                z = true;
            }
            TextPaint textPaint2 = this.h0;
            d61 d61Var = this.H;
            if (d61Var == null) {
                i3 = z;
            } else {
                i3 = d61Var.c;
            }
            this.i0 = new StaticLayout(spannableStringBuilder, textPaint2, i3, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            f3 = 1.0f;
            z = true;
        }
        float W = W(fc7Var);
        StaticLayout staticLayout = this.k0;
        TextPaint textPaint3 = this.g;
        if (staticLayout == null || this.j0 != W) {
            this.j0 = W;
            String l = nu9.l(new StringBuilder(), (int) (W * 100.0f), "%");
            d61 d61Var2 = this.H;
            if (d61Var2 == null) {
                i = z;
            } else {
                i = d61Var2.c;
            }
            this.k0 = new StaticLayout(l, textPaint3, i, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        }
        this.h0.setColor(textPaint3.getColor());
        if (wt6Var2.q == 4) {
            if (radialProgress2.c) {
                b2 = wt6Var.b();
            } else {
                b2 = wt6Var2.b();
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
            canvas.translate(0.0f, bm.M(4.0f) + this.i0.getHeight());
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
        canvas.translate((this.n - this.k0.getWidth()) / 2.0f, bm.M(4.0f) + this.i0.getHeight());
        this.k0.draw(canvas);
        canvas.restore();
        return z;
    }

    @Override
    public final void q(Canvas canvas, fc7 fc7Var) {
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
        } else if (fc7Var.I4()) {
            canvas.save();
            canvas.translate(-this.k, -this.l);
            lib libVar = this.a.I0;
            TLRPC.MessageMedia messageMedia = fc7Var.k.media;
            libVar.d = messageMedia.storyItem;
            libVar.c = messageMedia.id;
            oib.h(messageMedia.user_id, canvas, this.e, libVar);
            canvas.restore();
        } else {
            super.q(canvas, fc7Var);
        }
    }

    @Override
    public final void r(Canvas canvas, fc7 fc7Var) {
        if (fc7Var.D == 37) {
            eu3.a(canvas, p0c.P0, this.u + bm.M(26.0f), this.v + bm.M(26.0f), bm.M(52.0f));
        }
        float f = this.u;
        float f2 = this.v;
        RadialProgress2 radialProgress2 = this.g0;
        radialProgress2.a.set(f, f2, this.w + f, this.x + f2);
        int i = fc7Var.D;
        if (i == 21) {
            vu5 vu5Var = (vu5) pk7.u1(this.c).p4.get(fc7Var.k.local_id);
            if (vu5Var != null) {
                radialProgress2.n(true, vu5Var.X);
                radialProgress2.setCircleRadius(((int) (this.w * 0.5f)) + 1);
                radialProgress2.G = bm.M(24.0f);
                radialProgress2.f(p0c.We, p0c.Xe, p0c.Ye, p0c.Ze);
                if (vu5Var.X == 1.0f) {
                    radialProgress2.setIcon(4, true, true);
                } else {
                    radialProgress2.setIcon(3, true, true);
                }
            }
            radialProgress2.draw(canvas);
        } else if (i == 22) {
            float W = W(fc7Var);
            radialProgress2.n(true, W);
            radialProgress2.setCircleRadius(bm.M(26.0f));
            radialProgress2.G = bm.M(24.0f);
            radialProgress2.f(p0c.We, p0c.Xe, p0c.Ye, p0c.Ze);
            if (W == 1.0f) {
                radialProgress2.setIcon(4, true, true);
            } else {
                radialProgress2.setIcon(3, true, true);
            }
            radialProgress2.draw(canvas);
        }
    }

    @Override
    public final int t(fc7 fc7Var) {
        float f;
        if (Y()) {
            return 0;
        }
        if (fc7Var.D == 37) {
            f = 52.0f;
        } else {
            f = 78.0f;
        }
        return bm.M(f);
    }

    @Override
    public final int u() {
        if (X(37)) {
            return bm.M(14.0f);
        }
        return super.u();
    }

    @Override
    public final float v() {
        if (X(37)) {
            return bm.M(2.0f);
        }
        return 0.0f;
    }

    @Override
    public final float w(fc7 fc7Var) {
        if (!bm.S1() && Y()) {
            return 1.2f;
        }
        return 1.0f;
    }
}
