package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
public final class hk9 extends rqa {
    public boolean m0;
    public final Paint n0;
    private final Path o0;
    public final RectF p0;
    public final nk9 q0;

    public hk9(nk9 nk9Var, Context context) {
        super(context, null);
        this.q0 = nk9Var;
        this.n0 = new Paint(1);
        this.o0 = new Path();
        this.p0 = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        nk9 nk9Var = this.q0;
        Rect rect = nk9Var.x;
        int p1 = xrb.p1(nk9Var.J, nk9Var.getThemedColor(xrb.d6));
        Paint paint = this.n0;
        paint.setColor(p1);
        if (nk9Var.F && nk9Var.y != null) {
            RectF rectF = this.p0;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            rectF.inset(-hl.M(7.0f), -hl.M(7.0f));
            float S1 = hl.S1(hl.O(22.0f), 0.0f, nk9Var.J);
            hl.W1(nk9Var.J, nk9Var.E, rectF, rectF);
            rect.set(nk9Var.y.getBounds());
            nk9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            nk9Var.y.s(S1);
            nk9Var.y.setAlpha((int) ((1.0f - nk9Var.J) * 255.0f));
            nk9Var.y.draw(canvas);
            nk9Var.y.setBounds(rect);
            rectF.inset(hl.M(7.0f), hl.M(7.0f));
            canvas.drawRoundRect(rectF, S1, S1, paint);
            if (nk9Var.w != null) {
                canvas.save();
                canvas.translate(hl.V1(nk9Var.J, nk9Var.H[0], nk9Var.I[0]), hl.V1(nk9Var.J, nk9Var.H[1], nk9Var.I[1]));
                canvas.saveLayerAlpha(0.0f, 0.0f, nk9Var.w.getWidth(), nk9Var.w.getHeight(), (int) ((1.0f - nk9Var.J) * 255.0f), 31);
                nk9Var.w.draw(canvas);
                canvas.restore();
                canvas.restore();
                canvas.save();
                canvas.translate(hl.S1(rectF.right, (nk9Var.z0.getX() + (nk9Var.b0.getX() + (nk9Var.a0.getX() + nk9Var.Z.getX()))) + nk9Var.z0.getWidth(), nk9Var.J) - nk9Var.w.p2.getWidth(), hl.S1(rectF.bottom, (nk9Var.z0.getY() + (nk9Var.b0.getY() + (nk9Var.a0.getY() + nk9Var.Z.getY()))) + nk9Var.z0.getHeight(), nk9Var.J) - nk9Var.w.p2.getHeight());
                canvas.saveLayerAlpha(-hl.M(6.0f), -hl.M(6.0f), nk9Var.w.p2.getWidth(), nk9Var.w.p2.getHeight(), (int) ((1.0f - nk9Var.J) * 255.0f), 31);
                nk9Var.w.p2.draw(canvas);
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
        nk9 nk9Var = this.q0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (nk9Var.r0()) {
                ls2.u(null, 2131745722, new e31(nk9Var.Y, nk9Var.getResourceProvider()), 2131623990, 36);
                return true;
            }
        } else if (!nk9Var.Q.g3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hk9.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }
}
