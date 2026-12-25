package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
public final class cvb extends zu5 {
    public final nvb d;

    public cvb(nvb nvbVar, Context context) {
        super(context);
        this.d = nvbVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        nvb nvbVar = this.d;
        jm8 currentPeerView = nvbVar.r0.getCurrentPeerView();
        tla tlaVar = nvbVar.x;
        if (tlaVar != null && currentPeerView != null) {
            ql8 ql8Var = currentPeerView.G0;
            tlaVar.setOffset(nvbVar.i0);
            int i = (nvbVar.x.f > 1.0f ? 1 : (nvbVar.x.f == 1.0f ? 0 : -1));
            dvb dvbVar = nvbVar.r0;
            if (i == 0) {
                dvbVar.setVisibility(4);
            } else {
                dvbVar.setVisibility(0);
            }
            nvbVar.r0.B();
            float top = ql8Var.getTop() + currentPeerView.getTop();
            float f2 = nvbVar.x.f;
            getMeasuredHeight();
            getMeasuredHeight();
            if (ql8Var.getMeasuredHeight() > 0) {
                nvbVar.t1 = ql8Var.getMeasuredHeight();
            }
            float V1 = cn.V1(1.0f, nvbVar.x.n / nvbVar.t1, f2);
            nvbVar.r0.setPivotY(top);
            nvbVar.r0.setPivotX(getMeasuredWidth() / 2.0f);
            nvbVar.r0.setScaleX(V1);
            nvbVar.r0.setScaleY(V1);
            currentPeerView.z2 = true;
            if (nvbVar.i0 == 0.0f) {
                currentPeerView.M0(0.0f, 0.0f, null);
            } else {
                currentPeerView.M0(f2, V1, nvbVar.x.getCrossfadeToImage());
            }
            currentPeerView.invalidate();
            currentPeerView.c1.b = (int) cn.V1(10.0f, 6.0f / f, nvbVar.x.f);
            ql8Var.invalidateOutline();
            nvbVar.r0.setTranslationY((nvbVar.x.b - top) * f2);
        }
        if (currentPeerView != null) {
            nvbVar.g1.setTranslationY(((currentPeerView.G0.getY() + currentPeerView.getY()) - nvbVar.g1.getTop()) - cn.M(4.0f));
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        nvb nvbVar = this.d;
        if (!nvbVar.b || nvbVar.c) {
            View rootView = getRootView();
            Rect rect = cn.Q;
            getWindowVisibleDisplayFrame(rect);
            int i4 = 0;
            if (rect.bottom != 0 || rect.top != 0) {
                int height = rootView.getHeight();
                if (rect.top != 0) {
                    i3 = cn.m;
                } else {
                    i3 = 0;
                }
                i4 = Math.max(0, ((height - i3) - cn.s1(rootView)) - (rect.bottom - rect.top));
            }
            nvbVar.g(i4);
            size += nvbVar.t0;
        }
        int size2 = View.MeasureSpec.getSize(i);
        int i5 = (int) ((size2 * 16.0f) / 9.0f);
        dvb dvbVar = nvbVar.r0;
        if (size > i5) {
            dvbVar.getLayoutParams().width = -1;
            size = i5;
        } else {
            int i6 = (int) ((size / 16.0f) * 9.0f);
            dvbVar.getLayoutParams().width = i6;
            size2 = i6;
        }
        nvbVar.C0.getLayoutParams().height = size + 1;
        nvbVar.C0.getLayoutParams().width = size2;
        ((FrameLayout.LayoutParams) nvbVar.C0.getLayoutParams()).topMargin = cn.m;
        super.onMeasure(i, i2);
    }
}
