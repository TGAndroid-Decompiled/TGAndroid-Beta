package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public class bf9 extends crc {
    public final vsa W;
    public boolean a0;
    public View b0;
    public View c0;

    public bf9(Context context, ewb ewbVar, vsa vsaVar) {
        super(context, ewbVar);
        this.W = vsaVar;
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
        this.b0 = null;
        this.c0 = null;
        vsa vsaVar = this.W;
        vsaVar.f("PAGE_BOUND", view, 0, 0, true);
        if (vsaVar.P == null) {
            return;
        }
        if (vsaVar.e0) {
            vsaVar.i("page_bound");
        }
        RecyclerView j = vsaVar.P.j(view);
        vsaVar.b(j);
        vsaVar.P.r(j);
        vsaVar.s();
    }

    public final void L(MotionEvent motionEvent) {
        String str;
        if (motionEvent != null && motionEvent.getActionMasked() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            vsa vsaVar = this.W;
            boolean o = vsaVar.o(x, y);
            this.a0 = o;
            if (o) {
                str = "PAGER_DOWN_COMMON";
            } else {
                str = "PAGER_DOWN_PAGE";
            }
            vsaVar.g(str);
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
        vsa vsaVar = this.W;
        canvas.clipRect(x, -vsaVar.getTopBleed(), view.getX() + view.getWidth(), vsaVar.getBottomBleed() + getHeight());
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
        vsa vsaVar = this.W;
        if (motionEvent == null) {
            vsaVar.g("PAGER_CANCEL_NULL");
            this.a0 = false;
            return z(null);
        }
        L(motionEvent);
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            if (motionEvent.getActionMasked() == 1) {
                str = "PAGER_UP";
            } else {
                str = "PAGER_CANCEL";
            }
            vsaVar.g(str);
        }
        if (this.a0 || !z(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void s() {
        vsa vsaVar = this.W;
        vsaVar.g("PAGER_SCROLL_END");
        vsaVar.s();
    }

    @Override
    public final void t() {
        this.b0 = null;
        this.c0 = null;
    }

    @Override
    public final void u(boolean z) {
        this.W.s();
    }

    @Override
    public final void y(int i) {
        vsa vsaVar = this.W;
        vsaVar.g("PAGER_TAB_END");
        vsaVar.s();
    }

    @Override
    public final boolean z(MotionEvent motionEvent) {
        boolean z = this.I;
        boolean z2 = super.z(motionEvent);
        if (z && !this.I && motionEvent != null && motionEvent.getActionMasked() == 2) {
            View[] viewPages = getViewPages();
            View view = viewPages[0];
            View view2 = viewPages[1];
            if (view != null && view2 != null && view.getTranslationX() == 0.0f && view.getMeasuredWidth() > 0 && Math.abs(view2.getTranslationX()) >= view.getMeasuredWidth()) {
                this.b0 = view;
                this.c0 = view2;
                vsa vsaVar = this.W;
                vsaVar.g("PAGER_DRAG_ABORTED");
                vsaVar.s();
            }
        }
        return z2;
    }
}
