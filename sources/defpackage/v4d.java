package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;
public final class v4d extends View {
    public int a;
    public final WallpapersListActivity b;

    public v4d(WallpapersListActivity wallpapersListActivity, Context context) {
        super(context);
        this.b = wallpapersListActivity;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        WallpapersListActivity wallpapersListActivity = this.b;
        wallpapersListActivity.s.setColor(this.a);
        canvas.drawCircle(am.M(25.0f), am.M(31.0f), am.M(18.0f), wallpapersListActivity.s);
        if (this.a == jwb.x0(null, jwb.d6, false)) {
            canvas.drawCircle(am.M(25.0f), am.M(31.0f), am.M(18.0f), wallpapersListActivity.w);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(am.M(50.0f), am.M(62.0f));
    }
}
