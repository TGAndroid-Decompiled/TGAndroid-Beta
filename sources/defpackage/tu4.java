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
public class tu4 extends ScrollView {
    public final int a;
    public final wo6 b;
    public final ArrayList c;
    public final su4 d;
    public int e;
    public qu4 f;
    public boolean h;
    public int n;

    public tu4(Context context, int i) {
        super(context);
        this.b = new wo6();
        this.c = new ArrayList();
        this.a = i;
        su4 su4Var = new su4(this, context);
        this.d = su4Var;
        setVerticalScrollBarEnabled(false);
        addView(su4Var, l3f.c(-2.0f, -1));
    }

    public void a(lj5 lj5Var) {
        su4 su4Var = this.d;
        ArrayList arrayList = su4Var.c;
        tu4 tu4Var = su4Var.r;
        tu4Var.c.add(lj5Var);
        if (!lj5Var.d) {
            tu4Var.b.k(lj5Var.getUid(), lj5Var);
        }
        AnimatorSet animatorSet = su4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            su4Var.a.setupEndValues();
            su4Var.a.cancel();
        }
        su4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        su4Var.a = animatorSet2;
        animatorSet2.addListener(new ru4(su4Var, (byte) 1));
        su4Var.a.setDuration(150L);
        su4Var.d = lj5Var;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(su4Var.d, View.SCALE_X, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(su4Var.d, View.SCALE_Y, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(su4Var.d, View.ALPHA, 0.0f, 1.0f));
        su4Var.addView(lj5Var);
    }

    public void b() {
        su4 su4Var = this.d;
        ArrayList arrayList = su4Var.c;
        tu4 tu4Var = su4Var.r;
        tu4Var.h = true;
        ArrayList arrayList2 = tu4Var.c;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        ArrayList arrayList4 = su4Var.e;
        arrayList4.clear();
        arrayList4.addAll(arrayList3);
        for (int i = 0; i < arrayList3.size(); i++) {
            ((lj5) arrayList3.get(i)).setOnClickListener(null);
        }
        AnimatorSet animatorSet = su4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            su4Var.a.setupEndValues();
            su4Var.a.cancel();
        }
        su4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        su4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(su4Var, arrayList3, (byte) 25));
        arrayList.clear();
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            lj5 lj5Var = (lj5) arrayList3.get(i2);
            arrayList.add(ObjectAnimator.ofFloat(lj5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(lj5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(lj5Var, View.ALPHA, 1.0f, 0.0f));
        }
        su4Var.requestLayout();
    }

    public void c(lj5 lj5Var) {
        su4 su4Var = this.d;
        ArrayList arrayList = su4Var.e;
        ArrayList arrayList2 = su4Var.c;
        tu4 tu4Var = su4Var.r;
        tu4Var.h = true;
        if (!lj5Var.d) {
            tu4Var.b.l(lj5Var.getUid());
        }
        tu4Var.c.remove(lj5Var);
        lj5Var.setOnClickListener(null);
        AnimatorSet animatorSet = su4Var.a;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            su4Var.a.cancel();
        }
        su4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        su4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(su4Var, lj5Var, (byte) 24));
        su4Var.a.setDuration(150L);
        arrayList.clear();
        arrayList.add(lj5Var);
        arrayList2.clear();
        arrayList2.add(ObjectAnimator.ofFloat(lj5Var, View.SCALE_X, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(lj5Var, View.SCALE_Y, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(lj5Var, View.ALPHA, 1.0f, 0.0f));
        su4Var.requestLayout();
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
        rect.top = ss9.v(20.0f, this.n, rect.top);
        rect.bottom = ss9.v(50.0f, this.n, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setDelegate(qu4 qu4Var) {
        this.f = qu4Var;
    }
}
