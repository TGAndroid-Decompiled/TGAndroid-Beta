package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class p73 extends ImageView {
    public final byte a;
    public Object b;
    public final Object c;

    public p73(Object obj, Context context, Object obj2, byte b) {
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
                int min = Math.min(View.MeasureSpec.getSize(i), am.M(360.0f));
                mr5 mr5Var = (mr5) this.c;
                if (mr5Var.a.getHeight() > 0) {
                    min = Math.min(min, Math.max(am.M(120.0f), ((((mr5Var.a.getHeight() - mr5Var.a.getPaddingTop()) - mr5Var.a.getPaddingBottom()) - frameLayout.getPaddingTop()) - frameLayout.getPaddingBottom()) - am.M(16.0f)));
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
                r73 r73Var = (r73) this.c;
                if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (r73Var.n || r73Var.f)) {
                    r73Var.n = false;
                    r73Var.f = false;
                    removeCallbacks(r73Var.r);
                    removeCallbacks(r73Var.h);
                }
                super.onTouchEvent(motionEvent);
                return ((GestureDetector) ((dd3) this.b).b).onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    public p73(ec9 ec9Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.c = ec9Var;
    }
}
