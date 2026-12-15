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
public final class g0c extends View {
    public mub a;
    public mub b;
    public boolean c;
    public final gn d;
    public final tv9 e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final uha r;
    public final p0c s;

    public g0c(p0c p0cVar, Context context) {
        super(context);
        this.s = p0cVar;
        this.d = new gn(this, 0L, 350L, f73.h);
        tv9 V = vxb.V(285212671, 8, 8);
        this.e = V;
        Paint paint = new Paint(3);
        this.f = paint;
        this.h = new Paint(1);
        this.n = new Paint(1);
        this.r = new uha(p0cVar.a);
        V.setCallback(this);
        ColorMatrix colorMatrix = new ColorMatrix();
        bm.i(colorMatrix, 0.35f);
        bm.o2(colorMatrix, 0.9f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public final CharSequence a() {
        mub mubVar = this.a;
        if (mubVar != null) {
            return mubVar.i();
        }
        return null;
    }

    public final void b(SpannableStringBuilder spannableStringBuilder, boolean z) {
        boolean z2;
        if (spannableStringBuilder != null) {
            this.b = new mub(spannableStringBuilder, 12.0f, null);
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
        this.a = new mub(charSequence, 14.0f, bm.o());
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float height = getHeight() / 2.0f;
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        p0c p0cVar = this.s;
        f0c f0cVar = p0cVar.z0;
        uha uhaVar = this.r;
        vxb.G1(this, f0cVar, uhaVar);
        Paint paint = this.f;
        uhaVar.a(paint, 1.0f);
        canvas.drawRoundRect(rectF, height, height, paint);
        if (p0cVar.O1) {
            float f = p0cVar.p1;
            if (f > 0.0f) {
                int o = hp2.o(-16777216, (int) (f * 255.0f * p0cVar.q1));
                Paint paint2 = this.n;
                paint2.setColor(o);
                canvas.drawRoundRect(rectF, height, height, paint2);
            }
        }
        Paint paint3 = this.h;
        paint3.setColor(520093695);
        canvas.drawRoundRect(rectF, height, height, paint3);
        float d = this.d.d(this.c);
        mub mubVar = this.a;
        if (mubVar != null) {
            mubVar.p = getWidth() - bm.M(14.0f);
            mubVar.c((getWidth() - this.a.j()) / 2.0f, ((bm.M(24.0f) * 0.0f) + (getHeight() / 2.0f)) - (bm.M(7.0f) * d), 1.0f, -1, canvas);
        }
        if (this.b != null) {
            canvas.save();
            canvas.scale(d, d, getWidth() / 2.0f, (getHeight() / 2.0f) + bm.M(11.0f));
            mub mubVar2 = this.b;
            mubVar2.p = getWidth() - bm.M(14.0f);
            float M = 0.0f * bm.M(24.0f);
            mubVar2.c((getWidth() - this.b.j()) / 2.0f, bm.M(11.0f) + M + (getHeight() / 2.0f), 1.0f, vxb.p1(0.75f, -1), canvas);
            canvas.restore();
        }
        int width = getWidth();
        int height2 = getHeight();
        tv9 tv9Var = this.e;
        tv9Var.setBounds(0, 0, width, height2);
        tv9Var.draw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int action = motionEvent.getAction();
        tv9 tv9Var = this.e;
        if (action == 0) {
            tv9Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            tv9Var.setState(new int[]{16842910, 16842919});
            z = true;
        } else {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                tv9Var.setState(StateSet.NOTHING);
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
