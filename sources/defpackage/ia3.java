package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class ia3 extends ImageView {
    public final byte a;
    public Object b;
    public final Object c;

    public ia3(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                FrameLayout frameLayout = (FrameLayout) this.b;
                int min = Math.min(View.MeasureSpec.getSize(i), cn.M(360.0f));
                hy5 hy5Var = (hy5) this.c;
                if (hy5Var.a.getHeight() > 0) {
                    min = Math.min(min, Math.max(cn.M(120.0f), ((((hy5Var.a.getHeight() - hy5Var.a.getPaddingTop()) - hy5Var.a.getPaddingBottom()) - frameLayout.getPaddingTop()) - frameLayout.getPaddingBottom()) - cn.M(16.0f)));
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), View.MeasureSpec.makeMeasureSpec(min, 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                ka3 ka3Var = (ka3) this.c;
                if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (ka3Var.n || ka3Var.f)) {
                    ka3Var.n = false;
                    ka3Var.f = false;
                    removeCallbacks(ka3Var.r);
                    removeCallbacks(ka3Var.h);
                }
                super.onTouchEvent(motionEvent);
                return ((GestureDetector) ((jo4) this.b).b).onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    public ia3(bl9 bl9Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.c = bl9Var;
    }
}
