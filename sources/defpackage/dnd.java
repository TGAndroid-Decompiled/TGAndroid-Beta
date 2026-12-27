package defpackage;

import android.graphics.Canvas;
public final class dnd extends wf2 {
    @Override
    public final void M3(vh7 vh7Var, qh7 qh7Var, boolean z, boolean z2, boolean z3) {
        pxa.y();
        try {
            super.M3(vh7Var, qh7Var, z, z2, z3);
        } finally {
            pxa.x();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        pxa.y();
        try {
            super.draw(canvas);
        } finally {
            pxa.x();
        }
    }

    @Override
    public final int getParentWidth() {
        return g19.E(128.0f, an.q.x, 2);
    }

    @Override
    public final boolean isPressed() {
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        pxa.y();
        try {
            super.onLayout(z, i, i2, i3, i4);
        } finally {
            pxa.x();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        pxa.y();
        try {
            super.onMeasure(i, i2);
        } finally {
            pxa.x();
        }
    }

    @Override
    public final void w4() {
    }
}
