package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class tj extends LinearLayout {
    public final byte a;
    public boolean b;
    public final c08 c;
    public final c08 d;
    public final c08 e;

    public tj(Context context, c08 c08Var, c08 c08Var2, c08 c08Var3, byte b) {
        super(context);
        this.a = b;
        this.c = c08Var;
        this.d = c08Var2;
        this.e = c08Var3;
        this.b = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        int i3 = 5;
        c08 c08Var = this.c;
        c08 c08Var2 = this.d;
        c08 c08Var3 = this.e;
        switch (b) {
            case 0:
                this.b = true;
                Point point = nm.q;
                if (point.x > point.y) {
                    i3 = 3;
                }
                c08Var.setItemCount(i3);
                c08Var2.setItemCount(i3);
                c08Var3.setItemCount(i3);
                c08Var.getLayoutParams().height = nm.M(42.0f) * i3;
                c08Var2.getLayoutParams().height = nm.M(42.0f) * i3;
                c08Var3.getLayoutParams().height = nm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            default:
                this.b = true;
                Point point2 = nm.q;
                if (point2.x > point2.y) {
                    i3 = 3;
                }
                c08Var.setItemCount(i3);
                c08Var2.setItemCount(i3);
                c08Var3.setItemCount(i3);
                c08Var.getLayoutParams().height = nm.M(42.0f) * i3;
                c08Var2.getLayoutParams().height = nm.M(42.0f) * i3;
                c08Var3.getLayoutParams().height = nm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void requestLayout() {
        switch (this.a) {
            case 0:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
            default:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
        }
    }
}
