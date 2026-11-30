package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class nvc extends View {
    public final tvc a;

    public nvc(tvc tvcVar, Context context) {
        super(context);
        this.a = tvcVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
