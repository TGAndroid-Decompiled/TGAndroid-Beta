package defpackage;

import android.graphics.Rect;
import android.view.GestureDetector;
import android.widget.FrameLayout;
public final class p21 extends FrameLayout {
    public final z31 E;
    public final d31 a;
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

    public p21(z31 z31Var, d31 d31Var, FrameLayout frameLayout) {
        super(d31Var.getContext());
        this.E = z31Var;
        this.y = frameLayout;
        this.b = new Rect();
        this.a = d31Var;
        GestureDetector gestureDetector = new GestureDetector(d31Var.getContext(), new o31(this, d31Var));
        this.c = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        addView(d31Var);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p21.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
