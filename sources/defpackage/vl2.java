package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
public abstract class vl2 extends LinearLayout {
    public final Paint a;
    public final Paint b;
    public float c;
    public boolean d;
    public boolean e;
    public jm2[] f;

    public vl2(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        setOrientation(0);
    }

    public abstract void a();

    public final void b(int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vl2.b(int, int):void");
    }

    public final void c(String str, boolean z) {
        if (this.f != null) {
            int i = 0;
            if (z) {
                int i2 = 0;
                while (true) {
                    jm2[] jm2VarArr = this.f;
                    if (i2 >= jm2VarArr.length) {
                        break;
                    } else if (jm2VarArr[i2].isFocused()) {
                        i = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            for (int i3 = i; i3 < Math.min(this.f.length, str.length() + i); i3++) {
                this.f[i3].setText(Character.toString(str.charAt(i3 - i)));
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof jm2) {
                jm2 jm2Var = (jm2) childAt;
                if (!this.e) {
                    if (childAt.isFocused()) {
                        jm2Var.C(1.0f);
                    } else if (!childAt.isFocused()) {
                        jm2Var.C(0.0f);
                    }
                }
                float successProgress = jm2Var.getSuccessProgress();
                int f = qo2.f(successProgress, qo2.f(jm2Var.getErrorProgress(), qo2.f(jm2Var.getFocusedProgress(), svb.x0(null, svb.k6, false), svb.x0(null, svb.l6, false)), svb.x0(null, svb.q7, false)), svb.x0(null, svb.i7, false));
                Paint paint = this.a;
                paint.setColor(f);
                RectF rectF = ul.P;
                rectF.set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                float f2 = this.c;
                rectF.inset(f2, f2);
                if (successProgress != 0.0f) {
                    float f3 = -Math.max(0.0f, (jm2Var.getSuccessScaleProgress() - 1.0f) * this.c);
                    rectF.inset(f3, f3);
                }
                canvas.drawRoundRect(rectF, ul.M(4.0f), ul.M(4.0f), paint);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view instanceof jm2) {
            jm2 jm2Var = (jm2) view;
            canvas.save();
            float f = jm2Var.W1;
            RectF rectF = ul.P;
            rectF.set(view.getX(), view.getY(), view.getX() + view.getMeasuredWidth(), view.getY() + view.getMeasuredHeight());
            float f2 = this.c;
            rectF.inset(f2, f2);
            canvas.clipRect(rectF);
            if (jm2Var.Y1) {
                float f3 = (f * 0.5f) + 0.5f;
                view.setAlpha(f);
                canvas.scale(f3, f3, (jm2Var.getMeasuredWidth() / 2.0f) + jm2Var.getX(), (jm2Var.getMeasuredHeight() / 2.0f) + jm2Var.getY());
            } else {
                view.setAlpha(1.0f);
                canvas.translate(0.0f, (1.0f - f) * view.getMeasuredHeight());
            }
            super.drawChild(canvas, view, j);
            canvas.restore();
            float f4 = jm2Var.X1;
            if (f4 < 1.0f) {
                canvas.save();
                float f5 = 1.0f - f4;
                float f6 = (f5 * 0.5f) + 0.5f;
                canvas.scale(f6, f6, (jm2Var.getMeasuredWidth() / 2.0f) + jm2Var.getX(), (jm2Var.getMeasuredHeight() / 2.0f) + jm2Var.getY());
                Paint paint = this.b;
                paint.setAlpha((int) (f5 * 255.0f));
                canvas.drawBitmap(jm2Var.Z1, jm2Var.getX(), jm2Var.getY(), paint);
                canvas.restore();
                return true;
            }
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public String getCode() {
        if (this.f == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            jm2[] jm2VarArr = this.f;
            if (i < jm2VarArr.length) {
                sb.append(ud8.i(jm2VarArr[i].getText().toString(), false));
                i++;
            } else {
                return sb.toString();
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        float M = ul.M(1.5f);
        this.c = M;
        this.a.setStrokeWidth(M);
    }

    public void setCode(String str) {
        this.f[0].setText(str);
    }

    public void setText(String str) {
        c(str, false);
    }
}
