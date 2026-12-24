package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
public final class t0d extends in5 {
    public final byte l1 = 1;
    public final Object m1;
    public final Object n1;

    public t0d(Activity activity) {
        super(activity, 3);
        int i;
        int i2;
        this.m1 = new cd9[2];
        this.n1 = new int[2];
        q(true);
        this.L = Layout.Alignment.ALIGN_NORMAL;
        this.d = 3200L;
        this.U = true;
        this.e = true;
        n(8.0f, 6.0f, 10.0f, 6.0f);
        this.v0 = 0.0f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i3 = 0; i3 < 2; i3++) {
            cd9[] cd9VarArr = (cd9[]) this.m1;
            if (i3 == 0) {
                i = 2131624290;
            } else {
                i = 2131624289;
            }
            cd9VarArr[i3] = new cd9(i, bm.M(24.0f), bm.M(24.0f));
            ((cd9[]) this.m1)[i3].setCallback(this);
            if (i3 > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "x");
            spannableStringBuilder.setSpan(new ej2(((cd9[]) this.m1)[i3]), length, spannableStringBuilder.length(), 33);
            if (i3 == 0) {
                i2 = 2131748970;
            } else {
                i2 = 2131748971;
            }
            spannableStringBuilder.append((CharSequence) wi6.M0(i2, null));
        }
        u(spannableStringBuilder);
    }

    @Override
    public final void c(Canvas canvas, float f) {
        switch (this.l1) {
            case 0:
                Paint paint = (Paint) this.m1;
                dxc dxcVar = (dxc) this.n1;
                paint.setShader(dxcVar.b().getShader());
                canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (Math.min(this.G.getAlpha(), dxcVar.b().getAlpha()) * f), 31);
                canvas.drawPath(this.F0, paint);
                if (dxcVar.e) {
                    paint.setShader(((Paint) dxcVar.d.a).getShader());
                    canvas.drawPath(this.F0, paint);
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
        switch (this.l1) {
            case 0:
                ((dxc) this.n1).d(getX(), getY());
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.l1) {
            case 1:
                cd9[] cd9VarArr = (cd9[]) this.m1;
                if ((cd9VarArr != null && (drawable == cd9VarArr[0] || drawable == cd9VarArr[1])) || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public t0d(Activity activity, int i, dxc dxcVar, boolean z) {
        super(activity, i);
        Paint paint = new Paint(1);
        this.m1 = paint;
        this.n1 = dxcVar;
        dxcVar.a(this);
        paint.setPathEffect(new CornerPathEffect(this.w));
        if (z) {
            j(true);
        }
    }
}
