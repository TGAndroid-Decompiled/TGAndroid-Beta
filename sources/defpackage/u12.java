package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;
public final class u12 extends ow3 {
    public boolean d0;
    public int e0;
    public int f0;
    public ValueAnimator g0;
    public final x22 h0;

    public u12(x22 x22Var, Context context, g22 g22Var, stb stbVar) {
        super(context, g22Var, null, 1, true, stbVar);
        this.h0 = x22Var;
    }

    @Override
    public final void c() {
        this.h0.M1.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.d0) {
            aw3 editText = this.h0.N1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.f0 - editText.getScrollY()) + (this.e0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new tk(this, editText, (byte) 8));
            ValueAnimator valueAnimator = this.g0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.g0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(k63.f);
            ofFloat.start();
            this.d0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void f() {
        super/*xy*/.dismiss();
    }

    @Override
    public final void g() {
        super.g();
        s44 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.h0.T.e);
        }
    }

    @Override
    public final void j(ActionMode actionMode, Menu menu) {
        e eVar = this.h0.k1;
        if (eVar instanceof cw1) {
            cw1.E6(menu, ((cw1) eVar).h, true, true, true, true);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        x22 x22Var = this.h0;
        u12 u12Var = x22Var.N1;
        if (!x22Var.A2) {
            if (motionEvent.getX() > u12Var.getEditText().getLeft() && motionEvent.getX() < u12Var.getEditText().getRight() && motionEvent.getY() > u12Var.getEditText().getTop() && motionEvent.getY() < u12Var.getEditText().getBottom()) {
                x22Var.A0(u12Var.getEditText(), true);
            } else {
                x22Var.A0(u12Var.getEditText(), false);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.h0.l1();
    }

    @Override
    public final void r() {
        this.h0.i1();
    }

    @Override
    public final void t(int i, int i2) {
        x22 x22Var = this.h0;
        r12 r12Var = x22Var.M1;
        boolean z = false;
        if (!TextUtils.isEmpty(getEditText().getText())) {
            this.d0 = true;
            this.e0 = getEditText().getMeasuredHeight();
            this.f0 = getEditText().getScrollY();
            invalidate();
        } else {
            getEditText().animate().cancel();
            getEditText().setOffsetY(0.0f);
            this.d0 = false;
        }
        if (!x22Var.h1) {
            if (i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim())) {
                z = true;
            }
            x22Var.Z0(z);
        }
        x22Var.a3 = r12Var.getTop() + x22Var.o3.a + x22Var.Z2;
        r12Var.invalidate();
        x22Var.l1();
    }

    @Override
    public final void x() {
        this.h0.q3 = true;
    }
}
