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
public final class nv8 extends View {
    public static final int r = 0;
    public final RectF a;
    public final TextPaint b;
    public final Paint c;
    public final ValueAnimator d;
    public final float[] e;
    public final yx7 f;
    public boolean h;
    public final ProfileActivity n;

    public nv8(ProfileActivity profileActivity, Context context) {
        super(context);
        this.n = profileActivity;
        this.a = new RectF();
        this.e = new float[]{0.0f, 1.0f};
        yx7 adapter = profileActivity.o0.getAdapter();
        this.f = adapter;
        setVisibility(8);
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        textPaint.setColor(-1);
        textPaint.setTypeface(Typeface.SANS_SERIF);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setTextSize(hl.O(15.0f));
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setColor(637534208);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.setInterpolator(v43.j);
        ofFloat.addUpdateListener(new p18(this, (byte) 18));
        ofFloat.addListener(new jg4((byte) 25, this, profileActivity.n1));
        profileActivity.o0.b(new oi2(this, (byte) 1));
        adapter.a.registerObserver(new f53(this, (byte) 2));
    }

    public final void a(boolean z) {
        a aVar;
        int i;
        a aVar2;
        ProfileActivity profileActivity = this.n;
        if (z) {
            mv8 mv8Var = profileActivity.N;
            mv8Var.K = mv8Var.M;
            mv8Var.L = mv8Var.N;
            mv8Var.O = 0.0f;
            mv8Var.P = 1;
        }
        profileActivity.N.invalidate();
        float measureText = this.b.measureText(((String) this.f.d(profileActivity.o0.getCurrentItem())).toString());
        float measuredWidth = getMeasuredWidth() - hl.M(54.0f);
        RectF rectF = this.a;
        rectF.right = measuredWidth;
        rectF.left = measuredWidth - (hl.O(16.0f) + measureText);
        aVar = ((e) profileActivity).actionBar;
        if (aVar != null) {
            aVar2 = ((e) profileActivity).actionBar;
            if (aVar2.getOccupyStatusBar()) {
                i = hl.m;
                float M = hl.M(15.0f) + i;
                rectF.top = M;
                rectF.bottom = M + hl.M(26.0f);
                setPivotX(rectF.centerX());
                setPivotY(rectF.centerY());
                invalidate();
            }
        }
        i = 0;
        float M2 = hl.M(15.0f) + i;
        rectF.top = M2;
        rectF.bottom = M2 + hl.M(26.0f);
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
            float T1 = hl.T1(animatedFraction, fArr);
            float f2 = 0.0f;
            if (f <= 0.0f) {
                valueAnimator.setDuration(0L);
            } else if (z) {
                valueAnimator.setDuration(((1.0f - T1) * 250.0f) / f);
            } else {
                valueAnimator.setDuration((250.0f * T1) / f);
            }
            fArr[0] = T1;
            if (z) {
                f2 = 1.0f;
            }
            fArr[1] = f2;
            valueAnimator.start();
        }
    }

    public final void c() {
        xt8 xt8Var;
        ProfileActivity profileActivity = this.n;
        if (profileActivity.T0 != null && (xt8Var = profileActivity.o0) != null && profileActivity.q2) {
            int realPosition = xt8Var.getRealPosition();
            kpa kpaVar = profileActivity.T0;
            if (realPosition == 0) {
                kpaVar.u(33);
                profileActivity.T0.S(36);
                return;
            }
            kpaVar.S(33);
            profileActivity.T0.u(36);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float O = hl.O(12.0f);
        Paint paint = this.c;
        RectF rectF = this.a;
        canvas.drawRoundRect(rectF, O, O, paint);
        canvas.drawText(((String) this.f.d(this.n.o0.getCurrentItem())).toString(), rectF.centerX(), hl.O(18.5f) + rectF.top, this.b);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        a(false);
    }
}
