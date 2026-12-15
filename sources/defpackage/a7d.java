package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;
public final class a7d extends View {
    public int a;
    public final WallpapersListActivity b;

    public a7d(WallpapersListActivity wallpapersListActivity, Context context) {
        super(context);
        this.b = wallpapersListActivity;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        WallpapersListActivity wallpapersListActivity = this.b;
        wallpapersListActivity.s.setColor(this.a);
        canvas.drawCircle(bm.M(25.0f), bm.M(31.0f), bm.M(18.0f), wallpapersListActivity.s);
        if (this.a == eyb.v0(null, eyb.X5, false)) {
            canvas.drawCircle(bm.M(25.0f), bm.M(31.0f), bm.M(18.0f), wallpapersListActivity.w);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(bm.M(50.0f), bm.M(62.0f));
    }
}
