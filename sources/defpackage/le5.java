package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.widget.FrameLayout;
import org.telegram.messenger.a;
public final class le5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final ke5 e;
    public final ho3 f;
    public final float h;
    public final ne5 n;

    public le5(ne5 ne5Var, Context context, float f) {
        super(context);
        this.n = ne5Var;
        this.h = f;
        this.e = new ke5(this);
        this.f = new ho3((byte) 15);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = pl.q;
        int i3 = point.x;
        ne5 ne5Var = this.n;
        if (i3 != ne5Var.K || ne5Var.L != point.y) {
            ne5Var.K = i3;
            ne5Var.L = point.y;
            if (ne5Var.M < 0.0f) {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
                this.n.M = sharedPreferences.getFloat("relativeX", 1.0f);
                this.n.N = sharedPreferences.getFloat("relativeY", 0.4f);
            }
            ne5 ne5Var2 = ne5.f0;
            if (ne5Var2 != null) {
                ne5 ne5Var3 = this.n;
                float f = ne5Var3.M;
                float f2 = ne5Var3.N;
                float f3 = -pl.M(36.0f);
                ne5Var2.s.x = (int) en4.z(point.x - (2.0f * f3), pl.M(105.0f), f, f3);
                ne5Var2.s.y = (int) ((point.y - pl.M(105.0f)) * f2);
                ne5Var2.i();
                le5 le5Var = ne5Var2.a;
                if (le5Var.getParent() != null) {
                    ne5Var2.n.updateViewLayout(le5Var, ne5Var2.s);
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.le5.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
