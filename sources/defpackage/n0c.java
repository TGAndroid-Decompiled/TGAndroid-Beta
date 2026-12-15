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
public final class n0c extends View {
    public tub a;
    public tub b;
    public boolean c;
    public final gn d;
    public final wv9 e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final xha r;
    public final w0c s;

    public n0c(w0c w0cVar, Context context) {
        super(context);
        this.s = w0cVar;
        this.d = new gn(this, 0L, 350L, f73.h);
        wv9 V = cyb.V(285212671, 8, 8);
        this.e = V;
        Paint paint = new Paint(3);
        this.f = paint;
        this.h = new Paint(1);
        this.n = new Paint(1);
        this.r = new xha(w0cVar.a);
        V.setCallback(this);
        ColorMatrix colorMatrix = new ColorMatrix();
        bm.i(colorMatrix, 0.35f);
        bm.o2(colorMatrix, 0.9f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public final CharSequence a() {
        tub tubVar = this.a;
        if (tubVar != null) {
            return tubVar.i();
        }
        return null;
    }

    public final void b(SpannableStringBuilder spannableStringBuilder, boolean z) {
        boolean z2;
        if (spannableStringBuilder != null) {
            this.b = new tub(spannableStringBuilder, 12.0f, null);
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
        if (!z) {
            this.d.f(z2, true);
        }
        invalidate();
    }

    public final void c(CharSequence charSequence) {
        this.a = new tub(charSequence, 14.0f, bm.o());
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float height = getHeight() / 2.0f;
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        w0c w0cVar = this.s;
        m0c m0cVar = w0cVar.z0;
        xha xhaVar = this.r;
        cyb.G1(this, m0cVar, xhaVar);
        Paint paint = this.f;
        xhaVar.a(paint, 1.0f);
        canvas.drawRoundRect(rectF, height, height, paint);
        if (w0cVar.O1) {
            float f = w0cVar.p1;
            if (f > 0.0f) {
                int o = hp2.o(-16777216, (int) (f * 255.0f * w0cVar.q1));
                Paint paint2 = this.n;
                paint2.setColor(o);
                canvas.drawRoundRect(rectF, height, height, paint2);
            }
        }
        Paint paint3 = this.h;
        paint3.setColor(520093695);
        canvas.drawRoundRect(rectF, height, height, paint3);
        float d = this.d.d(this.c);
        tub tubVar = this.a;
        if (tubVar != null) {
            tubVar.p = getWidth() - bm.M(14.0f);
            tubVar.c((getWidth() - this.a.j()) / 2.0f, ((bm.M(24.0f) * 0.0f) + (getHeight() / 2.0f)) - (bm.M(7.0f) * d), 1.0f, -1, canvas);
        }
        if (this.b != null) {
            canvas.save();
            canvas.scale(d, d, getWidth() / 2.0f, (getHeight() / 2.0f) + bm.M(11.0f));
            tub tubVar2 = this.b;
            tubVar2.p = getWidth() - bm.M(14.0f);
            float M = 0.0f * bm.M(24.0f);
            tubVar2.c((getWidth() - this.b.j()) / 2.0f, bm.M(11.0f) + M + (getHeight() / 2.0f), 1.0f, cyb.p1(0.75f, -1), canvas);
            canvas.restore();
        }
        int width = getWidth();
        int height2 = getHeight();
        wv9 wv9Var = this.e;
        wv9Var.setBounds(0, 0, width, height2);
        wv9Var.draw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int action = motionEvent.getAction();
        wv9 wv9Var = this.e;
        if (action == 0) {
            wv9Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            wv9Var.setState(new int[]{16842910, 16842919});
            z = true;
        } else {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                wv9Var.setState(StateSet.NOTHING);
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
