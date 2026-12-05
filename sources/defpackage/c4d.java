package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;
public final class c4d extends View {
    public int a;
    public final WallpapersListActivity b;

    public c4d(WallpapersListActivity wallpapersListActivity, Context context) {
        super(context);
        this.b = wallpapersListActivity;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        WallpapersListActivity wallpapersListActivity = this.b;
        wallpapersListActivity.s.setColor(this.a);
        canvas.drawCircle(pl.M(25.0f), pl.M(31.0f), pl.M(18.0f), wallpapersListActivity.s);
        if (this.a == lvb.w0(null, lvb.d6, false)) {
            canvas.drawCircle(pl.M(25.0f), pl.M(31.0f), pl.M(18.0f), wallpapersListActivity.w);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(pl.M(50.0f), pl.M(62.0f));
    }
}
