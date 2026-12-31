package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class li1 extends FrameLayout implements tue {
    public final wue a;
    public final pve b;
    public final l86 c;
    public final int d;
    public int e;

    public li1(int i, wue wueVar, Activity activity) {
        super(activity);
        this.d = i;
        this.a = wueVar;
        pve pveVar = new pve(activity, wueVar, (byte) 1);
        this.b = pveVar;
        pveVar.setPadding(pm.M(6.0f), pm.M(5.0f), pm.M(6.0f), 0);
        pveVar.setClipToPadding(false);
        pveVar.setAdapter(new ji1(this, activity, wueVar, i));
        l86 l86Var = new l86();
        this.c = l86Var;
        l86Var.i1(0);
        pveVar.setLayoutManager(l86Var);
        addView(pveVar, g2i.c(-1.0f, -1));
    }

    public final void a(int i, boolean z) {
        a01 a01Var = gg7.w1(this.d).K3;
        int i2 = 0;
        if (a01Var != null) {
            ArrayList arrayList = (ArrayList) a01Var.d;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    break;
                } else if (((wf7) arrayList.get(i3)).c == i) {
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
                this.c.g1(i2, (pm.q.x - pm.M(56.0f)) / 2);
            }
            pm.e0(this.b, new va(this, z, (byte) 1));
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
        pm.e0(this.b, new x0(this, gg7.w1(this.d).K3, (byte) 17));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
