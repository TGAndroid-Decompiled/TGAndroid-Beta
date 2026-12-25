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
public final class qh9 extends FrameLayout {
    public final le0 a;
    public final ImageReceiver b;
    public final f8b c;
    public final dl2 d;
    public final ImageView e;
    public final z6c f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public qh9(z6c z6cVar, Context context, boolean z) {
        super(context);
        int i;
        float f;
        int i2;
        this.a = new le0((z6c) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = z6cVar;
        setWillNotDraw(false);
        if (z) {
            i = 42;
        } else {
            i = 16;
        }
        f8b f8bVar = new f8b(context);
        this.c = f8bVar;
        f8bVar.setLines(2);
        f8bVar.setEllipsize(TextUtils.TruncateAt.END);
        f8c.X(f8bVar, d7c.t6, z6cVar);
        f8bVar.setTextSize(1, 14.0f);
        boolean z2 = uo6.a0;
        if (z2) {
            f = i;
        } else {
            f = 64.0f;
        }
        addView(f8bVar, eff.d(-1, -2.0f, 7, f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231637);
            f8c.s(imageView, d7c.Di, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            if (uo6.a0) {
                i2 = 3;
            } else {
                i2 = 5;
            }
            addView(imageView, eff.e(50, 50, i2 | 112));
        } else {
            this.e = null;
        }
        dl2 dl2Var = new dl2(21, z6cVar, getContext());
        this.d = dl2Var;
        dl2Var.b(-1, d7c.X5, d7c.e7);
        dl2Var.setDrawUnchecked(false);
        dl2Var.setDrawBackgroundAsArc(3);
        addView(dl2Var, eff.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(uh9 uh9Var, String str, boolean z) {
        boolean z2;
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        tz5 tz5Var;
        int[] iArr;
        int length;
        String str3 = str;
        if (uh9Var != null) {
            z2 = uh9Var.g;
        } else {
            z2 = false;
        }
        this.h = z2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) uh9Var.b);
        spannableStringBuilder.setSpan(new vrc(cn.o()), 0, spannableStringBuilder.length(), 33);
        int i = d7c.A6;
        z6c z6cVar = this.f;
        spannableStringBuilder.setSpan(new dx4(i, z6cVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            dx4 dx4Var = new dx4(d7c.i6, z6cVar);
            if (str3.length() <= 0) {
                length = 1;
            } else {
                length = str3.length();
            }
            spannableStringBuilder.setSpan(dx4Var, 0, Math.min(length, spannableStringBuilder.length()), 33);
        }
        qh7 qh7Var = uh9Var.e;
        f8b f8bVar = this.c;
        if (qh7Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = uh9Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = uh9Var.e.v;
            }
            CharSequence m = s24.m(new SpannableStringBuilder(charSequence), f8bVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = uh9Var.e.k;
            if (message != null) {
                qh7.O5(m, message.entities, f8bVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (uh9Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = cn.q.x - cn.M(80.0f);
            int i2 = s0.d;
            SpannableString spannableString = new SpannableString("+");
            s0 s0Var = new s0(uh9Var.a() - 1);
            this.n[0] = (int) (s0Var.c.c + cn.M(10.0f));
            spannableString.setSpan(s0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, f8bVar.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        f8bVar.setText(spannableStringBuilder);
        int i3 = yuc.w0;
        TLRPC.MessageMedia q1 = qh7.q1(uh9Var.e);
        long j2 = 0;
        ImageReceiver imageReceiver = this.b;
        if (q1 != null) {
            TLRPC.Photo photo2 = q1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize y = mk4.y(photo2.sizes, cn.M(36.0f), true, null, true);
                tz5 f = tz5.f(y, q1.photo);
                qh7 qh7Var2 = uh9Var.e;
                BitmapDrawable bitmapDrawable = qh7Var2.I1;
                if (y != null) {
                    j2 = y.size;
                }
                imageReceiver.b0(f, "36_36", bitmapDrawable, j2, null, qh7Var2, 0);
                imageReceiver.p0(cn.M(4.0f));
            } else if (q1.document != null && (qh7.X4(uh9Var.e.k) || uh9Var.e.E4())) {
                TLRPC.PhotoSize y2 = mk4.y(q1.document.thumbs, cn.M(36.0f), true, null, true);
                TLRPC.Document document = q1.document;
                if (y2 == null) {
                    tz5 b = tz5.b(document);
                    j = q1.document.size;
                    tz5Var = b;
                    str2 = "g";
                } else {
                    tz5 f2 = tz5.f(y2, document);
                    j = y2.size;
                    str2 = "36_36";
                    tz5Var = f2;
                }
                long j3 = j;
                qh7 qh7Var3 = uh9Var.e;
                imageReceiver.b0(tz5Var, str2, qh7Var3.I1, j3, null, qh7Var3, 0);
                imageReceiver.p0(cn.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (q1 != null && (webPage = q1.webpage) != null && (photo = webPage.photo) != null) {
            TLRPC.PhotoSize y3 = mk4.y(photo.sizes, cn.M(36.0f), true, null, true);
            tz5 f3 = tz5.f(y3, q1.webpage.photo);
            BitmapDrawable bitmapDrawable2 = uh9Var.e.I1;
            if (y3 != null) {
                j2 = y3.size;
            }
            imageReceiver.b0(f3, "36_36", bitmapDrawable2, j2, null, q1.webpage, 0);
            imageReceiver.p0(cn.M(4.0f));
        } else {
            TLRPC.User f4 = yuc.h(i3).f();
            le0 le0Var = this.a;
            le0Var.q(f4);
            imageReceiver.T(yuc.h(i3).f(), le0Var, null);
            imageReceiver.p0(cn.M(36.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        float f;
        if (uo6.a0) {
            M = getMeasuredWidth() - cn.M(51.0f);
        } else {
            M = cn.M(15.0f);
        }
        float f2 = M;
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(f2, cn.M(7.0f), cn.M(36.0f), cn.M(36.0f));
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        if (this.r) {
            Paint V0 = d7c.V0(this.f);
            if (V0 == null) {
                V0 = d7c.h0;
            }
            Paint paint = V0;
            float f3 = 64.0f;
            if (uo6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M2 = cn.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!uo6.a0) {
                f3 = 0.0f;
            }
            canvas.drawRect(M2, measuredHeight, width - cn.M(f3), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f) + (this.r ? 1 : 0), 1073741824));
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
