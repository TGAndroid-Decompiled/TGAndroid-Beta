package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
public abstract class lm2 extends LinearLayout {
    public final Paint a;
    public final Paint b;
    public float c;
    public boolean d;
    public boolean e;
    public zm2[] f;

    public lm2(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        setOrientation(0);
    }

    public abstract void a();

    public final void b(int r13, int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lm2.b(int, int):void");
    }

    public final void c(String str, boolean z) {
        if (this.f != null) {
            int i = 0;
            if (z) {
                int i2 = 0;
                while (true) {
                    zm2[] zm2VarArr = this.f;
                    if (i2 >= zm2VarArr.length) {
                        break;
                    } else if (zm2VarArr[i2].isFocused()) {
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
            if (childAt instanceof zm2) {
                zm2 zm2Var = (zm2) childAt;
                if (!this.e) {
                    if (childAt.isFocused()) {
                        zm2Var.C(1.0f);
                    } else if (!childAt.isFocused()) {
                        zm2Var.C(0.0f);
                    }
                }
                float successProgress = zm2Var.getSuccessProgress();
                int f = hp2.f(successProgress, hp2.f(zm2Var.getErrorProgress(), hp2.f(zm2Var.getFocusedProgress(), gyb.v0(null, gyb.e6, false), gyb.v0(null, gyb.f6, false)), gyb.v0(null, gyb.k7, false)), gyb.v0(null, gyb.c7, false));
                Paint paint = this.a;
                paint.setColor(f);
                RectF rectF = bm.P;
                rectF.set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                float f2 = this.c;
                rectF.inset(f2, f2);
                if (successProgress != 0.0f) {
                    float f3 = -Math.max(0.0f, (zm2Var.getSuccessScaleProgress() - 1.0f) * this.c);
                    rectF.inset(f3, f3);
                }
                canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view instanceof zm2) {
            zm2 zm2Var = (zm2) view;
            canvas.save();
            float f = zm2Var.W1;
            RectF rectF = bm.P;
            rectF.set(view.getX(), view.getY(), view.getX() + view.getMeasuredWidth(), view.getY() + view.getMeasuredHeight());
            float f2 = this.c;
            rectF.inset(f2, f2);
            canvas.clipRect(rectF);
            if (zm2Var.Y1) {
                float f3 = (f * 0.5f) + 0.5f;
                view.setAlpha(f);
                canvas.scale(f3, f3, (zm2Var.getMeasuredWidth() / 2.0f) + zm2Var.getX(), (zm2Var.getMeasuredHeight() / 2.0f) + zm2Var.getY());
            } else {
                view.setAlpha(1.0f);
                canvas.translate(0.0f, (1.0f - f) * view.getMeasuredHeight());
            }
            super.drawChild(canvas, view, j);
            canvas.restore();
            float f4 = zm2Var.X1;
            if (f4 < 1.0f) {
                canvas.save();
                float f5 = 1.0f - f4;
                float f6 = (f5 * 0.5f) + 0.5f;
                canvas.scale(f6, f6, (zm2Var.getMeasuredWidth() / 2.0f) + zm2Var.getX(), (zm2Var.getMeasuredHeight() / 2.0f) + zm2Var.getY());
                Paint paint = this.b;
                paint.setAlpha((int) (f5 * 255.0f));
                canvas.drawBitmap(zm2Var.Z1, zm2Var.getX(), zm2Var.getY(), paint);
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
            zm2[] zm2VarArr = this.f;
            if (i < zm2VarArr.length) {
                sb.append(yf8.i(zm2VarArr[i].getText().toString(), false));
                i++;
            } else {
                return sb.toString();
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        float M = bm.M(1.5f);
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
