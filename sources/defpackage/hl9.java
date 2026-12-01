package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
public final class hl9 extends sra {
    public boolean m0;
    public final Paint n0;
    private final Path o0;
    public final RectF p0;
    public final nl9 q0;

    public hl9(nl9 nl9Var, Context context) {
        super(context, null);
        this.q0 = nl9Var;
        this.n0 = new Paint(1);
        this.o0 = new Path();
        this.p0 = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        nl9 nl9Var = this.q0;
        Rect rect = nl9Var.x;
        int p1 = zsb.p1(nl9Var.J, nl9Var.getThemedColor(zsb.d6));
        Paint paint = this.n0;
        paint.setColor(p1);
        if (nl9Var.F && nl9Var.y != null) {
            RectF rectF = this.p0;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            rectF.inset(-gl.M(7.0f), -gl.M(7.0f));
            float S1 = gl.S1(gl.O(22.0f), 0.0f, nl9Var.J);
            gl.W1(nl9Var.J, nl9Var.E, rectF, rectF);
            rect.set(nl9Var.y.getBounds());
            nl9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            nl9Var.y.s(S1);
            nl9Var.y.setAlpha((int) ((1.0f - nl9Var.J) * 255.0f));
            nl9Var.y.draw(canvas);
            nl9Var.y.setBounds(rect);
            rectF.inset(gl.M(7.0f), gl.M(7.0f));
            canvas.drawRoundRect(rectF, S1, S1, paint);
            if (nl9Var.w != null) {
                canvas.save();
                canvas.translate(gl.V1(nl9Var.J, nl9Var.H[0], nl9Var.I[0]), gl.V1(nl9Var.J, nl9Var.H[1], nl9Var.I[1]));
                canvas.saveLayerAlpha(0.0f, 0.0f, nl9Var.w.getWidth(), nl9Var.w.getHeight(), (int) ((1.0f - nl9Var.J) * 255.0f), 31);
                nl9Var.w.draw(canvas);
                canvas.restore();
                canvas.restore();
                canvas.save();
                canvas.translate(gl.S1(rectF.right, (nl9Var.z0.getX() + (nl9Var.b0.getX() + (nl9Var.a0.getX() + nl9Var.Z.getX()))) + nl9Var.z0.getWidth(), nl9Var.J) - nl9Var.w.p2.getWidth(), gl.S1(rectF.bottom, (nl9Var.z0.getY() + (nl9Var.b0.getY() + (nl9Var.a0.getY() + nl9Var.Z.getY()))) + nl9Var.z0.getHeight(), nl9Var.J) - nl9Var.w.p2.getHeight());
                canvas.saveLayerAlpha(-gl.M(6.0f), -gl.M(6.0f), nl9Var.w.p2.getWidth(), nl9Var.w.p2.getHeight(), (int) ((1.0f - nl9Var.J) * 255.0f), 31);
                nl9Var.w.p2.draw(canvas);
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
        nl9 nl9Var = this.q0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (nl9Var.r0()) {
                et2.u(null, 2131745722, new p31(nl9Var.Y, nl9Var.getResourceProvider()), 2131623990, 36);
                return true;
            }
        } else if (!nl9Var.Q.j3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl9.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }
}
