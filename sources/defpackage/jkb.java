package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
public final class jkb extends eo5 {
    public final ukb d;

    public jkb(ukb ukbVar, Context context) {
        super(context);
        this.d = ukbVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        ukb ukbVar = this.d;
        zd8 currentPeerView = ukbVar.o0.getCurrentPeerView();
        xba xbaVar = ukbVar.x;
        if (xbaVar != null && currentPeerView != null) {
            fd8 fd8Var = currentPeerView.C0;
            xbaVar.setOffset(ukbVar.f0);
            int i = (ukbVar.x.f > 1.0f ? 1 : (ukbVar.x.f == 1.0f ? 0 : -1));
            kkb kkbVar = ukbVar.o0;
            if (i == 0) {
                kkbVar.setVisibility(4);
            } else {
                kkbVar.setVisibility(0);
            }
            ukbVar.o0.B();
            float top = fd8Var.getTop() + currentPeerView.getTop();
            float f2 = ukbVar.x.f;
            getMeasuredHeight();
            getMeasuredHeight();
            if (fd8Var.getMeasuredHeight() > 0) {
                ukbVar.q1 = fd8Var.getMeasuredHeight();
            }
            float U1 = am.U1(1.0f, ukbVar.x.n / ukbVar.q1, f2);
            ukbVar.o0.setPivotY(top);
            ukbVar.o0.setPivotX(getMeasuredWidth() / 2.0f);
            ukbVar.o0.setScaleX(U1);
            ukbVar.o0.setScaleY(U1);
            currentPeerView.v2 = true;
            if (ukbVar.f0 == 0.0f) {
                currentPeerView.M0(0.0f, 0.0f, null);
            } else {
                currentPeerView.M0(f2, U1, ukbVar.x.getCrossfadeToImage());
            }
            currentPeerView.invalidate();
            currentPeerView.Y0.b = (int) am.U1(10.0f, 6.0f / f, ukbVar.x.f);
            fd8Var.invalidateOutline();
            ukbVar.o0.setTranslationY((ukbVar.x.b - top) * f2);
        }
        if (currentPeerView != null) {
            ukbVar.d1.setTranslationY(((currentPeerView.C0.getY() + currentPeerView.getY()) - ukbVar.d1.getTop()) - am.M(4.0f));
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        ukb ukbVar = this.d;
        if (!ukbVar.b || ukbVar.c) {
            View rootView = getRootView();
            Rect rect = am.Q;
            getWindowVisibleDisplayFrame(rect);
            int i4 = 0;
            if (rect.bottom != 0 || rect.top != 0) {
                int height = rootView.getHeight();
                if (rect.top != 0) {
                    i3 = am.m;
                } else {
                    i3 = 0;
                }
                i4 = Math.max(0, ((height - i3) - am.r1(rootView)) - (rect.bottom - rect.top));
            }
            ukbVar.g(i4);
            size += ukbVar.q0;
        }
        int size2 = View.MeasureSpec.getSize(i);
        int i5 = (int) ((size2 * 16.0f) / 9.0f);
        kkb kkbVar = ukbVar.o0;
        if (size > i5) {
            kkbVar.getLayoutParams().width = -1;
            size = i5;
        } else {
            int i6 = (int) ((size / 16.0f) * 9.0f);
            kkbVar.getLayoutParams().width = i6;
            size2 = i6;
        }
        ukbVar.z0.getLayoutParams().height = size + 1;
        ukbVar.z0.getLayoutParams().width = size2;
        ((FrameLayout.LayoutParams) ukbVar.z0.getLayoutParams()).topMargin = am.m;
        super.onMeasure(i, i2);
    }
}
