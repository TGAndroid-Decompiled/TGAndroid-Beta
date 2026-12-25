package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class v7a extends ViewOutlineProvider {
    public final f8a a;

    public v7a(f8a f8aVar) {
        this.a = f8aVar;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), (1.0f - this.a.X) * cn.M(12.0f));
    }
}
