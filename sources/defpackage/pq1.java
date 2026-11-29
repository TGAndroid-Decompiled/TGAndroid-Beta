package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
public final class pq1 implements View.OnTouchListener {
    public final byte a;
    public final int[] b;
    public final Rect c;
    public final Object d;

    public pq1(db5 db5Var, Rect rect) {
        this.a = (byte) 1;
        this.d = db5Var;
        this.c = rect;
        this.b = new int[2];
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ga5 ga5Var;
        byte b = this.a;
        Object obj = this.d;
        int[] iArr = this.b;
        Rect rect = this.c;
        switch (b) {
            case 0:
                zv1 zv1Var = (zv1) obj;
                if (motionEvent.getActionMasked() == 0) {
                    m8 m8Var = zv1Var.h9;
                    if (m8Var != null && m8Var.isShowing()) {
                        View contentView = zv1Var.h9.getContentView();
                        contentView.getLocationInWindow(iArr);
                        int i = iArr[0];
                        rect.set(i, iArr[1], contentView.getMeasuredWidth() + i, contentView.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            zv1Var.M5(true);
                        }
                    }
                } else if (motionEvent.getActionMasked() == 4) {
                    zv1Var.M5(true);
                }
                return false;
            default:
                db5 db5Var = (db5) obj;
                if (motionEvent.getActionMasked() == 0) {
                    ga5 ga5Var2 = db5Var.U4;
                    if (ga5Var2 != null && ga5Var2.isShowing()) {
                        View contentView2 = db5Var.U4.getContentView();
                        contentView2.getLocationInWindow(iArr);
                        int i2 = iArr[0];
                        rect.set(i2, iArr[1], contentView2.getMeasuredWidth() + i2, contentView2.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            db5Var.U4.dismiss();
                        }
                    }
                } else if (motionEvent.getActionMasked() == 4 && (ga5Var = db5Var.U4) != null && ga5Var.isShowing()) {
                    db5Var.U4.dismiss();
                }
                return false;
        }
    }

    public pq1(zv1 zv1Var, Rect rect) {
        this.a = (byte) 0;
        this.d = zv1Var;
        this.c = rect;
        this.b = new int[2];
    }
}
