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
public final class qi9 extends FrameLayout {
    public final le0 a;
    public final ImageReceiver b;
    public final e9b c;
    public final fl2 d;
    public final ImageView e;
    public final h8c f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public qi9(h8c h8cVar, Context context, boolean z) {
        super(context);
        int i;
        float f;
        int i2;
        this.a = new le0((h8c) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = h8cVar;
        setWillNotDraw(false);
        if (z) {
            i = 42;
        } else {
            i = 16;
        }
        e9b e9bVar = new e9b(context);
        this.c = e9bVar;
        e9bVar.setLines(2);
        e9bVar.setEllipsize(TextUtils.TruncateAt.END);
        n9c.X(e9bVar, l8c.t6, h8cVar);
        e9bVar.setTextSize(1, 14.0f);
        boolean z2 = xo6.a0;
        if (z2) {
            f = i;
        } else {
            f = 64.0f;
        }
        addView(e9bVar, mgf.d(-1, -2.0f, 7, f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231637);
            n9c.s(imageView, l8c.Di, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            if (xo6.a0) {
                i2 = 3;
            } else {
                i2 = 5;
            }
            addView(imageView, mgf.e(50, 50, i2 | 112));
        } else {
            this.e = null;
        }
        fl2 fl2Var = new fl2(21, h8cVar, getContext());
        this.d = fl2Var;
        fl2Var.b(-1, l8c.X5, l8c.e7);
        fl2Var.setDrawUnchecked(false);
        fl2Var.setDrawBackgroundAsArc(3);
        addView(fl2Var, mgf.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(ui9 ui9Var, String str, boolean z) {
        boolean z2;
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        xz5 xz5Var;
        int[] iArr;
        int length;
        String str3 = str;
        if (ui9Var != null) {
            z2 = ui9Var.g;
        } else {
            z2 = false;
        }
        this.h = z2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) ui9Var.b);
        spannableStringBuilder.setSpan(new etc(cn.o()), 0, spannableStringBuilder.length(), 33);
        int i = l8c.A6;
        h8c h8cVar = this.f;
        spannableStringBuilder.setSpan(new fx4(i, h8cVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            fx4 fx4Var = new fx4(l8c.i6, h8cVar);
            if (str3.length() <= 0) {
                length = 1;
            } else {
                length = str3.length();
            }
            spannableStringBuilder.setSpan(fx4Var, 0, Math.min(length, spannableStringBuilder.length()), 33);
        }
        fi7 fi7Var = ui9Var.e;
        e9b e9bVar = this.c;
        if (fi7Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = ui9Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = ui9Var.e.v;
            }
            CharSequence m = u24.m(new SpannableStringBuilder(charSequence), e9bVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = ui9Var.e.k;
            if (message != null) {
                fi7.O5(m, message.entities, e9bVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (ui9Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = cn.q.x - cn.M(80.0f);
            int i2 = s0.d;
            SpannableString spannableString = new SpannableString("+");
            s0 s0Var = new s0(ui9Var.a() - 1);
            this.n[0] = (int) (s0Var.c.c + cn.M(10.0f));
            spannableString.setSpan(s0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, e9bVar.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        e9bVar.setText(spannableStringBuilder);
        int i3 = hwc.w0;
        TLRPC.MessageMedia q1 = fi7.q1(ui9Var.e);
        long j2 = 0;
        ImageReceiver imageReceiver = this.b;
        if (q1 != null) {
            TLRPC.Photo photo2 = q1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize y = ok4.y(photo2.sizes, cn.M(36.0f), true, null, true);
                xz5 f = xz5.f(y, q1.photo);
                fi7 fi7Var2 = ui9Var.e;
                BitmapDrawable bitmapDrawable = fi7Var2.I1;
                if (y != null) {
                    j2 = y.size;
                }
                imageReceiver.b0(f, "36_36", bitmapDrawable, j2, null, fi7Var2, 0);
                imageReceiver.p0(cn.M(4.0f));
            } else if (q1.document != null && (fi7.X4(ui9Var.e.k) || ui9Var.e.E4())) {
                TLRPC.PhotoSize y2 = ok4.y(q1.document.thumbs, cn.M(36.0f), true, null, true);
                TLRPC.Document document = q1.document;
                if (y2 == null) {
                    xz5 b = xz5.b(document);
                    j = q1.document.size;
                    xz5Var = b;
                    str2 = "g";
                } else {
                    xz5 f2 = xz5.f(y2, document);
                    j = y2.size;
                    str2 = "36_36";
                    xz5Var = f2;
                }
                long j3 = j;
                fi7 fi7Var3 = ui9Var.e;
                imageReceiver.b0(xz5Var, str2, fi7Var3.I1, j3, null, fi7Var3, 0);
                imageReceiver.p0(cn.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (q1 != null && (webPage = q1.webpage) != null && (photo = webPage.photo) != null) {
            TLRPC.PhotoSize y3 = ok4.y(photo.sizes, cn.M(36.0f), true, null, true);
            xz5 f3 = xz5.f(y3, q1.webpage.photo);
            BitmapDrawable bitmapDrawable2 = ui9Var.e.I1;
            if (y3 != null) {
                j2 = y3.size;
            }
            imageReceiver.b0(f3, "36_36", bitmapDrawable2, j2, null, q1.webpage, 0);
            imageReceiver.p0(cn.M(4.0f));
        } else {
            TLRPC.User f4 = hwc.h(i3).f();
            le0 le0Var = this.a;
            le0Var.q(f4);
            imageReceiver.T(hwc.h(i3).f(), le0Var, null);
            imageReceiver.p0(cn.M(36.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        float f;
        if (xo6.a0) {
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
            Paint V0 = l8c.V0(this.f);
            if (V0 == null) {
                V0 = l8c.h0;
            }
            Paint paint = V0;
            float f3 = 64.0f;
            if (xo6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M2 = cn.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!xo6.a0) {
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
