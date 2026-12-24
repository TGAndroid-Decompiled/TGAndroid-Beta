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
public class sz4 extends ScrollView {
    public final int a;
    public final mv6 b;
    public final ArrayList c;
    public final rz4 d;
    public int e;
    public pz4 f;
    public boolean h;
    public int n;

    public sz4(Context context, int i) {
        super(context);
        this.b = new mv6();
        this.c = new ArrayList();
        this.a = i;
        rz4 rz4Var = new rz4(this, context);
        this.d = rz4Var;
        setVerticalScrollBarEnabled(false);
        addView(rz4Var, mgf.c(-2.0f, -1));
    }

    public void a(lp5 lp5Var) {
        rz4 rz4Var = this.d;
        ArrayList arrayList = rz4Var.c;
        sz4 sz4Var = rz4Var.r;
        sz4Var.c.add(lp5Var);
        if (!lp5Var.d) {
            sz4Var.b.k(lp5Var.getUid(), lp5Var);
        }
        AnimatorSet animatorSet = rz4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            rz4Var.a.setupEndValues();
            rz4Var.a.cancel();
        }
        rz4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        rz4Var.a = animatorSet2;
        animatorSet2.addListener(new qz4(rz4Var, (byte) 1));
        rz4Var.a.setDuration(150L);
        rz4Var.d = lp5Var;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(rz4Var.d, View.SCALE_X, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(rz4Var.d, View.SCALE_Y, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(rz4Var.d, View.ALPHA, 0.0f, 1.0f));
        rz4Var.addView(lp5Var);
    }

    public void b() {
        rz4 rz4Var = this.d;
        ArrayList arrayList = rz4Var.c;
        sz4 sz4Var = rz4Var.r;
        sz4Var.h = true;
        ArrayList arrayList2 = sz4Var.c;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        ArrayList arrayList4 = rz4Var.e;
        arrayList4.clear();
        arrayList4.addAll(arrayList3);
        for (int i = 0; i < arrayList3.size(); i++) {
            ((lp5) arrayList3.get(i)).setOnClickListener(null);
        }
        AnimatorSet animatorSet = rz4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            rz4Var.a.setupEndValues();
            rz4Var.a.cancel();
        }
        rz4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        rz4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(rz4Var, arrayList3, (byte) 25));
        arrayList.clear();
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            lp5 lp5Var = (lp5) arrayList3.get(i2);
            arrayList.add(ObjectAnimator.ofFloat(lp5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(lp5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(lp5Var, View.ALPHA, 1.0f, 0.0f));
        }
        rz4Var.requestLayout();
    }

    public void c(lp5 lp5Var) {
        rz4 rz4Var = this.d;
        ArrayList arrayList = rz4Var.e;
        ArrayList arrayList2 = rz4Var.c;
        sz4 sz4Var = rz4Var.r;
        sz4Var.h = true;
        if (!lp5Var.d) {
            sz4Var.b.l(lp5Var.getUid());
        }
        sz4Var.c.remove(lp5Var);
        lp5Var.setOnClickListener(null);
        AnimatorSet animatorSet = rz4Var.a;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            rz4Var.a.cancel();
        }
        rz4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        rz4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(rz4Var, lp5Var, (byte) 24));
        rz4Var.a.setDuration(150L);
        arrayList.clear();
        arrayList.add(lp5Var);
        arrayList2.clear();
        arrayList2.add(ObjectAnimator.ofFloat(lp5Var, View.SCALE_X, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(lp5Var, View.SCALE_Y, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(lp5Var, View.ALPHA, 1.0f, 0.0f));
        rz4Var.requestLayout();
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
        rect.top = dg9.w(20.0f, this.n, rect.top);
        rect.bottom = dg9.w(50.0f, this.n, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setDelegate(pz4 pz4Var) {
        this.f = pz4Var;
    }
}
