package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
public final class fmb extends cp5 {
    public final qmb d;

    public fmb(qmb qmbVar, Context context) {
        super(context);
        this.d = qmbVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        qmb qmbVar = this.d;
        ff8 currentPeerView = qmbVar.o0.getCurrentPeerView();
        fda fdaVar = qmbVar.x;
        if (fdaVar != null && currentPeerView != null) {
            le8 le8Var = currentPeerView.D0;
            fdaVar.setOffset(qmbVar.f0);
            int i = (qmbVar.x.f > 1.0f ? 1 : (qmbVar.x.f == 1.0f ? 0 : -1));
            gmb gmbVar = qmbVar.o0;
            if (i == 0) {
                gmbVar.setVisibility(4);
            } else {
                gmbVar.setVisibility(0);
            }
            qmbVar.o0.B();
            float top = le8Var.getTop() + currentPeerView.getTop();
            float f2 = qmbVar.x.f;
            getMeasuredHeight();
            getMeasuredHeight();
            if (le8Var.getMeasuredHeight() > 0) {
                qmbVar.q1 = le8Var.getMeasuredHeight();
            }
            float U1 = bm.U1(1.0f, qmbVar.x.n / qmbVar.q1, f2);
            qmbVar.o0.setPivotY(top);
            qmbVar.o0.setPivotX(getMeasuredWidth() / 2.0f);
            qmbVar.o0.setScaleX(U1);
            qmbVar.o0.setScaleY(U1);
            currentPeerView.w2 = true;
            if (qmbVar.f0 == 0.0f) {
                currentPeerView.M0(0.0f, 0.0f, null);
            } else {
                currentPeerView.M0(f2, U1, qmbVar.x.getCrossfadeToImage());
            }
            currentPeerView.invalidate();
            currentPeerView.Z0.b = (int) bm.U1(10.0f, 6.0f / f, qmbVar.x.f);
            le8Var.invalidateOutline();
            qmbVar.o0.setTranslationY((qmbVar.x.b - top) * f2);
        }
        if (currentPeerView != null) {
            qmbVar.d1.setTranslationY(((currentPeerView.D0.getY() + currentPeerView.getY()) - qmbVar.d1.getTop()) - bm.M(4.0f));
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        qmb qmbVar = this.d;
        if (!qmbVar.b || qmbVar.c) {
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
            qmbVar.g(i4);
            size += qmbVar.q0;
        }
        int size2 = View.MeasureSpec.getSize(i);
        int i5 = (int) ((size2 * 16.0f) / 9.0f);
        gmb gmbVar = qmbVar.o0;
        if (size > i5) {
            gmbVar.getLayoutParams().width = -1;
            size = i5;
        } else {
            int i6 = (int) ((size / 16.0f) * 9.0f);
            gmbVar.getLayoutParams().width = i6;
            size2 = i6;
        }
        qmbVar.z0.getLayoutParams().height = size + 1;
        qmbVar.z0.getLayoutParams().width = size2;
        ((FrameLayout.LayoutParams) qmbVar.z0.getLayoutParams()).topMargin = bm.m;
        super.onMeasure(i, i2);
    }
}
