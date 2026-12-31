package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ProfileActivity;
public final class rf5 extends RadialProgressView {
    public final byte R = 2;
    public final Paint S;
    public final Object T;

    public rf5(vf5 vf5Var, Context context) {
        super(context, null);
        this.T = vf5Var;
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
                vf5 vf5Var = (vf5) obj;
                wf0 wf0Var = vf5Var.b;
                if (wf0Var.getImageReceiver().D() && wf0Var.getAlpha() > 0.0f) {
                    paint.setAlpha((int) (wf0Var.getAlpha() * wf0Var.getImageReceiver().l1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                vf5Var.y.setProgressColor(en2.p(-1, (int) (wf0Var.getAlpha() * wf0Var.getImageReceiver().l1 * 255.0f)));
                super.onDraw(canvas);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                ov8 ov8Var = profileActivity.i0;
                if (ov8Var != null && ov8Var.getImageReceiver().D()) {
                    paint.setAlpha((int) (profileActivity.i0.getImageReceiver().l1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
            default:
                jfa jfaVar = (jfa) obj;
                wf0 wf0Var2 = jfaVar.K;
                if (wf0Var2 != null && wf0Var2.getImageReceiver().D()) {
                    paint.setAlpha((int) (jfaVar.K.getImageReceiver().l1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
        }
    }

    public rf5(jfa jfaVar, Context context) {
        super(context, null);
        this.T = jfaVar;
        Paint paint = new Paint(1);
        this.S = paint;
        paint.setColor(1426063360);
    }

    public rf5(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.T = profileActivity;
        Paint paint = new Paint(1);
        this.S = paint;
        paint.setColor(1426063360);
    }
}
