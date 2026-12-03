package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
public final class qq1 implements View.OnTouchListener {
    public final byte a;
    public final int[] b;
    public final Rect c;
    public final Object d;

    public qq1(dd5 dd5Var, Rect rect) {
        this.a = (byte) 1;
        this.d = dd5Var;
        this.c = rect;
        this.b = new int[2];
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        gc5 gc5Var;
        byte b = this.a;
        Object obj = this.d;
        int[] iArr = this.b;
        Rect rect = this.c;
        switch (b) {
            case 0:
                bw1 bw1Var = (bw1) obj;
                if (motionEvent.getActionMasked() == 0) {
                    m8 m8Var = bw1Var.i9;
                    if (m8Var != null && m8Var.isShowing()) {
                        View contentView = bw1Var.i9.getContentView();
                        contentView.getLocationInWindow(iArr);
                        int i = iArr[0];
                        rect.set(i, iArr[1], contentView.getMeasuredWidth() + i, contentView.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            bw1Var.M5(true);
                        }
                    }
                } else if (motionEvent.getActionMasked() == 4) {
                    bw1Var.M5(true);
                }
                return false;
            default:
                dd5 dd5Var = (dd5) obj;
                if (motionEvent.getActionMasked() == 0) {
                    gc5 gc5Var2 = dd5Var.Q4;
                    if (gc5Var2 != null && gc5Var2.isShowing()) {
                        View contentView2 = dd5Var.Q4.getContentView();
                        contentView2.getLocationInWindow(iArr);
                        int i2 = iArr[0];
                        rect.set(i2, iArr[1], contentView2.getMeasuredWidth() + i2, contentView2.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            dd5Var.Q4.dismiss();
                        }
                    }
                } else if (motionEvent.getActionMasked() == 4 && (gc5Var = dd5Var.Q4) != null && gc5Var.isShowing()) {
                    dd5Var.Q4.dismiss();
                }
                return false;
        }
    }

    public qq1(bw1 bw1Var, Rect rect) {
        this.a = (byte) 0;
        this.d = bw1Var;
        this.c = rect;
        this.b = new int[2];
    }
}
