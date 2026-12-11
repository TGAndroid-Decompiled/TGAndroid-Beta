package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class sc5 extends jf9 {
    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, wf9 wf9Var) {
        RecyclerView.S(view);
        if (!xe5.q5) {
            rect.set(am.M(4.0f), 0, am.M(4.0f), 0);
        } else {
            rect.set(0, am.M(4.0f), 0, am.M(4.0f));
        }
    }
}
