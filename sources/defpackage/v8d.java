package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
public final class v8d extends ss5 {
    public final byte o1 = 1;
    public final Object p1;
    public final Object q1;

    public v8d(Activity activity) {
        super(activity, 3);
        int i;
        int i2;
        this.p1 = new vi9[2];
        this.q1 = new int[2];
        r(true);
        this.O = Layout.Alignment.ALIGN_NORMAL;
        this.d = 3200L;
        this.a0 = true;
        this.e = true;
        o(8.0f, 6.0f, 10.0f, 6.0f);
        this.y0 = 0.0f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i3 = 0; i3 < 2; i3++) {
            vi9[] vi9VarArr = (vi9[]) this.p1;
            if (i3 == 0) {
                i = 2131624303;
            } else {
                i = 2131624302;
            }
            vi9VarArr[i3] = new vi9(i, cn.M(24.0f), cn.M(24.0f));
            ((vi9[]) this.p1)[i3].setCallback(this);
            if (i3 > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "x");
            spannableStringBuilder.setSpan(new il2(((vi9[]) this.p1)[i3]), length, spannableStringBuilder.length(), 33);
            if (i3 == 0) {
                i2 = 2131748940;
            } else {
                i2 = 2131748941;
            }
            spannableStringBuilder.append((CharSequence) uo6.M0(i2, null));
        }
        v(spannableStringBuilder);
    }

    @Override
    public final void c(Canvas canvas, float f) {
        switch (this.o1) {
            case 0:
                Paint paint = (Paint) this.p1;
                d5d d5dVar = (d5d) this.q1;
                paint.setShader(d5dVar.b().getShader());
                canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (Math.min(this.J.getAlpha(), d5dVar.b().getAlpha()) * f), 31);
                canvas.drawPath(this.I0, paint);
                if (d5dVar.e) {
                    paint.setShader(((Paint) d5dVar.d.a).getShader());
                    canvas.drawPath(this.I0, paint);
                }
                canvas.restore();
                return;
            default:
                super.c(canvas, f);
                return;
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.o1) {
            case 0:
                ((d5d) this.q1).d(getX(), getY());
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.o1) {
            case 1:
                vi9[] vi9VarArr = (vi9[]) this.p1;
                if ((vi9VarArr != null && (drawable == vi9VarArr[0] || drawable == vi9VarArr[1])) || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public v8d(Activity activity, int i, d5d d5dVar, boolean z) {
        super(activity, i);
        Paint paint = new Paint(1);
        this.p1 = paint;
        this.q1 = d5dVar;
        d5dVar.a(this);
        paint.setPathEffect(new CornerPathEffect(this.w));
        if (z) {
            j(true);
        }
    }
}
