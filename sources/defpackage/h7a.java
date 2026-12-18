package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class h7a extends ViewOutlineProvider {
    public final r7a a;

    public h7a(r7a r7aVar) {
        this.a = r7aVar;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), (1.0f - this.a.X) * cm.M(12.0f));
    }
}
