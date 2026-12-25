package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class dk extends LinearLayout {
    public boolean a;
    public final t58 b;
    public final t58 c;
    public final t58 d;

    public dk(Context context, t58 t58Var, t58 t58Var2, t58 t58Var3) {
        super(context);
        this.b = t58Var;
        this.c = t58Var2;
        this.d = t58Var3;
        this.a = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        this.a = true;
        Point point = cn.q;
        if (point.x > point.y) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        t58 t58Var = this.b;
        t58Var.setItemCount(i3);
        t58 t58Var2 = this.c;
        t58Var2.setItemCount(i3);
        t58 t58Var3 = this.d;
        t58Var3.setItemCount(i3);
        t58Var.getLayoutParams().height = cn.M(42.0f) * i3;
        t58Var2.getLayoutParams().height = cn.M(42.0f) * i3;
        t58Var3.getLayoutParams().height = cn.M(42.0f) * i3;
        this.a = false;
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.a) {
            return;
        }
        super.requestLayout();
    }
}
