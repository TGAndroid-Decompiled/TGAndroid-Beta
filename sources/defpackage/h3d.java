package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class h3d extends View {
    public final n3d a;

    public h3d(n3d n3dVar, Context context) {
        super(context);
        this.a = n3dVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
