package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import java.util.ArrayList;
public class oy4 extends ScrollView {
    public final int a;
    public final cu6 b;
    public final ArrayList c;
    public final ny4 d;
    public int e;
    public ly4 f;
    public boolean h;
    public int n;

    public oy4(Context context, int i) {
        super(context);
        this.b = new cu6();
        this.c = new ArrayList();
        this.a = i;
        ny4 ny4Var = new ny4(this, context);
        this.d = ny4Var;
        setVerticalScrollBarEnabled(false);
        addView(ny4Var, zdf.c(-2.0f, -1));
    }

    public void a(eo5 eo5Var) {
        ny4 ny4Var = this.d;
        ArrayList arrayList = ny4Var.c;
        oy4 oy4Var = ny4Var.r;
        oy4Var.c.add(eo5Var);
        if (!eo5Var.d) {
            oy4Var.b.k(eo5Var.getUid(), eo5Var);
        }
        AnimatorSet animatorSet = ny4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            ny4Var.a.setupEndValues();
            ny4Var.a.cancel();
        }
        ny4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        ny4Var.a = animatorSet2;
        animatorSet2.addListener(new my4(ny4Var, (byte) 1));
        ny4Var.a.setDuration(150L);
        ny4Var.d = eo5Var;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(ny4Var.d, View.SCALE_X, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(ny4Var.d, View.SCALE_Y, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(ny4Var.d, View.ALPHA, 0.0f, 1.0f));
        ny4Var.addView(eo5Var);
    }

    public void b() {
        ny4 ny4Var = this.d;
        ArrayList arrayList = ny4Var.c;
        oy4 oy4Var = ny4Var.r;
        oy4Var.h = true;
        ArrayList arrayList2 = oy4Var.c;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        ArrayList arrayList4 = ny4Var.e;
        arrayList4.clear();
        arrayList4.addAll(arrayList3);
        for (int i = 0; i < arrayList3.size(); i++) {
            ((eo5) arrayList3.get(i)).setOnClickListener(null);
        }
        AnimatorSet animatorSet = ny4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            ny4Var.a.setupEndValues();
            ny4Var.a.cancel();
        }
        ny4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        ny4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(ny4Var, arrayList3, (byte) 25));
        arrayList.clear();
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            eo5 eo5Var = (eo5) arrayList3.get(i2);
            arrayList.add(ObjectAnimator.ofFloat(eo5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(eo5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(eo5Var, View.ALPHA, 1.0f, 0.0f));
        }
        ny4Var.requestLayout();
    }

    public void c(eo5 eo5Var) {
        ny4 ny4Var = this.d;
        ArrayList arrayList = ny4Var.e;
        ArrayList arrayList2 = ny4Var.c;
        oy4 oy4Var = ny4Var.r;
        oy4Var.h = true;
        if (!eo5Var.d) {
            oy4Var.b.l(eo5Var.getUid());
        }
        oy4Var.c.remove(eo5Var);
        eo5Var.setOnClickListener(null);
        AnimatorSet animatorSet = ny4Var.a;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            ny4Var.a.cancel();
        }
        ny4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        ny4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(ny4Var, eo5Var, (byte) 24));
        ny4Var.a.setDuration(150L);
        arrayList.clear();
        arrayList.add(eo5Var);
        arrayList2.clear();
        arrayList2.add(ObjectAnimator.ofFloat(eo5Var, View.SCALE_X, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(eo5Var, View.SCALE_Y, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(eo5Var, View.ALPHA, 1.0f, 0.0f));
        ny4Var.requestLayout();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        float f = this.e;
        float y = motionEvent.getY();
        if (action == 0 && y > f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public ViewGroup getSpansContainer() {
        return this.d;
    }

    @Override
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.h) {
            this.h = false;
            return false;
        }
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        rect.top = le9.w(20.0f, this.n, rect.top);
        rect.bottom = le9.w(50.0f, this.n, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setDelegate(ly4 ly4Var) {
        this.f = ly4Var;
    }
}
