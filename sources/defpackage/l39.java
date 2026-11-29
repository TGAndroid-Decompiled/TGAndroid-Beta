package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class l39 extends FrameLayout {
    public final rc0 a;
    public final ImageReceiver b;
    public final osa c;
    public final vh2 d;
    public final ImageView e;
    public final wqb f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public l39(wqb wqbVar, Context context, boolean z) {
        super(context);
        int i;
        float f;
        int i2;
        this.a = new rc0((wqb) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = wqbVar;
        setWillNotDraw(false);
        if (z) {
            i = 42;
        } else {
            i = 16;
        }
        osa osaVar = new osa(context);
        this.c = osaVar;
        osaVar.setLines(2);
        osaVar.setEllipsize(TextUtils.TruncateAt.END);
        asb.X(osaVar, brb.z6, wqbVar);
        osaVar.setTextSize(1, 14.0f);
        boolean z2 = nd6.a0;
        if (z2) {
            f = i;
        } else {
            f = 64.0f;
        }
        addView(osaVar, dve.d(-1, -2.0f, 7, f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231632);
            asb.s(imageView, brb.Li, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            if (nd6.a0) {
                i2 = 3;
            } else {
                i2 = 5;
            }
            addView(imageView, dve.e(50, 50, i2 | 112));
        } else {
            this.e = null;
        }
        vh2 vh2Var = new vh2(21, wqbVar, getContext());
        this.d = vh2Var;
        vh2Var.b(-1, brb.d6, brb.k7);
        vh2Var.setDrawUnchecked(false);
        vh2Var.setDrawBackgroundAsArc(3);
        addView(vh2Var, dve.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(p39 p39Var, String str, boolean z) {
        boolean z2;
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        ep5 ep5Var;
        int[] iArr;
        int length;
        String str3 = str;
        if (p39Var != null) {
            z2 = p39Var.g;
        } else {
            z2 = false;
        }
        this.h = z2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) p39Var.b);
        spannableStringBuilder.setSpan(new bbc(hm.o()), 0, spannableStringBuilder.length(), 33);
        int i = brb.G6;
        wqb wqbVar = this.f;
        spannableStringBuilder.setSpan(new kp4(i, wqbVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            kp4 kp4Var = new kp4(brb.o6, wqbVar);
            if (str3.length() <= 0) {
                length = 1;
            } else {
                length = str3.length();
            }
            spannableStringBuilder.setSpan(kp4Var, 0, Math.min(length, spannableStringBuilder.length()), 33);
        }
        s67 s67Var = p39Var.e;
        osa osaVar = this.c;
        if (s67Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = p39Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = p39Var.e.v;
            }
            CharSequence m = uw3.m(new SpannableStringBuilder(charSequence), osaVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = p39Var.e.k;
            if (message != null) {
                s67.A5(m, message.entities, osaVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (p39Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int L = hm.q.x - hm.L(80.0f);
            int i2 = t0.d;
            SpannableString spannableString = new SpannableString("+");
            t0 t0Var = new t0(p39Var.a() - 1);
            this.n[0] = (int) (((qnb) t0Var.c).c + hm.L(10.0f));
            spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, osaVar.getPaint(), (L * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        osaVar.setText(spannableStringBuilder);
        int i3 = aec.t0;
        TLRPC.MessageMedia m1 = s67.m1(p39Var.e);
        long j2 = 0;
        ImageReceiver imageReceiver = this.b;
        if (m1 != null) {
            TLRPC.Photo photo2 = m1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize w = ad4.w(photo2.sizes, hm.L(36.0f), true, null, true);
                ep5 f = ep5.f(w, m1.photo);
                s67 s67Var2 = p39Var.e;
                BitmapDrawable bitmapDrawable = s67Var2.I1;
                if (w != null) {
                    j2 = w.size;
                }
                imageReceiver.c0(f, "36_36", bitmapDrawable, j2, null, s67Var2, 0);
                imageReceiver.q0(hm.L(4.0f));
            } else if (m1.document != null && (s67.K4(p39Var.e.k) || p39Var.e.s4())) {
                TLRPC.PhotoSize w2 = ad4.w(m1.document.thumbs, hm.L(36.0f), true, null, true);
                TLRPC.Document document = m1.document;
                if (w2 == null) {
                    ep5 b = ep5.b(document);
                    j = m1.document.size;
                    ep5Var = b;
                    str2 = "g";
                } else {
                    ep5 f2 = ep5.f(w2, document);
                    j = w2.size;
                    str2 = "36_36";
                    ep5Var = f2;
                }
                long j3 = j;
                s67 s67Var3 = p39Var.e;
                imageReceiver.c0(ep5Var, str2, s67Var3.I1, j3, null, s67Var3, 0);
                imageReceiver.q0(hm.L(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (m1 != null && (webPage = m1.webpage) != null && (photo = webPage.photo) != null) {
            TLRPC.PhotoSize w3 = ad4.w(photo.sizes, hm.L(36.0f), true, null, true);
            ep5 f3 = ep5.f(w3, m1.webpage.photo);
            BitmapDrawable bitmapDrawable2 = p39Var.e.I1;
            if (w3 != null) {
                j2 = w3.size;
            }
            imageReceiver.c0(f3, "36_36", bitmapDrawable2, j2, null, m1.webpage, 0);
            imageReceiver.q0(hm.L(4.0f));
        } else {
            TLRPC.User f4 = aec.h(i3).f();
            rc0 rc0Var = this.a;
            rc0Var.q(f4);
            imageReceiver.U(aec.h(i3).f(), rc0Var, null);
            imageReceiver.q0(hm.L(36.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int L;
        float f;
        if (nd6.a0) {
            L = getMeasuredWidth() - hm.L(51.0f);
        } else {
            L = hm.L(15.0f);
        }
        float f2 = L;
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(f2, hm.L(7.0f), hm.L(36.0f), hm.L(36.0f));
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.r) {
            Paint U0 = brb.U0("paintDivider", this.f);
            if (U0 == null) {
                U0 = brb.j0;
            }
            Paint paint = U0;
            float f3 = 64.0f;
            if (nd6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float L2 = hm.L(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!nd6.a0) {
                f3 = 0.0f;
            }
            canvas.drawRect(L2, measuredHeight, width - hm.L(f3), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(50.0f) + (this.r ? 1 : 0), 1073741824));
    }

    public void setReorder(boolean z) {
        float f;
        ViewPropertyAnimator animate = this.e.animate();
        if (z && !this.h) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animate.alpha(f).start();
    }
}
