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
public final class jtb extends View {
    public qnb a;
    public qnb b;
    public boolean c;
    public final mn d;
    public final hg0 e;
    public final ColorMatrixColorFilter f;
    public final Paint h;
    public final Paint n;
    public final stb r;

    public jtb(stb stbVar, Context context) {
        super(context);
        this.r = stbVar;
        this.d = new mn(this, 0L, 350L, r53.h);
        hg0 Y = brb.Y(285212671, 8, 8);
        this.e = Y;
        this.h = new Paint(1);
        this.n = new Paint(1);
        Y.setCallback(this);
        ColorMatrix colorMatrix = new ColorMatrix();
        hm.i(colorMatrix, 0.35f);
        hm.l2(colorMatrix, 0.9f);
        this.f = new ColorMatrixColorFilter(colorMatrix);
    }

    public final CharSequence a() {
        qnb qnbVar = this.a;
        if (qnbVar != null) {
            return qnbVar.i();
        }
        return null;
    }

    public final void b(SpannableStringBuilder spannableStringBuilder, boolean z) {
        boolean z2;
        if (spannableStringBuilder != null) {
            this.b = new qnb(spannableStringBuilder, 12.0f, null);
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
        this.a = new qnb(charSequence, 14.0f, hm.o());
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float height = getHeight() / 2.0f;
        RectF rectF = hm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        stb stbVar = this.r;
        itb itbVar = stbVar.z0;
        tsb tsbVar = stbVar.a;
        brb.s(this, itbVar, tsbVar);
        Paint d = tsbVar.d("paintChatActionBackground");
        ColorFilter colorFilter = d.getColorFilter();
        d.setColorFilter(this.f);
        canvas.drawRoundRect(rectF, height, height, d);
        d.setColorFilter(colorFilter);
        if (stbVar.O1) {
            float f = stbVar.p1;
            if (f > 0.0f) {
                int p = co2.p(-16777216, (int) (f * 255.0f * stbVar.q1));
                Paint paint = this.n;
                paint.setColor(p);
                canvas.drawRoundRect(rectF, height, height, paint);
            }
        }
        Paint paint2 = this.h;
        paint2.setColor(520093695);
        canvas.drawRoundRect(rectF, height, height, paint2);
        float d2 = this.d.d(this.c);
        qnb qnbVar = this.a;
        if (qnbVar != null) {
            qnbVar.p = getWidth() - hm.L(14.0f);
            qnbVar.c((getWidth() - this.a.j()) / 2.0f, ((hm.L(24.0f) * 0.0f) + (getHeight() / 2.0f)) - (hm.L(7.0f) * d2), 1.0f, -1, canvas);
        }
        if (this.b != null) {
            canvas.save();
            canvas.scale(d2, d2, getWidth() / 2.0f, (getHeight() / 2.0f) + hm.L(11.0f));
            qnb qnbVar2 = this.b;
            qnbVar2.p = getWidth() - hm.L(14.0f);
            float L = 0.0f * hm.L(24.0f);
            qnbVar2.c((getWidth() - this.b.j()) / 2.0f, hm.L(11.0f) + L + (getHeight() / 2.0f), 1.0f, brb.p1(0.75f, -1), canvas);
            canvas.restore();
        }
        int width = getWidth();
        int height2 = getHeight();
        hg0 hg0Var = this.e;
        hg0Var.setBounds(0, 0, width, height2);
        hg0Var.draw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int action = motionEvent.getAction();
        hg0 hg0Var = this.e;
        if (action == 0) {
            hg0Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            hg0Var.setState(new int[]{16842910, 16842919});
            z = true;
        } else {
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                hg0Var.setState(StateSet.NOTHING);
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
