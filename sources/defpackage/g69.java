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
    public final pc0 a;
    public final ImageReceiver b;
    public final lva c;
    public final ei2 d;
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
        this.a = new pc0((stb) null);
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
        uub.X(lvaVar, wtb.z6, stbVar);
        lvaVar.setTextSize(1, 14.0f);
        boolean z2 = qf6.a0;
        if (z2) {
            f = i;
        } else {
            f = 64.0f;
        }
        addView(lvaVar, sye.d(-1, -2.0f, 7, f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231634);
            uub.s(imageView, wtb.Li, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            if (qf6.a0) {
                i2 = 3;
            } else {
                i2 = 5;
            }
            addView(imageView, sye.e(50, 50, i2 | 112));
        } else {
            this.e = null;
        }
        ei2 ei2Var = new ei2(21, stbVar, getContext());
        this.d = ei2Var;
        ei2Var.b(-1, wtb.d6, wtb.k7);
        ei2Var.setDrawUnchecked(false);
        ei2Var.setDrawBackgroundAsArc(3);
        addView(ei2Var, sye.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(k69 k69Var, String str, boolean z) {
        boolean z2;
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        er5 er5Var;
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
        spannableStringBuilder.setSpan(new zdc(pl.o()), 0, spannableStringBuilder.length(), 33);
        int i = wtb.G6;
        stb stbVar = this.f;
        spannableStringBuilder.setSpan(new br4(i, stbVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            br4 br4Var = new br4(wtb.o6, stbVar);
            if (str3.length() <= 0) {
                length = 1;
            } else {
                length = str3.length();
            }
            spannableStringBuilder.setSpan(br4Var, 0, Math.min(length, spannableStringBuilder.length()), 33);
        }
        u87 u87Var = k69Var.e;
        lva lvaVar = this.c;
        if (u87Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = k69Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = k69Var.e.v;
            }
            CharSequence m = tx3.m(new SpannableStringBuilder(charSequence), lvaVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = k69Var.e.k;
            if (message != null) {
                u87.C5(m, message.entities, lvaVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (k69Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = pl.q.x - pl.M(80.0f);
            int i2 = t0.d;
            SpannableString spannableString = new SpannableString("+");
            t0 t0Var = new t0(k69Var.a() - 1);
            this.n[0] = (int) (t0Var.c.c + pl.M(10.0f));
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
        TLRPC.MessageMedia n1 = u87.n1(k69Var.e);
        long j2 = 0;
        ImageReceiver imageReceiver = this.b;
        if (n1 != null) {
            TLRPC.Photo photo2 = n1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x = qe4.x(photo2.sizes, pl.M(36.0f), true, null, true);
                er5 f = er5.f(x, n1.photo);
                u87 u87Var2 = k69Var.e;
                BitmapDrawable bitmapDrawable = u87Var2.I1;
                if (x != null) {
                    j2 = x.size;
                }
                imageReceiver.c0(f, "36_36", bitmapDrawable, j2, null, u87Var2, 0);
                imageReceiver.q0(pl.M(4.0f));
            } else if (n1.document != null && (u87.L4(k69Var.e.k) || k69Var.e.t4())) {
                TLRPC.PhotoSize x2 = qe4.x(n1.document.thumbs, pl.M(36.0f), true, null, true);
                TLRPC.Document document = n1.document;
                if (x2 == null) {
                    er5 b = er5.b(document);
                    j = n1.document.size;
                    er5Var = b;
                    str2 = "g";
                } else {
                    er5 f2 = er5.f(x2, document);
                    j = x2.size;
                    str2 = "36_36";
                    er5Var = f2;
                }
                long j3 = j;
                u87 u87Var3 = k69Var.e;
                imageReceiver.c0(er5Var, str2, u87Var3.I1, j3, null, u87Var3, 0);
                imageReceiver.q0(pl.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (n1 != null && (webPage = n1.webpage) != null && (photo = webPage.photo) != null) {
            TLRPC.PhotoSize x3 = qe4.x(photo.sizes, pl.M(36.0f), true, null, true);
            er5 f3 = er5.f(x3, n1.webpage.photo);
            BitmapDrawable bitmapDrawable2 = k69Var.e.I1;
            if (x3 != null) {
                j2 = x3.size;
            }
            imageReceiver.c0(f3, "36_36", bitmapDrawable2, j2, null, n1.webpage, 0);
            imageReceiver.q0(pl.M(4.0f));
        } else {
            TLRPC.User f4 = ygc.h(i3).f();
            pc0 pc0Var = this.a;
            pc0Var.q(f4);
            imageReceiver.U(ygc.h(i3).f(), pc0Var, null);
            imageReceiver.q0(pl.M(36.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        float f;
        if (qf6.a0) {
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
            Paint U0 = wtb.U0("paintDivider", this.f);
            if (U0 == null) {
                U0 = wtb.j0;
            }
            Paint paint = U0;
            float f3 = 64.0f;
            if (qf6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M2 = pl.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!qf6.a0) {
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
