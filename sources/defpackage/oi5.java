package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ProfileActivity;
public final class oi5 extends RadialProgressView {
    public final byte R = 1;
    public final Paint S;
    public final Object T;

    public oi5(si5 si5Var, Context context) {
        super(context, null);
        this.T = si5Var;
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
                si5 si5Var = (si5) obj;
                cg0 cg0Var = si5Var.b;
                if (cg0Var.getImageReceiver().D() && cg0Var.getAlpha() > 0.0f) {
                    paint.setAlpha((int) (cg0Var.getAlpha() * cg0Var.getImageReceiver().l1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                si5Var.y.setProgressColor(ro2.p(-1, (int) (cg0Var.getAlpha() * cg0Var.getImageReceiver().l1 * 255.0f)));
                super.onDraw(canvas);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                yy8 yy8Var = profileActivity.i0;
                if (yy8Var != null && yy8Var.getImageReceiver().D()) {
                    paint.setAlpha((int) (profileActivity.i0.getImageReceiver().l1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
            default:
                zja zjaVar = (zja) obj;
                cg0 cg0Var2 = zjaVar.K;
                if (cg0Var2 != null && cg0Var2.getImageReceiver().D()) {
                    paint.setAlpha((int) (zjaVar.K.getImageReceiver().l1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
        }
    }

    public oi5(zja zjaVar, Context context) {
        super(context, null);
        this.T = zjaVar;
        Paint paint = new Paint(1);
        this.S = paint;
        paint.setColor(1426063360);
    }

    public oi5(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.T = profileActivity;
        Paint paint = new Paint(1);
        this.S = paint;
        paint.setColor(1426063360);
    }
}
