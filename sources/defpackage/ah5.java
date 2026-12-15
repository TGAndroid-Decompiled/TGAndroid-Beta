package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.widget.FrameLayout;
import org.telegram.messenger.a;
public final class ah5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final zg5 e;
    public final fp3 f;
    public final float h;
    public final ch5 n;

    public ah5(ch5 ch5Var, Context context, float f) {
        super(context);
        this.n = ch5Var;
        this.h = f;
        this.e = new zg5(this);
        this.f = new fp3((byte) 14);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = bm.q;
        int i3 = point.x;
        ch5 ch5Var = this.n;
        if (i3 != ch5Var.K || ch5Var.L != point.y) {
            ch5Var.K = i3;
            ch5Var.L = point.y;
            if (ch5Var.M < 0.0f) {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
                this.n.M = sharedPreferences.getFloat("relativeX", 1.0f);
                this.n.N = sharedPreferences.getFloat("relativeY", 0.4f);
            }
            ch5 ch5Var2 = ch5.f0;
            if (ch5Var2 != null) {
                ch5 ch5Var3 = this.n;
                float f = ch5Var3.M;
                float f2 = ch5Var3.N;
                float f3 = -bm.M(36.0f);
                ch5Var2.s.x = (int) io4.z(point.x - (2.0f * f3), bm.M(105.0f), f, f3);
                ch5Var2.s.y = (int) ((point.y - bm.M(105.0f)) * f2);
                ch5Var2.i();
                ah5 ah5Var = ch5Var2.a;
                if (ah5Var.getParent() != null) {
                    ch5Var2.n.updateViewLayout(ah5Var, ch5Var2.s);
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ah5.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
