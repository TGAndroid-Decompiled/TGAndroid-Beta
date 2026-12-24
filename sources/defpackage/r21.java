package defpackage;

import android.graphics.Rect;
import android.view.GestureDetector;
import android.widget.FrameLayout;
public final class r21 extends FrameLayout {
    public final b41 E;
    public final f31 a;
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

    public r21(b41 b41Var, f31 f31Var, FrameLayout frameLayout) {
        super(f31Var.getContext());
        this.E = b41Var;
        this.y = frameLayout;
        this.b = new Rect();
        this.a = f31Var;
        GestureDetector gestureDetector = new GestureDetector(f31Var.getContext(), new q31(this, f31Var));
        this.c = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        addView(f31Var);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r21.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
