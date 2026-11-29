package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ProfileActivity;
public final class pd5 extends RadialProgressView {
    public final byte O = 2;
    public final Paint P;
    public final Object Q;

    public pd5(td5 td5Var, Context context) {
        super(context, null);
        this.Q = td5Var;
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
                td5 td5Var = (td5) obj;
                df0 df0Var = td5Var.b;
                if (df0Var.getImageReceiver().E() && df0Var.getAlpha() > 0.0f) {
                    paint.setAlpha((int) (df0Var.getAlpha() * df0Var.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                td5Var.y.setProgressColor(co2.p(-1, (int) (df0Var.getAlpha() * df0Var.getImageReceiver().i1 * 255.0f)));
                super.onDraw(canvas);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                xs8 xs8Var = profileActivity.f0;
                if (xs8Var != null && xs8Var.getImageReceiver().E()) {
                    paint.setAlpha((int) (profileActivity.f0.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
            default:
                mea meaVar = (mea) obj;
                df0 df0Var2 = meaVar.H;
                if (df0Var2 != null && df0Var2.getImageReceiver().E()) {
                    paint.setAlpha((int) (meaVar.H.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
        }
    }

    public pd5(mea meaVar, Context context) {
        super(context, null);
        this.Q = meaVar;
        Paint paint = new Paint(1);
        this.P = paint;
        paint.setColor(1426063360);
    }

    public pd5(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.Q = profileActivity;
        Paint paint = new Paint(1);
        this.P = paint;
        paint.setColor(1426063360);
    }
}
