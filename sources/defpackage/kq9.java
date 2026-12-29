package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
public final class kq9 extends uwa {
    public boolean a0;
    public final Paint b0;
    private final Path c0;
    public final RectF d0;
    public final qq9 e0;

    public kq9(qq9 qq9Var, Context context) {
        super(context, null);
        this.e0 = qq9Var;
        this.b0 = new Paint(1);
        this.c0 = new Path();
        this.d0 = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        qq9 qq9Var = this.e0;
        Rect rect = qq9Var.x;
        int q1 = yle.q1(qq9Var.M, qq9Var.getThemedColor(yle.X5));
        Paint paint = this.b0;
        paint.setColor(q1);
        if (qq9Var.I && qq9Var.y != null) {
            RectF rectF = this.d0;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            rectF.inset(-nm.M(7.0f), -nm.M(7.0f));
            float V1 = nm.V1(nm.O(22.0f), 0.0f, qq9Var.M);
            nm.Z1(qq9Var.M, qq9Var.H, rectF, rectF);
            rect.set(qq9Var.y.getBounds());
            qq9Var.y.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            qq9Var.y.s(V1);
            qq9Var.y.setAlpha((int) ((1.0f - qq9Var.M) * 255.0f));
            qq9Var.y.draw(canvas);
            qq9Var.y.setBounds(rect);
            rectF.inset(nm.M(7.0f), nm.M(7.0f));
            canvas.drawRoundRect(rectF, V1, V1, paint);
            if (qq9Var.w != null) {
                canvas.save();
                canvas.translate(nm.Y1(qq9Var.M, qq9Var.K[0], qq9Var.L[0]), nm.Y1(qq9Var.M, qq9Var.K[1], qq9Var.L[1]));
                canvas.saveLayerAlpha(0.0f, 0.0f, qq9Var.w.getWidth(), qq9Var.w.getHeight(), (int) ((1.0f - qq9Var.M) * 255.0f), 31);
                qq9Var.w.draw(canvas);
                canvas.restore();
                canvas.restore();
                canvas.save();
                canvas.translate(nm.V1(rectF.right, (qq9Var.C0.getX() + (qq9Var.e0.getX() + (qq9Var.d0.getX() + qq9Var.c0.getX()))) + qq9Var.C0.getWidth(), qq9Var.M) - qq9Var.w.s2.getWidth(), nm.V1(rectF.bottom, (qq9Var.C0.getY() + (qq9Var.e0.getY() + (qq9Var.d0.getY() + qq9Var.c0.getY()))) + qq9Var.C0.getHeight(), qq9Var.M) - qq9Var.w.s2.getHeight());
                canvas.saveLayerAlpha(-nm.M(6.0f), -nm.M(6.0f), qq9Var.w.s2.getWidth(), qq9Var.w.s2.getHeight(), (int) ((1.0f - qq9Var.M) * 255.0f), 31);
                qq9Var.w.s2.draw(canvas);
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
        qq9 qq9Var = this.e0;
        if (action == 0 && keyEvent.getKeyCode() == 47 && keyEvent.isCtrlPressed()) {
            if (qq9Var.A0()) {
                eu2.v(null, 2131745531, new v41(qq9Var.b0, qq9Var.getResourceProvider()), 2131623990, 36);
                return true;
            }
        } else if (!qq9Var.T.m3(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kq9.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }
}
