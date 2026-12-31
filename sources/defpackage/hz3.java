package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import java.lang.reflect.Field;
public final class hz3 extends PopupWindow {
    public static Field f;
    public static final g8 g = new Object();
    public ViewTreeObserver.OnScrollChangedListener a;
    public ViewTreeObserver b;
    public final gz3 c;
    public boolean d;
    public final int e;

    public hz3(gz3 gz3Var) {
        super(gz3Var);
        float f2;
        if (pm.S1()) {
            f2 = 40.0f;
        } else {
            f2 = 32.0f;
        }
        this.e = pm.M(f2);
        this.c = gz3Var;
        setOutsideTouchable(true);
        setClippingEnabled(true);
        setInputMethodMode(2);
        setSoftInputMode(0);
        gz3Var.setFocusableInTouchMode(true);
        gz3Var.setOnKeyListener(new z6(this, (byte) 3));
    }

    public final void a(View view) {
        ViewTreeObserver viewTreeObserver;
        if (this.a != null) {
            if (view.getWindowToken() != null) {
                viewTreeObserver = view.getViewTreeObserver();
            } else {
                viewTreeObserver = null;
            }
            ViewTreeObserver viewTreeObserver2 = this.b;
            if (viewTreeObserver != viewTreeObserver2) {
                if (viewTreeObserver2 != null && viewTreeObserver2.isAlive()) {
                    this.b.removeOnScrollChangedListener(this.a);
                }
                this.b = viewTreeObserver;
                if (viewTreeObserver != null) {
                    viewTreeObserver.addOnScrollChangedListener(this.a);
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        ViewTreeObserver viewTreeObserver;
        setFocusable(false);
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
        if (this.a != null && (viewTreeObserver = this.b) != null) {
            if (viewTreeObserver.isAlive()) {
                this.b.removeOnScrollChangedListener(this.a);
            }
            this.b = null;
        }
    }

    @Override
    public final void showAsDropDown(View view, int i, int i2) {
        try {
            super.showAsDropDown(view, i, i2);
            a(view);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void showAtLocation(View view, int i, int i2, int i3) {
        ViewTreeObserver viewTreeObserver;
        super.showAtLocation(view, i, i2, i3);
        if (this.a != null && (viewTreeObserver = this.b) != null) {
            if (viewTreeObserver.isAlive()) {
                this.b.removeOnScrollChangedListener(this.a);
            }
            this.b = null;
        }
    }

    @Override
    public final void update(View view, int i, int i2, int i3, int i4) {
        super.update(view, i, i2, i3, i4);
        a(view);
    }

    @Override
    public final void update(View view, int i, int i2) {
        super.update(view, i, i2);
        a(view);
    }
}
