package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;
public final class khd extends View {
    public int a;
    public final WallpapersListActivity b;

    public khd(WallpapersListActivity wallpapersListActivity, Context context) {
        super(context);
        this.b = wallpapersListActivity;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        WallpapersListActivity wallpapersListActivity = this.b;
        wallpapersListActivity.s.setColor(this.a);
        canvas.drawCircle(cm.M(25.0f), cm.M(31.0f), cm.M(18.0f), wallpapersListActivity.s);
        if (this.a == j6c.v0(null, j6c.X5, false)) {
            canvas.drawCircle(cm.M(25.0f), cm.M(31.0f), cm.M(18.0f), wallpapersListActivity.w);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(cm.M(50.0f), cm.M(62.0f));
    }
}
