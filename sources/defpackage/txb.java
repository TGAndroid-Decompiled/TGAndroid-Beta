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
public final class txb extends View {
    public asb a;
    public asb b;
    public boolean c;
    public final um d;
    public final fg0 e;
    public final ColorMatrixColorFilter f;
    public final Paint h;
    public final Paint n;
    public final cyb r;

    public txb(cyb cybVar, Context context) {
        super(context);
        this.r = cybVar;
        this.d = new um(this, 0L, 350L, j63.h);
        fg0 Y = lvb.Y(285212671, 8, 8);
        this.e = Y;
        this.h = new Paint(1);
        this.n = new Paint(1);
        Y.setCallback(this);
        ColorMatrix colorMatrix = new ColorMatrix();
        pl.i(colorMatrix, 0.35f);
        pl.n2(colorMatrix, 0.9f);
        this.f = new ColorMatrixColorFilter(colorMatrix);
    }

    public final CharSequence a() {
        asb asbVar = this.a;
        if (asbVar != null) {
            return asbVar.i();
        }
        return null;
    }

    public final void b(SpannableStringBuilder spannableStringBuilder, boolean z) {
        boolean z2;
        if (spannableStringBuilder != null) {
            this.b = new asb(spannableStringBuilder, 12.0f, null);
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
        this.a = new asb(charSequence, 14.0f, pl.o());
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float height = getHeight() / 2.0f;
        RectF rectF = pl.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        cyb cybVar = this.r;
        sxb sxbVar = cybVar.z0;
        dxb dxbVar = cybVar.a;
        lvb.s(this, sxbVar, dxbVar);
        Paint e = dxbVar.e("paintChatActionBackground");
        ColorFilter colorFilter = e.getColorFilter();
        e.setColorFilter(this.f);
        canvas.drawRoundRect(rectF, height, height, e);
        e.setColorFilter(colorFilter);
        if (cybVar.O1) {
            float f = cybVar.p1;
            if (f > 0.0f) {
                int o = mo2.o(-16777216, (int) (f * 255.0f * cybVar.q1));
                Paint paint = this.n;
                paint.setColor(o);
                canvas.drawRoundRect(rectF, height, height, paint);
            }
        }
        Paint paint2 = this.h;
        paint2.setColor(520093695);
        canvas.drawRoundRect(rectF, height, height, paint2);
        float d = this.d.d(this.c);
        asb asbVar = this.a;
        if (asbVar != null) {
            asbVar.p = getWidth() - pl.M(14.0f);
            asbVar.c((getWidth() - this.a.j()) / 2.0f, ((pl.M(24.0f) * 0.0f) + (getHeight() / 2.0f)) - (pl.M(7.0f) * d), 1.0f, -1, canvas);
        }
        if (this.b != null) {
            canvas.save();
            canvas.scale(d, d, getWidth() / 2.0f, (getHeight() / 2.0f) + pl.M(11.0f));
            asb asbVar2 = this.b;
            asbVar2.p = getWidth() - pl.M(14.0f);
            float M = 0.0f * pl.M(24.0f);
            asbVar2.c((getWidth() - this.b.j()) / 2.0f, pl.M(11.0f) + M + (getHeight() / 2.0f), 1.0f, lvb.p1(0.75f, -1), canvas);
            canvas.restore();
        }
        int width = getWidth();
        int height2 = getHeight();
        fg0 fg0Var = this.e;
        fg0Var.setBounds(0, 0, width, height2);
        fg0Var.draw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int action = motionEvent.getAction();
        fg0 fg0Var = this.e;
        if (action == 0) {
            fg0Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            fg0Var.setState(new int[]{16842910, 16842919});
            z = true;
        } else {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                fg0Var.setState(StateSet.NOTHING);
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
