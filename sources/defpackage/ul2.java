package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.LinearLayout;
public abstract class ul2 extends LinearLayout {
    public final Paint a;
    public final Paint b;
    public float c;
    public boolean d;
    public boolean e;
    public hm2[] f;

    public ul2(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        setOrientation(0);
    }

    public abstract void a();

    public final void b(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        hm2[] hm2VarArr = this.f;
        int i7 = 0;
        if (hm2VarArr != null) {
            if (hm2VarArr.length != i) {
                for (hm2 hm2Var : hm2VarArr) {
                    removeView(hm2Var);
                }
            } else {
                while (true) {
                    hm2[] hm2VarArr2 = this.f;
                    if (i7 < hm2VarArr2.length) {
                        hm2VarArr2[i7].setText("");
                        i7++;
                    } else {
                        return;
                    }
                }
            }
        }
        this.f = new hm2[i];
        for (int i8 = 0; i8 < i; i8++) {
            this.f[i8] = new sl2(this, getContext(), i8, i);
            this.f[i8].setImeOptions(268435461);
            this.f[i8].setTextSize(1, 20.0f);
            this.f[i8].setMaxLines(1);
            this.f[i8].setTypeface(nm.o());
            this.f[i8].setPadding(0, 0, 0, 0);
            this.f[i8].setGravity(17);
            hm2[] hm2VarArr3 = this.f;
            if (i2 == 3) {
                hm2VarArr3[i8].setEnabled(false);
                this.f[i8].setInputType(0);
                this.f[i8].setVisibility(8);
            } else {
                hm2VarArr3[i8].setInputType(3);
            }
            if (i2 == 10) {
                i5 = 42;
                i4 = 47;
                i3 = 10;
            } else if (i2 == 11) {
                i3 = 5;
                i5 = 28;
                i4 = 34;
            } else {
                i3 = 7;
                i4 = 42;
                i5 = 34;
            }
            hm2 hm2Var2 = this.f[i8];
            if (i8 != i - 1) {
                i6 = i3;
            } else {
                i6 = 0;
            }
            addView(hm2Var2, nqh.t(i5, i4, 1, 0, 0, i6, 0));
            this.f[i8].addTextChangedListener(new tl2(this, i8, i));
            this.f[i8].setOnEditorActionListener(new s6(this, (byte) 10));
        }
    }

    public final void c(String str, boolean z) {
        if (this.f != null) {
            int i = 0;
            if (z) {
                int i2 = 0;
                while (true) {
                    hm2[] hm2VarArr = this.f;
                    if (i2 >= hm2VarArr.length) {
                        break;
                    } else if (hm2VarArr[i2].isFocused()) {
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
            if (childAt instanceof hm2) {
                hm2 hm2Var = (hm2) childAt;
                if (!this.e) {
                    if (childAt.isFocused()) {
                        hm2Var.C(1.0f);
                    } else if (!childAt.isFocused()) {
                        hm2Var.C(0.0f);
                    }
                }
                float successProgress = hm2Var.getSuccessProgress();
                int f = ro2.f(successProgress, ro2.f(hm2Var.getErrorProgress(), ro2.f(hm2Var.getFocusedProgress(), aje.v0(null, aje.e6, false), aje.v0(null, aje.f6, false)), aje.v0(null, aje.k7, false)), aje.v0(null, aje.c7, false));
                Paint paint = this.a;
                paint.setColor(f);
                RectF rectF = nm.P;
                rectF.set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                float f2 = this.c;
                rectF.inset(f2, f2);
                if (successProgress != 0.0f) {
                    float f3 = -Math.max(0.0f, (hm2Var.getSuccessScaleProgress() - 1.0f) * this.c);
                    rectF.inset(f3, f3);
                }
                canvas.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view instanceof hm2) {
            hm2 hm2Var = (hm2) view;
            canvas.save();
            float f = hm2Var.Z1;
            RectF rectF = nm.P;
            rectF.set(view.getX(), view.getY(), view.getX() + view.getMeasuredWidth(), view.getY() + view.getMeasuredHeight());
            float f2 = this.c;
            rectF.inset(f2, f2);
            canvas.clipRect(rectF);
            if (hm2Var.b2) {
                float f3 = (f * 0.5f) + 0.5f;
                view.setAlpha(f);
                canvas.scale(f3, f3, (hm2Var.getMeasuredWidth() / 2.0f) + hm2Var.getX(), (hm2Var.getMeasuredHeight() / 2.0f) + hm2Var.getY());
            } else {
                view.setAlpha(1.0f);
                canvas.translate(0.0f, (1.0f - f) * view.getMeasuredHeight());
            }
            super.drawChild(canvas, view, j);
            canvas.restore();
            float f4 = hm2Var.a2;
            if (f4 < 1.0f) {
                canvas.save();
                float f5 = 1.0f - f4;
                float f6 = (f5 * 0.5f) + 0.5f;
                canvas.scale(f6, f6, (hm2Var.getMeasuredWidth() / 2.0f) + hm2Var.getX(), (hm2Var.getMeasuredHeight() / 2.0f) + hm2Var.getY());
                Paint paint = this.b;
                paint.setAlpha((int) (f5 * 255.0f));
                canvas.drawBitmap(hm2Var.c2, hm2Var.getX(), hm2Var.getY(), paint);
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
            hm2[] hm2VarArr = this.f;
            if (i < hm2VarArr.length) {
                sb.append(sf8.i(hm2VarArr[i].getText().toString(), false));
                i++;
            } else {
                return sb.toString();
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        float M = nm.M(1.5f);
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
