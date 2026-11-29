package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class u39 implements ValueAnimator.AnimatorUpdateListener {
    public final x39 a;
    public final bd2 b;
    public final ImageReceiver c;
    public final long d;
    public am0 e;
    public am0 f;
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

    public u39(x39 x39Var, long j) {
        ImageReceiver imageReceiver;
        String str;
        String str2;
        rc0 rc0Var = new rc0((wqb) null);
        int i = aec.t0;
        this.l = 1.0f;
        this.m = true;
        this.o = 0.0f;
        this.p = false;
        ImageReceiver imageReceiver2 = new ImageReceiver(x39Var.a);
        this.c = imageReceiver2;
        this.a = x39Var;
        bd2 bd2Var = x39Var.E;
        this.b = bd2Var;
        this.d = j;
        rc0Var.p = 1.0f;
        if (fh3.D(j)) {
            TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(j));
            rc0Var.q(Y1);
            if (nec.D(Y1)) {
                str2 = nd6.M0(2131745597, null);
                rc0Var.f(1);
                rc0Var.p = 0.75f;
                imageReceiver = imageReceiver2;
                imageReceiver.Z(null, null, null, null, rc0Var, 0L, null, Y1, 0);
                imageReceiver.q0(hm.L(21.0f));
                imageReceiver.i0(0.0f, 0.0f, hm.L(42.0f), hm.L(42.0f));
                Paint c2 = bd2Var.c2("paintChatActionText");
                if (str2 == null && c2 != null) {
                    int L = hm.L(48.0f);
                    TextPaint textPaint = new TextPaint(c2);
                    CharSequence ellipsize = TextUtils.ellipsize(str2, textPaint, hm.q.x - L, TextUtils.TruncateAt.END);
                    this.h = new StaticLayout(ellipsize, textPaint, (int) Math.ceil(textPaint.measureText(ellipsize, 0, ellipsize.length())), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    return;
                }
            }
            imageReceiver = imageReceiver2;
            str = Y1 != null ? rw2.m(0, Y1.first_name, Y1.last_name) : "";
            imageReceiver.U(Y1, rc0Var, null);
        } else {
            imageReceiver = imageReceiver2;
            TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-j));
            str = N0 != null ? N0.title : "";
            rc0Var.p(N0);
            imageReceiver.U(N0, rc0Var, null);
        }
        str2 = str;
        imageReceiver.q0(hm.L(21.0f));
        imageReceiver.i0(0.0f, 0.0f, hm.L(42.0f), hm.L(42.0f));
        Paint c22 = bd2Var.c2("paintChatActionText");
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
            return b10.B(f10, 2.0f, (max - max2) / f11, f9);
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
        canvas.scale(f3 / hm.L(21.0f), f3 / hm.L(21.0f));
        ImageReceiver imageReceiver = this.c;
        imageReceiver.setAlpha(((this.l * 0.25f) + 0.75f) * f4);
        imageReceiver.h(canvas, null);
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
