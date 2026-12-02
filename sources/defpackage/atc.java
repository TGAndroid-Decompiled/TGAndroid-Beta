package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
public final class atc extends fk5 {
    public final byte X0 = 1;
    public final Object Y0;
    public final Object Z0;

    public atc(Activity activity) {
        super(activity, 3);
        int i;
        int i2;
        this.Y0 = new l79[2];
        this.Z0 = new int[2];
        q(true);
        this.L = Layout.Alignment.ALIGN_NORMAL;
        this.d = 3200L;
        this.U = true;
        this.e = true;
        n(8.0f, 6.0f, 10.0f, 6.0f);
        this.v0 = 0.0f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i3 = 0; i3 < 2; i3++) {
            l79[] l79VarArr = (l79[]) this.Y0;
            if (i3 == 0) {
                i = 2131624288;
            } else {
                i = 2131624287;
            }
            l79VarArr[i3] = new l79(i, ol.M(24.0f), ol.M(24.0f));
            ((l79[]) this.Y0)[i3].setCallback(this);
            if (i3 > 0) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "x");
            spannableStringBuilder.setSpan(new ji2(((l79[]) this.Y0)[i3]), length, spannableStringBuilder.length(), 33);
            if (i3 == 0) {
                i2 = 2131749044;
            } else {
                i2 = 2131749045;
            }
            spannableStringBuilder.append((CharSequence) pf6.M0(i2, null));
        }
        u(spannableStringBuilder);
    }

    @Override
    public final void c(Canvas canvas, float f) {
        switch (this.X0) {
            case 0:
                Paint paint = (Paint) this.Y0;
                mpc mpcVar = (mpc) this.Z0;
                paint.setShader(mpcVar.b().getShader());
                canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), (int) (Math.min(this.G.getAlpha(), mpcVar.b().getAlpha()) * f), 31);
                canvas.drawPath(this.F0, paint);
                if (mpcVar.e) {
                    paint.setShader(((Paint) mpcVar.d.a).getShader());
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
        switch (this.X0) {
            case 0:
                ((mpc) this.Z0).d(getX(), getY());
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.X0) {
            case 1:
                l79[] l79VarArr = (l79[]) this.Y0;
                if ((l79VarArr != null && (drawable == l79VarArr[0] || drawable == l79VarArr[1])) || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            default:
                return super.verifyDrawable(drawable);
        }
    }

    public atc(Activity activity, int i, mpc mpcVar, boolean z) {
        super(activity, i);
        Paint paint = new Paint(1);
        this.Y0 = paint;
        this.Z0 = mpcVar;
        mpcVar.a(this);
        paint.setPathEffect(new CornerPathEffect(this.w));
        if (z) {
            j(true);
        }
    }
}
