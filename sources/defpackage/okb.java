package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
public final class okb extends fo5 {
    public final zkb d;

    public okb(zkb zkbVar, Context context) {
        super(context);
        this.d = zkbVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        zkb zkbVar = this.d;
        ie8 currentPeerView = zkbVar.o0.getCurrentPeerView();
        eca ecaVar = zkbVar.x;
        if (ecaVar != null && currentPeerView != null) {
            od8 od8Var = currentPeerView.C0;
            ecaVar.setOffset(zkbVar.f0);
            int i = (zkbVar.x.f > 1.0f ? 1 : (zkbVar.x.f == 1.0f ? 0 : -1));
            pkb pkbVar = zkbVar.o0;
            if (i == 0) {
                pkbVar.setVisibility(4);
            } else {
                pkbVar.setVisibility(0);
            }
            zkbVar.o0.B();
            float top = od8Var.getTop() + currentPeerView.getTop();
            float f2 = zkbVar.x.f;
            getMeasuredHeight();
            getMeasuredHeight();
            if (od8Var.getMeasuredHeight() > 0) {
                zkbVar.q1 = od8Var.getMeasuredHeight();
            }
            float U1 = bm.U1(1.0f, zkbVar.x.n / zkbVar.q1, f2);
            zkbVar.o0.setPivotY(top);
            zkbVar.o0.setPivotX(getMeasuredWidth() / 2.0f);
            zkbVar.o0.setScaleX(U1);
            zkbVar.o0.setScaleY(U1);
            currentPeerView.v2 = true;
            if (zkbVar.f0 == 0.0f) {
                currentPeerView.M0(0.0f, 0.0f, null);
            } else {
                currentPeerView.M0(f2, U1, zkbVar.x.getCrossfadeToImage());
            }
            currentPeerView.invalidate();
            currentPeerView.Y0.b = (int) bm.U1(10.0f, 6.0f / f, zkbVar.x.f);
            od8Var.invalidateOutline();
            zkbVar.o0.setTranslationY((zkbVar.x.b - top) * f2);
        }
        if (currentPeerView != null) {
            zkbVar.d1.setTranslationY(((currentPeerView.C0.getY() + currentPeerView.getY()) - zkbVar.d1.getTop()) - bm.M(4.0f));
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        zkb zkbVar = this.d;
        if (!zkbVar.b || zkbVar.c) {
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
            zkbVar.g(i4);
            size += zkbVar.q0;
        }
        int size2 = View.MeasureSpec.getSize(i);
        int i5 = (int) ((size2 * 16.0f) / 9.0f);
        pkb pkbVar = zkbVar.o0;
        if (size > i5) {
            pkbVar.getLayoutParams().width = -1;
            size = i5;
        } else {
            int i6 = (int) ((size / 16.0f) * 9.0f);
            pkbVar.getLayoutParams().width = i6;
            size2 = i6;
        }
        zkbVar.z0.getLayoutParams().height = size + 1;
        zkbVar.z0.getLayoutParams().width = size2;
        ((FrameLayout.LayoutParams) zkbVar.z0.getLayoutParams()).topMargin = bm.m;
        super.onMeasure(i, i2);
    }
}
