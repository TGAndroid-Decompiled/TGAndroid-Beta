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
    public final hn a;
    public final Paint b;
    public final my2 c;
    public final Drawable d;
    public final int e;
    public int f;

    public k9(Activity activity, int i) {
        super(activity);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new my2(new m0(this, (byte) 4));
        this.e = i;
        this.d = activity.getResources().getDrawable(2131231122).mutate();
        hn hnVar = new hn(false, false, false);
        this.a = hnVar;
        hnVar.N = hl.q.x;
        hnVar.setCallback(this);
        hnVar.x(hl.o());
        hnVar.w(hl.M(14.0f));
        hnVar.u(-1);
        hnVar.b = 3;
        paint.setShader(new LinearGradient(0.0f, 0.0f, hl.M(72.0f), 0.0f, new int[]{-13460514, -10042885}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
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
        hn hnVar = this.a;
        if (i == 0) {
            hnVar.t(xd6.M0(2131750289, null), true, true);
            return;
        }
        int i2 = (j > 3600L ? 1 : (j == 3600L ? 0 : -1));
        int i3 = (int) j;
        if (i2 > 0) {
            i0 = hl.h0(i3, false, false);
        } else {
            i0 = hl.i0(i3, false);
        }
        hnVar.t(i0, isAttachedToWindow(), true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int measuredWidth = getMeasuredWidth() - hl.M(14.0f);
        hn hnVar = this.a;
        int c = measuredWidth - ((int) hnVar.c());
        int M = c - hl.M(30.0f);
        canvas.save();
        canvas.translate(M, 0.0f);
        canvas.drawRoundRect(0.0f, 0.0f, getWidth() - M, getHeight(), hl.M(14.0f), hl.M(14.0f), this.b);
        canvas.restore();
        hnVar.setBounds(c, 0, getMeasuredWidth() - hl.M(8.0f), getMeasuredHeight() - hl.M(1.0f));
        hnVar.draw(canvas);
        int M2 = hl.M(-22.0f) + c;
        int M3 = hl.M(5.0f);
        int M4 = hl.M(-4.0f) + c;
        int M5 = hl.M(23.0f);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(hl.M(172.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(28.0f), 1073741824));
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.a && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
