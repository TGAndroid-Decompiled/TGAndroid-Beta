package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class ph1 extends FrameLayout implements qrb {
    public final trb a;
    public final nsb b;
    public final e76 c;
    public final int d;
    public int e;

    public ph1(int i, trb trbVar, Activity activity) {
        super(activity);
        this.d = i;
        this.a = trbVar;
        nsb nsbVar = new nsb(activity, trbVar, (byte) 1);
        this.b = nsbVar;
        nsbVar.setPadding(hl.M(6.0f), hl.M(5.0f), hl.M(6.0f), 0);
        nsbVar.setClipToPadding(false);
        nsbVar.setAdapter(new nh1(this, activity, trbVar, i));
        e76 e76Var = new e76();
        this.c = e76Var;
        e76Var.i1(0);
        nsbVar.setLayoutManager(e76Var);
        addView(nsbVar, rwe.c(-1.0f, -1));
    }

    public final void a(int i, boolean z) {
        ve7 ve7Var = ef7.s1(this.d).F3;
        int i2 = 0;
        if (ve7Var != null) {
            ArrayList arrayList = ve7Var.c;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    break;
                } else if (((ue7) arrayList.get(i3)).c == i) {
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
                this.c.g1(i2, (hl.q.x - hl.M(56.0f)) / 2);
            }
            hl.e0(this.b, new sa((byte) 1, this, z));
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
        hl.e0(this.b, new y0(this, ef7.s1(this.d).F3, (byte) 15));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
