package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public class dg9 extends vsc {
    public final eua W;
    public boolean a0;
    public View b0;
    public View c0;

    public dg9(Context context, rxb rxbVar, eua euaVar) {
        super(context, rxbVar);
        this.W = euaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final void A(int i) {
        eua euaVar = this.W;
        euaVar.g("PAGER_TAB_END");
        euaVar.s();
    }

    @Override
    public final boolean B(MotionEvent motionEvent) {
        boolean z = this.I;
        boolean B = super.B(motionEvent);
        if (z && !this.I && motionEvent != null && motionEvent.getActionMasked() == 2) {
            View[] viewPages = getViewPages();
            View view = viewPages[0];
            View view2 = viewPages[1];
            if (view != null && view2 != null && view.getTranslationX() == 0.0f && view.getMeasuredWidth() > 0 && Math.abs(view2.getTranslationX()) >= view.getMeasuredWidth()) {
                this.b0 = view;
                this.c0 = view2;
                eua euaVar = this.W;
                euaVar.g("PAGER_DRAG_ABORTED");
                euaVar.s();
            }
        }
        return B;
    }

    @Override
    public final void F(View view, float f) {
        if (view.getTranslationX() == f) {
            return;
        }
        super.F(view, f);
        invalidate();
    }

    public final void L(View view) {
        this.b0 = null;
        this.c0 = null;
        eua euaVar = this.W;
        euaVar.f("PAGE_BOUND", view, 0, 0, true);
        if (euaVar.P == null) {
            return;
        }
        if (euaVar.e0) {
            euaVar.i("page_bound");
        }
        RecyclerView h = euaVar.P.h(view);
        euaVar.b(h);
        euaVar.P.r(h);
        euaVar.s();
    }

    public final void M(MotionEvent motionEvent) {
        String str;
        if (motionEvent != null && motionEvent.getActionMasked() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            eua euaVar = this.W;
            boolean o = euaVar.o(x, y);
            this.a0 = o;
            if (o) {
                str = "PAGER_DOWN_COMMON";
            } else {
                str = "PAGER_DOWN_PAGE";
            }
            euaVar.g(str);
        }
    }

    @Override
    public final boolean d(MotionEvent motionEvent) {
        if (!this.a0 && this.W.c()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int save = canvas.save();
        float x = view.getX();
        eua euaVar = this.W;
        canvas.clipRect(x, -euaVar.getTopBleed(), view.getX() + view.getWidth(), euaVar.getBottomBleed() + getHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    @Override
    public float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth());
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        M(motionEvent);
        if (!this.a0 && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        String str;
        eua euaVar = this.W;
        if (motionEvent == null) {
            euaVar.g("PAGER_CANCEL_NULL");
            this.a0 = false;
            return B(null);
        }
        M(motionEvent);
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            if (motionEvent.getActionMasked() == 1) {
                str = "PAGER_UP";
            } else {
                str = "PAGER_CANCEL";
            }
            euaVar.g(str);
        }
        if (this.a0 || !B(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void t() {
        eua euaVar = this.W;
        euaVar.g("PAGER_SCROLL_END");
        euaVar.s();
    }

    @Override
    public final void v() {
        this.b0 = null;
        this.c0 = null;
    }

    @Override
    public final void w(boolean z) {
        this.W.s();
    }
}
