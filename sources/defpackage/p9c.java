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
public final class p9c extends View {
    public t3c a;
    public t3c b;
    public boolean c;
    public final io d;
    public final k3a e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final oqa r;
    public final y9c s;

    public p9c(y9c y9cVar, Context context) {
        super(context);
        this.s = y9cVar;
        this.d = new io(this, 0L, 350L, k93.h);
        k3a W = d7c.W(285212671, 8, 8);
        this.e = W;
        Paint paint = new Paint(3);
        this.f = paint;
        this.h = new Paint(1);
        this.n = new Paint(1);
        this.r = new oqa(y9cVar.a);
        W.setCallback(this);
        ColorMatrix colorMatrix = new ColorMatrix();
        cn.i(colorMatrix, 0.35f);
        cn.p2(colorMatrix, 0.9f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public final CharSequence a() {
        t3c t3cVar = this.a;
        if (t3cVar != null) {
            return t3cVar.i();
        }
        return null;
    }

    public final void b(SpannableStringBuilder spannableStringBuilder, boolean z) {
        boolean z2;
        if (spannableStringBuilder != null) {
            this.b = new t3c(spannableStringBuilder, 12.0f, null);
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
        this.a = new t3c(charSequence, 14.0f, cn.o());
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float height = getHeight() / 2.0f;
        RectF rectF = cn.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        y9c y9cVar = this.s;
        o9c o9cVar = y9cVar.C0;
        oqa oqaVar = this.r;
        d7c.H1(this, o9cVar, oqaVar);
        Paint paint = this.f;
        oqaVar.a(paint, 1.0f);
        canvas.drawRoundRect(rectF, height, height, paint);
        if (y9cVar.R1) {
            float f = y9cVar.s1;
            if (f > 0.0f) {
                int p = mr2.p(-16777216, (int) (f * 255.0f * y9cVar.t1));
                Paint paint2 = this.n;
                paint2.setColor(p);
                canvas.drawRoundRect(rectF, height, height, paint2);
            }
        }
        Paint paint3 = this.h;
        paint3.setColor(520093695);
        canvas.drawRoundRect(rectF, height, height, paint3);
        float e = this.d.e(this.c);
        t3c t3cVar = this.a;
        if (t3cVar != null) {
            t3cVar.p = getWidth() - cn.M(14.0f);
            t3cVar.c((getWidth() - this.a.j()) / 2.0f, ((cn.M(24.0f) * 0.0f) + (getHeight() / 2.0f)) - (cn.M(7.0f) * e), 1.0f, -1, canvas);
        }
        if (this.b != null) {
            canvas.save();
            canvas.scale(e, e, getWidth() / 2.0f, (getHeight() / 2.0f) + cn.M(11.0f));
            t3c t3cVar2 = this.b;
            t3cVar2.p = getWidth() - cn.M(14.0f);
            float M = 0.0f * cn.M(24.0f);
            t3cVar2.c((getWidth() - this.b.j()) / 2.0f, cn.M(11.0f) + M + (getHeight() / 2.0f), 1.0f, d7c.q1(0.75f, -1), canvas);
            canvas.restore();
        }
        int width = getWidth();
        int height2 = getHeight();
        k3a k3aVar = this.e;
        k3aVar.setBounds(0, 0, width, height2);
        k3aVar.draw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int action = motionEvent.getAction();
        k3a k3aVar = this.e;
        if (action == 0) {
            k3aVar.setHotspot(motionEvent.getX(), motionEvent.getY());
            k3aVar.setState(new int[]{16842910, 16842919});
            z = true;
        } else {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                k3aVar.setState(StateSet.NOTHING);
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
