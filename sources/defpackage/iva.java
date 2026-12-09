package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
public abstract class iva extends hva {
    public Activity T;
    public final Rect U;
    public int V;
    public boolean W;

    public iva(Context context, Activity activity) {
        super(context, null);
        this.U = new Rect();
        setActivity(activity);
    }

    @Override
    public int J() {
        View rootView = getRootView();
        Rect rect = this.U;
        getWindowVisibleDisplayFrame(rect);
        int i = 0;
        if (this.W) {
            int height = rootView.getHeight();
            if (rect.top != 0) {
                i = bm.m;
            }
            return ((height - i) - bm.r1(rootView)) - (rect.bottom - rect.top);
        }
        int height2 = (this.T.getWindow().getDecorView().getHeight() - bm.r1(rootView)) - rootView.getBottom();
        if (height2 <= Math.max(bm.M(10.0f), bm.m)) {
            return 0;
        }
        return height2;
    }

    @Override
    public void K() {
        boolean z;
        if (this.n == null && this.r.isEmpty()) {
            return;
        }
        this.V = J();
        Point point = bm.q;
        if (point.x > point.y) {
            z = true;
        } else {
            z = false;
        }
        post(new lb8((byte) 13, this, z));
    }

    @Override
    public int getKeyboardHeight() {
        return this.V;
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        K();
    }

    public void setActivity(Activity activity) {
        this.T = activity;
    }

    public void setWithoutWindow(boolean z) {
        this.W = z;
    }
}
