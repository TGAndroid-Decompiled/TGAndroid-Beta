package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class v8a extends ViewOutlineProvider {
    public final f9a a;

    public v8a(f9a f9aVar) {
        this.a = f9aVar;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), (1.0f - this.a.X) * cn.M(12.0f));
    }
}
