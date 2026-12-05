package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
public final class jjb extends vm5 {
    public final ujb d;

    public jjb(ujb ujbVar, Context context) {
        super(context);
        this.d = ujbVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        ujb ujbVar = this.d;
        wc8 currentPeerView = ujbVar.o0.getCurrentPeerView();
        zaa zaaVar = ujbVar.x;
        if (zaaVar != null && currentPeerView != null) {
            dc8 dc8Var = currentPeerView.W0;
            zaaVar.setOffset(ujbVar.f0);
            int i = (ujbVar.x.f > 1.0f ? 1 : (ujbVar.x.f == 1.0f ? 0 : -1));
            kjb kjbVar = ujbVar.o0;
            if (i == 0) {
                kjbVar.setVisibility(4);
            } else {
                kjbVar.setVisibility(0);
            }
            ujbVar.o0.B();
            float top = dc8Var.getTop() + currentPeerView.getTop();
            float f2 = ujbVar.x.f;
            getMeasuredHeight();
            getMeasuredHeight();
            if (dc8Var.getMeasuredHeight() > 0) {
                ujbVar.q1 = dc8Var.getMeasuredHeight();
            }
            float T1 = pl.T1(1.0f, ujbVar.x.n / ujbVar.q1, f2);
            ujbVar.o0.setPivotY(top);
            ujbVar.o0.setPivotX(getMeasuredWidth() / 2.0f);
            ujbVar.o0.setScaleX(T1);
            ujbVar.o0.setScaleY(T1);
            currentPeerView.P2 = true;
            if (ujbVar.f0 == 0.0f) {
                currentPeerView.U0(0.0f, 0.0f, null);
            } else {
                currentPeerView.U0(f2, T1, ujbVar.x.getCrossfadeToImage());
            }
            currentPeerView.invalidate();
            currentPeerView.s1.b = (int) pl.T1(10.0f, 6.0f / f, ujbVar.x.f);
            dc8Var.invalidateOutline();
            ujbVar.o0.setTranslationY((ujbVar.x.b - top) * f2);
        }
        if (currentPeerView != null) {
            ujbVar.d1.setTranslationY(((currentPeerView.W0.getY() + currentPeerView.getY()) - ujbVar.d1.getTop()) - pl.M(4.0f));
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        ujb ujbVar = this.d;
        if (!ujbVar.b || ujbVar.c) {
            View rootView = getRootView();
            Rect rect = pl.Q;
            getWindowVisibleDisplayFrame(rect);
            int i4 = 0;
            if (rect.bottom != 0 || rect.top != 0) {
                int height = rootView.getHeight();
                if (rect.top != 0) {
                    i3 = pl.m;
                } else {
                    i3 = 0;
                }
                i4 = Math.max(0, ((height - i3) - pl.q1(rootView)) - (rect.bottom - rect.top));
            }
            ujbVar.g(i4);
            size += ujbVar.q0;
        }
        int size2 = View.MeasureSpec.getSize(i);
        int i5 = (int) ((size2 * 16.0f) / 9.0f);
        kjb kjbVar = ujbVar.o0;
        if (size > i5) {
            kjbVar.getLayoutParams().width = -1;
            size = i5;
        } else {
            int i6 = (int) ((size / 16.0f) * 9.0f);
            kjbVar.getLayoutParams().width = i6;
            size2 = i6;
        }
        ujbVar.z0.getLayoutParams().height = size + 1;
        ujbVar.z0.getLayoutParams().width = size2;
        ((FrameLayout.LayoutParams) ujbVar.z0.getLayoutParams()).topMargin = pl.m;
        super.onMeasure(i, i2);
    }
}
