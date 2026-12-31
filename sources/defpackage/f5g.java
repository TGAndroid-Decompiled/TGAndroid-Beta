package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;
public final class f5g extends View {
    public int a;
    public final WallpapersListActivity b;

    public f5g(WallpapersListActivity wallpapersListActivity, Context context) {
        super(context);
        this.b = wallpapersListActivity;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        WallpapersListActivity wallpapersListActivity = this.b;
        wallpapersListActivity.s.setColor(this.a);
        canvas.drawCircle(pm.M(25.0f), pm.M(31.0f), pm.M(18.0f), wallpapersListActivity.s);
        if (this.a == ave.v0(null, ave.X5, false)) {
            canvas.drawCircle(pm.M(25.0f), pm.M(31.0f), pm.M(18.0f), wallpapersListActivity.w);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(pm.M(50.0f), pm.M(62.0f));
    }
}
