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
public final class eb9 extends FrameLayout {
    public final sd0 a;
    public final ImageReceiver b;
    public final qza c;
    public final ki2 d;
    public final ImageView e;
    public final ule f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public eb9(ule uleVar, Context context, boolean z) {
        super(context);
        int i;
        float f;
        int i2;
        this.a = new sd0((ule) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = uleVar;
        setWillNotDraw(false);
        if (z) {
            i = 42;
        } else {
            i = 16;
        }
        qza qzaVar = new qza(context);
        this.c = qzaVar;
        qzaVar.setLines(2);
        qzaVar.setEllipsize(TextUtils.TruncateAt.END);
        ane.X(qzaVar, yle.t6, uleVar);
        qzaVar.setTextSize(1, 14.0f);
        boolean z2 = fj6.a0;
        if (z2) {
            f = i;
        } else {
            f = 64.0f;
        }
        addView(qzaVar, euh.d(-1, -2.0f, 7, f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231637);
            ane.s(imageView, yle.Di, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            if (fj6.a0) {
                i2 = 3;
            } else {
                i2 = 5;
            }
            addView(imageView, euh.e(50, 50, i2 | 112));
        } else {
            this.e = null;
        }
        ki2 ki2Var = new ki2(21, uleVar, getContext());
        this.d = ki2Var;
        ki2Var.b(-1, yle.X5, yle.e7);
        ki2Var.setDrawUnchecked(false);
        ki2Var.setDrawBackgroundAsArc(3);
        addView(ki2Var, euh.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(ib9 ib9Var, String str, boolean z) {
        boolean z2;
        d5d d5dVar;
        TLRPC.Photo photo;
        long j;
        String str2;
        au5 au5Var;
        int[] iArr;
        int length;
        String str3 = str;
        if (ib9Var != null) {
            z2 = ib9Var.g;
        } else {
            z2 = false;
        }
        this.h = z2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) ib9Var.b);
        spannableStringBuilder.setSpan(new s6f(nm.o()), 0, spannableStringBuilder.length(), 33);
        int i = yle.A6;
        ule uleVar = this.f;
        spannableStringBuilder.setSpan(new bt4(i, uleVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            bt4 bt4Var = new bt4(yle.i6, uleVar);
            if (str3.length() <= 0) {
                length = 1;
            } else {
                length = str3.length();
            }
            spannableStringBuilder.setSpan(bt4Var, 0, Math.min(length, spannableStringBuilder.length()), 33);
        }
        dc7 dc7Var = ib9Var.e;
        qza qzaVar = this.c;
        if (dc7Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = ib9Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = ib9Var.e.v;
            }
            CharSequence m = oz3.m(new SpannableStringBuilder(charSequence), qzaVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = ib9Var.e.k;
            if (message != null) {
                dc7.Q5(m, message.entities, qzaVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (ib9Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = nm.q.x - nm.M(80.0f);
            int i2 = s0.d;
            SpannableString spannableString = new SpannableString("+");
            s0 s0Var = new s0(ib9Var.a() - 1);
            this.n[0] = (int) (s0Var.c.c + nm.M(10.0f));
            spannableString.setSpan(s0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, qzaVar.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        qzaVar.setText(spannableStringBuilder);
        int i3 = t9f.w0;
        TLRPC.MessageMedia r1 = dc7.r1(ib9Var.e);
        long j2 = 0;
        ImageReceiver imageReceiver = this.b;
        if (r1 != null) {
            TLRPC.Photo photo2 = r1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize y = pg4.y(photo2.sizes, nm.M(36.0f), true, null, true);
                au5 f = au5.f(y, r1.photo);
                dc7 dc7Var2 = ib9Var.e;
                BitmapDrawable bitmapDrawable = dc7Var2.I1;
                if (y != null) {
                    j2 = y.size;
                }
                imageReceiver.a0(f, "36_36", bitmapDrawable, j2, null, dc7Var2, 0);
                imageReceiver.o0(nm.M(4.0f));
            } else if (r1.document != null && (dc7.Z4(ib9Var.e.k) || ib9Var.e.G4())) {
                TLRPC.PhotoSize y2 = pg4.y(r1.document.thumbs, nm.M(36.0f), true, null, true);
                TLRPC.Document document = r1.document;
                if (y2 == null) {
                    au5 b = au5.b(document);
                    j = r1.document.size;
                    au5Var = b;
                    str2 = "g";
                } else {
                    au5 f2 = au5.f(y2, document);
                    j = y2.size;
                    str2 = "36_36";
                    au5Var = f2;
                }
                long j3 = j;
                dc7 dc7Var3 = ib9Var.e;
                imageReceiver.a0(au5Var, str2, dc7Var3.I1, j3, null, dc7Var3, 0);
                imageReceiver.o0(nm.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (r1 != null && (d5dVar = r1.webpage) != null && (photo = d5dVar.photo) != null) {
            TLRPC.PhotoSize y3 = pg4.y(photo.sizes, nm.M(36.0f), true, null, true);
            au5 f3 = au5.f(y3, r1.webpage.photo);
            BitmapDrawable bitmapDrawable2 = ib9Var.e.I1;
            if (y3 != null) {
                j2 = y3.size;
            }
            imageReceiver.a0(f3, "36_36", bitmapDrawable2, j2, null, r1.webpage, 0);
            imageReceiver.o0(nm.M(4.0f));
        } else {
            k2d f4 = t9f.h(i3).f();
            sd0 sd0Var = this.a;
            sd0Var.p(f4);
            imageReceiver.S(t9f.h(i3).f(), sd0Var, null);
            imageReceiver.o0(nm.M(36.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        float f;
        if (fj6.a0) {
            M = getMeasuredWidth() - nm.M(51.0f);
        } else {
            M = nm.M(15.0f);
        }
        float f2 = M;
        ImageReceiver imageReceiver = this.b;
        imageReceiver.g0(f2, nm.M(7.0f), nm.M(36.0f), nm.M(36.0f));
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        if (this.r) {
            Paint V0 = yle.V0(this.f);
            if (V0 == null) {
                V0 = yle.h0;
            }
            Paint paint = V0;
            float f3 = 64.0f;
            if (fj6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M2 = nm.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!fj6.a0) {
                f3 = 0.0f;
            }
            canvas.drawRect(M2, measuredHeight, width - nm.M(f3), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f) + (this.r ? 1 : 0), 1073741824));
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
