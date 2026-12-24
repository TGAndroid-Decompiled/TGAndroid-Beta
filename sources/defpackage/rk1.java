package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class rk1 extends FrameLayout implements e8c {
    public final h8c a;
    public final b9c b;
    public final di6 c;
    public final int d;
    public int e;

    public rk1(int i, h8c h8cVar, Activity activity) {
        super(activity);
        this.d = i;
        this.a = h8cVar;
        b9c b9cVar = new b9c(activity, h8cVar, (byte) 1);
        this.b = b9cVar;
        b9cVar.setPadding(cn.M(6.0f), cn.M(5.0f), cn.M(6.0f), 0);
        b9cVar.setClipToPadding(false);
        b9cVar.setAdapter(new pk1(this, activity, h8cVar, i));
        di6 di6Var = new di6();
        this.c = di6Var;
        di6Var.i1(0);
        b9cVar.setLayoutManager(di6Var);
        addView(b9cVar, mgf.c(-1.0f, -1));
    }

    public final void a(int i, boolean z) {
        gq7 gq7Var = pq7.v1(this.d).K3;
        int i2 = 0;
        if (gq7Var != null) {
            ArrayList arrayList = gq7Var.c;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    break;
                } else if (((fq7) arrayList.get(i3)).c == i) {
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
        cn.e0(this.b, new x0(this, pq7.v1(this.d).K3, (byte) 17));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
