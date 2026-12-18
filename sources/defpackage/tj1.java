package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class tj1 extends FrameLayout implements c6c {
    public final f6c a;
    public final a7c b;
    public final ug6 c;
    public final int d;
    public int e;

    public tj1(int i, f6c f6cVar, Activity activity) {
        super(activity);
        this.d = i;
        this.a = f6cVar;
        a7c a7cVar = new a7c(activity, f6cVar, (byte) 1);
        this.b = a7cVar;
        a7cVar.setPadding(cm.M(6.0f), cm.M(5.0f), cm.M(6.0f), 0);
        a7cVar.setClipToPadding(false);
        a7cVar.setAdapter(new rj1(this, activity, f6cVar, i));
        ug6 ug6Var = new ug6();
        this.c = ug6Var;
        ug6Var.i1(0);
        a7cVar.setLayoutManager(ug6Var);
        addView(a7cVar, zdf.c(-1.0f, -1));
    }

    public final void a(int i, boolean z) {
        vo7 vo7Var = ep7.s1(this.d).K3;
        int i2 = 0;
        if (vo7Var != null) {
            ArrayList arrayList = vo7Var.c;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    break;
                } else if (((uo7) arrayList.get(i3)).c == i) {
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
                this.c.g1(i2, (cm.q.x - cm.M(56.0f)) / 2);
            }
            cm.e0(this.b, new va((byte) 1, this, z));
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
        cm.e0(this.b, new x0(this, ep7.s1(this.d).K3, (byte) 16));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
