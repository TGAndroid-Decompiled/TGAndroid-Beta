package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class i20 extends FrameLayout {
    public final byte a;
    public final f30 b;

    public i20(f30 f30Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = f30Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        TextView textView;
        byte b = this.a;
        f30 f30Var = this.b;
        switch (b) {
            case 0:
                View[] viewArr = f30Var.c2;
                int D = np8.D(248.0f, i3 - i, 4);
                for (int i5 = 0; i5 < 5; i5++) {
                    int M = (D * i5) + ol.M((i5 * 48) + 4);
                    int M2 = ol.M(9.0f);
                    View view = viewArr[i5];
                    view.layout(M, M2, view.getMeasuredWidth() + M, viewArr[i5].getMeasuredHeight() + M2);
                }
                return;
            case 1:
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                r7 r7Var = f30Var.K1;
                if (r7Var != null && (textView = f30Var.P1) != null) {
                    int left = (textView.getLeft() - ol.M(4.0f)) - r7Var.getMeasuredWidth();
                    r7Var.layout(left, r7Var.getTop(), r7Var.getMeasuredWidth() + left, r7Var.getBottom());
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                f30 f30Var = this.b;
                if (f30Var.X1.getTag() != null) {
                    f30Var.L0(false, true);
                }
                return true;
            case 2:
                return true;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
