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
public class au4 extends ScrollView {
    public final int a;
    public final qm6 b;
    public final ArrayList c;
    public final zt4 d;
    public int e;
    public xt4 f;
    public boolean h;
    public int n;

    public au4(Context context, int i) {
        super(context);
        this.b = new qm6();
        this.c = new ArrayList();
        this.a = i;
        zt4 zt4Var = new zt4(this, context);
        this.d = zt4Var;
        setVerticalScrollBarEnabled(false);
        addView(zt4Var, n0f.c(-2.0f, -1));
    }

    public void a(ih5 ih5Var) {
        zt4 zt4Var = this.d;
        ArrayList arrayList = zt4Var.c;
        au4 au4Var = zt4Var.r;
        au4Var.c.add(ih5Var);
        if (!ih5Var.d) {
            au4Var.b.k(ih5Var.getUid(), ih5Var);
        }
        AnimatorSet animatorSet = zt4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            zt4Var.a.setupEndValues();
            zt4Var.a.cancel();
        }
        zt4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        zt4Var.a = animatorSet2;
        animatorSet2.addListener(new yt4(zt4Var, (byte) 1));
        zt4Var.a.setDuration(150L);
        zt4Var.d = ih5Var;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(zt4Var.d, View.SCALE_X, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(zt4Var.d, View.SCALE_Y, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(zt4Var.d, View.ALPHA, 0.0f, 1.0f));
        zt4Var.addView(ih5Var);
    }

    public void b() {
        zt4 zt4Var = this.d;
        ArrayList arrayList = zt4Var.c;
        au4 au4Var = zt4Var.r;
        au4Var.h = true;
        ArrayList arrayList2 = au4Var.c;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        ArrayList arrayList4 = zt4Var.e;
        arrayList4.clear();
        arrayList4.addAll(arrayList3);
        for (int i = 0; i < arrayList3.size(); i++) {
            ((ih5) arrayList3.get(i)).setOnClickListener(null);
        }
        AnimatorSet animatorSet = zt4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            zt4Var.a.setupEndValues();
            zt4Var.a.cancel();
        }
        zt4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        zt4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(zt4Var, arrayList3, (byte) 24));
        arrayList.clear();
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            ih5 ih5Var = (ih5) arrayList3.get(i2);
            arrayList.add(ObjectAnimator.ofFloat(ih5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(ih5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(ih5Var, View.ALPHA, 1.0f, 0.0f));
        }
        zt4Var.requestLayout();
    }

    public void c(ih5 ih5Var) {
        zt4 zt4Var = this.d;
        ArrayList arrayList = zt4Var.e;
        ArrayList arrayList2 = zt4Var.c;
        au4 au4Var = zt4Var.r;
        au4Var.h = true;
        if (!ih5Var.d) {
            au4Var.b.l(ih5Var.getUid());
        }
        au4Var.c.remove(ih5Var);
        ih5Var.setOnClickListener(null);
        AnimatorSet animatorSet = zt4Var.a;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            zt4Var.a.cancel();
        }
        zt4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        zt4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(zt4Var, ih5Var, (byte) 23));
        zt4Var.a.setDuration(150L);
        arrayList.clear();
        arrayList.add(ih5Var);
        arrayList2.clear();
        arrayList2.add(ObjectAnimator.ofFloat(ih5Var, View.SCALE_X, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(ih5Var, View.SCALE_Y, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(ih5Var, View.ALPHA, 1.0f, 0.0f));
        zt4Var.requestLayout();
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
        rect.top = to9.w(20.0f, this.n, rect.top);
        rect.bottom = to9.w(50.0f, this.n, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setDelegate(xt4 xt4Var) {
        this.f = xt4Var;
    }
}
