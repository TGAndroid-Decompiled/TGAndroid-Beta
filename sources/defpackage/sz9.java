package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class sz9 extends ViewOutlineProvider {
    public final c0a a;

    public sz9(c0a c0aVar) {
        this.a = c0aVar;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), (1.0f - this.a.U) * bm.M(12.0f));
    }
}
