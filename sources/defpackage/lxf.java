package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;
public final class lxf extends View {
    public int a;
    public final WallpapersListActivity b;

    public lxf(WallpapersListActivity wallpapersListActivity, Context context) {
        super(context);
        this.b = wallpapersListActivity;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        WallpapersListActivity wallpapersListActivity = this.b;
        wallpapersListActivity.s.setColor(this.a);
        canvas.drawCircle(nm.M(25.0f), nm.M(31.0f), nm.M(18.0f), wallpapersListActivity.s);
        if (this.a == yle.v0(null, yle.X5, false)) {
            canvas.drawCircle(nm.M(25.0f), nm.M(31.0f), nm.M(18.0f), wallpapersListActivity.w);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(nm.M(50.0f), nm.M(62.0f));
    }
}
