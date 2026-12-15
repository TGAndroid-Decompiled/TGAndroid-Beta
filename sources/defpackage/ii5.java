package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ProfileActivity;
public final class ii5 extends RadialProgressView {
    public final byte O = 2;
    public final Paint P;
    public final Object Q;

    public ii5(mi5 mi5Var, Context context) {
        super(context, null);
        this.Q = mi5Var;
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
                mi5 mi5Var = (mi5) obj;
                mf0 mf0Var = mi5Var.b;
                if (mf0Var.getImageReceiver().E() && mf0Var.getAlpha() > 0.0f) {
                    paint.setAlpha((int) (mf0Var.getAlpha() * mf0Var.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                mi5Var.y.setProgressColor(hp2.o(-1, (int) (mf0Var.getAlpha() * mf0Var.getImageReceiver().i1 * 255.0f)));
                super.onDraw(canvas);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                kz8 kz8Var = profileActivity.f0;
                if (kz8Var != null && kz8Var.getImageReceiver().E()) {
                    paint.setAlpha((int) (profileActivity.f0.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
            default:
                cla claVar = (cla) obj;
                mf0 mf0Var2 = claVar.H;
                if (mf0Var2 != null && mf0Var2.getImageReceiver().E()) {
                    paint.setAlpha((int) (claVar.H.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
        }
    }

    public ii5(cla claVar, Context context) {
        super(context, null);
        this.Q = claVar;
        Paint paint = new Paint(1);
        this.P = paint;
        paint.setColor(1426063360);
    }

    public ii5(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.Q = profileActivity;
        Paint paint = new Paint(1);
        this.P = paint;
        paint.setColor(1426063360);
    }
}
