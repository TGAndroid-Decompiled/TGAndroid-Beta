package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class o8a extends ViewOutlineProvider {
    public final y8a a;

    public o8a(y8a y8aVar) {
        this.a = y8aVar;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), (1.0f - this.a.X) * an.M(12.0f));
    }
}
