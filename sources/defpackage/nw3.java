package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.webkit.WebView;
public final class nw3 extends WebView {
    public final byte a;
    public final Context b;
    public final KeyEvent.Callback c;

    public nw3(KeyEvent.Callback callback, Context context, Context context2, byte b) {
        super(context);
        this.a = b;
        this.c = callback;
        this.b = context2;
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.draw(canvas);
                ViewParent parent = getParent();
                ah8 ah8Var = (ah8) this.c;
                if (parent != ah8Var && ah8Var.h.getVisibility() == 0) {
                    canvas.drawColor(-16777216);
                    ah8Var.j(canvas, getWidth(), getHeight());
                    return;
                }
                return;
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 0:
                gl.u((Activity) this.b, true);
                super.onAttachedToWindow();
                return;
            default:
                gl.u(this.b, true);
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 0:
                gl.u((Activity) this.b, false);
                super.onDetachedFromWindow();
                return;
            default:
                gl.u(this.b, false);
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                boolean onTouchEvent = super.onTouchEvent(motionEvent);
                if (onTouchEvent) {
                    int action = motionEvent.getAction();
                    rw3 rw3Var = (rw3) this.c;
                    if (action == 1) {
                        rw3Var.C0 = false;
                    } else {
                        rw3Var.C0 = true;
                    }
                }
                return onTouchEvent;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }
}
