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
public class qz4 extends ScrollView {
    public final int a;
    public final jv6 b;
    public final ArrayList c;
    public final pz4 d;
    public int e;
    public nz4 f;
    public boolean h;
    public int n;

    public qz4(Context context, int i) {
        super(context);
        this.b = new jv6();
        this.c = new ArrayList();
        this.a = i;
        pz4 pz4Var = new pz4(this, context);
        this.d = pz4Var;
        setVerticalScrollBarEnabled(false);
        addView(pz4Var, eff.c(-2.0f, -1));
    }

    public void a(hp5 hp5Var) {
        pz4 pz4Var = this.d;
        ArrayList arrayList = pz4Var.c;
        qz4 qz4Var = pz4Var.r;
        qz4Var.c.add(hp5Var);
        if (!hp5Var.d) {
            qz4Var.b.k(hp5Var.getUid(), hp5Var);
        }
        AnimatorSet animatorSet = pz4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            pz4Var.a.setupEndValues();
            pz4Var.a.cancel();
        }
        pz4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        pz4Var.a = animatorSet2;
        animatorSet2.addListener(new oz4(pz4Var, (byte) 1));
        pz4Var.a.setDuration(150L);
        pz4Var.d = hp5Var;
        arrayList.clear();
        arrayList.add(ObjectAnimator.ofFloat(pz4Var.d, View.SCALE_X, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(pz4Var.d, View.SCALE_Y, 0.01f, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(pz4Var.d, View.ALPHA, 0.0f, 1.0f));
        pz4Var.addView(hp5Var);
    }

    public void b() {
        pz4 pz4Var = this.d;
        ArrayList arrayList = pz4Var.c;
        qz4 qz4Var = pz4Var.r;
        qz4Var.h = true;
        ArrayList arrayList2 = qz4Var.c;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        ArrayList arrayList4 = pz4Var.e;
        arrayList4.clear();
        arrayList4.addAll(arrayList3);
        for (int i = 0; i < arrayList3.size(); i++) {
            ((hp5) arrayList3.get(i)).setOnClickListener(null);
        }
        AnimatorSet animatorSet = pz4Var.a;
        if (animatorSet != null && animatorSet.isRunning()) {
            pz4Var.a.setupEndValues();
            pz4Var.a.cancel();
        }
        pz4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        pz4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(pz4Var, arrayList3, (byte) 25));
        arrayList.clear();
        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
            hp5 hp5Var = (hp5) arrayList3.get(i2);
            arrayList.add(ObjectAnimator.ofFloat(hp5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(hp5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList.add(ObjectAnimator.ofFloat(hp5Var, View.ALPHA, 1.0f, 0.0f));
        }
        pz4Var.requestLayout();
    }

    public void c(hp5 hp5Var) {
        pz4 pz4Var = this.d;
        ArrayList arrayList = pz4Var.e;
        ArrayList arrayList2 = pz4Var.c;
        qz4 qz4Var = pz4Var.r;
        qz4Var.h = true;
        if (!hp5Var.d) {
            qz4Var.b.l(hp5Var.getUid());
        }
        qz4Var.c.remove(hp5Var);
        hp5Var.setOnClickListener(null);
        AnimatorSet animatorSet = pz4Var.a;
        if (animatorSet != null) {
            animatorSet.setupEndValues();
            pz4Var.a.cancel();
        }
        pz4Var.b = false;
        AnimatorSet animatorSet2 = new AnimatorSet();
        pz4Var.a = animatorSet2;
        animatorSet2.addListener(new v5(pz4Var, hp5Var, (byte) 24));
        pz4Var.a.setDuration(150L);
        arrayList.clear();
        arrayList.add(hp5Var);
        arrayList2.clear();
        arrayList2.add(ObjectAnimator.ofFloat(hp5Var, View.SCALE_X, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(hp5Var, View.SCALE_Y, 1.0f, 0.01f));
        arrayList2.add(ObjectAnimator.ofFloat(hp5Var, View.ALPHA, 1.0f, 0.0f));
        pz4Var.requestLayout();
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
        rect.top = hd9.v(20.0f, this.n, rect.top);
        rect.bottom = hd9.v(50.0f, this.n, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setDelegate(nz4 nz4Var) {
        this.f = nz4Var;
    }
}
