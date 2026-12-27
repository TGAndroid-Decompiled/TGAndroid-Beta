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
public final class aud extends View {
    public eod a;
    public eod b;
    public boolean c;
    public final go d;
    public final e4a e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final gra r;
    public final jud s;

    public aud(jud judVar, Context context) {
        super(context);
        this.s = judVar;
        this.d = new go(this, 0L, 350L, d93.h);
        e4a W = ord.W(285212671, 8, 8);
        this.e = W;
        Paint paint = new Paint(3);
        this.f = paint;
        this.h = new Paint(1);
        this.n = new Paint(1);
        this.r = new gra(judVar.a);
        W.setCallback(this);
        ColorMatrix colorMatrix = new ColorMatrix();
        an.i(colorMatrix, 0.35f);
        an.p2(colorMatrix, 0.9f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public final CharSequence a() {
        eod eodVar = this.a;
        if (eodVar != null) {
            return eodVar.i();
        }
        return null;
    }

    public final void b(SpannableStringBuilder spannableStringBuilder, boolean z) {
        boolean z2;
        if (spannableStringBuilder != null) {
            this.b = new eod(spannableStringBuilder, 12.0f, null);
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
        this.a = new eod(charSequence, 14.0f, an.o());
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float height = getHeight() / 2.0f;
        RectF rectF = an.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        jud judVar = this.s;
        ztd ztdVar = judVar.C0;
        gra graVar = this.r;
        ord.H1(this, ztdVar, graVar);
        Paint paint = this.f;
        graVar.a(paint, 1.0f);
        canvas.drawRoundRect(rectF, height, height, paint);
        if (judVar.R1) {
            float f = judVar.s1;
            if (f > 0.0f) {
                int p = gr2.p(-16777216, (int) (f * 255.0f * judVar.t1));
                Paint paint2 = this.n;
                paint2.setColor(p);
                canvas.drawRoundRect(rectF, height, height, paint2);
            }
        }
        Paint paint3 = this.h;
        paint3.setColor(520093695);
        canvas.drawRoundRect(rectF, height, height, paint3);
        float e = this.d.e(this.c);
        eod eodVar = this.a;
        if (eodVar != null) {
            eodVar.p = getWidth() - an.M(14.0f);
            eodVar.c((getWidth() - this.a.j()) / 2.0f, ((an.M(24.0f) * 0.0f) + (getHeight() / 2.0f)) - (an.M(7.0f) * e), 1.0f, -1, canvas);
        }
        if (this.b != null) {
            canvas.save();
            canvas.scale(e, e, getWidth() / 2.0f, (getHeight() / 2.0f) + an.M(11.0f));
            eod eodVar2 = this.b;
            eodVar2.p = getWidth() - an.M(14.0f);
            float M = 0.0f * an.M(24.0f);
            eodVar2.c((getWidth() - this.b.j()) / 2.0f, an.M(11.0f) + M + (getHeight() / 2.0f), 1.0f, ord.q1(0.75f, -1), canvas);
            canvas.restore();
        }
        int width = getWidth();
        int height2 = getHeight();
        e4a e4aVar = this.e;
        e4aVar.setBounds(0, 0, width, height2);
        e4aVar.draw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int action = motionEvent.getAction();
        e4a e4aVar = this.e;
        if (action == 0) {
            e4aVar.setHotspot(motionEvent.getX(), motionEvent.getY());
            e4aVar.setState(new int[]{16842910, 16842919});
            z = true;
        } else {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                e4aVar.setState(StateSet.NOTHING);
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
