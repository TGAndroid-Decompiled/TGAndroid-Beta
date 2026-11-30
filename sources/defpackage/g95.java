package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class g95 extends db9 {
    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, rb9 rb9Var) {
        RecyclerView.S(view);
        if (!lb5.u5) {
            rect.set(hl.M(4.0f), 0, hl.M(4.0f), 0);
        } else {
            rect.set(0, hl.M(4.0f), 0, hl.M(4.0f));
        }
    }
}
