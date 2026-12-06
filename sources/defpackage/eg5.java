package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ProfileActivity;
public final class eg5 extends RadialProgressView {
    public final byte O = 0;
    public final Paint P;
    public final Object Q;

    public eg5(ig5 ig5Var, Context context) {
        super(context, null);
        this.Q = ig5Var;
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
                ig5 ig5Var = (ig5) obj;
                gf0 gf0Var = ig5Var.b;
                if (gf0Var.getImageReceiver().E() && gf0Var.getAlpha() > 0.0f) {
                    paint.setAlpha((int) (gf0Var.getAlpha() * gf0Var.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                ig5Var.y.setProgressColor(qo2.o(-1, (int) (gf0Var.getAlpha() * gf0Var.getImageReceiver().i1 * 255.0f)));
                super.onDraw(canvas);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                gx8 gx8Var = profileActivity.f0;
                if (gx8Var != null && gx8Var.getImageReceiver().E()) {
                    paint.setAlpha((int) (profileActivity.f0.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
            default:
                yia yiaVar = (yia) obj;
                gf0 gf0Var2 = yiaVar.H;
                if (gf0Var2 != null && gf0Var2.getImageReceiver().E()) {
                    paint.setAlpha((int) (yiaVar.H.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
        }
    }

    public eg5(yia yiaVar, Context context) {
        super(context, null);
        this.Q = yiaVar;
        Paint paint = new Paint(1);
        this.P = paint;
        paint.setColor(1426063360);
    }

    public eg5(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.Q = profileActivity;
        Paint paint = new Paint(1);
        this.P = paint;
        paint.setColor(1426063360);
    }
}
