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
public final class uyb extends View {
    public dtb a;
    public dtb b;
    public boolean c;
    public final gn d;
    public final pg0 e;
    public final ColorMatrixColorFilter f;
    public final Paint h;
    public final Paint n;
    public final dzb r;

    public uyb(dzb dzbVar, Context context) {
        super(context);
        this.r = dzbVar;
        this.d = new gn(this, 0L, 350L, t63.h);
        pg0 Y = nwb.Y(285212671, 8, 8);
        this.e = Y;
        this.h = new Paint(1);
        this.n = new Paint(1);
        Y.setCallback(this);
        ColorMatrix colorMatrix = new ColorMatrix();
        bm.i(colorMatrix, 0.35f);
        bm.o2(colorMatrix, 0.9f);
        this.f = new ColorMatrixColorFilter(colorMatrix);
    }

    public final CharSequence a() {
        dtb dtbVar = this.a;
        if (dtbVar != null) {
            return dtbVar.i();
        }
        return null;
    }

    public final void b(SpannableStringBuilder spannableStringBuilder, boolean z) {
        boolean z2;
        if (spannableStringBuilder != null) {
            this.b = new dtb(spannableStringBuilder, 12.0f, null);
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
        this.a = new dtb(charSequence, 14.0f, bm.o());
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float height = getHeight() / 2.0f;
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        dzb dzbVar = this.r;
        tyb tybVar = dzbVar.z0;
        eyb eybVar = dzbVar.a;
        nwb.s(this, tybVar, eybVar);
        Paint e = eybVar.e("paintChatActionBackground");
        ColorFilter colorFilter = e.getColorFilter();
        e.setColorFilter(this.f);
        canvas.drawRoundRect(rectF, height, height, e);
        e.setColorFilter(colorFilter);
        if (dzbVar.O1) {
            float f = dzbVar.p1;
            if (f > 0.0f) {
                int o = vo2.o(-16777216, (int) (f * 255.0f * dzbVar.q1));
                Paint paint = this.n;
                paint.setColor(o);
                canvas.drawRoundRect(rectF, height, height, paint);
            }
        }
        Paint paint2 = this.h;
        paint2.setColor(520093695);
        canvas.drawRoundRect(rectF, height, height, paint2);
        float d = this.d.d(this.c);
        dtb dtbVar = this.a;
        if (dtbVar != null) {
            dtbVar.p = getWidth() - bm.M(14.0f);
            dtbVar.c((getWidth() - this.a.j()) / 2.0f, ((bm.M(24.0f) * 0.0f) + (getHeight() / 2.0f)) - (bm.M(7.0f) * d), 1.0f, -1, canvas);
        }
        if (this.b != null) {
            canvas.save();
            canvas.scale(d, d, getWidth() / 2.0f, (getHeight() / 2.0f) + bm.M(11.0f));
            dtb dtbVar2 = this.b;
            dtbVar2.p = getWidth() - bm.M(14.0f);
            float M = 0.0f * bm.M(24.0f);
            dtbVar2.c((getWidth() - this.b.j()) / 2.0f, bm.M(11.0f) + M + (getHeight() / 2.0f), 1.0f, nwb.r1(0.75f, -1), canvas);
            canvas.restore();
        }
        int width = getWidth();
        int height2 = getHeight();
        pg0 pg0Var = this.e;
        pg0Var.setBounds(0, 0, width, height2);
        pg0Var.draw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int action = motionEvent.getAction();
        pg0 pg0Var = this.e;
        if (action == 0) {
            pg0Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            pg0Var.setState(new int[]{16842910, 16842919});
            z = true;
        } else {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                pg0Var.setState(StateSet.NOTHING);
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
