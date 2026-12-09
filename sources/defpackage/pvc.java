package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
public final class pvc extends yl5 {
    public final byte l1 = 1;
    public final Object m1;
    public final Object n1;

    public pvc(Activity activity) {
        super(activity, 3);
        int i;
        int i2;
        this.m1 = new ia9[2];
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
            ia9[] ia9VarArr = (ia9[]) this.m1;
            if (i3 == 0) {
                i = 2131624289;
            } else {
                i = 2131624288;
            }
            ia9VarArr[i3] = new ia9(i, bm.M(24.0f), bm.M(24.0f));
            ((ia9[]) this.m1)[i3].setCallback(this);
            if (i3 > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "x");
            spannableStringBuilder.setSpan(new si2(((ia9[]) this.m1)[i3]), length, spannableStringBuilder.length(), 33);
            if (i3 == 0) {
                i2 = 2131749036;
            } else {
                i2 = 2131749037;
            }
            spannableStringBuilder.append((CharSequence) kh6.M0(i2, null));
        }
        u(spannableStringBuilder);
    }

    @Override
    public final void c(Canvas canvas, float f) {
        switch (this.l1) {
            case 0:
                Paint paint = (Paint) this.m1;
                bsc bscVar = (bsc) this.n1;
                paint.setShader(bscVar.b().getShader());
                canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (Math.min(this.G.getAlpha(), bscVar.b().getAlpha()) * f), 31);
                canvas.drawPath(this.F0, paint);
                if (bscVar.e) {
                    paint.setShader(((Paint) bscVar.d.a).getShader());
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
                ((bsc) this.n1).d(getX(), getY());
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
                ia9[] ia9VarArr = (ia9[]) this.m1;
                if ((ia9VarArr != null && (drawable == ia9VarArr[0] || drawable == ia9VarArr[1])) || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public pvc(Activity activity, int i, bsc bscVar, boolean z) {
        super(activity, i);
        Paint paint = new Paint(1);
        this.m1 = paint;
        this.n1 = bscVar;
        bscVar.a(this);
        paint.setPathEffect(new CornerPathEffect(this.w));
        if (z) {
            j(true);
        }
    }
}
