package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.widget.FrameLayout;
import org.telegram.messenger.a;
public final class oh5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final nh5 e;
    public final fp3 f;
    public final float h;
    public final qh5 n;

    public oh5(qh5 qh5Var, Context context, float f) {
        super(context);
        this.n = qh5Var;
        this.h = f;
        this.e = new nh5(this);
        this.f = new fp3((byte) 14);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = bm.q;
        int i3 = point.x;
        qh5 qh5Var = this.n;
        if (i3 != qh5Var.K || qh5Var.L != point.y) {
            qh5Var.K = i3;
            qh5Var.L = point.y;
            if (qh5Var.M < 0.0f) {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
                this.n.M = sharedPreferences.getFloat("relativeX", 1.0f);
                this.n.N = sharedPreferences.getFloat("relativeY", 0.4f);
            }
            qh5 qh5Var2 = qh5.f0;
            if (qh5Var2 != null) {
                qh5 qh5Var3 = this.n;
                float f = qh5Var3.M;
                float f2 = qh5Var3.N;
                float f3 = -bm.M(36.0f);
                qh5Var2.s.x = (int) ho4.z(point.x - (2.0f * f3), bm.M(105.0f), f, f3);
                qh5Var2.s.y = (int) ((point.y - bm.M(105.0f)) * f2);
                qh5Var2.i();
                oh5 oh5Var = qh5Var2.a;
                if (oh5Var.getParent() != null) {
                    qh5Var2.n.updateViewLayout(oh5Var, qh5Var2.s);
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oh5.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
