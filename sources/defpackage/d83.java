package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class d83 extends ImageView {
    public final byte a;
    public Object b;
    public final Object c;

    public d83(Object obj, Context context, Object obj2, byte b) {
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
                int min = Math.min(View.MeasureSpec.getSize(i), bm.M(360.0f));
                hs5 hs5Var = (hs5) this.c;
                if (hs5Var.a.getHeight() > 0) {
                    min = Math.min(min, Math.max(bm.M(120.0f), ((((hs5Var.a.getHeight() - hs5Var.a.getPaddingTop()) - hs5Var.a.getPaddingBottom()) - frameLayout.getPaddingTop()) - frameLayout.getPaddingBottom()) - bm.M(16.0f)));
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
                f83 f83Var = (f83) this.c;
                if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (f83Var.n || f83Var.f)) {
                    f83Var.n = false;
                    f83Var.f = false;
                    removeCallbacks(f83Var.r);
                    removeCallbacks(f83Var.h);
                }
                super.onTouchEvent(motionEvent);
                return ((GestureDetector) ((ul4) this.b).b).onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    public d83(gd9 gd9Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.c = gd9Var;
    }
}
