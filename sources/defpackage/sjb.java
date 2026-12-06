package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
public final class sjb extends bn5 {
    public final dkb d;

    public sjb(dkb dkbVar, Context context) {
        super(context);
        this.d = dkbVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        dkb dkbVar = this.d;
        dd8 currentPeerView = dkbVar.o0.getCurrentPeerView();
        kba kbaVar = dkbVar.x;
        if (kbaVar != null && currentPeerView != null) {
            kc8 kc8Var = currentPeerView.C0;
            kbaVar.setOffset(dkbVar.f0);
            int i = (dkbVar.x.f > 1.0f ? 1 : (dkbVar.x.f == 1.0f ? 0 : -1));
            tjb tjbVar = dkbVar.o0;
            if (i == 0) {
                tjbVar.setVisibility(4);
            } else {
                tjbVar.setVisibility(0);
            }
            dkbVar.o0.B();
            float top = kc8Var.getTop() + currentPeerView.getTop();
            float f2 = dkbVar.x.f;
            getMeasuredHeight();
            getMeasuredHeight();
            if (kc8Var.getMeasuredHeight() > 0) {
                dkbVar.q1 = kc8Var.getMeasuredHeight();
            }
            float T1 = ul.T1(1.0f, dkbVar.x.n / dkbVar.q1, f2);
            dkbVar.o0.setPivotY(top);
            dkbVar.o0.setPivotX(getMeasuredWidth() / 2.0f);
            dkbVar.o0.setScaleX(T1);
            dkbVar.o0.setScaleY(T1);
            currentPeerView.v2 = true;
            if (dkbVar.f0 == 0.0f) {
                currentPeerView.M0(0.0f, 0.0f, null);
            } else {
                currentPeerView.M0(f2, T1, dkbVar.x.getCrossfadeToImage());
            }
            currentPeerView.invalidate();
            currentPeerView.Y0.b = (int) ul.T1(10.0f, 6.0f / f, dkbVar.x.f);
            kc8Var.invalidateOutline();
            dkbVar.o0.setTranslationY((dkbVar.x.b - top) * f2);
        }
        if (currentPeerView != null) {
            dkbVar.d1.setTranslationY(((currentPeerView.C0.getY() + currentPeerView.getY()) - dkbVar.d1.getTop()) - ul.M(4.0f));
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        dkb dkbVar = this.d;
        if (!dkbVar.b || dkbVar.c) {
            View rootView = getRootView();
            Rect rect = ul.Q;
            getWindowVisibleDisplayFrame(rect);
            int i4 = 0;
            if (rect.bottom != 0 || rect.top != 0) {
                int height = rootView.getHeight();
                if (rect.top != 0) {
                    i3 = ul.m;
                } else {
                    i3 = 0;
                }
                i4 = Math.max(0, ((height - i3) - ul.q1(rootView)) - (rect.bottom - rect.top));
            }
            dkbVar.g(i4);
            size += dkbVar.q0;
        }
        int size2 = View.MeasureSpec.getSize(i);
        int i5 = (int) ((size2 * 16.0f) / 9.0f);
        tjb tjbVar = dkbVar.o0;
        if (size > i5) {
            tjbVar.getLayoutParams().width = -1;
            size = i5;
        } else {
            int i6 = (int) ((size / 16.0f) * 9.0f);
            tjbVar.getLayoutParams().width = i6;
            size2 = i6;
        }
        dkbVar.z0.getLayoutParams().height = size + 1;
        dkbVar.z0.getLayoutParams().width = size2;
        ((FrameLayout.LayoutParams) dkbVar.z0.getLayoutParams()).topMargin = ul.m;
        super.onMeasure(i, i2);
    }
}
