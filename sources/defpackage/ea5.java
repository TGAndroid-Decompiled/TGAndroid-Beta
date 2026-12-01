package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class ea5 extends hc9 {
    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, vc9 vc9Var) {
        RecyclerView.S(view);
        if (!jc5.q5) {
            rect.set(gl.M(4.0f), 0, gl.M(4.0f), 0);
        } else {
            rect.set(0, gl.M(4.0f), 0, gl.M(4.0f));
        }
    }
}
