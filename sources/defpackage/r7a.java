package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import java.util.ArrayList;
public final class r7a {
    public final fv9 a;
    public final ArrayList b = new ArrayList(50);
    public final ArrayList c = new ArrayList(50);
    public final Paint d;
    public RectF e;
    public long f;

    public r7a(fv9 fv9Var) {
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = fv9Var;
        paint.setStrokeWidth(bm.M(1.33f));
    }
}
