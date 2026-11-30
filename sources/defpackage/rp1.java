package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
public final class rp1 implements View.OnTouchListener {
    public final byte a;
    public final int[] b;
    public final Rect c;
    public final Object d;

    public rp1(lb5 lb5Var, Rect rect) {
        this.a = (byte) 1;
        this.d = lb5Var;
        this.c = rect;
        this.b = new int[2];
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        pa5 pa5Var;
        byte b = this.a;
        Object obj = this.d;
        int[] iArr = this.b;
        Rect rect = this.c;
        switch (b) {
            case 0:
                cv1 cv1Var = (cv1) obj;
                if (motionEvent.getActionMasked() == 0) {
                    m8 m8Var = cv1Var.i9;
                    if (m8Var != null && m8Var.isShowing()) {
                        View contentView = cv1Var.i9.getContentView();
                        contentView.getLocationInWindow(iArr);
                        int i = iArr[0];
                        rect.set(i, iArr[1], contentView.getMeasuredWidth() + i, contentView.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            cv1Var.L5(true);
                        }
                    }
                } else if (motionEvent.getActionMasked() == 4) {
                    cv1Var.L5(true);
                }
                return false;
            default:
                lb5 lb5Var = (lb5) obj;
                if (motionEvent.getActionMasked() == 0) {
                    pa5 pa5Var2 = lb5Var.U4;
                    if (pa5Var2 != null && pa5Var2.isShowing()) {
                        View contentView2 = lb5Var.U4.getContentView();
                        contentView2.getLocationInWindow(iArr);
                        int i2 = iArr[0];
                        rect.set(i2, iArr[1], contentView2.getMeasuredWidth() + i2, contentView2.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            lb5Var.U4.dismiss();
                        }
                    }
                } else if (motionEvent.getActionMasked() == 4 && (pa5Var = lb5Var.U4) != null && pa5Var.isShowing()) {
                    lb5Var.U4.dismiss();
                }
                return false;
        }
    }

    public rp1(cv1 cv1Var, Rect rect) {
        this.a = (byte) 0;
        this.d = cv1Var;
        this.c = rect;
        this.b = new int[2];
    }
}
