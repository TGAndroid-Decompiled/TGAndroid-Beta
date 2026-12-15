package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
public final class cmb extends bp5 {
    public final nmb d;

    public cmb(nmb nmbVar, Context context) {
        super(context);
        this.d = nmbVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        nmb nmbVar = this.d;
        ef8 currentPeerView = nmbVar.o0.getCurrentPeerView();
        eda edaVar = nmbVar.x;
        if (edaVar != null && currentPeerView != null) {
            ke8 ke8Var = currentPeerView.D0;
            edaVar.setOffset(nmbVar.f0);
            int i = (nmbVar.x.f > 1.0f ? 1 : (nmbVar.x.f == 1.0f ? 0 : -1));
            dmb dmbVar = nmbVar.o0;
            if (i == 0) {
                dmbVar.setVisibility(4);
            } else {
                dmbVar.setVisibility(0);
            }
            nmbVar.o0.B();
            float top = ke8Var.getTop() + currentPeerView.getTop();
            float f2 = nmbVar.x.f;
            getMeasuredHeight();
            getMeasuredHeight();
            if (ke8Var.getMeasuredHeight() > 0) {
                nmbVar.q1 = ke8Var.getMeasuredHeight();
            }
            float U1 = bm.U1(1.0f, nmbVar.x.n / nmbVar.q1, f2);
            nmbVar.o0.setPivotY(top);
            nmbVar.o0.setPivotX(getMeasuredWidth() / 2.0f);
            nmbVar.o0.setScaleX(U1);
            nmbVar.o0.setScaleY(U1);
            currentPeerView.w2 = true;
            if (nmbVar.f0 == 0.0f) {
                currentPeerView.M0(0.0f, 0.0f, null);
            } else {
                currentPeerView.M0(f2, U1, nmbVar.x.getCrossfadeToImage());
            }
            currentPeerView.invalidate();
            currentPeerView.Z0.b = (int) bm.U1(10.0f, 6.0f / f, nmbVar.x.f);
            ke8Var.invalidateOutline();
            nmbVar.o0.setTranslationY((nmbVar.x.b - top) * f2);
        }
        if (currentPeerView != null) {
            nmbVar.d1.setTranslationY(((currentPeerView.D0.getY() + currentPeerView.getY()) - nmbVar.d1.getTop()) - bm.M(4.0f));
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        nmb nmbVar = this.d;
        if (!nmbVar.b || nmbVar.c) {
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
            nmbVar.g(i4);
            size += nmbVar.q0;
        }
        int size2 = View.MeasureSpec.getSize(i);
        int i5 = (int) ((size2 * 16.0f) / 9.0f);
        dmb dmbVar = nmbVar.o0;
        if (size > i5) {
            dmbVar.getLayoutParams().width = -1;
            size = i5;
        } else {
            int i6 = (int) ((size / 16.0f) * 9.0f);
            dmbVar.getLayoutParams().width = i6;
            size2 = i6;
        }
        nmbVar.z0.getLayoutParams().height = size + 1;
        nmbVar.z0.getLayoutParams().width = size2;
        ((FrameLayout.LayoutParams) nmbVar.z0.getLayoutParams()).topMargin = bm.m;
        super.onMeasure(i, i2);
    }
}
