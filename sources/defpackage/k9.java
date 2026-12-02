package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.ConnectionsManager;
public final class k9 extends FrameLayout {
    public final tn a;
    public final Paint b;
    public final yz2 c;
    public final Drawable d;
    public final int e;
    public int f;

    public k9(Activity activity, int i) {
        super(activity);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new yz2(new m0(this, (byte) 4));
        this.e = i;
        this.d = activity.getResources().getDrawable(2131231122).mutate();
        tn tnVar = new tn(false, false, false);
        this.a = tnVar;
        tnVar.N = ol.q.x;
        tnVar.setCallback(this);
        tnVar.x(ol.o());
        tnVar.w(ol.M(14.0f));
        tnVar.u(-1);
        tnVar.b = 3;
        paint.setShader(new LinearGradient(0.0f, 0.0f, ol.M(72.0f), 0.0f, new int[]{-13460514, -10042885}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
    }

    public final void a(int i) {
        this.f = i;
        if (isAttachedToWindow()) {
            long max = Math.max(0, i - ConnectionsManager.getInstance(this.e).getCurrentTime());
            this.c.a(max);
            b(max);
        }
    }

    public final void b(long j) {
        String i0;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        tn tnVar = this.a;
        if (i == 0) {
            tnVar.t(pf6.M0(2131750289, null), true, true);
            return;
        }
        int i2 = (j > 3600L ? 1 : (j == 3600L ? 0 : -1));
        int i3 = (int) j;
        if (i2 > 0) {
            i0 = ol.h0(i3, false, false);
        } else {
            i0 = ol.i0(i3, false);
        }
        tnVar.t(i0, isAttachedToWindow(), true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int measuredWidth = getMeasuredWidth() - ol.M(14.0f);
        tn tnVar = this.a;
        int c = measuredWidth - ((int) tnVar.c());
        int M = c - ol.M(30.0f);
        canvas.save();
        canvas.translate(M, 0.0f);
        canvas.drawRoundRect(0.0f, 0.0f, getWidth() - M, getHeight(), ol.M(14.0f), ol.M(14.0f), this.b);
        canvas.restore();
        tnVar.setBounds(c, 0, getMeasuredWidth() - ol.M(8.0f), getMeasuredHeight() - ol.M(1.0f));
        tnVar.draw(canvas);
        int M2 = ol.M(-22.0f) + c;
        int M3 = ol.M(5.0f);
        int M4 = ol.M(-4.0f) + c;
        int M5 = ol.M(23.0f);
        Drawable drawable = this.d;
        drawable.setBounds(M2, M3, M4, M5);
        drawable.draw(canvas);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(this.f);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ol.M(172.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(28.0f), 1073741824));
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.a && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
