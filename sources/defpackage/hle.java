package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.View;
public final class hle extends View {
    public qfe a;
    public qfe b;
    public boolean c;
    public final sn d;
    public final wu9 e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final dha r;
    public final ple s;

    public hle(ple pleVar, Context context) {
        super(context);
        this.s = pleVar;
        this.d = new sn(this, 0L, 350L, h63.h);
        wu9 W = aje.W(285212671, 8, 8);
        this.e = W;
        Paint paint = new Paint(3);
        this.f = paint;
        this.h = new Paint(1);
        this.n = new Paint(1);
        this.r = new dha(pleVar.a);
        W.setCallback(this);
        ColorMatrix colorMatrix = new ColorMatrix();
        nm.i(colorMatrix, 0.35f);
        nm.p2(colorMatrix, 0.9f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public final CharSequence a() {
        qfe qfeVar = this.a;
        if (qfeVar != null) {
            return qfeVar.i();
        }
        return null;
    }

    public final void b(SpannableStringBuilder spannableStringBuilder, boolean z) {
        boolean z2;
        if (spannableStringBuilder != null) {
            this.b = new qfe(spannableStringBuilder, 12.0f, null);
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
        if (!z) {
            this.d.g(z2, true);
        }
        invalidate();
    }

    public final void c(CharSequence charSequence) {
        this.a = new qfe(charSequence, 14.0f, nm.o());
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float height = getHeight() / 2.0f;
        RectF rectF = nm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        ple pleVar = this.s;
        gle gleVar = pleVar.C0;
        dha dhaVar = this.r;
        aje.H1(this, gleVar, dhaVar);
        Paint paint = this.f;
        dhaVar.a(paint, 1.0f);
        canvas.drawRoundRect(rectF, height, height, paint);
        if (pleVar.R1) {
            float f = pleVar.s1;
            if (f > 0.0f) {
                int p = ro2.p(-16777216, (int) (f * 255.0f * pleVar.t1));
                Paint paint2 = this.n;
                paint2.setColor(p);
                canvas.drawRoundRect(rectF, height, height, paint2);
            }
        }
        Paint paint3 = this.h;
        paint3.setColor(520093695);
        canvas.drawRoundRect(rectF, height, height, paint3);
        float e = this.d.e(this.c);
        qfe qfeVar = this.a;
        if (qfeVar != null) {
            qfeVar.p = getWidth() - nm.M(14.0f);
            qfeVar.c((getWidth() - this.a.j()) / 2.0f, ((nm.M(24.0f) * 0.0f) + (getHeight() / 2.0f)) - (nm.M(7.0f) * e), 1.0f, -1, canvas);
        }
        if (this.b != null) {
            canvas.save();
            canvas.scale(e, e, getWidth() / 2.0f, (getHeight() / 2.0f) + nm.M(11.0f));
            qfe qfeVar2 = this.b;
            qfeVar2.p = getWidth() - nm.M(14.0f);
            float M = 0.0f * nm.M(24.0f);
            qfeVar2.c((getWidth() - this.b.j()) / 2.0f, nm.M(11.0f) + M + (getHeight() / 2.0f), 1.0f, aje.q1(0.75f, -1), canvas);
            canvas.restore();
        }
        int width = getWidth();
        int height2 = getHeight();
        wu9 wu9Var = this.e;
        wu9Var.setBounds(0, 0, width, height2);
        wu9Var.draw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int action = motionEvent.getAction();
        wu9 wu9Var = this.e;
        if (action == 0) {
            wu9Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            wu9Var.setState(new int[]{16842910, 16842919});
            z = true;
        } else {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                wu9Var.setState(StateSet.NOTHING);
            }
            z = false;
        }
        if (super.onTouchEvent(motionEvent) || z) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.e && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
