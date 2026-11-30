package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public class va9 extends umc {
    public final poa W;
    public boolean a0;
    public View b0;
    public View c0;

    public va9(Context context, trb trbVar, poa poaVar) {
        super(context, trbVar);
        this.W = poaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final void B(int i) {
        poa poaVar = this.W;
        poaVar.g("PAGER_TAB_END");
        poaVar.s();
    }

    @Override
    public final boolean C(MotionEvent motionEvent) {
        boolean z = this.I;
        boolean C = super.C(motionEvent);
        if (z && !this.I && motionEvent != null && motionEvent.getActionMasked() == 2) {
            View[] viewPages = getViewPages();
            View view = viewPages[0];
            View view2 = viewPages[1];
            if (view != null && view2 != null && view.getTranslationX() == 0.0f && view.getMeasuredWidth() > 0 && Math.abs(view2.getTranslationX()) >= view.getMeasuredWidth()) {
                this.b0 = view;
                this.c0 = view2;
                poa poaVar = this.W;
                poaVar.g("PAGER_DRAG_ABORTED");
                poaVar.s();
            }
        }
        return C;
    }

    @Override
    public final void G(View view, float f) {
        if (view.getTranslationX() == f) {
            return;
        }
        super.G(view, f);
        invalidate();
    }

    public final void M(View view) {
        this.b0 = null;
        this.c0 = null;
        poa poaVar = this.W;
        poaVar.f("PAGE_BOUND", view, 0, 0, true);
        if (poaVar.P == null) {
            return;
        }
        if (poaVar.e0) {
            poaVar.i("page_bound");
        }
        RecyclerView i = poaVar.P.i(view);
        poaVar.b(i);
        poaVar.P.q(i);
        poaVar.s();
    }

    public final void N(MotionEvent motionEvent) {
        String str;
        if (motionEvent != null && motionEvent.getActionMasked() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            poa poaVar = this.W;
            boolean o = poaVar.o(x, y);
            this.a0 = o;
            if (o) {
                str = "PAGER_DOWN_COMMON";
            } else {
                str = "PAGER_DOWN_PAGE";
            }
            poaVar.g(str);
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
        poa poaVar = this.W;
        canvas.clipRect(x, -poaVar.getTopBleed(), view.getX() + view.getWidth(), poaVar.getBottomBleed() + getHeight());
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
        N(motionEvent);
        if (!this.a0 && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        String str;
        poa poaVar = this.W;
        if (motionEvent == null) {
            poaVar.g("PAGER_CANCEL_NULL");
            this.a0 = false;
            return C(null);
        }
        N(motionEvent);
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            if (motionEvent.getActionMasked() == 1) {
                str = "PAGER_UP";
            } else {
                str = "PAGER_CANCEL";
            }
            poaVar.g(str);
        }
        if (this.a0 || !C(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void v() {
        poa poaVar = this.W;
        poaVar.g("PAGER_SCROLL_END");
        poaVar.s();
    }

    @Override
    public final void w() {
        this.b0 = null;
        this.c0 = null;
    }

    @Override
    public final void x(boolean z) {
        this.W.s();
    }
}
