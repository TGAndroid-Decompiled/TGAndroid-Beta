package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.widget.FrameLayout;
import org.telegram.messenger.a;
public final class dn5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final cn5 e;
    public final xs3 f;
    public final float h;
    public final fn5 n;

    public dn5(fn5 fn5Var, Context context, float f) {
        super(context);
        this.n = fn5Var;
        this.h = f;
        this.e = new cn5(this);
        this.f = new xs3((byte) 14);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = cn.q;
        int i3 = point.x;
        fn5 fn5Var = this.n;
        if (i3 != fn5Var.N || fn5Var.O != point.y) {
            fn5Var.N = i3;
            fn5Var.O = point.y;
            if (fn5Var.P < 0.0f) {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
                this.n.P = sharedPreferences.getFloat("relativeX", 1.0f);
                this.n.Q = sharedPreferences.getFloat("relativeY", 0.4f);
            }
            fn5 fn5Var2 = fn5.i0;
            if (fn5Var2 != null) {
                fn5 fn5Var3 = this.n;
                float f = fn5Var3.P;
                float f2 = fn5Var3.Q;
                float f3 = -cn.M(36.0f);
                fn5Var2.s.x = (int) rl4.z(point.x - (2.0f * f3), cn.M(105.0f), f, f3);
                fn5Var2.s.y = (int) ((point.y - cn.M(105.0f)) * f2);
                fn5Var2.i();
                dn5 dn5Var = fn5Var2.a;
                if (dn5Var.getParent() != null) {
                    fn5Var2.n.updateViewLayout(dn5Var, fn5Var2.s);
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dn5.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
