package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.widget.FrameLayout;
import org.telegram.messenger.a;
public final class rh5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final ru3 e;
    public final xq3 f;
    public final float h;
    public final th5 n;

    public rh5(th5 th5Var, Context context, float f) {
        super(context);
        this.n = th5Var;
        this.h = f;
        this.e = new ru3(this, (byte) 16);
        this.f = new xq3((byte) 13);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = nm.q;
        int i3 = point.x;
        th5 th5Var = this.n;
        if (i3 != th5Var.N || th5Var.O != point.y) {
            th5Var.N = i3;
            th5Var.O = point.y;
            if (th5Var.P < 0.0f) {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
                this.n.P = sharedPreferences.getFloat("relativeX", 1.0f);
                this.n.Q = sharedPreferences.getFloat("relativeY", 0.4f);
            }
            th5 th5Var2 = th5.i0;
            if (th5Var2 != null) {
                th5 th5Var3 = this.n;
                float f = th5Var3.P;
                float f2 = th5Var3.Q;
                float f3 = -nm.M(36.0f);
                th5Var2.s.x = (int) sh4.z(point.x - (2.0f * f3), nm.M(105.0f), f, f3);
                th5Var2.s.y = (int) ((point.y - nm.M(105.0f)) * f2);
                th5Var2.i();
                rh5 rh5Var = th5Var2.a;
                if (rh5Var.getParent() != null) {
                    th5Var2.n.updateViewLayout(rh5Var, th5Var2.s);
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rh5.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
