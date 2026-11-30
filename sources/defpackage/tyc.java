package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;
public final class tyc extends View {
    public int a;
    public final WallpapersListActivity b;

    public tyc(WallpapersListActivity wallpapersListActivity, Context context) {
        super(context);
        this.b = wallpapersListActivity;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        WallpapersListActivity wallpapersListActivity = this.b;
        wallpapersListActivity.s.setColor(this.a);
        canvas.drawCircle(gl.M(25.0f), gl.M(31.0f), gl.M(18.0f), wallpapersListActivity.s);
        if (this.a == pqb.w0(null, pqb.d6, false)) {
            canvas.drawCircle(gl.M(25.0f), gl.M(31.0f), gl.M(18.0f), wallpapersListActivity.w);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(gl.M(50.0f), gl.M(62.0f));
    }
}
