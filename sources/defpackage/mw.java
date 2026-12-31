package defpackage;

import android.app.Activity;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import org.telegram.ui.l;
public final class mw extends HorizontalScrollView {
    public final byte a;
    public final gm5 b;
    public final FrameLayout c;

    public mw(FrameLayout frameLayout, Activity activity, gm5 gm5Var, byte b) {
        super(activity);
        this.a = b;
        this.c = frameLayout;
        this.b = gm5Var;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
                ((zw) this.c).e.getMeasuredWidth();
                getMeasuredWidth();
                Typeface typeface = pm.a;
                return onInterceptTouchEvent;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                fqe fqeVar = ((zw) this.c).e;
                fqeVar.measure(View.MeasureSpec.makeMeasureSpec((View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight(), 0), i2);
                setMeasuredDimension(View.MeasureSpec.getSize(i), fqeVar.getMeasuredHeight());
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        nw nwVar;
        llc llcVar;
        byte b = this.a;
        FrameLayout frameLayout = this.c;
        gm5 gm5Var = this.b;
        switch (b) {
            case 0:
                super.onScrollChanged(i, i2, i3, i4);
                if (gm5Var.d != null) {
                    gm5Var.d = null;
                    gm5Var.f = null;
                }
                nw nwVar2 = (nw) frameLayout;
                llc llcVar2 = nwVar2.f;
                if (llcVar2 != null && llcVar2.diff && !nwVar2.n) {
                    iy iyVar = nwVar2.b;
                    if (iyVar != null) {
                        iyVar.L = i;
                    }
                    if (nwVar2.getParent() instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) nwVar2.getParent();
                        for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                            View childAt = viewGroup.getChildAt(i5);
                            if (childAt != nwVar2 && (childAt instanceof nw) && (llcVar = (nwVar = (nw) childAt).f) != null && llcVar.diff) {
                                nwVar.n = true;
                                nwVar.d.scrollTo(i, 0);
                                nwVar.n = false;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                super.onScrollChanged(i, i2, i3, i4);
                if (gm5Var.d != null) {
                    gm5Var.d = null;
                    gm5Var.f = null;
                }
                ((zw) frameLayout).a();
                ate ateVar = ((l) gm5Var).T0;
                if (ateVar != null && ateVar.w()) {
                    ateVar.v();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                if (((zw) this.c).e.getMeasuredWidth() <= getMeasuredWidth() - pm.M(36.0f)) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        switch (this.a) {
            case 1:
                l.R(this.b);
                return super.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
            default:
                return super.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
        }
    }
}
