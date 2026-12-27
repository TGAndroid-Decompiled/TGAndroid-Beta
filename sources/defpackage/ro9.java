package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public class ro9 extends fpe {
    public final k3b c0;
    public boolean d0;
    public View e0;
    public View f0;

    public ro9(Context context, krd krdVar, k3b k3bVar) {
        super(context, krdVar);
        this.c0 = k3bVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final void A(int i) {
        k3b k3bVar = this.c0;
        k3bVar.g("PAGER_TAB_END");
        k3bVar.s();
    }

    @Override
    public final boolean B(MotionEvent motionEvent) {
        boolean z = this.L;
        boolean B = super.B(motionEvent);
        if (z && !this.L && motionEvent != null && motionEvent.getActionMasked() == 2) {
            View[] viewPages = getViewPages();
            View view = viewPages[0];
            View view2 = viewPages[1];
            if (view != null && view2 != null && view.getTranslationX() == 0.0f && view.getMeasuredWidth() > 0 && Math.abs(view2.getTranslationX()) >= view.getMeasuredWidth()) {
                this.e0 = view;
                this.f0 = view2;
                k3b k3bVar = this.c0;
                k3bVar.g("PAGER_DRAG_ABORTED");
                k3bVar.s();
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
        this.e0 = null;
        this.f0 = null;
        k3b k3bVar = this.c0;
        k3bVar.f("PAGE_BOUND", view, 0, 0, true);
        if (k3bVar.S == null) {
            return;
        }
        if (k3bVar.h0) {
            k3bVar.i("page_bound");
        }
        RecyclerView i = k3bVar.S.i(view);
        k3bVar.b(i);
        k3bVar.S.n(i);
        k3bVar.s();
    }

    public final void M(MotionEvent motionEvent) {
        String str;
        if (motionEvent != null && motionEvent.getActionMasked() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            k3b k3bVar = this.c0;
            boolean o = k3bVar.o(x, y);
            this.d0 = o;
            if (o) {
                str = "PAGER_DOWN_COMMON";
            } else {
                str = "PAGER_DOWN_PAGE";
            }
            k3bVar.g(str);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int save = canvas.save();
        float x = view.getX();
        k3b k3bVar = this.c0;
        canvas.clipRect(x, -k3bVar.getTopBleed(), view.getX() + view.getWidth(), k3bVar.getBottomBleed() + getHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    @Override
    public final boolean f(MotionEvent motionEvent) {
        if (!this.d0 && this.c0.c()) {
            return true;
        }
        return false;
    }

    @Override
    public float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth());
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        M(motionEvent);
        if (!this.d0 && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        String str;
        k3b k3bVar = this.c0;
        if (motionEvent == null) {
            k3bVar.g("PAGER_CANCEL_NULL");
            this.d0 = false;
            return B(null);
        }
        M(motionEvent);
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            if (motionEvent.getActionMasked() == 1) {
                str = "PAGER_UP";
            } else {
                str = "PAGER_CANCEL";
            }
            k3bVar.g(str);
        }
        if (this.d0 || !B(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void t() {
        k3b k3bVar = this.c0;
        k3bVar.g("PAGER_SCROLL_END");
        k3bVar.s();
    }

    @Override
    public final void u() {
        this.e0 = null;
        this.f0 = null;
    }

    @Override
    public final void v(boolean z) {
        this.c0.s();
    }
}
