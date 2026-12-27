package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.widget.FrameLayout;
import org.telegram.messenger.a;
public final class um5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final tm5 e;
    public final xt3 f;
    public final float h;
    public final wm5 n;

    public um5(wm5 wm5Var, Context context, float f) {
        super(context);
        this.n = wm5Var;
        this.h = f;
        this.e = new tm5(this);
        this.f = new xt3((byte) 13);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = an.q;
        int i3 = point.x;
        wm5 wm5Var = this.n;
        if (i3 != wm5Var.N || wm5Var.O != point.y) {
            wm5Var.N = i3;
            wm5Var.O = point.y;
            if (wm5Var.P < 0.0f) {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
                this.n.P = sharedPreferences.getFloat("relativeX", 1.0f);
                this.n.Q = sharedPreferences.getFloat("relativeY", 0.4f);
            }
            wm5 wm5Var2 = wm5.i0;
            if (wm5Var2 != null) {
                wm5 wm5Var3 = this.n;
                float f = wm5Var3.P;
                float f2 = wm5Var3.Q;
                float f3 = -an.M(36.0f);
                wm5Var2.s.x = (int) kl4.z(point.x - (2.0f * f3), an.M(105.0f), f, f3);
                wm5Var2.s.y = (int) ((point.y - an.M(105.0f)) * f2);
                wm5Var2.i();
                um5 um5Var = wm5Var2.a;
                if (um5Var.getParent() != null) {
                    wm5Var2.n.updateViewLayout(um5Var, wm5Var2.s);
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.um5.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
