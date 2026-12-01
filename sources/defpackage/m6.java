package defpackage;

import android.graphics.Outline;
import android.graphics.Path;
import android.os.Build;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class m6 extends ViewOutlineProvider {
    private final Path a = new Path();

    @Override
    public final void getOutline(View view, Outline outline) {
        float M = gl.M(29.0f);
        float M2 = gl.M(12.0f);
        this.a.rewind();
        this.a.addRoundRect(0.0f, 0.0f, view.getWidth(), view.getHeight(), new float[]{M, M, M, M, M2, M2, M2, M2}, Path.Direction.CW);
        int i = Build.VERSION.SDK_INT;
        Path path = this.a;
        if (i >= 30) {
            outline.setPath(path);
        } else {
            outline.setConvexPath(path);
        }
    }
}
