package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
public final class dhb extends sl5 {
    public final ohb d;

    public dhb(ohb ohbVar, Context context) {
        super(context);
        this.d = ohbVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        ohb ohbVar = this.d;
        ya8 currentPeerView = ohbVar.o0.getCurrentPeerView();
        c9a c9aVar = ohbVar.x;
        if (c9aVar != null && currentPeerView != null) {
            da8 da8Var = currentPeerView.S0;
            c9aVar.setOffset(ohbVar.f0);
            int i = (ohbVar.x.f > 1.0f ? 1 : (ohbVar.x.f == 1.0f ? 0 : -1));
            ehb ehbVar = ohbVar.o0;
            if (i == 0) {
                ehbVar.setVisibility(4);
            } else {
                ehbVar.setVisibility(0);
            }
            ohbVar.o0.B();
            float top = da8Var.getTop() + currentPeerView.getTop();
            float f2 = ohbVar.x.f;
            getMeasuredHeight();
            getMeasuredHeight();
            if (da8Var.getMeasuredHeight() > 0) {
                ohbVar.q1 = da8Var.getMeasuredHeight();
            }
            float S1 = gl.S1(1.0f, ohbVar.x.n / ohbVar.q1, f2);
            ohbVar.o0.setPivotY(top);
            ohbVar.o0.setPivotX(getMeasuredWidth() / 2.0f);
            ohbVar.o0.setScaleX(S1);
            ohbVar.o0.setScaleY(S1);
            currentPeerView.L2 = true;
            if (ohbVar.f0 == 0.0f) {
                currentPeerView.S0(0.0f, 0.0f, null);
            } else {
                currentPeerView.S0(f2, S1, ohbVar.x.getCrossfadeToImage());
            }
            currentPeerView.invalidate();
            currentPeerView.o1.b = (int) gl.S1(10.0f, 6.0f / f, ohbVar.x.f);
            da8Var.invalidateOutline();
            ohbVar.o0.setTranslationY((ohbVar.x.b - top) * f2);
        }
        if (currentPeerView != null) {
            ohbVar.d1.setTranslationY(((currentPeerView.S0.getY() + currentPeerView.getY()) - ohbVar.d1.getTop()) - gl.M(4.0f));
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        ohb ohbVar = this.d;
        if (!ohbVar.b || ohbVar.c) {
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
            ohbVar.g(i4);
            size += ohbVar.q0;
        }
        int size2 = View.MeasureSpec.getSize(i);
        int i5 = (int) ((size2 * 16.0f) / 9.0f);
        ehb ehbVar = ohbVar.o0;
        if (size > i5) {
            ehbVar.getLayoutParams().width = -1;
            size = i5;
        } else {
            int i6 = (int) ((size / 16.0f) * 9.0f);
            ehbVar.getLayoutParams().width = i6;
            size2 = i6;
        }
        ohbVar.z0.getLayoutParams().height = size + 1;
        ohbVar.z0.getLayoutParams().width = size2;
        ((FrameLayout.LayoutParams) ohbVar.z0.getLayoutParams()).topMargin = gl.m;
        super.onMeasure(i, i2);
    }
}
