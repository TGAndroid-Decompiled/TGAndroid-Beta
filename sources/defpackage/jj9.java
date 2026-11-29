package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
public final class jj9 extends rpa {
    public boolean m0;
    public final Paint n0;
    private final Path o0;
    public final RectF p0;
    public final qj9 q0;

    public jj9(qj9 qj9Var, Context context) {
        super(context, null);
        this.q0 = qj9Var;
        this.n0 = new Paint(1);
        this.o0 = new Path();
        this.p0 = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        qj9 qj9Var = this.q0;
        Rect rect = qj9Var.x;
        int p1 = brb.p1(qj9Var.J, qj9Var.getThemedColor(brb.d6));
        Paint paint = this.n0;
        paint.setColor(p1);
        if (qj9Var.F && qj9Var.y != null) {
            RectF rectF = this.p0;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            rectF.inset(-hm.L(7.0f), -hm.L(7.0f));
            float R1 = hm.R1(hm.N(22.0f), 0.0f, qj9Var.J);
            hm.X1(qj9Var.E, rectF, qj9Var.J, rectF);
            rect.set(qj9Var.y.getBounds());
            qj9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            qj9Var.y.s(R1);
            qj9Var.y.setAlpha((int) ((1.0f - qj9Var.J) * 255.0f));
            qj9Var.y.draw(canvas);
            qj9Var.y.setBounds(rect);
            rectF.inset(hm.L(7.0f), hm.L(7.0f));
            canvas.drawRoundRect(rectF, R1, R1, paint);
            if (qj9Var.w != null) {
                canvas.save();
                canvas.translate(hm.U1(qj9Var.J, qj9Var.H[0], qj9Var.I[0]), hm.U1(qj9Var.J, qj9Var.H[1], qj9Var.I[1]));
                canvas.saveLayerAlpha(0.0f, 0.0f, qj9Var.w.getWidth(), qj9Var.w.getHeight(), (int) ((1.0f - qj9Var.J) * 255.0f), 31);
                qj9Var.w.draw(canvas);
                canvas.restore();
                canvas.restore();
                canvas.save();
                canvas.translate(hm.R1(rectF.right, (qj9Var.z0.getX() + (qj9Var.b0.getX() + (qj9Var.a0.getX() + qj9Var.Z.getX()))) + qj9Var.z0.getWidth(), qj9Var.J) - qj9Var.w.p2.getWidth(), hm.R1(rectF.bottom, (qj9Var.z0.getY() + (qj9Var.b0.getY() + (qj9Var.a0.getY() + qj9Var.Z.getY()))) + qj9Var.z0.getHeight(), qj9Var.J) - qj9Var.w.p2.getHeight());
                canvas.saveLayerAlpha(-hm.L(6.0f), -hm.L(6.0f), qj9Var.w.p2.getWidth(), qj9Var.w.p2.getHeight(), (int) ((1.0f - qj9Var.J) * 255.0f), 31);
                qj9Var.w.p2.draw(canvas);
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
        qj9 qj9Var = this.q0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (qj9Var.s0()) {
                ht2.v(null, 2131745698, new d41(qj9Var.Y, qj9Var.getResourceProvider()), 2131623990, 36);
                return true;
            }
        } else if (!qj9Var.Q.f3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj9.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }
}
