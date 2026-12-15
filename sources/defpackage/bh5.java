package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.widget.FrameLayout;
import org.telegram.messenger.a;
public final class bh5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final ah5 e;
    public final fp3 f;
    public final float h;
    public final dh5 n;

    public bh5(dh5 dh5Var, Context context, float f) {
        super(context);
        this.n = dh5Var;
        this.h = f;
        this.e = new ah5(this);
        this.f = new fp3((byte) 14);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = bm.q;
        int i3 = point.x;
        dh5 dh5Var = this.n;
        if (i3 != dh5Var.K || dh5Var.L != point.y) {
            dh5Var.K = i3;
            dh5Var.L = point.y;
            if (dh5Var.M < 0.0f) {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
                this.n.M = sharedPreferences.getFloat("relativeX", 1.0f);
                this.n.N = sharedPreferences.getFloat("relativeY", 0.4f);
            }
            dh5 dh5Var2 = dh5.f0;
            if (dh5Var2 != null) {
                dh5 dh5Var3 = this.n;
                float f = dh5Var3.M;
                float f2 = dh5Var3.N;
                float f3 = -bm.M(36.0f);
                dh5Var2.s.x = (int) jo4.z(point.x - (2.0f * f3), bm.M(105.0f), f, f3);
                dh5Var2.s.y = (int) ((point.y - bm.M(105.0f)) * f2);
                dh5Var2.i();
                bh5 bh5Var = dh5Var2.a;
                if (bh5Var.getParent() != null) {
                    dh5Var2.n.updateViewLayout(bh5Var, dh5Var2.s);
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh5.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
