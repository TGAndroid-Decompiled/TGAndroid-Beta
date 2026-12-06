package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
public final class sn9 extends kua {
    public boolean T;
    public final Paint U;
    private final Path V;
    public final RectF W;
    public final yn9 a0;

    public sn9(yn9 yn9Var, Context context) {
        super(context, null);
        this.a0 = yn9Var;
        this.U = new Paint(1);
        this.V = new Path();
        this.W = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        yn9 yn9Var = this.a0;
        Rect rect = yn9Var.x;
        int r1 = svb.r1(yn9Var.J, yn9Var.getThemedColor(svb.d6));
        Paint paint = this.U;
        paint.setColor(r1);
        if (yn9Var.F && yn9Var.y != null) {
            RectF rectF = this.W;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            rectF.inset(-ul.M(7.0f), -ul.M(7.0f));
            float T1 = ul.T1(ul.O(22.0f), 0.0f, yn9Var.J);
            ul.X1(yn9Var.J, yn9Var.E, rectF, rectF);
            rect.set(yn9Var.y.getBounds());
            yn9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            yn9Var.y.s(T1);
            yn9Var.y.setAlpha((int) ((1.0f - yn9Var.J) * 255.0f));
            yn9Var.y.draw(canvas);
            yn9Var.y.setBounds(rect);
            rectF.inset(ul.M(7.0f), ul.M(7.0f));
            canvas.drawRoundRect(rectF, T1, T1, paint);
            if (yn9Var.w != null) {
                canvas.save();
                canvas.translate(ul.W1(yn9Var.J, yn9Var.H[0], yn9Var.I[0]), ul.W1(yn9Var.J, yn9Var.H[1], yn9Var.I[1]));
                canvas.saveLayerAlpha(0.0f, 0.0f, yn9Var.w.getWidth(), yn9Var.w.getHeight(), (int) ((1.0f - yn9Var.J) * 255.0f), 31);
                yn9Var.w.draw(canvas);
                canvas.restore();
                canvas.restore();
                canvas.save();
                canvas.translate(ul.T1(rectF.right, (yn9Var.z0.getX() + (yn9Var.b0.getX() + (yn9Var.a0.getX() + yn9Var.Z.getX()))) + yn9Var.z0.getWidth(), yn9Var.J) - yn9Var.w.p2.getWidth(), ul.T1(rectF.bottom, (yn9Var.z0.getY() + (yn9Var.b0.getY() + (yn9Var.a0.getY() + yn9Var.Z.getY()))) + yn9Var.z0.getHeight(), yn9Var.J) - yn9Var.w.p2.getHeight());
                canvas.saveLayerAlpha(-ul.M(6.0f), -ul.M(6.0f), yn9Var.w.p2.getWidth(), yn9Var.w.p2.getHeight(), (int) ((1.0f - yn9Var.J) * 255.0f), 31);
                yn9Var.w.p2.draw(canvas);
                canvas.restore();
                canvas.restore();
            }
            canvas.save();
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        yn9 yn9Var = this.a0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (yn9Var.s0()) {
                gu2.u(null, 2131745675, new h41(yn9Var.Y, yn9Var.getResourceProvider()), 2131623990, 36);
                return true;
            }
        } else if (!yn9Var.Q.k3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sn9.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }
}
