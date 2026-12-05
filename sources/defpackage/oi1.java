package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class oi1 extends FrameLayout implements evb {
    public final hvb a;
    public final bwb b;
    public final g96 c;
    public final int d;
    public int e;

    public oi1(int i, hvb hvbVar, Activity activity) {
        super(activity);
        this.d = i;
        this.a = hvbVar;
        bwb bwbVar = new bwb(activity, hvbVar, (byte) 1);
        this.b = bwbVar;
        bwbVar.setPadding(pl.M(6.0f), pl.M(5.0f), pl.M(6.0f), 0);
        bwbVar.setClipToPadding(false);
        bwbVar.setAdapter(new mi1(this, activity, hvbVar, i));
        g96 g96Var = new g96();
        this.c = g96Var;
        g96Var.i1(0);
        bwbVar.setLayoutManager(g96Var);
        addView(bwbVar, j0f.c(-1.0f, -1));
    }

    public final void a(int i, boolean z) {
        bh7 bh7Var = kh7.s1(this.d).H3;
        int i2 = 0;
        if (bh7Var != null) {
            ArrayList arrayList = bh7Var.c;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    break;
                } else if (((ah7) arrayList.get(i3)).c == i) {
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
                this.c.g1(i2, (pl.q.x - pl.M(56.0f)) / 2);
            }
            pl.e0(this.b, new sa((byte) 1, this, z));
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
        pl.e0(this.b, new y0(this, kh7.s1(this.d).H3, (byte) 15));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
