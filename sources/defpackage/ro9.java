package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
public final class ro9 extends zua {
    public boolean a0;
    public final Paint b0;
    private final Path c0;
    public final RectF d0;
    public final xo9 e0;

    public ro9(xo9 xo9Var, Context context) {
        super(context, null);
        this.e0 = xo9Var;
        this.b0 = new Paint(1);
        this.c0 = new Path();
        this.d0 = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        xo9 xo9Var = this.e0;
        Rect rect = xo9Var.x;
        int q1 = aje.q1(xo9Var.M, xo9Var.getThemedColor(aje.X5));
        Paint paint = this.b0;
        paint.setColor(q1);
        if (xo9Var.I && xo9Var.y != null) {
            RectF rectF = this.d0;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            rectF.inset(-nm.M(7.0f), -nm.M(7.0f));
            float V1 = nm.V1(nm.O(22.0f), 0.0f, xo9Var.M);
            nm.Z1(xo9Var.M, xo9Var.H, rectF, rectF);
            rect.set(xo9Var.y.getBounds());
            xo9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            xo9Var.y.s(V1);
            xo9Var.y.setAlpha((int) ((1.0f - xo9Var.M) * 255.0f));
            xo9Var.y.draw(canvas);
            xo9Var.y.setBounds(rect);
            rectF.inset(nm.M(7.0f), nm.M(7.0f));
            canvas.drawRoundRect(rectF, V1, V1, paint);
            if (xo9Var.w != null) {
                canvas.save();
                canvas.translate(nm.Y1(xo9Var.M, xo9Var.K[0], xo9Var.L[0]), nm.Y1(xo9Var.M, xo9Var.K[1], xo9Var.L[1]));
                canvas.saveLayerAlpha(0.0f, 0.0f, xo9Var.w.getWidth(), xo9Var.w.getHeight(), (int) ((1.0f - xo9Var.M) * 255.0f), 31);
                xo9Var.w.draw(canvas);
                canvas.restore();
                canvas.restore();
                canvas.save();
                canvas.translate(nm.V1(rectF.right, (xo9Var.C0.getX() + (xo9Var.e0.getX() + (xo9Var.d0.getX() + xo9Var.c0.getX()))) + xo9Var.C0.getWidth(), xo9Var.M) - xo9Var.w.s2.getWidth(), nm.V1(rectF.bottom, (xo9Var.C0.getY() + (xo9Var.e0.getY() + (xo9Var.d0.getY() + xo9Var.c0.getY()))) + xo9Var.C0.getHeight(), xo9Var.M) - xo9Var.w.s2.getHeight());
                canvas.saveLayerAlpha(-nm.M(6.0f), -nm.M(6.0f), xo9Var.w.s2.getWidth(), xo9Var.w.s2.getHeight(), (int) ((1.0f - xo9Var.M) * 255.0f), 31);
                xo9Var.w.s2.draw(canvas);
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
        xo9 xo9Var = this.e0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (xo9Var.A0()) {
                du2.v(null, 2131745564, new u41(xo9Var.b0, xo9Var.getResourceProvider()), 2131623990, 36);
                return true;
            }
        } else if (!xo9Var.T.m3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ro9.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }
}
