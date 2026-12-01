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
public final class j59 extends FrameLayout {
    public final bc0 a;
    public final ImageReceiver b;
    public final oua c;
    public final qh2 d;
    public final ImageView e;
    public final vsb f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public j59(vsb vsbVar, Context context, boolean z) {
        super(context);
        int i;
        float f;
        int i2;
        this.a = new bc0((vsb) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = vsbVar;
        setWillNotDraw(false);
        if (z) {
            i = 42;
        } else {
            i = 16;
        }
        oua ouaVar = new oua(context);
        this.c = ouaVar;
        ouaVar.setLines(2);
        ouaVar.setEllipsize(TextUtils.TruncateAt.END);
        xtb.X(ouaVar, zsb.z6, vsbVar);
        ouaVar.setTextSize(1, 14.0f);
        boolean z2 = ue6.a0;
        if (z2) {
            f = i;
        } else {
            f = 64.0f;
        }
        addView(ouaVar, rxe.d(-1, -2.0f, 7, f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231634);
            xtb.s(imageView, zsb.Li, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            if (ue6.a0) {
                i2 = 3;
            } else {
                i2 = 5;
            }
            addView(imageView, rxe.e(50, 50, i2 | 112));
        } else {
            this.e = null;
        }
        qh2 qh2Var = new qh2(21, vsbVar, getContext());
        this.d = qh2Var;
        qh2Var.b(-1, zsb.d6, zsb.k7);
        qh2Var.setDrawUnchecked(false);
        qh2Var.setDrawBackgroundAsArc(3);
        addView(qh2Var, rxe.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(n59 n59Var, String str, boolean z) {
        boolean z2;
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        iq5 iq5Var;
        int[] iArr;
        int length;
        String str3 = str;
        if (n59Var != null) {
            z2 = n59Var.g;
        } else {
            z2 = false;
        }
        this.h = z2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) n59Var.b);
        spannableStringBuilder.setSpan(new zcc(gl.o()), 0, spannableStringBuilder.length(), 33);
        int i = zsb.G6;
        vsb vsbVar = this.f;
        spannableStringBuilder.setSpan(new gq4(i, vsbVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            gq4 gq4Var = new gq4(zsb.o6, vsbVar);
            if (str3.length() <= 0) {
                length = 1;
            } else {
                length = str3.length();
            }
            spannableStringBuilder.setSpan(gq4Var, 0, Math.min(length, spannableStringBuilder.length()), 33);
        }
        z77 z77Var = n59Var.e;
        oua ouaVar = this.c;
        if (z77Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = n59Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = n59Var.e.v;
            }
            CharSequence m = yw3.m(new SpannableStringBuilder(charSequence), ouaVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = n59Var.e.k;
            if (message != null) {
                z77.A5(m, message.entities, ouaVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (n59Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = gl.q.x - gl.M(80.0f);
            int i2 = t0.d;
            SpannableString spannableString = new SpannableString("+");
            t0 t0Var = new t0(n59Var.a() - 1);
            this.n[0] = (int) (t0Var.c.c + gl.M(10.0f));
            spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, ouaVar.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        ouaVar.setText(spannableStringBuilder);
        int i3 = yfc.t0;
        TLRPC.MessageMedia m1 = z77.m1(n59Var.e);
        long j2 = 0;
        ImageReceiver imageReceiver = this.b;
        if (m1 != null) {
            TLRPC.Photo photo2 = m1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x = ud4.x(photo2.sizes, gl.M(36.0f), true, null, true);
                iq5 f = iq5.f(x, m1.photo);
                z77 z77Var2 = n59Var.e;
                BitmapDrawable bitmapDrawable = z77Var2.I1;
                if (x != null) {
                    j2 = x.size;
                }
                imageReceiver.c0(f, "36_36", bitmapDrawable, j2, null, z77Var2, 0);
                imageReceiver.q0(gl.M(4.0f));
            } else if (m1.document != null && (z77.K4(n59Var.e.k) || n59Var.e.s4())) {
                TLRPC.PhotoSize x2 = ud4.x(m1.document.thumbs, gl.M(36.0f), true, null, true);
                TLRPC.Document document = m1.document;
                if (x2 == null) {
                    iq5 b = iq5.b(document);
                    j = m1.document.size;
                    iq5Var = b;
                    str2 = "g";
                } else {
                    iq5 f2 = iq5.f(x2, document);
                    j = x2.size;
                    str2 = "36_36";
                    iq5Var = f2;
                }
                long j3 = j;
                z77 z77Var3 = n59Var.e;
                imageReceiver.c0(iq5Var, str2, z77Var3.I1, j3, null, z77Var3, 0);
                imageReceiver.q0(gl.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (m1 != null && (webPage = m1.webpage) != null && (photo = webPage.photo) != null) {
            TLRPC.PhotoSize x3 = ud4.x(photo.sizes, gl.M(36.0f), true, null, true);
            iq5 f3 = iq5.f(x3, m1.webpage.photo);
            BitmapDrawable bitmapDrawable2 = n59Var.e.I1;
            if (x3 != null) {
                j2 = x3.size;
            }
            imageReceiver.c0(f3, "36_36", bitmapDrawable2, j2, null, m1.webpage, 0);
            imageReceiver.q0(gl.M(4.0f));
        } else {
            TLRPC.User f4 = yfc.h(i3).f();
            bc0 bc0Var = this.a;
            bc0Var.q(f4);
            imageReceiver.U(yfc.h(i3).f(), bc0Var, null);
            imageReceiver.q0(gl.M(36.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        float f;
        if (ue6.a0) {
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
            Paint U0 = zsb.U0("paintDivider", this.f);
            if (U0 == null) {
                U0 = zsb.j0;
            }
            Paint paint = U0;
            float f3 = 64.0f;
            if (ue6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M2 = gl.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!ue6.a0) {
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
