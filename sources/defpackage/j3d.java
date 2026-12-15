package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class j3d extends View {
    public final p3d a;

    public j3d(p3d p3dVar, Context context) {
        super(context);
        this.a = p3dVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
