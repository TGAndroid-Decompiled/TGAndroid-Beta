package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
public final class ss1 implements View.OnTouchListener {
    public final byte a;
    public final int[] b;
    public final Rect c;
    public final Object d;

    public ss1(ul5 ul5Var, Rect rect) {
        this.a = (byte) 1;
        this.d = ul5Var;
        this.c = rect;
        this.b = new int[2];
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        yk5 yk5Var;
        byte b = this.a;
        Object obj = this.d;
        int[] iArr = this.b;
        Rect rect = this.c;
        switch (b) {
            case 0:
                wx1 wx1Var = (wx1) obj;
                if (motionEvent.getActionMasked() == 0) {
                    o8 o8Var = wx1Var.o9;
                    if (o8Var != null && o8Var.isShowing()) {
                        View contentView = wx1Var.o9.getContentView();
                        contentView.getLocationInWindow(iArr);
                        int i = iArr[0];
                        rect.set(i, iArr[1], contentView.getMeasuredWidth() + i, contentView.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            wx1Var.S5(true);
                        }
                    }
                } else if (motionEvent.getActionMasked() == 4) {
                    wx1Var.S5(true);
                }
                return false;
            default:
                ul5 ul5Var = (ul5) obj;
                if (motionEvent.getActionMasked() == 0) {
                    yk5 yk5Var2 = ul5Var.T4;
                    if (yk5Var2 != null && yk5Var2.isShowing()) {
                        View contentView2 = ul5Var.T4.getContentView();
                        contentView2.getLocationInWindow(iArr);
                        int i2 = iArr[0];
                        rect.set(i2, iArr[1], contentView2.getMeasuredWidth() + i2, contentView2.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            ul5Var.T4.dismiss();
                        }
                    }
                } else if (motionEvent.getActionMasked() == 4 && (yk5Var = ul5Var.T4) != null && yk5Var.isShowing()) {
                    ul5Var.T4.dismiss();
                }
                return false;
        }
    }

    public ss1(wx1 wx1Var, Rect rect) {
        this.a = (byte) 0;
        this.d = wx1Var;
        this.c = rect;
        this.b = new int[2];
    }
}
