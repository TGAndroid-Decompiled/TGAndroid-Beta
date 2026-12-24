package defpackage;

import android.graphics.Rect;
import android.view.GestureDetector;
import android.widget.FrameLayout;
public final class m41 extends FrameLayout {
    public final w51 H;
    public final a51 a;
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

    public m41(w51 w51Var, a51 a51Var, FrameLayout frameLayout) {
        super(a51Var.getContext());
        this.H = w51Var;
        this.y = frameLayout;
        this.b = new Rect();
        this.a = a51Var;
        GestureDetector gestureDetector = new GestureDetector(a51Var.getContext(), new l51(this, a51Var));
        this.c = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        addView(a51Var);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m41.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
