package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ProfileActivity;
public final class ti5 extends RadialProgressView {
    public final byte O = 2;
    public final Paint P;
    public final Object Q;

    public ti5(xi5 xi5Var, Context context) {
        super(context, null);
        this.Q = xi5Var;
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
                xi5 xi5Var = (xi5) obj;
                mf0 mf0Var = xi5Var.b;
                if (mf0Var.getImageReceiver().D() && mf0Var.getAlpha() > 0.0f) {
                    paint.setAlpha((int) (mf0Var.getAlpha() * mf0Var.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                xi5Var.y.setProgressColor(fp2.p(-1, (int) (mf0Var.getAlpha() * mf0Var.getImageReceiver().i1 * 255.0f)));
                super.onDraw(canvas);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                z09 z09Var = profileActivity.f0;
                if (z09Var != null && z09Var.getImageReceiver().D()) {
                    paint.setAlpha((int) (profileActivity.f0.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
            default:
                bna bnaVar = (bna) obj;
                mf0 mf0Var2 = bnaVar.H;
                if (mf0Var2 != null && mf0Var2.getImageReceiver().D()) {
                    paint.setAlpha((int) (bnaVar.H.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
        }
    }

    public ti5(bna bnaVar, Context context) {
        super(context, null);
        this.Q = bnaVar;
        Paint paint = new Paint(1);
        this.P = paint;
        paint.setColor(1426063360);
    }

    public ti5(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.Q = profileActivity;
        Paint paint = new Paint(1);
        this.P = paint;
        paint.setColor(1426063360);
    }
}
