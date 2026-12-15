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
public final class r0c extends View {
    public xub a;
    public xub b;
    public boolean c;
    public final gn d;
    public final zv9 e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final aia r;
    public final a1c s;

    public r0c(a1c a1cVar, Context context) {
        super(context);
        this.s = a1cVar;
        this.d = new gn(this, 0L, 350L, f73.h);
        zv9 V = gyb.V(285212671, 8, 8);
        this.e = V;
        Paint paint = new Paint(3);
        this.f = paint;
        this.h = new Paint(1);
        this.n = new Paint(1);
        this.r = new aia(a1cVar.a);
        V.setCallback(this);
        ColorMatrix colorMatrix = new ColorMatrix();
        bm.i(colorMatrix, 0.35f);
        bm.o2(colorMatrix, 0.9f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public final CharSequence a() {
        xub xubVar = this.a;
        if (xubVar != null) {
            return xubVar.i();
        }
        return null;
    }

    public final void b(SpannableStringBuilder spannableStringBuilder, boolean z) {
        boolean z2;
        if (spannableStringBuilder != null) {
            this.b = new xub(spannableStringBuilder, 12.0f, null);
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
        this.a = new xub(charSequence, 14.0f, bm.o());
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float height = getHeight() / 2.0f;
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        a1c a1cVar = this.s;
        q0c q0cVar = a1cVar.z0;
        aia aiaVar = this.r;
        gyb.G1(this, q0cVar, aiaVar);
        Paint paint = this.f;
        aiaVar.a(paint, 1.0f);
        canvas.drawRoundRect(rectF, height, height, paint);
        if (a1cVar.O1) {
            float f = a1cVar.p1;
            if (f > 0.0f) {
                int o = hp2.o(-16777216, (int) (f * 255.0f * a1cVar.q1));
                Paint paint2 = this.n;
                paint2.setColor(o);
                canvas.drawRoundRect(rectF, height, height, paint2);
            }
        }
        Paint paint3 = this.h;
        paint3.setColor(520093695);
        canvas.drawRoundRect(rectF, height, height, paint3);
        float d = this.d.d(this.c);
        xub xubVar = this.a;
        if (xubVar != null) {
            xubVar.p = getWidth() - bm.M(14.0f);
            xubVar.c((getWidth() - this.a.j()) / 2.0f, ((bm.M(24.0f) * 0.0f) + (getHeight() / 2.0f)) - (bm.M(7.0f) * d), 1.0f, -1, canvas);
        }
        if (this.b != null) {
            canvas.save();
            canvas.scale(d, d, getWidth() / 2.0f, (getHeight() / 2.0f) + bm.M(11.0f));
            xub xubVar2 = this.b;
            xubVar2.p = getWidth() - bm.M(14.0f);
            float M = 0.0f * bm.M(24.0f);
            xubVar2.c((getWidth() - this.b.j()) / 2.0f, bm.M(11.0f) + M + (getHeight() / 2.0f), 1.0f, gyb.p1(0.75f, -1), canvas);
            canvas.restore();
        }
        int width = getWidth();
        int height2 = getHeight();
        zv9 zv9Var = this.e;
        zv9Var.setBounds(0, 0, width, height2);
        zv9Var.draw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int action = motionEvent.getAction();
        zv9 zv9Var = this.e;
        if (action == 0) {
            zv9Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            zv9Var.setState(new int[]{16842910, 16842919});
            z = true;
        } else {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                zv9Var.setState(StateSet.NOTHING);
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
