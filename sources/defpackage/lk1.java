package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class lk1 extends FrameLayout implements hrd {
    public final krd a;
    public final esd b;
    public final xh6 c;
    public final int d;
    public int e;

    public lk1(int i, krd krdVar, Activity activity) {
        super(activity);
        this.d = i;
        this.a = krdVar;
        esd esdVar = new esd(activity, krdVar, (byte) 1);
        this.b = esdVar;
        esdVar.setPadding(an.M(6.0f), an.M(5.0f), an.M(6.0f), 0);
        esdVar.setClipToPadding(false);
        esdVar.setAdapter(new jk1(this, activity, krdVar, i));
        xh6 xh6Var = new xh6();
        this.c = xh6Var;
        xh6Var.i1(0);
        esdVar.setLayoutManager(xh6Var);
        addView(esdVar, tzg.c(-1.0f, -1));
    }

    public final void a(int i, boolean z) {
        bq7 bq7Var = kq7.w1(this.d).K3;
        int i2 = 0;
        if (bq7Var != null) {
            ArrayList arrayList = bq7Var.c;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    break;
                } else if (((aq7) arrayList.get(i3)).c == i) {
                    i2 = i3;
                    break;
                } else {
                    i3++;
                }
            }
        }
        if (i2 != this.e) {
            this.e = i2;
            if (!z) {
                this.c.g1(i2, (an.q.x - an.M(56.0f)) / 2);
            }
            an.e0(this.b, new va((byte) 1, this, z));
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (getParent() != null) {
            ViewParent parent = getParent();
            boolean z = true;
            if (!canScrollHorizontally(-1) && !canScrollHorizontally(1)) {
                z = false;
            }
            parent.requestDisallowInterceptTouchEvent(z);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void updateColors() {
        an.e0(this.b, new x0(this, kq7.w1(this.d).K3, (byte) 17));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
