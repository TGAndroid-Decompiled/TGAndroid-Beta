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
public final class p0c extends View {
    public vub a;
    public vub b;
    public boolean c;
    public final gn d;
    public final xv9 e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final yha r;
    public final y0c s;

    public p0c(y0c y0cVar, Context context) {
        super(context);
        this.s = y0cVar;
        this.d = new gn(this, 0L, 350L, f73.h);
        xv9 V = eyb.V(285212671, 8, 8);
        this.e = V;
        Paint paint = new Paint(3);
        this.f = paint;
        this.h = new Paint(1);
        this.n = new Paint(1);
        this.r = new yha(y0cVar.a);
        V.setCallback(this);
        ColorMatrix colorMatrix = new ColorMatrix();
        bm.i(colorMatrix, 0.35f);
        bm.o2(colorMatrix, 0.9f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public final CharSequence a() {
        vub vubVar = this.a;
        if (vubVar != null) {
            return vubVar.i();
        }
        return null;
    }

    public final void b(SpannableStringBuilder spannableStringBuilder, boolean z) {
        boolean z2;
        if (spannableStringBuilder != null) {
            this.b = new vub(spannableStringBuilder, 12.0f, null);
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
        this.a = new vub(charSequence, 14.0f, bm.o());
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float height = getHeight() / 2.0f;
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        y0c y0cVar = this.s;
        o0c o0cVar = y0cVar.z0;
        yha yhaVar = this.r;
        eyb.G1(this, o0cVar, yhaVar);
        Paint paint = this.f;
        yhaVar.a(paint, 1.0f);
        canvas.drawRoundRect(rectF, height, height, paint);
        if (y0cVar.O1) {
            float f = y0cVar.p1;
            if (f > 0.0f) {
                int o = hp2.o(-16777216, (int) (f * 255.0f * y0cVar.q1));
                Paint paint2 = this.n;
                paint2.setColor(o);
                canvas.drawRoundRect(rectF, height, height, paint2);
            }
        }
        Paint paint3 = this.h;
        paint3.setColor(520093695);
        canvas.drawRoundRect(rectF, height, height, paint3);
        float d = this.d.d(this.c);
        vub vubVar = this.a;
        if (vubVar != null) {
            vubVar.p = getWidth() - bm.M(14.0f);
            vubVar.c((getWidth() - this.a.j()) / 2.0f, ((bm.M(24.0f) * 0.0f) + (getHeight() / 2.0f)) - (bm.M(7.0f) * d), 1.0f, -1, canvas);
        }
        if (this.b != null) {
            canvas.save();
            canvas.scale(d, d, getWidth() / 2.0f, (getHeight() / 2.0f) + bm.M(11.0f));
            vub vubVar2 = this.b;
            vubVar2.p = getWidth() - bm.M(14.0f);
            float M = 0.0f * bm.M(24.0f);
            vubVar2.c((getWidth() - this.b.j()) / 2.0f, bm.M(11.0f) + M + (getHeight() / 2.0f), 1.0f, eyb.p1(0.75f, -1), canvas);
            canvas.restore();
        }
        int width = getWidth();
        int height2 = getHeight();
        xv9 xv9Var = this.e;
        xv9Var.setBounds(0, 0, width, height2);
        xv9Var.draw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int action = motionEvent.getAction();
        xv9 xv9Var = this.e;
        if (action == 0) {
            xv9Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            xv9Var.setState(new int[]{16842910, 16842919});
            z = true;
        } else {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                xv9Var.setState(StateSet.NOTHING);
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
