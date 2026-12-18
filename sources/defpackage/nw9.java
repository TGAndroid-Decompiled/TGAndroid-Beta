package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
public final class nw9 extends l4b {
    public boolean a0;
    public final Paint b0;
    private final Path c0;
    public final RectF d0;
    public final tw9 e0;

    public nw9(tw9 tw9Var, Context context) {
        super(context, null);
        this.e0 = tw9Var;
        this.b0 = new Paint(1);
        this.c0 = new Path();
        this.d0 = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        tw9 tw9Var = this.e0;
        Rect rect = tw9Var.x;
        int p1 = j6c.p1(tw9Var.M, tw9Var.getThemedColor(j6c.X5));
        Paint paint = this.b0;
        paint.setColor(p1);
        if (tw9Var.I && tw9Var.y != null) {
            RectF rectF = this.d0;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            rectF.inset(-cm.M(7.0f), -cm.M(7.0f));
            float U1 = cm.U1(cm.O(22.0f), 0.0f, tw9Var.M);
            cm.Y1(tw9Var.M, tw9Var.H, rectF, rectF);
            rect.set(tw9Var.y.getBounds());
            tw9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            tw9Var.y.s(U1);
            tw9Var.y.setAlpha((int) ((1.0f - tw9Var.M) * 255.0f));
            tw9Var.y.draw(canvas);
            tw9Var.y.setBounds(rect);
            rectF.inset(cm.M(7.0f), cm.M(7.0f));
            canvas.drawRoundRect(rectF, U1, U1, paint);
            if (tw9Var.w != null) {
                canvas.save();
                canvas.translate(cm.X1(tw9Var.M, tw9Var.K[0], tw9Var.L[0]), cm.X1(tw9Var.M, tw9Var.K[1], tw9Var.L[1]));
                canvas.saveLayerAlpha(0.0f, 0.0f, tw9Var.w.getWidth(), tw9Var.w.getHeight(), (int) ((1.0f - tw9Var.M) * 255.0f), 31);
                tw9Var.w.draw(canvas);
                canvas.restore();
                canvas.restore();
                canvas.save();
                canvas.translate(cm.U1(rectF.right, (tw9Var.C0.getX() + (tw9Var.e0.getX() + (tw9Var.d0.getX() + tw9Var.c0.getX()))) + tw9Var.C0.getWidth(), tw9Var.M) - tw9Var.w.s2.getWidth(), cm.U1(rectF.bottom, (tw9Var.C0.getY() + (tw9Var.e0.getY() + (tw9Var.d0.getY() + tw9Var.c0.getY()))) + tw9Var.C0.getHeight(), tw9Var.M) - tw9Var.w.s2.getHeight());
                canvas.saveLayerAlpha(-cm.M(6.0f), -cm.M(6.0f), tw9Var.w.s2.getWidth(), tw9Var.w.s2.getHeight(), (int) ((1.0f - tw9Var.M) * 255.0f), 31);
                tw9Var.w.s2.draw(canvas);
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
        tw9 tw9Var = this.e0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (tw9Var.A0()) {
                xv2.v(null, 2131745606, new d51(tw9Var.b0, tw9Var.getResourceProvider()), 2131623990, 36);
                return true;
            }
        } else if (!tw9Var.T.k3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nw9.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }
}
