package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class qtb extends View {
    public int a;
    public int b;
    public final Matrix c;
    public final Paint[] d;
    public final go e;
    public boolean f;
    public int h;
    public final Drawable[] n;
    public final float[] r;
    public boolean s;
    public final Paint w;
    private final Path x;
    public final p71 y;

    public qtb(Context context) {
        super(context);
        this.c = new Matrix();
        this.d = r0;
        this.e = new go(this, 0L, 260L, d93.h);
        this.n = new Drawable[2];
        this.r = new float[2];
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new Path();
        this.y = new p71(this, 0.6f, 5.0f);
        Paint[] paintArr = {new Paint(1), new Paint(1)};
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setColor(-1);
    }

    public final void a(boolean z, mpb mpbVar, boolean z2) {
        ntb ntbVar;
        this.s = z;
        this.f = true;
        int i = 0;
        if (mpbVar != null && (ntbVar = mpbVar.c.E0) != null) {
            int i2 = ntbVar.a;
            go goVar = this.e;
            if (i2 == 1) {
                c(15.0f, 2131232401);
                d(-7808710, -13781445);
                goVar.g(z2, !z2);
            } else if (i2 == 2) {
                c(17.33f, 2131232177);
                d(-3905294, -6923014);
                goVar.g(z2, !z2);
            } else if (i2 == 3) {
                c(17.33f, 2131232175);
                d(-18621, -618956);
                goVar.g(z2, !z2);
            } else if (z) {
                c(17.33f, 2131232174);
                d(-15292942, -15630089);
                goVar.g(z2, !z2);
            } else {
                this.f = false;
            }
        } else {
            this.f = false;
        }
        if (!this.f) {
            i = 8;
        }
        setVisibility(i);
        invalidate();
    }

    public final void b(boolean z, TL_stories.StoryItem storyItem, boolean z2) {
        this.s = z;
        this.f = true;
        int i = 0;
        if (storyItem == null) {
            this.f = false;
        } else {
            boolean z3 = storyItem.close_friends;
            go goVar = this.e;
            if (z3) {
                c(15.0f, 2131232401);
                d(-7808710, -13781445);
                goVar.g(z2, true);
            } else if (storyItem.contacts) {
                c(17.33f, 2131232177);
                d(-3905294, -6923014);
                goVar.g(z2, true);
            } else {
                if (!storyItem.selected_contacts) {
                    if (z) {
                        ArrayList<TLRPC.PrivacyRule> arrayList = storyItem.privacy;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            c(17.33f, 2131232174);
                            d(-15292942, -15630089);
                            goVar.g(z2, true);
                        }
                    } else {
                        this.f = false;
                    }
                }
                c(17.33f, 2131232175);
                d(-18621, -618956);
                goVar.g(z2, true);
            }
        }
        if (!this.f) {
            i = 8;
        }
        setVisibility(i);
        invalidate();
    }

    public final void c(float f, int i) {
        if (i == 2131232401) {
            setContentDescription(qo6.M0(2131743982, null));
        } else if (i == 2131232177) {
            setContentDescription(qo6.M0(2131743980, null));
        } else if (i == 2131232175) {
            setContentDescription(qo6.M0(2131743970, null));
        } else if (i == 2131232174) {
            setContentDescription(qo6.M0(2131743978, null));
        }
        Drawable[] drawableArr = this.n;
        Drawable drawable = drawableArr[0];
        drawableArr[1] = drawable;
        float[] fArr = this.r;
        fArr[1] = fArr[0];
        if (drawable != null && i == this.h) {
            return;
        }
        Resources resources = getContext().getResources();
        this.h = i;
        drawableArr[0] = resources.getDrawable(i).mutate();
        drawableArr[0].setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        fArr[0] = an.O(f);
        invalidate();
    }

    public final void d(int i, int i2) {
        Paint[] paintArr = this.d;
        paintArr[1].setShader(paintArr[0].getShader());
        if (this.a == i && this.b == i2) {
            return;
        }
        this.a = i;
        this.b = i2;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, an.M(23.0f), new int[]{i, i2}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        Matrix matrix = this.c;
        matrix.reset();
        matrix.postTranslate(0.0f, an.M(8.0f));
        linearGradient.setLocalMatrix(matrix);
        paintArr[0].setShader(linearGradient);
        invalidate();
    }

    public float getCenterX() {
        int M;
        float width = (getWidth() / 2.0f) + getX();
        if (this.s) {
            M = 0;
        } else {
            M = an.M(14.0f);
        }
        return width + M;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float O;
        float O2;
        float f;
        char c;
        float f2;
        float centerX;
        float centerX2;
        if (!this.f) {
            return;
        }
        if (this.s) {
            O = 0.0f;
        } else {
            O = an.O(7.0f);
        }
        if (this.s) {
            O2 = an.O(43.0f);
        } else {
            O2 = an.O(23.66f);
        }
        float O3 = an.O(23.66f);
        RectF rectF = an.P;
        rectF.set(xr1.x(getWidth(), O2, 2.0f, O), (getHeight() - O3) / 2.0f, kl4.x(getWidth(), O2, 2.0f, O), (getHeight() + O3) / 2.0f);
        float a = this.y.a(0.075f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        float f3 = this.e.f(false, 0.0f);
        int i = (f3 > 0.0f ? 1 : (f3 == 0.0f ? 0 : -1));
        Paint[] paintArr = this.d;
        if (i > 0) {
            paintArr[1].setAlpha(255);
            canvas.drawRoundRect(rectF, an.M(12.0f), an.M(12.0f), paintArr[1]);
        }
        if (f3 < 1.0f) {
            paintArr[0].setAlpha((int) ((1.0f - f3) * 255.0f));
            canvas.drawRoundRect(rectF, an.M(12.0f), an.M(12.0f), paintArr[0]);
        }
        float abs = Math.abs(f3 - 0.5f) + 0.5f;
        Drawable[] drawableArr = this.n;
        Drawable drawable = drawableArr[1];
        float[] fArr = this.r;
        if (drawable != null && f3 > 0.5f) {
            if (this.s) {
                centerX2 = an.O(14.66f) + rectF.left;
            } else {
                centerX2 = rectF.centerX();
            }
            float centerY = rectF.centerY();
            float f4 = (fArr[1] / 2.0f) * abs;
            f = 0.5f;
            c = 0;
            f2 = 12.0f;
            drawableArr[1].setBounds((int) ayb.x(fArr[1], 2.0f, abs, centerX2), (int) (centerY - f4), (int) (f4 + centerX2), (int) w50.B(fArr[1], 2.0f, abs, rectF.centerY()));
            drawableArr[1].draw(canvas);
        } else {
            f = 0.5f;
            c = 0;
            f2 = 12.0f;
        }
        if (drawableArr[c] != null && f3 <= f) {
            if (this.s) {
                centerX = an.O(14.66f) + rectF.left;
            } else {
                centerX = rectF.centerX();
            }
            float centerY2 = rectF.centerY();
            float f5 = (fArr[c] / 2.0f) * abs;
            drawableArr[c].setBounds((int) ayb.x(fArr[c], 2.0f, abs, centerX), (int) (centerY2 - f5), (int) (f5 + centerX), (int) w50.B(fArr[c], 2.0f, abs, rectF.centerY()));
            drawableArr[c].draw(canvas);
        }
        if (this.s) {
            this.x.rewind();
            this.x.moveTo(rectF.right - an.O(15.66f), rectF.centerY() - an.O(1.33f));
            this.x.lineTo(rectF.right - an.O(f2), an.O(2.33f) + rectF.centerY());
            this.x.lineTo(rectF.right - an.O(8.16f), rectF.centerY() - an.O(1.33f));
            float O4 = an.O(1.33f);
            Paint paint = this.w;
            paint.setStrokeWidth(O4);
            canvas.drawPath(this.x, paint);
        }
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(an.M(60.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(40.0f), 1073741824));
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        this.y.c(z);
    }
}
