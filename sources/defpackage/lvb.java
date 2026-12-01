package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.View;
public final class lvb extends View {
    public upb a;
    public upb b;
    public boolean c;
    public final lm d;
    public final rf0 e;
    public final ColorMatrixColorFilter f;
    public final Paint h;
    public final Paint n;
    public final uvb r;

    public lvb(uvb uvbVar, Context context) {
        super(context);
        this.r = uvbVar;
        this.d = new lm(this, 0L, 350L, q53.h);
        rf0 Y = etb.Y(285212671, 8, 8);
        this.e = Y;
        this.h = new Paint(1);
        this.n = new Paint(1);
        Y.setCallback(this);
        ColorMatrix colorMatrix = new ColorMatrix();
        gl.i(colorMatrix, 0.35f);
        gl.m2(colorMatrix, 0.9f);
        this.f = new ColorMatrixColorFilter(colorMatrix);
    }

    public final CharSequence a() {
        upb upbVar = this.a;
        if (upbVar != null) {
            return upbVar.i();
        }
        return null;
    }

    public final void b(SpannableStringBuilder spannableStringBuilder, boolean z) {
        boolean z2;
        if (spannableStringBuilder != null) {
            this.b = new upb(spannableStringBuilder, 12.0f, null);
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
        this.a = new upb(charSequence, 14.0f, gl.o());
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float height = getHeight() / 2.0f;
        RectF rectF = gl.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        uvb uvbVar = this.r;
        kvb kvbVar = uvbVar.z0;
        vub vubVar = uvbVar.a;
        etb.s(this, kvbVar, vubVar);
        Paint e = vubVar.e("paintChatActionBackground");
        ColorFilter colorFilter = e.getColorFilter();
        e.setColorFilter(this.f);
        canvas.drawRoundRect(rectF, height, height, e);
        e.setColorFilter(colorFilter);
        if (uvbVar.O1) {
            float f = uvbVar.p1;
            if (f > 0.0f) {
                int o = yn2.o(-16777216, (int) (f * 255.0f * uvbVar.q1));
                Paint paint = this.n;
                paint.setColor(o);
                canvas.drawRoundRect(rectF, height, height, paint);
            }
        }
        Paint paint2 = this.h;
        paint2.setColor(520093695);
        canvas.drawRoundRect(rectF, height, height, paint2);
        float d = this.d.d(this.c);
        upb upbVar = this.a;
        if (upbVar != null) {
            upbVar.p = getWidth() - gl.M(14.0f);
            upbVar.c((getWidth() - this.a.j()) / 2.0f, ((gl.M(24.0f) * 0.0f) + (getHeight() / 2.0f)) - (gl.M(7.0f) * d), 1.0f, -1, canvas);
        }
        if (this.b != null) {
            canvas.save();
            canvas.scale(d, d, getWidth() / 2.0f, (getHeight() / 2.0f) + gl.M(11.0f));
            upb upbVar2 = this.b;
            upbVar2.p = getWidth() - gl.M(14.0f);
            float M = 0.0f * gl.M(24.0f);
            upbVar2.c((getWidth() - this.b.j()) / 2.0f, gl.M(11.0f) + M + (getHeight() / 2.0f), 1.0f, etb.p1(0.75f, -1), canvas);
            canvas.restore();
        }
        int width = getWidth();
        int height2 = getHeight();
        rf0 rf0Var = this.e;
        rf0Var.setBounds(0, 0, width, height2);
        rf0Var.draw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int action = motionEvent.getAction();
        rf0 rf0Var = this.e;
        if (action == 0) {
            rf0Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            rf0Var.setState(new int[]{16842910, 16842919});
            z = true;
        } else {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                rf0Var.setState(StateSet.NOTHING);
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
