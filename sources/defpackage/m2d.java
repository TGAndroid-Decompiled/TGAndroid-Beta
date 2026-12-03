package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;
public final class m2d extends View {
    public int a;
    public final WallpapersListActivity b;

    public m2d(WallpapersListActivity wallpapersListActivity, Context context) {
        super(context);
        this.b = wallpapersListActivity;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        WallpapersListActivity wallpapersListActivity = this.b;
        wallpapersListActivity.s.setColor(this.a);
        canvas.drawCircle(ol.M(25.0f), ol.M(31.0f), ol.M(18.0f), wallpapersListActivity.s);
        if (this.a == wtb.w0(null, wtb.d6, false)) {
            canvas.drawCircle(ol.M(25.0f), ol.M(31.0f), ol.M(18.0f), wallpapersListActivity.w);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(ol.M(50.0f), ol.M(62.0f));
    }
}
