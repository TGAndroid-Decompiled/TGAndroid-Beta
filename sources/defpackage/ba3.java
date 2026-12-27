package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class ba3 extends ImageView {
    public final byte a;
    public Object b;
    public final Object c;

    public ba3(Object obj, Context context, Object obj2, byte b) {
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
                int min = Math.min(View.MeasureSpec.getSize(i), an.M(360.0f));
                cy5 cy5Var = (cy5) this.c;
                if (cy5Var.a.getHeight() > 0) {
                    min = Math.min(min, Math.max(an.M(120.0f), ((((cy5Var.a.getHeight() - cy5Var.a.getPaddingTop()) - cy5Var.a.getPaddingBottom()) - frameLayout.getPaddingTop()) - frameLayout.getPaddingBottom()) - an.M(16.0f)));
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
                da3 da3Var = (da3) this.c;
                if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (da3Var.n || da3Var.f)) {
                    da3Var.n = false;
                    da3Var.f = false;
                    removeCallbacks(da3Var.r);
                    removeCallbacks(da3Var.h);
                }
                super.onTouchEvent(motionEvent);
                return ((GestureDetector) ((hk3) this.b).b).onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    public ba3(vl9 vl9Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.c = vl9Var;
    }
}
