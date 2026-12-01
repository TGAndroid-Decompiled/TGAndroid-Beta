package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class cyc extends View {
    public final iyc a;

    public cyc(iyc iycVar, Context context) {
        super(context);
        this.a = iycVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
