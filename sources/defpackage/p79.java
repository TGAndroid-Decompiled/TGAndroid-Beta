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
public final class p79 extends FrameLayout {
    public final pc0 a;
    public final ImageReceiver b;
    public final ywa c;
    public final di2 d;
    public final ImageView e;
    public final hvb f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public p79(hvb hvbVar, Context context, boolean z) {
        super(context);
        int i;
        float f;
        int i2;
        this.a = new pc0((hvb) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = hvbVar;
        setWillNotDraw(false);
        if (z) {
            i = 42;
        } else {
            i = 16;
        }
        ywa ywaVar = new ywa(context);
        this.c = ywaVar;
        ywaVar.setLines(2);
        ywaVar.setEllipsize(TextUtils.TruncateAt.END);
        jwb.X(ywaVar, lvb.z6, hvbVar);
        ywaVar.setTextSize(1, 14.0f);
        boolean z2 = ag6.a0;
        if (z2) {
            f = i;
        } else {
            f = 64.0f;
        }
        addView(ywaVar, j0f.d(-1, -2.0f, 7, f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231634);
            jwb.s(imageView, lvb.Li, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            if (ag6.a0) {
                i2 = 3;
            } else {
                i2 = 5;
            }
            addView(imageView, j0f.e(50, 50, i2 | 112));
        } else {
            this.e = null;
        }
        di2 di2Var = new di2(21, hvbVar, getContext());
        this.d = di2Var;
        di2Var.b(-1, lvb.d6, lvb.k7);
        di2Var.setDrawUnchecked(false);
        di2Var.setDrawBackgroundAsArc(3);
        addView(di2Var, j0f.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(t79 t79Var, String str, boolean z) {
        boolean z2;
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        lr5 lr5Var;
        int[] iArr;
        int length;
        String str3 = str;
        if (t79Var != null) {
            z2 = t79Var.g;
        } else {
            z2 = false;
        }
        this.h = z2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) t79Var.b);
        spannableStringBuilder.setSpan(new ofc(pl.o()), 0, spannableStringBuilder.length(), 33);
        int i = lvb.G6;
        hvb hvbVar = this.f;
        spannableStringBuilder.setSpan(new jr4(i, hvbVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            jr4 jr4Var = new jr4(lvb.o6, hvbVar);
            if (str3.length() <= 0) {
                length = 1;
            } else {
                length = str3.length();
            }
            spannableStringBuilder.setSpan(jr4Var, 0, Math.min(length, spannableStringBuilder.length()), 33);
        }
        e97 e97Var = t79Var.e;
        ywa ywaVar = this.c;
        if (e97Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = t79Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = t79Var.e.v;
            }
            CharSequence m = ux3.m(new SpannableStringBuilder(charSequence), ywaVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = t79Var.e.k;
            if (message != null) {
                e97.C5(m, message.entities, ywaVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (t79Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = pl.q.x - pl.M(80.0f);
            int i2 = t0.d;
            SpannableString spannableString = new SpannableString("+");
            t0 t0Var = new t0(t79Var.a() - 1);
            this.n[0] = (int) (t0Var.c.c + pl.M(10.0f));
            spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, ywaVar.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        ywaVar.setText(spannableStringBuilder);
        int i3 = nic.t0;
        TLRPC.MessageMedia n1 = e97.n1(t79Var.e);
        long j2 = 0;
        ImageReceiver imageReceiver = this.b;
        if (n1 != null) {
            TLRPC.Photo photo2 = n1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x = ze4.x(photo2.sizes, pl.M(36.0f), true, null, true);
                lr5 f = lr5.f(x, n1.photo);
                e97 e97Var2 = t79Var.e;
                BitmapDrawable bitmapDrawable = e97Var2.I1;
                if (x != null) {
                    j2 = x.size;
                }
                imageReceiver.c0(f, "36_36", bitmapDrawable, j2, null, e97Var2, 0);
                imageReceiver.q0(pl.M(4.0f));
            } else if (n1.document != null && (e97.L4(t79Var.e.k) || t79Var.e.t4())) {
                TLRPC.PhotoSize x2 = ze4.x(n1.document.thumbs, pl.M(36.0f), true, null, true);
                TLRPC.Document document = n1.document;
                if (x2 == null) {
                    lr5 b = lr5.b(document);
                    j = n1.document.size;
                    lr5Var = b;
                    str2 = "g";
                } else {
                    lr5 f2 = lr5.f(x2, document);
                    j = x2.size;
                    str2 = "36_36";
                    lr5Var = f2;
                }
                long j3 = j;
                e97 e97Var3 = t79Var.e;
                imageReceiver.c0(lr5Var, str2, e97Var3.I1, j3, null, e97Var3, 0);
                imageReceiver.q0(pl.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (n1 != null && (webPage = n1.webpage) != null && (photo = webPage.photo) != null) {
            TLRPC.PhotoSize x3 = ze4.x(photo.sizes, pl.M(36.0f), true, null, true);
            lr5 f3 = lr5.f(x3, n1.webpage.photo);
            BitmapDrawable bitmapDrawable2 = t79Var.e.I1;
            if (x3 != null) {
                j2 = x3.size;
            }
            imageReceiver.c0(f3, "36_36", bitmapDrawable2, j2, null, n1.webpage, 0);
            imageReceiver.q0(pl.M(4.0f));
        } else {
            TLRPC.User f4 = nic.h(i3).f();
            pc0 pc0Var = this.a;
            pc0Var.q(f4);
            imageReceiver.U(nic.h(i3).f(), pc0Var, null);
            imageReceiver.q0(pl.M(36.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        float f;
        if (ag6.a0) {
            M = getMeasuredWidth() - pl.M(51.0f);
        } else {
            M = pl.M(15.0f);
        }
        float f2 = M;
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(f2, pl.M(7.0f), pl.M(36.0f), pl.M(36.0f));
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.r) {
            Paint U0 = lvb.U0("paintDivider", this.f);
            if (U0 == null) {
                U0 = lvb.j0;
            }
            Paint paint = U0;
            float f3 = 64.0f;
            if (ag6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M2 = pl.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!ag6.a0) {
                f3 = 0.0f;
            }
            canvas.drawRect(M2, measuredHeight, width - pl.M(f3), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(50.0f) + (this.r ? 1 : 0), 1073741824));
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
