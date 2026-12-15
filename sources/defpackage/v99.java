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
public final class v99 extends FrameLayout {
    public final ad0 a;
    public final ImageReceiver b;
    public final hza c;
    public final yi2 d;
    public final ImageView e;
    public final rxb f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public v99(rxb rxbVar, Context context, boolean z) {
        super(context);
        int i;
        float f;
        int i2;
        this.a = new ad0((rxb) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = rxbVar;
        setWillNotDraw(false);
        if (z) {
            i = 42;
        } else {
            i = 16;
        }
        hza hzaVar = new hza(context);
        this.c = hzaVar;
        hzaVar.setLines(2);
        hzaVar.setEllipsize(TextUtils.TruncateAt.END);
        xyb.X(hzaVar, vxb.t6, rxbVar);
        hzaVar.setTextSize(1, 14.0f);
        boolean z2 = fi6.a0;
        if (z2) {
            f = i;
        } else {
            f = 64.0f;
        }
        addView(hzaVar, x2f.d(-1, -2.0f, 7, f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231634);
            xyb.s(imageView, vxb.Di, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            if (fi6.a0) {
                i2 = 3;
            } else {
                i2 = 5;
            }
            addView(imageView, x2f.e(50, 50, i2 | 112));
        } else {
            this.e = null;
        }
        yi2 yi2Var = new yi2(21, rxbVar, getContext());
        this.d = yi2Var;
        yi2Var.b(-1, vxb.X5, vxb.e7);
        yi2Var.setDrawUnchecked(false);
        yi2Var.setDrawBackgroundAsArc(3);
        addView(yi2Var, x2f.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(z99 z99Var, String str, boolean z) {
        boolean z2;
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        qt5 qt5Var;
        int[] iArr;
        int length;
        String str3 = str;
        if (z99Var != null) {
            z2 = z99Var.g;
        } else {
            z2 = false;
        }
        this.h = z2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) z99Var.b);
        spannableStringBuilder.setSpan(new whc(bm.o()), 0, spannableStringBuilder.length(), 33);
        int i = vxb.A6;
        rxb rxbVar = this.f;
        spannableStringBuilder.setSpan(new cs4(i, rxbVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            cs4 cs4Var = new cs4(vxb.i6, rxbVar);
            if (str3.length() <= 0) {
                length = 1;
            } else {
                length = str3.length();
            }
            spannableStringBuilder.setSpan(cs4Var, 0, Math.min(length, spannableStringBuilder.length()), 33);
        }
        xa7 xa7Var = z99Var.e;
        hza hzaVar = this.c;
        if (xa7Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = z99Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = z99Var.e.v;
            }
            CharSequence m = oy3.m(new SpannableStringBuilder(charSequence), hzaVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = z99Var.e.k;
            if (message != null) {
                xa7.E5(m, message.entities, hzaVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (z99Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = bm.q.x - bm.M(80.0f);
            int i2 = t0.d;
            SpannableString spannableString = new SpannableString("+");
            t0 t0Var = new t0(z99Var.a() - 1);
            this.n[0] = (int) (t0Var.c.c + bm.M(10.0f));
            spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, hzaVar.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        hzaVar.setText(spannableStringBuilder);
        int i3 = wkc.t0;
        TLRPC.MessageMedia n1 = xa7.n1(z99Var.e);
        long j2 = 0;
        ImageReceiver imageReceiver = this.b;
        if (n1 != null) {
            TLRPC.Photo photo2 = n1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x = uf4.x(photo2.sizes, bm.M(36.0f), true, null, true);
                qt5 f = qt5.f(x, n1.photo);
                xa7 xa7Var2 = z99Var.e;
                BitmapDrawable bitmapDrawable = xa7Var2.I1;
                if (x != null) {
                    j2 = x.size;
                }
                imageReceiver.c0(f, "36_36", bitmapDrawable, j2, null, xa7Var2, 0);
                imageReceiver.q0(bm.M(4.0f));
            } else if (n1.document != null && (xa7.N4(z99Var.e.k) || z99Var.e.u4())) {
                TLRPC.PhotoSize x2 = uf4.x(n1.document.thumbs, bm.M(36.0f), true, null, true);
                TLRPC.Document document = n1.document;
                if (x2 == null) {
                    qt5 b = qt5.b(document);
                    j = n1.document.size;
                    qt5Var = b;
                    str2 = "g";
                } else {
                    qt5 f2 = qt5.f(x2, document);
                    j = x2.size;
                    str2 = "36_36";
                    qt5Var = f2;
                }
                long j3 = j;
                xa7 xa7Var3 = z99Var.e;
                imageReceiver.c0(qt5Var, str2, xa7Var3.I1, j3, null, xa7Var3, 0);
                imageReceiver.q0(bm.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (n1 != null && (webPage = n1.webpage) != null && (photo = webPage.photo) != null) {
            TLRPC.PhotoSize x3 = uf4.x(photo.sizes, bm.M(36.0f), true, null, true);
            qt5 f3 = qt5.f(x3, n1.webpage.photo);
            BitmapDrawable bitmapDrawable2 = z99Var.e.I1;
            if (x3 != null) {
                j2 = x3.size;
            }
            imageReceiver.c0(f3, "36_36", bitmapDrawable2, j2, null, n1.webpage, 0);
            imageReceiver.q0(bm.M(4.0f));
        } else {
            TLRPC.User f4 = wkc.h(i3).f();
            ad0 ad0Var = this.a;
            ad0Var.q(f4);
            imageReceiver.U(wkc.h(i3).f(), ad0Var, null);
            imageReceiver.q0(bm.M(36.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        float f;
        if (fi6.a0) {
            M = getMeasuredWidth() - bm.M(51.0f);
        } else {
            M = bm.M(15.0f);
        }
        float f2 = M;
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(f2, bm.M(7.0f), bm.M(36.0f), bm.M(36.0f));
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.r) {
            Paint T0 = vxb.T0(this.f);
            if (T0 == null) {
                T0 = vxb.h0;
            }
            Paint paint = T0;
            float f3 = 64.0f;
            if (fi6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M2 = bm.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!fi6.a0) {
                f3 = 0.0f;
            }
            canvas.drawRect(M2, measuredHeight, width - bm.M(f3), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f) + (this.r ? 1 : 0), 1073741824));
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
