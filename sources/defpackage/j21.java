package defpackage;

import android.graphics.Rect;
import android.view.GestureDetector;
import android.widget.FrameLayout;
public final class j21 extends FrameLayout {
    public final t31 E;
    public final x21 a;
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

    public j21(t31 t31Var, x21 x21Var, FrameLayout frameLayout) {
        super(x21Var.getContext());
        this.E = t31Var;
        this.y = frameLayout;
        this.b = new Rect();
        this.a = x21Var;
        GestureDetector gestureDetector = new GestureDetector(x21Var.getContext(), new i31(this, x21Var));
        this.c = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        addView(x21Var);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j21.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
