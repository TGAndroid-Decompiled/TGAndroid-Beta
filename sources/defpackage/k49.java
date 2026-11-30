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
public final class k49 extends FrameLayout {
    public final rb0 a;
    public final ImageReceiver b;
    public final nta c;
    public final yg2 d;
    public final ImageView e;
    public final trb f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public k49(trb trbVar, Context context, boolean z) {
        super(context);
        int i;
        float f;
        int i2;
        this.a = new rb0((trb) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = trbVar;
        setWillNotDraw(false);
        if (z) {
            i = 42;
        } else {
            i = 16;
        }
        nta ntaVar = new nta(context);
        this.c = ntaVar;
        ntaVar.setLines(2);
        ntaVar.setEllipsize(TextUtils.TruncateAt.END);
        vsb.X(ntaVar, xrb.z6, trbVar);
        ntaVar.setTextSize(1, 14.0f);
        boolean z2 = xd6.a0;
        if (z2) {
            f = i;
        } else {
            f = 64.0f;
        }
        addView(ntaVar, rwe.d(-1, -2.0f, 7, f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231634);
            vsb.s(imageView, xrb.Li, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            if (xd6.a0) {
                i2 = 3;
            } else {
                i2 = 5;
            }
            addView(imageView, rwe.e(50, 50, i2 | 112));
        } else {
            this.e = null;
        }
        yg2 yg2Var = new yg2(21, trbVar, getContext());
        this.d = yg2Var;
        yg2Var.b(-1, xrb.d6, xrb.k7);
        yg2Var.setDrawUnchecked(false);
        yg2Var.setDrawBackgroundAsArc(3);
        addView(yg2Var, rwe.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(o49 o49Var, String str, boolean z) {
        boolean z2;
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        mp5 mp5Var;
        int[] iArr;
        int length;
        String str3 = str;
        if (o49Var != null) {
            z2 = o49Var.g;
        } else {
            z2 = false;
        }
        this.h = z2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) o49Var.b);
        spannableStringBuilder.setSpan(new xbc(hl.o()), 0, spannableStringBuilder.length(), 33);
        int i = xrb.G6;
        trb trbVar = this.f;
        spannableStringBuilder.setSpan(new kp4(i, trbVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            kp4 kp4Var = new kp4(xrb.o6, trbVar);
            if (str3.length() <= 0) {
                length = 1;
            } else {
                length = str3.length();
            }
            spannableStringBuilder.setSpan(kp4Var, 0, Math.min(length, spannableStringBuilder.length()), 33);
        }
        a77 a77Var = o49Var.e;
        nta ntaVar = this.c;
        if (a77Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = o49Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = o49Var.e.v;
            }
            CharSequence m = bw3.m(new SpannableStringBuilder(charSequence), ntaVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = o49Var.e.k;
            if (message != null) {
                a77.A5(m, message.entities, ntaVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (o49Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = hl.q.x - hl.M(80.0f);
            int i2 = t0.d;
            SpannableString spannableString = new SpannableString("+");
            t0 t0Var = new t0(o49Var.a() - 1);
            this.n[0] = (int) (t0Var.c.c + hl.M(10.0f));
            spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, ntaVar.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        ntaVar.setText(spannableStringBuilder);
        int i3 = wec.t0;
        TLRPC.MessageMedia m1 = a77.m1(o49Var.e);
        long j2 = 0;
        ImageReceiver imageReceiver = this.b;
        if (m1 != null) {
            TLRPC.Photo photo2 = m1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x = zc4.x(photo2.sizes, hl.M(36.0f), true, null, true);
                mp5 f = mp5.f(x, m1.photo);
                a77 a77Var2 = o49Var.e;
                BitmapDrawable bitmapDrawable = a77Var2.I1;
                if (x != null) {
                    j2 = x.size;
                }
                imageReceiver.c0(f, "36_36", bitmapDrawable, j2, null, a77Var2, 0);
                imageReceiver.q0(hl.M(4.0f));
            } else if (m1.document != null && (a77.K4(o49Var.e.k) || o49Var.e.s4())) {
                TLRPC.PhotoSize x2 = zc4.x(m1.document.thumbs, hl.M(36.0f), true, null, true);
                TLRPC.Document document = m1.document;
                if (x2 == null) {
                    mp5 b = mp5.b(document);
                    j = m1.document.size;
                    mp5Var = b;
                    str2 = "g";
                } else {
                    mp5 f2 = mp5.f(x2, document);
                    j = x2.size;
                    str2 = "36_36";
                    mp5Var = f2;
                }
                long j3 = j;
                a77 a77Var3 = o49Var.e;
                imageReceiver.c0(mp5Var, str2, a77Var3.I1, j3, null, a77Var3, 0);
                imageReceiver.q0(hl.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (m1 != null && (webPage = m1.webpage) != null && (photo = webPage.photo) != null) {
            TLRPC.PhotoSize x3 = zc4.x(photo.sizes, hl.M(36.0f), true, null, true);
            mp5 f3 = mp5.f(x3, m1.webpage.photo);
            BitmapDrawable bitmapDrawable2 = o49Var.e.I1;
            if (x3 != null) {
                j2 = x3.size;
            }
            imageReceiver.c0(f3, "36_36", bitmapDrawable2, j2, null, m1.webpage, 0);
            imageReceiver.q0(hl.M(4.0f));
        } else {
            TLRPC.User f4 = wec.h(i3).f();
            rb0 rb0Var = this.a;
            rb0Var.q(f4);
            imageReceiver.U(wec.h(i3).f(), rb0Var, null);
            imageReceiver.q0(hl.M(36.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        float f;
        if (xd6.a0) {
            M = getMeasuredWidth() - hl.M(51.0f);
        } else {
            M = hl.M(15.0f);
        }
        float f2 = M;
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(f2, hl.M(7.0f), hl.M(36.0f), hl.M(36.0f));
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.r) {
            Paint U0 = xrb.U0("paintDivider", this.f);
            if (U0 == null) {
                U0 = xrb.j0;
            }
            Paint paint = U0;
            float f3 = 64.0f;
            if (xd6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M2 = hl.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!xd6.a0) {
                f3 = 0.0f;
            }
            canvas.drawRect(M2, measuredHeight, width - hl.M(f3), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(50.0f) + (this.r ? 1 : 0), 1073741824));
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
