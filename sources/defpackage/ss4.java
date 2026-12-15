package defpackage;

import android.view.View;
import android.view.ViewConfiguration;
public abstract class ss4 implements View.OnTouchListener, View.OnAttachStateChangeListener {
    public final float a;
    public final int b;
    public final int c;
    public final View d;
    public rs4 e;
    public rs4 f;
    public boolean h;
    public int n;
    public final int[] r = new int[2];

    public ss4(View view) {
        this.d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.b = tapTimeout;
        this.c = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        rs4 rs4Var = this.f;
        View view = this.d;
        if (rs4Var != null) {
            view.removeCallbacks(rs4Var);
        }
        rs4 rs4Var2 = this.e;
        if (rs4Var2 != null) {
            view.removeCallbacks(rs4Var2);
        }
    }

    public abstract zta b();

    public abstract boolean c();

    public boolean d() {
        zta b = b();
        if (b != null && b.a()) {
            b.dismiss();
            return true;
        }
        return true;
    }

    @Override
    public final boolean onTouch(android.view.View r13, android.view.MotionEvent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ss4.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        this.h = false;
        this.n = -1;
        rs4 rs4Var = this.e;
        if (rs4Var != null) {
            this.d.removeCallbacks(rs4Var);
        }
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
    }
}
