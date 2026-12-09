package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
public final class br1 implements View.OnTouchListener {
    public final byte a;
    public final int[] b;
    public final Rect c;
    public final Object d;

    public br1(xe5 xe5Var, Rect rect) {
        this.a = (byte) 1;
        this.d = xe5Var;
        this.c = rect;
        this.b = new int[2];
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        be5 be5Var;
        byte b = this.a;
        Object obj = this.d;
        int[] iArr = this.b;
        Rect rect = this.c;
        switch (b) {
            case 0:
                kw1 kw1Var = (kw1) obj;
                if (motionEvent.getActionMasked() == 0) {
                    o8 o8Var = kw1Var.i9;
                    if (o8Var != null && o8Var.isShowing()) {
                        View contentView = kw1Var.i9.getContentView();
                        contentView.getLocationInWindow(iArr);
                        int i = iArr[0];
                        rect.set(i, iArr[1], contentView.getMeasuredWidth() + i, contentView.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            kw1Var.M5(true);
                        }
                    }
                } else if (motionEvent.getActionMasked() == 4) {
                    kw1Var.M5(true);
                }
                return false;
            default:
                xe5 xe5Var = (xe5) obj;
                if (motionEvent.getActionMasked() == 0) {
                    be5 be5Var2 = xe5Var.Q4;
                    if (be5Var2 != null && be5Var2.isShowing()) {
                        View contentView2 = xe5Var.Q4.getContentView();
                        contentView2.getLocationInWindow(iArr);
                        int i2 = iArr[0];
                        rect.set(i2, iArr[1], contentView2.getMeasuredWidth() + i2, contentView2.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            xe5Var.Q4.dismiss();
                        }
                    }
                } else if (motionEvent.getActionMasked() == 4 && (be5Var = xe5Var.Q4) != null && be5Var.isShowing()) {
                    xe5Var.Q4.dismiss();
                }
                return false;
        }
    }

    public br1(kw1 kw1Var, Rect rect) {
        this.a = (byte) 0;
        this.d = kw1Var;
        this.c = rect;
        this.b = new int[2];
    }
}
