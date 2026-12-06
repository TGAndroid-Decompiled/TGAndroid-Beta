package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public class fe9 extends tqc {
    public final gsa W;
    public boolean a0;
    public View b0;
    public View c0;

    public fe9(Context context, nvb nvbVar, gsa gsaVar) {
        super(context, nvbVar);
        this.W = gsaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final void A(int i) {
        gsa gsaVar = this.W;
        gsaVar.g("PAGER_TAB_END");
        gsaVar.s();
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
                gsa gsaVar = this.W;
                gsaVar.g("PAGER_DRAG_ABORTED");
                gsaVar.s();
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
        gsa gsaVar = this.W;
        gsaVar.f("PAGE_BOUND", view, 0, 0, true);
        if (gsaVar.P == null) {
            return;
        }
        if (gsaVar.e0) {
            gsaVar.i("page_bound");
        }
        RecyclerView g = gsaVar.P.g(view);
        gsaVar.b(g);
        gsaVar.P.o(g);
        gsaVar.s();
    }

    public final void M(MotionEvent motionEvent) {
        String str;
        if (motionEvent != null && motionEvent.getActionMasked() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            gsa gsaVar = this.W;
            boolean o = gsaVar.o(x, y);
            this.a0 = o;
            if (o) {
                str = "PAGER_DOWN_COMMON";
            } else {
                str = "PAGER_DOWN_PAGE";
            }
            gsaVar.g(str);
        }
    }

    @Override
    public final boolean c(MotionEvent motionEvent) {
        if (!this.a0 && this.W.c()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int save = canvas.save();
        float x = view.getX();
        gsa gsaVar = this.W;
        canvas.clipRect(x, -gsaVar.getTopBleed(), view.getX() + view.getWidth(), gsaVar.getBottomBleed() + getHeight());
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
        gsa gsaVar = this.W;
        if (motionEvent == null) {
            gsaVar.g("PAGER_CANCEL_NULL");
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
            gsaVar.g(str);
        }
        if (this.a0 || !B(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void t() {
        gsa gsaVar = this.W;
        gsaVar.g("PAGER_SCROLL_END");
        gsaVar.s();
    }

    @Override
    public final void u() {
        this.b0 = null;
        this.c0 = null;
    }

    @Override
    public final void w(boolean z) {
        this.W.s();
    }
}
