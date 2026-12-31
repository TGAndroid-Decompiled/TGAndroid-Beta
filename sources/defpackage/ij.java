package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Region;
public final class ij extends wf0 {
    final Path K;

    public ij(Context context) {
        super(context);
        this.K = new Path();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.save();
        this.K.rewind();
        this.K.addCircle(pm.M(54.0f), pm.M(53.0f), pm.M(14.0f), Path.Direction.CW);
        canvas.clipPath(this.K, Region.Op.DIFFERENCE);
        super.onDraw(canvas);
        canvas.restore();
    }
}
