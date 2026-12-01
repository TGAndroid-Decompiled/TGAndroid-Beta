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
public final class m59 extends FrameLayout {
    public final bc0 a;
    public final ImageReceiver b;
    public final rua c;
    public final qh2 d;
    public final ImageView e;
    public final ysb f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public m59(ysb ysbVar, Context context, boolean z) {
        super(context);
        int i;
        float f;
        int i2;
        this.a = new bc0((ysb) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = ysbVar;
        setWillNotDraw(false);
        if (z) {
            i = 42;
        } else {
            i = 16;
        }
        rua ruaVar = new rua(context);
        this.c = ruaVar;
        ruaVar.setLines(2);
        ruaVar.setEllipsize(TextUtils.TruncateAt.END);
        aub.X(ruaVar, ctb.z6, ysbVar);
        ruaVar.setTextSize(1, 14.0f);
        boolean z2 = ve6.a0;
        if (z2) {
            f = i;
        } else {
            f = 64.0f;
        }
        addView(ruaVar, uxe.d(-1, -2.0f, 7, f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231634);
            aub.s(imageView, ctb.Li, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            if (ve6.a0) {
                i2 = 3;
            } else {
                i2 = 5;
            }
            addView(imageView, uxe.e(50, 50, i2 | 112));
        } else {
            this.e = null;
        }
        qh2 qh2Var = new qh2(21, ysbVar, getContext());
        this.d = qh2Var;
        qh2Var.b(-1, ctb.d6, ctb.k7);
        qh2Var.setDrawUnchecked(false);
        qh2Var.setDrawBackgroundAsArc(3);
        addView(qh2Var, uxe.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(q59 q59Var, String str, boolean z) {
        boolean z2;
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        jq5 jq5Var;
        int[] iArr;
        int length;
        String str3 = str;
        if (q59Var != null) {
            z2 = q59Var.g;
        } else {
            z2 = false;
        }
        this.h = z2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) q59Var.b);
        spannableStringBuilder.setSpan(new cdc(gl.o()), 0, spannableStringBuilder.length(), 33);
        int i = ctb.G6;
        ysb ysbVar = this.f;
        spannableStringBuilder.setSpan(new hq4(i, ysbVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            hq4 hq4Var = new hq4(ctb.o6, ysbVar);
            if (str3.length() <= 0) {
                length = 1;
            } else {
                length = str3.length();
            }
            spannableStringBuilder.setSpan(hq4Var, 0, Math.min(length, spannableStringBuilder.length()), 33);
        }
        a87 a87Var = q59Var.e;
        rua ruaVar = this.c;
        if (a87Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = q59Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = q59Var.e.v;
            }
            CharSequence m = zw3.m(new SpannableStringBuilder(charSequence), ruaVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = q59Var.e.k;
            if (message != null) {
                a87.A5(m, message.entities, ruaVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (q59Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = gl.q.x - gl.M(80.0f);
            int i2 = t0.d;
            SpannableString spannableString = new SpannableString("+");
            t0 t0Var = new t0(q59Var.a() - 1);
            this.n[0] = (int) (t0Var.c.c + gl.M(10.0f));
            spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, ruaVar.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        ruaVar.setText(spannableStringBuilder);
        int i3 = bgc.t0;
        TLRPC.MessageMedia m1 = a87.m1(q59Var.e);
        long j2 = 0;
        ImageReceiver imageReceiver = this.b;
        if (m1 != null) {
            TLRPC.Photo photo2 = m1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x = vd4.x(photo2.sizes, gl.M(36.0f), true, null, true);
                jq5 f = jq5.f(x, m1.photo);
                a87 a87Var2 = q59Var.e;
                BitmapDrawable bitmapDrawable = a87Var2.I1;
                if (x != null) {
                    j2 = x.size;
                }
                imageReceiver.c0(f, "36_36", bitmapDrawable, j2, null, a87Var2, 0);
                imageReceiver.q0(gl.M(4.0f));
            } else if (m1.document != null && (a87.K4(q59Var.e.k) || q59Var.e.s4())) {
                TLRPC.PhotoSize x2 = vd4.x(m1.document.thumbs, gl.M(36.0f), true, null, true);
                TLRPC.Document document = m1.document;
                if (x2 == null) {
                    jq5 b = jq5.b(document);
                    j = m1.document.size;
                    jq5Var = b;
                    str2 = "g";
                } else {
                    jq5 f2 = jq5.f(x2, document);
                    j = x2.size;
                    str2 = "36_36";
                    jq5Var = f2;
                }
                long j3 = j;
                a87 a87Var3 = q59Var.e;
                imageReceiver.c0(jq5Var, str2, a87Var3.I1, j3, null, a87Var3, 0);
                imageReceiver.q0(gl.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (m1 != null && (webPage = m1.webpage) != null && (photo = webPage.photo) != null) {
            TLRPC.PhotoSize x3 = vd4.x(photo.sizes, gl.M(36.0f), true, null, true);
            jq5 f3 = jq5.f(x3, m1.webpage.photo);
            BitmapDrawable bitmapDrawable2 = q59Var.e.I1;
            if (x3 != null) {
                j2 = x3.size;
            }
            imageReceiver.c0(f3, "36_36", bitmapDrawable2, j2, null, m1.webpage, 0);
            imageReceiver.q0(gl.M(4.0f));
        } else {
            TLRPC.User f4 = bgc.h(i3).f();
            bc0 bc0Var = this.a;
            bc0Var.q(f4);
            imageReceiver.U(bgc.h(i3).f(), bc0Var, null);
            imageReceiver.q0(gl.M(36.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        float f;
        if (ve6.a0) {
            M = getMeasuredWidth() - gl.M(51.0f);
        } else {
            M = gl.M(15.0f);
        }
        float f2 = M;
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(f2, gl.M(7.0f), gl.M(36.0f), gl.M(36.0f));
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.r) {
            Paint U0 = ctb.U0("paintDivider", this.f);
            if (U0 == null) {
                U0 = ctb.j0;
            }
            Paint paint = U0;
            float f3 = 64.0f;
            if (ve6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M2 = gl.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!ve6.a0) {
                f3 = 0.0f;
            }
            canvas.drawRect(M2, measuredHeight, width - gl.M(f3), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f) + (this.r ? 1 : 0), 1073741824));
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
