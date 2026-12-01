package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class bi1 extends FrameLayout implements vsb {
    public final ysb a;
    public final stb b;
    public final b86 c;
    public final int d;
    public int e;

    public bi1(int i, ysb ysbVar, Activity activity) {
        super(activity);
        this.d = i;
        this.a = ysbVar;
        stb stbVar = new stb(activity, ysbVar, (byte) 1);
        this.b = stbVar;
        stbVar.setPadding(gl.M(6.0f), gl.M(5.0f), gl.M(6.0f), 0);
        stbVar.setClipToPadding(false);
        stbVar.setAdapter(new zh1(this, activity, ysbVar, i));
        b86 b86Var = new b86();
        this.c = b86Var;
        b86Var.i1(0);
        stbVar.setLayoutManager(b86Var);
        addView(stbVar, uxe.c(-1.0f, -1));
    }

    public final void a(int i, boolean z) {
        wf7 wf7Var = fg7.s1(this.d).F3;
        int i2 = 0;
        if (wf7Var != null) {
            ArrayList arrayList = wf7Var.c;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    break;
                } else if (((vf7) arrayList.get(i3)).c == i) {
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
                this.c.g1(i2, (gl.q.x - gl.M(56.0f)) / 2);
            }
            gl.e0(this.b, new ra((byte) 1, this, z));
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
        gl.e0(this.b, new y0(this, fg7.s1(this.d).F3, (byte) 15));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
