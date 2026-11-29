package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class ni1 extends FrameLayout implements tqb {
    public final wqb a;
    public final srb b;
    public final v66 c;
    public final int d;
    public int e;

    public ni1(int i, wqb wqbVar, Activity activity) {
        super(activity);
        this.d = i;
        this.a = wqbVar;
        srb srbVar = new srb(activity, wqbVar, (byte) 1);
        this.b = srbVar;
        srbVar.setPadding(hm.L(6.0f), hm.L(5.0f), hm.L(6.0f), 0);
        srbVar.setClipToPadding(false);
        srbVar.setAdapter(new li1(this, activity, wqbVar, i));
        v66 v66Var = new v66();
        this.c = v66Var;
        v66Var.i1(0);
        srbVar.setLayoutManager(v66Var);
        addView(srbVar, dve.c(-1.0f, -1));
    }

    public final void a(int i, boolean z) {
        pe7 pe7Var = ye7.t1(this.d).F3;
        int i2 = 0;
        if (pe7Var != null) {
            ArrayList arrayList = pe7Var.c;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    break;
                } else if (((oe7) arrayList.get(i3)).c == i) {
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
                this.c.g1(i2, (hm.q.x - hm.L(56.0f)) / 2);
            }
            hm.d0(this.b, new sa((byte) 1, this, z));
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
        hm.d0(this.b, new y0(this, ye7.t1(this.d).F3, (byte) 16));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
