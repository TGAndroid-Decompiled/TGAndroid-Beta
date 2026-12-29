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
public final class goe extends View {
    public mie a;
    public mie b;
    public boolean c;
    public final sn d;
    public final qw9 e;
    public final Paint f;
    public final Paint h;
    public final Paint n;
    public final xia r;
    public final ooe s;

    public goe(ooe ooeVar, Context context) {
        super(context);
        this.s = ooeVar;
        this.d = new sn(this, 0L, 350L, i63.h);
        qw9 W = yle.W(285212671, 8, 8);
        this.e = W;
        Paint paint = new Paint(3);
        this.f = paint;
        this.h = new Paint(1);
        this.n = new Paint(1);
        this.r = new xia(ooeVar.a);
        W.setCallback(this);
        ColorMatrix colorMatrix = new ColorMatrix();
        nm.i(colorMatrix, 0.35f);
        nm.p2(colorMatrix, 0.9f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public final CharSequence a() {
        mie mieVar = this.a;
        if (mieVar != null) {
            return mieVar.i();
        }
        return null;
    }

    public final void b(SpannableStringBuilder spannableStringBuilder, boolean z) {
        boolean z2;
        if (spannableStringBuilder != null) {
            this.b = new mie(spannableStringBuilder, 12.0f, null);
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
        this.a = new mie(charSequence, 14.0f, nm.o());
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float height = getHeight() / 2.0f;
        RectF rectF = nm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        ooe ooeVar = this.s;
        foe foeVar = ooeVar.C0;
        xia xiaVar = this.r;
        yle.H1(this, foeVar, xiaVar);
        Paint paint = this.f;
        xiaVar.a(paint, 1.0f);
        canvas.drawRoundRect(rectF, height, height, paint);
        if (ooeVar.R1) {
            float f = ooeVar.s1;
            if (f > 0.0f) {
                int p = so2.p(-16777216, (int) (f * 255.0f * ooeVar.t1));
                Paint paint2 = this.n;
                paint2.setColor(p);
                canvas.drawRoundRect(rectF, height, height, paint2);
            }
        }
        Paint paint3 = this.h;
        paint3.setColor(520093695);
        canvas.drawRoundRect(rectF, height, height, paint3);
        float e = this.d.e(this.c);
        mie mieVar = this.a;
        if (mieVar != null) {
            mieVar.p = getWidth() - nm.M(14.0f);
            mieVar.c((getWidth() - this.a.j()) / 2.0f, ((nm.M(24.0f) * 0.0f) + (getHeight() / 2.0f)) - (nm.M(7.0f) * e), 1.0f, -1, canvas);
        }
        if (this.b != null) {
            canvas.save();
            canvas.scale(e, e, getWidth() / 2.0f, (getHeight() / 2.0f) + nm.M(11.0f));
            mie mieVar2 = this.b;
            mieVar2.p = getWidth() - nm.M(14.0f);
            float M = 0.0f * nm.M(24.0f);
            mieVar2.c((getWidth() - this.b.j()) / 2.0f, nm.M(11.0f) + M + (getHeight() / 2.0f), 1.0f, yle.q1(0.75f, -1), canvas);
            canvas.restore();
        }
        int width = getWidth();
        int height2 = getHeight();
        qw9 qw9Var = this.e;
        qw9Var.setBounds(0, 0, width, height2);
        qw9Var.draw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int action = motionEvent.getAction();
        qw9 qw9Var = this.e;
        if (action == 0) {
            qw9Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            qw9Var.setState(new int[]{16842910, 16842919});
            z = true;
        } else {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                qw9Var.setState(StateSet.NOTHING);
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
