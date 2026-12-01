package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
public final class chb extends tl5 {
    public final nhb d;

    public chb(nhb nhbVar, Context context) {
        super(context);
        this.d = nhbVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        nhb nhbVar = this.d;
        xa8 currentPeerView = nhbVar.o0.getCurrentPeerView();
        b9a b9aVar = nhbVar.x;
        if (b9aVar != null && currentPeerView != null) {
            ca8 ca8Var = currentPeerView.S0;
            b9aVar.setOffset(nhbVar.f0);
            int i = (nhbVar.x.f > 1.0f ? 1 : (nhbVar.x.f == 1.0f ? 0 : -1));
            dhb dhbVar = nhbVar.o0;
            if (i == 0) {
                dhbVar.setVisibility(4);
            } else {
                dhbVar.setVisibility(0);
            }
            nhbVar.o0.B();
            float top = ca8Var.getTop() + currentPeerView.getTop();
            float f2 = nhbVar.x.f;
            getMeasuredHeight();
            getMeasuredHeight();
            if (ca8Var.getMeasuredHeight() > 0) {
                nhbVar.q1 = ca8Var.getMeasuredHeight();
            }
            float S1 = gl.S1(1.0f, nhbVar.x.n / nhbVar.q1, f2);
            nhbVar.o0.setPivotY(top);
            nhbVar.o0.setPivotX(getMeasuredWidth() / 2.0f);
            nhbVar.o0.setScaleX(S1);
            nhbVar.o0.setScaleY(S1);
            currentPeerView.L2 = true;
            if (nhbVar.f0 == 0.0f) {
                currentPeerView.S0(0.0f, 0.0f, null);
            } else {
                currentPeerView.S0(f2, S1, nhbVar.x.getCrossfadeToImage());
            }
            currentPeerView.invalidate();
            currentPeerView.o1.b = (int) gl.S1(10.0f, 6.0f / f, nhbVar.x.f);
            ca8Var.invalidateOutline();
            nhbVar.o0.setTranslationY((nhbVar.x.b - top) * f2);
        }
        if (currentPeerView != null) {
            nhbVar.d1.setTranslationY(((currentPeerView.S0.getY() + currentPeerView.getY()) - nhbVar.d1.getTop()) - gl.M(4.0f));
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        nhb nhbVar = this.d;
        if (!nhbVar.b || nhbVar.c) {
            View rootView = getRootView();
            Rect rect = gl.Q;
            getWindowVisibleDisplayFrame(rect);
            int i4 = 0;
            if (rect.bottom != 0 || rect.top != 0) {
                int height = rootView.getHeight();
                if (rect.top != 0) {
                    i3 = gl.m;
                } else {
                    i3 = 0;
                }
                i4 = Math.max(0, ((height - i3) - gl.p1(rootView)) - (rect.bottom - rect.top));
            }
            nhbVar.g(i4);
            size += nhbVar.q0;
        }
        int size2 = View.MeasureSpec.getSize(i);
        int i5 = (int) ((size2 * 16.0f) / 9.0f);
        dhb dhbVar = nhbVar.o0;
        if (size > i5) {
            dhbVar.getLayoutParams().width = -1;
            size = i5;
        } else {
            int i6 = (int) ((size / 16.0f) * 9.0f);
            dhbVar.getLayoutParams().width = i6;
            size2 = i6;
        }
        nhbVar.z0.getLayoutParams().height = size + 1;
        nhbVar.z0.getLayoutParams().width = size2;
        ((FrameLayout.LayoutParams) nhbVar.z0.getLayoutParams()).topMargin = gl.m;
        super.onMeasure(i, i2);
    }
}
