package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.widget.FrameLayout;
import org.telegram.messenger.a;
public final class qd5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final pd5 e;
    public final pn3 f;
    public final float h;
    public final sd5 n;

    public qd5(sd5 sd5Var, Context context, float f) {
        super(context);
        this.n = sd5Var;
        this.h = f;
        this.e = new pd5(this);
        this.f = new pn3((byte) 15);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = gl.q;
        int i3 = point.x;
        sd5 sd5Var = this.n;
        if (i3 != sd5Var.K || sd5Var.L != point.y) {
            sd5Var.K = i3;
            sd5Var.L = point.y;
            if (sd5Var.M < 0.0f) {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
                this.n.M = sharedPreferences.getFloat("relativeX", 1.0f);
                this.n.N = sharedPreferences.getFloat("relativeY", 0.4f);
            }
            sd5 sd5Var2 = sd5.f0;
            if (sd5Var2 != null) {
                sd5 sd5Var3 = this.n;
                float f = sd5Var3.M;
                float f2 = sd5Var3.N;
                float f3 = -gl.M(36.0f);
                sd5Var2.s.x = (int) of4.A(point.x - (2.0f * f3), gl.M(105.0f), f, f3);
                sd5Var2.s.y = (int) ((point.y - gl.M(105.0f)) * f2);
                sd5Var2.i();
                qd5 qd5Var = sd5Var2.a;
                if (qd5Var.getParent() != null) {
                    sd5Var2.n.updateViewLayout(qd5Var, sd5Var2.s);
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd5.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
