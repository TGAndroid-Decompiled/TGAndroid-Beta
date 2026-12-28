package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class f73 extends ImageView {
    public final byte a;
    public Object b;
    public final Object c;

    public f73(Object obj, Context context, Object obj2, byte b) {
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
                int min = Math.min(View.MeasureSpec.getSize(i), nm.M(360.0f));
                ns5 ns5Var = (ns5) this.c;
                if (ns5Var.a.getHeight() > 0) {
                    min = Math.min(min, Math.max(nm.M(120.0f), ((((ns5Var.a.getHeight() - ns5Var.a.getPaddingTop()) - ns5Var.a.getPaddingBottom()) - frameLayout.getPaddingTop()) - frameLayout.getPaddingBottom()) - nm.M(16.0f)));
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
                h73 h73Var = (h73) this.c;
                if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (h73Var.n || h73Var.f)) {
                    h73Var.n = false;
                    h73Var.f = false;
                    removeCallbacks(h73Var.r);
                    removeCallbacks(h73Var.h);
                }
                super.onTouchEvent(motionEvent);
                return ((GestureDetector) ((bf3) this.b).b).onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    public f73(vc9 vc9Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.c = vc9Var;
    }
}
