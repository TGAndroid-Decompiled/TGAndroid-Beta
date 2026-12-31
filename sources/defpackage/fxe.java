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
public final class fxe extends View {
    public ore a;
    public ore b;
    public boolean c;
    public final un d;
    public final rq9 e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final qca r;
    public final kxe s;

    public fxe(kxe kxeVar, Context context) {
        super(context);
        this.s = kxeVar;
        this.d = new un(this, 0L, 350L, t43.h);
        rq9 W = ave.W(285212671, 8, 8);
        this.e = W;
        Paint paint = new Paint(3);
        this.f = paint;
        this.h = new Paint(1);
        this.n = new Paint(1);
        this.r = new qca(kxeVar.a);
        W.setCallback(this);
        ColorMatrix colorMatrix = new ColorMatrix();
        pm.i(colorMatrix, 0.35f);
        pm.p2(colorMatrix, 0.9f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public final CharSequence a() {
        ore oreVar = this.a;
        if (oreVar != null) {
            return oreVar.i();
        }
        return null;
    }

    public final void b(SpannableStringBuilder spannableStringBuilder, boolean z) {
        boolean z2;
        if (spannableStringBuilder != null) {
            this.b = new ore(spannableStringBuilder, 12.0f, null);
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
        this.a = new ore(charSequence, 14.0f, pm.o());
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float height = getHeight() / 2.0f;
        RectF rectF = pm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        kxe kxeVar = this.s;
        exe exeVar = kxeVar.C0;
        qca qcaVar = this.r;
        ave.H1(this, exeVar, qcaVar);
        Paint paint = this.f;
        qcaVar.a(paint, 1.0f);
        canvas.drawRoundRect(rectF, height, height, paint);
        if (kxeVar.R1) {
            float f = kxeVar.s1;
            if (f > 0.0f) {
                int p = en2.p(-16777216, (int) (f * 255.0f * kxeVar.t1));
                Paint paint2 = this.n;
                paint2.setColor(p);
                canvas.drawRoundRect(rectF, height, height, paint2);
            }
        }
        Paint paint3 = this.h;
        paint3.setColor(520093695);
        canvas.drawRoundRect(rectF, height, height, paint3);
        float e = this.d.e(this.c);
        ore oreVar = this.a;
        if (oreVar != null) {
            oreVar.p = getWidth() - pm.M(14.0f);
            oreVar.c((getWidth() - this.a.j()) / 2.0f, ((pm.M(24.0f) * 0.0f) + (getHeight() / 2.0f)) - (pm.M(7.0f) * e), 1.0f, -1, canvas);
        }
        if (this.b != null) {
            canvas.save();
            canvas.scale(e, e, getWidth() / 2.0f, (getHeight() / 2.0f) + pm.M(11.0f));
            ore oreVar2 = this.b;
            oreVar2.p = getWidth() - pm.M(14.0f);
            float M = 0.0f * pm.M(24.0f);
            oreVar2.c((getWidth() - this.b.j()) / 2.0f, pm.M(11.0f) + M + (getHeight() / 2.0f), 1.0f, ave.q1(0.75f, -1), canvas);
            canvas.restore();
        }
        int width = getWidth();
        int height2 = getHeight();
        rq9 rq9Var = this.e;
        rq9Var.setBounds(0, 0, width, height2);
        rq9Var.draw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int action = motionEvent.getAction();
        rq9 rq9Var = this.e;
        if (action == 0) {
            rq9Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            rq9Var.setState(new int[]{16842910, 16842919});
            z = true;
        } else {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                rq9Var.setState(StateSet.NOTHING);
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
