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
public class qu4 extends ScrollView {
    public final int a;
    public final ro6 b;
    public final ArrayList c;
    public final pu4 d;
    public int e;
    public nu4 f;
    public boolean h;
    public int n;

    public qu4(Context context, int i) {
        super(context);
        this.b = new ro6();
        this.c = new ArrayList();
        this.a = i;
        pu4 pu4Var = new pu4(this, context);
        this.d = pu4Var;
        setVerticalScrollBarEnabled(false);
        addView(pu4Var, x2f.c(-2.0f, -1));
    }

    public void a(gj5 gj5Var) {
        pu4 pu4Var = this.d;
        ArrayList arrayList = pu4Var.c;
        qu4 qu4Var = pu4Var.r;
        qu4Var.c.add(gj5Var);
        if (!gj5Var.d) {
            qu4Var.b.k(gj5Var.getUid(), gj5Var);
        }
        AnimatorSet animatorSet = pu4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            pu4Var.a.setupEndValues();
            pu4Var.a.cancel();
        }
        pu4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        pu4Var.a = animatorSet2;
        animatorSet2.addListener(new ou4(pu4Var, (byte) 1));
        pu4Var.a.setDuration(150L);
        pu4Var.d = gj5Var;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(pu4Var.d, View.SCALE_X, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(pu4Var.d, View.SCALE_Y, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(pu4Var.d, View.ALPHA, 0.0f, 1.0f));
        pu4Var.addView(gj5Var);
    }

    public void b() {
        pu4 pu4Var = this.d;
        ArrayList arrayList = pu4Var.c;
        qu4 qu4Var = pu4Var.r;
        qu4Var.h = true;
        ArrayList arrayList2 = qu4Var.c;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        ArrayList arrayList4 = pu4Var.e;
        arrayList4.clear();
        arrayList4.addAll(arrayList3);
        for (int i = 0; i < arrayList3.size(); i++) {
            ((gj5) arrayList3.get(i)).setOnClickListener(null);
        }
        AnimatorSet animatorSet = pu4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            pu4Var.a.setupEndValues();
            pu4Var.a.cancel();
        }
        pu4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        pu4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(pu4Var, arrayList3, (byte) 25));
        arrayList.clear();
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            gj5 gj5Var = (gj5) arrayList3.get(i2);
            arrayList.add(ObjectAnimator.ofFloat(gj5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(gj5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(gj5Var, View.ALPHA, 1.0f, 0.0f));
        }
        pu4Var.requestLayout();
    }

    public void c(gj5 gj5Var) {
        pu4 pu4Var = this.d;
        ArrayList arrayList = pu4Var.e;
        ArrayList arrayList2 = pu4Var.c;
        qu4 qu4Var = pu4Var.r;
        qu4Var.h = true;
        if (!gj5Var.d) {
            qu4Var.b.l(gj5Var.getUid());
        }
        qu4Var.c.remove(gj5Var);
        gj5Var.setOnClickListener(null);
        AnimatorSet animatorSet = pu4Var.a;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            pu4Var.a.cancel();
        }
        pu4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        pu4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(pu4Var, gj5Var, (byte) 24));
        pu4Var.a.setDuration(150L);
        arrayList.clear();
        arrayList.add(gj5Var);
        arrayList2.clear();
        arrayList2.add(ObjectAnimator.ofFloat(gj5Var, View.SCALE_X, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(gj5Var, View.SCALE_Y, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(gj5Var, View.ALPHA, 1.0f, 0.0f));
        pu4Var.requestLayout();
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
        rect.top = ms9.v(20.0f, this.n, rect.top);
        rect.bottom = ms9.v(50.0f, this.n, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setDelegate(nu4 nu4Var) {
        this.f = nu4Var;
    }
}
