package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.widget.FrameLayout;
import org.telegram.messenger.a;
public final class je5 extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public AnimatorSet d;
    public final ie5 e;
    public final go3 f;
    public final float h;
    public final le5 n;

    public je5(le5 le5Var, Context context, float f) {
        super(context);
        this.n = le5Var;
        this.h = f;
        this.e = new ie5(this);
        this.f = new go3((byte) 15);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Point point = ol.q;
        int i3 = point.x;
        le5 le5Var = this.n;
        if (i3 != le5Var.K || le5Var.L != point.y) {
            le5Var.K = i3;
            le5Var.L = point.y;
            if (le5Var.M < 0.0f) {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("groupcallpipconfig", 0);
                this.n.M = sharedPreferences.getFloat("relativeX", 1.0f);
                this.n.N = sharedPreferences.getFloat("relativeY", 0.4f);
            }
            le5 le5Var2 = le5.f0;
            if (le5Var2 != null) {
                le5 le5Var3 = this.n;
                float f = le5Var3.M;
                float f2 = le5Var3.N;
                float f3 = -ol.M(36.0f);
                le5Var2.s.x = (int) ig4.A(point.x - (2.0f * f3), ol.M(105.0f), f, f3);
                le5Var2.s.y = (int) ((point.y - ol.M(105.0f)) * f2);
                le5Var2.i();
                je5 je5Var = le5Var2.a;
                if (je5Var.getParent() != null) {
                    le5Var2.n.updateViewLayout(je5Var, le5Var2.s);
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.je5.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
