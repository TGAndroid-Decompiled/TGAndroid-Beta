package defpackage;

import android.graphics.Rect;
import android.view.GestureDetector;
import android.widget.FrameLayout;
public final class l21 extends FrameLayout {
    public final v31 E;
    public final z21 a;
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

    public l21(v31 v31Var, z21 z21Var, FrameLayout frameLayout) {
        super(z21Var.getContext());
        this.E = v31Var;
        this.y = frameLayout;
        this.b = new Rect();
        this.a = z21Var;
        GestureDetector gestureDetector = new GestureDetector(z21Var.getContext(), new k31(this, z21Var));
        this.c = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        addView(z21Var);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l21.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
