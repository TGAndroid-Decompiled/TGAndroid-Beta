package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
public final class aj9 extends jpa {
    public boolean g0;
    public final Paint h0;
    private final Path i0;
    public final RectF j0;
    public final gj9 k0;

    public aj9(gj9 gj9Var, Context context) {
        super(context, null);
        this.k0 = gj9Var;
        this.h0 = new Paint(1);
        this.i0 = new Path();
        this.j0 = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        gj9 gj9Var = this.k0;
        Rect rect = gj9Var.x;
        int p1 = pqb.p1(gj9Var.J, gj9Var.getThemedColor(pqb.d6));
        Paint paint = this.h0;
        paint.setColor(p1);
        if (gj9Var.F && gj9Var.y != null) {
            RectF rectF = this.j0;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            rectF.inset(-gl.M(7.0f), -gl.M(7.0f));
            float S1 = gl.S1(gl.O(22.0f), 0.0f, gj9Var.J);
            gl.W1(gj9Var.J, gj9Var.E, rectF, rectF);
            rect.set(gj9Var.y.getBounds());
            gj9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            gj9Var.y.s(S1);
            gj9Var.y.setAlpha((int) ((1.0f - gj9Var.J) * 255.0f));
            gj9Var.y.draw(canvas);
            gj9Var.y.setBounds(rect);
            rectF.inset(gl.M(7.0f), gl.M(7.0f));
            canvas.drawRoundRect(rectF, S1, S1, paint);
            if (gj9Var.w != null) {
                canvas.save();
                canvas.translate(gl.V1(gj9Var.J, gj9Var.H[0], gj9Var.I[0]), gl.V1(gj9Var.J, gj9Var.H[1], gj9Var.I[1]));
                canvas.saveLayerAlpha(0.0f, 0.0f, gj9Var.w.getWidth(), gj9Var.w.getHeight(), (int) ((1.0f - gj9Var.J) * 255.0f), 31);
                gj9Var.w.draw(canvas);
                canvas.restore();
                canvas.restore();
                canvas.save();
                canvas.translate(gl.S1(rectF.right, (gj9Var.z0.getX() + (gj9Var.b0.getX() + (gj9Var.a0.getX() + gj9Var.Z.getX()))) + gj9Var.z0.getWidth(), gj9Var.J) - gj9Var.w.p2.getWidth(), gl.S1(rectF.bottom, (gj9Var.z0.getY() + (gj9Var.b0.getY() + (gj9Var.a0.getY() + gj9Var.Z.getY()))) + gj9Var.z0.getHeight(), gj9Var.J) - gj9Var.w.p2.getHeight());
                canvas.saveLayerAlpha(-gl.M(6.0f), -gl.M(6.0f), gj9Var.w.p2.getWidth(), gj9Var.w.p2.getHeight(), (int) ((1.0f - gj9Var.J) * 255.0f), 31);
                gj9Var.w.p2.draw(canvas);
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
        gj9 gj9Var = this.k0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (gj9Var.q0()) {
                ks2.v(null, 2131745722, new e31(gj9Var.Y, gj9Var.getResourceProvider()), 2131623990, 36);
                return true;
            }
        } else if (!gj9Var.Q.g3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aj9.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }
}
