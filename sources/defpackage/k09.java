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
public final class k09 extends View {
    public static final int r = 0;
    public final RectF a;
    public final TextPaint b;
    public final Paint c;
    public final ValueAnimator d;
    public final float[] e;
    public final p38 f;
    public boolean h;
    public final ProfileActivity n;

    public k09(ProfileActivity profileActivity, Context context) {
        super(context);
        this.n = profileActivity;
        this.a = new RectF();
        this.e = new float[]{0.0f, 1.0f};
        p38 adapter = profileActivity.r0.getAdapter();
        this.f = adapter;
        setVisibility(8);
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        textPaint.setColor(-1);
        textPaint.setTypeface(Typeface.SANS_SERIF);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTextSize(nm.O(15.0f));
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setColor(637534208);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.setInterpolator(h63.j);
        ofFloat.addUpdateListener(new py8(this, (byte) 2));
        ofFloat.addListener(new vl4(this, profileActivity.q1, (byte) 24));
        profileActivity.r0.b(new zj2(this, (byte) 1));
        adapter.a.registerObserver(new r63(this, (byte) 2));
    }

    public final void a(boolean z) {
        a aVar;
        int i;
        a aVar2;
        ProfileActivity profileActivity = this.n;
        if (z) {
            j09 j09Var = profileActivity.Q;
            j09Var.N = j09Var.P;
            j09Var.O = j09Var.Q;
            j09Var.R = 0.0f;
            j09Var.S = 1;
        }
        profileActivity.Q.invalidate();
        float measureText = this.b.measureText(((String) this.f.d(profileActivity.r0.getCurrentItem())).toString());
        float measuredWidth = getMeasuredWidth() - nm.M(54.0f);
        RectF rectF = this.a;
        rectF.right = measuredWidth;
        rectF.left = measuredWidth - (nm.O(16.0f) + measureText);
        aVar = ((e) profileActivity).actionBar;
        if (aVar != null) {
            aVar2 = ((e) profileActivity).actionBar;
            if (aVar2.getOccupyStatusBar()) {
                i = nm.m;
                float M = nm.M(15.0f) + i;
                rectF.top = M;
                rectF.bottom = M + nm.M(26.0f);
                setPivotX(rectF.centerX());
                setPivotY(rectF.centerY());
                invalidate();
            }
        }
        i = 0;
        float M2 = nm.M(15.0f) + i;
        rectF.top = M2;
        rectF.bottom = M2 + nm.M(26.0f);
        setPivotX(rectF.centerX());
        setPivotY(rectF.centerY());
        invalidate();
    }

    public final void b(float f) {
        boolean z;
        ProfileActivity profileActivity = this.n;
        if (profileActivity.t2 && profileActivity.r0.getRealCount() > 20) {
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
            float W1 = nm.W1(animatedFraction, fArr);
            float f2 = 0.0f;
            if (f <= 0.0f) {
                valueAnimator.setDuration(0L);
            } else if (z) {
                valueAnimator.setDuration(((1.0f - W1) * 250.0f) / f);
            } else {
                valueAnimator.setDuration((250.0f * W1) / f);
            }
            fArr[0] = W1;
            if (z) {
                f2 = 1.0f;
            }
            fArr[1] = f2;
            valueAnimator.start();
        }
    }

    public final void c() {
        ye5 ye5Var;
        ProfileActivity profileActivity = this.n;
        if (profileActivity.W0 != null && (ye5Var = profileActivity.r0) != null && profileActivity.t2) {
            int realPosition = ye5Var.getRealPosition();
            tta ttaVar = profileActivity.W0;
            if (realPosition == 0) {
                ttaVar.u(33);
                profileActivity.W0.S(36);
                return;
            }
            ttaVar.S(33);
            profileActivity.W0.u(36);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float O = nm.O(12.0f);
        Paint paint = this.c;
        RectF rectF = this.a;
        canvas.drawRoundRect(rectF, O, O, paint);
        canvas.drawText(((String) this.f.d(this.n.r0.getCurrentItem())).toString(), rectF.centerX(), nm.O(18.5f) + rectF.top, this.b);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        a(false);
    }
}
