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
public final class u89 extends FrameLayout {
    public final zc0 a;
    public final ImageReceiver b;
    public final xxa c;
    public final mi2 d;
    public final ImageView e;
    public final ewb f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public u89(ewb ewbVar, Context context, boolean z) {
        super(context);
        int i;
        float f;
        int i2;
        this.a = new zc0((ewb) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = ewbVar;
        setWillNotDraw(false);
        if (z) {
            i = 42;
        } else {
            i = 16;
        }
        xxa xxaVar = new xxa(context);
        this.c = xxaVar;
        xxaVar.setLines(2);
        xxaVar.setEllipsize(TextUtils.TruncateAt.END);
        hxb.X(xxaVar, jwb.z6, ewbVar);
        xxaVar.setTextSize(1, 14.0f);
        boolean z2 = jh6.a0;
        if (z2) {
            f = i;
        } else {
            f = 64.0f;
        }
        addView(xxaVar, b1f.d(-1, -2.0f, 7, f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231634);
            hxb.s(imageView, jwb.Ji, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            if (jh6.a0) {
                i2 = 3;
            } else {
                i2 = 5;
            }
            addView(imageView, b1f.e(50, 50, i2 | 112));
        } else {
            this.e = null;
        }
        mi2 mi2Var = new mi2(21, ewbVar, getContext());
        this.d = mi2Var;
        mi2Var.b(-1, jwb.d6, jwb.k7);
        mi2Var.setDrawUnchecked(false);
        mi2Var.setDrawBackgroundAsArc(3);
        addView(mi2Var, b1f.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(y89 y89Var, String str, boolean z) {
        boolean z2;
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        vs5 vs5Var;
        int[] iArr;
        int length;
        String str3 = str;
        if (y89Var != null) {
            z2 = y89Var.g;
        } else {
            z2 = false;
        }
        this.h = z2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) y89Var.b);
        spannableStringBuilder.setSpan(new dgc(am.o()), 0, spannableStringBuilder.length(), 33);
        int i = jwb.G6;
        ewb ewbVar = this.f;
        spannableStringBuilder.setSpan(new pr4(i, ewbVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            pr4 pr4Var = new pr4(jwb.o6, ewbVar);
            if (str3.length() <= 0) {
                length = 1;
            } else {
                length = str3.length();
            }
            spannableStringBuilder.setSpan(pr4Var, 0, Math.min(length, spannableStringBuilder.length()), 33);
        }
        ca7 ca7Var = y89Var.e;
        xxa xxaVar = this.c;
        if (ca7Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = y89Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = y89Var.e.v;
            }
            CharSequence m = ay3.m(new SpannableStringBuilder(charSequence), xxaVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = y89Var.e.k;
            if (message != null) {
                ca7.D5(m, message.entities, xxaVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (y89Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = am.q.x - am.M(80.0f);
            int i2 = t0.d;
            SpannableString spannableString = new SpannableString("+");
            t0 t0Var = new t0(y89Var.a() - 1);
            this.n[0] = (int) (t0Var.c.c + am.M(10.0f));
            spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, xxaVar.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        xxaVar.setText(spannableStringBuilder);
        int i3 = djc.t0;
        TLRPC.MessageMedia n1 = ca7.n1(y89Var.e);
        long j2 = 0;
        ImageReceiver imageReceiver = this.b;
        if (n1 != null) {
            TLRPC.Photo photo2 = n1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x = gf4.x(photo2.sizes, am.M(36.0f), true, null, true);
                vs5 f = vs5.f(x, n1.photo);
                ca7 ca7Var2 = y89Var.e;
                BitmapDrawable bitmapDrawable = ca7Var2.I1;
                if (x != null) {
                    j2 = x.size;
                }
                imageReceiver.c0(f, "36_36", bitmapDrawable, j2, null, ca7Var2, 0);
                imageReceiver.q0(am.M(4.0f));
            } else if (n1.document != null && (ca7.L4(y89Var.e.k) || y89Var.e.t4())) {
                TLRPC.PhotoSize x2 = gf4.x(n1.document.thumbs, am.M(36.0f), true, null, true);
                TLRPC.Document document = n1.document;
                if (x2 == null) {
                    vs5 b = vs5.b(document);
                    j = n1.document.size;
                    vs5Var = b;
                    str2 = "g";
                } else {
                    vs5 f2 = vs5.f(x2, document);
                    j = x2.size;
                    str2 = "36_36";
                    vs5Var = f2;
                }
                long j3 = j;
                ca7 ca7Var3 = y89Var.e;
                imageReceiver.c0(vs5Var, str2, ca7Var3.I1, j3, null, ca7Var3, 0);
                imageReceiver.q0(am.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (n1 != null && (webPage = n1.webpage) != null && (photo = webPage.photo) != null) {
            TLRPC.PhotoSize x3 = gf4.x(photo.sizes, am.M(36.0f), true, null, true);
            vs5 f3 = vs5.f(x3, n1.webpage.photo);
            BitmapDrawable bitmapDrawable2 = y89Var.e.I1;
            if (x3 != null) {
                j2 = x3.size;
            }
            imageReceiver.c0(f3, "36_36", bitmapDrawable2, j2, null, n1.webpage, 0);
            imageReceiver.q0(am.M(4.0f));
        } else {
            TLRPC.User f4 = djc.h(i3).f();
            zc0 zc0Var = this.a;
            zc0Var.q(f4);
            imageReceiver.U(djc.h(i3).f(), zc0Var, null);
            imageReceiver.q0(am.M(36.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        float f;
        if (jh6.a0) {
            M = getMeasuredWidth() - am.M(51.0f);
        } else {
            M = am.M(15.0f);
        }
        float f2 = M;
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(f2, am.M(7.0f), am.M(36.0f), am.M(36.0f));
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.r) {
            Paint V0 = jwb.V0("paintDivider", this.f);
            if (V0 == null) {
                V0 = jwb.j0;
            }
            Paint paint = V0;
            float f3 = 64.0f;
            if (jh6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M2 = am.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!jh6.a0) {
                f3 = 0.0f;
            }
            canvas.drawRect(M2, measuredHeight, width - am.M(f3), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(50.0f) + (this.r ? 1 : 0), 1073741824));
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
