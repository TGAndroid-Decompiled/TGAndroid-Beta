package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
public final class tvb extends uu5 {
    public final ewb d;

    public tvb(ewb ewbVar, Context context) {
        super(context);
        this.d = ewbVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        ewb ewbVar = this.d;
        fn8 currentPeerView = ewbVar.r0.getCurrentPeerView();
        lma lmaVar = ewbVar.x;
        if (lmaVar != null && currentPeerView != null) {
            mm8 mm8Var = currentPeerView.G0;
            lmaVar.setOffset(ewbVar.i0);
            int i = (ewbVar.x.f > 1.0f ? 1 : (ewbVar.x.f == 1.0f ? 0 : -1));
            uvb uvbVar = ewbVar.r0;
            if (i == 0) {
                uvbVar.setVisibility(4);
            } else {
                uvbVar.setVisibility(0);
            }
            ewbVar.r0.B();
            float top = mm8Var.getTop() + currentPeerView.getTop();
            float f2 = ewbVar.x.f;
            getMeasuredHeight();
            getMeasuredHeight();
            if (mm8Var.getMeasuredHeight() > 0) {
                ewbVar.t1 = mm8Var.getMeasuredHeight();
            }
            float V1 = an.V1(1.0f, ewbVar.x.n / ewbVar.t1, f2);
            ewbVar.r0.setPivotY(top);
            ewbVar.r0.setPivotX(getMeasuredWidth() / 2.0f);
            ewbVar.r0.setScaleX(V1);
            ewbVar.r0.setScaleY(V1);
            currentPeerView.z2 = true;
            if (ewbVar.i0 == 0.0f) {
                currentPeerView.M0(0.0f, 0.0f, null);
            } else {
                currentPeerView.M0(f2, V1, ewbVar.x.getCrossfadeToImage());
            }
            currentPeerView.invalidate();
            currentPeerView.c1.b = (int) an.V1(10.0f, 6.0f / f, ewbVar.x.f);
            mm8Var.invalidateOutline();
            ewbVar.r0.setTranslationY((ewbVar.x.b - top) * f2);
        }
        if (currentPeerView != null) {
            ewbVar.g1.setTranslationY(((currentPeerView.G0.getY() + currentPeerView.getY()) - ewbVar.g1.getTop()) - an.M(4.0f));
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        ewb ewbVar = this.d;
        if (!ewbVar.b || ewbVar.c) {
            View rootView = getRootView();
            Rect rect = an.Q;
            getWindowVisibleDisplayFrame(rect);
            int i4 = 0;
            if (rect.bottom != 0 || rect.top != 0) {
                int height = rootView.getHeight();
                if (rect.top != 0) {
                    i3 = an.m;
                } else {
                    i3 = 0;
                }
                i4 = Math.max(0, ((height - i3) - an.s1(rootView)) - (rect.bottom - rect.top));
            }
            ewbVar.g(i4);
            size += ewbVar.t0;
        }
        int size2 = View.MeasureSpec.getSize(i);
        int i5 = (int) ((size2 * 16.0f) / 9.0f);
        uvb uvbVar = ewbVar.r0;
        if (size > i5) {
            uvbVar.getLayoutParams().width = -1;
            size = i5;
        } else {
            int i6 = (int) ((size / 16.0f) * 9.0f);
            uvbVar.getLayoutParams().width = i6;
            size2 = i6;
        }
        ewbVar.C0.getLayoutParams().height = size + 1;
        ewbVar.C0.getLayoutParams().width = size2;
        ((FrameLayout.LayoutParams) ewbVar.C0.getLayoutParams()).topMargin = an.m;
        super.onMeasure(i, i2);
    }
}
