package defpackage;

import android.graphics.Rect;
import android.view.GestureDetector;
import android.widget.FrameLayout;
public final class m11 extends FrameLayout {
    public final w21 E;
    public final a21 a;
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

    public m11(w21 w21Var, a21 a21Var, FrameLayout frameLayout) {
        super(a21Var.getContext());
        this.E = w21Var;
        this.y = frameLayout;
        this.b = new Rect();
        this.a = a21Var;
        GestureDetector gestureDetector = new GestureDetector(a21Var.getContext(), new l21(this, a21Var));
        this.c = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        addView(a21Var);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m11.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
