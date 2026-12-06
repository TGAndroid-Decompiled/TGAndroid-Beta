package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;
public final class j4d extends View {
    public int a;
    public final WallpapersListActivity b;

    public j4d(WallpapersListActivity wallpapersListActivity, Context context) {
        super(context);
        this.b = wallpapersListActivity;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        WallpapersListActivity wallpapersListActivity = this.b;
        wallpapersListActivity.s.setColor(this.a);
        canvas.drawCircle(ul.M(25.0f), ul.M(31.0f), ul.M(18.0f), wallpapersListActivity.s);
        if (this.a == svb.x0(null, svb.d6, false)) {
            canvas.drawCircle(ul.M(25.0f), ul.M(31.0f), ul.M(18.0f), wallpapersListActivity.w);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(ul.M(50.0f), ul.M(62.0f));
    }
}
