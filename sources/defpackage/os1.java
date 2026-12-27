package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
public final class os1 implements View.OnTouchListener {
    public final byte a;
    public final int[] b;
    public final Rect c;
    public final Object d;

    public os1(pl5 pl5Var, Rect rect) {
        this.a = (byte) 1;
        this.d = pl5Var;
        this.c = rect;
        this.b = new int[2];
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        tk5 tk5Var;
        byte b = this.a;
        Object obj = this.d;
        int[] iArr = this.b;
        Rect rect = this.c;
        switch (b) {
            case 0:
                rx1 rx1Var = (rx1) obj;
                if (motionEvent.getActionMasked() == 0) {
                    o8 o8Var = rx1Var.p9;
                    if (o8Var != null && o8Var.isShowing()) {
                        View contentView = rx1Var.p9.getContentView();
                        contentView.getLocationInWindow(iArr);
                        int i = iArr[0];
                        rect.set(i, iArr[1], contentView.getMeasuredWidth() + i, contentView.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            rx1Var.T5(true);
                        }
                    }
                } else if (motionEvent.getActionMasked() == 4) {
                    rx1Var.T5(true);
                }
                return false;
            default:
                pl5 pl5Var = (pl5) obj;
                if (motionEvent.getActionMasked() == 0) {
                    tk5 tk5Var2 = pl5Var.T4;
                    if (tk5Var2 != null && tk5Var2.isShowing()) {
                        View contentView2 = pl5Var.T4.getContentView();
                        contentView2.getLocationInWindow(iArr);
                        int i2 = iArr[0];
                        rect.set(i2, iArr[1], contentView2.getMeasuredWidth() + i2, contentView2.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            pl5Var.T4.dismiss();
                        }
                    }
                } else if (motionEvent.getActionMasked() == 4 && (tk5Var = pl5Var.T4) != null && tk5Var.isShowing()) {
                    pl5Var.T4.dismiss();
                }
                return false;
        }
    }

    public os1(rx1 rx1Var, Rect rect) {
        this.a = (byte) 0;
        this.d = rx1Var;
        this.c = rect;
        this.b = new int[2];
    }
}
