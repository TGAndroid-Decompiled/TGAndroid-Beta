package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class sta extends yd2 {
    public final byte ze = 1;

    public sta(Context context, int i) {
        super(context, i);
    }

    @Override
    public final void K3(fc7 fc7Var, ac7 ac7Var, boolean z, boolean z2, boolean z3) {
        switch (this.ze) {
            case 1:
                hqa.y();
                try {
                    super.K3(fc7Var, ac7Var, z, z2, z3);
                    return;
                } finally {
                    hqa.x();
                }
            default:
                super.K3(fc7Var, ac7Var, z, z2, z3);
                return;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.ze) {
            case 1:
                hqa.y();
                try {
                    super.draw(canvas);
                    return;
                } finally {
                    hqa.x();
                }
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override
    public final int getParentWidth() {
        int i;
        int M;
        switch (this.ze) {
            case 1:
                if (getMeasuredWidth() != 0) {
                    i = getMeasuredWidth();
                    M = bm.M(24.0f);
                } else {
                    i = bm.q.x;
                    M = bm.M(24.0f);
                }
                return i - M;
            default:
                return super.getParentWidth();
        }
    }

    @Override
    public final boolean isPressed() {
        byte b = this.ze;
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.ze) {
            case 1:
                hqa.y();
                try {
                    super.onLayout(z, i, i2, i3, i4);
                    return;
                } finally {
                    hqa.x();
                }
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.ze) {
            case 1:
                hqa.y();
                try {
                    super.onMeasure(i, i2);
                    return;
                } finally {
                    hqa.x();
                }
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public sta(Context context, int i, boolean z, b57 b57Var, k0c k0cVar) {
        super(context, i, z, b57Var, k0cVar);
    }
}
