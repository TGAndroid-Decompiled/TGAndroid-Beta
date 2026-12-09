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
public final class m9 extends FrameLayout {
    public final ho a;
    public final Paint b;
    public final i03 c;
    public final Drawable d;
    public final int e;
    public int f;

    public m9(Activity activity, int i) {
        super(activity);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new i03(new m0(this, (byte) 4));
        this.e = i;
        this.d = activity.getResources().getDrawable(2131231122).mutate();
        ho hoVar = new ho(false, false, false);
        this.a = hoVar;
        hoVar.N = bm.q.x;
        hoVar.setCallback(this);
        hoVar.x(bm.o());
        hoVar.w(bm.M(14.0f));
        hoVar.u(-1);
        hoVar.b = 3;
        paint.setShader(new LinearGradient(0.0f, 0.0f, bm.M(72.0f), 0.0f, new int[]{-13460514, -10042885}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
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
        ho hoVar = this.a;
        if (i == 0) {
            hoVar.t(kh6.M0(2131750290, null), true, true);
            return;
        }
        int i2 = (j > 3600L ? 1 : (j == 3600L ? 0 : -1));
        int i3 = (int) j;
        if (i2 > 0) {
            i0 = bm.h0(i3, false, false);
        } else {
            i0 = bm.i0(i3, false);
        }
        hoVar.t(i0, isAttachedToWindow(), true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int measuredWidth = getMeasuredWidth() - bm.M(14.0f);
        ho hoVar = this.a;
        int c = measuredWidth - ((int) hoVar.c());
        int M = c - bm.M(30.0f);
        canvas.save();
        canvas.translate(M, 0.0f);
        canvas.drawRoundRect(0.0f, 0.0f, getWidth() - M, getHeight(), bm.M(14.0f), bm.M(14.0f), this.b);
        canvas.restore();
        hoVar.setBounds(c, 0, getMeasuredWidth() - bm.M(8.0f), getMeasuredHeight() - bm.M(1.0f));
        hoVar.draw(canvas);
        int M2 = bm.M(-22.0f) + c;
        int M3 = bm.M(5.0f);
        int M4 = bm.M(-4.0f) + c;
        int M5 = bm.M(23.0f);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(172.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(28.0f), 1073741824));
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.a && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
