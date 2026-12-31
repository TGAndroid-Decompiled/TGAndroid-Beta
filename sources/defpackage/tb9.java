package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public class tb9 extends urf {
    public final ona c0;
    public boolean d0;
    public View e0;
    public View f0;

    public tb9(Context context, wue wueVar, ona onaVar) {
        super(context, wueVar);
        this.c0 = onaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final void D(View view, float f) {
        if (view.getTranslationX() == f) {
            return;
        }
        super.D(view, f);
        invalidate();
    }

    public final void K(View view) {
        this.e0 = null;
        this.f0 = null;
        ona onaVar = this.c0;
        onaVar.f("PAGE_BOUND", view, 0, 0, true);
        if (onaVar.S == null) {
            return;
        }
        if (onaVar.h0) {
            onaVar.i("page_bound");
        }
        RecyclerView i = onaVar.S.i(view);
        onaVar.b(i);
        onaVar.S.t(i);
        onaVar.s();
    }

    public final void L(MotionEvent motionEvent) {
        String str;
        if (motionEvent != null && motionEvent.getActionMasked() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            ona onaVar = this.c0;
            boolean o = onaVar.o(x, y);
            this.d0 = o;
            if (o) {
                str = "PAGER_DOWN_COMMON";
            } else {
                str = "PAGER_DOWN_PAGE";
            }
            onaVar.g(str);
        }
    }

    @Override
    public final boolean c(MotionEvent motionEvent) {
        if (!this.d0 && this.c0.c()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int save = canvas.save();
        float x = view.getX();
        ona onaVar = this.c0;
        canvas.clipRect(x, -onaVar.getTopBleed(), view.getX() + view.getWidth(), onaVar.getBottomBleed() + getHeight());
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
        L(motionEvent);
        if (!this.d0 && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        String str;
        ona onaVar = this.c0;
        if (motionEvent == null) {
            onaVar.g("PAGER_CANCEL_NULL");
            this.d0 = false;
            return z(null);
        }
        L(motionEvent);
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            if (motionEvent.getActionMasked() == 1) {
                str = "PAGER_UP";
            } else {
                str = "PAGER_CANCEL";
            }
            onaVar.g(str);
        }
        if (this.d0 || !z(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void s() {
        ona onaVar = this.c0;
        onaVar.g("PAGER_SCROLL_END");
        onaVar.s();
    }

    @Override
    public final void t() {
        this.e0 = null;
        this.f0 = null;
    }

    @Override
    public final void u(boolean z) {
        this.c0.s();
    }

    @Override
    public final void y(int i) {
        ona onaVar = this.c0;
        onaVar.g("PAGER_TAB_END");
        onaVar.s();
    }

    @Override
    public final boolean z(MotionEvent motionEvent) {
        boolean z = this.L;
        boolean z2 = super.z(motionEvent);
        if (z && !this.L && motionEvent != null && motionEvent.getActionMasked() == 2) {
            View[] viewPages = getViewPages();
            View view = viewPages[0];
            View view2 = viewPages[1];
            if (view != null && view2 != null && view.getTranslationX() == 0.0f && view.getMeasuredWidth() > 0 && Math.abs(view2.getTranslationX()) >= view.getMeasuredWidth()) {
                this.e0 = view;
                this.f0 = view2;
                ona onaVar = this.c0;
                onaVar.g("PAGER_DRAG_ABORTED");
                onaVar.s();
            }
        }
        return z2;
    }
}
