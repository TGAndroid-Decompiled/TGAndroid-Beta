package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
public final class ll9 extends wra {
    public boolean m0;
    public final Paint n0;
    private final Path o0;
    public final RectF p0;
    public final rl9 q0;

    public ll9(rl9 rl9Var, Context context) {
        super(context, null);
        this.q0 = rl9Var;
        this.n0 = new Paint(1);
        this.o0 = new Path();
        this.p0 = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        rl9 rl9Var = this.q0;
        Rect rect = rl9Var.x;
        int p1 = etb.p1(rl9Var.J, rl9Var.getThemedColor(etb.d6));
        Paint paint = this.n0;
        paint.setColor(p1);
        if (rl9Var.F && rl9Var.y != null) {
            RectF rectF = this.p0;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            rectF.inset(-gl.M(7.0f), -gl.M(7.0f));
            float S1 = gl.S1(gl.O(22.0f), 0.0f, rl9Var.J);
            gl.W1(rl9Var.J, rl9Var.E, rectF, rectF);
            rect.set(rl9Var.y.getBounds());
            rl9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            rl9Var.y.s(S1);
            rl9Var.y.setAlpha((int) ((1.0f - rl9Var.J) * 255.0f));
            rl9Var.y.draw(canvas);
            rl9Var.y.setBounds(rect);
            rectF.inset(gl.M(7.0f), gl.M(7.0f));
            canvas.drawRoundRect(rectF, S1, S1, paint);
            if (rl9Var.w != null) {
                canvas.save();
                canvas.translate(gl.V1(rl9Var.J, rl9Var.H[0], rl9Var.I[0]), gl.V1(rl9Var.J, rl9Var.H[1], rl9Var.I[1]));
                canvas.saveLayerAlpha(0.0f, 0.0f, rl9Var.w.getWidth(), rl9Var.w.getHeight(), (int) ((1.0f - rl9Var.J) * 255.0f), 31);
                rl9Var.w.draw(canvas);
                canvas.restore();
                canvas.restore();
                canvas.save();
                canvas.translate(gl.S1(rectF.right, (rl9Var.z0.getX() + (rl9Var.b0.getX() + (rl9Var.a0.getX() + rl9Var.Z.getX()))) + rl9Var.z0.getWidth(), rl9Var.J) - rl9Var.w.p2.getWidth(), gl.S1(rectF.bottom, (rl9Var.z0.getY() + (rl9Var.b0.getY() + (rl9Var.a0.getY() + rl9Var.Z.getY()))) + rl9Var.z0.getHeight(), rl9Var.J) - rl9Var.w.p2.getHeight());
                canvas.saveLayerAlpha(-gl.M(6.0f), -gl.M(6.0f), rl9Var.w.p2.getWidth(), rl9Var.w.p2.getHeight(), (int) ((1.0f - rl9Var.J) * 255.0f), 31);
                rl9Var.w.p2.draw(canvas);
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
        rl9 rl9Var = this.q0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (rl9Var.s0()) {
                et2.u(null, 2131745720, new p31(rl9Var.Y, rl9Var.getResourceProvider()), 2131623990, 36);
                return true;
            }
        } else if (!rl9Var.Q.j3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ll9.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }
}
