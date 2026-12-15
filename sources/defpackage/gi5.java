package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ProfileActivity;
public final class gi5 extends RadialProgressView {
    public final byte O = 2;
    public final Paint P;
    public final Object Q;

    public gi5(ki5 ki5Var, Context context) {
        super(context, null);
        this.Q = ki5Var;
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
                ki5 ki5Var = (ki5) obj;
                mf0 mf0Var = ki5Var.b;
                if (mf0Var.getImageReceiver().E() && mf0Var.getAlpha() > 0.0f) {
                    paint.setAlpha((int) (mf0Var.getAlpha() * mf0Var.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                ki5Var.y.setProgressColor(hp2.o(-1, (int) (mf0Var.getAlpha() * mf0Var.getImageReceiver().i1 * 255.0f)));
                super.onDraw(canvas);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                iz8 iz8Var = profileActivity.f0;
                if (iz8Var != null && iz8Var.getImageReceiver().E()) {
                    paint.setAlpha((int) (profileActivity.f0.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
            default:
                ala alaVar = (ala) obj;
                mf0 mf0Var2 = alaVar.H;
                if (mf0Var2 != null && mf0Var2.getImageReceiver().E()) {
                    paint.setAlpha((int) (alaVar.H.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
        }
    }

    public gi5(ala alaVar, Context context) {
        super(context, null);
        this.Q = alaVar;
        Paint paint = new Paint(1);
        this.P = paint;
        paint.setColor(1426063360);
    }

    public gi5(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.Q = profileActivity;
        Paint paint = new Paint(1);
        this.P = paint;
        paint.setColor(1426063360);
    }
}
