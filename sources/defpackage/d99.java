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
public final class d99 extends FrameLayout {
    public final zc0 a;
    public final ImageReceiver b;
    public final dya c;
    public final mi2 d;
    public final ImageView e;
    public final iwb f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public d99(iwb iwbVar, Context context, boolean z) {
        super(context);
        int i;
        float f;
        int i2;
        this.a = new zc0((iwb) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = iwbVar;
        setWillNotDraw(false);
        if (z) {
            i = 42;
        } else {
            i = 16;
        }
        dya dyaVar = new dya(context);
        this.c = dyaVar;
        dyaVar.setLines(2);
        dyaVar.setEllipsize(TextUtils.TruncateAt.END);
        lxb.X(dyaVar, nwb.z6, iwbVar);
        dyaVar.setTextSize(1, 14.0f);
        boolean z2 = kh6.a0;
        if (z2) {
            f = i;
        } else {
            f = 64.0f;
        }
        addView(dyaVar, k1f.d(-1, -2.0f, 7, f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231634);
            lxb.s(imageView, nwb.Ji, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            if (kh6.a0) {
                i2 = 3;
            } else {
                i2 = 5;
            }
            addView(imageView, k1f.e(50, 50, i2 | 112));
        } else {
            this.e = null;
        }
        mi2 mi2Var = new mi2(21, iwbVar, getContext());
        this.d = mi2Var;
        mi2Var.b(-1, nwb.d6, nwb.k7);
        mi2Var.setDrawUnchecked(false);
        mi2Var.setDrawBackgroundAsArc(3);
        addView(mi2Var, k1f.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(h99 h99Var, String str, boolean z) {
        boolean z2;
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        ws5 ws5Var;
        int[] iArr;
        int length;
        String str3 = str;
        if (h99Var != null) {
            z2 = h99Var.g;
        } else {
            z2 = false;
        }
        this.h = z2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) h99Var.b);
        spannableStringBuilder.setSpan(new pgc(bm.o()), 0, spannableStringBuilder.length(), 33);
        int i = nwb.G6;
        iwb iwbVar = this.f;
        spannableStringBuilder.setSpan(new rr4(i, iwbVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            rr4 rr4Var = new rr4(nwb.o6, iwbVar);
            if (str3.length() <= 0) {
                length = 1;
            } else {
                length = str3.length();
            }
            spannableStringBuilder.setSpan(rr4Var, 0, Math.min(length, spannableStringBuilder.length()), 33);
        }
        pa7 pa7Var = h99Var.e;
        dya dyaVar = this.c;
        if (pa7Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = h99Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = h99Var.e.v;
            }
            CharSequence m = dy3.m(new SpannableStringBuilder(charSequence), dyaVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = h99Var.e.k;
            if (message != null) {
                pa7.C5(m, message.entities, dyaVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (h99Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = bm.q.x - bm.M(80.0f);
            int i2 = t0.d;
            SpannableString spannableString = new SpannableString("+");
            t0 t0Var = new t0(h99Var.a() - 1);
            this.n[0] = (int) (t0Var.c.c + bm.M(10.0f));
            spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, dyaVar.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        dyaVar.setText(spannableStringBuilder);
        int i3 = njc.t0;
        TLRPC.MessageMedia n1 = pa7.n1(h99Var.e);
        long j2 = 0;
        ImageReceiver imageReceiver = this.b;
        if (n1 != null) {
            TLRPC.Photo photo2 = n1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x = hf4.x(photo2.sizes, bm.M(36.0f), true, null, true);
                ws5 f = ws5.f(x, n1.photo);
                pa7 pa7Var2 = h99Var.e;
                BitmapDrawable bitmapDrawable = pa7Var2.I1;
                if (x != null) {
                    j2 = x.size;
                }
                imageReceiver.c0(f, "36_36", bitmapDrawable, j2, null, pa7Var2, 0);
                imageReceiver.q0(bm.M(4.0f));
            } else if (n1.document != null && (pa7.L4(h99Var.e.k) || h99Var.e.t4())) {
                TLRPC.PhotoSize x2 = hf4.x(n1.document.thumbs, bm.M(36.0f), true, null, true);
                TLRPC.Document document = n1.document;
                if (x2 == null) {
                    ws5 b = ws5.b(document);
                    j = n1.document.size;
                    ws5Var = b;
                    str2 = "g";
                } else {
                    ws5 f2 = ws5.f(x2, document);
                    j = x2.size;
                    str2 = "36_36";
                    ws5Var = f2;
                }
                long j3 = j;
                pa7 pa7Var3 = h99Var.e;
                imageReceiver.c0(ws5Var, str2, pa7Var3.I1, j3, null, pa7Var3, 0);
                imageReceiver.q0(bm.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (n1 != null && (webPage = n1.webpage) != null && (photo = webPage.photo) != null) {
            TLRPC.PhotoSize x3 = hf4.x(photo.sizes, bm.M(36.0f), true, null, true);
            ws5 f3 = ws5.f(x3, n1.webpage.photo);
            BitmapDrawable bitmapDrawable2 = h99Var.e.I1;
            if (x3 != null) {
                j2 = x3.size;
            }
            imageReceiver.c0(f3, "36_36", bitmapDrawable2, j2, null, n1.webpage, 0);
            imageReceiver.q0(bm.M(4.0f));
        } else {
            TLRPC.User f4 = njc.h(i3).f();
            zc0 zc0Var = this.a;
            zc0Var.q(f4);
            imageReceiver.U(njc.h(i3).f(), zc0Var, null);
            imageReceiver.q0(bm.M(36.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        float f;
        if (kh6.a0) {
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
            Paint V0 = nwb.V0("paintDivider", this.f);
            if (V0 == null) {
                V0 = nwb.j0;
            }
            Paint paint = V0;
            float f3 = 64.0f;
            if (kh6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M2 = bm.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!kh6.a0) {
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
