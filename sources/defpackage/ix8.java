package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ix8 extends View {
    public static final int r = 0;
    public final RectF a;
    public final TextPaint b;
    public final Paint c;
    public final ValueAnimator d;
    public final float[] e;
    public final tz7 f;
    public boolean h;
    public final ProfileActivity n;

    public ix8(ProfileActivity profileActivity, Context context) {
        super(context);
        this.n = profileActivity;
        this.a = new RectF();
        this.e = new float[]{0.0f, 1.0f};
        tz7 adapter = profileActivity.o0.getAdapter();
        this.f = adapter;
        setVisibility(8);
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        textPaint.setColor(-1);
        textPaint.setTypeface(Typeface.SANS_SERIF);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTextSize(pl.O(15.0f));
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setColor(637534208);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.setInterpolator(k63.j);
        ofFloat.addUpdateListener(new mt7(this, (byte) 22));
        ofFloat.addListener(new ai4((byte) 25, this, profileActivity.n1));
        profileActivity.o0.b(new vj2(this, (byte) 1));
        adapter.a.registerObserver(new u63(this, (byte) 2));
    }

    public final void a(boolean z) {
        a aVar;
        int i;
        a aVar2;
        ProfileActivity profileActivity = this.n;
        if (z) {
            hx8 hx8Var = profileActivity.N;
            hx8Var.K = hx8Var.M;
            hx8Var.L = hx8Var.N;
            hx8Var.O = 0.0f;
            hx8Var.P = 1;
        }
        profileActivity.N.invalidate();
        float measureText = this.b.measureText(((String) this.f.d(profileActivity.o0.getCurrentItem())).toString());
        float measuredWidth = getMeasuredWidth() - pl.M(54.0f);
        RectF rectF = this.a;
        rectF.right = measuredWidth;
        rectF.left = measuredWidth - (pl.O(16.0f) + measureText);
        aVar = ((e) profileActivity).actionBar;
        if (aVar != null) {
            aVar2 = ((e) profileActivity).actionBar;
            if (aVar2.getOccupyStatusBar()) {
                i = pl.m;
                float M = pl.M(15.0f) + i;
                rectF.top = M;
                rectF.bottom = M + pl.M(26.0f);
                setPivotX(rectF.centerX());
                setPivotY(rectF.centerY());
                invalidate();
            }
        }
        i = 0;
        float M2 = pl.M(15.0f) + i;
        rectF.top = M2;
        rectF.bottom = M2 + pl.M(26.0f);
        setPivotX(rectF.centerX());
        setPivotY(rectF.centerY());
        invalidate();
    }

    public final void b(float f) {
        boolean z;
        ProfileActivity profileActivity = this.n;
        if (profileActivity.q2 && profileActivity.o0.getRealCount() > 20) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.h) {
            this.h = z;
            ValueAnimator valueAnimator = this.d;
            valueAnimator.cancel();
            float animatedFraction = valueAnimator.getAnimatedFraction();
            float[] fArr = this.e;
            float U1 = pl.U1(animatedFraction, fArr);
            float f2 = 0.0f;
            if (f <= 0.0f) {
                valueAnimator.setDuration(0L);
            } else if (z) {
                valueAnimator.setDuration(((1.0f - U1) * 250.0f) / f);
            } else {
                valueAnimator.setDuration((250.0f * U1) / f);
            }
            fArr[0] = U1;
            if (z) {
                f2 = 1.0f;
            }
            fArr[1] = f2;
            valueAnimator.start();
        }
    }

    public final void c() {
        sv8 sv8Var;
        ProfileActivity profileActivity = this.n;
        if (profileActivity.T0 != null && (sv8Var = profileActivity.o0) != null && profileActivity.q2) {
            int realPosition = sv8Var.getRealPosition();
            ira iraVar = profileActivity.T0;
            if (realPosition == 0) {
                iraVar.u(33);
                profileActivity.T0.S(36);
                return;
            }
            iraVar.S(33);
            profileActivity.T0.u(36);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float O = pl.O(12.0f);
        Paint paint = this.c;
        RectF rectF = this.a;
        canvas.drawRoundRect(rectF, O, O, paint);
        canvas.drawText(((String) this.f.d(this.n.o0.getCurrentItem())).toString(), rectF.centerX(), pl.O(18.5f) + rectF.top, this.b);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        a(false);
    }
}
