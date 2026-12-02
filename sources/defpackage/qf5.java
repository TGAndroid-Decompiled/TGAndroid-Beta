package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ProfileActivity;
public final class qf5 extends RadialProgressView {
    public final byte O = 2;
    public final Paint P;
    public final Object Q;

    public qf5(uf5 uf5Var, Context context) {
        super(context, null);
        this.Q = uf5Var;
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
                uf5 uf5Var = (uf5) obj;
                af0 af0Var = uf5Var.b;
                if (af0Var.getImageReceiver().E() && af0Var.getAlpha() > 0.0f) {
                    paint.setAlpha((int) (af0Var.getAlpha() * af0Var.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                uf5Var.y.setProgressColor(lo2.o(-1, (int) (af0Var.getAlpha() * af0Var.getImageReceiver().i1 * 255.0f)));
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
                af0 af0Var2 = ghaVar.H;
                if (af0Var2 != null && af0Var2.getImageReceiver().E()) {
                    paint.setAlpha((int) (ghaVar.H.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
        }
    }

    public qf5(gha ghaVar, Context context) {
        super(context, null);
        this.Q = ghaVar;
        Paint paint = new Paint(1);
        this.P = paint;
        paint.setColor(1426063360);
    }

    public qf5(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.Q = profileActivity;
        Paint paint = new Paint(1);
        this.P = paint;
        paint.setColor(1426063360);
    }
}
