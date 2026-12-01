package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.widget.FrameLayout;
import org.telegram.messenger.a;
public final class pd5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final od5 e;
    public final on3 f;
    public final float h;
    public final rd5 n;

    public pd5(rd5 rd5Var, Context context, float f) {
        super(context);
        this.n = rd5Var;
        this.h = f;
        this.e = new od5(this);
        this.f = new on3((byte) 15);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = gl.q;
        int i3 = point.x;
        rd5 rd5Var = this.n;
        if (i3 != rd5Var.K || rd5Var.L != point.y) {
            rd5Var.K = i3;
            rd5Var.L = point.y;
            if (rd5Var.M < 0.0f) {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
                this.n.M = sharedPreferences.getFloat("relativeX", 1.0f);
                this.n.N = sharedPreferences.getFloat("relativeY", 0.4f);
            }
            rd5 rd5Var2 = rd5.f0;
            if (rd5Var2 != null) {
                rd5 rd5Var3 = this.n;
                float f = rd5Var3.M;
                float f2 = rd5Var3.N;
                float f3 = -gl.M(36.0f);
                rd5Var2.s.x = (int) nf4.A(point.x - (2.0f * f3), gl.M(105.0f), f, f3);
                rd5Var2.s.y = (int) ((point.y - gl.M(105.0f)) * f2);
                rd5Var2.i();
                pd5 pd5Var = rd5Var2.a;
                if (pd5Var.getParent() != null) {
                    rd5Var2.n.updateViewLayout(pd5Var, rd5Var2.s);
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd5.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
