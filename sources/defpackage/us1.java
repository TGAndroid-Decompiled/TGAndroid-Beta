package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
public final class us1 implements View.OnTouchListener {
    public final byte a;
    public final int[] b;
    public final Rect c;
    public final Object d;

    public us1(yl5 yl5Var, Rect rect) {
        this.a = (byte) 1;
        this.d = yl5Var;
        this.c = rect;
        this.b = new int[2];
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        cl5 cl5Var;
        byte b = this.a;
        Object obj = this.d;
        int[] iArr = this.b;
        Rect rect = this.c;
        switch (b) {
            case 0:
                yx1 yx1Var = (yx1) obj;
                if (motionEvent.getActionMasked() == 0) {
                    o8 o8Var = yx1Var.o9;
                    if (o8Var != null && o8Var.isShowing()) {
                        View contentView = yx1Var.o9.getContentView();
                        contentView.getLocationInWindow(iArr);
                        int i = iArr[0];
                        rect.set(i, iArr[1], contentView.getMeasuredWidth() + i, contentView.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            yx1Var.S5(true);
                        }
                    }
                } else if (motionEvent.getActionMasked() == 4) {
                    yx1Var.S5(true);
                }
                return false;
            default:
                yl5 yl5Var = (yl5) obj;
                if (motionEvent.getActionMasked() == 0) {
                    cl5 cl5Var2 = yl5Var.T4;
                    if (cl5Var2 != null && cl5Var2.isShowing()) {
                        View contentView2 = yl5Var.T4.getContentView();
                        contentView2.getLocationInWindow(iArr);
                        int i2 = iArr[0];
                        rect.set(i2, iArr[1], contentView2.getMeasuredWidth() + i2, contentView2.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            yl5Var.T4.dismiss();
                        }
                    }
                } else if (motionEvent.getActionMasked() == 4 && (cl5Var = yl5Var.T4) != null && cl5Var.isShowing()) {
                    yl5Var.T4.dismiss();
                }
                return false;
        }
    }

    public us1(yx1 yx1Var, Rect rect) {
        this.a = (byte) 0;
        this.d = yx1Var;
        this.c = rect;
        this.b = new int[2];
    }
}
