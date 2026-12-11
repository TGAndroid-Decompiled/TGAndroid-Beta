package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ProfileActivity;
public final class ih5 extends RadialProgressView {
    public final byte O = 0;
    public final Paint P;
    public final Object Q;

    public ih5(mh5 mh5Var, Context context) {
        super(context, null);
        this.Q = mh5Var;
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
                mh5 mh5Var = (mh5) obj;
                lf0 lf0Var = mh5Var.b;
                if (lf0Var.getImageReceiver().E() && lf0Var.getAlpha() > 0.0f) {
                    paint.setAlpha((int) (lf0Var.getAlpha() * lf0Var.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                mh5Var.y.setProgressColor(vo2.o(-1, (int) (lf0Var.getAlpha() * lf0Var.getImageReceiver().i1 * 255.0f)));
                super.onDraw(canvas);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                dy8 dy8Var = profileActivity.f0;
                if (dy8Var != null && dy8Var.getImageReceiver().E()) {
                    paint.setAlpha((int) (profileActivity.f0.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
            default:
                mja mjaVar = (mja) obj;
                lf0 lf0Var2 = mjaVar.H;
                if (lf0Var2 != null && lf0Var2.getImageReceiver().E()) {
                    paint.setAlpha((int) (mjaVar.H.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
        }
    }

    public ih5(mja mjaVar, Context context) {
        super(context, null);
        this.Q = mjaVar;
        Paint paint = new Paint(1);
        this.P = paint;
        paint.setColor(1426063360);
    }

    public ih5(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.Q = profileActivity;
        Paint paint = new Paint(1);
        this.P = paint;
        paint.setColor(1426063360);
    }
}
