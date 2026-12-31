package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class h30 extends FrameLayout {
    public final byte a;
    public final e40 b;

    public h30(e40 e40Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = e40Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        TextView textView;
        byte b = this.a;
        e40 e40Var = this.b;
        switch (b) {
            case 0:
                View[] viewArr = e40Var.f2;
                int E = qp8.E(248.0f, i3 - i, 4);
                for (int i5 = 0; i5 < 5; i5++) {
                    int M = (E * i5) + pm.M((i5 * 48) + 4);
                    int M2 = pm.M(9.0f);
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
                t7 t7Var = e40Var.N1;
                if (t7Var != null && (textView = e40Var.S1) != null) {
                    int left = (textView.getLeft() - pm.M(4.0f)) - t7Var.getMeasuredWidth();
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
                e40 e40Var = this.b;
                if (e40Var.a2.getTag() != null) {
                    e40Var.M0(false, true);
                }
                return true;
            case 2:
                return true;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
