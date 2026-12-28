package defpackage;

import android.graphics.Rect;
import android.view.GestureDetector;
import android.widget.FrameLayout;
public final class e31 extends FrameLayout {
    public final n41 H;
    public final s31 a;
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

    public e31(n41 n41Var, s31 s31Var, FrameLayout frameLayout) {
        super(s31Var.getContext());
        this.H = n41Var;
        this.y = frameLayout;
        this.b = new Rect();
        this.a = s31Var;
        GestureDetector gestureDetector = new GestureDetector(s31Var.getContext(), new c41(this, s31Var));
        this.c = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        addView(s31Var);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e31.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
