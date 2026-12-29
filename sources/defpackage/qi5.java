package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ProfileActivity;
public final class qi5 extends RadialProgressView {
    public final byte R = 1;
    public final Paint S;
    public final Object T;

    public qi5(ui5 ui5Var, Context context) {
        super(context, null);
        this.T = ui5Var;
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
                ui5 ui5Var = (ui5) obj;
                cg0 cg0Var = ui5Var.b;
                if (cg0Var.getImageReceiver().D() && cg0Var.getAlpha() > 0.0f) {
                    paint.setAlpha((int) (cg0Var.getAlpha() * cg0Var.getImageReceiver().l1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                ui5Var.y.setProgressColor(so2.p(-1, (int) (cg0Var.getAlpha() * cg0Var.getImageReceiver().l1 * 255.0f)));
                super.onDraw(canvas);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                p09 p09Var = profileActivity.i0;
                if (p09Var != null && p09Var.getImageReceiver().D()) {
                    paint.setAlpha((int) (profileActivity.i0.getImageReceiver().l1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
            default:
                ula ulaVar = (ula) obj;
                cg0 cg0Var2 = ulaVar.K;
                if (cg0Var2 != null && cg0Var2.getImageReceiver().D()) {
                    paint.setAlpha((int) (ulaVar.K.getImageReceiver().l1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
        }
    }

    public qi5(ula ulaVar, Context context) {
        super(context, null);
        this.T = ulaVar;
        Paint paint = new Paint(1);
        this.S = paint;
        paint.setColor(1426063360);
    }

    public qi5(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.T = profileActivity;
        Paint paint = new Paint(1);
        this.S = paint;
        paint.setColor(1426063360);
    }
}
