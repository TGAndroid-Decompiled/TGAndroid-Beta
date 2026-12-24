package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class scb extends z5d {
    public final meb c0;

    public scb(meb mebVar, Context context) {
        super(context, null);
        this.c0 = mebVar;
    }

    @Override
    public final void F(View view, float f) {
        View view2;
        q85 q85Var;
        q85 q85Var2;
        vcb vcbVar;
        vcb vcbVar2;
        vcb vcbVar3;
        if (getMeasuredWidth() <= 0) {
            view.setTranslationX(f);
            return;
        }
        float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
        meb mebVar = this.c0;
        view.setTranslationX(((-i) * 2.0f * mebVar.v0) + f);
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
                q85Var = mebVar.W1;
                if (q85Var != null && view2 == q85Var.S1 && (vcbVar3 = q85Var.Y1) != null) {
                    vcbVar3.invalidate();
                }
                if (view2 == mebVar.S1 && (vcbVar2 = mebVar.Y1) != null) {
                    vcbVar2.invalidate();
                }
                q85Var2 = mebVar.X1;
                if (q85Var2 == null && view2 == q85Var2.S1 && (vcbVar = q85Var2.Y1) != null) {
                    vcbVar.invalidate();
                    return;
                }
                return;
            }
        }
        view2 = null;
        q85Var = mebVar.W1;
        if (q85Var != null) {
            vcbVar3.invalidate();
        }
        if (view2 == mebVar.S1) {
            vcbVar2.invalidate();
        }
        q85Var2 = mebVar.X1;
        if (q85Var2 == null) {
        }
    }

    @Override
    public final void G() {
        super.G();
        int i = this.b;
        meb mebVar = this.c0;
        boolean z = false;
        if (i != mebVar.B1(false)) {
            if (this.b > mebVar.B1(false)) {
                z = true;
            }
            cn.g3(new ad8((byte) 16, this, z));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        meb mebVar = this.c0;
        canvas.clipRect(mebVar.v0, -getHeight(), getWidth() - mebVar.v0, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean f(MotionEvent motionEvent) {
        odb odbVar = this.c0.c3;
        if (odbVar != null && !odbVar.c(0)) {
            return false;
        }
        return true;
    }

    @Override
    public final float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth() - (this.c0.v0 << 1));
    }
}
