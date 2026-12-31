package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.widget.FrameLayout;
import org.telegram.messenger.a;
public final class ue5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final bt3 e;
    public final hp3 f;
    public final float h;
    public final we5 n;

    public ue5(we5 we5Var, Context context, float f) {
        super(context);
        this.n = we5Var;
        this.h = f;
        this.e = new bt3(this, (byte) 16);
        this.f = new hp3((byte) 13);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = pm.q;
        int i3 = point.x;
        we5 we5Var = this.n;
        if (i3 != we5Var.N || we5Var.O != point.y) {
            we5Var.N = i3;
            we5Var.O = point.y;
            if (we5Var.P < 0.0f) {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
                this.n.P = sharedPreferences.getFloat("relativeX", 1.0f);
                this.n.Q = sharedPreferences.getFloat("relativeY", 0.4f);
            }
            we5 we5Var2 = we5.i0;
            if (we5Var2 != null) {
                we5 we5Var3 = this.n;
                float f = we5Var3.P;
                float f2 = we5Var3.Q;
                float f3 = -pm.M(36.0f);
                we5Var2.s.x = (int) of4.A(point.x - (2.0f * f3), pm.M(105.0f), f, f3);
                we5Var2.s.y = (int) ((point.y - pm.M(105.0f)) * f2);
                we5Var2.i();
                ue5 ue5Var = we5Var2.a;
                if (ue5Var.getParent() != null) {
                    we5Var2.n.updateViewLayout(ue5Var, we5Var2.s);
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ue5.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
