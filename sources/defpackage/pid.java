package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;
public final class pid extends View {
    public int a;
    public final WallpapersListActivity b;

    public pid(WallpapersListActivity wallpapersListActivity, Context context) {
        super(context);
        this.b = wallpapersListActivity;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        WallpapersListActivity wallpapersListActivity = this.b;
        wallpapersListActivity.s.setColor(this.a);
        canvas.drawCircle(cn.M(25.0f), cn.M(31.0f), cn.M(18.0f), wallpapersListActivity.s);
        if (this.a == d7c.v0(null, d7c.X5, false)) {
            canvas.drawCircle(cn.M(25.0f), cn.M(31.0f), cn.M(18.0f), wallpapersListActivity.w);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(cn.M(50.0f), cn.M(62.0f));
    }
}
