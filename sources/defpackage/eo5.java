package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ProfileActivity;
public final class eo5 extends RadialProgressView {
    public final byte R = 0;
    public final Paint S;
    public final Object T;

    public eo5(io5 io5Var, Context context) {
        super(context, null);
        this.T = io5Var;
        Paint paint = new Paint(1);
        this.S = paint;
        paint.setColor(1426063360);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.R;
        Object obj = this.T;
        Paint paint = this.S;
        switch (b) {
            case 0:
                io5 io5Var = (io5) obj;
                yg0 yg0Var = io5Var.b;
                if (yg0Var.getImageReceiver().D() && yg0Var.getAlpha() > 0.0f) {
                    paint.setAlpha((int) (yg0Var.getAlpha() * yg0Var.getImageReceiver().l1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                io5Var.y.setProgressColor(mr2.p(-1, (int) (yg0Var.getAlpha() * yg0Var.getImageReceiver().l1 * 255.0f)));
                super.onDraw(canvas);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                t69 t69Var = profileActivity.i0;
                if (t69Var != null && t69Var.getImageReceiver().D()) {
                    paint.setAlpha((int) (profileActivity.i0.getImageReceiver().l1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
            default:
                rta rtaVar = (rta) obj;
                yg0 yg0Var2 = rtaVar.K;
                if (yg0Var2 != null && yg0Var2.getImageReceiver().D()) {
                    paint.setAlpha((int) (rtaVar.K.getImageReceiver().l1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
        }
    }

    public eo5(rta rtaVar, Context context) {
        super(context, null);
        this.T = rtaVar;
        Paint paint = new Paint(1);
        this.S = paint;
        paint.setColor(1426063360);
    }

    public eo5(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.T = profileActivity;
        Paint paint = new Paint(1);
        this.S = paint;
        paint.setColor(1426063360);
    }
}
