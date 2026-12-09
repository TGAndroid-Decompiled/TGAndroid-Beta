package defpackage;

import android.graphics.Rect;
import android.view.GestureDetector;
import android.widget.FrameLayout;
public final class u21 extends FrameLayout {
    public final e41 E;
    public final i31 a;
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

    public u21(e41 e41Var, i31 i31Var, FrameLayout frameLayout) {
        super(i31Var.getContext());
        this.E = e41Var;
        this.y = frameLayout;
        this.b = new Rect();
        this.a = i31Var;
        GestureDetector gestureDetector = new GestureDetector(i31Var.getContext(), new t31(this, i31Var));
        this.c = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        addView(i31Var);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u21.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
