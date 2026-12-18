package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class c30 extends FrameLayout {
    public final byte a;
    public final z30 b;

    public c30(z30 z30Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = z30Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        TextView textView;
        byte b = this.a;
        z30 z30Var = this.b;
        switch (b) {
            case 0:
                View[] viewArr = z30Var.f2;
                int E = wz8.E(248.0f, i3 - i, 4);
                for (int i5 = 0; i5 < 5; i5++) {
                    int M = (E * i5) + cm.M((i5 * 48) + 4);
                    int M2 = cm.M(9.0f);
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
                t7 t7Var = z30Var.N1;
                if (t7Var != null && (textView = z30Var.S1) != null) {
                    int left = (textView.getLeft() - cm.M(4.0f)) - t7Var.getMeasuredWidth();
                    t7Var.layout(left, t7Var.getTop(), t7Var.getMeasuredWidth() + left, t7Var.getBottom());
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                z30 z30Var = this.b;
                if (z30Var.a2.getTag() != null) {
                    z30Var.L0(false, true);
                }
                return true;
            case 2:
                return true;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
