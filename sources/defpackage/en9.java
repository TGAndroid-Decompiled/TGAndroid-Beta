package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public class en9 extends p3d {
    public final e2b c0;
    public boolean d0;
    public View e0;
    public View f0;

    public en9(Context context, f6c f6cVar, e2b e2bVar) {
        super(context, f6cVar);
        this.c0 = e2bVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final void A(int i) {
        e2b e2bVar = this.c0;
        e2bVar.g("PAGER_TAB_END");
        e2bVar.s();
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
                e2b e2bVar = this.c0;
                e2bVar.g("PAGER_DRAG_ABORTED");
                e2bVar.s();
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
        e2b e2bVar = this.c0;
        e2bVar.f("PAGE_BOUND", view, 0, 0, true);
        if (e2bVar.S == null) {
            return;
        }
        if (e2bVar.h0) {
            e2bVar.i("page_bound");
        }
        RecyclerView j = e2bVar.S.j(view);
        e2bVar.b(j);
        e2bVar.S.s(j);
        e2bVar.s();
    }

    public final void M(MotionEvent motionEvent) {
        String str;
        if (motionEvent != null && motionEvent.getActionMasked() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            e2b e2bVar = this.c0;
            boolean o = e2bVar.o(x, y);
            this.d0 = o;
            if (o) {
                str = "PAGER_DOWN_COMMON";
            } else {
                str = "PAGER_DOWN_PAGE";
            }
            e2bVar.g(str);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int save = canvas.save();
        float x = view.getX();
        e2b e2bVar = this.c0;
        canvas.clipRect(x, -e2bVar.getTopBleed(), view.getX() + view.getWidth(), e2bVar.getBottomBleed() + getHeight());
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
        e2b e2bVar = this.c0;
        if (motionEvent == null) {
            e2bVar.g("PAGER_CANCEL_NULL");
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
            e2bVar.g(str);
        }
        if (this.d0 || !B(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void u() {
        e2b e2bVar = this.c0;
        e2bVar.g("PAGER_SCROLL_END");
        e2bVar.s();
    }

    @Override
    public final void v() {
        this.e0 = null;
        this.f0 = null;
    }

    @Override
    public final void w(boolean z) {
        this.c0.s();
    }
}
