package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class q53 extends ImageView {
    public final byte a;
    public Object b;
    public final Object c;

    public q53(Object obj, Context context, Object obj2, byte b) {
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
                int min = Math.min(View.MeasureSpec.getSize(i), pm.M(360.0f));
                ip5 ip5Var = (ip5) this.c;
                if (ip5Var.a.getHeight() > 0) {
                    min = Math.min(min, Math.max(pm.M(120.0f), ((((ip5Var.a.getHeight() - ip5Var.a.getPaddingTop()) - ip5Var.a.getPaddingBottom()) - frameLayout.getPaddingTop()) - frameLayout.getPaddingBottom()) - pm.M(16.0f)));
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
                s53 s53Var = (s53) this.c;
                if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (s53Var.n || s53Var.f)) {
                    s53Var.n = false;
                    s53Var.f = false;
                    removeCallbacks(s53Var.r);
                    removeCallbacks(s53Var.h);
                }
                super.onTouchEvent(motionEvent);
                return ((GestureDetector) ((lh3) this.b).b).onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    public q53(c99 c99Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.c = c99Var;
    }
}
