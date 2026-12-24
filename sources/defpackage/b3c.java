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
public final class b3c extends View {
    public dxb a;
    public dxb b;
    public boolean c;
    public final gn d;
    public final tx9 e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final wja r;
    public final k3c s;

    public b3c(k3c k3cVar, Context context) {
        super(context);
        this.s = k3cVar;
        this.d = new gn(this, 0L, 350L, a73.h);
        tx9 W = p0c.W(285212671, 8, 8);
        this.e = W;
        Paint paint = new Paint(3);
        this.f = paint;
        this.h = new Paint(1);
        this.n = new Paint(1);
        this.r = new wja(k3cVar.a);
        W.setCallback(this);
        ColorMatrix colorMatrix = new ColorMatrix();
        bm.i(colorMatrix, 0.35f);
        bm.p2(colorMatrix, 0.9f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public final CharSequence a() {
        dxb dxbVar = this.a;
        if (dxbVar != null) {
            return dxbVar.i();
        }
        return null;
    }

    public final void b(SpannableStringBuilder spannableStringBuilder, boolean z) {
        boolean z2;
        if (spannableStringBuilder != null) {
            this.b = new dxb(spannableStringBuilder, 12.0f, null);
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
        this.a = new dxb(charSequence, 14.0f, bm.o());
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float height = getHeight() / 2.0f;
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        k3c k3cVar = this.s;
        a3c a3cVar = k3cVar.z0;
        wja wjaVar = this.r;
        p0c.G1(this, a3cVar, wjaVar);
        Paint paint = this.f;
        wjaVar.a(paint, 1.0f);
        canvas.drawRoundRect(rectF, height, height, paint);
        if (k3cVar.O1) {
            float f = k3cVar.p1;
            if (f > 0.0f) {
                int p = fp2.p(-16777216, (int) (f * 255.0f * k3cVar.q1));
                Paint paint2 = this.n;
                paint2.setColor(p);
                canvas.drawRoundRect(rectF, height, height, paint2);
            }
        }
        Paint paint3 = this.h;
        paint3.setColor(520093695);
        canvas.drawRoundRect(rectF, height, height, paint3);
        float e = this.d.e(this.c);
        dxb dxbVar = this.a;
        if (dxbVar != null) {
            dxbVar.p = getWidth() - bm.M(14.0f);
            dxbVar.c((getWidth() - this.a.j()) / 2.0f, ((bm.M(24.0f) * 0.0f) + (getHeight() / 2.0f)) - (bm.M(7.0f) * e), 1.0f, -1, canvas);
        }
        if (this.b != null) {
            canvas.save();
            canvas.scale(e, e, getWidth() / 2.0f, (getHeight() / 2.0f) + bm.M(11.0f));
            dxb dxbVar2 = this.b;
            dxbVar2.p = getWidth() - bm.M(14.0f);
            float M = 0.0f * bm.M(24.0f);
            dxbVar2.c((getWidth() - this.b.j()) / 2.0f, bm.M(11.0f) + M + (getHeight() / 2.0f), 1.0f, p0c.p1(0.75f, -1), canvas);
            canvas.restore();
        }
        int width = getWidth();
        int height2 = getHeight();
        tx9 tx9Var = this.e;
        tx9Var.setBounds(0, 0, width, height2);
        tx9Var.draw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int action = motionEvent.getAction();
        tx9 tx9Var = this.e;
        if (action == 0) {
            tx9Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            tx9Var.setState(new int[]{16842910, 16842919});
            z = true;
        } else {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                tx9Var.setState(StateSet.NOTHING);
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
