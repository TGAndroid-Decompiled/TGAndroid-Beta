package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class oi1 extends FrameLayout implements otb {
    public final rtb a;
    public final mub b;
    public final u86 c;
    public final int d;
    public int e;

    public oi1(int i, rtb rtbVar, Activity activity) {
        super(activity);
        this.d = i;
        this.a = rtbVar;
        mub mubVar = new mub(activity, rtbVar, (byte) 1);
        this.b = mubVar;
        mubVar.setPadding(ol.M(6.0f), ol.M(5.0f), ol.M(6.0f), 0);
        mubVar.setClipToPadding(false);
        mubVar.setAdapter(new mi1(this, activity, rtbVar, i));
        u86 u86Var = new u86();
        this.c = u86Var;
        u86Var.i1(0);
        mubVar.setLayoutManager(u86Var);
        addView(mubVar, sye.c(-1.0f, -1));
    }

    public final void a(int i, boolean z) {
        pg7 pg7Var = yg7.s1(this.d).F3;
        int i2 = 0;
        if (pg7Var != null) {
            ArrayList arrayList = pg7Var.c;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    break;
                } else if (((og7) arrayList.get(i3)).c == i) {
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
                this.c.g1(i2, (ol.q.x - ol.M(56.0f)) / 2);
            }
            ol.e0(this.b, new sa((byte) 1, this, z));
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
        ol.e0(this.b, new y0(this, yg7.s1(this.d).F3, (byte) 15));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
