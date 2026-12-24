package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ProfileActivity;
public final class io5 extends RadialProgressView {
    public final byte R = 0;
    public final Paint S;
    public final Object T;

    public io5(mo5 mo5Var, Context context) {
        super(context, null);
        this.T = mo5Var;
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
                mo5 mo5Var = (mo5) obj;
                yg0 yg0Var = mo5Var.b;
                if (yg0Var.getImageReceiver().D() && yg0Var.getAlpha() > 0.0f) {
                    paint.setAlpha((int) (yg0Var.getAlpha() * yg0Var.getImageReceiver().l1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                mo5Var.y.setProgressColor(or2.p(-1, (int) (yg0Var.getAlpha() * yg0Var.getImageReceiver().l1 * 255.0f)));
                super.onDraw(canvas);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                q79 q79Var = profileActivity.i0;
                if (q79Var != null && q79Var.getImageReceiver().D()) {
                    paint.setAlpha((int) (profileActivity.i0.getImageReceiver().l1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
            default:
                rua ruaVar = (rua) obj;
                yg0 yg0Var2 = ruaVar.K;
                if (yg0Var2 != null && yg0Var2.getImageReceiver().D()) {
                    paint.setAlpha((int) (ruaVar.K.getImageReceiver().l1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
        }
    }

    public io5(rua ruaVar, Context context) {
        super(context, null);
        this.T = ruaVar;
        Paint paint = new Paint(1);
        this.S = paint;
        paint.setColor(1426063360);
    }

    public io5(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.T = profileActivity;
        Paint paint = new Paint(1);
        this.S = paint;
        paint.setColor(1426063360);
    }
}
