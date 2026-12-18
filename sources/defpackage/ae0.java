package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Spannable;
import android.text.style.ReplacementSpan;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ae0 extends ReplacementSpan {
    public final Paint a;
    public final ImageReceiver b;
    public final ld0 c;
    public float d;
    public final int e;
    public View f;
    public boolean h;
    public final jd n;
    public float r;
    public int s;
    public boolean w;

    public ae0(float f, int i, View view) {
        this.h = true;
        this.n = new jd(this, (byte) 2);
        this.s = 255;
        this.w = true;
        this.e = i;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.b = imageReceiver;
        imageReceiver.N0 = true;
        this.c = new ld0((f6c) null);
        imageReceiver.p0(cm.M(f));
        this.d = f;
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setShadowLayer(cm.M(1.0f), 0.0f, cm.M(0.66f), 855638016);
        d(view);
    }

    public static void a(CharSequence charSequence, f3c f3cVar) {
        if (charSequence != null && (charSequence instanceof Spannable)) {
            Spannable spannable = (Spannable) charSequence;
            for (ae0 ae0Var : (ae0[]) spannable.getSpans(0, spannable.length(), ae0.class)) {
                ae0Var.d(f3cVar);
            }
        }
    }

    public final void b(TLRPC.Chat chat) {
        ld0 ld0Var = this.c;
        ld0Var.p(chat);
        this.b.T(chat, ld0Var, null);
    }

    public final void c(long j) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.e;
        if (i >= 0) {
            e(ep7.s1(i2).X1(Long.valueOf(j)));
        } else {
            b(ep7.s1(i2).M0(Long.valueOf(-j)));
        }
    }

    public final void d(View view) {
        View view2 = this.f;
        if (view2 != view) {
            jd jdVar = this.n;
            ImageReceiver imageReceiver = this.b;
            if (view2 != null) {
                view2.removeOnAttachStateChangeListener(jdVar);
                if (this.f.isAttachedToWindow() && !view.isAttachedToWindow()) {
                    imageReceiver.J();
                }
            }
            View view3 = this.f;
            if ((view3 == null || !view3.isAttachedToWindow()) && view != null && view.isAttachedToWindow()) {
                imageReceiver.H();
            }
            this.f = view;
            imageReceiver.o0(view);
            if (view != null) {
                view.addOnAttachStateChangeListener(jdVar);
            }
        }
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float f2 = 1.0f;
        if (this.h) {
            int i6 = this.s;
            int alpha = paint.getAlpha();
            Paint paint2 = this.a;
            if (i6 != alpha) {
                int alpha2 = paint.getAlpha();
                this.s = alpha2;
                paint2.setAlpha(alpha2);
                paint2.setShadowLayer(cm.M(1.0f), 0.0f, cm.M(0.66f), j6c.p1(this.s / 255.0f, 855638016));
            }
            canvas.drawCircle((cm.M(this.d) / 2.0f) + 0.0f + f, ((i3 + i5) / 2.0f) + this.r, cm.M(this.d) / 2.0f, paint2);
        }
        float f3 = 0.0f + f;
        float f4 = (i3 + i5) / 2.0f;
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(f3, (f4 + this.r) - (cm.M(this.d) / 2.0f), cm.M(this.d), cm.M(this.d));
        if (this.w) {
            f2 = paint.getAlpha() / 255.0f;
        }
        imageReceiver.setAlpha(f2);
        imageReceiver.g(canvas);
    }

    public final void e(TLRPC.User user) {
        ld0 ld0Var = this.c;
        ld0Var.q(user);
        this.b.T(user, ld0Var, null);
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return cm.M(this.d);
    }

    public ae0(int i, View view) {
        this(18.0f, i, view);
    }
}
