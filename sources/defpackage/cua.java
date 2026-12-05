package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
public abstract class cua extends bua {
    public Activity q0;
    public final Rect r0;
    public int s0;
    public boolean t0;

    public cua(Context context, Activity activity) {
        super(context, null);
        this.r0 = new Rect();
        setActivity(activity);
    }

    @Override
    public int R() {
        View rootView = getRootView();
        Rect rect = this.r0;
        getWindowVisibleDisplayFrame(rect);
        int i = 0;
        if (this.t0) {
            int height = rootView.getHeight();
            if (rect.top != 0) {
                i = pl.m;
            }
            return ((height - i) - pl.q1(rootView)) - (rect.bottom - rect.top);
        }
        int height2 = (this.q0.getWindow().getDecorView().getHeight() - pl.q1(rootView)) - rootView.getBottom();
        if (height2 <= Math.max(pl.M(10.0f), pl.m)) {
            return 0;
        }
        return height2;
    }

    @Override
    public void S() {
        boolean z;
        if (this.n == null && this.r.isEmpty()) {
            return;
        }
        this.s0 = R();
        Point point = pl.q;
        if (point.x > point.y) {
            z = true;
        } else {
            z = false;
        }
        post(new z98((byte) 13, this, z));
    }

    @Override
    public int getKeyboardHeight() {
        return this.s0;
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        S();
    }

    public void setActivity(Activity activity) {
        this.q0 = activity;
    }

    public void setWithoutWindow(boolean z) {
        this.t0 = z;
    }
}
