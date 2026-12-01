package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class kv9 extends ViewOutlineProvider {
    public final uv9 a;

    public kv9(uv9 uv9Var) {
        this.a = uv9Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), (1.0f - this.a.U) * gl.M(12.0f));
    }
}
