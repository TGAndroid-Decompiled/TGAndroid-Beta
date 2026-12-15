package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
public final class np9 extends mwa {
    public boolean U;
    public final Paint V;
    private final Path W;
    public final RectF a0;
    public final tp9 b0;

    public np9(tp9 tp9Var, Context context) {
        super(context, null);
        this.b0 = tp9Var;
        this.V = new Paint(1);
        this.W = new Path();
        this.a0 = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        tp9 tp9Var = this.b0;
        Rect rect = tp9Var.x;
        int p1 = cyb.p1(tp9Var.J, tp9Var.getThemedColor(cyb.X5));
        Paint paint = this.V;
        paint.setColor(p1);
        if (tp9Var.F && tp9Var.y != null) {
            RectF rectF = this.a0;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            rectF.inset(-bm.M(7.0f), -bm.M(7.0f));
            float U1 = bm.U1(bm.O(22.0f), 0.0f, tp9Var.J);
            bm.Y1(tp9Var.J, tp9Var.E, rectF, rectF);
            rect.set(tp9Var.y.getBounds());
            tp9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            tp9Var.y.s(U1);
            tp9Var.y.setAlpha((int) ((1.0f - tp9Var.J) * 255.0f));
            tp9Var.y.draw(canvas);
            tp9Var.y.setBounds(rect);
            rectF.inset(bm.M(7.0f), bm.M(7.0f));
            canvas.drawRoundRect(rectF, U1, U1, paint);
            if (tp9Var.w != null) {
                canvas.save();
                canvas.translate(bm.X1(tp9Var.J, tp9Var.H[0], tp9Var.I[0]), bm.X1(tp9Var.J, tp9Var.H[1], tp9Var.I[1]));
                canvas.saveLayerAlpha(0.0f, 0.0f, tp9Var.w.getWidth(), tp9Var.w.getHeight(), (int) ((1.0f - tp9Var.J) * 255.0f), 31);
                tp9Var.w.draw(canvas);
                canvas.restore();
                canvas.restore();
                canvas.save();
                canvas.translate(bm.U1(rectF.right, (tp9Var.z0.getX() + (tp9Var.b0.getX() + (tp9Var.a0.getX() + tp9Var.Z.getX()))) + tp9Var.z0.getWidth(), tp9Var.J) - tp9Var.w.p2.getWidth(), bm.U1(rectF.bottom, (tp9Var.z0.getY() + (tp9Var.b0.getY() + (tp9Var.a0.getY() + tp9Var.Z.getY()))) + tp9Var.z0.getHeight(), tp9Var.J) - tp9Var.w.p2.getHeight());
                canvas.saveLayerAlpha(-bm.M(6.0f), -bm.M(6.0f), tp9Var.w.p2.getWidth(), tp9Var.w.p2.getHeight(), (int) ((1.0f - tp9Var.J) * 255.0f), 31);
                tp9Var.w.p2.draw(canvas);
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
        tp9 tp9Var = this.b0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (tp9Var.t0()) {
                zu2.u(null, 2131745642, new m41(tp9Var.Y, tp9Var.getResourceProvider()), 2131623990, 36);
                return true;
            }
        } else if (!tp9Var.Q.k3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.np9.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }
}
