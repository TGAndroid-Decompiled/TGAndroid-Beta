package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class dj5 extends ViewOutlineProvider {
    @Override
    public final void getOutline(View view, Outline outline) {
        float M = ol.M(12.0f);
        outline.setRoundRect(0, 0, view.getWidth(), (int) (view.getHeight() + M), M);
    }
}
