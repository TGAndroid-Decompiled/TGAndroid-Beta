package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;
public final class f3f extends View {
    public int a;
    public final WallpapersListActivity b;

    public f3f(WallpapersListActivity wallpapersListActivity, Context context) {
        super(context);
        this.b = wallpapersListActivity;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        WallpapersListActivity wallpapersListActivity = this.b;
        wallpapersListActivity.s.setColor(this.a);
        canvas.drawCircle(an.M(25.0f), an.M(31.0f), an.M(18.0f), wallpapersListActivity.s);
        if (this.a == ord.v0(null, ord.X5, false)) {
            canvas.drawCircle(an.M(25.0f), an.M(31.0f), an.M(18.0f), wallpapersListActivity.w);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(an.M(50.0f), an.M(62.0f));
    }
}
