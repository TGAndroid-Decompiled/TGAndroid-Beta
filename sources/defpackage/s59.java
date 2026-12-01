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
public final class s59 implements ValueAnimator.AnimatorUpdateListener {
    public final v59 a;
    public final yc2 b;
    public final ImageReceiver c;
    public final long d;
    public ll0 e;
    public ll0 f;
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

    public s59(v59 v59Var, long j) {
        ImageReceiver imageReceiver;
        String str;
        String str2;
        bc0 bc0Var = new bc0((vsb) null);
        int i = yfc.t0;
        this.l = 1.0f;
        this.m = true;
        this.o = 0.0f;
        this.p = false;
        ImageReceiver imageReceiver2 = new ImageReceiver(v59Var.a);
        this.c = imageReceiver2;
        this.a = v59Var;
        yc2 yc2Var = v59Var.E;
        this.b = yc2Var;
        this.d = j;
        bc0Var.p = 1.0f;
        if (bh3.D(j)) {
            TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(j));
            bc0Var.q(X1);
            if (lgc.D(X1)) {
                str2 = ue6.M0(2131745621, null);
                bc0Var.f(1);
                bc0Var.p = 0.75f;
                imageReceiver = imageReceiver2;
                imageReceiver.Z(null, null, null, null, bc0Var, 0L, null, X1, 0);
                imageReceiver.q0(gl.M(21.0f));
                imageReceiver.i0(0.0f, 0.0f, gl.M(42.0f), gl.M(42.0f));
                Paint c2 = yc2Var.c2("paintChatActionText");
                if (str2 == null && c2 != null) {
                    int M = gl.M(48.0f);
                    TextPaint textPaint = new TextPaint(c2);
                    CharSequence ellipsize = TextUtils.ellipsize(str2, textPaint, gl.q.x - M, TextUtils.TruncateAt.END);
                    this.h = new StaticLayout(ellipsize, textPaint, (int) Math.ceil(textPaint.measureText(ellipsize, 0, ellipsize.length())), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    return;
                }
            }
            imageReceiver = imageReceiver2;
            str = X1 != null ? pw2.m(0, X1.first_name, X1.last_name) : "";
            imageReceiver.U(X1, bc0Var, null);
        } else {
            imageReceiver = imageReceiver2;
            TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-j));
            str = M0 != null ? M0.title : "";
            bc0Var.p(M0);
            imageReceiver.U(M0, bc0Var, null);
        }
        str2 = str;
        imageReceiver.q0(gl.M(21.0f));
        imageReceiver.i0(0.0f, 0.0f, gl.M(42.0f), gl.M(42.0f));
        Paint c22 = yc2Var.c2("paintChatActionText");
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
            return m00.B(f10, 2.0f, (max - max2) / f11, f9);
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
        canvas.scale(f3 / gl.M(21.0f), f3 / gl.M(21.0f));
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
