package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ProfileActivity;
public final class bn5 extends RadialProgressView {
    public final byte R = 2;
    public final Paint S;
    public final Object T;

    public bn5(fn5 fn5Var, Context context) {
        super(context, null);
        this.T = fn5Var;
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
                fn5 fn5Var = (fn5) obj;
                xf0 xf0Var = fn5Var.b;
                if (xf0Var.getImageReceiver().D() && xf0Var.getAlpha() > 0.0f) {
                    paint.setAlpha((int) (xf0Var.getAlpha() * xf0Var.getImageReceiver().l1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                fn5Var.y.setProgressColor(lq2.o(-1, (int) (xf0Var.getAlpha() * xf0Var.getImageReceiver().l1 * 255.0f)));
                super.onDraw(canvas);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                d69 d69Var = profileActivity.i0;
                if (d69Var != null && d69Var.getImageReceiver().D()) {
                    paint.setAlpha((int) (profileActivity.i0.getImageReceiver().l1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
            default:
                ata ataVar = (ata) obj;
                xf0 xf0Var2 = ataVar.K;
                if (xf0Var2 != null && xf0Var2.getImageReceiver().D()) {
                    paint.setAlpha((int) (ataVar.K.getImageReceiver().l1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
        }
    }

    public bn5(ata ataVar, Context context) {
        super(context, null);
        this.T = ataVar;
        Paint paint = new Paint(1);
        this.S = paint;
        paint.setColor(1426063360);
    }

    public bn5(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.T = profileActivity;
        Paint paint = new Paint(1);
        this.S = paint;
        paint.setColor(1426063360);
    }
}
