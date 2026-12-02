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
public final class g69 extends FrameLayout {
    public final oc0 a;
    public final ImageReceiver b;
    public final lva c;
    public final di2 d;
    public final ImageView e;
    public final stb f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public g69(stb stbVar, Context context, boolean z) {
        super(context);
        int i;
        float f;
        int i2;
        this.a = new oc0((stb) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = stbVar;
        setWillNotDraw(false);
        if (z) {
            i = 42;
        } else {
            i = 16;
        }
        lva lvaVar = new lva(context);
        this.c = lvaVar;
        lvaVar.setLines(2);
        lvaVar.setEllipsize(TextUtils.TruncateAt.END);
        vub.X(lvaVar, xtb.z6, stbVar);
        lvaVar.setTextSize(1, 14.0f);
        boolean z2 = pf6.a0;
        if (z2) {
            f = i;
        } else {
            f = 64.0f;
        }
        addView(lvaVar, tye.d(-1, -2.0f, 7, f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231634);
            vub.s(imageView, xtb.Li, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            if (pf6.a0) {
                i2 = 3;
            } else {
                i2 = 5;
            }
            addView(imageView, tye.e(50, 50, i2 | 112));
        } else {
            this.e = null;
        }
        di2 di2Var = new di2(21, stbVar, getContext());
        this.d = di2Var;
        di2Var.b(-1, xtb.d6, xtb.k7);
        di2Var.setDrawUnchecked(false);
        di2Var.setDrawBackgroundAsArc(3);
        addView(di2Var, tye.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(k69 k69Var, String str, boolean z) {
        boolean z2;
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        dr5 dr5Var;
        int[] iArr;
        int length;
        String str3 = str;
        if (k69Var != null) {
            z2 = k69Var.g;
        } else {
            z2 = false;
        }
        this.h = z2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) k69Var.b);
        spannableStringBuilder.setSpan(new zdc(ol.o()), 0, spannableStringBuilder.length(), 33);
        int i = xtb.G6;
        stb stbVar = this.f;
        spannableStringBuilder.setSpan(new ar4(i, stbVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            ar4 ar4Var = new ar4(xtb.o6, stbVar);
            if (str3.length() <= 0) {
                length = 1;
            } else {
                length = str3.length();
            }
            spannableStringBuilder.setSpan(ar4Var, 0, Math.min(length, spannableStringBuilder.length()), 33);
        }
        t87 t87Var = k69Var.e;
        lva lvaVar = this.c;
        if (t87Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = k69Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = k69Var.e.v;
            }
            CharSequence m = sx3.m(new SpannableStringBuilder(charSequence), lvaVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = k69Var.e.k;
            if (message != null) {
                t87.B5(m, message.entities, lvaVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (k69Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = ol.q.x - ol.M(80.0f);
            int i2 = t0.d;
            SpannableString spannableString = new SpannableString("+");
            t0 t0Var = new t0(k69Var.a() - 1);
            this.n[0] = (int) (t0Var.c.c + ol.M(10.0f));
            spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, lvaVar.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        lvaVar.setText(spannableStringBuilder);
        int i3 = ygc.t0;
        TLRPC.MessageMedia m1 = t87.m1(k69Var.e);
        long j2 = 0;
        ImageReceiver imageReceiver = this.b;
        if (m1 != null) {
            TLRPC.Photo photo2 = m1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x = qe4.x(photo2.sizes, ol.M(36.0f), true, null, true);
                dr5 f = dr5.f(x, m1.photo);
                t87 t87Var2 = k69Var.e;
                BitmapDrawable bitmapDrawable = t87Var2.I1;
                if (x != null) {
                    j2 = x.size;
                }
                imageReceiver.c0(f, "36_36", bitmapDrawable, j2, null, t87Var2, 0);
                imageReceiver.q0(ol.M(4.0f));
            } else if (m1.document != null && (t87.K4(k69Var.e.k) || k69Var.e.s4())) {
                TLRPC.PhotoSize x2 = qe4.x(m1.document.thumbs, ol.M(36.0f), true, null, true);
                TLRPC.Document document = m1.document;
                if (x2 == null) {
                    dr5 b = dr5.b(document);
                    j = m1.document.size;
                    dr5Var = b;
                    str2 = "g";
                } else {
                    dr5 f2 = dr5.f(x2, document);
                    j = x2.size;
                    str2 = "36_36";
                    dr5Var = f2;
                }
                long j3 = j;
                t87 t87Var3 = k69Var.e;
                imageReceiver.c0(dr5Var, str2, t87Var3.I1, j3, null, t87Var3, 0);
                imageReceiver.q0(ol.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (m1 != null && (webPage = m1.webpage) != null && (photo = webPage.photo) != null) {
            TLRPC.PhotoSize x3 = qe4.x(photo.sizes, ol.M(36.0f), true, null, true);
            dr5 f3 = dr5.f(x3, m1.webpage.photo);
            BitmapDrawable bitmapDrawable2 = k69Var.e.I1;
            if (x3 != null) {
                j2 = x3.size;
            }
            imageReceiver.c0(f3, "36_36", bitmapDrawable2, j2, null, m1.webpage, 0);
            imageReceiver.q0(ol.M(4.0f));
        } else {
            TLRPC.User f4 = ygc.h(i3).f();
            oc0 oc0Var = this.a;
            oc0Var.q(f4);
            imageReceiver.U(ygc.h(i3).f(), oc0Var, null);
            imageReceiver.q0(ol.M(36.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        float f;
        if (pf6.a0) {
            M = getMeasuredWidth() - ol.M(51.0f);
        } else {
            M = ol.M(15.0f);
        }
        float f2 = M;
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(f2, ol.M(7.0f), ol.M(36.0f), ol.M(36.0f));
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.r) {
            Paint U0 = xtb.U0("paintDivider", this.f);
            if (U0 == null) {
                U0 = xtb.j0;
            }
            Paint paint = U0;
            float f3 = 64.0f;
            if (pf6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M2 = ol.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!pf6.a0) {
                f3 = 0.0f;
            }
            canvas.drawRect(M2, measuredHeight, width - ol.M(f3), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(50.0f) + (this.r ? 1 : 0), 1073741824));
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
