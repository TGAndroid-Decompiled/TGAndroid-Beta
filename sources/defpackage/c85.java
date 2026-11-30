package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class c85 extends x99 {
    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ka9 ka9Var) {
        RecyclerView.S(view);
        if (!ha5.u5) {
            rect.set(gl.M(4.0f), 0, gl.M(4.0f), 0);
        } else {
            rect.set(0, gl.M(4.0f), 0, gl.M(4.0f));
        }
    }
}
