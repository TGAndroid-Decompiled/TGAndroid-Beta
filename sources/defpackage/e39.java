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
public final class e39 extends FrameLayout {
    public final rb0 a;
    public final ImageReceiver b;
    public final fsa c;
    public final xg2 d;
    public final ImageView e;
    public final kqb f;
    public boolean h;
    public final int[] n;
    public boolean r;

    public e39(kqb kqbVar, Context context, boolean z) {
        super(context);
        int i;
        float f;
        int i2;
        this.a = new rb0((kqb) null);
        this.b = new ImageReceiver(this);
        this.n = new int[1];
        this.f = kqbVar;
        setWillNotDraw(false);
        if (z) {
            i = 42;
        } else {
            i = 16;
        }
        fsa fsaVar = new fsa(context);
        this.c = fsaVar;
        fsaVar.setLines(2);
        fsaVar.setEllipsize(TextUtils.TruncateAt.END);
        nrb.X(fsaVar, pqb.z6, kqbVar);
        fsaVar.setTextSize(1, 14.0f);
        boolean z2 = sc6.a0;
        if (z2) {
            f = i;
        } else {
            f = 64.0f;
        }
        addView(fsaVar, que.d(-1, -2.0f, 7, f, 7.0f, z2 ? 64.0f : i, 0.0f));
        if (z) {
            ImageView imageView = new ImageView(context);
            this.e = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231634);
            nrb.s(imageView, pqb.Li, null, PorterDuff.Mode.MULTIPLY);
            imageView.setAlpha(0.0f);
            if (sc6.a0) {
                i2 = 3;
            } else {
                i2 = 5;
            }
            addView(imageView, que.e(50, 50, i2 | 112));
        } else {
            this.e = null;
        }
        xg2 xg2Var = new xg2(21, kqbVar, getContext());
        this.d = xg2Var;
        xg2Var.b(-1, pqb.d6, pqb.k7);
        xg2Var.setDrawUnchecked(false);
        xg2Var.setDrawBackgroundAsArc(3);
        addView(xg2Var, que.i(24.0f, 24.0f, 8388659, 33.0f, 25.0f, 0.0f, 0.0f));
    }

    public final void a(i39 i39Var, String str, boolean z) {
        boolean z2;
        TLRPC.WebPage webPage;
        TLRPC.Photo photo;
        long j;
        String str2;
        io5 io5Var;
        int[] iArr;
        int length;
        String str3 = str;
        if (i39Var != null) {
            z2 = i39Var.g;
        } else {
            z2 = false;
        }
        this.h = z2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (str3 != null && str3.length() > 0 && !str3.startsWith("/")) {
            str3 = "/".concat(str3);
        }
        spannableStringBuilder.append((CharSequence) "/").append((CharSequence) i39Var.b);
        spannableStringBuilder.setSpan(new qac(gl.o()), 0, spannableStringBuilder.length(), 33);
        int i = pqb.G6;
        kqb kqbVar = this.f;
        spannableStringBuilder.setSpan(new fp4(i, kqbVar), 0, spannableStringBuilder.length(), 33);
        if (str3 != null) {
            fp4 fp4Var = new fp4(pqb.o6, kqbVar);
            if (str3.length() <= 0) {
                length = 1;
            } else {
                length = str3.length();
            }
            spannableStringBuilder.setSpan(fp4Var, 0, Math.min(length, spannableStringBuilder.length()), 33);
        }
        y57 y57Var = i39Var.e;
        fsa fsaVar = this.c;
        if (y57Var != null) {
            spannableStringBuilder.append((CharSequence) " ");
            CharSequence charSequence = i39Var.e.z;
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = i39Var.e.v;
            }
            CharSequence m = yv3.m(new SpannableStringBuilder(charSequence), fsaVar.getPaint().getFontMetricsInt(), false, null, 0);
            TLRPC.Message message = i39Var.e.k;
            if (message != null) {
                y57.A5(m, message.entities, fsaVar.getPaint().getFontMetricsInt(), false);
            }
            spannableStringBuilder.append(m);
        }
        if (i39Var.a() > 1) {
            spannableStringBuilder.append((CharSequence) "  ");
            int M = gl.q.x - gl.M(80.0f);
            int i2 = t0.d;
            SpannableString spannableString = new SpannableString("+");
            t0 t0Var = new t0(i39Var.a() - 1);
            this.n[0] = (int) (((enb) t0Var.c).c + gl.M(10.0f));
            spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, fsaVar.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
            if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                spannableStringBuilder2.append((CharSequence) "  ");
            }
            spannableStringBuilder2.append((CharSequence) spannableString);
            spannableStringBuilder = spannableStringBuilder2;
        }
        fsaVar.setText(spannableStringBuilder);
        int i3 = pdc.t0;
        TLRPC.MessageMedia m1 = y57.m1(i39Var.e);
        long j2 = 0;
        ImageReceiver imageReceiver = this.b;
        if (m1 != null) {
            TLRPC.Photo photo2 = m1.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x = tc4.x(photo2.sizes, gl.M(36.0f), true, null, true);
                io5 f = io5.f(x, m1.photo);
                y57 y57Var2 = i39Var.e;
                BitmapDrawable bitmapDrawable = y57Var2.I1;
                if (x != null) {
                    j2 = x.size;
                }
                imageReceiver.c0(f, "36_36", bitmapDrawable, j2, null, y57Var2, 0);
                imageReceiver.q0(gl.M(4.0f));
            } else if (m1.document != null && (y57.K4(i39Var.e.k) || i39Var.e.s4())) {
                TLRPC.PhotoSize x2 = tc4.x(m1.document.thumbs, gl.M(36.0f), true, null, true);
                TLRPC.Document document = m1.document;
                if (x2 == null) {
                    io5 b = io5.b(document);
                    j = m1.document.size;
                    io5Var = b;
                    str2 = "g";
                } else {
                    io5 f2 = io5.f(x2, document);
                    j = x2.size;
                    str2 = "36_36";
                    io5Var = f2;
                }
                long j3 = j;
                y57 y57Var3 = i39Var.e;
                imageReceiver.c0(io5Var, str2, y57Var3.I1, j3, null, y57Var3, 0);
                imageReceiver.q0(gl.M(4.0f));
            }
            this.r = z;
            invalidate();
        }
        if (m1 != null && (webPage = m1.webpage) != null && (photo = webPage.photo) != null) {
            TLRPC.PhotoSize x3 = tc4.x(photo.sizes, gl.M(36.0f), true, null, true);
            io5 f3 = io5.f(x3, m1.webpage.photo);
            BitmapDrawable bitmapDrawable2 = i39Var.e.I1;
            if (x3 != null) {
                j2 = x3.size;
            }
            imageReceiver.c0(f3, "36_36", bitmapDrawable2, j2, null, m1.webpage, 0);
            imageReceiver.q0(gl.M(4.0f));
        } else {
            TLRPC.User f4 = pdc.h(i3).f();
            rb0 rb0Var = this.a;
            rb0Var.q(f4);
            imageReceiver.U(pdc.h(i3).f(), rb0Var, null);
            imageReceiver.q0(gl.M(36.0f));
        }
        this.r = z;
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        float f;
        if (sc6.a0) {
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
            Paint U0 = pqb.U0("paintDivider", this.f);
            if (U0 == null) {
                U0 = pqb.j0;
            }
            Paint paint = U0;
            float f3 = 64.0f;
            if (sc6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M2 = gl.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!sc6.a0) {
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
