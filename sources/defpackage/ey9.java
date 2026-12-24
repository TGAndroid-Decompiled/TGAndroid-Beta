package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
public final class ey9 extends i6b {
    public boolean a0;
    public final Paint b0;
    private final Path c0;
    public final RectF d0;
    public final ly9 e0;

    public ey9(ly9 ly9Var, Context context) {
        super(context, null);
        this.e0 = ly9Var;
        this.b0 = new Paint(1);
        this.c0 = new Path();
        this.d0 = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ly9 ly9Var = this.e0;
        Rect rect = ly9Var.x;
        int q1 = l8c.q1(ly9Var.M, ly9Var.getThemedColor(l8c.X5));
        Paint paint = this.b0;
        paint.setColor(q1);
        if (ly9Var.I && ly9Var.y != null) {
            RectF rectF = this.d0;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            rectF.inset(-cn.M(7.0f), -cn.M(7.0f));
            float V1 = cn.V1(cn.O(22.0f), 0.0f, ly9Var.M);
            cn.Z1(ly9Var.M, ly9Var.H, rectF, rectF);
            rect.set(ly9Var.y.getBounds());
            ly9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            ly9Var.y.s(V1);
            ly9Var.y.setAlpha((int) ((1.0f - ly9Var.M) * 255.0f));
            ly9Var.y.draw(canvas);
            ly9Var.y.setBounds(rect);
            rectF.inset(cn.M(7.0f), cn.M(7.0f));
            canvas.drawRoundRect(rectF, V1, V1, paint);
            if (ly9Var.w != null) {
                canvas.save();
                canvas.translate(cn.Y1(ly9Var.M, ly9Var.K[0], ly9Var.L[0]), cn.Y1(ly9Var.M, ly9Var.K[1], ly9Var.L[1]));
                canvas.saveLayerAlpha(0.0f, 0.0f, ly9Var.w.getWidth(), ly9Var.w.getHeight(), (int) ((1.0f - ly9Var.M) * 255.0f), 31);
                ly9Var.w.draw(canvas);
                canvas.restore();
                canvas.restore();
                canvas.save();
                canvas.translate(cn.V1(rectF.right, (ly9Var.C0.getX() + (ly9Var.e0.getX() + (ly9Var.d0.getX() + ly9Var.c0.getX()))) + ly9Var.C0.getWidth(), ly9Var.M) - ly9Var.w.s2.getWidth(), cn.V1(rectF.bottom, (ly9Var.C0.getY() + (ly9Var.e0.getY() + (ly9Var.d0.getY() + ly9Var.c0.getY()))) + ly9Var.C0.getHeight(), ly9Var.M) - ly9Var.w.s2.getHeight());
                canvas.saveLayerAlpha(-cn.M(6.0f), -cn.M(6.0f), ly9Var.w.s2.getWidth(), ly9Var.w.s2.getHeight(), (int) ((1.0f - ly9Var.M) * 255.0f), 31);
                ly9Var.w.s2.draw(canvas);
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
        ly9 ly9Var = this.e0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (ly9Var.A0()) {
                ax2.v(null, 2131745561, new d61(ly9Var.b0, ly9Var.getResourceProvider()), 2131623990, 36);
                return true;
            }
        } else if (!ly9Var.T.l3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ey9.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }
}
