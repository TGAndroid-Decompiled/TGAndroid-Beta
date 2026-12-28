package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public class mf9 extends tff {
    public final msa c0;
    public boolean d0;
    public View e0;
    public View f0;

    public mf9(Context context, wie wieVar, msa msaVar) {
        super(context, wieVar);
        this.c0 = msaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final void A(int i) {
        msa msaVar = this.c0;
        msaVar.g("PAGER_TAB_END");
        msaVar.s();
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
                msa msaVar = this.c0;
                msaVar.g("PAGER_DRAG_ABORTED");
                msaVar.s();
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
        msa msaVar = this.c0;
        msaVar.f("PAGE_BOUND", view, 0, 0, true);
        if (msaVar.S == null) {
            return;
        }
        if (msaVar.h0) {
            msaVar.i("page_bound");
        }
        RecyclerView i = msaVar.S.i(view);
        msaVar.b(i);
        msaVar.S.n(i);
        msaVar.s();
    }

    public final void M(MotionEvent motionEvent) {
        String str;
        if (motionEvent != null && motionEvent.getActionMasked() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            msa msaVar = this.c0;
            boolean o = msaVar.o(x, y);
            this.d0 = o;
            if (o) {
                str = "PAGER_DOWN_COMMON";
            } else {
                str = "PAGER_DOWN_PAGE";
            }
            msaVar.g(str);
        }
    }

    @Override
    public final boolean d(MotionEvent motionEvent) {
        if (!this.d0 && this.c0.c()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int save = canvas.save();
        float x = view.getX();
        msa msaVar = this.c0;
        canvas.clipRect(x, -msaVar.getTopBleed(), view.getX() + view.getWidth(), msaVar.getBottomBleed() + getHeight());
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
        if (!this.d0 && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        String str;
        msa msaVar = this.c0;
        if (motionEvent == null) {
            msaVar.g("PAGER_CANCEL_NULL");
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
            msaVar.g(str);
        }
        if (this.d0 || !B(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void u() {
        msa msaVar = this.c0;
        msaVar.g("PAGER_SCROLL_END");
        msaVar.s();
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
