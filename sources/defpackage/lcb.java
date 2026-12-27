package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class lcb extends fpe {
    public final geb c0;

    public lcb(geb gebVar, Context context) {
        super(context, null);
        this.c0 = gebVar;
    }

    @Override
    public final void F(View view, float f) {
        View view2;
        l85 l85Var;
        l85 l85Var2;
        ocb ocbVar;
        ocb ocbVar2;
        ocb ocbVar3;
        if (getMeasuredWidth() <= 0) {
            view.setTranslationX(f);
            return;
        }
        float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
        geb gebVar = this.c0;
        view.setTranslationX(((-i) * 2.0f * gebVar.v0) + f);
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
                l85Var = gebVar.W1;
                if (l85Var != null && view2 == l85Var.S1 && (ocbVar3 = l85Var.Y1) != null) {
                    ocbVar3.invalidate();
                }
                if (view2 == gebVar.S1 && (ocbVar2 = gebVar.Y1) != null) {
                    ocbVar2.invalidate();
                }
                l85Var2 = gebVar.X1;
                if (l85Var2 == null && view2 == l85Var2.S1 && (ocbVar = l85Var2.Y1) != null) {
                    ocbVar.invalidate();
                    return;
                }
                return;
            }
        }
        view2 = null;
        l85Var = gebVar.W1;
        if (l85Var != null) {
            ocbVar3.invalidate();
        }
        if (view2 == gebVar.S1) {
            ocbVar2.invalidate();
        }
        l85Var2 = gebVar.X1;
        if (l85Var2 == null) {
        }
    }

    @Override
    public final void G() {
        super.G();
        int i = this.b;
        geb gebVar = this.c0;
        boolean z = false;
        if (i != gebVar.B1(false)) {
            if (this.b > gebVar.B1(false)) {
                z = true;
            }
            an.h3(new vc8((byte) 16, this, z));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        geb gebVar = this.c0;
        canvas.clipRect(gebVar.v0, -getHeight(), getWidth() - gebVar.v0, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean f(MotionEvent motionEvent) {
        idb idbVar = this.c0.c3;
        if (idbVar != null && !idbVar.c(0)) {
            return false;
        }
        return true;
    }

    @Override
    public final float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth() - (this.c0.v0 << 1));
    }
}
