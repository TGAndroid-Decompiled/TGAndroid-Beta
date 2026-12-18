package defpackage;

import android.graphics.Rect;
import android.view.GestureDetector;
import android.widget.FrameLayout;
public final class m31 extends FrameLayout {
    public final w41 H;
    public final a41 a;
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

    public m31(w41 w41Var, a41 a41Var, FrameLayout frameLayout) {
        super(a41Var.getContext());
        this.H = w41Var;
        this.y = frameLayout;
        this.b = new Rect();
        this.a = a41Var;
        GestureDetector gestureDetector = new GestureDetector(a41Var.getContext(), new l41(this, a41Var));
        this.c = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        addView(a41Var);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m31.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
