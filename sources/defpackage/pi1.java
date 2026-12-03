package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class pi1 extends FrameLayout implements ptb {
    public final stb a;
    public final mub b;
    public final w86 c;
    public final int d;
    public int e;

    public pi1(int i, stb stbVar, Activity activity) {
        super(activity);
        this.d = i;
        this.a = stbVar;
        mub mubVar = new mub(activity, stbVar, (byte) 1);
        this.b = mubVar;
        mubVar.setPadding(pl.M(6.0f), pl.M(5.0f), pl.M(6.0f), 0);
        mubVar.setClipToPadding(false);
        mubVar.setAdapter(new ni1(this, activity, stbVar, i));
        w86 w86Var = new w86();
        this.c = w86Var;
        w86Var.i1(0);
        mubVar.setLayoutManager(w86Var);
        addView(mubVar, sye.c(-1.0f, -1));
    }

    public final void a(int i, boolean z) {
        rg7 rg7Var = ah7.s1(this.d).H3;
        int i2 = 0;
        if (rg7Var != null) {
            ArrayList arrayList = rg7Var.c;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    break;
                } else if (((qg7) arrayList.get(i3)).c == i) {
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
        pl.e0(this.b, new y0(this, ah7.s1(this.d).H3, (byte) 15));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
