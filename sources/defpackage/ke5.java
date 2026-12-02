package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.widget.FrameLayout;
import org.telegram.messenger.a;
public final class ke5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final je5 e;
    public final go3 f;
    public final float h;
    public final me5 n;

    public ke5(me5 me5Var, Context context, float f) {
        super(context);
        this.n = me5Var;
        this.h = f;
        this.e = new je5(this);
        this.f = new go3((byte) 15);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = ol.q;
        int i3 = point.x;
        me5 me5Var = this.n;
        if (i3 != me5Var.K || me5Var.L != point.y) {
            me5Var.K = i3;
            me5Var.L = point.y;
            if (me5Var.M < 0.0f) {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
                this.n.M = sharedPreferences.getFloat("relativeX", 1.0f);
                this.n.N = sharedPreferences.getFloat("relativeY", 0.4f);
            }
            me5 me5Var2 = me5.f0;
            if (me5Var2 != null) {
                me5 me5Var3 = this.n;
                float f = me5Var3.M;
                float f2 = me5Var3.N;
                float f3 = -ol.M(36.0f);
                me5Var2.s.x = (int) jg4.A(point.x - (2.0f * f3), ol.M(105.0f), f, f3);
                me5Var2.s.y = (int) ((point.y - ol.M(105.0f)) * f2);
                me5Var2.i();
                ke5 ke5Var = me5Var2.a;
                if (ke5Var.getParent() != null) {
                    me5Var2.n.updateViewLayout(ke5Var, me5Var2.s);
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ke5.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
