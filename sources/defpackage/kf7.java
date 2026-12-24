package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class kf7 extends fp9 {
    public final lf7 a;

    public kf7(lf7 lf7Var) {
        this.a = lf7Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, sp9 sp9Var) {
        int U;
        int i = 0;
        rect.left = 0;
        rect.right = 0;
        rect.top = 0;
        rect.bottom = 0;
        gp9 layoutManager = recyclerView.getLayoutManager();
        mf7 mf7Var = this.a.m3;
        if (layoutManager == mf7Var.d && (U = RecyclerView.U(view)) != 0 && !mf7Var.f.N()) {
            if (mf7Var.f.I() == null && mf7Var.f.Y == null) {
                rect.top = cn.M(2.0f);
            } else {
                U--;
                ff7 ff7Var = mf7Var.d;
                ff7Var.z1();
                if (U > ff7Var.U) {
                    rect.top = cn.M(2.0f);
                }
            }
            if (!mf7Var.d.C1(U)) {
                i = cn.M(2.0f);
            }
            rect.right = i;
        }
    }
}
