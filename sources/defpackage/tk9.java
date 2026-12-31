package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
public final class tk9 extends cqa {
    public boolean a0;
    public final Paint b0;
    private final Path c0;
    public final RectF d0;
    public final zk9 e0;

    public tk9(zk9 zk9Var, Context context) {
        super(context, null);
        this.e0 = zk9Var;
        this.b0 = new Paint(1);
        this.c0 = new Path();
        this.d0 = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        zk9 zk9Var = this.e0;
        Rect rect = zk9Var.x;
        int q1 = ave.q1(zk9Var.M, zk9Var.getThemedColor(ave.X5));
        Paint paint = this.b0;
        paint.setColor(q1);
        if (zk9Var.I && zk9Var.y != null) {
            RectF rectF = this.d0;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            rectF.inset(-pm.M(7.0f), -pm.M(7.0f));
            float V1 = pm.V1(pm.O(22.0f), 0.0f, zk9Var.M);
            pm.Z1(zk9Var.M, zk9Var.H, rectF, rectF);
            rect.set(zk9Var.y.getBounds());
            zk9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            zk9Var.y.s(V1);
            zk9Var.y.setAlpha((int) ((1.0f - zk9Var.M) * 255.0f));
            zk9Var.y.draw(canvas);
            zk9Var.y.setBounds(rect);
            rectF.inset(pm.M(7.0f), pm.M(7.0f));
            canvas.drawRoundRect(rectF, V1, V1, paint);
            if (zk9Var.w != null) {
                canvas.save();
                canvas.translate(pm.Y1(zk9Var.M, zk9Var.K[0], zk9Var.L[0]), pm.Y1(zk9Var.M, zk9Var.K[1], zk9Var.L[1]));
                canvas.saveLayerAlpha(0.0f, 0.0f, zk9Var.w.getWidth(), zk9Var.w.getHeight(), (int) ((1.0f - zk9Var.M) * 255.0f), 31);
                zk9Var.w.draw(canvas);
                canvas.restore();
                canvas.restore();
                canvas.save();
                canvas.translate(pm.V1(rectF.right, (zk9Var.C0.getX() + (zk9Var.e0.getX() + (zk9Var.d0.getX() + zk9Var.c0.getX()))) + zk9Var.C0.getWidth(), zk9Var.M) - zk9Var.w.s2.getWidth(), pm.V1(rectF.bottom, (zk9Var.C0.getY() + (zk9Var.e0.getY() + (zk9Var.d0.getY() + zk9Var.c0.getY()))) + zk9Var.C0.getHeight(), zk9Var.M) - zk9Var.w.s2.getHeight());
                canvas.saveLayerAlpha(-pm.M(6.0f), -pm.M(6.0f), zk9Var.w.s2.getWidth(), zk9Var.w.s2.getHeight(), (int) ((1.0f - zk9Var.M) * 255.0f), 31);
                zk9Var.w.s2.draw(canvas);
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
        zk9 zk9Var = this.e0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (zk9Var.z0()) {
                os2.v(null, 2131745531, new j41(zk9Var.b0, zk9Var.getResourceProvider()), 2131623990, 36);
                return true;
            }
        } else if (!zk9Var.T.m3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tk9.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }
}
