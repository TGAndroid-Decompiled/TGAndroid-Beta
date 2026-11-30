package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.widget.FrameLayout;
import org.telegram.messenger.a;
public final class nb5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final mb5 e;
    public final tm3 f;
    public final float h;
    public final pb5 n;

    public nb5(pb5 pb5Var, Context context, float f) {
        super(context);
        this.n = pb5Var;
        this.h = f;
        this.e = new mb5(this);
        this.f = new tm3((byte) 15);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = gl.q;
        int i3 = point.x;
        pb5 pb5Var = this.n;
        if (i3 != pb5Var.K || pb5Var.L != point.y) {
            pb5Var.K = i3;
            pb5Var.L = point.y;
            if (pb5Var.M < 0.0f) {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
                this.n.M = sharedPreferences.getFloat("relativeX", 1.0f);
                this.n.N = sharedPreferences.getFloat("relativeY", 0.4f);
            }
            pb5 pb5Var2 = pb5.f0;
            if (pb5Var2 != null) {
                pb5 pb5Var3 = this.n;
                float f = pb5Var3.M;
                float f2 = pb5Var3.N;
                float f3 = -gl.M(36.0f);
                pb5Var2.s.x = (int) me4.A(point.x - (2.0f * f3), gl.M(105.0f), f, f3);
                pb5Var2.s.y = (int) ((point.y - gl.M(105.0f)) * f2);
                pb5Var2.i();
                nb5 nb5Var = pb5Var2.a;
                if (nb5Var.getParent() != null) {
                    pb5Var2.n.updateViewLayout(nb5Var, pb5Var2.s);
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nb5.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
