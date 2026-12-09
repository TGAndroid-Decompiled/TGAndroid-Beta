package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
public final class mo9 extends hva {
    public boolean T;
    public final Paint U;
    private final Path V;
    public final RectF W;
    public final so9 a0;

    public mo9(so9 so9Var, Context context) {
        super(context, null);
        this.a0 = so9Var;
        this.U = new Paint(1);
        this.V = new Path();
        this.W = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        so9 so9Var = this.a0;
        Rect rect = so9Var.x;
        int r1 = nwb.r1(so9Var.J, so9Var.getThemedColor(nwb.d6));
        Paint paint = this.U;
        paint.setColor(r1);
        if (so9Var.F && so9Var.y != null) {
            RectF rectF = this.W;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            rectF.inset(-bm.M(7.0f), -bm.M(7.0f));
            float U1 = bm.U1(bm.O(22.0f), 0.0f, so9Var.J);
            bm.Y1(so9Var.J, so9Var.E, rectF, rectF);
            rect.set(so9Var.y.getBounds());
            so9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            so9Var.y.s(U1);
            so9Var.y.setAlpha((int) ((1.0f - so9Var.J) * 255.0f));
            so9Var.y.draw(canvas);
            so9Var.y.setBounds(rect);
            rectF.inset(bm.M(7.0f), bm.M(7.0f));
            canvas.drawRoundRect(rectF, U1, U1, paint);
            if (so9Var.w != null) {
                canvas.save();
                canvas.translate(bm.X1(so9Var.J, so9Var.H[0], so9Var.I[0]), bm.X1(so9Var.J, so9Var.H[1], so9Var.I[1]));
                canvas.saveLayerAlpha(0.0f, 0.0f, so9Var.w.getWidth(), so9Var.w.getHeight(), (int) ((1.0f - so9Var.J) * 255.0f), 31);
                so9Var.w.draw(canvas);
                canvas.restore();
                canvas.restore();
                canvas.save();
                canvas.translate(bm.U1(rectF.right, (so9Var.z0.getX() + (so9Var.b0.getX() + (so9Var.a0.getX() + so9Var.Z.getX()))) + so9Var.z0.getWidth(), so9Var.J) - so9Var.w.p2.getWidth(), bm.U1(rectF.bottom, (so9Var.z0.getY() + (so9Var.b0.getY() + (so9Var.a0.getY() + so9Var.Z.getY()))) + so9Var.z0.getHeight(), so9Var.J) - so9Var.w.p2.getHeight());
                canvas.saveLayerAlpha(-bm.M(6.0f), -bm.M(6.0f), so9Var.w.p2.getWidth(), so9Var.w.p2.getHeight(), (int) ((1.0f - so9Var.J) * 255.0f), 31);
                so9Var.w.p2.draw(canvas);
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
        so9 so9Var = this.a0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (so9Var.s0()) {
                lu2.u(null, 2131745666, new m41(so9Var.Y, so9Var.getResourceProvider()), 2131623990, 36);
                return true;
            }
        } else if (!so9Var.Q.k3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mo9.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }
}
