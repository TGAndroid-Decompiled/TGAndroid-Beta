package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class ubb extends o4d {
    public final ndb c0;

    public ubb(ndb ndbVar, Context context) {
        super(context, null);
        this.c0 = ndbVar;
    }

    @Override
    public final void F(View view, float f) {
        View view2;
        o85 o85Var;
        o85 o85Var2;
        xbb xbbVar;
        xbb xbbVar2;
        xbb xbbVar3;
        if (getMeasuredWidth() <= 0) {
            view.setTranslationX(f);
            return;
        }
        float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
        ndb ndbVar = this.c0;
        view.setTranslationX(((-i) * 2.0f * ndbVar.v0) + f);
        float f2 = 0.0f;
        if (i <= 0.0f) {
            f2 = view.getMeasuredWidth();
        }
        view.setPivotX(f2);
        view.setCameraDistance(view.getMeasuredHeight() * 3.4f);
        view.setScaleX(1.0f - Math.abs(0.25f * i));
        view.setRotationY(i * 10.0f);
        if (view instanceof FrameLayout) {
            FrameLayout frameLayout = (FrameLayout) view;
            if (frameLayout.getChildCount() > 0) {
                view2 = frameLayout.getChildAt(0);
                o85Var = ndbVar.W1;
                if (o85Var != null && view2 == o85Var.S1 && (xbbVar3 = o85Var.Y1) != null) {
                    xbbVar3.invalidate();
                }
                if (view2 == ndbVar.S1 && (xbbVar2 = ndbVar.Y1) != null) {
                    xbbVar2.invalidate();
                }
                o85Var2 = ndbVar.X1;
                if (o85Var2 == null && view2 == o85Var2.S1 && (xbbVar = o85Var2.Y1) != null) {
                    xbbVar.invalidate();
                    return;
                }
                return;
            }
        }
        view2 = null;
        o85Var = ndbVar.W1;
        if (o85Var != null) {
            xbbVar3.invalidate();
        }
        if (view2 == ndbVar.S1) {
            xbbVar2.invalidate();
        }
        o85Var2 = ndbVar.X1;
        if (o85Var2 == null) {
        }
    }

    @Override
    public final void G() {
        super.G();
        int i = this.b;
        ndb ndbVar = this.c0;
        boolean z = false;
        if (i != ndbVar.B1(false)) {
            if (this.b > ndbVar.B1(false)) {
                z = true;
            }
            cn.g3(new mj8((byte) 15, this, z));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        ndb ndbVar = this.c0;
        canvas.clipRect(ndbVar.v0, -getHeight(), getWidth() - ndbVar.v0, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean f(MotionEvent motionEvent) {
        pcb pcbVar = this.c0.c3;
        if (pcbVar != null && !pcbVar.c(0)) {
            return false;
        }
        return true;
    }

    @Override
    public final float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth() - (this.c0.v0 << 1));
    }
}
