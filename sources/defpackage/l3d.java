package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class l3d extends View {
    public final r3d a;

    public l3d(r3d r3dVar, Context context) {
        super(context);
        this.a = r3dVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
