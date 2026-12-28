package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class aj1 extends FrameLayout implements tie {
    public final wie a;
    public final qje b;
    public final tb6 c;
    public final int d;
    public int e;

    public aj1(int i, wie wieVar, Activity activity) {
        super(activity);
        this.d = i;
        this.a = wieVar;
        qje qjeVar = new qje(activity, wieVar, (byte) 1);
        this.b = qjeVar;
        qjeVar.setPadding(nm.M(6.0f), nm.M(5.0f), nm.M(6.0f), 0);
        qjeVar.setClipToPadding(false);
        qjeVar.setAdapter(new yi1(this, activity, wieVar, i));
        tb6 tb6Var = new tb6();
        this.c = tb6Var;
        tb6Var.i1(0);
        qjeVar.setLayoutManager(tb6Var);
        addView(qjeVar, nqh.c(-1.0f, -1));
    }

    public final void a(int i, boolean z) {
        l01 l01Var = gj7.w1(this.d).K3;
        int i2 = 0;
        if (l01Var != null) {
            ArrayList arrayList = (ArrayList) l01Var.d;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    break;
                } else if (((xi7) arrayList.get(i3)).c == i) {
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
        nm.e0(this.b, new x0(this, gj7.w1(this.d).K3, (byte) 17));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
