package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
public abstract class c6b extends b6b {
    public Activity a0;
    public final Rect b0;
    public int c0;
    public boolean d0;

    public c6b(Context context, Activity activity) {
        super(context, null);
        this.b0 = new Rect();
        setActivity(activity);
    }

    @Override
    public int J() {
        View rootView = getRootView();
        Rect rect = this.b0;
        getWindowVisibleDisplayFrame(rect);
        int i = 0;
        if (this.d0) {
            int height = rootView.getHeight();
            if (rect.top != 0) {
                i = an.m;
            }
            return ((height - i) - an.s1(rootView)) - (rect.bottom - rect.top);
        }
        int height2 = (this.a0.getWindow().getDecorView().getHeight() - an.s1(rootView)) - rootView.getBottom();
        if (height2 <= Math.max(an.M(10.0f), an.m)) {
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
        this.c0 = J();
        Point point = an.q;
        if (point.x > point.y) {
            z = true;
        } else {
            z = false;
        }
        post(new vc8((byte) 13, this, z));
    }

    @Override
    public int getKeyboardHeight() {
        return this.c0;
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        K();
    }

    public void setActivity(Activity activity) {
        this.a0 = activity;
    }

    public void setWithoutWindow(boolean z) {
        this.d0 = z;
    }
}
