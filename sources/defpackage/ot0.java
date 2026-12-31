package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class ot0 extends hc2 {
    public final byte Ye;

    public ot0(Context context, int i, boolean z, f17 f17Var, wue wueVar) {
        super(context, i, z, f17Var, wueVar);
        this.Ye = (byte) 1;
    }

    @Override
    public final void A4() {
        switch (this.Ye) {
            case 3:
                return;
            default:
                super.A4();
                return;
        }
    }

    @Override
    public final boolean M2() {
        switch (this.Ye) {
            case 0:
                return false;
            default:
                return super.M2();
        }
    }

    @Override
    public final void O3(z77 z77Var, u77 u77Var, boolean z, boolean z2, boolean z3) {
        switch (this.Ye) {
            case 2:
                oia.y();
                try {
                    super.O3(z77Var, u77Var, z, z2, z3);
                    return;
                } finally {
                }
            case 3:
                oia.y();
                try {
                    super.O3(z77Var, u77Var, z, z2, z3);
                    return;
                } finally {
                }
            default:
                super.O3(z77Var, u77Var, z, z2, z3);
                return;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.Ye) {
            case 2:
                oia.y();
                try {
                    super.draw(canvas);
                    return;
                } finally {
                }
            case 3:
                oia.y();
                try {
                    super.draw(canvas);
                    return;
                } finally {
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
        switch (this.Ye) {
            case 2:
                if (getMeasuredWidth() != 0) {
                    i = getMeasuredWidth();
                    M = pm.M(24.0f);
                } else {
                    i = pm.q.x;
                    M = pm.M(24.0f);
                }
                return i - M;
            case 3:
                return qp8.E(128.0f, pm.q.x, 2);
            default:
                return super.getParentWidth();
        }
    }

    @Override
    public final boolean isPressed() {
        switch (this.Ye) {
            case 1:
            case 2:
            case 3:
                return false;
            default:
                return super.isPressed();
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.Ye) {
            case 2:
                oia.y();
                try {
                    super.onLayout(z, i, i2, i3, i4);
                    return;
                } finally {
                }
            case 3:
                oia.y();
                try {
                    super.onLayout(z, i, i2, i3, i4);
                    return;
                } finally {
                }
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.Ye) {
            case 2:
                oia.y();
                try {
                    super.onMeasure(i, i2);
                    return;
                } finally {
                }
            case 3:
                oia.y();
                try {
                    super.onMeasure(i, i2);
                    return;
                } finally {
                }
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public ot0(Context context, int i, byte b) {
        super(context, i);
        this.Ye = b;
    }

    private final void E4() {
    }
}
