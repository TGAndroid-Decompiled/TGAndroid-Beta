package defpackage;

import android.graphics.Rect;
import android.view.GestureDetector;
import android.widget.FrameLayout;
public final class t21 extends FrameLayout {
    public final c41 H;
    public final h31 a;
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

    public t21(c41 c41Var, h31 h31Var, FrameLayout frameLayout) {
        super(h31Var.getContext());
        this.H = c41Var;
        this.y = frameLayout;
        this.b = new Rect();
        this.a = h31Var;
        GestureDetector gestureDetector = new GestureDetector(h31Var.getContext(), new r31(this, h31Var, (byte) 0));
        this.c = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        addView(h31Var);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t21.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
