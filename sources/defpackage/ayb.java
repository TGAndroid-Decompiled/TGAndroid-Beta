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
public final class ayb extends View {
    public hsb a;
    public hsb b;
    public boolean c;
    public final zm d;
    public final kg0 e;
    public final ColorMatrixColorFilter f;
    public final Paint h;
    public final Paint n;
    public final jyb r;

    public ayb(jyb jybVar, Context context) {
        super(context);
        this.r = jybVar;
        this.d = new zm(this, 0L, 350L, n63.h);
        kg0 Y = svb.Y(285212671, 8, 8);
        this.e = Y;
        this.h = new Paint(1);
        this.n = new Paint(1);
        Y.setCallback(this);
        ColorMatrix colorMatrix = new ColorMatrix();
        ul.i(colorMatrix, 0.35f);
        ul.n2(colorMatrix, 0.9f);
        this.f = new ColorMatrixColorFilter(colorMatrix);
    }

    public final CharSequence a() {
        hsb hsbVar = this.a;
        if (hsbVar != null) {
            return hsbVar.i();
        }
        return null;
    }

    public final void b(SpannableStringBuilder spannableStringBuilder, boolean z) {
        boolean z2;
        if (spannableStringBuilder != null) {
            this.b = new hsb(spannableStringBuilder, 12.0f, null);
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
        this.a = new hsb(charSequence, 14.0f, ul.o());
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float height = getHeight() / 2.0f;
        RectF rectF = ul.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        jyb jybVar = this.r;
        zxb zxbVar = jybVar.z0;
        kxb kxbVar = jybVar.a;
        svb.s(this, zxbVar, kxbVar);
        Paint e = kxbVar.e("paintChatActionBackground");
        ColorFilter colorFilter = e.getColorFilter();
        e.setColorFilter(this.f);
        canvas.drawRoundRect(rectF, height, height, e);
        e.setColorFilter(colorFilter);
        if (jybVar.O1) {
            float f = jybVar.p1;
            if (f > 0.0f) {
                int o = qo2.o(-16777216, (int) (f * 255.0f * jybVar.q1));
                Paint paint = this.n;
                paint.setColor(o);
                canvas.drawRoundRect(rectF, height, height, paint);
            }
        }
        Paint paint2 = this.h;
        paint2.setColor(520093695);
        canvas.drawRoundRect(rectF, height, height, paint2);
        float d = this.d.d(this.c);
        hsb hsbVar = this.a;
        if (hsbVar != null) {
            hsbVar.p = getWidth() - ul.M(14.0f);
            hsbVar.c((getWidth() - this.a.j()) / 2.0f, ((ul.M(24.0f) * 0.0f) + (getHeight() / 2.0f)) - (ul.M(7.0f) * d), 1.0f, -1, canvas);
        }
        if (this.b != null) {
            canvas.save();
            canvas.scale(d, d, getWidth() / 2.0f, (getHeight() / 2.0f) + ul.M(11.0f));
            hsb hsbVar2 = this.b;
            hsbVar2.p = getWidth() - ul.M(14.0f);
            float M = 0.0f * ul.M(24.0f);
            hsbVar2.c((getWidth() - this.b.j()) / 2.0f, ul.M(11.0f) + M + (getHeight() / 2.0f), 1.0f, svb.r1(0.75f, -1), canvas);
            canvas.restore();
        }
        int width = getWidth();
        int height2 = getHeight();
        kg0 kg0Var = this.e;
        kg0Var.setBounds(0, 0, width, height2);
        kg0Var.draw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int action = motionEvent.getAction();
        kg0 kg0Var = this.e;
        if (action == 0) {
            kg0Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            kg0Var.setState(new int[]{16842910, 16842919});
            z = true;
        } else {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                kg0Var.setState(StateSet.NOTHING);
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
