package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
public final class bm9 extends psa {
    public boolean q0;
    public final Paint r0;
    private final Path s0;
    public final RectF t0;
    public final hm9 u0;

    public bm9(hm9 hm9Var, Context context) {
        super(context, null);
        this.u0 = hm9Var;
        this.r0 = new Paint(1);
        this.s0 = new Path();
        this.t0 = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        hm9 hm9Var = this.u0;
        Rect rect = hm9Var.x;
        int p1 = xtb.p1(hm9Var.J, hm9Var.getThemedColor(xtb.d6));
        Paint paint = this.r0;
        paint.setColor(p1);
        if (hm9Var.F && hm9Var.y != null) {
            RectF rectF = this.t0;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            rectF.inset(-ol.M(7.0f), -ol.M(7.0f));
            float S1 = ol.S1(ol.O(22.0f), 0.0f, hm9Var.J);
            ol.W1(hm9Var.J, hm9Var.E, rectF, rectF);
            rect.set(hm9Var.y.getBounds());
            hm9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            hm9Var.y.s(S1);
            hm9Var.y.setAlpha((int) ((1.0f - hm9Var.J) * 255.0f));
            hm9Var.y.draw(canvas);
            hm9Var.y.setBounds(rect);
            rectF.inset(ol.M(7.0f), ol.M(7.0f));
            canvas.drawRoundRect(rectF, S1, S1, paint);
            if (hm9Var.w != null) {
                canvas.save();
                canvas.translate(ol.V1(hm9Var.J, hm9Var.H[0], hm9Var.I[0]), ol.V1(hm9Var.J, hm9Var.H[1], hm9Var.I[1]));
                canvas.saveLayerAlpha(0.0f, 0.0f, hm9Var.w.getWidth(), hm9Var.w.getHeight(), (int) ((1.0f - hm9Var.J) * 255.0f), 31);
                hm9Var.w.draw(canvas);
                canvas.restore();
                canvas.restore();
                canvas.save();
                canvas.translate(ol.S1(rectF.right, (hm9Var.z0.getX() + (hm9Var.b0.getX() + (hm9Var.a0.getX() + hm9Var.Z.getX()))) + hm9Var.z0.getWidth(), hm9Var.J) - hm9Var.w.p2.getWidth(), ol.S1(rectF.bottom, (hm9Var.z0.getY() + (hm9Var.b0.getY() + (hm9Var.a0.getY() + hm9Var.Z.getY()))) + hm9Var.z0.getHeight(), hm9Var.J) - hm9Var.w.p2.getHeight());
                canvas.saveLayerAlpha(-ol.M(6.0f), -ol.M(6.0f), hm9Var.w.p2.getWidth(), hm9Var.w.p2.getHeight(), (int) ((1.0f - hm9Var.J) * 255.0f), 31);
                hm9Var.w.p2.draw(canvas);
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
        hm9 hm9Var = this.u0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (hm9Var.s0()) {
                wt2.v(null, 2131745717, new b41(hm9Var.Y, hm9Var.getResourceProvider()), 2131623990, 36);
                return true;
            }
        } else if (!hm9Var.Q.k3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm9.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }
}
