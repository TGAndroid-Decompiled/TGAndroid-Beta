package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class pk1 extends FrameLayout implements w6c {
    public final z6c a;
    public final t7c b;
    public final bi6 c;
    public final int d;
    public int e;

    public pk1(int i, z6c z6cVar, Activity activity) {
        super(activity);
        this.d = i;
        this.a = z6cVar;
        t7c t7cVar = new t7c(activity, z6cVar, (byte) 1);
        this.b = t7cVar;
        t7cVar.setPadding(cn.M(6.0f), cn.M(5.0f), cn.M(6.0f), 0);
        t7cVar.setClipToPadding(false);
        t7cVar.setAdapter(new nk1(this, activity, z6cVar, i));
        bi6 bi6Var = new bi6();
        this.c = bi6Var;
        bi6Var.i1(0);
        t7cVar.setLayoutManager(bi6Var);
        addView(t7cVar, eff.c(-1.0f, -1));
    }

    public final void a(int i, boolean z) {
        tp7 tp7Var = cq7.w1(this.d).K3;
        int i2 = 0;
        if (tp7Var != null) {
            ArrayList arrayList = tp7Var.c;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    break;
                } else if (((sp7) arrayList.get(i3)).c == i) {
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
                this.c.g1(i2, (cn.q.x - cn.M(56.0f)) / 2);
            }
            cn.e0(this.b, new va((byte) 1, this, z));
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
        cn.e0(this.b, new x0(this, cq7.w1(this.d).K3, (byte) 17));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
