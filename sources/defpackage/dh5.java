package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.widget.FrameLayout;
import org.telegram.messenger.a;
public final class dh5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final ch5 e;
    public final fp3 f;
    public final float h;
    public final fh5 n;

    public dh5(fh5 fh5Var, Context context, float f) {
        super(context);
        this.n = fh5Var;
        this.h = f;
        this.e = new ch5(this);
        this.f = new fp3((byte) 14);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = bm.q;
        int i3 = point.x;
        fh5 fh5Var = this.n;
        if (i3 != fh5Var.K || fh5Var.L != point.y) {
            fh5Var.K = i3;
            fh5Var.L = point.y;
            if (fh5Var.M < 0.0f) {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
                this.n.M = sharedPreferences.getFloat("relativeX", 1.0f);
                this.n.N = sharedPreferences.getFloat("relativeY", 0.4f);
            }
            fh5 fh5Var2 = fh5.f0;
            if (fh5Var2 != null) {
                fh5 fh5Var3 = this.n;
                float f = fh5Var3.M;
                float f2 = fh5Var3.N;
                float f3 = -bm.M(36.0f);
                fh5Var2.s.x = (int) jo4.z(point.x - (2.0f * f3), bm.M(105.0f), f, f3);
                fh5Var2.s.y = (int) ((point.y - bm.M(105.0f)) * f2);
                fh5Var2.i();
                dh5 dh5Var = fh5Var2.a;
                if (dh5Var.getParent() != null) {
                    fh5Var2.n.updateViewLayout(dh5Var, fh5Var2.s);
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dh5.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
