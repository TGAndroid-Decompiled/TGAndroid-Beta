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
public class us4 extends ScrollView {
    public final int a;
    public final gl6 b;
    public final ArrayList c;
    public final ts4 d;
    public int e;
    public rs4 f;
    public boolean h;
    public int n;

    public us4(Context context, int i) {
        super(context);
        this.b = new gl6();
        this.c = new ArrayList();
        this.a = i;
        ts4 ts4Var = new ts4(this, context);
        this.d = ts4Var;
        setVerticalScrollBarEnabled(false);
        addView(ts4Var, uxe.c(-2.0f, -1));
    }

    public void a(ag5 ag5Var) {
        ts4 ts4Var = this.d;
        ArrayList arrayList = ts4Var.c;
        us4 us4Var = ts4Var.r;
        us4Var.c.add(ag5Var);
        if (!ag5Var.d) {
            us4Var.b.k(ag5Var.getUid(), ag5Var);
        }
        AnimatorSet animatorSet = ts4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            ts4Var.a.setupEndValues();
            ts4Var.a.cancel();
        }
        ts4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        ts4Var.a = animatorSet2;
        animatorSet2.addListener(new ss4(ts4Var, (byte) 1));
        ts4Var.a.setDuration(150L);
        ts4Var.d = ag5Var;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(ts4Var.d, View.SCALE_X, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(ts4Var.d, View.SCALE_Y, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(ts4Var.d, View.ALPHA, 0.0f, 1.0f));
        ts4Var.addView(ag5Var);
    }

    public void b() {
        ts4 ts4Var = this.d;
        ArrayList arrayList = ts4Var.c;
        us4 us4Var = ts4Var.r;
        us4Var.h = true;
        ArrayList arrayList2 = us4Var.c;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        ArrayList arrayList4 = ts4Var.e;
        arrayList4.clear();
        arrayList4.addAll(arrayList3);
        for (int i = 0; i < arrayList3.size(); i++) {
            ((ag5) arrayList3.get(i)).setOnClickListener(null);
        }
        AnimatorSet animatorSet = ts4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            ts4Var.a.setupEndValues();
            ts4Var.a.cancel();
        }
        ts4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        ts4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(ts4Var, arrayList3, (byte) 23));
        arrayList.clear();
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            ag5 ag5Var = (ag5) arrayList3.get(i2);
            arrayList.add(ObjectAnimator.ofFloat(ag5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(ag5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(ag5Var, View.ALPHA, 1.0f, 0.0f));
        }
        ts4Var.requestLayout();
    }

    public void c(ag5 ag5Var) {
        ts4 ts4Var = this.d;
        ArrayList arrayList = ts4Var.e;
        ArrayList arrayList2 = ts4Var.c;
        us4 us4Var = ts4Var.r;
        us4Var.h = true;
        if (!ag5Var.d) {
            us4Var.b.l(ag5Var.getUid());
        }
        us4Var.c.remove(ag5Var);
        ag5Var.setOnClickListener(null);
        AnimatorSet animatorSet = ts4Var.a;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            ts4Var.a.cancel();
        }
        ts4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        ts4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(ts4Var, ag5Var, (byte) 22));
        ts4Var.a.setDuration(150L);
        arrayList.clear();
        arrayList.add(ag5Var);
        arrayList2.clear();
        arrayList2.add(ObjectAnimator.ofFloat(ag5Var, View.SCALE_X, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(ag5Var, View.SCALE_Y, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(ag5Var, View.ALPHA, 1.0f, 0.0f));
        ts4Var.requestLayout();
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
        rect.top = mm9.v(20.0f, this.n, rect.top);
        rect.bottom = mm9.v(50.0f, this.n, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setDelegate(rs4 rs4Var) {
        this.f = rs4Var;
    }
}
