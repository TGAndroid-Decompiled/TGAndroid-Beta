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
public class mz4 extends ScrollView {
    public final int a;
    public final fv6 b;
    public final ArrayList c;
    public final lz4 d;
    public int e;
    public jz4 f;
    public boolean h;
    public int n;

    public mz4(Context context, int i) {
        super(context);
        this.b = new fv6();
        this.c = new ArrayList();
        this.a = i;
        lz4 lz4Var = new lz4(this, context);
        this.d = lz4Var;
        setVerticalScrollBarEnabled(false);
        addView(lz4Var, tzg.c(-2.0f, -1));
    }

    public void a(cp5 cp5Var) {
        lz4 lz4Var = this.d;
        ArrayList arrayList = lz4Var.c;
        mz4 mz4Var = lz4Var.r;
        mz4Var.c.add(cp5Var);
        if (!cp5Var.d) {
            mz4Var.b.k(cp5Var.getUid(), cp5Var);
        }
        AnimatorSet animatorSet = lz4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            lz4Var.a.setupEndValues();
            lz4Var.a.cancel();
        }
        lz4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        lz4Var.a = animatorSet2;
        animatorSet2.addListener(new kz4(lz4Var, (byte) 1));
        lz4Var.a.setDuration(150L);
        lz4Var.d = cp5Var;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(lz4Var.d, View.SCALE_X, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(lz4Var.d, View.SCALE_Y, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(lz4Var.d, View.ALPHA, 0.0f, 1.0f));
        lz4Var.addView(cp5Var);
    }

    public void b() {
        lz4 lz4Var = this.d;
        ArrayList arrayList = lz4Var.c;
        mz4 mz4Var = lz4Var.r;
        mz4Var.h = true;
        ArrayList arrayList2 = mz4Var.c;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        ArrayList arrayList4 = lz4Var.e;
        arrayList4.clear();
        arrayList4.addAll(arrayList3);
        for (int i = 0; i < arrayList3.size(); i++) {
            ((cp5) arrayList3.get(i)).setOnClickListener(null);
        }
        AnimatorSet animatorSet = lz4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            lz4Var.a.setupEndValues();
            lz4Var.a.cancel();
        }
        lz4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        lz4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(lz4Var, arrayList3, (byte) 25));
        arrayList.clear();
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            cp5 cp5Var = (cp5) arrayList3.get(i2);
            arrayList.add(ObjectAnimator.ofFloat(cp5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(cp5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(cp5Var, View.ALPHA, 1.0f, 0.0f));
        }
        lz4Var.requestLayout();
    }

    public void c(cp5 cp5Var) {
        lz4 lz4Var = this.d;
        ArrayList arrayList = lz4Var.e;
        ArrayList arrayList2 = lz4Var.c;
        mz4 mz4Var = lz4Var.r;
        mz4Var.h = true;
        if (!cp5Var.d) {
            mz4Var.b.l(cp5Var.getUid());
        }
        mz4Var.c.remove(cp5Var);
        cp5Var.setOnClickListener(null);
        AnimatorSet animatorSet = lz4Var.a;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            lz4Var.a.cancel();
        }
        lz4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        lz4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(lz4Var, cp5Var, (byte) 24));
        lz4Var.a.setDuration(150L);
        arrayList.clear();
        arrayList.add(cp5Var);
        arrayList2.clear();
        arrayList2.add(ObjectAnimator.ofFloat(cp5Var, View.SCALE_X, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(cp5Var, View.SCALE_Y, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(cp5Var, View.ALPHA, 1.0f, 0.0f));
        lz4Var.requestLayout();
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
        rect.top = de9.v(20.0f, this.n, rect.top);
        rect.bottom = de9.v(50.0f, this.n, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setDelegate(jz4 jz4Var) {
        this.f = jz4Var;
    }
}
