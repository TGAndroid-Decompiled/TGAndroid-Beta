package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ProfileActivity;
public final class tc5 extends RadialProgressView {
    public final byte O = 2;
    public final Paint P;
    public final Object Q;

    public tc5(xc5 xc5Var, Context context) {
        super(context, null);
        this.Q = xc5Var;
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
                xc5 xc5Var = (xc5) obj;
                de0 de0Var = xc5Var.b;
                if (de0Var.getImageReceiver().E() && de0Var.getAlpha() > 0.0f) {
                    paint.setAlpha((int) (de0Var.getAlpha() * de0Var.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                xc5Var.y.setProgressColor(en2.o(-1, (int) (de0Var.getAlpha() * de0Var.getImageReceiver().i1 * 255.0f)));
                super.onDraw(canvas);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                ns8 ns8Var = profileActivity.f0;
                if (ns8Var != null && ns8Var.getImageReceiver().E()) {
                    paint.setAlpha((int) (profileActivity.f0.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
            default:
                gea geaVar = (gea) obj;
                de0 de0Var2 = geaVar.H;
                if (de0Var2 != null && de0Var2.getImageReceiver().E()) {
                    paint.setAlpha((int) (geaVar.H.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
        }
    }

    public tc5(gea geaVar, Context context) {
        super(context, null);
        this.Q = geaVar;
        Paint paint = new Paint(1);
        this.P = paint;
        paint.setColor(1426063360);
    }

    public tc5(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.Q = profileActivity;
        Paint paint = new Paint(1);
        this.P = paint;
        paint.setColor(1426063360);
    }
}
