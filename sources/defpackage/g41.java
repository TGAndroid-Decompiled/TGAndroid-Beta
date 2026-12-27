package defpackage;

import android.graphics.Rect;
import android.view.GestureDetector;
import android.widget.FrameLayout;
public final class g41 extends FrameLayout {
    public final q51 H;
    public final u41 a;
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

    public g41(q51 q51Var, u41 u41Var, FrameLayout frameLayout) {
        super(u41Var.getContext());
        this.H = q51Var;
        this.y = frameLayout;
        this.b = new Rect();
        this.a = u41Var;
        GestureDetector gestureDetector = new GestureDetector(u41Var.getContext(), new f51(this, u41Var));
        this.c = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        addView(u41Var);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g41.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
