package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ProfileActivity;
public final class fi5 extends RadialProgressView {
    public final byte O = 0;
    public final Paint P;
    public final Object Q;

    public fi5(ji5 ji5Var, Context context) {
        super(context, null);
        this.Q = ji5Var;
        Paint paint = new Paint(1);
        this.P = paint;
        paint.setColor(1426063360);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.O;
        Object obj = this.Q;
        Paint paint = this.P;
        switch (b) {
            case 0:
                ji5 ji5Var = (ji5) obj;
                mf0 mf0Var = ji5Var.b;
                if (mf0Var.getImageReceiver().E() && mf0Var.getAlpha() > 0.0f) {
                    paint.setAlpha((int) (mf0Var.getAlpha() * mf0Var.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                ji5Var.y.setProgressColor(hp2.o(-1, (int) (mf0Var.getAlpha() * mf0Var.getImageReceiver().i1 * 255.0f)));
                super.onDraw(canvas);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                hz8 hz8Var = profileActivity.f0;
                if (hz8Var != null && hz8Var.getImageReceiver().E()) {
                    paint.setAlpha((int) (profileActivity.f0.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
            default:
                zka zkaVar = (zka) obj;
                mf0 mf0Var2 = zkaVar.H;
                if (mf0Var2 != null && mf0Var2.getImageReceiver().E()) {
                    paint.setAlpha((int) (zkaVar.H.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
        }
    }

    public fi5(zka zkaVar, Context context) {
        super(context, null);
        this.Q = zkaVar;
        Paint paint = new Paint(1);
        this.P = paint;
        paint.setColor(1426063360);
    }

    public fi5(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.Q = profileActivity;
        Paint paint = new Paint(1);
        this.P = paint;
        paint.setColor(1426063360);
    }
}
