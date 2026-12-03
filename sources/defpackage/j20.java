package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class j20 extends FrameLayout {
    public final byte a;
    public final g30 b;

    public j20(g30 g30Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = g30Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        TextView textView;
        byte b = this.a;
        g30 g30Var = this.b;
        switch (b) {
            case 0:
                View[] viewArr = g30Var.c2;
                int D = op8.D(248.0f, i3 - i, 4);
                for (int i5 = 0; i5 < 5; i5++) {
                    int M = (D * i5) + pl.M((i5 * 48) + 4);
                    int M2 = pl.M(9.0f);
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
                r7 r7Var = g30Var.K1;
                if (r7Var != null && (textView = g30Var.P1) != null) {
                    int left = (textView.getLeft() - pl.M(4.0f)) - r7Var.getMeasuredWidth();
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
                g30 g30Var = this.b;
                if (g30Var.X1.getTag() != null) {
                    g30Var.L0(false, true);
                }
                return true;
            case 2:
                return true;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
