package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.widget.FrameLayout;
import org.telegram.messenger.a;
public final class se5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final re5 e;
    public final ho3 f;
    public final float h;
    public final ue5 n;

    public se5(ue5 ue5Var, Context context, float f) {
        super(context);
        this.n = ue5Var;
        this.h = f;
        this.e = new re5(this);
        this.f = new ho3((byte) 15);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = pl.q;
        int i3 = point.x;
        ue5 ue5Var = this.n;
        if (i3 != ue5Var.K || ue5Var.L != point.y) {
            ue5Var.K = i3;
            ue5Var.L = point.y;
            if (ue5Var.M < 0.0f) {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
                this.n.M = sharedPreferences.getFloat("relativeX", 1.0f);
                this.n.N = sharedPreferences.getFloat("relativeY", 0.4f);
            }
            ue5 ue5Var2 = ue5.f0;
            if (ue5Var2 != null) {
                ue5 ue5Var3 = this.n;
                float f = ue5Var3.M;
                float f2 = ue5Var3.N;
                float f3 = -pl.M(36.0f);
                ue5Var2.s.x = (int) tg4.A(point.x - (2.0f * f3), pl.M(105.0f), f, f3);
                ue5Var2.s.y = (int) ((point.y - pl.M(105.0f)) * f2);
                ue5Var2.i();
                se5 se5Var = ue5Var2.a;
                if (se5Var.getParent() != null) {
                    ue5Var2.n.updateViewLayout(se5Var, ue5Var2.s);
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.se5.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
