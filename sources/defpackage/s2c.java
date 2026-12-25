package defpackage;

import android.graphics.Canvas;
public final class s2c extends dg2 {
    @Override
    public final void L3(qh7 qh7Var, lh7 lh7Var, boolean z, boolean z2, boolean z3) {
        xwa.y();
        try {
            M3(qh7Var, lh7Var, z, z2, z3, false);
        } finally {
            xwa.x();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        xwa.y();
        try {
            super.draw(canvas);
        } finally {
            xwa.x();
        }
    }

    @Override
    public final int getParentWidth() {
        return k09.E(128.0f, cn.q.x, 2);
    }

    @Override
    public final boolean isPressed() {
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        xwa.y();
        try {
            super.onLayout(z, i, i2, i3, i4);
        } finally {
            xwa.x();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        xwa.y();
        try {
            super.onMeasure(i, i2);
        } finally {
            xwa.x();
        }
    }

    @Override
    public final void v4() {
    }
}
