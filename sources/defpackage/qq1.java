package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
public final class qq1 implements View.OnTouchListener {
    public final byte a;
    public final int[] b;
    public final Rect c;
    public final Object d;

    public qq1(nd5 nd5Var, Rect rect) {
        this.a = (byte) 1;
        this.d = nd5Var;
        this.c = rect;
        this.b = new int[2];
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        qc5 qc5Var;
        byte b = this.a;
        Object obj = this.d;
        int[] iArr = this.b;
        Rect rect = this.c;
        switch (b) {
            case 0:
                bw1 bw1Var = (bw1) obj;
                if (motionEvent.getActionMasked() == 0) {
                    n8 n8Var = bw1Var.i9;
                    if (n8Var != null && n8Var.isShowing()) {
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
                nd5 nd5Var = (nd5) obj;
                if (motionEvent.getActionMasked() == 0) {
                    qc5 qc5Var2 = nd5Var.Q4;
                    if (qc5Var2 != null && qc5Var2.isShowing()) {
                        View contentView2 = nd5Var.Q4.getContentView();
                        contentView2.getLocationInWindow(iArr);
                        int i2 = iArr[0];
                        rect.set(i2, iArr[1], contentView2.getMeasuredWidth() + i2, contentView2.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            nd5Var.Q4.dismiss();
                        }
                    }
                } else if (motionEvent.getActionMasked() == 4 && (qc5Var = nd5Var.Q4) != null && qc5Var.isShowing()) {
                    nd5Var.Q4.dismiss();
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
