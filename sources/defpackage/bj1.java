package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class bj1 extends FrameLayout implements rle {
    public final ule a;
    public final ome b;
    public final xb6 c;
    public final int d;
    public int e;

    public bj1(int i, ule uleVar, Activity activity) {
        super(activity);
        this.d = i;
        this.a = uleVar;
        ome omeVar = new ome(activity, uleVar, (byte) 1);
        this.b = omeVar;
        omeVar.setPadding(nm.M(6.0f), nm.M(5.0f), nm.M(6.0f), 0);
        omeVar.setClipToPadding(false);
        omeVar.setAdapter(new zi1(this, activity, uleVar, i));
        xb6 xb6Var = new xb6();
        this.c = xb6Var;
        xb6Var.i1(0);
        omeVar.setLayoutManager(xb6Var);
        addView(omeVar, euh.c(-1.0f, -1));
    }

    public final void a(int i, boolean z) {
        l01 l01Var = mk7.w1(this.d).K3;
        int i2 = 0;
        if (l01Var != null) {
            ArrayList arrayList = (ArrayList) l01Var.d;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    break;
                } else if (((ck7) arrayList.get(i3)).c == i) {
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
                this.c.g1(i2, (nm.q.x - nm.M(56.0f)) / 2);
            }
            nm.e0(this.b, new ta(this, z, (byte) 1));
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
        nm.e0(this.b, new x0(this, mk7.w1(this.d).K3, (byte) 17));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
