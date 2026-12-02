package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class oi1 extends FrameLayout implements ptb {
    public final stb a;
    public final nub b;
    public final v86 c;
    public final int d;
    public int e;

    public oi1(int i, stb stbVar, Activity activity) {
        super(activity);
        this.d = i;
        this.a = stbVar;
        nub nubVar = new nub(activity, stbVar, (byte) 1);
        this.b = nubVar;
        nubVar.setPadding(ol.M(6.0f), ol.M(5.0f), ol.M(6.0f), 0);
        nubVar.setClipToPadding(false);
        nubVar.setAdapter(new mi1(this, activity, stbVar, i));
        v86 v86Var = new v86();
        this.c = v86Var;
        v86Var.i1(0);
        nubVar.setLayoutManager(v86Var);
        addView(nubVar, tye.c(-1.0f, -1));
    }

    public final void a(int i, boolean z) {
        qg7 qg7Var = zg7.s1(this.d).F3;
        int i2 = 0;
        if (qg7Var != null) {
            ArrayList arrayList = qg7Var.c;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    break;
                } else if (((pg7) arrayList.get(i3)).c == i) {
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
        ol.e0(this.b, new y0(this, zg7.s1(this.d).F3, (byte) 15));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
