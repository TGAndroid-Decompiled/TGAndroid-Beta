package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;
public final class c22 extends xw3 {
    public boolean d0;
    public int e0;
    public int f0;
    public ValueAnimator g0;
    public final f32 h0;

    public c22(f32 f32Var, Context context, o22 o22Var, iwb iwbVar) {
        super(context, o22Var, null, 1, true, iwbVar);
        this.h0 = f32Var;
    }

    @Override
    public final void c() {
        this.h0.M1.invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.d0) {
            jw3 editText = this.h0.N1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.f0 - editText.getScrollY()) + (this.e0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new fl(this, editText, (byte) 8));
            ValueAnimator valueAnimator = this.g0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.g0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(t63.f);
            ofFloat.start();
            this.d0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void f() {
        super/*iz*/.dismiss();
    }

    @Override
    public final void g() {
        super.g();
        a54 emojiView = getEmojiView();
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
        if (eVar instanceof kw1) {
            kw1.E6(menu, ((kw1) eVar).h, true, true, true, true);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        f32 f32Var = this.h0;
        c22 c22Var = f32Var.N1;
        if (!f32Var.A2) {
            if (motionEvent.getX() > c22Var.getEditText().getLeft() && motionEvent.getX() < c22Var.getEditText().getRight() && motionEvent.getY() > c22Var.getEditText().getTop() && motionEvent.getY() < c22Var.getEditText().getBottom()) {
                f32Var.A0(c22Var.getEditText(), true);
            } else {
                f32Var.A0(c22Var.getEditText(), false);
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
        f32 f32Var = this.h0;
        z12 z12Var = f32Var.M1;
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
        if (!f32Var.h1) {
            if (i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim())) {
                z = true;
            }
            f32Var.Z0(z);
        }
        f32Var.a3 = z12Var.getTop() + f32Var.o3.a + f32Var.Z2;
        z12Var.invalidate();
        f32Var.l1();
    }

    @Override
    public final void x() {
        this.h0.q3 = true;
    }
}
