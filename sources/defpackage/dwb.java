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
public final class dwb extends View {
    public nqb a;
    public nqb b;
    public boolean c;
    public final um d;
    public final fg0 e;
    public final ColorMatrixColorFilter f;
    public final Paint h;
    public final Paint n;
    public final mwb r;

    public dwb(mwb mwbVar, Context context) {
        super(context);
        this.r = mwbVar;
        this.d = new um(this, 0L, 350L, k63.h);
        fg0 Y = wtb.Y(285212671, 8, 8);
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
        nqb nqbVar = this.a;
        if (nqbVar != null) {
            return nqbVar.i();
        }
        return null;
    }

    public final void b(SpannableStringBuilder spannableStringBuilder, boolean z) {
        boolean z2;
        if (spannableStringBuilder != null) {
            this.b = new nqb(spannableStringBuilder, 12.0f, null);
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
        this.a = new nqb(charSequence, 14.0f, pl.o());
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float height = getHeight() / 2.0f;
        RectF rectF = pl.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        mwb mwbVar = this.r;
        cwb cwbVar = mwbVar.z0;
        nvb nvbVar = mwbVar.a;
        wtb.s(this, cwbVar, nvbVar);
        Paint e = nvbVar.e("paintChatActionBackground");
        ColorFilter colorFilter = e.getColorFilter();
        e.setColorFilter(this.f);
        canvas.drawRoundRect(rectF, height, height, e);
        e.setColorFilter(colorFilter);
        if (mwbVar.O1) {
            float f = mwbVar.p1;
            if (f > 0.0f) {
                int o = mo2.o(-16777216, (int) (f * 255.0f * mwbVar.q1));
                Paint paint = this.n;
                paint.setColor(o);
                canvas.drawRoundRect(rectF, height, height, paint);
            }
        }
        Paint paint2 = this.h;
        paint2.setColor(520093695);
        canvas.drawRoundRect(rectF, height, height, paint2);
        float d = this.d.d(this.c);
        nqb nqbVar = this.a;
        if (nqbVar != null) {
            nqbVar.p = getWidth() - pl.M(14.0f);
            nqbVar.c((getWidth() - this.a.j()) / 2.0f, ((pl.M(24.0f) * 0.0f) + (getHeight() / 2.0f)) - (pl.M(7.0f) * d), 1.0f, -1, canvas);
        }
        if (this.b != null) {
            canvas.save();
            canvas.scale(d, d, getWidth() / 2.0f, (getHeight() / 2.0f) + pl.M(11.0f));
            nqb nqbVar2 = this.b;
            nqbVar2.p = getWidth() - pl.M(14.0f);
            float M = 0.0f * pl.M(24.0f);
            nqbVar2.c((getWidth() - this.b.j()) / 2.0f, pl.M(11.0f) + M + (getHeight() / 2.0f), 1.0f, wtb.p1(0.75f, -1), canvas);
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
