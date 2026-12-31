package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
public final class mq1 implements View.OnTouchListener {
    public final byte a;
    public final int[] b;
    public final Rect c;
    public final Object d;

    public mq1(rd5 rd5Var, Rect rect) {
        this.a = (byte) 1;
        this.d = rd5Var;
        this.c = rect;
        this.b = new int[2];
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        yc5 yc5Var;
        byte b = this.a;
        Object obj = this.d;
        int[] iArr = this.b;
        Rect rect = this.c;
        switch (b) {
            case 0:
                wu1 wu1Var = (wu1) obj;
                if (motionEvent.getActionMasked() == 0) {
                    o8 o8Var = wu1Var.p9;
                    if (o8Var != null && o8Var.isShowing()) {
                        View contentView = wu1Var.p9.getContentView();
                        contentView.getLocationInWindow(iArr);
                        int i = iArr[0];
                        rect.set(i, iArr[1], contentView.getMeasuredWidth() + i, contentView.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            wu1Var.T5(true);
                        }
                    }
                } else if (motionEvent.getActionMasked() == 4) {
                    wu1Var.T5(true);
                }
                return false;
            default:
                rd5 rd5Var = (rd5) obj;
                if (motionEvent.getActionMasked() == 0) {
                    yc5 yc5Var2 = rd5Var.T4;
                    if (yc5Var2 != null && yc5Var2.isShowing()) {
                        View contentView2 = rd5Var.T4.getContentView();
                        contentView2.getLocationInWindow(iArr);
                        int i2 = iArr[0];
                        rect.set(i2, iArr[1], contentView2.getMeasuredWidth() + i2, contentView2.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            rd5Var.T4.dismiss();
                        }
                    }
                } else if (motionEvent.getActionMasked() == 4 && (yc5Var = rd5Var.T4) != null && yc5Var.isShowing()) {
                    rd5Var.T4.dismiss();
                }
                return false;
        }
    }

    public mq1(wu1 wu1Var, Rect rect) {
        this.a = (byte) 0;
        this.d = wu1Var;
        this.c = rect;
        this.b = new int[2];
    }
}
