package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
public final class reb extends rj5 {
    public final cfb d;

    public reb(cfb cfbVar, Context context) {
        super(context);
        this.d = cfbVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        cfb cfbVar = this.d;
        m88 currentPeerView = cfbVar.o0.getCurrentPeerView();
        r6a r6aVar = cfbVar.x;
        if (r6aVar != null && currentPeerView != null) {
            s78 s78Var = currentPeerView.M0;
            r6aVar.setOffset(cfbVar.f0);
            int i = (cfbVar.x.f > 1.0f ? 1 : (cfbVar.x.f == 1.0f ? 0 : -1));
            seb sebVar = cfbVar.o0;
            if (i == 0) {
                sebVar.setVisibility(4);
            } else {
                sebVar.setVisibility(0);
            }
            cfbVar.o0.B();
            float top = s78Var.getTop() + currentPeerView.getTop();
            float f2 = cfbVar.x.f;
            getMeasuredHeight();
            getMeasuredHeight();
            if (s78Var.getMeasuredHeight() > 0) {
                cfbVar.q1 = s78Var.getMeasuredHeight();
            }
            float S1 = gl.S1(1.0f, cfbVar.x.n / cfbVar.q1, f2);
            cfbVar.o0.setPivotY(top);
            cfbVar.o0.setPivotX(getMeasuredWidth() / 2.0f);
            cfbVar.o0.setScaleX(S1);
            cfbVar.o0.setScaleY(S1);
            currentPeerView.F2 = true;
            if (cfbVar.f0 == 0.0f) {
                currentPeerView.S0(0.0f, 0.0f, null);
            } else {
                currentPeerView.S0(f2, S1, cfbVar.x.getCrossfadeToImage());
            }
            currentPeerView.invalidate();
            currentPeerView.i1.b = (int) gl.S1(10.0f, 6.0f / f, cfbVar.x.f);
            s78Var.invalidateOutline();
            cfbVar.o0.setTranslationY((cfbVar.x.b - top) * f2);
        }
        if (currentPeerView != null) {
            cfbVar.d1.setTranslationY(((currentPeerView.M0.getY() + currentPeerView.getY()) - cfbVar.d1.getTop()) - gl.M(4.0f));
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        cfb cfbVar = this.d;
        if (!cfbVar.b || cfbVar.c) {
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
            cfbVar.g(i4);
            size += cfbVar.q0;
        }
        int size2 = View.MeasureSpec.getSize(i);
        int i5 = (int) ((size2 * 16.0f) / 9.0f);
        seb sebVar = cfbVar.o0;
        if (size > i5) {
            sebVar.getLayoutParams().width = -1;
            size = i5;
        } else {
            int i6 = (int) ((size / 16.0f) * 9.0f);
            sebVar.getLayoutParams().width = i6;
            size2 = i6;
        }
        cfbVar.z0.getLayoutParams().height = size + 1;
        cfbVar.z0.getLayoutParams().width = size2;
        ((FrameLayout.LayoutParams) cfbVar.z0.getLayoutParams()).topMargin = gl.m;
        super.onMeasure(i, i2);
    }
}
