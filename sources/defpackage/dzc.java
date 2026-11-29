package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;
public final class dzc extends View {
    public int a;
    public final WallpapersListActivity b;

    public dzc(WallpapersListActivity wallpapersListActivity, Context context) {
        super(context);
        this.b = wallpapersListActivity;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        WallpapersListActivity wallpapersListActivity = this.b;
        wallpapersListActivity.s.setColor(this.a);
        canvas.drawCircle(hm.L(25.0f), hm.L(31.0f), hm.L(18.0f), wallpapersListActivity.s);
        if (this.a == brb.w0(null, brb.d6, false)) {
            canvas.drawCircle(hm.L(25.0f), hm.L(31.0f), hm.L(18.0f), wallpapersListActivity.w);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(hm.L(50.0f), hm.L(62.0f));
    }
}
