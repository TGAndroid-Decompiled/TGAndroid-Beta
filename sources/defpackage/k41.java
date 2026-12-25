package defpackage;

import android.graphics.Rect;
import android.view.GestureDetector;
import android.widget.FrameLayout;
public final class k41 extends FrameLayout {
    public final u51 H;
    public final y41 a;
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

    public k41(u51 u51Var, y41 y41Var, FrameLayout frameLayout) {
        super(y41Var.getContext());
        this.H = u51Var;
        this.y = frameLayout;
        this.b = new Rect();
        this.a = y41Var;
        GestureDetector gestureDetector = new GestureDetector(y41Var.getContext(), new j51(this, y41Var));
        this.c = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        addView(y41Var);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k41.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
