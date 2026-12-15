package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
public final class op9 extends nwa {
    public boolean U;
    public final Paint V;
    private final Path W;
    public final RectF a0;
    public final up9 b0;

    public op9(up9 up9Var, Context context) {
        super(context, null);
        this.b0 = up9Var;
        this.V = new Paint(1);
        this.W = new Path();
        this.a0 = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        up9 up9Var = this.b0;
        Rect rect = up9Var.x;
        int p1 = eyb.p1(up9Var.J, up9Var.getThemedColor(eyb.X5));
        Paint paint = this.V;
        paint.setColor(p1);
        if (up9Var.F && up9Var.y != null) {
            RectF rectF = this.a0;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            rectF.inset(-bm.M(7.0f), -bm.M(7.0f));
            float U1 = bm.U1(bm.O(22.0f), 0.0f, up9Var.J);
            bm.Y1(up9Var.J, up9Var.E, rectF, rectF);
            rect.set(up9Var.y.getBounds());
            up9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            up9Var.y.s(U1);
            up9Var.y.setAlpha((int) ((1.0f - up9Var.J) * 255.0f));
            up9Var.y.draw(canvas);
            up9Var.y.setBounds(rect);
            rectF.inset(bm.M(7.0f), bm.M(7.0f));
            canvas.drawRoundRect(rectF, U1, U1, paint);
            if (up9Var.w != null) {
                canvas.save();
                canvas.translate(bm.X1(up9Var.J, up9Var.H[0], up9Var.I[0]), bm.X1(up9Var.J, up9Var.H[1], up9Var.I[1]));
                canvas.saveLayerAlpha(0.0f, 0.0f, up9Var.w.getWidth(), up9Var.w.getHeight(), (int) ((1.0f - up9Var.J) * 255.0f), 31);
                up9Var.w.draw(canvas);
                canvas.restore();
                canvas.restore();
                canvas.save();
                canvas.translate(bm.U1(rectF.right, (up9Var.z0.getX() + (up9Var.b0.getX() + (up9Var.a0.getX() + up9Var.Z.getX()))) + up9Var.z0.getWidth(), up9Var.J) - up9Var.w.p2.getWidth(), bm.U1(rectF.bottom, (up9Var.z0.getY() + (up9Var.b0.getY() + (up9Var.a0.getY() + up9Var.Z.getY()))) + up9Var.z0.getHeight(), up9Var.J) - up9Var.w.p2.getHeight());
                canvas.saveLayerAlpha(-bm.M(6.0f), -bm.M(6.0f), up9Var.w.p2.getWidth(), up9Var.w.p2.getHeight(), (int) ((1.0f - up9Var.J) * 255.0f), 31);
                up9Var.w.p2.draw(canvas);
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
        up9 up9Var = this.b0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (up9Var.t0()) {
                zu2.u(null, 2131745642, new m41(up9Var.Y, up9Var.getResourceProvider()), 2131623990, 36);
                return true;
            }
        } else if (!up9Var.Q.k3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.op9.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }
}
