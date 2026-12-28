package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.widget.FrameLayout;
import org.telegram.messenger.a;
public final class ph5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final qu3 e;
    public final wq3 f;
    public final float h;
    public final rh5 n;

    public ph5(rh5 rh5Var, Context context, float f) {
        super(context);
        this.n = rh5Var;
        this.h = f;
        this.e = new qu3(this, (byte) 16);
        this.f = new wq3((byte) 13);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = nm.q;
        int i3 = point.x;
        rh5 rh5Var = this.n;
        if (i3 != rh5Var.N || rh5Var.O != point.y) {
            rh5Var.N = i3;
            rh5Var.O = point.y;
            if (rh5Var.P < 0.0f) {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
                this.n.P = sharedPreferences.getFloat("relativeX", 1.0f);
                this.n.Q = sharedPreferences.getFloat("relativeY", 0.4f);
            }
            rh5 rh5Var2 = rh5.i0;
            if (rh5Var2 != null) {
                rh5 rh5Var3 = this.n;
                float f = rh5Var3.P;
                float f2 = rh5Var3.Q;
                float f3 = -nm.M(36.0f);
                rh5Var2.s.x = (int) rh4.z(point.x - (2.0f * f3), nm.M(105.0f), f, f3);
                rh5Var2.s.y = (int) ((point.y - nm.M(105.0f)) * f2);
                rh5Var2.i();
                ph5 ph5Var = rh5Var2.a;
                if (ph5Var.getParent() != null) {
                    rh5Var2.n.updateViewLayout(ph5Var, rh5Var2.s);
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ph5.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
