package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ProfileActivity;
public final class ve5 extends RadialProgressView {
    public final byte O = 2;
    public final Paint P;
    public final Object Q;

    public ve5(ze5 ze5Var, Context context) {
        super(context, null);
        this.Q = ze5Var;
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
                ze5 ze5Var = (ze5) obj;
                ne0 ne0Var = ze5Var.b;
                if (ne0Var.getImageReceiver().E() && ne0Var.getAlpha() > 0.0f) {
                    paint.setAlpha((int) (ne0Var.getAlpha() * ne0Var.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                ze5Var.y.setProgressColor(yn2.o(-1, (int) (ne0Var.getAlpha() * ne0Var.getImageReceiver().i1 * 255.0f)));
                super.onDraw(canvas);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                xu8 xu8Var = profileActivity.f0;
                if (xu8Var != null && xu8Var.getImageReceiver().E()) {
                    paint.setAlpha((int) (profileActivity.f0.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
            default:
                nga ngaVar = (nga) obj;
                ne0 ne0Var2 = ngaVar.H;
                if (ne0Var2 != null && ne0Var2.getImageReceiver().E()) {
                    paint.setAlpha((int) (ngaVar.H.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
        }
    }

    public ve5(nga ngaVar, Context context) {
        super(context, null);
        this.Q = ngaVar;
        Paint paint = new Paint(1);
        this.P = paint;
        paint.setColor(1426063360);
    }

    public ve5(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.Q = profileActivity;
        Paint paint = new Paint(1);
        this.P = paint;
        paint.setColor(1426063360);
    }
}
