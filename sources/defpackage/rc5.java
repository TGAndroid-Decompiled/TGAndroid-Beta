package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.widget.FrameLayout;
import org.telegram.messenger.a;
public final class rc5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final qc5 e;
    public final wm3 f;
    public final float h;
    public final tc5 n;

    public rc5(tc5 tc5Var, Context context, float f) {
        super(context);
        this.n = tc5Var;
        this.h = f;
        this.e = new qc5(this);
        this.f = new wm3((byte) 15);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = hl.q;
        int i3 = point.x;
        tc5 tc5Var = this.n;
        if (i3 != tc5Var.K || tc5Var.L != point.y) {
            tc5Var.K = i3;
            tc5Var.L = point.y;
            if (tc5Var.M < 0.0f) {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
                this.n.M = sharedPreferences.getFloat("relativeX", 1.0f);
                this.n.N = sharedPreferences.getFloat("relativeY", 0.4f);
            }
            tc5 tc5Var2 = tc5.f0;
            if (tc5Var2 != null) {
                tc5 tc5Var3 = this.n;
                float f = tc5Var3.M;
                float f2 = tc5Var3.N;
                float f3 = -hl.M(36.0f);
                tc5Var2.s.x = (int) se4.A(point.x - (2.0f * f3), hl.M(105.0f), f, f3);
                tc5Var2.s.y = (int) ((point.y - hl.M(105.0f)) * f2);
                tc5Var2.i();
                rc5 rc5Var = tc5Var2.a;
                if (rc5Var.getParent() != null) {
                    tc5Var2.n.updateViewLayout(rc5Var, tc5Var2.s);
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rc5.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
