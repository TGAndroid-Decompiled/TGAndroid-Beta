package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;
public final class k0d extends View {
    public int a;
    public final WallpapersListActivity b;

    public k0d(WallpapersListActivity wallpapersListActivity, Context context) {
        super(context);
        this.b = wallpapersListActivity;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        WallpapersListActivity wallpapersListActivity = this.b;
        wallpapersListActivity.s.setColor(this.a);
        canvas.drawCircle(hl.M(25.0f), hl.M(31.0f), hl.M(18.0f), wallpapersListActivity.s);
        if (this.a == xrb.w0(null, xrb.d6, false)) {
            canvas.drawCircle(hl.M(25.0f), hl.M(31.0f), hl.M(18.0f), wallpapersListActivity.w);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(hl.M(50.0f), hl.M(62.0f));
    }
}
