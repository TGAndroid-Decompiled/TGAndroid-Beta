package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
public final class t99 implements ValueAnimator.AnimatorUpdateListener {
    public final w99 a;
    public final od2 b;
    public final ImageReceiver c;
    public final long d;
    public zm0 e;
    public zm0 f;
    public Paint g;
    public final StaticLayout h;
    public float i;
    public float j;
    public ValueAnimator k;
    public float l;
    public boolean m;
    public ValueAnimator n;
    public float o;
    public boolean p;

    public t99(w99 w99Var, long j) {
        ImageReceiver imageReceiver;
        String str;
        String str2;
        sd0 sd0Var = new sd0((wie) null);
        int i = b6f.w0;
        this.l = 1.0f;
        this.m = true;
        this.o = 0.0f;
        this.p = false;
        ImageReceiver imageReceiver2 = new ImageReceiver(w99Var.a);
        this.c = imageReceiver2;
        this.a = w99Var;
        od2 od2Var = w99Var.H;
        this.b = od2Var;
        this.d = j;
        sd0Var.p = 1.0f;
        if (fj3.D(j)) {
            qzc b2 = gj7.w1(i).b2(Long.valueOf(j));
            sd0Var.p(b2);
            if (n6f.D(b2)) {
                str2 = ki6.M0(2131745463, null);
                sd0Var.f(1);
                sd0Var.p = 0.75f;
                imageReceiver = imageReceiver2;
                imageReceiver.X(null, null, null, null, sd0Var, 0L, null, b2, 0);
                imageReceiver.o0(nm.M(21.0f));
                imageReceiver.g0(0.0f, 0.0f, nm.M(42.0f), nm.M(42.0f));
                Paint h2 = od2Var.h2("paintChatActionText");
                if (str2 == null && h2 != null) {
                    int M = nm.M(48.0f);
                    TextPaint textPaint = new TextPaint(h2);
                    CharSequence ellipsize = TextUtils.ellipsize(str2, textPaint, nm.q.x - M, TextUtils.TruncateAt.END);
                    this.h = new StaticLayout(ellipsize, textPaint, (int) Math.ceil(textPaint.measureText(ellipsize, 0, ellipsize.length())), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    return;
                }
            }
            imageReceiver = imageReceiver2;
            str = b2 != null ? hx2.m(0, b2.first_name, b2.last_name) : "";
            imageReceiver.S(b2, sd0Var, null);
        } else {
            imageReceiver = imageReceiver2;
            tub O0 = gj7.w1(i).O0(Long.valueOf(-j));
            str = O0 != null ? O0.title : "";
            sd0Var.o(O0);
            imageReceiver.S(O0, sd0Var, null);
        }
        str2 = str;
        imageReceiver.o0(nm.M(21.0f));
        imageReceiver.g0(0.0f, 0.0f, nm.M(42.0f), nm.M(42.0f));
        Paint h22 = od2Var.h2("paintChatActionText");
        if (str2 == null) {
        }
    }

    public static float b(float f, float f2, float f3, float f4) {
        float f5 = f2 / 2.0f;
        float f6 = f - f5;
        float f7 = f + f5;
        float f8 = f4 - f3;
        if (f2 > f8) {
            float f9 = (f3 + f4) / 2.0f;
            float f10 = f2 - f8;
            float max = Math.max(0.0f, f3 - f6);
            float max2 = Math.max(0.0f, f7 - f4);
            float f11 = max + max2;
            if (f11 < 0.1f) {
                return f9;
            }
            return h50.B(f10, 2.0f, (max - max2) / f11, f9);
        } else if (f6 < f3) {
            return f3 + f5;
        } else {
            if (f7 > f4) {
                return f4 - f5;
            }
            return f;
        }
    }

    public final void a(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.translate(f - f3, f2 - f3);
        canvas.scale(f3 / nm.M(21.0f), f3 / nm.M(21.0f));
        ImageReceiver imageReceiver = this.c;
        imageReceiver.setAlpha(((this.l * 0.25f) + 0.75f) * f4);
        imageReceiver.g(canvas);
        canvas.restore();
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        if (valueAnimator == this.n) {
            this.o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        } else if (valueAnimator == this.k) {
            this.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        }
        this.a.invalidateSelf();
    }
}
