package defpackage;

import android.graphics.Canvas;
import android.os.Build;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;
public final class pu3 extends EdgeEffect {
    public final byte a;
    public final ou3 b;
    public final RecyclerView c;
    public final ie3 d;
    public boolean e;
    public boolean f;

    public pu3(RecyclerView recyclerView, int i, ou3 ou3Var) {
        super(recyclerView.getContext());
        this.d = new ie3(this, (byte) 20);
        this.c = recyclerView;
        this.a = i;
        this.b = ou3Var;
    }

    public final void a() {
        boolean b;
        if (!this.f && this.e != (b = b())) {
            this.e = b;
            ou3 ou3Var = this.b;
            if (ou3Var != null) {
                ou3Var.a(this.a, b);
            }
        }
    }

    public final boolean b() {
        if (!isFinished()) {
            if (Build.VERSION.SDK_INT < 31 || getDistance() != 0.0f) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean draw(Canvas canvas) {
        boolean draw = super.draw(canvas);
        this.c.postOnAnimation(this.d);
        return draw;
    }

    @Override
    public final void finish() {
        super.finish();
        a();
    }

    @Override
    public final void onAbsorb(int i) {
        super.onAbsorb(i);
        a();
    }

    @Override
    public final void onPull(float f) {
        super.onPull(f);
        a();
    }

    @Override
    public final float onPullDistance(float f, float f2) {
        float onPullDistance = super.onPullDistance(f, f2);
        a();
        return onPullDistance;
    }

    @Override
    public final void onRelease() {
        super.onRelease();
        a();
    }

    @Override
    public final void setSize(int i, int i2) {
        super.setSize(i, i2);
        a();
    }

    @Override
    public final void onPull(float f, float f2) {
        super.onPull(f, f2);
        a();
    }
}
