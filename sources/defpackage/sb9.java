package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class sb9 extends jf9 {
    public final byte a;
    public final ec9 b;

    public sb9(ec9 ec9Var, byte b) {
        this.a = b;
        this.b = ec9Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, wf9 wf9Var) {
        byte b = this.a;
        ec9 ec9Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, wf9Var);
                if (!ec9Var.n()) {
                    int S = RecyclerView.S(view);
                    if (S == 0) {
                        rect.left = am.M(6.0f);
                    }
                    rect.right = am.M(4.0f);
                    if (S == ec9Var.b0.b() - 1) {
                        if ((!ec9Var.V.isEmpty() && !li7.s1(ec9Var.K).N3()) || ec9Var.n()) {
                            rect.right = am.M(2.0f);
                            return;
                        } else {
                            rect.right = am.M(6.0f);
                            return;
                        }
                    }
                    return;
                }
                rect.left = 0;
                rect.right = 0;
                return;
            default:
                int S2 = RecyclerView.S(view);
                if (S2 == 0) {
                    rect.left = am.M(8.0f);
                }
                if (S2 == ec9Var.b0.b() - 1) {
                    rect.right = am.M(8.0f);
                    return;
                }
                return;
        }
    }
}
