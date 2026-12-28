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
public class mv4 extends ScrollView {
    public final int a;
    public final xo6 b;
    public final ArrayList c;
    public final lv4 d;
    public int e;
    public jv4 f;
    public boolean h;
    public int n;

    public mv4(Context context, int i) {
        super(context);
        this.b = new xo6();
        this.c = new ArrayList();
        this.a = i;
        lv4 lv4Var = new lv4(this, context);
        this.d = lv4Var;
        setVerticalScrollBarEnabled(false);
        addView(lv4Var, nqh.c(-2.0f, -1));
    }

    public void a(pj5 pj5Var) {
        lv4 lv4Var = this.d;
        ArrayList arrayList = lv4Var.c;
        mv4 mv4Var = lv4Var.r;
        mv4Var.c.add(pj5Var);
        if (!pj5Var.d) {
            mv4Var.b.k(pj5Var.getUid(), pj5Var);
        }
        AnimatorSet animatorSet = lv4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            lv4Var.a.setupEndValues();
            lv4Var.a.cancel();
        }
        lv4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        lv4Var.a = animatorSet2;
        animatorSet2.addListener(new kv4(lv4Var, (byte) 1));
        lv4Var.a.setDuration(150L);
        lv4Var.d = pj5Var;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(lv4Var.d, View.SCALE_X, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(lv4Var.d, View.SCALE_Y, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(lv4Var.d, View.ALPHA, 0.0f, 1.0f));
        lv4Var.addView(pj5Var);
    }

    public void b() {
        lv4 lv4Var = this.d;
        ArrayList arrayList = lv4Var.c;
        mv4 mv4Var = lv4Var.r;
        mv4Var.h = true;
        ArrayList arrayList2 = mv4Var.c;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        ArrayList arrayList4 = lv4Var.e;
        arrayList4.clear();
        arrayList4.addAll(arrayList3);
        for (int i = 0; i < arrayList3.size(); i++) {
            ((pj5) arrayList3.get(i)).setOnClickListener(null);
        }
        AnimatorSet animatorSet = lv4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            lv4Var.a.setupEndValues();
            lv4Var.a.cancel();
        }
        lv4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        lv4Var.a = animatorSet2;
        animatorSet2.addListener(new u5(lv4Var, arrayList3, (byte) 25));
        arrayList.clear();
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            pj5 pj5Var = (pj5) arrayList3.get(i2);
            arrayList.add(ObjectAnimator.ofFloat(pj5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(pj5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(pj5Var, View.ALPHA, 1.0f, 0.0f));
        }
        lv4Var.requestLayout();
    }

    public void c(pj5 pj5Var) {
        lv4 lv4Var = this.d;
        ArrayList arrayList = lv4Var.e;
        ArrayList arrayList2 = lv4Var.c;
        mv4 mv4Var = lv4Var.r;
        mv4Var.h = true;
        if (!pj5Var.d) {
            mv4Var.b.l(pj5Var.getUid());
        }
        mv4Var.c.remove(pj5Var);
        pj5Var.setOnClickListener(null);
        AnimatorSet animatorSet = lv4Var.a;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            lv4Var.a.cancel();
        }
        lv4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        lv4Var.a = animatorSet2;
        animatorSet2.addListener(new u5(lv4Var, pj5Var, (byte) 24));
        lv4Var.a.setDuration(150L);
        arrayList.clear();
        arrayList.add(pj5Var);
        arrayList2.clear();
        arrayList2.add(ObjectAnimator.ofFloat(pj5Var, View.SCALE_X, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(pj5Var, View.SCALE_Y, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(pj5Var, View.ALPHA, 1.0f, 0.0f));
        lv4Var.requestLayout();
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
        rect.top = g59.v(20.0f, this.n, rect.top);
        rect.bottom = g59.v(50.0f, this.n, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setDelegate(jv4 jv4Var) {
        this.f = jv4Var;
    }
}
