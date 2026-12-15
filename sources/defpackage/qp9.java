package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
public final class qp9 extends pwa {
    public boolean U;
    public final Paint V;
    private final Path W;
    public final RectF a0;
    public final wp9 b0;

    public qp9(wp9 wp9Var, Context context) {
        super(context, null);
        this.b0 = wp9Var;
        this.V = new Paint(1);
        this.W = new Path();
        this.a0 = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        wp9 wp9Var = this.b0;
        Rect rect = wp9Var.x;
        int p1 = gyb.p1(wp9Var.J, wp9Var.getThemedColor(gyb.X5));
        Paint paint = this.V;
        paint.setColor(p1);
        if (wp9Var.F && wp9Var.y != null) {
            RectF rectF = this.a0;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            rectF.inset(-bm.M(7.0f), -bm.M(7.0f));
            float U1 = bm.U1(bm.O(22.0f), 0.0f, wp9Var.J);
            bm.Y1(wp9Var.J, wp9Var.E, rectF, rectF);
            rect.set(wp9Var.y.getBounds());
            wp9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            wp9Var.y.s(U1);
            wp9Var.y.setAlpha((int) ((1.0f - wp9Var.J) * 255.0f));
            wp9Var.y.draw(canvas);
            wp9Var.y.setBounds(rect);
            rectF.inset(bm.M(7.0f), bm.M(7.0f));
            canvas.drawRoundRect(rectF, U1, U1, paint);
            if (wp9Var.w != null) {
                canvas.save();
                canvas.translate(bm.X1(wp9Var.J, wp9Var.H[0], wp9Var.I[0]), bm.X1(wp9Var.J, wp9Var.H[1], wp9Var.I[1]));
                canvas.saveLayerAlpha(0.0f, 0.0f, wp9Var.w.getWidth(), wp9Var.w.getHeight(), (int) ((1.0f - wp9Var.J) * 255.0f), 31);
                wp9Var.w.draw(canvas);
                canvas.restore();
                canvas.restore();
                canvas.save();
                canvas.translate(bm.U1(rectF.right, (wp9Var.z0.getX() + (wp9Var.b0.getX() + (wp9Var.a0.getX() + wp9Var.Z.getX()))) + wp9Var.z0.getWidth(), wp9Var.J) - wp9Var.w.p2.getWidth(), bm.U1(rectF.bottom, (wp9Var.z0.getY() + (wp9Var.b0.getY() + (wp9Var.a0.getY() + wp9Var.Z.getY()))) + wp9Var.z0.getHeight(), wp9Var.J) - wp9Var.w.p2.getHeight());
                canvas.saveLayerAlpha(-bm.M(6.0f), -bm.M(6.0f), wp9Var.w.p2.getWidth(), wp9Var.w.p2.getHeight(), (int) ((1.0f - wp9Var.J) * 255.0f), 31);
                wp9Var.w.p2.draw(canvas);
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
        wp9 wp9Var = this.b0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (wp9Var.t0()) {
                zu2.u(null, 2131745642, new m41(wp9Var.Y, wp9Var.getResourceProvider()), 2131623990, 36);
                return true;
            }
        } else if (!wp9Var.Q.k3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qp9.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }
}
