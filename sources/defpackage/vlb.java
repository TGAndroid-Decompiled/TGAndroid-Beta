package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
public final class vlb extends zo5 {
    public final gmb d;

    public vlb(gmb gmbVar, Context context) {
        super(context);
        this.d = gmbVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        gmb gmbVar = this.d;
        bf8 currentPeerView = gmbVar.o0.getCurrentPeerView();
        bda bdaVar = gmbVar.x;
        if (bdaVar != null && currentPeerView != null) {
            he8 he8Var = currentPeerView.D0;
            bdaVar.setOffset(gmbVar.f0);
            int i = (gmbVar.x.f > 1.0f ? 1 : (gmbVar.x.f == 1.0f ? 0 : -1));
            wlb wlbVar = gmbVar.o0;
            if (i == 0) {
                wlbVar.setVisibility(4);
            } else {
                wlbVar.setVisibility(0);
            }
            gmbVar.o0.B();
            float top = he8Var.getTop() + currentPeerView.getTop();
            float f2 = gmbVar.x.f;
            getMeasuredHeight();
            getMeasuredHeight();
            if (he8Var.getMeasuredHeight() > 0) {
                gmbVar.q1 = he8Var.getMeasuredHeight();
            }
            float U1 = bm.U1(1.0f, gmbVar.x.n / gmbVar.q1, f2);
            gmbVar.o0.setPivotY(top);
            gmbVar.o0.setPivotX(getMeasuredWidth() / 2.0f);
            gmbVar.o0.setScaleX(U1);
            gmbVar.o0.setScaleY(U1);
            currentPeerView.w2 = true;
            if (gmbVar.f0 == 0.0f) {
                currentPeerView.M0(0.0f, 0.0f, null);
            } else {
                currentPeerView.M0(f2, U1, gmbVar.x.getCrossfadeToImage());
            }
            currentPeerView.invalidate();
            currentPeerView.Z0.b = (int) bm.U1(10.0f, 6.0f / f, gmbVar.x.f);
            he8Var.invalidateOutline();
            gmbVar.o0.setTranslationY((gmbVar.x.b - top) * f2);
        }
        if (currentPeerView != null) {
            gmbVar.d1.setTranslationY(((currentPeerView.D0.getY() + currentPeerView.getY()) - gmbVar.d1.getTop()) - bm.M(4.0f));
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        gmb gmbVar = this.d;
        if (!gmbVar.b || gmbVar.c) {
            View rootView = getRootView();
            Rect rect = bm.Q;
            getWindowVisibleDisplayFrame(rect);
            int i4 = 0;
            if (rect.bottom != 0 || rect.top != 0) {
                int height = rootView.getHeight();
                if (rect.top != 0) {
                    i3 = bm.m;
                } else {
                    i3 = 0;
                }
                i4 = Math.max(0, ((height - i3) - bm.r1(rootView)) - (rect.bottom - rect.top));
            }
            gmbVar.g(i4);
            size += gmbVar.q0;
        }
        int size2 = View.MeasureSpec.getSize(i);
        int i5 = (int) ((size2 * 16.0f) / 9.0f);
        wlb wlbVar = gmbVar.o0;
        if (size > i5) {
            wlbVar.getLayoutParams().width = -1;
            size = i5;
        } else {
            int i6 = (int) ((size / 16.0f) * 9.0f);
            wlbVar.getLayoutParams().width = i6;
            size2 = i6;
        }
        gmbVar.z0.getLayoutParams().height = size + 1;
        gmbVar.z0.getLayoutParams().width = size2;
        ((FrameLayout.LayoutParams) gmbVar.z0.getLayoutParams()).topMargin = bm.m;
        super.onMeasure(i, i2);
    }
}
