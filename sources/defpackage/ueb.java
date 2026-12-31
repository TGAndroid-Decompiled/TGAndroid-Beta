package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
public final class ueb extends dm5 {
    public final efb d;

    public ueb(efb efbVar, Context context) {
        super(context);
        this.d = efbVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        efb efbVar = this.d;
        xb8 currentPeerView = efbVar.r0.getCurrentPeerView();
        b8a b8aVar = efbVar.x;
        if (b8aVar != null && currentPeerView != null) {
            eb8 eb8Var = currentPeerView.G0;
            b8aVar.setOffset(efbVar.i0);
            int i = (efbVar.x.f > 1.0f ? 1 : (efbVar.x.f == 1.0f ? 0 : -1));
            veb vebVar = efbVar.r0;
            if (i == 0) {
                vebVar.setVisibility(4);
            } else {
                vebVar.setVisibility(0);
            }
            efbVar.r0.B();
            float top = eb8Var.getTop() + currentPeerView.getTop();
            float f2 = efbVar.x.f;
            getMeasuredHeight();
            getMeasuredHeight();
            if (eb8Var.getMeasuredHeight() > 0) {
                efbVar.t1 = eb8Var.getMeasuredHeight();
            }
            float V1 = pm.V1(1.0f, efbVar.x.n / efbVar.t1, f2);
            efbVar.r0.setPivotY(top);
            efbVar.r0.setPivotX(getMeasuredWidth() / 2.0f);
            efbVar.r0.setScaleX(V1);
            efbVar.r0.setScaleY(V1);
            currentPeerView.z2 = true;
            if (efbVar.i0 == 0.0f) {
                currentPeerView.M0(0.0f, 0.0f, null);
            } else {
                currentPeerView.M0(f2, V1, efbVar.x.getCrossfadeToImage());
            }
            currentPeerView.invalidate();
            currentPeerView.c1.b = (int) pm.V1(10.0f, 6.0f / f, efbVar.x.f);
            eb8Var.invalidateOutline();
            efbVar.r0.setTranslationY((efbVar.x.b - top) * f2);
        }
        if (currentPeerView != null) {
            efbVar.g1.setTranslationY(((currentPeerView.G0.getY() + currentPeerView.getY()) - efbVar.g1.getTop()) - pm.M(4.0f));
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        efb efbVar = this.d;
        if (!efbVar.b || efbVar.c) {
            View rootView = getRootView();
            Rect rect = pm.Q;
            getWindowVisibleDisplayFrame(rect);
            int i4 = 0;
            if (rect.bottom != 0 || rect.top != 0) {
                int height = rootView.getHeight();
                if (rect.top != 0) {
                    i3 = pm.m;
                } else {
                    i3 = 0;
                }
                i4 = Math.max(0, ((height - i3) - pm.s1(rootView)) - (rect.bottom - rect.top));
            }
            efbVar.g(i4);
            size += efbVar.t0;
        }
        int size2 = View.MeasureSpec.getSize(i);
        int i5 = (int) ((size2 * 16.0f) / 9.0f);
        veb vebVar = efbVar.r0;
        if (size > i5) {
            vebVar.getLayoutParams().width = -1;
            size = i5;
        } else {
            int i6 = (int) ((size / 16.0f) * 9.0f);
            vebVar.getLayoutParams().width = i6;
            size2 = i6;
        }
        efbVar.C0.getLayoutParams().height = size + 1;
        efbVar.C0.getLayoutParams().width = size2;
        ((FrameLayout.LayoutParams) efbVar.C0.getLayoutParams()).topMargin = pm.m;
        super.onMeasure(i, i2);
    }
}
