package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ProfileActivity;
public final class rf5 extends RadialProgressView {
    public final byte O = 2;
    public final Paint P;
    public final Object Q;

    public rf5(vf5 vf5Var, Context context) {
        super(context, null);
        this.Q = vf5Var;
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
                vf5 vf5Var = (vf5) obj;
                bf0 bf0Var = vf5Var.b;
                if (bf0Var.getImageReceiver().E() && bf0Var.getAlpha() > 0.0f) {
                    paint.setAlpha((int) (bf0Var.getAlpha() * bf0Var.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                vf5Var.y.setProgressColor(mo2.o(-1, (int) (bf0Var.getAlpha() * bf0Var.getImageReceiver().i1 * 255.0f)));
                super.onDraw(canvas);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                rv8 rv8Var = profileActivity.f0;
                if (rv8Var != null && rv8Var.getImageReceiver().E()) {
                    paint.setAlpha((int) (profileActivity.f0.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
            default:
                gha ghaVar = (gha) obj;
                bf0 bf0Var2 = ghaVar.H;
                if (bf0Var2 != null && bf0Var2.getImageReceiver().E()) {
                    paint.setAlpha((int) (ghaVar.H.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
        }
    }

    public rf5(gha ghaVar, Context context) {
        super(context, null);
        this.Q = ghaVar;
        Paint paint = new Paint(1);
        this.P = paint;
        paint.setColor(1426063360);
    }

    public rf5(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.Q = profileActivity;
        Paint paint = new Paint(1);
        this.P = paint;
        paint.setColor(1426063360);
    }
}
