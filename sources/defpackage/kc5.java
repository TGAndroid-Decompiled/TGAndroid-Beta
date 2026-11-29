package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.widget.FrameLayout;
import org.telegram.messenger.a;
public final class kc5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final jc5 e;
    public final qn3 f;
    public final float h;
    public final mc5 n;

    public kc5(mc5 mc5Var, Context context, float f) {
        super(context);
        this.n = mc5Var;
        this.h = f;
        this.e = new jc5(this);
        this.f = new qn3((byte) 15);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = hm.q;
        int i3 = point.x;
        mc5 mc5Var = this.n;
        if (i3 != mc5Var.K || mc5Var.L != point.y) {
            mc5Var.K = i3;
            mc5Var.L = point.y;
            if (mc5Var.M < 0.0f) {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
                this.n.M = sharedPreferences.getFloat("relativeX", 1.0f);
                this.n.N = sharedPreferences.getFloat("relativeY", 0.4f);
            }
            mc5 mc5Var2 = mc5.f0;
            if (mc5Var2 != null) {
                mc5 mc5Var3 = this.n;
                float f = mc5Var3.M;
                float f2 = mc5Var3.N;
                float f3 = -hm.L(36.0f);
                mc5Var2.s.x = (int) te4.A(point.x - (2.0f * f3), hm.L(105.0f), f, f3);
                mc5Var2.s.y = (int) ((point.y - hm.L(105.0f)) * f2);
                mc5Var2.i();
                kc5 kc5Var = mc5Var2.a;
                if (kc5Var.getParent() != null) {
                    mc5Var2.n.updateViewLayout(kc5Var, mc5Var2.s);
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kc5.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
