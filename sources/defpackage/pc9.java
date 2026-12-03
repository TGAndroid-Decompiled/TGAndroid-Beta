package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public class pc9 extends voc {
    public final mqa W;
    public boolean a0;
    public View b0;
    public View c0;

    public pc9(Context context, rtb rtbVar, mqa mqaVar) {
        super(context, rtbVar);
        this.W = mqaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final boolean A(MotionEvent motionEvent) {
        boolean z = this.I;
        boolean A = super.A(motionEvent);
        if (z && !this.I && motionEvent != null && motionEvent.getActionMasked() == 2) {
            View[] viewPages = getViewPages();
            View view = viewPages[0];
            View view2 = viewPages[1];
            if (view != null && view2 != null && view.getTranslationX() == 0.0f && view.getMeasuredWidth() > 0 && Math.abs(view2.getTranslationX()) >= view.getMeasuredWidth()) {
                this.b0 = view;
                this.c0 = view2;
                mqa mqaVar = this.W;
                mqaVar.g("PAGER_DRAG_ABORTED");
                mqaVar.s();
            }
        }
        return A;
    }

    @Override
    public final void E(View view, float f) {
        if (view.getTranslationX() == f) {
            return;
        }
        super.E(view, f);
        invalidate();
    }

    public final void K(View view) {
        this.b0 = null;
        this.c0 = null;
        mqa mqaVar = this.W;
        mqaVar.f("PAGE_BOUND", view, 0, 0, true);
        if (mqaVar.P == null) {
            return;
        }
        if (mqaVar.e0) {
            mqaVar.i("page_bound");
        }
        RecyclerView i = mqaVar.P.i(view);
        mqaVar.b(i);
        mqaVar.P.q(i);
        mqaVar.s();
    }

    public final void L(MotionEvent motionEvent) {
        String str;
        if (motionEvent != null && motionEvent.getActionMasked() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            mqa mqaVar = this.W;
            boolean o = mqaVar.o(x, y);
            this.a0 = o;
            if (o) {
                str = "PAGER_DOWN_COMMON";
            } else {
                str = "PAGER_DOWN_PAGE";
            }
            mqaVar.g(str);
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
        mqa mqaVar = this.W;
        canvas.clipRect(x, -mqaVar.getTopBleed(), view.getX() + view.getWidth(), mqaVar.getBottomBleed() + getHeight());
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
        if (!this.a0 && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        String str;
        mqa mqaVar = this.W;
        if (motionEvent == null) {
            mqaVar.g("PAGER_CANCEL_NULL");
            this.a0 = false;
            return A(null);
        }
        L(motionEvent);
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            if (motionEvent.getActionMasked() == 1) {
                str = "PAGER_UP";
            } else {
                str = "PAGER_CANCEL";
            }
            mqaVar.g(str);
        }
        if (this.a0 || !A(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void t() {
        mqa mqaVar = this.W;
        mqaVar.g("PAGER_SCROLL_END");
        mqaVar.s();
    }

    @Override
    public final void u() {
        this.b0 = null;
        this.c0 = null;
    }

    @Override
    public final void v(boolean z) {
        this.W.s();
    }

    @Override
    public final void z(int i) {
        mqa mqaVar = this.W;
        mqaVar.g("PAGER_TAB_END");
        mqaVar.s();
    }
}
