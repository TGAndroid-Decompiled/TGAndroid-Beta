package defpackage;

import android.graphics.Rect;
import android.view.GestureDetector;
import android.widget.FrameLayout;
public final class f31 extends FrameLayout {
    public final o41 H;
    public final t31 a;
    public final Rect b;
    public final GestureDetector c;
    public boolean d;
    public boolean e;
    public float f;
    public float h;
    public float n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public final FrameLayout y;

    public f31(o41 o41Var, t31 t31Var, FrameLayout frameLayout) {
        super(t31Var.getContext());
        this.H = o41Var;
        this.y = frameLayout;
        this.b = new Rect();
        this.a = t31Var;
        GestureDetector gestureDetector = new GestureDetector(t31Var.getContext(), new d41(this, t31Var));
        this.c = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        addView(t31Var);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f31.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
