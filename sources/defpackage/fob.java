package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
public final class fob extends pp5 {
    public final qob d;

    public fob(qob qobVar, Context context) {
        super(context);
        this.d = qobVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        qob qobVar = this.d;
        vg8 currentPeerView = qobVar.o0.getCurrentPeerView();
        dfa dfaVar = qobVar.x;
        if (dfaVar != null && currentPeerView != null) {
            cg8 cg8Var = currentPeerView.D0;
            dfaVar.setOffset(qobVar.f0);
            int i = (qobVar.x.f > 1.0f ? 1 : (qobVar.x.f == 1.0f ? 0 : -1));
            gob gobVar = qobVar.o0;
            if (i == 0) {
                gobVar.setVisibility(4);
            } else {
                gobVar.setVisibility(0);
            }
            qobVar.o0.B();
            float top = cg8Var.getTop() + currentPeerView.getTop();
            float f2 = qobVar.x.f;
            getMeasuredHeight();
            getMeasuredHeight();
            if (cg8Var.getMeasuredHeight() > 0) {
                qobVar.q1 = cg8Var.getMeasuredHeight();
            }
            float V1 = bm.V1(1.0f, qobVar.x.n / qobVar.q1, f2);
            qobVar.o0.setPivotY(top);
            qobVar.o0.setPivotX(getMeasuredWidth() / 2.0f);
            qobVar.o0.setScaleX(V1);
            qobVar.o0.setScaleY(V1);
            currentPeerView.w2 = true;
            if (qobVar.f0 == 0.0f) {
                currentPeerView.M0(0.0f, 0.0f, null);
            } else {
                currentPeerView.M0(f2, V1, qobVar.x.getCrossfadeToImage());
            }
            currentPeerView.invalidate();
            currentPeerView.Z0.b = (int) bm.V1(10.0f, 6.0f / f, qobVar.x.f);
            cg8Var.invalidateOutline();
            qobVar.o0.setTranslationY((qobVar.x.b - top) * f2);
        }
        if (currentPeerView != null) {
            qobVar.d1.setTranslationY(((currentPeerView.D0.getY() + currentPeerView.getY()) - qobVar.d1.getTop()) - bm.M(4.0f));
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        qob qobVar = this.d;
        if (!qobVar.b || qobVar.c) {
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
                i4 = Math.max(0, ((height - i3) - bm.s1(rootView)) - (rect.bottom - rect.top));
            }
            qobVar.g(i4);
            size += qobVar.q0;
        }
        int size2 = View.MeasureSpec.getSize(i);
        int i5 = (int) ((size2 * 16.0f) / 9.0f);
        gob gobVar = qobVar.o0;
        if (size > i5) {
            gobVar.getLayoutParams().width = -1;
            size = i5;
        } else {
            int i6 = (int) ((size / 16.0f) * 9.0f);
            gobVar.getLayoutParams().width = i6;
            size2 = i6;
        }
        qobVar.z0.getLayoutParams().height = size + 1;
        qobVar.z0.getLayoutParams().width = size2;
        ((FrameLayout.LayoutParams) qobVar.z0.getLayoutParams()).topMargin = bm.m;
        super.onMeasure(i, i2);
    }
}
